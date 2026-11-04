package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Seapeople;
import com.feitu.treasurebox.mapper.SeapeopleMapper;
import com.feitu.treasurebox.service.ISeapeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 人鱼玩法Service业务层处理
 *
 * @author feitu
 * @date 2023-11-15
 */
@Service
public class SeapeopleServiceImpl extends ServiceImpl<SeapeopleMapper, Seapeople> implements ISeapeopleService {
    @Autowired
    private SeapeopleMapper seapeopleMapper;

    /**
     * 查询人鱼玩法
     *
     * @param id 人鱼玩法主键
     * @return 人鱼玩法
     */
    @Override
    public Seapeople selectSeapeopleById(Long id) {
        return seapeopleMapper.selectSeapeopleById(id);
    }

    /**
     * 查询人鱼玩法列表
     *
     * @param seapeople 人鱼玩法
     * @return 人鱼玩法
     */
    @Override
    public List<Seapeople> selectSeapeopleList(Seapeople seapeople) {
        return seapeopleMapper.selectSeapeopleList(seapeople);
    }

    /**
     * 新增人鱼玩法
     *
     * @param seapeople 人鱼玩法
     * @return 结果
     */
    @Override
    public int insertSeapeople(Seapeople seapeople) {
            return seapeopleMapper.insertSeapeople(seapeople);
    }

    /**
     * 修改人鱼玩法
     *
     * @param seapeople 人鱼玩法
     * @return 结果
     */
    @Override
    public int updateSeapeople(Seapeople seapeople) {
        return seapeopleMapper.updateSeapeople(seapeople);
    }

    /**
     * 批量删除人鱼玩法
     *
     * @param ids 需要删除的人鱼玩法主键
     * @return 结果
     */
    @Override
    public int deleteSeapeopleByIds(Long[] ids) {
        return seapeopleMapper.deleteSeapeopleByIds(ids);
    }

    /**
     * 删除人鱼玩法信息
     *
     * @param id 人鱼玩法主键
     * @return 结果
     */
    @Override
    public int deleteSeapeopleById(Long id) {
        return seapeopleMapper.deleteSeapeopleById(id);
    }
}
