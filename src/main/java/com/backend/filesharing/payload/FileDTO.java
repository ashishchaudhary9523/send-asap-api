package com.backend.filesharing.payload;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileDTO {
    private String fileId;
    @NotEmpty
    private String fileName;
    @NotEmpty
    private long fileSize;
    @NotEmpty
    private String fileType;
    @NotEmpty
    private byte[] fileContent;
    private LocalDateTime uploadTime;
}
