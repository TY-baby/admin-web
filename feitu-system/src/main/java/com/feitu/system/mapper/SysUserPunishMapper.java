package com.feitu.system.mapper;

import com.feitu.system.domain.SysUserPunish;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 淼宇
* @description 针对表【sys_user_punish(用户惩罚表)】的数据库操作Mapper
* @createDate 2023-12-23 14:29:11
* @Entity com.feitu.system.domain.SysUserPunish
*/
public interface SysUserPunishMapper extends BaseMapper<SysUserPunish> {

    /**
     * @param sysUserPunish 惩罚对象
     * @return boolean
     * @Date 2023/12/23 14:41
     * @Author Predator
     * @Description 用户惩罚对象插入
     **/
    boolean insertPunish(SysUserPunish sysUserPunish);
}




