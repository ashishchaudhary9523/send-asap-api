package com.backend.filesharing.controller;

import com.backend.filesharing.model.File;
import com.backend.filesharing.payload.FileDTO;
import com.backend.filesharing.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@CrossOrigin(origins = "${frontend.url}")
@RestController
@RequestMapping("/file-share")
public class FileController {
    @Autowired
    private FileService fileService;

    @GetMapping("/start")
    public String start() {
        return "Server started.";
    }

    @PostMapping("/upload-file")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            FileDTO fileDTO = new FileDTO();
            fileDTO.setFileName(file.getOriginalFilename());
            fileDTO.setFileSize(file.getSize());
            fileDTO.setFileType(file.getContentType());
            fileDTO.setFileContent(file.getBytes());
            String code = fileService.uploadFile(fileDTO);
            return ResponseEntity.ok().body(code);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/download-file/{code}")
    public ResponseEntity<byte[]>  downloadFile(@PathVariable String code) {
        Optional<FileDTO> fileDTO = fileService.downloadFile(code);
        if (fileDTO.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        FileDTO file = fileDTO.get();
        return  ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getFileName() + "\"")
                .contentType(MediaType.parseMediaType(file.getFileType()))
                .body(file.getFileContent());
    }
}
