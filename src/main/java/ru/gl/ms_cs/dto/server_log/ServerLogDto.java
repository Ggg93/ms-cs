package ru.gl.ms_cs.dto.server_log;

import java.time.LocalDateTime;

public class ServerLogDto {

    private Long id;
    private String tableName;
    private Long tableId;
    private String fieldName;
    private String oldValue;
    private String newValue;
    private String type;
    private LocalDateTime timestamp;

    public ServerLogDto(Long id,
                        String tableName,
                        Long tableId,
                        String fieldName,
                        String oldValue,
                        String newValue,
                        String type,
                        LocalDateTime timestamp) {
        this.id = id;
        this.tableName = tableName;
        this.tableId = tableId;
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.type = type;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getOldValue() {
        return oldValue;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
