package com.feitu.app.mapper;

import java.util.List;

import com.feitu.app.domain.FeituUserLogOff;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户个人信息Mapper接口
 *
 * @author feitu
 * @date 2024-01-15
 */
public interface FeituUserLogOffMapper extends BaseMapper<FeituUserLogOff> {
    /**
     * 查询用户个人信息
     *
     * @param userId 用户个人信息主键
     * @return 用户个人信息
     */
    public FeituUserLogOff selectFeituUserById(Long userId);

    /**
     * 查询用户个人信息列表
     *
     * @param feituUser 用户个人信息
     * @return 用户个人信息集合
     */
    public List<FeituUserLogOff> selectFeituUserList(FeituUserLogOff feituUser);


    /**
     * 修改用户个人信息
     *
     * @param userId 用户id
     * @return 结果
     */
    public int updateFeituUser(@Param("status") String status,
                               @Param("userId") Long userId);

}
