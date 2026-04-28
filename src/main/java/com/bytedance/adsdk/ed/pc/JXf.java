package com.bytedance.adsdk.ed.pc;

/* JADX INFO: loaded from: classes.dex */
public enum JXf {
    JSON(".json"),
    ZIP(".zip");

    public final String JXf;

    JXf(String str) {
        this.JXf = str;
    }

    public String ZAy() {
        return ".temp" + this.JXf;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.JXf;
    }
}
