package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.JXf;

/* JADX INFO: loaded from: classes.dex */
public final class PAGBannerSize {
    private int JXf = 1;
    private int ZAy;
    private int ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18373pc;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(300, 250);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);

    public PAGBannerSize(int i7, int i9) {
        this.ZAy = i7;
        this.ed = i9;
    }

    public static PAGBannerSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context context, int i7) {
        int iZAy = JXf.ZAy(context, i7, 0);
        if (iZAy == JXf.ZAy) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i7, iZAy);
        pAGBannerSize.JXf = 2;
        return pAGBannerSize;
    }

    public static PAGBannerSize getCurrentOrientationInlineAdaptiveBannerAdSize(Context context, int i7) {
        int iZAy = JXf.ZAy(context, 0);
        if (iZAy == JXf.ZAy) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i7, 0);
        pAGBannerSize.f18373pc = iZAy;
        pAGBannerSize.JXf = 3;
        return pAGBannerSize;
    }

    public static PAGBannerSize getInlineAdaptiveBannerAdSize(int i7, int i9) {
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i7, 0);
        pAGBannerSize.f18373pc = i9;
        pAGBannerSize.JXf = 3;
        return pAGBannerSize;
    }

    public int getHeight() {
        return this.ed;
    }

    public int getMaxHeight() {
        return this.f18373pc;
    }

    public int getType() {
        return this.JXf;
    }

    public int getWidth() {
        return this.ZAy;
    }
}
