package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes.dex */
public class TTImage {
    private final String JXf;
    private final int ZAy;
    private final int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private double f18326pc;

    public TTImage(int i7, int i9, String str, double d9) {
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = str;
        this.f18326pc = d9;
    }

    public double getDuration() {
        return this.f18326pc;
    }

    public int getHeight() {
        return this.ZAy;
    }

    public String getImageUrl() {
        return this.JXf;
    }

    public int getWidth() {
        return this.ed;
    }

    public boolean isValid() {
        String str;
        return this.ZAy > 0 && this.ed > 0 && (str = this.JXf) != null && str.length() > 0;
    }

    public TTImage(int i7, int i9, String str) {
        this(i7, i9, str, 0.0d);
    }
}
