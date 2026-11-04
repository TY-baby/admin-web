package com.feitu.hunt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.hunt.pojo.dto.LuckyHuntGiftDTO;
import com.feitu.hunt.pojo.entity.LuckyHuntGift;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_lucky_hunt_gift(幸运夺宝-礼物子表)】的数据库操作Mapper
 * @createDate 2024-02-27 11:43:15
 * @Entity com.feitu.pojo.entity.LuckyHuntGift
 */
public interface LuckyHuntGiftMapper extends BaseMapper<LuckyHuntGift> {

    List<LuckyHuntGiftVO> getList(@Param("dto") LuckyHuntGiftDTO dto);

    List<LuckyHuntGift> getExcelList(@Param("dto") LuckyHuntGiftDTO dto);
}




