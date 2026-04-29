package com.arjun.dbbackup.repository;

import com.arjun.dbbackup.entity.BackupHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BackupHistoryRepository
        extends JpaRepository<BackupHistory, Long> {
}