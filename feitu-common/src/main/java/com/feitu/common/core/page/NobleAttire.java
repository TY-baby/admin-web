package com.feitu.common.core.page;


import com.feitu.common.core.domain.MyAttireDTO;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.AttireMyattire;

import java.util.HashMap;
import java.util.Map;

public class NobleAttire {
    public static Map<String,Object> info(AttireMyattire attireMyattire, SysUserInformation sysUserInformation, MyAttireDTO attire){
        HashMap<String, Object> map = new HashMap<>();
        if(attireMyattire.getCategoryUnique().equals("ts")){
            attire.setHeadwear(attireMyattire.getShopImg());
            sysUserInformation.setDressUp(attireMyattire.getShopImg());
        }else if(attireMyattire.getCategoryUnique().equals("zq")){
            String[] split = attireMyattire.getShopImg().split(",");
            int dotIndex = split[0].lastIndexOf(".");
            if (dotIndex != -1 && dotIndex < split[0].length()) {
                String suffix = split[0].substring(dotIndex + 1); // 从点号之后开始截取到字符串结尾
                System.out.println("文件后缀为：" + suffix);
                if (suffix.equals("png")) {
                    attireMyattire.setShopImg(split[0]);
                    attireMyattire.setShopImgSvga(split[1]);
                } else {
                    attireMyattire.setShopImg(split[1]);
                    attireMyattire.setShopImgSvga(split[0]);
                }
            }
            attire.setMount(attireMyattire.getShopImgSvga());
        }else if(attireMyattire.getCategoryUnique().equals("qp")){
            attire.setBubble(attireMyattire.getShopImg());
        }else if(attireMyattire.getCategoryUnique().equals("yl")){
            attire.setSoundWave(attireMyattire.getShopImg());
        }
        map.put("sysUserInformation",sysUserInformation);
        map.put("attire",attire);
    return map;
    }

}
