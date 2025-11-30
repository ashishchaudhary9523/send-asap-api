package com.backend.filesharing.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Entity
@Data
public class File {
    @Id
    @Column(name = "file_id" , unique = true, nullable = false)
    private String fileId;
    @Column(name = "file_name" , nullable = false)
    private String fileName;
    @Column(name = "file_size")
    private long fileSize;
    @Column(name = "file_type" , nullable = false)
    private String fileType;
    @Lob
    @Column(name = "file_content" , nullable = false)
    private byte[] fileContent;

    private LocalDateTime uploadTime;
    private LocalDateTime expiryTime;
}
