package com.facebook.ads.redexgen.core;

import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.76, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract /* synthetic */ class AnonymousClass76 {
    public static int A00(int i7) {
        return A06(i7, 0, 0);
    }

    public static int A01(int i7) {
        return i7 & 24;
    }

    public static int A02(int i7) {
        return i7 & MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500;
    }

    public static int A03(int i7) {
        return i7 & 7;
    }

    public static int A04(int i7) {
        return i7 & 64;
    }

    public static int A05(int i7) {
        return i7 & 32;
    }

    public static int A06(int i7, int i9, int i10) {
        return A07(i7, i9, i10, 0, 128);
    }

    public static int A07(int i7, int i9, int i10, int i11, int i12) {
        return i7 | i9 | i10 | i11 | i12;
    }
}
