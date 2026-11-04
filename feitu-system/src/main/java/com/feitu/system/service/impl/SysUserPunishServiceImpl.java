package com.feitu.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.system.domain.SysUserPunish;
import com.feitu.system.service.SysUserPunishService;
import com.feitu.system.mapper.SysUserPunishMapper;
import org.springframework.stereotype.Service;

/**
* @author 淼宇
* @description 针对表【sys_user_punish(用户惩罚表)】的数据库操作Service实现
* @createDate 2023-12-23 14:29:11
*/
@Service
public class SysUserPunishServiceImpl extends ServiceImpl<SysUserPunishMapper, SysUserPunish>
    implements SysUserPunishService{

    /**
     * @param sysUserPunish 惩罚对象
     * @return boolean
     * @Date 2023/12/23 14:41
     * @Author Predator
     * @Description 用户惩罚对象插入
     **/
    @Override
    public boolean insertPunish(SysUserPunish sysUserPunish) {
        return baseMapper.insertPunish(sysUserPunish);
    }
}




