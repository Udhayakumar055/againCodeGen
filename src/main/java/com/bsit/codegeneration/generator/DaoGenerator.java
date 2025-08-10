package com.bsit.codegeneration.generator;

import com.bsit.codegeneration.config.*;
import com.bsit.codegeneration.util.Relationship;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Modifier;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.expr.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class DaoGenerator {

    public static void generateDao(String tableName, ResultSet columns, DatabaseConfig dbConfig, 
                                  TargetConfig target, DaoConfig daoConfig,
                                  List<Relationship> relationships, List<Relationship> reverseRelationships) 
            throws IOException, SQLException {

        NamingStrategyConfig naming = dbConfig.getNamingStrategy();
        String rawClassName = stripPrefix(tableName, naming.getStripPrefixes());
        String className = toCamelCase(rawClassName, naming.getUppercaseAcronyms(), true);
        String daoClassName = className + "Dao";
        String entityClassName = className; // POJO class name
        String packageName = target.getBasePackage() + "." + target.getDaoPackage();

        CompilationUnit cu = new CompilationUnit();
        cu.setPackageDeclaration(packageName);

        // Add required JDBI imports
        cu.addImport("org.jdbi.v3.sqlobject.customizer.Bind");
        cu.addImport("org.jdbi.v3.sqlobject.customizer.BindBean");
        cu.addImport("org.jdbi.v3.sqlobject.statement.*");
        cu.addImport("org.jdbi.v3.sqlobject.config.RegisterBeanMapper");
        cu.addImport("java.util.List");
        cu.addImport("java.util.Optional");
        
        // Import entity class
        cu.addImport(target.getBasePackage() + ".entity." + entityClassName);

        // Create DAO interface
        ClassOrInterfaceDeclaration dao = cu.addInterface(daoClassName)
                .setPublic(true);

        // Add @RegisterBeanMapper annotation
        dao.addSingleMemberAnnotation("RegisterBeanMapper", entityClassName + ".class");

        // Collect column information
        Map<String, String> columnInfo = new LinkedHashMap<>();
        String primaryKeyColumn = null;
        String primaryKeyType = "int";

        while (columns.next()) {
            String colName = columns.getString("COLUMN_NAME");
            String dbType = columns.getString("TYPE_NAME");
            String javaType = mapDbTypeToJava(dbType);
            
            columnInfo.put(colName, javaType);
            
            // Detect primary key (typically first column with ID or ends with _id)
            if (primaryKeyColumn == null && (colName.equalsIgnoreCase("id") || 
                colName.toLowerCase().endsWith("_id") || colName.toLowerCase().contains("id"))) {
                primaryKeyColumn = colName;
                primaryKeyType = javaType;
            }
        }

        if (primaryKeyColumn == null) {
            primaryKeyColumn = columnInfo.keySet().iterator().next(); // fallback to first column
        }

        String pkFieldName = toCamelCase(primaryKeyColumn, naming.getUppercaseAcronyms(), false);

        // Generate CRUD methods
        generateCrudMethods(dao, tableName, entityClassName, primaryKeyColumn, primaryKeyType, 
                           pkFieldName, columnInfo, naming);

        // Generate relationship methods
        generateRelationshipMethods(dao, tableName, className, relationships, reverseRelationships, 
                                   primaryKeyColumn, primaryKeyType, pkFieldName, naming, target);

        // Write file
        Path outputPath = Paths.get(target.getOutputDirectory(), 
                                   packageName.replace(".", "/"), 
                                   daoClassName + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
        
        System.out.println("Generated DAO: " + outputPath);
    }

    private static void generateCrudMethods(ClassOrInterfaceDeclaration dao, String tableName, 
                                          String entityClassName, String primaryKeyColumn, 
                                          String primaryKeyType, String pkFieldName,
                                          Map<String, String> columnInfo, NamingStrategyConfig naming) {

        // CREATE - Insert method
        MethodDeclaration insertMethod = dao.addMethod("insert", Modifier.Keyword.PUBLIC);
        insertMethod.setType(primaryKeyType);
        insertMethod.addSingleMemberAnnotation("SqlUpdate", 
            "\"INSERT INTO " + tableName + " (" + String.join(", ", columnInfo.keySet()) + 
            ") VALUES (:" + String.join(", :", columnInfo.keySet()) + ")\"");
        insertMethod.addMarkerAnnotation("GetGeneratedKeys");
        insertMethod.addParameter(entityClassName, "entity").addMarkerAnnotation("BindBean");

        // READ - Find by ID
        MethodDeclaration findByIdMethod = dao.addMethod("findById", Modifier.Keyword.PUBLIC);
        findByIdMethod.setType(entityClassName);
        findByIdMethod.addSingleMemberAnnotation("SqlQuery", 
            "\"SELECT * FROM " + tableName + " WHERE " + primaryKeyColumn + " = :id\"");
        findByIdMethod.addParameter(primaryKeyType, "id").addSingleMemberAnnotation("Bind", "\"id\"");

        // READ - Find all
        MethodDeclaration findAllMethod = dao.addMethod("findAll", Modifier.Keyword.PUBLIC);
        findAllMethod.setType("List<" + entityClassName + ">");
        findAllMethod.addSingleMemberAnnotation("SqlQuery", 
            "\"SELECT * FROM " + tableName + "\"");

        // UPDATE - Update method
        List<String> updateClauses = new ArrayList<>();
        for (String column : columnInfo.keySet()) {
            if (!column.equals(primaryKeyColumn)) {
                updateClauses.add(column + " = :" + column);
            }
        }
        
        MethodDeclaration updateMethod = dao.addMethod("update", Modifier.Keyword.PUBLIC);
        updateMethod.setType("void");
        updateMethod.addSingleMemberAnnotation("SqlUpdate", 
            "\"UPDATE " + tableName + " SET " + String.join(", ", updateClauses) + 
            " WHERE " + primaryKeyColumn + " = :" + primaryKeyColumn + "\"");
        updateMethod.addParameter(entityClassName, "entity").addMarkerAnnotation("BindBean");

        // DELETE - Delete by ID
        MethodDeclaration deleteMethod = dao.addMethod("deleteById", Modifier.Keyword.PUBLIC);
        deleteMethod.setType("void");
        deleteMethod.addSingleMemberAnnotation("SqlUpdate", 
            "\"DELETE FROM " + tableName + " WHERE " + primaryKeyColumn + " = :id\"");
        deleteMethod.addParameter(primaryKeyType, "id").addSingleMemberAnnotation("Bind", "\"id\"");
    }

    private static void generateRelationshipMethods(ClassOrInterfaceDeclaration dao, String tableName, 
                                                   String className, List<Relationship> relationships, 
                                                   List<Relationship> reverseRelationships,
                                                   String primaryKeyColumn, String primaryKeyType, 
                                                   String pkFieldName, NamingStrategyConfig naming, 
                                                   TargetConfig target) {

        Set<String> generatedMethods = new HashSet<>();

        // Forward relationships (MANY_TO_ONE, ONE_TO_ONE)
        for (Relationship rel : relationships) {
            if (rel.getType() == Relationship.Type.MANY_TO_ONE || 
                rel.getType() == Relationship.Type.ONE_TO_ONE) {
                
                String relatedTable = rel.getRelatedTable();
                String relatedClass = toCamelCase(stripPrefix(relatedTable, naming.getStripPrefixes()),
                                                 naming.getUppercaseAcronyms(), true);
                String methodName = "findBy" + relatedClass + "Id";
                
                if (generatedMethods.add(methodName)) {
                    MethodDeclaration method = dao.addMethod(methodName, Modifier.Keyword.PUBLIC);
                    method.setType("List<" + className + ">");
                    method.addSingleMemberAnnotation("SqlQuery", 
                        "\"SELECT * FROM " + tableName + " WHERE " + rel.getFkColumn() + " = :id\"");
                    method.addParameter(primaryKeyType, "id").addSingleMemberAnnotation("Bind", "\"id\"");
                }
            }
        }

        // Reverse relationships (ONE_TO_MANY)
        for (Relationship rel : reverseRelationships) {
            if (rel.getType() == Relationship.Type.ONE_TO_MANY) {
                String relatedTable = rel.getRelatedTable();
                String relatedClass = toCamelCase(stripPrefix(relatedTable, naming.getStripPrefixes()),
                                                 naming.getUppercaseAcronyms(), true);
                String methodName = "findBy" + className + "Id";
                
                if (generatedMethods.add(methodName)) {
                    MethodDeclaration method = dao.addMethod(methodName, Modifier.Keyword.PUBLIC);
                    method.setType("List<" + className + ">");
                    method.addSingleMemberAnnotation("SqlQuery", 
                        "\"SELECT * FROM " + relatedTable + " WHERE " + rel.getFkColumn() + " = :id\"");
                    method.addParameter(primaryKeyType, "id").addSingleMemberAnnotation("Bind", "\"id\"");
                }
            }
        }
    }

    // Utility methods (same as your existing ones)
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
