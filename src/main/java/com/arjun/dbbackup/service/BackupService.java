package com.arjun.dbbackup.service;

import com.arjun.dbbackup.entity.BackupHistory;
import com.arjun.dbbackup.repository.BackupHistoryRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class BackupService {

    private final BackupHistoryRepository repository;

    public BackupService(BackupHistoryRepository repository) {
        this.repository = repository;
    }

    public String backupDatabase() {

        String fileName = "backup_" + System.currentTimeMillis() + ".sql";
        String backupPath = "C:/backup/" + fileName;

        try {
            Process process = Runtime.getRuntime().exec(
                    "mysqldump -u root -root123 dbbackup -r " + backupPath
            );

            process.waitFor();

            BackupHistory history = new BackupHistory(
                    null,
                    fileName,
                    LocalDateTime.now(),
                    "SUCCESS"
            );

            repository.save(history);

            return "Backup Successful: " + fileName;

        } catch (IOException | InterruptedException e) {

            BackupHistory history = new BackupHistory(
                    null,
                    fileName,
                    LocalDateTime.now(),
                    "FAILED"
            );

            repository.save(history);

            return "Backup Failed!";
        }
    }
}