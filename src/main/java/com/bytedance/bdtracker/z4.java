package com.bytedance.bdtracker;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y4 f18089a = new y4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, String> f18090b = new ConcurrentHashMap();

    public static String a(String str) {
        Map<String, String> map = f18090b;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String strA = f18089a.a(str);
        if (strA != null) {
            map.put(str, strA);
        }
        return strA;
    }
}
