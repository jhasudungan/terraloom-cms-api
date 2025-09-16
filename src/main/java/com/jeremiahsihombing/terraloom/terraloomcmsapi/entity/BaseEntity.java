package com.jeremiahsihombing.terraloom.terraloomcmsapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import java.time.Instant;

@Setter
@Getter
@MappedSuperclass
public class BaseEntity {

    @Column(name = "is_active", nullable = false)
    protected Boolean isActive;

    @Column(name = "created_at", updatable = false)
    protected Instant createdAt;

    @Column(name = "updated_at")
    protected Instant updatedAt;

    @Column(name = "created_by", length = 100)
    protected String createdBy;

    @Column(name = "updated_by", length = 100)
    protected String updatedBy;

    @Column(name = "deleted_at")
    protected Instant deletedAt;

}
