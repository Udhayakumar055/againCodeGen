package com.bsit.codegeneration.generator;

import com.bsit.codegeneration.config.*;
import com.bsit.codegeneration.util.Relationship;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.*;
import com.github.javaparser.ast.type.ClassOrInterfaceType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class ServiceGenerator {

    public static void generateService(String tableName, ResultSet columns, DatabaseConfig dbConfig, 
                                     TargetConfig target, ServiceConfig serviceConfig,
                                     List<Relationship> relationships, List<Relationship> reverseRelationships) 
            throws IOException, SQLException {

        NamingStrategyConfig naming = dbConfig.getNamingStrategy();
        String rawClassName = stripPrefix(tableName, naming.getStripPrefixes());
        String className = toCamelCase(rawClassName, naming.getUppercaseAcronyms(), true);
        String serviceClassName = className + "ManagementService";
        String entityClassName = className;
        String daoClassName = className + "Dao";
        String packageName = target.getBasePackage() + "." + serviceConfig.getPackageName();

        CompilationUnit cu = new CompilationUnit();
        cu.setPackageDeclaration(packageName);

        // Add imports
        cu.addImport("org.jdbi.v3.core.Jdbi");
        cu.addImport("org.jdbi.v3.core.Handle");
        cu.addImport("java.util.HashMap");
        cu.addImport("java.util.Map");
        cu.addImport("java.util.List");
        cu.addImport("java.util.ArrayList");
        cu.addImport(target.getBasePackage() + "." + target.getDaoPackage() + "." + daoClassName);
        cu.addImport(target.getBasePackage() + ".entity." + entityClassName);

        // Create service class
        ClassOrInterfaceDeclaration serviceClass = cu.addClass(serviceClassName)
                .setPublic(true);

        // Add JDBI field
        serviceClass.addField("Jdbi", "jdbi")
                .setPrivate(true)
                .setFinal(true);

        // Add constructor
        ConstructorDeclaration constructor = serviceClass.addConstructor(Modifier.Keyword.PUBLIC);
        constructor.addParameter("Jdbi", "jdbi");
        BlockStmt constructorBody = new BlockStmt();
        constructorBody.addStatement(new AssignExpr(
            new FieldAccessExpr(new ThisExpr(), "jdbi"),
            new NameExpr("jdbi"),
            AssignExpr.Operator.ASSIGN
        ));
        constructor.setBody(constructorBody);

        // Get primary key info
        String primaryKeyColumn = null;
        String primaryKeyType = "int";
        
        while (columns.next()) {
            String colName = columns.getString("COLUMN_NAME");
            if (primaryKeyColumn == null && (colName.equalsIgnoreCase("id") || 
                colName.toLowerCase().endsWith("_id") || colName.toLowerCase().contains("id"))) {
                primaryKeyColumn = colName;
                primaryKeyType = mapDbTypeToJava(columns.getString("TYPE_NAME"));
                break;
            }
        }

        String pkFieldName = toCamelCase(primaryKeyColumn, naming.getUppercaseAcronyms(), false);

        // Generate CRUD service methods
        generateCrudServiceMethods(serviceClass, className, entityClassName, daoClassName, 
                                  primaryKeyType, pkFieldName, tableName);

        // Write file
        Path outputPath = Paths.get(target.getOutputDirectory(), 
                                   packageName.replace(".", "/"), 
                                   serviceClassName + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
        
        System.out.println("Generated Service: " + outputPath);
    }

    private static void generateCrudServiceMethods(ClassOrInterfaceDeclaration serviceClass, 
                                                  String className, String entityClassName, 
                                                  String daoClassName, String primaryKeyType,
                                                  String pkFieldName, String tableName) {

        // CREATE method with transaction
        MethodDeclaration createMethod = serviceClass.addMethod("create" + className, 
                                                               Modifier.Keyword.PUBLIC);
        createMethod.setType(primaryKeyType);
        createMethod.addParameter(entityClassName, "entity");
        
        BlockStmt createBody = new BlockStmt();
        
        // Create lambda expression for transaction - FIXED
        LambdaExpr lambda = new LambdaExpr();
        lambda.addParameter(new Parameter().setType("Handle").setName("handle")); // ✅ CORRECT
        BlockStmt lambdaBody = new BlockStmt();
        
        // dao = handle.attach(DaoClass.class);
        lambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(new ClassOrInterfaceType(daoClassName), "dao"),
            new MethodCallExpr(new NameExpr("handle"), "attach")
                .addArgument(new ClassExpr(new ClassOrInterfaceType(daoClassName))),
            AssignExpr.Operator.ASSIGN
        ));
        
        // return dao.insert(entity);
        lambdaBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("dao"), "insert")
                .addArgument(new NameExpr("entity"))
        ));
        
        lambda.setBody(lambdaBody);
        
        // return jdbi.inTransaction(lambda);
        createBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "inTransaction")
                .addArgument(lambda)
        ));
        
        createMethod.setBody(createBody);

        // READ method with transaction - FIXED
        MethodDeclaration getMethod = serviceClass.addMethod("get" + className, 
                                                           Modifier.Keyword.PUBLIC);
        getMethod.setType("Map<String, Object>");
        getMethod.addParameter(primaryKeyType, pkFieldName);
        
        BlockStmt getBody = new BlockStmt();
        
        // Create lambda for withHandle - FIXED
        LambdaExpr getLambda = new LambdaExpr();
        getLambda.addParameter(new Parameter().setType("Handle").setName("handle")); // ✅ CORRECT
        BlockStmt getLambdaBody = new BlockStmt();
        
        // dao = handle.attach(DaoClass.class);
        getLambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(new ClassOrInterfaceType(daoClassName), "dao"),
            new MethodCallExpr(new NameExpr("handle"), "attach")
                .addArgument(new ClassExpr(new ClassOrInterfaceType(daoClassName))),
            AssignExpr.Operator.ASSIGN
        ));
        
        // entity = dao.findById(id);
        getLambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(new ClassOrInterfaceType(entityClassName), "entity"),
            new MethodCallExpr(new NameExpr("dao"), "findById")
                .addArgument(new NameExpr(pkFieldName)),
            AssignExpr.Operator.ASSIGN
        ));
        
        // if (entity == null) return null;
        getLambdaBody.addStatement(new IfStmt(
            new BinaryExpr(new NameExpr("entity"), new NullLiteralExpr(), BinaryExpr.Operator.EQUALS),
            new ReturnStmt(new NullLiteralExpr()),
            null
        ));
        
        // Map<String, Object> result = new HashMap<>();
        getLambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(
                new ClassOrInterfaceType("Map").setTypeArguments(
                    new ClassOrInterfaceType("String"), 
                    new ClassOrInterfaceType("Object")
                ), 
                "result"
            ),
            new ObjectCreationExpr(null, new ClassOrInterfaceType("HashMap"), new NodeList<>()),
            AssignExpr.Operator.ASSIGN
        ));
        
        // Add entity fields to result map (simplified example)
        getLambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("result"), "put")
                .addArgument(new StringLiteralExpr(pkFieldName))
                .addArgument(new MethodCallExpr(new NameExpr("entity"), "get" + capitalize(pkFieldName)))
        ));
        
        // return result;
        getLambdaBody.addStatement(new ReturnStmt(new NameExpr("result")));
        
        getLambda.setBody(getLambdaBody);
        
        // return jdbi.withHandle(lambda);
        getBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "withHandle")
                .addArgument(getLambda)
        ));
        
        getMethod.setBody(getBody);

        // READ ALL method - FIXED
        MethodDeclaration getAllMethod = serviceClass.addMethod("getAll" + className + "s", 
                                                              Modifier.Keyword.PUBLIC);
        getAllMethod.setType("List<Map<String, Object>>");
        
        BlockStmt getAllBody = new BlockStmt();
        
        // Create lambda for withHandle - FIXED
        LambdaExpr getAllLambda = new LambdaExpr();
        getAllLambda.addParameter(new Parameter().setType("Handle").setName("handle")); // ✅ CORRECT
        BlockStmt getAllLambdaBody = new BlockStmt();
        
        // dao = handle.attach(DaoClass.class);
        getAllLambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(new ClassOrInterfaceType(daoClassName), "dao"),
            new MethodCallExpr(new NameExpr("handle"), "attach")
                .addArgument(new ClassExpr(new ClassOrInterfaceType(daoClassName))),
            AssignExpr.Operator.ASSIGN
        ));
        
        // return dao.findAll().stream().map(...).collect(...);
        getAllLambdaBody.addStatement(new ReturnStmt(
            new MethodCallExpr(
                new MethodCallExpr(
                    new MethodCallExpr(new NameExpr("dao"), "findAll"), 
                    "stream"
                ), 
                "collect"
            ).addArgument(new MethodCallExpr(new NameExpr("java.util.stream.Collectors"), "toList"))
        ));
        
        getAllLambda.setBody(getAllLambdaBody);
        
        // return jdbi.withHandle(lambda);
        getAllBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "withHandle")
                .addArgument(getAllLambda)
        ));
        
        getAllMethod.setBody(getAllBody);

        // UPDATE method with transaction - FIXED
        MethodDeclaration updateMethod = serviceClass.addMethod("update" + className, 
                                                              Modifier.Keyword.PUBLIC);
        updateMethod.setType("void");
        updateMethod.addParameter(primaryKeyType, pkFieldName);
        updateMethod.addParameter(entityClassName, "updated" + className);
        
        BlockStmt updateBody = new BlockStmt();
        
        // Create lambda for useTransaction - FIXED
        LambdaExpr updateLambda = new LambdaExpr();
        updateLambda.addParameter(new Parameter().setType("Handle").setName("handle")); // ✅ CORRECT
        BlockStmt updateLambdaBody = new BlockStmt();
        
        // dao = handle.attach(DaoClass.class);
        updateLambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(new ClassOrInterfaceType(daoClassName), "dao"),
            new MethodCallExpr(new NameExpr("handle"), "attach")
                .addArgument(new ClassExpr(new ClassOrInterfaceType(daoClassName))),
            AssignExpr.Operator.ASSIGN
        ));
        
        // dao.update(updatedEntity);
        updateLambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("dao"), "update")
                .addArgument(new NameExpr("updated" + className))
        ));
        
        updateLambda.setBody(updateLambdaBody);
        
        // jdbi.useTransaction(lambda);
        updateBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "useTransaction")
                .addArgument(updateLambda)
        ));
        
        updateMethod.setBody(updateBody);

        // DELETE method with transaction - FIXED
        MethodDeclaration deleteMethod = serviceClass.addMethod("delete" + className, 
                                                              Modifier.Keyword.PUBLIC);
        deleteMethod.setType("void");
        deleteMethod.addParameter(primaryKeyType, pkFieldName);
        
        BlockStmt deleteBody = new BlockStmt();
        
        // Create lambda for useTransaction - FIXED
        LambdaExpr deleteLambda = new LambdaExpr();
        deleteLambda.addParameter(new Parameter().setType("Handle").setName("handle")); // ✅ CORRECT
        BlockStmt deleteLambdaBody = new BlockStmt();
        
        // dao = handle.attach(DaoClass.class);
        deleteLambdaBody.addStatement(new AssignExpr(
            new VariableDeclarationExpr(new ClassOrInterfaceType(daoClassName), "dao"),
            new MethodCallExpr(new NameExpr("handle"), "attach")
                .addArgument(new ClassExpr(new ClassOrInterfaceType(daoClassName))),
            AssignExpr.Operator.ASSIGN
        ));
        
        // dao.deleteById(id);
        deleteLambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("dao"), "deleteById")
                .addArgument(new NameExpr(pkFieldName))
        ));
        
        deleteLambda.setBody(deleteLambdaBody);
        
        // jdbi.useTransaction(lambda);
        deleteBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "useTransaction")
                .addArgument(deleteLambda)
        ));
        
        deleteMethod.setBody(deleteBody);
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    // Utility methods
    private static String stripPrefix(String name, List<String> prefixes) {
        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) return name.substring(prefix.length());
        }
        return name;
    }

    private static String toCamelCase(String name, List<String> acronyms, boolean capitalizeFirst) {
        if (name == null || name.isEmpty()) return name;
        
        String[] parts = name.toLowerCase().split("_");
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.isEmpty()) continue;
            
            if (acronyms.contains(part.toUpperCase())) {
                result.append(part.toUpperCase());
            } else if (i == 0 && !capitalizeFirst) {
                result.append(part);
            } else {
                result.append(Character.toUpperCase(part.charAt(0)));
                if (part.length() > 1) {
                    result.append(part.substring(1));
                }
            }
        }
        return result.toString();
    }

    private static String mapDbTypeToJava(String dbType) {
        return switch (dbType.toUpperCase()) {
            case "VARCHAR", "VARCHAR2", "CHAR", "TEXT", "CLOB" -> "String";
            case "NUMBER", "DECIMAL", "NUMERIC", "FLOAT", "INT", "INTEGER", "SERIAL" -> "int";
            case "BIGINT", "BIGSERIAL" -> "long";
            case "DATE", "TIMESTAMP", "TIMESTAMPTZ" -> "java.sql.Timestamp";
            case "BOOLEAN", "BOOL" -> "boolean";
            case "JSON", "JSONB" -> "String";
            default -> "String";
        };
    }
}
