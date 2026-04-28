package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: classes.dex */
public class PAGImageItem {
    private final String JXf;
    private final int ZAy;
    private final int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private float f18378pc;

    public PAGImageItem(int i7, int i9, String str, float f5) {
        this.ZAy = i7;
        this.ed = i9;
        this.JXf = str;
        this.f18378pc = f5;
    }

    public float getDuration() {
        return this.f18378pc;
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

    public PAGImageItem(int i7, int i9, String str) {
        this(i7, i9, str, 0.0f);
    }
}
