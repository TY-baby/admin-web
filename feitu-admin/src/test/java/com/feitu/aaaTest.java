package com.feitu;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.utils.jigou.zim.ZimWebClientUtils;
import com.feitu.common.utils.jigou.zim.dto.param.modifyuserinfo.ModifyUserInfo;
import com.feitu.common.utils.jigou.zim.dto.param.queryuseronlinestate.UserInfo;
import com.feitu.operate.service.DailyTimeService;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = FeiTuApplication.class)

public class aaaTest {
    @Autowired
    private DailyTimeService dailyTimeService;
    @Test
    void adsfsaavfd(){
        dailyTimeService.createDailyRoomData();
    }

    @Autowired
    SysUserInformationMapper sysUserInformationMapper;

    @Test
    void testaa() {

//        FeituRealAuthImgDto feituRealAuthImgDto = new FeituRealAuthImgDto();
//        feituRealAuthImgDto.setName("何曜城");
//        feituRealAuthImgDto.setIdNo("510824200103217933");
//        feituRealAuthImgDto.setFront("https://mfeitu.oss-cn-chengdu.aliyuncs.com/Images/b4819f9d-b21d-4c7d-bb04-869648ae6c28.jpg");
//        feituRealAuthImgDto.setBack("https://mfeitu.oss-cn-chengdu.aliyuncs.com/Images/05313146-732d-4948-84ef-0d6130a99c2c.jpg");
//
//        try {
//            System.out.println(ALImgAuthenticationUtils.realAuth(feituRealAuthImgDto));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }


        //修改
        SysUserInformation sysUserInformation = sysUserInformationMapper.selectOne(
                new LambdaQueryWrapper<SysUserInformation>().eq(SysUserInformation::getId, 5170));

        System.out.println(sysUserInformation);
        sysUserInformation.setId(4124123L);

        ModifyUserInfo modifyUserInfo = new ModifyUserInfo(sysUserInformation.getNickName(), sysUserInformation.getAvatar(), sysUserInformation);
//        System.out.println(ZimWebClientUtils.updateInfoOne(modifyUserInfo));

//        注册

        System.out.println(ZimWebClientUtils.registerOne(new UserInfo(sysUserInformation)));

    }
}
