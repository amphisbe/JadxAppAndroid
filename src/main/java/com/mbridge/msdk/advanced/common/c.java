package com.mbridge.msdk.advanced.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f24214a = new HashMap();

    public static void a(String str, boolean z3) {
        f24214a.put(str, Boolean.valueOf(z3));
    }

    public static void b(String str) {
        f24214a.remove(str);
    }

    public static boolean a(String str) {
        if (f24214a.containsKey(str)) {
            return f24214a.get(str).booleanValue();
        }
        return false;
    }
}
