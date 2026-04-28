package com.mbridge.msdk.mbbid.common;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26359c;

    public c(String str, String str2) {
        this.f26357a = str;
        this.f26358b = str2;
    }

    public String getmFloorPrice() {
        return this.f26359c;
    }

    public String getmPlacementId() {
        return this.f26357a;
    }

    public String getmUnitId() {
        return this.f26358b;
    }

    public void setmFloorPrice(String str) {
        this.f26359c = str;
    }

    public void setmPlacementId(String str) {
        this.f26357a = str;
    }

    public void setmUnitId(String str) {
        this.f26358b = str;
    }

    public c(String str, String str2, String str3) {
        this.f26357a = str;
        this.f26358b = str2;
        this.f26359c = str3;
    }
}
