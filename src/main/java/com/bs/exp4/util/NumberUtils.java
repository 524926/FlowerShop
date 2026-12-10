package com.bs.exp4.util;

import java.math.BigDecimal;


public class NumberUtils {

    private NumberUtils() {
    }

    /**
     * 将字符串转化成BigDecimal类型的数字
     * @param str
     * @return
     */
    public static BigDecimal toBigDecimal(String str){
        if (str==null||str.isEmpty()){
            return null;
        }
        try {
            return new BigDecimal(str.trim());
        }catch (NumberFormatException e){
            return null;
        }
    }
}
