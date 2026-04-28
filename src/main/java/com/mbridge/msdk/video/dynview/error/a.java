package com.mbridge.msdk.video.dynview.error;

/* JADX INFO: loaded from: classes3.dex */
public enum a {
    NOT_FOUND_VIEWOPTION(-1, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-2, "Context is null"),
    NOT_FOUND_LAYOUTNAME(-3, "layout xml name is null"),
    CAMPAIGNEX_IS_NULL(-4, "Campaign size only one"),
    VIEW_CREATE_ERROR(-5, "view create error"),
    NOT_FOUND_ROOTVIEW(-6, "rootview is null");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f29384b;

    a(int i7, String str) {
        this.f29383a = i7;
        this.f29384b = str;
    }

    public int a() {
        return this.f29383a;
    }

    public String b() {
        return this.f29384b;
    }
}
