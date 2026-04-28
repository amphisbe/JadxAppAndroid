package com.bytedance.vcloud.cacheModule.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UriUtils {
    private static String TruncateUrlPage(String str) {
        String str2;
        String strTrim = str.trim();
        String[] strArrSplit = strTrim.split("[?]");
        if (strTrim.length() <= 1 || strArrSplit.length <= 1 || (str2 = strArrSplit[1]) == null) {
            return null;
        }
        return str2;
    }

    public static Map<String, String> parseQuery(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("[&]")) {
            String[] strArrSplit = str2.split("[=]");
            if (strArrSplit.length > 1) {
                map.put(strArrSplit[0], strArrSplit[1]);
            } else if (!strArrSplit[0].equals("")) {
                map.put(strArrSplit[0], "");
            }
        }
        return map;
    }

    public static Map<String, String> parseURLParam(String str) {
        String strTruncateUrlPage = TruncateUrlPage(str);
        return strTruncateUrlPage == null ? new HashMap() : parseQuery(strTruncateUrlPage);
    }
}
