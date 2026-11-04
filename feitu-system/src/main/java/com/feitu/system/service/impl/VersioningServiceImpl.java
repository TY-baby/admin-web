package com.feitu.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.system.domain.Versioning;
import com.feitu.system.mapper.VersioningMapper;
import com.feitu.system.service.IVersioningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class VersioningServiceImpl extends ServiceImpl<VersioningMapper, Versioning> implements IVersioningService {
    @Autowired
    private VersioningMapper versioningMapper;
    @Value("${download.wgt}")
    private String downloadPath;
    @Override
    public Versioning getVersioning() {
        QueryWrapper<Versioning> versioningQueryWrapper = new QueryWrapper<>();
        versioningQueryWrapper.eq("del_flag",0); // 0 是使用中
        return versioningMapper.selectOne(versioningQueryWrapper);
    }

    @Override
    public int insertVersioning(Versioning versioning) {
        UpdateWrapper<Versioning> versioningUpdateWrapper = new UpdateWrapper<>();
        versioningUpdateWrapper
                .set("del_flag",1)
                .eq("del_flag",0);
        versioningMapper.update(new Versioning(), versioningUpdateWrapper);
        versioning.setDelFlag(0);
        versioning.setTime(DateUtils.getNowDate());
        versioning.setPath(versioning.getFileUrl());
        return versioningMapper.insert(versioning);
    }
}
