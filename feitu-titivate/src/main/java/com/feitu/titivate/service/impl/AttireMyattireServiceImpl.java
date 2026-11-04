package com.feitu.titivate.service.impl;

import com.alibaba.fastjson2.JSON;
import com.feitu.common.core.domain.MyAttireDTO;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.page.NobleAttire;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.noble.domain.form.Attire;
import com.feitu.noble.service.INobleMyPurchaseService;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.titivate.domain.AttireDressiup;
import com.feitu.titivate.domain.dto.AttireMyAttireDTO;
import com.feitu.titivate.mapper.AttireCategoryMapper;
import com.feitu.titivate.mapper.AttireMyattireMapper;
import com.feitu.titivate.mapper.AttireShopMapper;
import com.feitu.titivate.service.IAttireDressiupService;
import com.feitu.titivate.service.IAttireMyattireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 我的装扮Service业务层处理
 *
 * @author feitu
 * @date 2023-10-12
 */
@Service
public class AttireMyattireServiceImpl implements IAttireMyattireService {
    @Autowired
    private AttireMyattireMapper attireMyattireMapper;
    @Autowired
    private AttireCategoryMapper attireCategoryMapper;
    @Autowired
    private AttireShopMapper attireShopMapper;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private IAttireDressiupService attireDressiupService;
    @Autowired
    private INobleMyPurchaseService nobleMyPurchaseService;


    /**
     * 查询我的装扮
     *
     * @param id 我的装扮主键
     * @return 我的装扮
     */
    @Override
    public AttireMyattire selectAttireMyattireById(Long id) {

        return attireMyattireMapper.selectAttireMyattireById(id);
    }

    /**
     * 查询我的装扮列表
     *
     * @param attireMyattire 我的装扮
     * @return 我的装扮
     */
    @Override
    public List<AttireMyattire> selectAttireMyattireList(AttireMyattire attireMyattire) {

        return attireMyattireMapper.selectAttireMyattireList(attireMyattire);
    }

    /**
     * 新增我的装扮
     *
     * @param attireMyattire 我的装扮
     * @return 结果
     */
    @Override
    public int insertAttireMyattire(AttireMyattire attireMyattire) {
        return attireMyattireMapper.insertAttireMyattire(attireMyattire);
    }

    /**
     * 修改我的装扮
     *
     * @param attireMyattire 我的装扮
     * @return 结果
     */
    @Override
    public int updateAttireMyattire(AttireMyattire attireMyattire) {
        return attireMyattireMapper.updateAttireMyattire(attireMyattire);
    }

    /**
     * 批量删除我的装扮
     *
     * @param ids 需要删除的我的装扮主键
     * @return 结果
     */
    @Override
    public int deleteAttireMyattireByIds(Long[] ids) {
        return attireMyattireMapper.deleteAttireMyattireByIds(ids);
    }

    /**
     * 删除我的装扮信息
     *
     * @param id 我的装扮主键
     * @return 结果
     */
    @Override
    public int deleteAttireMyattireById(Long id) {
        return attireMyattireMapper.deleteAttireMyattireById(id);
    }

    @Override
    public int updateAttireMyattireUserId(AttireMyattire attireMyattire) {
        return attireMyattireMapper.updateAttireMyattireUserId(attireMyattire);
    }

