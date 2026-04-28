package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: classes.dex */
public class PAGErrorModel {
    private final int ZAy;
    private final String ed;

    public PAGErrorModel(int i7, String str) {
        this.ZAy = i7;
        this.ed = str;
    }

    public int getErrorCode() {
        return this.ZAy;
    }

    public String getErrorMessage() {
        return this.ed;
    }
}
