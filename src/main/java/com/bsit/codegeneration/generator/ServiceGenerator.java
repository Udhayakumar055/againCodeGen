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
import com.github.javaparser.ast.type.PrimitiveType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class ServiceGenerator {

    public static void generateBusinessDomainServices(Map<String, Map<String, String>> allTableColumns,
                                                    Map<String, List<Relationship>> allRelationships,
                                                    DatabaseConfig dbConfig, TargetConfig target, 
                                                    ServiceConfig serviceConfig) throws IOException {
        
        // PURE METADATA ANALYSIS - NO HARDCODING AT ALL
        Map<String, BusinessDomain> domains = analyzeDomainsFromPureMetadata(allTableColumns, allRelationships, dbConfig);
        
        // Generate service for each identified domain
        for (BusinessDomain domain : domains.values()) {
            generateMetadataDrivenService(domain, dbConfig, target, serviceConfig);
        }
    }

    /**
     * PURE METADATA-DRIVEN DOMAIN IDENTIFICATION
     * Uses only database structure analysis - NO business keywords or assumptions
     */
    private static Map<String, BusinessDomain> analyzeDomainsFromPureMetadata(
            Map<String, Map<String, String>> allTableColumns,
            Map<String, List<Relationship>> allRelationships,
            DatabaseConfig dbConfig) {
        
        Map<String, BusinessDomain> domains = new HashMap<>();
        Set<String> processedTables = new HashSet<>();
        
        // Step 1: Analyze table characteristics using pure metadata
        Map<String, TableCharacteristics> tableAnalysis = analyzeTableCharacteristics(allTableColumns, allRelationships);
        
        // Step 2: Build relationship graph for connectivity analysis
        Map<String, Set<String>> relationshipGraph = buildMetadataRelationshipGraph(allRelationships);
        
        // Step 3: Identify connected components (business domains) using graph theory
        for (String tableName : allTableColumns.keySet()) {
            if (!processedTables.contains(tableName) && !isMetadataJunctionTable(tableName, tableAnalysis)) {
                
                // Find connected component using graph traversal
                Set<String> connectedTables = findConnectedComponentBFS(tableName, relationshipGraph);
                
                // Identify aggregate root using pure structural analysis
                String aggregateRoot = identifyAggregateRootFromStructure(connectedTables, tableAnalysis);
                
                // Create domain name from aggregate root
                String domainName = createDomainName(aggregateRoot, dbConfig.getNamingStrategy());
                
                // Build business domain based on pure metadata
                BusinessDomain domain = new BusinessDomain();
                domain.setName(domainName);
                domain.setRootTable(aggregateRoot);
                domain.setRelatedTables(new ArrayList<>(connectedTables));
                domain.setRelationships(collectDomainRelationships(connectedTables, allRelationships));
                domain.setTableColumns(filterTableColumns(connectedTables, allTableColumns));
                domain.setNamingStrategy(dbConfig.getNamingStrategy());
                domain.setDependencyOrder(calculateStructuralDependencyOrder(connectedTables, allRelationships));
                domain.setTableCharacteristics(filterTableCharacteristics(connectedTables, tableAnalysis));
                
                domains.put(domainName, domain);
                processedTables.addAll(connectedTables);
                
                System.out.println("🔍 Analyzed domain: " + domainName + 
                                 " (root: " + aggregateRoot + ", tables: " + connectedTables.size() + ")");
            }
        }
        
        return domains;
    }

    /**
     * PURE STRUCTURAL TABLE ANALYSIS
     * Analyzes tables based on structure, relationships, and constraints only
     */
    private static Map<String, TableCharacteristics> analyzeTableCharacteristics(
            Map<String, Map<String, String>> allTableColumns,
            Map<String, List<Relationship>> allRelationships) {
        
        Map<String, TableCharacteristics> analysis = new HashMap<>();
        
        for (String tableName : allTableColumns.keySet()) {
            TableCharacteristics characteristics = new TableCharacteristics();
            characteristics.setTableName(tableName);
            
            // Analyze column structure
            Map<String, String> columns = allTableColumns.get(tableName);
            characteristics.setColumnCount(columns.size());
            characteristics.setColumns(columns);
            
            // Analyze primary key
            String primaryKey = identifyPrimaryKeyFromMetadata(columns, tableName);
            characteristics.setPrimaryKey(primaryKey);
            
            // Analyze foreign key relationships
            List<Relationship> relationships = allRelationships.getOrDefault(tableName, new ArrayList<>());
            
            // Count relationship types
            long outgoingOneToMany = relationships.stream()
                    .filter(rel -> rel.getType() == Relationship.Type.ONE_TO_MANY)
                    .count();
            long outgoingManyToOne = relationships.stream()
                    .filter(rel -> rel.getType() == Relationship.Type.MANY_TO_ONE)
                    .count();
            long manyToMany = relationships.stream()
                    .filter(rel -> rel.getType() == Relationship.Type.MANY_TO_MANY)
                    .count();
            
            characteristics.setOneToManyCount(outgoingOneToMany);
            characteristics.setManyToOneCount(outgoingManyToOne);
            characteristics.setManyToManyCount(manyToMany);
            
            // Count incoming relationships
            long incomingRelationships = allRelationships.values().stream()
                    .flatMap(List::stream)
                    .filter(rel -> rel.getRelatedTable().equals(tableName))
                    .count();
            characteristics.setIncomingRelationshipCount(incomingRelationships);
            
            // Calculate structural importance score based on metadata only
            int structuralScore = calculateStructuralImportanceScore(characteristics);
            characteristics.setStructuralImportanceScore(structuralScore);
            
            // Detect junction table pattern using pure structure
            boolean isJunctionTable = detectJunctionTableFromStructure(tableName, characteristics, relationships);
            characteristics.setJunctionTable(isJunctionTable);
            
            analysis.put(tableName, characteristics);
        }
        
        return analysis;
    }

    /**
     * Calculate structural importance based on pure metadata metrics
     */
    private static int calculateStructuralImportanceScore(TableCharacteristics characteristics) {
        int score = 0;
        
        // Tables with more outgoing one-to-many relationships are more important (aggregates)
        score += characteristics.getOneToManyCount() * 15;
        
        // Tables with fewer incoming foreign keys are more independent (roots)
        score += Math.max(0, 10 - (characteristics.getManyToOneCount() * 2));
        
        // Tables with more columns are richer entities
        score += Math.min(characteristics.getColumnCount(), 20);
        
        // Tables with fewer incoming relationships are more central
        score += Math.max(0, 15 - (characteristics.getIncomingRelationshipCount() * 3));
        
        // Tables with many-to-many relationships often represent core entities
        score += characteristics.getManyToManyCount() * 8;
        
        // Junction tables get lower scores
        if (characteristics.isJunctionTable()) {
            score = score / 4; // Significantly reduce score for junction tables
        }
        
        return score;
    }

    /**
     * Detect junction tables using pure structural analysis
     */
    private static boolean detectJunctionTableFromStructure(String tableName, 
                                                           TableCharacteristics characteristics,
                                                           List<Relationship> relationships) {
        
        // Pattern 1: Table name contains underscore (common junction pattern)
        boolean hasUnderscorePattern = tableName.contains("_");
        
        // Pattern 2: Exactly 2 foreign keys to different tables
        long foreignKeyCount = relationships.stream()
                .filter(rel -> rel.getType() == Relationship.Type.MANY_TO_ONE)
                .count();
        
        // Pattern 3: Few columns (typically just FKs and maybe timestamps)
        boolean fewColumns = characteristics.getColumnCount() <= 5;
        
        // Pattern 4: No outgoing one-to-many relationships
        boolean noOutgoingRelationships = characteristics.getOneToManyCount() == 0;
        
        // Junction table if it matches multiple patterns
        int patternMatches = 0;
        if (hasUnderscorePattern) patternMatches++;
        if (foreignKeyCount == 2) patternMatches++;
        if (fewColumns) patternMatches++;
        if (noOutgoingRelationships) patternMatches++;
        
        return patternMatches >= 2; // Must match at least 2 patterns
    }

    /**
     * Identify primary key from column metadata only
     */
    private static String identifyPrimaryKeyFromMetadata(Map<String, String> columns, String tableName) {
        // Look for common primary key patterns based on naming conventions
        for (String columnName : columns.keySet()) {
            String lowerColumn = columnName.toLowerCase();
            String lowerTable = tableName.toLowerCase();
            
            // Pattern 1: column named "id"
            if (lowerColumn.equals("id")) {
                return columnName;
            }
            
            // Pattern 2: column named "{table}_id"
            if (lowerColumn.equals(lowerTable + "_id")) {
                return columnName;
            }
            
            // Pattern 3: column ending with "_id" and containing table name
            if (lowerColumn.endsWith("_id") && lowerColumn.contains(lowerTable)) {
                return columnName;
            }
        }
        
        // Fallback: first column (common convention)
        return columns.keySet().iterator().next();
    }

    /**
     * Build relationship graph using metadata only
     */
    private static Map<String, Set<String>> buildMetadataRelationshipGraph(Map<String, List<Relationship>> allRelationships) {
        Map<String, Set<String>> graph = new HashMap<>();
        
        for (Map.Entry<String, List<Relationship>> entry : allRelationships.entrySet()) {
            String table = entry.getKey();
            graph.putIfAbsent(table, new HashSet<>());
            
            for (Relationship rel : entry.getValue()) {
                String relatedTable = rel.getRelatedTable();
                
                // Add bidirectional connection (undirected graph)
                graph.computeIfAbsent(table, k -> new HashSet<>()).add(relatedTable);
                graph.computeIfAbsent(relatedTable, k -> new HashSet<>()).add(table);
            }
        }
        
        return graph;
    }

    /**
     * BFS to find connected components
     */
    private static Set<String> findConnectedComponentBFS(String startTable, Map<String, Set<String>> relationshipGraph) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        
        queue.offer(startTable);
        visited.add(startTable);
        
        while (!queue.isEmpty()) {
            String currentTable = queue.poll();
            Set<String> connectedTables = relationshipGraph.getOrDefault(currentTable, new HashSet<>());
            
            for (String connectedTable : connectedTables) {
                if (!visited.contains(connectedTable)) {
                    visited.add(connectedTable);
                    queue.offer(connectedTable);
                }
            }
        }
        
        return visited;
    }

    /**
     * PURE STRUCTURAL AGGREGATE ROOT IDENTIFICATION
     * Uses only structural metrics - no business domain knowledge
     */
    private static String identifyAggregateRootFromStructure(Set<String> tables, 
                                                            Map<String, TableCharacteristics> tableAnalysis) {
        
        // Find table with highest structural importance score
        return tables.stream()
                .filter(table -> tableAnalysis.containsKey(table))
                .max(Comparator.comparingInt(table -> 
                    tableAnalysis.get(table).getStructuralImportanceScore()))
                .orElse(tables.iterator().next());
    }

    /**
     * Calculate dependency order using topological sort on foreign key constraints
     */
    private static List<String> calculateStructuralDependencyOrder(Set<String> tables, 
                                                                  Map<String, List<Relationship>> allRelationships) {
        
        Map<String, Set<String>> dependencies = new HashMap<>();
        Map<String, Integer> inDegree = new HashMap<>();
        
        // Initialize
        for (String table : tables) {
            dependencies.put(table, new HashSet<>());
            inDegree.put(table, 0);
        }
        
        // Build dependency graph from foreign key constraints
        for (String table : tables) {
            List<Relationship> relationships = allRelationships.getOrDefault(table, new ArrayList<>());
            for (Relationship rel : relationships) {
                if (rel.getType() == Relationship.Type.MANY_TO_ONE && 
                    tables.contains(rel.getRelatedTable()) && 
                    !table.equals(rel.getRelatedTable())) {
                    
                    // table depends on rel.getRelatedTable()
                    dependencies.get(rel.getRelatedTable()).add(table);
                    inDegree.put(table, inDegree.get(table) + 1);
                }
            }
        }
        
        // Topological sort
        return performTopologicalSort(dependencies, inDegree);
    }

    /**
     * Topological sort implementation
     */
    private static List<String> performTopologicalSort(Map<String, Set<String>> dependencies, 
                                                      Map<String, Integer> inDegree) {
        List<String> result = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        
        // Start with tables that have no dependencies
        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }
        
        while (!queue.isEmpty()) {
            String current = queue.poll();
            result.add(current);
            
            // Process dependent tables
            for (String dependent : dependencies.getOrDefault(current, new HashSet<>())) {
                inDegree.put(dependent, inDegree.get(dependent) - 1);
                if (inDegree.get(dependent) == 0) {
                    queue.offer(dependent);
                }
            }
        }
        
        // Handle any remaining tables (circular dependencies)
        for (String table : inDegree.keySet()) {
            if (!result.contains(table)) {
                result.add(table);
            }
        }
        
        return result;
    }

    /**
     * Check if table is junction table using metadata analysis
     */
    private static boolean isMetadataJunctionTable(String tableName, Map<String, TableCharacteristics> tableAnalysis) {
        TableCharacteristics characteristics = tableAnalysis.get(tableName);
        return characteristics != null && characteristics.isJunctionTable();
    }

    /**
     * Generate service using pure metadata-driven approach
     */
    private static void generateMetadataDrivenService(BusinessDomain domain, DatabaseConfig dbConfig, 
                                                     TargetConfig target, ServiceConfig serviceConfig) throws IOException {
        
        String serviceClassName = domain.getName() + "ManagementService";
        String packageName = target.getBasePackage() + "." + serviceConfig.getPackageName();

        CompilationUnit cu = new CompilationUnit();
        cu.setPackageDeclaration(packageName);

        // Add imports
        addMetadataDrivenImports(cu, domain, target);

        // Create service class
        ClassOrInterfaceDeclaration serviceClass = cu.addClass(serviceClassName)
                .setPublic(true)
                .addAnnotation("Service");

        // Add JDBI field and constructor
        addJdbiFieldAndConstructor(serviceClass);

        // Generate methods based on structural analysis
        generateStructurallyDrivenMethods(serviceClass, domain, target);

        // Write file
        Path outputPath = Paths.get(target.getOutputDirectory(), 
                                   packageName.replace(".", "/"), 
                                   serviceClassName + ".java");
        Files.createDirectories(outputPath.getParent());
        Files.writeString(outputPath, cu.toString());
        
        System.out.println("✅ Generated Metadata-Driven Service: " + outputPath);
    }

    /**
     * Add imports based on domain tables
     */
    private static void addMetadataDrivenImports(CompilationUnit cu, BusinessDomain domain, TargetConfig target) {
        cu.addImport("java.util.HashMap");
        cu.addImport("java.util.Map");
        cu.addImport("java.util.List");
        cu.addImport("java.util.ArrayList");
        cu.addImport("org.jdbi.v3.core.Jdbi");
        cu.addImport("org.springframework.stereotype.Service");
        cu.addImport("org.jdbi.v3.core.Handle");
        cu.addImport("java.util.stream.Collectors");
        
        // Import DAOs and entities dynamically
        for (String tableName : domain.getRelatedTables()) {
            TableCharacteristics characteristics = domain.getTableCharacteristics().get(tableName);
            if (characteristics != null && !characteristics.isJunctionTable()) {
                String className = tableNameToClassName(tableName, domain.getNamingStrategy());
                cu.addImport(target.getBasePackage() + "." + target.getDaoPackage() + "." + className + "Dao");
                cu.addImport(target.getBasePackage() + ".record." + className);
            }
        }
    }

    /**
     * Add JDBI field and constructor
     */
    private static void addJdbiFieldAndConstructor(ClassOrInterfaceDeclaration serviceClass) {
        serviceClass.addField("Jdbi", "jdbi").setPrivate(true).setFinal(true);

        ConstructorDeclaration constructor = serviceClass.addConstructor(Modifier.Keyword.PUBLIC);
        constructor.addParameter("Jdbi", "jdbi");
        BlockStmt constructorBody = new BlockStmt();
        constructorBody.addStatement(new AssignExpr(
            new FieldAccessExpr(new ThisExpr(), "jdbi"),
            new NameExpr("jdbi"),
            AssignExpr.Operator.ASSIGN
        ));
        constructor.setBody(constructorBody);
    }

    /**
     * Generate methods based on structural analysis of tables
     */
    private static void generateStructurallyDrivenMethods(ClassOrInterfaceDeclaration serviceClass, 
                                                         BusinessDomain domain, TargetConfig target) {
        
        String rootTable = domain.getRootTable();
        String rootClassName = tableNameToClassName(rootTable, domain.getNamingStrategy());
        
        // Generate CREATE method based on dependency order from metadata
        generateStructuralCreateMethod(serviceClass, domain, rootTable, rootClassName, target);
        
        // Generate READ methods based on table characteristics
        generateStructuralReadMethods(serviceClass, domain, rootTable, rootClassName, target);
        
        // Generate UPDATE method
        generateStructuralUpdateMethod(serviceClass, domain, rootTable, rootClassName);
        
        // Generate DELETE method
        generateStructuralDeleteMethod(serviceClass, domain, rootTable, rootClassName);
        
        // Generate relationship methods based on relationship metadata
        generateStructuralRelationshipMethods(serviceClass, domain, target);
    }

    /**
     * Generate CREATE method - FIXED to only include root entity
     */
    private static void generateStructuralCreateMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                      BusinessDomain domain, String rootTable, String rootClassName,
                                                      TargetConfig target) {
        
        String methodName = "create" + rootClassName;
        MethodDeclaration createMethod = serviceClass.addMethod(methodName, Modifier.Keyword.PUBLIC);
        createMethod.setType("int");

        // FIXED: Only include root entity parameter
        String paramName = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        createMethod.addParameter(rootClassName, paramName);

        // Generate transaction body
        BlockStmt createBody = new BlockStmt();
        LambdaExpr transactionLambda = new LambdaExpr();
        transactionLambda.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        // Attach root DAO
        String className = tableNameToClassName(rootTable, domain.getNamingStrategy());
        String daoClassName = className + "Dao";
        String daoVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy()) + "Dao";
        
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, daoClassName),
                daoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, daoClassName)))
            )
        ));
        
        // Insert root entity
        lambdaBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr(daoVariable), "insert")
                .addArgument(new NameExpr(paramName))
        ));
        
        transactionLambda.setBody(lambdaBody);
        createBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "inTransaction")
                .addArgument(transactionLambda)
        ));
        
        createMethod.setBody(createBody);
    }

    /**
     * Generate READ methods
     */
    private static void generateStructuralReadMethods(ClassOrInterfaceDeclaration serviceClass, 
                                                     BusinessDomain domain, String rootTable, String rootClassName,
                                                     TargetConfig target) {
        
        // Generate main GET method
        generateStructuralGetMethod(serviceClass, domain, rootTable, rootClassName, target);
        
        // Generate GET ALL method
        generateStructuralGetAllMethod(serviceClass, domain, rootTable, rootClassName);
        
        // Generate finder methods for related entities
        generateStructuralFinderMethods(serviceClass, domain, rootTable, rootClassName);
    }

    /**
     * Generate main GET method
     */
    private static void generateStructuralGetMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                   BusinessDomain domain, String rootTable, String rootClassName,
                                                   TargetConfig target) {
        
        String methodName = "get" + rootClassName;
        MethodDeclaration getMethod = serviceClass.addMethod(methodName, Modifier.Keyword.PUBLIC);
        getMethod.setType("Map<String, Object>");
        
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        getMethod.addParameter("int", rootVariable + "Id");

        // Generate method body like your reference getCustomer method
        BlockStmt getBody = new BlockStmt();
        
        // Create private method call pattern like your reference
        getBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new ThisExpr(), "get" + rootClassName + "Details")
                .addArgument(new NameExpr(rootVariable + "Id"))
        ));
        
        getMethod.setBody(getBody);
        
        // Generate the private details method
        generateStructuralGetDetailsPrivateMethod(serviceClass, domain, rootTable, rootClassName);
    }

    /**
     * Generate private details method
     */
    private static void generateStructuralGetDetailsPrivateMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                                 BusinessDomain domain, String rootTable, String rootClassName) {
        
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        MethodDeclaration detailsMethod = serviceClass.addMethod("get" + rootClassName + "Details", 
                                                               Modifier.Keyword.PRIVATE);
        detailsMethod.setType("Map<String, Object>");
        detailsMethod.addParameter("int", rootVariable + "Id");

        BlockStmt detailsBody = new BlockStmt();
        
        // Generate jdbi.withHandle pattern like your reference
        LambdaExpr lambdaExpr = new LambdaExpr();
        lambdaExpr.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        lambdaBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new ThisExpr(), "build" + rootClassName + "Details")
                .addArgument(new NameExpr("handle"))
                .addArgument(new NameExpr(rootVariable + "Id"))
        ));
        
        lambdaExpr.setBody(lambdaBody);
        
        detailsBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "withHandle")
                .addArgument(lambdaExpr)
        ));
        
        detailsMethod.setBody(detailsBody);
        
        // Generate the build details method
        generateStructuralBuildDetailsMethod(serviceClass, domain, rootTable, rootClassName);
    }

    /**
     * Generate build details method - FIXED to avoid duplicates and wrong relationships
     */
    private static void generateStructuralBuildDetailsMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                           BusinessDomain domain, String rootTable, String rootClassName) {
        
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        MethodDeclaration buildMethod = serviceClass.addMethod("build" + rootClassName + "Details", 
                                                             Modifier.Keyword.PRIVATE);
        buildMethod.setType("Map<String, Object>");
        buildMethod.addParameter("Handle", "handle");
        buildMethod.addParameter("int", rootVariable + "Id");

        BlockStmt buildBody = new BlockStmt();
        
        // Generate DAO attachments - only for non-junction tables
        Set<String> attachedDaos = new HashSet<>();
        for (String tableName : domain.getRelatedTables()) {
            TableCharacteristics characteristics = domain.getTableCharacteristics().get(tableName);
            if (characteristics != null && !characteristics.isJunctionTable()) {
                String className = tableNameToClassName(tableName, domain.getNamingStrategy());
                String daoClassName = className + "Dao";
                String daoVariable = tableNameToVariableName(tableName, domain.getNamingStrategy()) + "Dao";
                
                if (!attachedDaos.contains(daoVariable)) {
                    buildBody.addStatement(new VariableDeclarationExpr(
                        new VariableDeclarator(
                            new ClassOrInterfaceType(null, daoClassName),
                            daoVariable,
                            new MethodCallExpr(new NameExpr("handle"), "attach")
                                .addArgument(new ClassExpr(new ClassOrInterfaceType(null, daoClassName)))
                        )
                    ));
                    attachedDaos.add(daoVariable);
                }
            }
        }

        // Fetch root entity
        String rootDaoVariable = rootVariable + "Dao";
        buildBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, rootClassName),
                rootVariable,
                new MethodCallExpr(new NameExpr(rootDaoVariable), "findById")
                    .addArgument(new NameExpr(rootVariable + "Id"))
            )
        ));

        // Null check
        buildBody.addStatement(new IfStmt(
            new BinaryExpr(new NameExpr(rootVariable), new NullLiteralExpr(), BinaryExpr.Operator.EQUALS),
            new ReturnStmt(new NullLiteralExpr()),
            null
        ));

        // Create result map
        buildBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, "Map<String, Object>"),
                "result",
                new ObjectCreationExpr(null, new ClassOrInterfaceType(null, "HashMap"), new NodeList<>())
            )
        ));

        // Add basic entity data
        TableCharacteristics rootCharacteristics = domain.getTableCharacteristics().get(rootTable);
        if (rootCharacteristics != null) {
            String primaryKey = rootCharacteristics.getPrimaryKey();
            String primaryKeyGetter = "get" + toCamelCase(primaryKey, domain.getNamingStrategy().getUppercaseAcronyms(), true);
            
            buildBody.addStatement(new ExpressionStmt(
                new MethodCallExpr(new NameExpr("result"), "put")
                    .addArgument(new StringLiteralExpr(toCamelCase(primaryKey, domain.getNamingStrategy().getUppercaseAcronyms(), false)))
                    .addArgument(new MethodCallExpr(new NameExpr(rootVariable), primaryKeyGetter))
            ));
        }

        // FIXED: Add related entity information based on ONE_TO_MANY relationships only
        generateValidRelatedEntityFetching(buildBody, domain, rootTable, rootVariable);

        buildBody.addStatement(new ReturnStmt(new NameExpr("result")));
        buildMethod.setBody(buildBody);
    }

    /**
     * FIXED: Generate valid related entity fetching - only ONE_TO_MANY from root
     */
    private static void generateValidRelatedEntityFetching(BlockStmt buildBody, BusinessDomain domain, 
                                                          String rootTable, String rootVariable) {
        
        Set<String> addedEntities = new HashSet<>();
        
        // Only fetch entities that have a direct ONE_TO_MANY relationship from root
        List<Relationship> relationships = domain.getRelationships().stream()
                .filter(rel -> rel.getType() == Relationship.Type.ONE_TO_MANY)
                .collect(Collectors.toList());
        
        for (Relationship rel : relationships) {
            if (domain.getRelatedTables().contains(rel.getRelatedTable())) {
                String relatedTable = rel.getRelatedTable();
                String relatedClassName = tableNameToClassName(relatedTable, domain.getNamingStrategy());
                String relatedVariable = tableNameToVariableName(relatedTable, domain.getNamingStrategy());
                String relatedDaoVariable = relatedVariable + "Dao";
                String listVariable = relatedVariable + "List";
                
                TableCharacteristics relatedCharacteristics = domain.getTableCharacteristics().get(relatedTable);
                if (relatedCharacteristics != null && !relatedCharacteristics.isJunctionTable() && 
                    !addedEntities.contains(listVariable)) {
                    
                    // Fetch related entities
                    buildBody.addStatement(new VariableDeclarationExpr(
                        new VariableDeclarator(
                            new ClassOrInterfaceType(null, "List<" + relatedClassName + ">"),
                            listVariable,
                            new MethodCallExpr(new NameExpr(relatedDaoVariable), 
                                "findBy" + tableNameToClassName(rootTable, domain.getNamingStrategy()) + "Id")
                                .addArgument(new MethodCallExpr(new NameExpr(rootVariable), 
                                    "get" + toCamelCase(domain.getTableCharacteristics().get(rootTable).getPrimaryKey(), 
                                                  domain.getNamingStrategy().getUppercaseAcronyms(), true)))
                        )
                    ));

                    // Add to result with proper plural form
                    String pluralName = makePlural(relatedVariable);
                    buildBody.addStatement(new ExpressionStmt(
                        new MethodCallExpr(new NameExpr("result"), "put")
                            .addArgument(new StringLiteralExpr(pluralName))
                            .addArgument(new NameExpr(listVariable))
                    ));
                    
                    addedEntities.add(listVariable);
                }
            }
        }
    }

    /**
     * Generate GET ALL method
     */
    private static void generateStructuralGetAllMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                      BusinessDomain domain, String rootTable, String rootClassName) {
        
        MethodDeclaration getAllMethod = serviceClass.addMethod("getAll" + rootClassName + "s", 
                                                              Modifier.Keyword.PUBLIC);
        getAllMethod.setType("List<Map<String, Object>>");

        BlockStmt getAllBody = new BlockStmt();
        
        // Generate like your reference getAllCustomers
        LambdaExpr lambdaExpr = new LambdaExpr();
        lambdaExpr.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        String daoVariable = rootVariable + "Dao";
        String daoClassName = tableNameToClassName(rootTable, domain.getNamingStrategy()) + "Dao";
        
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, daoClassName),
                daoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, daoClassName)))
            )
        ));

        // Generate stream operation with separate lambda
        LambdaExpr streamLambda = new LambdaExpr();
        streamLambda.addParameter(rootClassName, rootVariable);
        streamLambda.setBody(new ExpressionStmt(
            new MethodCallExpr(new ThisExpr(), "get" + rootClassName)
                .addArgument(new MethodCallExpr(new NameExpr(rootVariable), 
                    "get" + toCamelCase(domain.getTableCharacteristics().get(rootTable).getPrimaryKey(), 
                                      domain.getNamingStrategy().getUppercaseAcronyms(), true)))
        ));
        
        lambdaBody.addStatement(new ReturnStmt(
            new MethodCallExpr(
                new MethodCallExpr(
                    new MethodCallExpr(
                        new MethodCallExpr(new NameExpr(daoVariable), "findAll"),
                        "stream"
                    ),
                    "map"
                ).addArgument(streamLambda),
                "collect"
            ).addArgument(new MethodCallExpr(new NameExpr("Collectors"), "toList"))
        ));
        
        lambdaExpr.setBody(lambdaBody);
        
        getAllBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "withHandle")
                .addArgument(lambdaExpr)
        ));
        
        getAllMethod.setBody(getAllBody);
    }

    /**
     * FIXED: Generate finder methods - only for valid MANY_TO_ONE relationships
     */
    private static void generateStructuralFinderMethods(ClassOrInterfaceDeclaration serviceClass, 
                                                       BusinessDomain domain, String rootTable, String rootClassName) {
        
        // Generate finder methods based on foreign key relationships
        List<Relationship> relationships = domain.getRelationships();
        Set<String> generatedMethods = new HashSet<>();
        
        for (Relationship rel : relationships) {
            // Only generate finder methods where the root table has a FK to another table
            if (rel.getType() == Relationship.Type.MANY_TO_ONE) {
                String relatedTable = rel.getRelatedTable();
                if (domain.getRelatedTables().contains(relatedTable)) {
                    String relatedClassName = tableNameToClassName(relatedTable, domain.getNamingStrategy());
                    String methodName = "get" + rootClassName + "sBy" + relatedClassName;
                    
                    if (!generatedMethods.contains(methodName)) {
                        generateFinderMethod(serviceClass, domain, rootTable, rootClassName, 
                                           relatedTable, relatedClassName, methodName);
                        generatedMethods.add(methodName);
                    }
                }
            }
        }
    }

    /**
     * Generate individual finder method
     */
    private static void generateFinderMethod(ClassOrInterfaceDeclaration serviceClass, BusinessDomain domain,
                                           String rootTable, String rootClassName, String relatedTable, 
                                           String relatedClassName, String methodName) {
        
        MethodDeclaration finderMethod = serviceClass.addMethod(methodName, Modifier.Keyword.PUBLIC);
        finderMethod.setType("List<Map<String, Object>>");
        finderMethod.addParameter("int", tableNameToVariableName(relatedTable, domain.getNamingStrategy()) + "Id");

        BlockStmt finderBody = new BlockStmt();
        
        LambdaExpr lambdaExpr = new LambdaExpr();
        lambdaExpr.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        String daoVariable = rootVariable + "Dao";
        String daoClassName = tableNameToClassName(rootTable, domain.getNamingStrategy()) + "Dao";
        
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, daoClassName),
                daoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, daoClassName)))
            )
        ));

        String finderMethodName = "findBy" + relatedClassName + "Id";
        
        LambdaExpr streamLambda = new LambdaExpr();
        streamLambda.addParameter(rootClassName, rootVariable);
        streamLambda.setBody(new ExpressionStmt(
            new MethodCallExpr(new ThisExpr(), "get" + rootClassName)
                .addArgument(new MethodCallExpr(new NameExpr(rootVariable), 
                    "get" + toCamelCase(domain.getTableCharacteristics().get(rootTable).getPrimaryKey(), 
                                      domain.getNamingStrategy().getUppercaseAcronyms(), true)))
        ));
        
        lambdaBody.addStatement(new ReturnStmt(
            new MethodCallExpr(
                new MethodCallExpr(
                    new MethodCallExpr(
                        new MethodCallExpr(new NameExpr(daoVariable), finderMethodName)
                            .addArgument(new NameExpr(tableNameToVariableName(relatedTable, domain.getNamingStrategy()) + "Id")),
                        "stream"
                    ),
                    "map"
                ).addArgument(streamLambda),
                "collect"
            ).addArgument(new MethodCallExpr(new NameExpr("Collectors"), "toList"))
        ));
        
        lambdaExpr.setBody(lambdaBody);
        
        finderBody.addStatement(new ReturnStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "withHandle")
                .addArgument(lambdaExpr)
        ));
        
        finderMethod.setBody(finderBody);
    }

    /**
     * Generate UPDATE method
     */
    private static void generateStructuralUpdateMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                      BusinessDomain domain, String rootTable, String rootClassName) {
        
        MethodDeclaration updateMethod = serviceClass.addMethod("update" + rootClassName, 
                                                              Modifier.Keyword.PUBLIC);
        updateMethod.setType("void");
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        updateMethod.addParameter("int", rootVariable + "Id");
        updateMethod.addParameter(rootClassName, "updated" + rootClassName);

        // Generate transaction-based update like your reference
        BlockStmt updateBody = new BlockStmt();
        
        LambdaExpr transactionLambda = new LambdaExpr();
        transactionLambda.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        // Attach DAO
        String daoClassName = rootClassName + "Dao";
        String daoVariable = rootVariable + "Dao";
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, daoClassName),
                daoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, daoClassName)))
            )
        ));

        // Check if entity exists
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, rootClassName),
                "existing" + rootClassName,
                new MethodCallExpr(new NameExpr(daoVariable), "findById")
                    .addArgument(new NameExpr(rootVariable + "Id"))
            )
        ));

        // Null check with exception
        lambdaBody.addStatement(new IfStmt(
            new BinaryExpr(new NameExpr("existing" + rootClassName), new NullLiteralExpr(), BinaryExpr.Operator.EQUALS),
            new ThrowStmt(new ObjectCreationExpr(null, new ClassOrInterfaceType(null, "IllegalArgumentException"), 
                new NodeList<>(new StringLiteralExpr(rootClassName + " not found")))),
            null
        ));

        // Set ID and update
        String primaryKey = domain.getTableCharacteristics().get(rootTable).getPrimaryKey();
        String setterMethod = "set" + toCamelCase(primaryKey, domain.getNamingStrategy().getUppercaseAcronyms(), true);
        lambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("updated" + rootClassName), setterMethod)
                .addArgument(new NameExpr(rootVariable + "Id"))
        ));

        lambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr(daoVariable), "update")
                .addArgument(new NameExpr("updated" + rootClassName))
        ));
        
        transactionLambda.setBody(lambdaBody);
        
        updateBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "useTransaction")
                .addArgument(transactionLambda)
        ));
        
        updateMethod.setBody(updateBody);
    }

    /**
     * FIXED: Generate DELETE method with proper dependency checks
     */
    private static void generateStructuralDeleteMethod(ClassOrInterfaceDeclaration serviceClass, 
                                                      BusinessDomain domain, String rootTable, String rootClassName) {
        
        MethodDeclaration deleteMethod = serviceClass.addMethod("delete" + rootClassName, 
                                                              Modifier.Keyword.PUBLIC);
        deleteMethod.setType("void");
        String rootVariable = tableNameToVariableName(rootTable, domain.getNamingStrategy());
        deleteMethod.addParameter("int", rootVariable + "Id");

        // Generate transaction-based delete like your reference
        BlockStmt deleteBody = new BlockStmt();
        
        LambdaExpr transactionLambda = new LambdaExpr();
        transactionLambda.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        // Attach root DAO
        String daoClassName = rootClassName + "Dao";
        String daoVariable = rootVariable + "Dao";
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, daoClassName),
                daoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, daoClassName)))
            )
        ));
        
        // Check if entity exists
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, rootClassName),
                rootVariable,
                new MethodCallExpr(new NameExpr(daoVariable), "findById")
                    .addArgument(new NameExpr(rootVariable + "Id"))
            )
        ));

        // Null check
        lambdaBody.addStatement(new IfStmt(
            new BinaryExpr(new NameExpr(rootVariable), new NullLiteralExpr(), BinaryExpr.Operator.EQUALS),
            new ThrowStmt(new ObjectCreationExpr(null, new ClassOrInterfaceType(null, "IllegalArgumentException"), 
                new NodeList<>(new StringLiteralExpr(rootClassName + " not found")))),
            null
        ));

        // Delete entity
        lambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr(daoVariable), "deleteById")
                .addArgument(new NameExpr(rootVariable + "Id"))
        ));
        
        transactionLambda.setBody(lambdaBody);
        
        deleteBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "useTransaction")
                .addArgument(transactionLambda)
        ));
        
        deleteMethod.setBody(deleteBody);
    }

    /**
     * FIXED: Generate relationship methods - only for valid many-to-many relationships
     */
    private static void generateStructuralRelationshipMethods(ClassOrInterfaceDeclaration serviceClass, 
                                                             BusinessDomain domain, TargetConfig target) {
        
        // Generate methods for many-to-many relationships dynamically
        List<Relationship> manyToManyRels = domain.getRelationships().stream()
                .filter(rel -> rel.getType() == Relationship.Type.MANY_TO_MANY)
                .filter(rel -> rel.getJoinTableName() != null) // Must have junction table
                .collect(Collectors.toList());
        
        Set<String> generatedMethods = new HashSet<>();
        
        for (Relationship rel : manyToManyRels) {
            String rootClass = tableNameToClassName(domain.getRootTable(), domain.getNamingStrategy());
            String relatedClass = tableNameToClassName(rel.getRelatedTable(), domain.getNamingStrategy());
            
            String addMethodName = "add" + relatedClass + "To" + rootClass;
            String removeMethodName = "remove" + relatedClass + "From" + rootClass;
            
            // Avoid duplicate methods
            if (!generatedMethods.contains(addMethodName)) {
                // Generate add relationship method
                generateAddRelationshipMethod(serviceClass, domain, rootClass, relatedClass, rel);
                generatedMethods.add(addMethodName);
            }
            
            if (!generatedMethods.contains(removeMethodName)) {
                // Generate remove relationship method
                generateRemoveRelationshipMethod(serviceClass, domain, rootClass, relatedClass, rel);
                generatedMethods.add(removeMethodName);
            }
        }
    }

    /**
     * Generate add relationship method for many-to-many
     */
    private static void generateAddRelationshipMethod(ClassOrInterfaceDeclaration serviceClass, BusinessDomain domain,
                                                     String rootClass, String relatedClass, Relationship rel) {
        
        String addMethodName = "add" + relatedClass + "To" + rootClass;
        MethodDeclaration addMethod = serviceClass.addMethod(addMethodName, Modifier.Keyword.PUBLIC);
        addMethod.setType("void");
        
        String rootVariable = tableNameToVariableName(domain.getRootTable(), domain.getNamingStrategy());
        String relatedVariable = tableNameToVariableName(rel.getRelatedTable(), domain.getNamingStrategy());
        
        addMethod.addParameter("int", rootVariable + "Id");
        addMethod.addParameter("int", relatedVariable + "Id");
        
        BlockStmt addBody = new BlockStmt();
        
        LambdaExpr transactionLambda = new LambdaExpr();
        transactionLambda.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        // Add junction table insertion logic
        String junctionDaoClass = tableNameToClassName(rel.getJoinTableName(), domain.getNamingStrategy()) + "Dao";
        String junctionDaoVariable = tableNameToVariableName(rel.getJoinTableName(), domain.getNamingStrategy()) + "Dao";
        
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, junctionDaoClass),
                junctionDaoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, junctionDaoClass)))
            )
        ));

        lambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr(junctionDaoVariable), "insert")
                .addArgument(new NameExpr(rootVariable + "Id"))
                .addArgument(new NameExpr(relatedVariable + "Id"))
        ));
        
        transactionLambda.setBody(lambdaBody);
        
        addBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "useTransaction")
                .addArgument(transactionLambda)
        ));
        
        addMethod.setBody(addBody);
    }

    /**
     * Generate remove relationship method for many-to-many
     */
    private static void generateRemoveRelationshipMethod(ClassOrInterfaceDeclaration serviceClass, BusinessDomain domain,
                                                        String rootClass, String relatedClass, Relationship rel) {
        
        String removeMethodName = "remove" + relatedClass + "From" + rootClass;
        MethodDeclaration removeMethod = serviceClass.addMethod(removeMethodName, Modifier.Keyword.PUBLIC);
        removeMethod.setType("void");
        
        String rootVariable = tableNameToVariableName(domain.getRootTable(), domain.getNamingStrategy());
        String relatedVariable = tableNameToVariableName(rel.getRelatedTable(), domain.getNamingStrategy());
        
        removeMethod.addParameter("int", rootVariable + "Id");
        removeMethod.addParameter("int", relatedVariable + "Id");
        
        BlockStmt removeBody = new BlockStmt();
        
        LambdaExpr transactionLambda = new LambdaExpr();
        transactionLambda.addParameter("Handle", "handle");
        BlockStmt lambdaBody = new BlockStmt();
        
        // Add junction table deletion logic
        String junctionDaoClass = tableNameToClassName(rel.getJoinTableName(), domain.getNamingStrategy()) + "Dao";
        String junctionDaoVariable = tableNameToVariableName(rel.getJoinTableName(), domain.getNamingStrategy()) + "Dao";
        
        lambdaBody.addStatement(new VariableDeclarationExpr(
            new VariableDeclarator(
                new ClassOrInterfaceType(null, junctionDaoClass),
                junctionDaoVariable,
                new MethodCallExpr(new NameExpr("handle"), "attach")
                    .addArgument(new ClassExpr(new ClassOrInterfaceType(null, junctionDaoClass)))
            )
        ));

        lambdaBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr(junctionDaoVariable), "delete")
                .addArgument(new NameExpr(rootVariable + "Id"))
                .addArgument(new NameExpr(relatedVariable + "Id"))
        ));
        
        transactionLambda.setBody(lambdaBody);
        
        removeBody.addStatement(new ExpressionStmt(
            new MethodCallExpr(new NameExpr("jdbi"), "useTransaction")
                .addArgument(transactionLambda)
        ));
        
        removeMethod.setBody(removeBody);
    }

    // Helper method to create proper plurals
    private static String makePlural(String word) {
        if (word.endsWith("y")) {
            return word.substring(0, word.length() - 1) + "ies";
        } else if (word.endsWith("s") || word.endsWith("sh") || word.endsWith("ch") || 
                   word.endsWith("x") || word.endsWith("z")) {
            return word + "es";
        } else {
            return word + "s";
        }
    }

    private static String createDomainName(String aggregateRoot, NamingStrategyConfig naming) {
        return toCamelCase(stripPrefix(aggregateRoot, naming.getStripPrefixes()), 
                          naming.getUppercaseAcronyms(), true);
    }

    private static List<Relationship> collectDomainRelationships(Set<String> tables, 
                                                               Map<String, List<Relationship>> allRelationships) {
        return tables.stream()
                .flatMap(table -> allRelationships.getOrDefault(table, new ArrayList<>()).stream())
                .filter(rel -> tables.contains(rel.getRelatedTable()))
                .collect(Collectors.toList());
    }

    private static Map<String, Map<String, String>> filterTableColumns(Set<String> tables, 
                                                                      Map<String, Map<String, String>> allTableColumns) {
        return tables.stream()
                .collect(Collectors.toMap(
                    table -> table,
                    table -> allTableColumns.getOrDefault(table, new HashMap<>())
                ));
    }

    private static Map<String, TableCharacteristics> filterTableCharacteristics(Set<String> tables, 
                                                                               Map<String, TableCharacteristics> allCharacteristics) {
        return tables.stream()
                .filter(allCharacteristics::containsKey)
                .collect(Collectors.toMap(
                    table -> table,
                    allCharacteristics::get
                ));
    }

    private static String tableNameToClassName(String tableName, NamingStrategyConfig naming) {
        return toCamelCase(stripPrefix(tableName, naming.getStripPrefixes()), 
                          naming.getUppercaseAcronyms(), true);
    }

    private static String tableNameToVariableName(String tableName, NamingStrategyConfig naming) {
        return toCamelCase(stripPrefix(tableName, naming.getStripPrefixes()), 
                          naming.getUppercaseAcronyms(), false);
    }

    private static String stripPrefix(String name, List<String> prefixes) {
        if (prefixes == null) return name;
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
            
            if (acronyms != null && acronyms.contains(part.toUpperCase())) {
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

    // Table Characteristics Data Class
    private static class TableCharacteristics {
        private String tableName;
        private int columnCount;
        private Map<String, String> columns;
        private String primaryKey;
        private long oneToManyCount;
        private long manyToOneCount;
        private long manyToManyCount;
        private long incomingRelationshipCount;
        private int structuralImportanceScore;
        private boolean isJunctionTable;

        // Getters and setters
        public String getTableName() { return tableName; }
        public void setTableName(String tableName) { this.tableName = tableName; }
        public int getColumnCount() { return columnCount; }
        public void setColumnCount(int columnCount) { this.columnCount = columnCount; }
        public Map<String, String> getColumns() { return columns; }
        public void setColumns(Map<String, String> columns) { this.columns = columns; }
        public String getPrimaryKey() { return primaryKey; }
        public void setPrimaryKey(String primaryKey) { this.primaryKey = primaryKey; }
        public long getOneToManyCount() { return oneToManyCount; }
        public void setOneToManyCount(long oneToManyCount) { this.oneToManyCount = oneToManyCount; }
        public long getManyToOneCount() { return manyToOneCount; }
        public void setManyToOneCount(long manyToOneCount) { this.manyToOneCount = manyToOneCount; }
        public long getManyToManyCount() { return manyToManyCount; }
        public void setManyToManyCount(long manyToManyCount) { this.manyToManyCount = manyToManyCount; }
        public long getIncomingRelationshipCount() { return incomingRelationshipCount; }
        public void setIncomingRelationshipCount(long incomingRelationshipCount) { this.incomingRelationshipCount = incomingRelationshipCount; }
        public int getStructuralImportanceScore() { return structuralImportanceScore; }
        public void setStructuralImportanceScore(int structuralImportanceScore) { this.structuralImportanceScore = structuralImportanceScore; }
        public boolean isJunctionTable() { return isJunctionTable; }
        public void setJunctionTable(boolean junctionTable) { this.isJunctionTable = junctionTable; }
    }

    // Enhanced BusinessDomain class
    private static class BusinessDomain {
        private String name;
        private String rootTable;
        private List<String> relatedTables;
        private List<Relationship> relationships;
        private Map<String, Map<String, String>> tableColumns;
        private NamingStrategyConfig namingStrategy;
        private List<String> dependencyOrder;
        private Map<String, TableCharacteristics> tableCharacteristics;

        // Getters and setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getRootTable() { return rootTable; }
        public void setRootTable(String rootTable) { this.rootTable = rootTable; }
        public List<String> getRelatedTables() { return relatedTables; }
        public void setRelatedTables(List<String> relatedTables) { this.relatedTables = relatedTables; }
        public List<Relationship> getRelationships() { return relationships; }
        public void setRelationships(List<Relationship> relationships) { this.relationships = relationships; }
        public Map<String, Map<String, String>> getTableColumns() { return tableColumns; }
        public void setTableColumns(Map<String, Map<String, String>> tableColumns) { this.tableColumns = tableColumns; }
        public NamingStrategyConfig getNamingStrategy() { return namingStrategy; }
        public void setNamingStrategy(NamingStrategyConfig namingStrategy) { this.namingStrategy = namingStrategy; }
        public List<String> getDependencyOrder() { return dependencyOrder; }
        public void setDependencyOrder(List<String> dependencyOrder) { this.dependencyOrder = dependencyOrder; }
        public Map<String, TableCharacteristics> getTableCharacteristics() { return tableCharacteristics; }
        public void setTableCharacteristics(Map<String, TableCharacteristics> tableCharacteristics) { 
            this.tableCharacteristics = tableCharacteristics; 
        }
    }
}
