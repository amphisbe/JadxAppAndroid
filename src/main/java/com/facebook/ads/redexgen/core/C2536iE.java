package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2536iE extends MR {
    public static byte[] A06;
    public static final String A07;
    public C2538iG A00;
    public V4 A01;
    public boolean A02;
    public final C2249dL A03;
    public final US A04;
    public final AbstractC2023Ze A05;

    public static String A04(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A06 = new byte[]{-55, -56, -43, -43, -52, -39};
    }

    static {
        A05();
        A07 = C2536iE.class.getSimpleName();
    }

    public C2536iE(C2249dL c2249dL, US us, AbstractC2023Ze abstractC2023Ze, C2322eX c2322eX, MS ms, V4 v42) {
        super(c2249dL, ms, c2322eX);
        this.A04 = us;
        this.A05 = abstractC2023Ze;
        this.A03 = c2249dL;
        this.A01 = v42;
    }

    @Override // com.facebook.ads.redexgen.core.MR
    public final void A08(Map<String, String> map) {
        String string;
        if (this.A00 != null && !TextUtils.isEmpty(this.A00.A7G())) {
            this.A03.A0F().A3D();
            AbstractC1736Nw.A02(this.A00.A05(), X0.A00(A04(0, 6, 50)));
            this.A04.AB5(this.A00.A7G(), map);
            if (U7.A19(this.A03)) {
                if (this.A01 == V4.A09) {
                    string = AdPlacementType.MEDIUM_RECTANGLE.toString();
                } else {
                    string = AdPlacementType.BANNER.toString();
                }
                W2 w2A00 = W2.A00(this.A03);
                String placementType = this.A00.A7G();
                w2A00.A0E(string, placementType);
            }
        }
    }

    public final synchronized void A09() {
        if (!this.A02 && this.A00 != null) {
            this.A02 = true;
            if (!TextUtils.isEmpty(this.A00.A03())) {
                XJ.A00(new C2537iF(this));
            }
        }
    }

    public final void A0A(C2538iG c2538iG) {
        this.A00 = c2538iG;
    }
}
