package com.backend.filesharing.repository;

import com.backend.filesharing.model.File;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface FileRepository extends JpaRepository<File,String> {
    void deleteFileByExpiryTime(LocalDateTime expiryTime);
}
