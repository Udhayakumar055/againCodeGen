package com.bsit.codegeneration.config;

public class ServiceConfig {
    private boolean generate = true;
    private String packageName = "service";
    private boolean generateTransactions = true;
    private boolean generateRelationshipMethods = true;
    private boolean generateValidation = true;
    private boolean generateErrorHandling = true;
    private String baseServiceClass = null;
    private boolean generateComplexQueries = false;
    private boolean generateBulkOperations = false;

    // Default constructor
    public ServiceConfig() {}

    // Getters and Setters
    public boolean isGenerate() {
        return generate;
    }

    public void setGenerate(boolean generate) {
        this.generate = generate;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public boolean isGenerateTransactions() {
        return generateTransactions;
    }

    public void setGenerateTransactions(boolean generateTransactions) {
        this.generateTransactions = generateTransactions;
    }

    public boolean isGenerateRelationshipMethods() {
        return generateRelationshipMethods;
    }

    public void setGenerateRelationshipMethods(boolean generateRelationshipMethods) {
        this.generateRelationshipMethods = generateRelationshipMethods;
    }

    public boolean isGenerateValidation() {
        return generateValidation;
    }

    public void setGenerateValidation(boolean generateValidation) {
        this.generateValidation = generateValidation;
    }

    public boolean isGenerateErrorHandling() {
        return generateErrorHandling;
    }

    public void setGenerateErrorHandling(boolean generateErrorHandling) {
        this.generateErrorHandling = generateErrorHandling;
    }

    public String getBaseServiceClass() {
        return baseServiceClass;
    }

    public void setBaseServiceClass(String baseServiceClass) {
        this.baseServiceClass = baseServiceClass;
    }

    public boolean isGenerateComplexQueries() {
        return generateComplexQueries;
    }

    public void setGenerateComplexQueries(boolean generateComplexQueries) {
        this.generateComplexQueries = generateComplexQueries;
    }

    public boolean isGenerateBulkOperations() {
        return generateBulkOperations;
    }

    public void setGenerateBulkOperations(boolean generateBulkOperations) {
        this.generateBulkOperations = generateBulkOperations;
    }
}

