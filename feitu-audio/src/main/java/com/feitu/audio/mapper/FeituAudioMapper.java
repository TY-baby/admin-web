package com.feitu.audio.mapper;

import java.util.List;
import com.feitu.audio.domain.FeituAudio;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 录音Mapper接口
 *
 * @author feitu
 * @date 2024-02-21
 */
public interface FeituAudioMapper extends BaseMapper<FeituAudio>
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
     * 删除录音
     *
     * @param audioId 录音主键
     * @return 结果
     */
    public int deleteFeituAudioByAudioId(Long audioId);

    /**
     * 批量删除录音
     *
     * @param audioIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituAudioByAudioIds(Long[] audioIds);

    List<Long> selectAudioListId(Long audioId);

}
