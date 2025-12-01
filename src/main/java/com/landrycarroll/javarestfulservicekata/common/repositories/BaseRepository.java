package com.landrycarroll.javarestfulservicekata.common.repositories;

import com.landrycarroll.javarestfulservicekata.common.domain.entities.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.UUID;

@NoRepositoryBean
public interface BaseRepository<T extends BaseEntity> extends JpaRepository<T, UUID> {

    default T getRequired(UUID id) {
        return findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Entity not found: " + id));
    }
}
