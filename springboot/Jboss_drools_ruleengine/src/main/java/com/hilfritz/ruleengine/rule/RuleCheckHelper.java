package com.hilfritz.ruleengine.rule;

public class RuleCheckHelper {
    public static boolean isTheSame(String str1, String str2){
        if (str1.toLowerCase().equalsIgnoreCase(str2.toLowerCase())){
            return true;
        }
        return false;
    }
    public static boolean isNameValid(String str){
        if (str==null){
            return false;
        }
        if (str.length()<1){
            return false;
        }
        return true;
    }


}
