package com.feitu.hunt.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.hunt.pojo.dto.LuckyHuntDTO;
import com.feitu.hunt.pojo.entity.LuckyHunt;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import com.feitu.hunt.pojo.vo.LuckyHuntVO;

import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_lucky_hunt(幸运夺宝父表)】的数据库操作Service
 * @createDate 2024-02-27 11:40:35
 */
public interface ILuckyHuntService extends IService<LuckyHunt> {

    List<LuckyHunt> getList(LuckyHunt luckyHunt);

    boolean initializeHuntPool(Long id);

    LuckyHuntVO getVOById(Long id);

    List<LuckyHuntGiftVO> lottery(LuckyHuntDTO dto);

    void w();

    String  r();
}
