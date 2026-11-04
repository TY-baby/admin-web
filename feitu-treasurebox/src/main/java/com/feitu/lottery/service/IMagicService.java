package com.feitu.lottery.service;

import com.feitu.lottery.domain.MagicParmVO;
import com.feitu.lottery.domain.MgaicVO;

public interface IMagicService {

    /**
     * 塔罗牌开始游戏10
     * @param magicParmVO
     * @return
     */
    MgaicVO startGame10(MagicParmVO magicParmVO);

    /**
     * 塔罗牌开始游戏100
     * @param magicParmVO
     * @return
     */
    MgaicVO startGame100(MagicParmVO magicParmVO);

    /**
     * 塔罗牌开始游戏1000
     * @param magicParmVO
     * @return
     */
    MgaicVO startGame1000(MagicParmVO magicParmVO);

}
