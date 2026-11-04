package com.feitu.audio.service;

import java.util.List;
import com.feitu.audio.domain.FeituAudio;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 录音Service接口
 *
 * @author feitu
 * @date 2024-02-21
 */
public interface IFeituAudioService extends IService<FeituAudio>
{
    /**
     * 查询录音
     *
     * @param audioId 录音主键
     * @return 录音
     */
    public FeituAudio selectFeituAudioByAudioId(Long audioId);

    /**
     * 查询录音列表
     *
     * @param feituAudio 录音
     * @return 录音集合
     */
    public List<FeituAudio> selectFeituAudioList(FeituAudio feituAudio);

    /**
     * 新增录音
     *
     * @param feituAudio 录音
     * @return 结果
     */
    public int insertFeituAudio(FeituAudio feituAudio);

    /**
     * 修改录音
     *
     * @param feituAudio 录音
     * @return 结果
     */
    public int updateFeituAudio(FeituAudio feituAudio);

    /**
     * 批量删除录音
     *
     * @param audioIds 需要删除的录音主键集合
     * @return 结果
     */
    public int deleteFeituAudioByAudioIds(Long[] audioIds);

    /**
     * 删除录音信息
     *
     * @param audioId 录音主键
     * @return 结果
     */
    public int deleteFeituAudioByAudioId(Long audioId);

    int addAudio(FeituAudio feituAudio);

    List<FeituAudio> getAudioList(FeituAudio feituAudio);

    int delAudioStatus(Long audioId);

    FeituAudio replaceMelody(Integer operate, Long audioId,Long userId);
}
