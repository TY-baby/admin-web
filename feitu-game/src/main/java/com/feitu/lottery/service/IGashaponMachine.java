package com.feitu.lottery.service;

import com.feitu.core.domain.AjaxResult;
import com.feitu.lottery.domain.GashDTO;
import com.feitu.lottery.domain.GashaponDTO;
import com.feitu.lottery.domain.GashaponVO;
import com.feitu.lottery.domain.GetBack;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface IGashaponMachine {

    /**
     * 计算实际收益
     * @return
     */
//    public BigDecimal screenUserPirze();




    /**
     * 新版扭蛋开始游戏
     * @return
     */
    List<GashaponVO> openGashaponGame();


    Map<String, Object> getToken();

    int countdown();
}
