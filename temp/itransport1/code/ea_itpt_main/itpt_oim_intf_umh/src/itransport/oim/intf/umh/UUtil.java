package itransport.oim.intf.umh;

import java.util.StringTokenizer;

/**
 * <p>Title: UMH Interface - UUtil</p>
 * <p>Description: Provides basic utility functions - STATIC FUNCTIONS ONLY</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

public class UUtil {
    public static String getPkgName(String fqClassName) {
        String pkgName = "";
        StringTokenizer fqClassNameTokens = new StringTokenizer(fqClassName, ".");
        if (fqClassNameTokens.countTokens() > 0) {
            pkgName = fqClassNameTokens.nextToken();
        }
        return pkgName;
    }

    public static String getImmediateClassName(String fqClassName) {
        String immediateClassName = "";
        StringTokenizer fqClassNameTokens = new StringTokenizer(fqClassName, ".");
        if (fqClassNameTokens.countTokens() > 0) {
            while (fqClassNameTokens.hasMoreTokens()) {
                immediateClassName = fqClassNameTokens.nextToken();
            }
        }
        return immediateClassName;
    }

    public static String replaceStr(String orgStr, String delimStr, String repStr, boolean returnDelims) {
        String preStr = "";
        String postStr = "";
        String finalStr = "";
        StringTokenizer orgStrTokens;
        orgStrTokens = new StringTokenizer(orgStr, delimStr, returnDelims);
        if (orgStrTokens.countTokens() > 0) {
            preStr = orgStrTokens.nextToken();
            if (orgStrTokens.hasMoreTokens()) {
                postStr = orgStrTokens.nextToken();
            }
            if ((preStr.length() > 0) && (postStr.length() > 0)) {
                finalStr = preStr + repStr + postStr;
            }
        }
        return finalStr;
    }

    public static int getStrArrayEltCnt(String[] strArray) {
        for (int i = 0; i < strArray.length; i++) {
            if (strArray[i] == null) {
                return (i + 1);
            }
            if ((i == strArray.length - 1) && (strArray[strArray.length - 1] != null)) {
                return strArray.length;
            }
        }
        return 0;
    }
}