package com.feitu.web.controller.service.impl;

import com.feitu.common.utils.FastdfsUtil;
import com.feitu.web.controller.service.IFastdfsService;
import org.apache.commons.io.FilenameUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;


@Service
public class FastdfsServiceImpl implements IFastdfsService {

//    @Value("${fastdfs.prefixUrl}")
//    private String fastdfsUrl;

    @Override
    public Map<String,String> upload(MultipartFile file) throws Exception{

        //获取文件的名字
        String originalFilename = file.getOriginalFilename();
        // 文件后缀
        String extension = FilenameUtils.getExtension(originalFilename);
        System.out.println(extension);
        //上传 upload(文件名，后缀名)
//        String path = FastdfsUtil.upload(file.getBytes(), extension);  // fastdfs
        Map<String,String> path = FastdfsUtil.uploadFile(file, FastdfsUtil.FileDirType.FEITU_IMAGES); // oss
        return path;
    }

    @Override
    public void delete(String path) {
//        path =path.substring(fastdfsUrl.length());
//        FastdfsUtil.delete(path);
    }

    @Override
    public Map<String, String> uploadWgt(MultipartFile file) {
        //获取文件的名字
        String originalFilename = file.getOriginalFilename();
        // 文件后缀
        String extension = FilenameUtils.getExtension(originalFilename);
        System.out.println(extension);
        //上传 upload(文件名，后缀名)
//        String path = FastdfsUtil.upload(file.getBytes(), extension);  // fastdfs
        Map<String,String> path = FastdfsUtil.uploadWgt(file, FastdfsUtil.FileDirType.FEITU_WGT); // oss
        return path;
    }

}


