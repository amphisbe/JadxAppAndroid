package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes3.dex */
public class AdvancedNativeBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26374e;

    public AdvancedNativeBidRequestParams(String str, String str2, int i7, int i9) {
        super(str, str2);
        this.f26373d = i9;
        this.f26374e = i7;
    }

    public int getHeight() {
        return this.f26373d;
    }

    public int getWidth() {
        return this.f26374e;
    }

    public void setHeight(int i7) {
        this.f26373d = i7;
    }

    public void setWidth(int i7) {
        this.f26374e = i7;
    }

    public AdvancedNativeBidRequestParams(String str, String str2, String str3, int i7, int i9) {
        super(str, str2, str3);
        this.f26373d = i9;
        this.f26374e = i7;
    }
}
