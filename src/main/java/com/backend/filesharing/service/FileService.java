package com.backend.filesharing.service;

import com.backend.filesharing.payload.FileDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public interface FileService {
    String uploadFile(@Valid FileDTO file) throws IOException;
    Optional<FileDTO> downloadFile(String code);
    void deleteFile();
}
