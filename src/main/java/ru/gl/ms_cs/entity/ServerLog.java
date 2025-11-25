package ru.gl.ms_cs.entity;

import jakarta.persistence.*;
import ru.gl.ms_cs.enums.ServerLogOperationType;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "logs")
public class ServerLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "table_name", nullable = false)
    private String tableName;

    @Column(name = "table_id", nullable = false)
    private Long tableId;

    @Column(name = "field_name")
    private String fieldName;

    @Column(name = "old_value", length = 1024)
    private String oldValue;

    @Column(name = "new_value", length = 1024)
    private String newValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private ServerLogOperationType type;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    public ServerLog() {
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

    public ServerLogOperationType getType() {
        return type;
    }

    public void setType(ServerLogOperationType type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ServerLog serverLog = (ServerLog) o;
        return Objects.equals(id, serverLog.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "ServerLog{" +
                "id=" + id +
                ", tableName='" + tableName + '\'' +
                ", tableId=" + tableId +
                ", type=" + type +
                ", timestamp=" + timestamp +
                '}';
    }
}
