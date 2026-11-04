package com.feitu.audio.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.audio.mapper.FeituAudioMapper;
import com.feitu.audio.domain.FeituAudio;
import com.feitu.audio.service.IFeituAudioService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.xml.crypto.Data;

/**
 * 录音Service业务层处理
 *
 * @author feitu
 * @date 2024-02-21
 */
@Service
public class FeituAudioServiceImpl extends ServiceImpl<FeituAudioMapper, FeituAudio> implements IFeituAudioService {
    @Autowired
    private FeituAudioMapper feituAudioMapper;

    /**
     * 查询录音
     *
     * @param audioId 录音主键
     * @return 录音
     */
    @Override
    public FeituAudio selectFeituAudioByAudioId(Long audioId) {
        return feituAudioMapper.selectFeituAudioByAudioId(audioId);
    }

    /**
     * 查询录音列表
     *
     * @param feituAudio 录音
     * @return 录音
     */
    @Override
    public List<FeituAudio> selectFeituAudioList(FeituAudio feituAudio) {
        return feituAudioMapper.selectFeituAudioList(feituAudio);
    }

    /**
     * 新增录音
     *
     * @param feituAudio 录音
     * @return 结果
     */
    @Override
    public int insertFeituAudio(FeituAudio feituAudio) {
        return feituAudioMapper.insertFeituAudio(feituAudio);
    }

    /**
     * 修改录音
     *
     * @param feituAudio 录音
     * @return 结果
     */
    @Override
    public int updateFeituAudio(FeituAudio feituAudio) {
        return feituAudioMapper.updateFeituAudio(feituAudio);
    }

    /**
     * 批量删除录音
     *
     * @param audioIds 需要删除的录音主键
     * @return 结果
     */
    @Override
    public int deleteFeituAudioByAudioIds(Long[] audioIds) {
        return feituAudioMapper.deleteFeituAudioByAudioIds(audioIds);
    }

    /**
     * 删除录音信息
     *
     * @param audioId 录音主键
     * @return 结果
     */
    @Override
    public int deleteFeituAudioByAudioId(Long audioId) {
        return feituAudioMapper.deleteFeituAudioByAudioId(audioId);
    }

    @Override
    public int addAudio(FeituAudio feituAudio) {
        feituAudio.setUserId(SecurityUtils.getUserId());
        feituAudio.setAudioCreateTime(DateUtils.getNowDate());
        return feituAudioMapper.insertFeituAudio(feituAudio);
    }

    @Override
    public List<FeituAudio> getAudioList(FeituAudio feituAudio) {
        feituAudio.setAudioStatus(1);
        feituAudio.setIsDelete(1);
        List<FeituAudio> feituAudios = su(feituAudio);
        return feituAudios;
    }

    @Override
    public int delAudioStatus(Long audioId) {
        FeituAudio feituAudio = new FeituAudio();
        feituAudio.setAudioId(audioId);
        feituAudio.setIsDelete(0);
        return feituAudioMapper.updateFeituAudio(feituAudio);
    }

    @Override
    public FeituAudio replaceMelody(Integer operate, Long audioId,Long userId) {
        FeituAudio feituAudio = new FeituAudio();
        feituAudio.setUserId(userId);
        feituAudio.setAudioStatus(1);
        feituAudio.setIsDelete(1);
        List<FeituAudio> feituAudios = su(feituAudio);
        List<Long> longs = feituAudioMapper.selectAudioListId(audioId);
        int index = longs.indexOf(audioId);//下标
//        List<FeituAudio> collect = feituAudios.stream().filter(f -> f.getAudioId().equals(audioId)).collect(Collectors.toList());
        if (operate.equals(1)) {
            feituAudio = feituAudios.get(index - 1);
        } else {
            feituAudio = feituAudios.get(index + 1);
        }
        return feituAudio;
    }


    //取发布的
    private List<FeituAudio> su(FeituAudio feituAudio) {
        List<FeituAudio> feituAudios = feituAudioMapper.selectFeituAudioList(feituAudio);
        return feituAudios;
    }
}
