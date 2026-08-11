package com.lovable.lovable.service;

import com.lovable.lovable.dto.file.FileContentResponse;
import com.lovable.lovable.dto.file.FileResponse;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FileServiceImpl implements FileService{
    @Override
    public List<FileResponse> getAllFilesByProjectId(Long id, Long userId) {
        return null;
    }

    @Override
    public FileContentResponse getFileContent(Long id, String filePath, Long userId) {
        return null;
    }
}
