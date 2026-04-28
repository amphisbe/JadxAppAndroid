package com.bytedance.adsdk.ZAy.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class ed extends RuntimeException {
    public ed(String str, Throwable th) {
        super("Unable to parse expression:".concat(String.valueOf(str)), th);
    }
}
