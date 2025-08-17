package com.bsit.codegeneration.generator;

import com.bsit.codegeneration.config.*;
import com.bsit.codegeneration.util.Relationship;
import com.bsit.codegeneration.util.Relationship.Type;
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
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class DaoGenerator {

    private static class ColumnInfo {
        String columnName;
        String javaType;
        String dbType;
        boolean isAutoIncrement;
        String defaultValue;
        boolean isGenerated; // For insert/update exclusion
        boolean isPrimaryKey;
    }

    public static void generateDao(String tableName, ResultSet columnsRs, DatabaseConfig dbConfig,
                                   TargetConfig target, DaoConfig daoConfig,
                                   List<Relationship> relationships, List<Relationship> reverseRelationships)
            throws IOException, SQLException {

        NamingStrategyConfig naming = dbConfig.getNamingStrategy();
        String rawClassName = stripPrefix(tableName, naming.getStripPrefixes());
        String entityClassName = toCamelCase(rawClassName, naming.getUppercaseAcronyms(), true);
        String daoClassName = entityClassName + "Dao";
        String packageName = target.getBasePackage() + ".dao";

        CompilationUnit cu = new CompilationUnit();
        cu.setPackageDeclaration(packageName);

        // Add JDBI imports
        cu.addImport("org.jdbi.v3.sqlobject.customizer.Bind");
        cu.addImport("org.jdbi.v3.sqlobject.customizer.BindBean");
        cu.addImport("org.jdbi.v3.sqlobject.statement.GetGeneratedKeys");
        cu.addImport("org.jdbi.v3.sqlobject.statement.SqlQuery");
        cu.addImport("org.jdbi.v3.sqlobject.statement.SqlUpdate");
        cu.addImport("java.util.List");

        // Import entity
        cu.addImport(target.getBasePackage() + ".entity." + entityClassName);

        // Create interface
        ClassOrInterfaceDeclaration dao = cu.addInterface(daoClassName).setPublic(true);

        // Collect column info
        List<ColumnInfo> columns = new ArrayList<>();
        String primaryKeyColumn = null;
        String primaryKeyCamel = null;
        String primaryKeyType = "int"; // Hardcode to "int"
        boolean hasAutoPk = false;

        // Get primary keys
        Set<String> pkColumns = new HashSet<>();
        DatabaseMetaData metaData = columnsRs.getStatement().getConnection().getMetaData();
        try (ResultSet pks = metaData.getPrimaryKeys(null, dbConfig.getSchema(), tableName)) {
            while (pks.next()) {
                String pk = pks.getString("COLUMN_NAME");
                pkColumns.add(pk);
                if (primaryKeyColumn == null) {
                    primaryKeyColumn = pk;
                }
            }
        }

        // Process columns
        while (columnsRs.next()) {
            ColumnInfo col = new ColumnInfo();
            col.columnName = columnsRs.getString("COLUMN_NAME");
            col.dbType = columnsRs.getString("TYPE_NAME");
            col.javaType = mapDbTypeToJava(col.dbType);
            col.isAutoIncrement = "YES".equals(columnsRs.getString("IS_AUTOINCREMENT"));
            col.defaultValue = columnsRs.getString("COLUMN_DEF");
            col.isPrimaryKey = pkColumns.contains(col.columnName);

            col.isGenerated = col.isAutoIncrement ||
                    (col.dbType != null && col.dbType.toLowerCase().contains("timestamp") &&
                     col.defaultValue != null && col.defaultValue.toLowerCase().contains("current_timestamp"));

            columns.add(col);

            if (col.isPrimaryKey) {
                hasAutoPk = col.isAutoIncrement || (col.defaultValue != null && col.defaultValue.toLowerCase().contains("nextval"));
            }
        }

        if (primaryKeyColumn == null) {
            primaryKeyColumn = "id";
        }
        primaryKeyCamel = toCamelCase(primaryKeyColumn, naming.getUppercaseAcronyms(), false);

        // Detect if join table
        boolean isJoinTable = relationships.size() == 2 &&
                relationships.stream().allMatch(r -> r.getType() == Type.MANY_TO_ONE) &&
                columns.stream().filter(c -> !c.isGenerated).count() == 2;

        if (isJoinTable) {
            generateJoinDao(dao, tableName, entityClassName, columns, relationships, naming);
        } else {
            generateStandardDao(dao, tableName, entityClassName, columns, relationships, naming, primaryKeyColumn, hasAutoPk);
        }

        // Write file
        Path outputPath = Paths.get(target.getOutputDirectory(), packageName.replace(".", "/"), daoClassName + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
    }

    private static void generateJoinDao(ClassOrInterfaceDeclaration dao, String tableName, String entityClassName,
                                         List<ColumnInfo> columns, List<Relationship> relationships,
                                         NamingStrategyConfig naming) {

        Relationship rel1 = relationships.get(0);
        Relationship rel2 = relationships.get(1);

        String fk1Column = rel1.getFkColumn();
        String fk1Camel = toCamelCase(rel1.getRelatedTable(), naming.getUppercaseAcronyms(), false) + "Id";
        String fk1Type = "int";

        String fk2Column = rel2.getFkColumn();
        String fk2Camel = toCamelCase(rel2.getRelatedTable(), naming.getUppercaseAcronyms(), false) + "Id";
        String fk2Type = "int";

        // Insert
        MethodDeclaration insert = dao.addMethod("insert", Modifier.Keyword.PUBLIC);
        insert.setType("void");
        insert.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlUpdate"),
                new StringLiteralExpr("INSERT INTO " + tableName + " (" + fk1Column + ", " + fk2Column + ") VALUES (:" + fk1Camel + ", :" + fk2Camel + ")")));
        insert.addParameter(new Parameter().setType(fk1Type).setName(fk1Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk1Camel))));
        insert.addParameter(new Parameter().setType(fk2Type).setName(fk2Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk2Camel))));

        // Find by both
        String rel1Class = toCamelCase(rel1.getRelatedTable(), naming.getUppercaseAcronyms(), true);
        String rel2Class = toCamelCase(rel2.getRelatedTable(), naming.getUppercaseAcronyms(), true);
        MethodDeclaration findByBoth = dao.addMethod("findBy" + rel1Class + "And" + rel2Class, Modifier.Keyword.PUBLIC);
        findByBoth.setType(entityClassName);
        findByBoth.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"),
                new StringLiteralExpr("SELECT * FROM " + tableName + " WHERE " + fk1Column + " = :" + fk1Camel + " AND " + fk2Column + " = :" + fk2Camel)));
        findByBoth.addParameter(new Parameter().setType(fk1Type).setName(fk1Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk1Camel))));
        findByBoth.addParameter(new Parameter().setType(fk2Type).setName(fk2Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk2Camel))));

        // Find by first
        MethodDeclaration findByFirst = dao.addMethod("findBy" + rel1Class + "Id", Modifier.Keyword.PUBLIC);
        findByFirst.setType("List<" + entityClassName + ">");
        findByFirst.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"),
                new StringLiteralExpr("SELECT * FROM " + tableName + " WHERE " + fk1Column + " = :" + fk1Camel)));
        findByFirst.addParameter(new Parameter().setType(fk1Type).setName(fk1Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk1Camel))));

        // Find by second
        MethodDeclaration findBySecond = dao.addMethod("findBy" + rel2Class + "Id", Modifier.Keyword.PUBLIC);
        findBySecond.setType("List<" + entityClassName + ">");
        findBySecond.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"),
                new StringLiteralExpr("SELECT * FROM " + tableName + " WHERE " + fk2Column + " = :" + fk2Camel)));
        findBySecond.addParameter(new Parameter().setType(fk2Type).setName(fk2Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk2Camel))));

        // Delete by both
        MethodDeclaration delete = dao.addMethod("delete", Modifier.Keyword.PUBLIC);
        delete.setType("void");
        delete.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlUpdate"),
                new StringLiteralExpr("DELETE FROM " + tableName + " WHERE " + fk1Column + " = :" + fk1Camel + " AND " + fk2Column + " = :" + fk2Camel)));
        delete.addParameter(new Parameter().setType(fk1Type).setName(fk1Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk1Camel))));
        delete.addParameter(new Parameter().setType(fk2Type).setName(fk2Camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fk2Camel))));
    }

    private static void generateStandardDao(ClassOrInterfaceDeclaration dao, String tableName, String entityClassName,
                                             List<ColumnInfo> columns, List<Relationship> relationships,
                                             NamingStrategyConfig naming, String primaryKeyColumn,
                                             boolean hasAutoPk) {

        // Insert: @BindBean if many fields, else individual @Bind
        List<ColumnInfo> insertCols = columns.stream().filter(c -> !c.isGenerated && ! (hasAutoPk && c.isPrimaryKey)).toList();
        String insertFields = String.join(", ", insertCols.stream().map(c -> c.columnName).toList());
        String insertValues = String.join(", ", insertCols.stream().map(c -> ":" + toCamelCase(c.columnName, naming.getUppercaseAcronyms(), false)).toList());
        String insertSql = "INSERT INTO " + tableName + " (" + insertFields + ") VALUES (" + insertValues + ")";

        MethodDeclaration insert = dao.addMethod("insert", Modifier.Keyword.PUBLIC);
        insert.setType(hasAutoPk ? "int" : "void");
        if (hasAutoPk) insert.addMarkerAnnotation("GetGeneratedKeys");
        insert.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlUpdate"), new StringLiteralExpr(insertSql)));

        if (insertCols.size() > 3) {
            insert.addParameter(new Parameter().setType(entityClassName).setName(entityClassName.toLowerCase()).addMarkerAnnotation("BindBean"));
        } else {
            for (ColumnInfo col : insertCols) {
                String camel = toCamelCase(col.columnName, naming.getUppercaseAcronyms(), false);
                insert.addParameter(new Parameter().setType(col.javaType).setName(camel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(camel))));
            }
        }

        // Find by ID
        MethodDeclaration findById = dao.addMethod("findById", Modifier.Keyword.PUBLIC);
        findById.setType(entityClassName);
        findById.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"),
                new StringLiteralExpr("SELECT * FROM " + tableName + " WHERE " + primaryKeyColumn + " = :id")));
        findById.addParameter(new Parameter().setType("int").setName("id").addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr("id"))));

        // Find all
        MethodDeclaration findAll = dao.addMethod("findAll", Modifier.Keyword.PUBLIC);
        findAll.setType("List<" + entityClassName + ">");
        findAll.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"),
                new StringLiteralExpr("SELECT * FROM " + tableName)));

        // Update
        List<ColumnInfo> updateCols = columns.stream().filter(c -> !c.isGenerated && !c.isPrimaryKey).toList();
        List<String> setClauses = updateCols.stream()
                .map(c -> c.columnName + " = :" + toCamelCase(c.columnName, naming.getUppercaseAcronyms(), false))
                .toList();
        String updateSql = "UPDATE " + tableName + " SET " + String.join(", ", setClauses) + " WHERE " + primaryKeyColumn + " = :id";

        MethodDeclaration update = dao.addMethod("update", Modifier.Keyword.PUBLIC);
        update.setType("void");
        update.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlUpdate"), new StringLiteralExpr(updateSql)));
        update.addParameter(new Parameter().setType(entityClassName).setName(entityClassName.toLowerCase()).addMarkerAnnotation("BindBean"));

        // Delete by ID
        MethodDeclaration deleteById = dao.addMethod("deleteById", Modifier.Keyword.PUBLIC);
        deleteById.setType("void");
        deleteById.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlUpdate"),
                new StringLiteralExpr("DELETE FROM " + tableName + " WHERE " + primaryKeyColumn + " = :id")));
        deleteById.addParameter(new Parameter().setType("int").setName("id").addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr("id"))));

        // Add unique findBy for each MANY_TO_ONE relationship
        Set<String> addedRelations = new HashSet<>();
        for (Relationship rel : relationships) {
            if (rel.getType() == Type.MANY_TO_ONE) {
                String relName = toCamelCase(rel.getRelatedTable(), naming.getUppercaseAcronyms(), true) + "Id";
                if (addedRelations.add(relName)) {
                    String fkCamel = toCamelCase(rel.getFkColumn(), naming.getUppercaseAcronyms(), false);

                    MethodDeclaration findByRel = dao.addMethod("findBy" + relName, Modifier.Keyword.PUBLIC);
                    findByRel.setType("List<" + entityClassName + ">");
                    findByRel.addAnnotation(new SingleMemberAnnotationExpr(new Name("SqlQuery"),
                            new StringLiteralExpr("SELECT * FROM " + tableName + " WHERE " + rel.getFkColumn() + " = :" + fkCamel)));
                    findByRel.addParameter(new Parameter().setType("int").setName(fkCamel).addAnnotation(new SingleMemberAnnotationExpr(new Name("Bind"), new StringLiteralExpr(fkCamel))));
                }
            }
        }
    }

    private static String stripPrefix(String name, List<String> prefixes) {
        for (String prefix : prefixes) {
            if (name != null && name.startsWith(prefix)) {
                return name.substring(prefix.length());
            }
        }
        return name != null ? name : "";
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
        if (dbType == null) return "String";
        dbType = dbType.toUpperCase();
        return switch (dbType) {
            case "VARCHAR", "VARCHAR2", "CHAR", "TEXT", "CLOB" -> "String";
            case "NUMBER", "DECIMAL", "NUMERIC", "FLOAT" -> "java.math.BigDecimal";
            case "INT", "INTEGER", "SMALLINT", "SERIAL" -> "int";
            case "BIGINT", "BIGSERIAL" -> "long";
            case "DATE" -> "java.sql.Date";
            case "TIMESTAMP", "TIMESTAMPTZ" -> "java.sql.Timestamp";
            case "BOOLEAN", "BOOL" -> "boolean";
            case "JSON", "JSONB" -> "String";
            default -> "String";
        };
    }
}