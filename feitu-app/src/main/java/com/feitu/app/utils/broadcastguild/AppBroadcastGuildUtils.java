package com.feitu.app.utils.broadcastguild;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.utils.ali.ALImgAuthenticationUtils;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.mapper.BroadcastGuildMapper;
import com.feitu.common.exception.base.BaseException;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * \* @author: Predator
 * \* Date: 2024/1/9 15:38
 * \* Description:
 * \ 工会步骤工具类
 */
@Slf4j
public class AppBroadcastGuildUtils {

    private static String[] resultKey = {"first", "second", "third", "fourth"};

    /***
     *	\* @param broadcastGuild 工会信息
     *	\* @return java.lang.boolean 结果
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  修改填写 工会注册信息 审核判断
     *  \*
     **/
    public static boolean matchBroadcastGuild(BroadcastGuild broadcastGuild, BroadcastGuildMapper broadcastGuildMapper) {
        //TODO： app工会注册操作审核
        List<Integer> step = step(broadcastGuild);
        //判断步骤为null
        if (ObjectUtil.isEmpty(step)) {
            return false;
        }

        BroadcastGuild result;

        //判断数据
        for (Integer i : step) {
            switch (i) {
                case 1: //1.个人认证信息

                    //法人身份证判断重复
                    result = broadcastGuildMapper.selectOne(new LambdaQueryWrapper<BroadcastGuild>()
                            .eq(BroadcastGuild::getLegalCard, broadcastGuild.getLegalCard()));
                    if (ObjectUtil.isNotEmpty(result)) {
                        throw new BaseException("该法人已存工会！");
                    }

                    //阿里二要素
                    FeituRealAuthImgDto feituRealAuthImgDto = new FeituRealAuthImgDto();
                    try {
                        //数据插入
                        feituRealAuthImgDto.setName(broadcastGuild.getLegalName());
                        feituRealAuthImgDto.setIdNo(broadcastGuild.getLegalCard());
                        feituRealAuthImgDto.setFront(broadcastGuild.getLegalCardFront());
                        feituRealAuthImgDto.setBack(broadcastGuild.getLegalCardBack());
                        //阿里认证
                        if (ObjectUtil.isEmpty(ALImgAuthenticationUtils.realAuth(feituRealAuthImgDto))) {
                            throw new BaseException("法人身份证匹配失败，请重新填写！");
                        }
                    } catch (BaseException e) {
                        throw new BaseException(e.getMessage());
                    } catch (Exception e) {
                        log.info(e.getMessage());
                        throw new BaseException("网络延迟请稍后重试！");
                    }
                    break;
                case 2: //2.工会信息填写
                    result = broadcastGuildMapper.selectOne(new LambdaQueryWrapper<BroadcastGuild>()
                            .eq(BroadcastGuild::getGuildName, broadcastGuild.getGuildName()));
                    if (ObjectUtil.isNotEmpty(result)) {
                        throw new BaseException("已存在" + result.getGuildName() + "工会！");
                    }
                    break;
                case 3: //3.银行对公账户信息
                    break;
                case 4: //4.企业信息认证
                    break;
            }
        }

        return true;
    }


    /***
     *	\* @param broadcastGuild 工会信息
     *	\* @return java.lang.Long 步骤
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  构建返回结果
     *  \*
     **/
    public static Map<String, Integer> resultStep(BroadcastGuild broadcastGuild) {
        //获取填写的步骤
        List<Integer> steplist = step(broadcastGuild);
        //构建返回结果
        Map<String, Integer> result = new HashMap();

        //步骤定义
        int step = 0;
        //判断对公对私
        switch (broadcastGuild.getGuildMode()) {
            case "0": //自主结算（对私）
                step = 2;
                break;
            case "1": //统一结算（对公）
                step = 4;
                break;
        }

        //遍历 4 步骤 添加指定位置的显示标志位
        for (int i = 0; i < step; i++) {
            int status = 0;
            if (steplist.contains(i + 1)) {
                status = 1;
            }

            result.put(resultKey[i], status);
        }

        return result;

    }

