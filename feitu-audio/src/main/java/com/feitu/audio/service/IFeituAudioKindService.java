package com.feitu.audio.service;

import java.util.List;
import com.feitu.audio.domain.FeituAudioKind;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 录音类型Service接口
 * 
 * @author feitu
 * @date 2024-02-21
 */
public interface IFeituAudioKindService extends IService<FeituAudioKind>
{
    /**
     * 查询录音类型
     * 
     * @param audioKindId 录音类型主键
     * @return 录音类型
     */
    public FeituAudioKind selectFeituAudioKindByAudioKindId(Long audioKindId);

    /**
     * 查询录音类型列表
     * 
     * @param feituAudioKind 录音类型
     * @return 录音类型集合
     */
    public List<FeituAudioKind> selectFeituAudioKindList(FeituAudioKind feituAudioKind);

    /**
     * 新增录音类型
     * 
     * @param feituAudioKind 录音类型
     * @return 结果
     */
    public int insertFeituAudioKind(FeituAudioKind feituAudioKind);

    /**
     * 修改录音类型
     * 
     * @param feituAudioKind 录音类型
     * @return 结果
     */
    public int updateFeituAudioKind(FeituAudioKind feituAudioKind);

    /**
     * 批量删除录音类型
     * 
     * @param audioKindIds 需要删除的录音类型主键集合
     * @return 结果
     */
    public int deleteFeituAudioKindByAudioKindIds(Long[] audioKindIds);

    /**
     * 删除录音类型信息
     * 
     * @param audioKindId 录音类型主键
     * @return 结果
     */
    public int deleteFeituAudioKindByAudioKindId(Long audioKindId);
}