    /**
     * 使用装饰
     *
     * @param myAttireId
     */
    @Override
    public SysUserInformation use(AttireMyAttireDTO myAttireId) {

        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        Long userId = sysUserInformation.getId();
        // 更改我的装扮 状态

        int i = 0;
        Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
        try {
            if (Objects.nonNull(sysUserInformation.getAttire()) && sysUserInformation.getAttire().equals("")) {
                sysUserInformation.setAttire(null);
            }
            MyAttireDTO attire = JSON.parseObject(sysUserInformation.getAttire(), MyAttireDTO.class);
            AttireMyattire attireMyattire = attireMyattireMapper.selectAttireMyattireById(myAttireId.getMyAttireId()); //我的装饰
            if (Objects.isNull(attire)) {
                attire = new MyAttireDTO();
            }
            if (myAttireId.getStatus().intValue() == 0) {
                // 更新token，更新表
                attireMyattireMapper.updateUserStatus(myAttireId.getCategoryId(), userId);
                Attire attire1 = JSON.parseObject(sysUserInformation.getAttire(), Attire.class);
                if (attire1.getMount() != null && myAttireId.getStatus().intValue() == 2) {
                    attire1.setMount("");
                } else if (attire1.getHeadwear() != null && myAttireId.getStatus().intValue() == 1) {
                    attire1.setHeadwear("");
                } else if (attire1.getSoundWave() != null && myAttireId.getStatus().intValue() == 7) {
                    attire1.setSoundWave("");
                } else if (attire1.getBubble() != null&& myAttireId.getStatus().intValue() == 6) {
                    attire1.setBubble("");
                }
                sysUserInformation.setDressUp("");
                sysUserInformation.setAttire(JSON.toJSONString(attire1));
            } else {
                i = attireMyattireMapper.updateUserStatus(attireMyattire.getCategoryId(), userId);
                Map<String, Object> info = NobleAttire.info(attireMyattire, sysUserInformation, attire);
                sysUserInformation = (SysUserInformation) info.get("sysUserInformation");
                attire = (MyAttireDTO) info.get("attire");
                sysUserInformation.setAttire(JSON.toJSONString(attire));
                i = attireMyattireMapper.updateStatus(myAttireId.getMyAttireId());
                attireDressiupService.insertAttireDressiup(new AttireDressiup(snowFlakeId, userId, myAttireId.getMyAttireId(), attireMyattire.getCategoryId(), new Date())); // 插入使用记录
            }
            boolean b = sysUserInformationService.updateDressUp(sysUserInformation);
            if (i == 0 && !b) {
                MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_500);
            }
        } catch (Exception e) {
            e.printStackTrace();
            MiaoYuAssert.isZero(i, ResponseCode.RESPONSE_CODE_40030);
        }
        return sysUserInformation;
    }

    /**
     * app装扮列表
     *
     * @param type
     * @return
     */
    @Override
    public List<AttireMyattire> myAttireList(Long type) {
        // 获取登录用户的id
        Long userId = SecurityUtils.getUserId();
        // 根据用户id 查询用户的装扮
        List<AttireMyattire> list = attireMyattireMapper.selectByFindUserId(userId);
        //1	头饰
        //2	坐骑
        //6	气泡
        //7	音浪
        List<AttireMyattire> collect = list.stream().filter(s -> s.getCategoryId() == type).collect(Collectors.toList());
        // 处理日期显示问题
        collect = collect.stream().filter(c->Objects.nonNull(c.getShopImg())).collect(Collectors.toList());
        collect.forEach(s -> { // 处理显示问题
            if (s.getCategoryUnique().equals("zq")) {
                if(Objects.nonNull(s.getShopImg())){
                    if (Objects.nonNull(s.getShopImg())) {
                        String[] split = s.getShopImg().split(",");
                        int dotIndex = split[0].lastIndexOf(".");
                        if (dotIndex != -1 && dotIndex < split[0].length()) {
                            String suffix = split[0].substring(dotIndex + 1); // 从点号之后开始截取到字符串结尾
                            System.out.println("文件后缀为：" + suffix);
                            if (suffix.equals("png")) {
                                s.setShopImg(split[0]);
                                s.setShopImgSvga(split[1]);
                            } else {
                                s.setShopImg(split[1]);
                                s.setShopImgSvga(split[0]);
                            }
                        }
                    }
                }
            } else if (s.getCategoryUnique().equals("qp")) {
                if (Objects.nonNull(s.getShopImg())) {
                    String[] split = s.getShopImg().split(",");
                    s.setShopImg(split[split.length - 1]);
                }
            }
        });
        return collect;
    }

    @Override
    @Transactional
    public void cancellation() {
        Long userId = SecurityUtils.getUserId();
        // 根据用户id修改用户所有装扮状态
        try {
            int i = attireMyattireMapper.updateMyattireStatus(userId);
            SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
            sysUserInformation.setId(userId);
            sysUserInformation.setDressUp("");
            Attire attire = new Attire();
            Attire attire1 = JSON.parseObject(sysUserInformation.getAttire(), Attire.class);
            if(Objects.nonNull(attire1)){
                attire.setMobilization(attire1.getMobilization());
                sysUserInformation.setAttire(JSON.toJSONString(attire));
            }
            boolean b = sysUserInformationService.updateDressUp(sysUserInformation);
            if (i == 0 && b) {
                MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_500);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

//    @Override
//    public int updateBatchByUserIdAndShopId(List<AttireMyattire> updates) {
//        return baseMapper.updateBatchByUserIdAndShopId(updates);
//    }

}
