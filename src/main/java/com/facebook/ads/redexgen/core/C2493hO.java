package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2493hO implements InterfaceC1689Ma {
    public static byte[] A02;
    public final /* synthetic */ C13146y A00;
    public final /* synthetic */ Runnable A01;

    static {
        A01();
    }

    public static String A00(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{64, 78, 68, 71, 78, 20, 79, 18, 77, 104, 109, 124, 120, 105, 126, 44, 101, ByteCompanionObject.MAX_VALUE, 44, 98, 121, 96, 96, 44, 99, 98, 44, 96, 99, 109, 104, 69, 98, 120, 105, 126, ByteCompanionObject.MAX_VALUE, 120, 101, 120, 101, 109, 96, 77, 104, 59, 28, 6, 23, 0, 1, 6, 27, 6, 27, 19, 30, 82, 27, 31, 2, 0, 23, 1, 1, 27, 29, 28, 82, 20, 27, 0, 23, 22, 63, 48, 1, 63, 61, 42, 55, 40, 55, 42, 39, 101, 106, 96, 118, 107, 109, 96, 42, 109, 106, 112, 97, 106, 112, 42, 101, 103, 112, 109, 107, 106, 42, 82, 77, 65, 83, 34, 51, 42, 109, 108, 75, 108, 118, 103, 112, 113, 118, 107, 118, 107, 99, 110, 78, 109, 101, 101, 107, 108, 101, 75, 111, 114, 112, 103, 113, 113, 107, 109, 108};
    }

    public C2493hO(C13146y c13146y, Runnable runnable) {
        this.A00 = c13146y;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADY(C2550iS c2550iS, String str, boolean z3) {
        this.A00.A07.A0C();
        boolean z7 = !TextUtils.isEmpty(str);
        if (z3 && z7) {
            try {
                Intent intent = new Intent(A00(85, 26, 62));
                intent.setData(WQ.A00(str));
                WB.A0D(this.A00.A0B, intent);
            } catch (W9 e2) {
                Throwable cause = e2.getCause();
                W9 cause2 = e2;
                if (cause != null) {
                    cause2 = e2.getCause();
                }
                this.A00.A0B.A08().AAy(A00(74, 11, 100), AbstractC1862Sv.A04, new C1863Sw(cause2));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADZ(C2550iS c2550iS) {
        this.A00.A07.A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADa(C2550iS c2550iS) {
        this.A00.A07.A05();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADb(C2550iS c2550iS) {
        if (c2550iS != this.A00.A00) {
            return;
        }
        if (c2550iS == null) {
            this.A00.A0B.A08().AAy(A00(111, 3, 121), AbstractC1862Sv.A0X, new C1863Sw(A00(8, 37, 54)));
            ADc(c2550iS, AdError.internalError(2004));
            return;
        }
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A01 = c2550iS;
        this.A00.A0L();
        this.A00.A07.A0F(c2550iS);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADc(C2550iS c2550iS, AdError adError) {
        if (c2550iS != this.A00.A00) {
            return;
        }
        this.A00.A0H().removeCallbacks(this.A01);
        this.A00.A0Q(c2550iS);
        this.A00.A0B.A0F().A5Y(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A07.A0G(new V1(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADd(C2550iS c2550iS) {
        VF.A05(A00(114, 31, 56), A00(45, 29, 72), A00(0, 8, 77));
        this.A00.A07.A0D();
        this.A00.A0O();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADe() {
        this.A00.A07.A08();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADf() {
        this.A00.A07.A06();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void ADg() {
        this.A00.A07.A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1689Ma
    public final void onInterstitialActivityDestroyed() {
        this.A00.A07.A02();
    }
}
