package com.feitu.broadcast.utils;

import com.feitu.broadcast.domain.BroadcastCard;
import com.feitu.broadcast.domain.dto.BroadcastCardDto;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
import com.feitu.common.utils.bean.BeanUtils;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalTime;

public class ProcessDateTimeUtiles {
    public static BroadcastCardVo poTovo(BroadcastCard po){
        BroadcastCardVo vo=new BroadcastCardVo();
        BeanUtils.copyProperties(po,vo);
//        if(po.getEffectiveDateEnd()!=null)vo.setEffectiveDateEnd(po.getEffectiveDateEnd().atTime(LocalTime.of(0,0,0)));
//        if(po.getEffectiveDateStart()!=null)vo.setEffectiveDateStart(po.getEffectiveDateStart().atTime(LocalTime.of(0,0,0)));
//        if(po.getEffectiveTimeEnd()!=null)vo.setEffectiveTimeEnd(po.getEffectiveTimeEnd().atDate(LocalDate.of(0,0,0)));
//        if(po.getEffectiveTimeStart()!=null)vo.setEffectiveTimeStart(po.getEffectiveTimeStart().atDate(LocalDate.of(0,0,0)));
        return vo;
    }
    public static BroadcastCard dtoTopo(BroadcastCardDto dto){
        BroadcastCard po=new BroadcastCard();
        BeanUtils.copyProperties(dto,po);
//        if(dto.getEffectiveDateEnd()!=null)po.setEffectiveDateEnd(dto.getEffectiveDateEnd().toLocalDate());
//        if(dto.getEffectiveDateStart()!=null)po.setEffectiveDateStart(dto.getEffectiveDateStart().toLocalDate());
//        if(dto.getEffectiveTimeEnd()!=null)po.setEffectiveTimeEnd(dto.getEffectiveTimeEnd().toLocalTime());
//        if(dto.getEffectiveTimeStart()!=null)po.setEffectiveTimeStart(dto.getEffectiveTimeStart().toLocalTime());
        return po;
    }
}
