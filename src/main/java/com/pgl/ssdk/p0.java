package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class p0 extends m0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Context f30701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f30702o;

    public p0(Context context, int i7) {
        super(context);
        this.f30701n = context;
        this.f30702o = i7;
    }

    @Override // com.pgl.ssdk.m0
    public String a() {
        int i7 = this.f30702o;
        if (i7 == 222) {
            return "/ssdk/v2/r?os=0&ver=7.5.0.0.overseas-rc.0&mode=1&app_ver=" + b0.h(this.f30701n) + "&region=" + d0.a() + "&did=" + com.pgl.ssdk.ces.b.d() + "&aid=" + com.pgl.ssdk.ces.b.c();
        }
        if (i7 != 301) {
            return null;
        }
        return "/ssdk/sd/token?os=android&app_id=" + com.pgl.ssdk.ces.b.c() + "&did=" + com.pgl.ssdk.ces.b.d() + "&app_ver=" + b0.h(this.f30701n) + "&platform=android&ver=7.5.0.0.overseas-rc.0&mode=1";
    }

    @Override // com.pgl.ssdk.m0
    public void a(int i7, byte[] bArr) {
        try {
            if (i7 == 200) {
                int i9 = this.f30702o;
                if (i9 == 222) {
                    ((Integer) com.pgl.ssdk.ces.a.meta(223, null, bArr)).getClass();
                    return;
                }
                if (i9 == 301) {
                    Object objA = f1.a(bArr);
                    u0.b("write token result = ".concat(String.valueOf(objA)));
                    if ((objA instanceof Integer) && ((Integer) objA).intValue() == 0) {
                        u0.b("write token succ");
                        f1.f30647a = 200;
                        return;
                    } else {
                        if (objA instanceof String) {
                            f1.f30649c = (String) objA;
                            f1.f30647a = 200;
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            n0.b(this.f30701n);
        } catch (Throwable unused) {
        }
    }
}
