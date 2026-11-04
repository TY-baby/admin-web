package com.feitu;

import com.feitu.hunt.pojo.entity.LuckyHunt;
import com.feitu.hunt.pojo.vo.LuckyHuntVO;

import java.math.BigDecimal;

public class ConvertTest {

    public static void main(String[] args) {
        LuckyHunt source = new LuckyHunt();
        source.setPrice(new BigDecimal("200"));
        source.setId(1L);
        source.setName("幸运夺宝");
        System.out.println("source:" + source.toString());
        LuckyHuntVO convert = source.convert(LuckyHuntVO.class);
        System.out.println("convertJSON:" + convert.toJson());

    }

}
