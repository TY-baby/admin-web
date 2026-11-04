package com.feitu.app.utils.userinformation;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.io.resource.ClassPathResource;
import com.feitu.common.utils.FastdfsUtil;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;


/**
 * \* @author: Predator
 * \* Date: 2023/11/23 15:47
 * \* Description:
 * \ 默认图片 使用
 */
@Component
public class AvatarUtils {


    /***
     *	\* @return java.lang.String 图片地址
     *  \* @Date 2023/11/23 19:00
     *  \* @Author Predator
     *  \* @Description
     *  \* 默认头像图片 加载使用
     **/
    public static String defaultAvatar() {
        MultipartFile mockMultipartFile = new MockMultipartFile("avatar.jpeg","avatar.jpeg","image/jpeg",
                IoUtil.readBytes(new ClassPathResource("static/avatar.jpeg").getStream()));
        mockMultipartFile.getOriginalFilename();
        return FastdfsUtil.uploadFile(mockMultipartFile,
                FastdfsUtil.FileDirType.FEITU_IMAGES).
                get("url");
    }

}
