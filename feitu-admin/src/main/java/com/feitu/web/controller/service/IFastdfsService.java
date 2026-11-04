package com.feitu.web.controller.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface IFastdfsService {

    Map<String,String> upload(MultipartFile file) throws Exception;


    void delete(String path);

    Map<String, String> uploadWgt(MultipartFile file);
}