    /***
     *	\* @param broadcastGuild 工会信息
     *	\* @return java.lang.Long 步骤
     *  \* @Date 2023/11/20 20:10
     *  \* @Author Predator
     *  \* @Description  判断app用户注册的步骤
     *  \*
     **/
    public static List<Integer> step(BroadcastGuild broadcastGuild) {
        if (ObjectUtil.isEmpty(broadcastGuild)) {
            return null;
        }

        List<Integer> result = new ArrayList<>();
        //1.个人认证信息
        if (ObjectUtil.isAllNotEmpty(broadcastGuild.getLegalName(),//企业法人姓名
                broadcastGuild.getLegalEmail(), //法人邮箱
                broadcastGuild.getLegalPhone(), //法人手机号
                broadcastGuild.getLegalWechat(), //法人微信
                broadcastGuild.getLegalCard(), //企业法人身份证号

                broadcastGuild.getLegalCardFront(), //法人身份证正面
                broadcastGuild.getLegalCardBack())) { //法人身份证反面
            result.add(1);
        }

        //2.工会信息填写
        if (ObjectUtil.isAllNotEmpty(broadcastGuild.getGuildNotice(), //公会公告
                broadcastGuild.getGuildBlurb())) { //公会简介
            result.add(2);
        }

        //3.银行对公账户信息
        if (ObjectUtil.isAllNotEmpty(broadcastGuild.getCompanyAccount(), //公司账户名
                broadcastGuild.getCompanyBank(), //公司开户银行
                broadcastGuild.getCompanyNumber(), //公司开户账号
                broadcastGuild.getGuildMode())) { //提现方式 0-自主结算 ：1-统一结算
            result.add(3);
        }

        //4.企业信息认证
        if (ObjectUtil.isAllNotEmpty(broadcastGuild.getCompanyName(),//公司名称
                broadcastGuild.getCompanyAddress(), //公司地址
                broadcastGuild.getGuildUscc(), //统一社会信用代码

                broadcastGuild.getGuildLicense(), //营业执照
                broadcastGuild.getAccountPermit())) {  //开户许可证
            result.add(4);
        }

        //5.签署合同


        return result;
    }

    /**
     *         broadcastGuild.getGuildHead(); //公会头像
     *         broadcastGuild.getGuildName(); //公会名称
     *         broadcastGuild.getGuildBlurb(); //公会简介
     *         broadcastGuild.getGuildNotice(); //公会公告
     *
     *         broadcastGuild.getLegalName(); //企业法人姓名
     *         broadcastGuild.getLegalEmail(); //法人邮箱
     *         broadcastGuild.getLegalPhone(); //法人手机号
     *         broadcastGuild.getLegalWechat(); //法人微信
     *         broadcastGuild.getLegalCard(); //企业法人身份证号
     *
     *         broadcastGuild.getCompanyName(); //公司名称
     *         broadcastGuild.getCompanyAddress(); //公司地址
     *         broadcastGuild.getGuildUscc(); //统一社会信用代码
     *
     *         broadcastGuild.getUserId(); //代理人Id
     *         broadcastGuild.getAgentName(); //代理人姓名
     *         broadcastGuild.getAgentPhone(); //代理人手机号
     *         broadcastGuild.getAgentEmail(); //代理人邮箱
     *         broadcastGuild.getAgentWechat(); //代理人微信
     *         broadcastGuild.getAgentCard(); //代理人身份证号
     *
     *         broadcastGuild.getCompanyAccount(); //公司账户名
     *         broadcastGuild.getCompanyBank(); //公司开户银行
     *         broadcastGuild.getCompanyNumber(); //公司开户账号
     *
     *         broadcastGuild.getLegalCardFront(); //法人身份证正面
     *         broadcastGuild.getLegalCardBack(); //法人身份证反面
     *         broadcastGuild.getGuildLicense(); //营业执照
     *         broadcastGuild.getAccountPermit(); //开户许可证
     *
     *         broadcastGuild.getPerformancePermit(); //营业性演出许可证(非必填)
     *         broadcastGuild.getGuildMode(); //提现方式 0-自主结算 ：1-统一结算
     * */
}
