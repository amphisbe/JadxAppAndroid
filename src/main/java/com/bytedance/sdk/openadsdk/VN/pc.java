package com.bytedance.sdk.openadsdk.VN;

/* JADX INFO: loaded from: classes.dex */
public enum pc {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");

    private String CjQ;

    pc(String str) {
        this.CjQ = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.CjQ;
    }
}
