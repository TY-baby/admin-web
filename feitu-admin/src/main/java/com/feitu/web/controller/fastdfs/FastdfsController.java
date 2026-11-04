package com.feitu.web.controller.fastdfs;

import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.file.FileUtils;
import com.feitu.web.controller.service.IFastdfsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;


@RestController
@RequestMapping("/fastDfs")
@Api("文件上传")
public class FastdfsController {

    @Autowired
    private IFastdfsService fastdfsService;

    @PostMapping(value = "/upload" ,consumes = "multipart/form-data")
    @ApiOperation("上传(参数[文件])")
    public AjaxResult upload(MultipartFile file) throws Exception{
        try
        {
            // 上传文件路径
            Map<String,String> map = fastdfsService.upload(file);
            AjaxResult ajax = AjaxResult.success();
            String fileName=map.get("fileName");
            String url = map.get("url");
//            String url=map.get("serverUrl")+fileName;
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    @PostMapping("/uploadWgt")
    // uploadWgt
    @ApiOperation("上传(参数[文件])")
    public AjaxResult uploadWgt(MultipartFile file) throws Exception{
        try
        {
            // 上传文件路径
            Map<String,String> map = fastdfsService.uploadWgt(file);
            AjaxResult ajax = AjaxResult.success();
            String fileName=map.get("fileName");
            String url = map.get("url");
//            String url=map.get("serverUrl")+fileName;
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }


    //    @DeleteMapping()
    @ApiOperation("删除文件(参数[文件路径,直接传显示的src地址])")
    @PostMapping
    public AjaxResult delImg(String path){
        fastdfsService.delete(path);
        return AjaxResult.success();
    }

}
