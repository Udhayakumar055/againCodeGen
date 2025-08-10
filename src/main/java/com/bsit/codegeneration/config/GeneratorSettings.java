package com.bsit.codegeneration.config;

public class GeneratorSettings {
    private String name;
    private DatabaseConfig database;
    private TargetConfig target;
    private DtoConfig dto;
    private PojoConfig pojo;
    private RecordConfig record;
    private DaoConfig dao;
    private MapperConfig mapper;
    private RepositoryConfig repository;
    private ServiceConfig service; // NEW
    private AdvancedConfig advanced;
    private SqlTemplatesConfig sqlTemplates;
    private LoggingConfig logging;

    // Default constructor
    public GeneratorSettings() {}

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DatabaseConfig getDatabase() {
        return database;
    }

    public void setDatabase(DatabaseConfig database) {
        this.database = database;
    }

    public TargetConfig getTarget() {
        return target;
    }

    public void setTarget(TargetConfig target) {
        this.target = target;
    }

    public DtoConfig getDto() {
        return dto;
    }

    public void setDto(DtoConfig dto) {
        this.dto = dto;
    }

    public PojoConfig getPojo() {
        return pojo;
    }

    public void setPojo(PojoConfig pojo) {
        this.pojo = pojo;
    }

    public RecordConfig getRecord() {
        return record;
    }

    public void setRecord(RecordConfig record) {
        this.record = record;
    }

    public DaoConfig getDao() {
        return dao;
    }

    public void setDao(DaoConfig dao) {
        this.dao = dao;
    }

    public MapperConfig getMapper() {
        return mapper;
    }

    public void setMapper(MapperConfig mapper) {
        this.mapper = mapper;
    }

    public RepositoryConfig getRepository() {
        return repository;
    }

    public void setRepository(RepositoryConfig repository) {
        this.repository = repository;
    }

    public ServiceConfig getService() { // NEW
        return service;
    }

    public void setService(ServiceConfig service) { // NEW
        this.service = service;
    }

    public AdvancedConfig getAdvanced() {
        return advanced;
    }

    public void setAdvanced(AdvancedConfig advanced) {
        this.advanced = advanced;
    }

    public SqlTemplatesConfig getSqlTemplates() {
        return sqlTemplates;
    }

    public void setSqlTemplates(SqlTemplatesConfig sqlTemplates) {
        this.sqlTemplates = sqlTemplates;
    }

    public LoggingConfig getLogging() {
        return logging;
    }

    public void setLogging(LoggingConfig logging) {
        this.logging = logging;
    }
}
