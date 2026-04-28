package com.pgl.ssdk;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f30698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f30700c;

    public o0(Context context, int i7, Object[] objArr) {
        this.f30698a = context;
        this.f30699b = i7;
        this.f30700c = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f30699b == 222) {
                k0.a(this.f30698a).a();
            }
            byte[] bArr = (byte[]) com.pgl.ssdk.ces.a.meta(this.f30699b, this.f30698a, this.f30700c);
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            new p0(this.f30698a, this.f30699b).a(1, 2, bArr);
        } catch (Throwable unused) {
        }
    }
}
