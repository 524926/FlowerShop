package com.bs.exp4.util;

public class StrUtil {
    public static boolean isBlank(String s){
        if (s==null||s.isEmpty()||s.trim().isEmpty()){
            return true;
        }
        return false;
    }

    private StrUtil() {
    }
}
