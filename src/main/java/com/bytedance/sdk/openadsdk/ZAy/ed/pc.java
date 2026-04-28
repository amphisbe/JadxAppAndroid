package com.bytedance.sdk.openadsdk.ZAy.ed;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.hjQ;

/* JADX INFO: loaded from: classes.dex */
public class pc implements PAGNativeAdData {
    private final ZAy ZAy;

    public pc(ZAy zAy) {
        this.ZAy = zAy;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdChoicesView() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.par();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.cMH();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.HFI();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.ys();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.JXf();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        return hjQ.ys(this.ZAy.ZAy) ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.qQ();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        ZAy zAy = this.ZAy;
        if (zAy != null) {
            return zAy.pc();
        }
        return null;
    }
}
