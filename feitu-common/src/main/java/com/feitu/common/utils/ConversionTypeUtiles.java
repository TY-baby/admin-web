package com.feitu.common.utils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

import static com.feitu.common.constant.NumberConstant.TEN_THOUSAND_LONG;
import static com.feitu.common.constant.NumberConstant.TEN_THOUSAND_STRING;

public class ConversionTypeUtiles {

    /**
     * Object转BigDecimal类型
     *
     * @param value 要转的object类型
     * @return 转成的BigDecimal类型数据
     */
    public static BigDecimal getBigDecimal(Object value) {
        BigDecimal ret = null;
        if (value != null) {
            if (value instanceof BigDecimal) {
                ret = (BigDecimal) value;
            } else if (value instanceof String) {
                ret = new BigDecimal((String) value);
            } else if (value instanceof BigInteger) {
                ret = new BigDecimal((BigInteger) value);
            } else if (value instanceof Number) {
                ret = new BigDecimal(((Number) value).doubleValue());
            } else {
                throw new ClassCastException("Not possible to coerce [" + value + "] from class " + value.getClass() + " into a BigDecimal.");
            }
        }
        return ret;
    }

    /**
     * 将int型整数转成有符号的32位二进制数
     */
    public static String intTo32BitBinary(int x) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 32; i++) {
            sb.append(x & 1);
            x = x >>> 1;
        }
        //得到32位的二进制字符串
        return sb.reverse().toString();
    }

    /**
     * 魅力值单位转换
     */
    public static String conversion(BigDecimal charm) {
        BigDecimal oneThousand = new BigDecimal(TEN_THOUSAND_STRING); // 10000
        if (charm.compareTo(oneThousand) < 0) return charm.setScale(0, RoundingMode.HALF_UP).toString() ;
//        MathContext mc = new MathContext(4, RoundingMode.HALF_UP); // 设置精度为4位，舍入模式为四舍五入
        BigDecimal result = charm.divide(new BigDecimal("1"));
        result = result.setScale(0, RoundingMode.HALF_UP); // 保留两位小数
        return String.format("%s", result.toString());

    }
}
