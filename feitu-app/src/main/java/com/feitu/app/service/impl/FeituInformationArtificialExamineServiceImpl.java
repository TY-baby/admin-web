package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituInformationArtificialExamine;
import com.feitu.app.mapper.FeituInformationArtificialExamineMapper;
import com.feitu.app.service.IFeituInformationArtificialExamineService;
import com.feitu.app.utils.userinformation.AvatarUtils;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.utils.StringUtils;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 个人信息人工审核Service业务层处理
 *
 * @author feitu
 * @date 2023-11-25
 */
@Service
public class FeituInformationArtificialExamineServiceImpl extends ServiceImpl<FeituInformationArtificialExamineMapper, FeituInformationArtificialExamine> implements IFeituInformationArtificialExamineService {
    @Autowired
    private SysUserInformationService sysUserInformationService;

    /**
     * 查询个人信息人工审核
     *
     * @param id 个人信息人工审核主键
     * @return 个人信息人工审核
     */
    @Override
    public FeituInformationArtificialExamine selectFeituInformationArtificialExamineById(Long id) {
        return baseMapper.selectFeituInformationArtificialExamineById(id);
    }

    /**
     * 查询个人信息人工审核列表
     *
     * @param feituInformationArtificialExamine 个人信息人工审核
     * @return 个人信息人工审核
     */
    @Override
    public List<FeituInformationArtificialExamine> selectFeituInformationArtificialExamineList(FeituInformationArtificialExamine feituInformationArtificialExamine) {
        return baseMapper.selectFeituInformationArtificialExamineList(feituInformationArtificialExamine);
    }

    /**
     * 新增个人信息人工审核
     *
     * @param feituInformationArtificialExamine 个人信息人工审核
     * @return 结果
     */
    @Override
    public int insertFeituInformationArtificialExamine(FeituInformationArtificialExamine feituInformationArtificialExamine) {
        return baseMapper.insertFeituInformationArtificialExamine(feituInformationArtificialExamine);
    }

    /**
     * 修改个人信息人工审核
     *
     * @param feituInformationArtificialExamine 个人信息人工审核
     * @return 结果
     */
    @Override
    public int updateFeituInformationArtificialExamine(FeituInformationArtificialExamine feituInformationArtificialExamine) {

        //获取人工审核的id
        Long id = feituInformationArtificialExamine.getId();
        //组合修改对象
        SysUserInformation sysUserInformation = new SysUserInformation();
        BeanUtils.copyProperties(feituInformationArtificialExamine, sysUserInformation, SysUserInformation.class);
        //加入用户id
        sysUserInformation.setId(feituInformationArtificialExamine.getUserId());

        //查询需要审核的内容
        FeituInformationArtificialExamine artificialExamine = baseMapper.selectById(id);

        /*==========昵称和个人标签==========*/

        String nickName = artificialExamine.getNickName();
        if(StringUtils.isNotEmpty(nickName)){
            String updateNickName = feituInformationArtificialExamine.getNickName();
            sysUserInformation.setNickName(StringUtils.isEmpty(updateNickName)?
                    "违规昵称":updateNickName);
        }

        String signature = artificialExamine.getSignature();
        if(StringUtils.isNotEmpty(signature)){
            String updateSignature = feituInformationArtificialExamine.getSignature();
            sysUserInformation.setSignature(StringUtils.isEmpty(updateSignature)?
                    "违规个人标签":updateSignature);
        }

        /*==========头像审核逻辑==========*/
        String avatar = artificialExamine.getAvatar(); //审核的头像
        if (StringUtils.isNotEmpty(avatar)) {
            String updateAvatar = feituInformationArtificialExamine.getAvatar();

            //判定审核后 有没有上传代替头像
            sysUserInformation.setAvatar(StringUtils.isEmpty(updateAvatar) ?
                    AvatarUtils.defaultAvatar() : updateAvatar);
        }

        /*==========相册审核逻辑==========*/
        String albums = feituInformationArtificialExamine.getAlbums();
        //判断审核相册是否为null
        if (StringUtils.isNotEmpty(albums)) {
            //获取个人信息是否存在旧相册图片
            String oldAlbums = sysUserInformationService.getById(
                    feituInformationArtificialExamine.getUserId()).getAlbum();

            //新相册和旧相册拼接
            sysUserInformation.setAlbum(StringUtils.isEmpty(oldAlbums) ?
                    albums : oldAlbums + "," + albums);
        }

        //修改个人信息
        sysUserInformation.setId(feituInformationArtificialExamine.getUserId());
        if (sysUserInformationService.updateArtificialExamine(sysUserInformation)) {
            return baseMapper.updateStatus(id);
        }

        return 0;
    }

    /**
     * 批量删除个人信息人工审核
     *
     * @param ids 需要删除的个人信息人工审核主键
     * @return 结果
     */
    @Override
    public int deleteFeituInformationArtificialExamineByIds(Long[] ids) {
        return baseMapper.deleteFeituInformationArtificialExamineByIds(ids);
    }

    /**
     * 删除个人信息人工审核信息
     *
     * @param id 个人信息人工审核主键
     * @return 结果
     */
    @Override
    public int deleteFeituInformationArtificialExamineById(Long id) {
        return baseMapper.deleteFeituInformationArtificialExamineById(id);
    }
}
