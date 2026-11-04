package com.feitu.unionApplication.service.impl;

import java.util.List;
import java.util.Objects;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.feitu.common.exception.BusinessException;
import com.feitu.common.exception.ResponseCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.unionApplication.mapper.UnionApplicationMapper;
import com.feitu.unionApplication.domain.UnionApplication;
import com.feitu.unionApplication.service.IUnionApplicationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 工会申请Service业务层处理
 *
 * @author feitu
 * @date 2024-01-28
 */
@Service
public class UnionApplicationServiceImpl extends ServiceImpl<UnionApplicationMapper, UnionApplication> implements IUnionApplicationService {
    @Autowired
    private UnionApplicationMapper unionApplicationMapper;

    /**
     * 查询工会申请
     *
     * @param unionApplicationId 工会申请主键
     * @return 工会申请
     */
    @Override
    public UnionApplication selectUnionApplicationByUnionApplicationId(String unionApplicationId) {
        return unionApplicationMapper.selectUnionApplicationByUnionApplicationId(unionApplicationId);
    }

    /**
     * 查询工会申请列表
     *
     * @param unionApplication 工会申请
     * @return 工会申请
     */
    @Override
    public List<UnionApplication> selectUnionApplicationList(UnionApplication unionApplication) {
        return unionApplicationMapper.selectUnionApplicationList(unionApplication);
    }

    /**
     * 新增工会申请
     *
     * @param unionApplication 工会申请
     * @return 结果
     */
    @Override
    public int insertUnionApplication(UnionApplication unionApplication) {
            return unionApplicationMapper.insertUnionApplication(unionApplication);
    }

    /**
     * 修改工会申请
     *
     * @param unionApplication 工会申请
     * @return 结果
     */
    @Override
    public int updateUnionApplication(UnionApplication unionApplication) {
        return unionApplicationMapper.updateUnionApplication(unionApplication);
    }

    /**
     * 批量删除工会申请
     *
     * @param unionApplicationIds 需要删除的工会申请主键
     * @return 结果
     */
    @Override
    public int deleteUnionApplicationByUnionApplicationIds(String[] unionApplicationIds) {
        return unionApplicationMapper.deleteUnionApplicationByUnionApplicationIds(unionApplicationIds);
    }

    /**
     * 删除工会申请信息
     *
     * @param unionApplicationId 工会申请主键
     * @return 结果
     */
    @Override
    public int deleteUnionApplicationByUnionApplicationId(String unionApplicationId) {
        return unionApplicationMapper.deleteUnionApplicationByUnionApplicationId(unionApplicationId);
    }

    @Override
    public int unionApp(UnionApplication unionApplication) {
        QueryWrapper<UnionApplication> wrapper = new QueryWrapper<>();
        wrapper.eq("feitu_id",unionApplication.getFeituId());
//        Integer i = unionApplicationMapper.selectCount(wrapper);
        UnionApplication unionApplication1 = unionApplicationMapper.selectOne(wrapper);
        if(Objects.nonNull(unionApplication1)) throw new BusinessException(ResponseCode.RESPONSE_CODE_40046);
        return unionApplicationMapper.insertUnionApplication(unionApplication);
    }
}
