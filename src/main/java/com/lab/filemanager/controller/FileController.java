package com.lab.filemanager.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;

import com.lab.filemanager.service.FileService;

@RestController
@RequestMapping("/files")
@CrossOrigin("*")
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public Map<String, String> upload(@RequestParam("file") MultipartFile file,
                                      HttpServletRequest request) throws IOException {

        Long userId = (Long) request.getAttribute("userId");

        String url = fileService.uploadFile(file, userId);

        return Map.of("url", url);
    }
}