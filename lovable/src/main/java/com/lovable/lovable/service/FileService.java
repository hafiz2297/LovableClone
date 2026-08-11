package com.lovable.lovable.service;

import com.lovable.lovable.dto.file.FileContentResponse;
import com.lovable.lovable.dto.file.FileResponse;

import java.util.List;

public interface FileService {
    List<FileResponse> getAllFilesByProjectId(Long id, Long userId);

    FileContentResponse getFileContent(Long id, String filePath, Long userId);
}
