package com.feitu.hunt.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.hunt.pojo.entity.HuntRecord;
import com.feitu.hunt.pojo.vo.HuntMoneyRecordVO;
import com.feitu.hunt.pojo.vo.HuntRecordVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_hunt_record(幸运夺宝记录表 夺宝-礼物-用户关联表)】的数据库操作Mapper
 * @createDate 2024-02-29 10:39:31
 * @Entity com.feitu.hunt.pojo.entity.HuntRecord
 */
public interface HuntRecordMapper extends BaseMapper<HuntRecord> {

    List<HuntRecordVO> getVOListByUserId(@Param("huntId") Long huntId, @Param("userId") Long userId);

    HuntMoneyRecordVO huntStatistics();

    HuntMoneyRecordVO huntStatisticsHis();

    List<HuntRecordVO> getVOList(@Param("huntRecord") HuntRecord huntRecord);

    List<HuntRecord> listRecord(@Param("dto") HuntRecord dto);
}




