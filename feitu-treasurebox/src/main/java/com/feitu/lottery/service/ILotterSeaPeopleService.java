package com.feitu.lottery.service;

import com.feitu.lottery.domain.SeaPeopleVO;
import com.feitu.lottery.domain.SeapeopleReturnVO;
import com.feitu.treasurebox.domain.Seapeople;

import java.util.List;

/**
 * 扭蛋机
 */
public interface ILotterSeaPeopleService {

    /**
     * 扭蛋机10
     * @param seaPeopleVO
     * @return
     */
    public SeapeopleReturnVO playSeaPeopleGame10(SeaPeopleVO seaPeopleVO);

    /**
     * 扭蛋机100
     * @param seaPeopleVO
     * @return
     */
    public SeapeopleReturnVO playSeaPeopleGame100(SeaPeopleVO seaPeopleVO);

    /**
     * 扭蛋机1000
     * @param seaPeopleVO
     * @return
     */
    public SeapeopleReturnVO playSeaPeopleGame1000(SeaPeopleVO seaPeopleVO);

    /**
     * 创建扭蛋机奖池（测试）
     * @return
     */
    public List<Seapeople> creatPoole();

}
