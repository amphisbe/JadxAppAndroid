package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2453gi {
    public static byte[] A03;
    public final O1 A00;
    public final InterfaceC2263dZ A01;
    public final List<C2452gh> A02;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-11, -10, -29, -10, -21, -11, -10, -21, -27, -11, -60, -75, -61, -60, -61};
    }

    public C2453gi(List<AbstractC1738Nz> list, Bundle bundle, InterfaceC2263dZ interfaceC2263dZ) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC2263dZ;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(A00(10, 5, 76));
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.A02.add(new C2452gh(list.get(i7), (Bundle) parcelableArrayList.get(i7)));
        }
        this.A00 = (O1) X2.A00(bundle.getByteArray(A00(0, 10, 126)));
    }

    public C2453gi(List<AbstractC1738Nz> list, InterfaceC2263dZ interfaceC2263dZ) {
        this.A02 = new ArrayList(list.size());
        this.A01 = interfaceC2263dZ;
        Iterator<AbstractC1738Nz> it = list.iterator();
        while (it.hasNext()) {
            this.A02.add(new C2452gh(it.next()));
        }
        this.A00 = new O1();
    }

    public final Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(0, 10, 126), X2.A01(this.A00));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.A02.size());
        Iterator<C2452gh> it = this.A02.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = it.next().A05();
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(A00(10, 5, 76), arrayList);
        return bundle;
    }

    public final O1 A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        Iterator<C2452gh> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A06();
        }
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double d9, double d10) {
        if (d10 >= 0.0d) {
            this.A00.A05(d9, d10);
        }
        double dA9N = this.A01.A9N();
        this.A00.A04(d9, dA9N);
        Iterator<C2452gh> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A07(d9, dA9N);
        }
    }
}
