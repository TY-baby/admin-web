package com.feitu.lottery.domain;

import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.treasurebox.domain.Treasurebox;
import lombok.Data;

import java.util.List;

@Data
public class BoxGiftDTO {
    private Treasurebox treasurebox; //宝箱
    private List<Anchors> anchors;
/**
 * 大小礼物 svg 图片
 */


}
