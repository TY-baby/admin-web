package com.feitu.audio.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.audio.mapper.FeituAudioKindMapper;
import com.feitu.audio.domain.FeituAudioKind;
import com.feitu.audio.service.IFeituAudioKindService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 录音类型Service业务层处理
 *
 * @author feitu
 * @date 2024-02-21
 */
@Service
public class FeituAudioKindServiceImpl extends ServiceImpl<FeituAudioKindMapper, FeituAudioKind> implements IFeituAudioKindService {
    @Autowired
    private FeituAudioKindMapper feituAudioKindMapper;

    /**
     * 查询录音类型
     *
     * @param audioKindId 录音类型主键
     * @return 录音类型
     */
    @Override
    public FeituAudioKind selectFeituAudioKindByAudioKindId(Long audioKindId) {
        return feituAudioKindMapper.selectFeituAudioKindByAudioKindId(audioKindId);
    }

    /**
     * 查询录音类型列表
     *
     * @param feituAudioKind 录音类型
     * @return 录音类型
     */
    @Override
    public List<FeituAudioKind> selectFeituAudioKindList(FeituAudioKind feituAudioKind) {
        return feituAudioKindMapper.selectFeituAudioKindList(feituAudioKind);
    }

    /**
     * 新增录音类型
     *
     * @param feituAudioKind 录音类型
     * @return 结果
     */
    @Override
    public int insertFeituAudioKind(FeituAudioKind feituAudioKind) {
            return feituAudioKindMapper.insertFeituAudioKind(feituAudioKind);
    }

    /**
     * 修改录音类型
     *
     * @param feituAudioKind 录音类型
     * @return 结果
     */
    @Override
    public int updateFeituAudioKind(FeituAudioKind feituAudioKind) {
        return feituAudioKindMapper.updateFeituAudioKind(feituAudioKind);
    }

    /**
     * 批量删除录音类型
     *
     * @param audioKindIds 需要删除的录音类型主键
     * @return 结果
     */
    @Override
    public int deleteFeituAudioKindByAudioKindIds(Long[] audioKindIds) {
        return feituAudioKindMapper.deleteFeituAudioKindByAudioKindIds(audioKindIds);
    }

    /**
     * 删除录音类型信息
     *
     * @param audioKindId 录音类型主键
     * @return 结果
     */
    @Override
    public int deleteFeituAudioKindByAudioKindId(Long audioKindId) {
        return feituAudioKindMapper.deleteFeituAudioKindByAudioKindId(audioKindId);
    }
}
