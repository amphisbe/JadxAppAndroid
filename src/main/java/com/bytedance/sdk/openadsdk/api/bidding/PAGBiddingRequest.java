package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

/* JADX INFO: loaded from: classes.dex */
public class PAGBiddingRequest {
    private PAGBannerSize ZAy = null;
    private String ed = null;
    private String JXf = null;

    public String getAdxId() {
        return this.JXf;
    }

    public PAGBannerSize getBannerSize() {
        return this.ZAy;
    }

    public String getSlotId() {
        return this.ed;
    }

    public void setAdxId(String str) {
        this.JXf = str;
    }

    public void setBannerSize(PAGBannerSize pAGBannerSize) {
        this.ZAy = pAGBannerSize;
    }

    public void setSlotId(String str) {
        this.ed = str;
    }
}
