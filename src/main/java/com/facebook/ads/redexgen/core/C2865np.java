package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.np, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2865np implements InterfaceC12333v {
    public static final List<C2866nq> A01 = new ArrayList(50);
    public final Handler A00;

    public C2865np(Handler handler) {
        this.A00 = handler;
    }

    public static C2866nq A00() {
        C2866nq c2866nq;
        synchronized (A01) {
            c2866nq = A01.isEmpty() ? new C2866nq() : A01.remove(A01.size() - 1);
        }
        return c2866nq;
    }

    public static void A01(C2866nq c2866nq) {
        synchronized (A01) {
            if (A01.size() < 50) {
                A01.add(c2866nq);
            }
        }
    }

    public final boolean A03(Runnable runnable) {
        return this.A00.post(runnable);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final Looper A8J() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final boolean A9f(int i7) {
        return this.A00.hasMessages(i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final C2866nq AC7(int i7) {
        return A00().A01(this.A00.obtainMessage(i7), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final C2866nq AC8(int i7, int i9, int i10) {
        return A00().A01(this.A00.obtainMessage(i7, i9, i10), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final C2866nq AC9(int i7, int i9, int i10, Object obj) {
        return A00().A01(this.A00.obtainMessage(i7, i9, i10, obj), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final C2866nq ACA(int i7, Object obj) {
        return A00().A01(this.A00.obtainMessage(i7, obj), this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final void AHj(int i7) {
        this.A00.removeMessages(i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final boolean AIQ(int i7) {
        return this.A00.sendEmptyMessage(i7);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final boolean AIR(int i7, long j) {
        return this.A00.sendEmptyMessageAtTime(i7, j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC12333v
    public final boolean AIT(InterfaceC12323u interfaceC12323u) {
        return ((C2866nq) interfaceC12323u).A03(this.A00);
    }
}
