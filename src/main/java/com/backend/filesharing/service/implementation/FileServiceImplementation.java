package com.backend.filesharing.service.implementation;

import com.backend.filesharing.model.File;
import com.backend.filesharing.payload.FileDTO;
import com.backend.filesharing.repository.FileRepository;
import com.backend.filesharing.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class FileServiceImplementation implements FileService {

    @Autowired
    private FileRepository fileRepository;

    private SecureRandom secureRandom = new SecureRandom();

    private final long MAX_FILE_SIZE = 2 * 1024 * 1024;

    @Override
    public String uploadFile(FileDTO file) throws IOException {
        if(file.getFileSize() > MAX_FILE_SIZE){
            return "The file is too large. Upload a file within 2MB";
        }
        String code = generateCode();
        if(fileRepository.existsById(code)){
            while (fileRepository.existsById(code)){
                code = generateCode();
            }
        }
        File fileEntity = new File();
        fileEntity.setFileId(code);
        fileEntity.setFileName(file.getFileName());
        fileEntity.setFileType(file.getFileType());
        fileEntity.setFileSize(file.getFileSize());
        fileEntity.setFileContent(file.getFileContent());
        fileEntity.setUploadTime(LocalDateTime.now());
        fileEntity.setExpiryTime(fileEntity.getUploadTime().plusMinutes(15));
        fileRepository.save(fileEntity);
        return code;

    }

    @Override
    public Optional<FileDTO> downloadFile(String code) {
        Optional<File> file = fileRepository.findById(code);
        if(file.get().getExpiryTime().isBefore(LocalDateTime.now())){
            return Optional.empty();
        }
        file.ifPresent(fileRepository::delete);
        FileDTO fileDTO = new FileDTO();
        fileDTO.setFileId(file.get().getFileId());
        fileDTO.setFileName(file.get().getFileName());
        fileDTO.setFileType(file.get().getFileType());
        fileDTO.setFileSize(file.get().getFileSize());
        fileDTO.setFileContent(file.get().getFileContent());
        fileDTO.setUploadTime(file.get().getUploadTime());
        return Optional.of(fileDTO);
    }

    @Override
    public void deleteFile() {
        fileRepository.deleteFileByExpiryTime(LocalDateTime.now());
    }

    private String generateCode(){
        int code = secureRandom.nextInt(900000) + 100000;
        return String.valueOf(code);
    }
}
