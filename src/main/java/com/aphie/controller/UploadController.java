package com.aphie.controller;

import com.aphie.pojo.Result;
import com.aphie.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import static com.aphie.pojo.Result.success;


@Slf4j
@RestController
public class UploadController {
    @Autowired
    private AliOSSUtils aliOSSUtils;
    //本地存储
//    @PostMapping("/upload")
//    public Result upload(String username, Integer age, MultipartFile image) throws IOException {
//        log.info("文件上传:{},{},{}",username,age,image);
//        //获取原始文件名
//        String originalFilename = image.getOriginalFilename();
//        //构造唯一的文件名(不能重复)--uuid(通用识别码)
//        int index=originalFilename.lastIndexOf(".");
//        String extname=originalFilename.substring(index);
//        String newFileName = UUID.randomUUID().toString()+extname;
//        //将文件存储在服务器的磁盘目录中D:\Ideamyself\tilas-web-management
//        image.transferTo(new File("D:\\Ideamyself\\tilas-web-management\\"+newFileName));
//
//        return Result.success();
//    }

    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws IOException {
        log.info("文件上传,文件名:{}", image.getOriginalFilename());
        String url= aliOSSUtils.upload(image);
        log.info("文件上传完成,文件访问的url:{}",url);
        return Result.success(url);
    }

}
