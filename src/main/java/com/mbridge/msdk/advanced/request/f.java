package com.mbridge.msdk.advanced.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24369e;

    public void a(String str) {
        this.f24366b = str;
    }

    public int b() {
        return this.f24368d;
    }

    public int c() {
        return this.f24367c;
    }

    public int d() {
        return this.f24365a;
    }

    public String e() {
        return this.f24366b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NativeAdvancedV3ParamsEntity{reqType=");
        sb2.append(this.f24365a);
        sb2.append(", session_id='");
        sb2.append(this.f24366b);
        sb2.append("', offset=");
        sb2.append(this.f24367c);
        sb2.append(", expectWidth=");
        sb2.append(this.f24368d);
        sb2.append(", expectHeight=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f24369e, '}');
    }

    public int a() {
        return this.f24369e;
    }

    public void b(int i7) {
        this.f24368d = i7;
    }

    public void c(int i7) {
        this.f24367c = i7;
    }

    public void d(int i7) {
        this.f24365a = i7;
    }

    public void a(int i7) {
        this.f24369e = i7;
    }
}
