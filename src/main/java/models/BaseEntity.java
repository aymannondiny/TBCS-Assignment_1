package models;

import java.time.LocalDateTime;

public class BaseEntity {
    protected String id;
    protected LocalDateTime createdAt;

    public BaseEntity(String prefix, int idCounter) {
        this.id = String.format("%s-%06d", prefix, idCounter);
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
