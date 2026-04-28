package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: classes.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize ZAy;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.ZAy = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.ZAy;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.ZAy = pAGBannerSize;
    }
}
