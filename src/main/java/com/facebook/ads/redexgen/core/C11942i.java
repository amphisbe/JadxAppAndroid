package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C11942i extends IOException {
    public int A00;
    public boolean A01;

    @Deprecated
    public C11942i() {
    }

    @Deprecated
    public C11942i(String str) {
        super(str);
    }

    public C11942i(String str, Throwable th, boolean z3, int i7) {
        super(str, th);
        this.A01 = z3;
        this.A00 = i7;
    }

    public static C11942i A00(String str) {
        return new C11942i(str, null, false, 1);
    }

    public static C11942i A01(String str, Throwable th) {
        return new C11942i(str, th, true, 1);
    }

    public static C11942i A02(String str, Throwable th) {
        return new C11942i(str, th, true, 0);
    }
}
