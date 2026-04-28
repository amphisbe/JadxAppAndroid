package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes3.dex */
public class BannerBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26376e;

    public BannerBidRequestParams(String str, String str2, int i7, int i9) {
        super(str, str2);
        this.f26375d = i9;
        this.f26376e = i7;
    }

    public int getHeight() {
        return this.f26375d;
    }

    public int getWidth() {
        return this.f26376e;
    }

    public void setHeight(int i7) {
        this.f26375d = i7;
    }

    public void setWidth(int i7) {
        this.f26376e = i7;
    }

    public BannerBidRequestParams(String str, String str2, String str3, int i7, int i9) {
        super(str, str2, str3);
        this.f26375d = i9;
        this.f26376e = i7;
    }
}
