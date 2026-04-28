package com.bytedance.adsdk.ed;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class VN {
    private final Map<String, String> ZAy;
    private boolean ed;

    public String ZAy(String str) {
        return str;
    }

    public final String ed(String str, String str2) {
        if (this.ed && this.ZAy.containsKey(str2)) {
            return this.ZAy.get(str2);
        }
        String strZAy = ZAy(str, str2);
        if (this.ed) {
            this.ZAy.put(str2, strZAy);
        }
        return strZAy;
    }

    public String ZAy(String str, String str2) {
        return ZAy(str2);
    }
}
