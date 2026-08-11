package com.lovable.lovable.controller;

import com.lovable.lovable.dto.file.FileContentResponse;
import com.lovable.lovable.dto.file.FileResponse;
import com.lovable.lovable.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/project/{id}/files/")
@RequiredArgsConstructor
public class FileController {
    private final FileService fileService;

    @GetMapping
    public ResponseEntity<List<FileResponse>> getAllProjectFiles (@PathVariable Long id){
        Long userId =1L;
        return ResponseEntity.ok(fileService.getAllFilesByProjectId(id,userId));

    }
    @GetMapping("{*path}")
    public ResponseEntity<FileContentResponse> getFileContent (@PathVariable Long id, @PathVariable String filePath){
    Long userId= 1L;
        return
            ResponseEntity.ok(fileService.getFileContent(id,filePath,userId));
    }

}
