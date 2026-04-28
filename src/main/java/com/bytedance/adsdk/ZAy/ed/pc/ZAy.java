package com.bytedance.adsdk.ZAy.ed.pc;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum ZAy implements ys {
    TRUE,
    FALSE,
    NULL;


    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final Map<String, ZAy> f17121pc = new HashMap(128);

    static {
        for (ZAy zAy : values()) {
            f17121pc.put(zAy.name().toLowerCase(), zAy);
        }
    }

    public static ZAy ZAy(String str) {
        return f17121pc.get(str.toLowerCase());
    }
}
