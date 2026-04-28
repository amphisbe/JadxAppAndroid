package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.math.RoundingMode;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2809mv implements InterfaceC13428d {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;

    public C2809mv(C13508o c13508o) {
        this.A02 = c13508o.A02;
        this.A01 = c13508o.A01;
        this.A05 = c13508o.A05;
        this.A04 = c13508o.A04;
        this.A03 = c13508o.A03;
        this.A00 = c13508o.A00;
    }

    public static int A00(int i7) {
        switch (i7) {
            case 5:
                return DataLoaderHelper.DATALOADER_KEY_MDL_OPTION_START;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return TTVideoEngineInterface.GLOBAL_PLAYER_OPTION_MIN;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            case 19:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
            case 20:
                return 63750;
        }
    }

    private final int A01(int i7) {
        int iA00 = A00(i7);
        int maxByteRate = this.A03;
        return AD.A03((((long) maxByteRate) * ((long) iA00)) / 1000000);
    }

    private final int A02(int i7, int i9) {
        int bufferSizeUs;
        int i10 = this.A04;
        if (i7 == 5) {
            int bufferSizeUs2 = this.A00;
            i10 *= bufferSizeUs2;
        }
        if (i9 != -1) {
            bufferSizeUs = C9D.A00(i9, 8, RoundingMode.CEILING);
        } else {
            bufferSizeUs = A00(i7);
        }
        return AD.A03((((long) i10) * ((long) bufferSizeUs)) / 1000000);
    }

    public static int A03(int i7, int i9, int i10) {
        return AD.A03(((((long) i7) * ((long) i9)) * ((long) i10)) / 1000000);
    }

    private final int A04(int i7, int i9, int i10) {
        int maxAppBufferSize = this.A05 * i7;
        int targetBufferSize = this.A02;
        int minAppBufferSize = A03(targetBufferSize, i9, i10);
        int targetBufferSize2 = this.A01;
        return AbstractC12384a.A07(maxAppBufferSize, minAppBufferSize, A03(targetBufferSize2, i9, i10));
    }

    private final int A05(int i7, int i9, int i10, int i11, int i12, int i13) {
        switch (i10) {
            case 0:
                return A04(i7, i12, i11);
            case 1:
                return A01(i9);
            case 2:
                return A02(i9, i13);
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC13428d
    public final int A6x(int i7, int i9, int i10, int i11, int i12, int i13, double d9) {
        int bufferSize = A05(i7, i9, i10, i11, i12, i13);
        return (((Math.max(i7, (int) (((double) bufferSize) * d9)) + i11) - 1) / i11) * i11;
    }
}
