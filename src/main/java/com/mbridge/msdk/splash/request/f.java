package com.mbridge.msdk.splash.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f27861e;

    public void a(String str) {
        this.f27858b = str;
    }

    public int b() {
        return this.f27860d;
    }

    public int c() {
        return this.f27859c;
    }

    public int d() {
        return this.f27857a;
    }

    public String e() {
        return this.f27858b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NativeAdvancedV3ParamsEntity{reqType=");
        sb2.append(this.f27857a);
        sb2.append(", session_id='");
        sb2.append(this.f27858b);
        sb2.append("', offset=");
        sb2.append(this.f27859c);
        sb2.append(", expectWidth=");
        sb2.append(this.f27860d);
        sb2.append(", expectHeight=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f27861e, '}');
    }

    public int a() {
        return this.f27861e;
    }

    public void b(int i7) {
        this.f27860d = i7;
    }

    public void c(int i7) {
        this.f27859c = i7;
    }

    public void d(int i7) {
        this.f27857a = i7;
    }

    public void a(int i7) {
        this.f27861e = i7;
    }
}
