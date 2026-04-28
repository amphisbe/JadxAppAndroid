package com.mbridge.msdk.mbbanner.common.data;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f26203c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f26204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f26205e;

    public b(String str, String str2, int i7, int i9) {
        this.f26201a = str;
        this.f26202b = str2;
        this.f26204d = i7;
        this.f26205e = i9;
    }

    public void a(int i7) {
        this.f26204d = i7;
    }

    public void b(String str) {
        this.f26202b = str;
    }

    public int c() {
        return this.f26204d;
    }

    public String d() {
        return this.f26202b;
    }

    public String a() {
        return this.f26203c;
    }

    public int b() {
        return this.f26205e;
    }

    public void a(String str) {
        this.f26203c = str;
    }
}
