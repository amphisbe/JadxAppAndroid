package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2154bn implements InterfaceC1848Sh {
    public static byte[] A04;
    public Context A00;
    public final InterfaceC1847Sg A02;
    public final AtomicBoolean A03 = new AtomicBoolean(false);
    public C1845Se A01 = A00();

    static {
        A03();
    }

    public static String A01(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{113, 101, 122, 106, 102, 112, 97, 97, 124, 123, 114, 102, 106, 126, 112, 108};
    }

    public C2154bn(Context context, InterfaceC1847Sg interfaceC1847Sg) {
        this.A00 = context;
        this.A02 = interfaceC1847Sg;
    }

    private C1845Se A00() {
        return C1845Se.A00(AbstractC1921Ve.A00(this.A00).getString(A01(0, 16, 100), null));
    }

    private void A02() {
        this.A02.ABw(new C2211ci(this));
    }

    public final void A04(String[] strArr, Integer num, Integer num2) {
        C1845Se c1845Se = new C1845Se(strArr, num, num2);
        C1845Se newSettings = this.A01;
        if (c1845Se.equals(newSettings)) {
            return;
        }
        this.A01 = c1845Se;
        this.A03.set(true);
        SharedPreferences.Editor editorEdit = AbstractC1921Ve.A00(this.A00).edit();
        C1845Se newSettings2 = this.A01;
        editorEdit.putString(A01(0, 16, 100), newSettings2.A07()).apply();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1848Sh
    public final C1845Se A7c() {
        A02();
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1848Sh
    public final boolean AAY() {
        A02();
        if (this.A01 == null) {
            return false;
        }
        Set<String> setA0a = U7.A0a(this.A00);
        String identifier = this.A01.A07();
        Iterator<String> it = setA0a.iterator();
        while (it.hasNext()) {
            if (identifier.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1848Sh
    public final boolean AJC() {
        A02();
        return this.A03.getAndSet(false);
    }
}
