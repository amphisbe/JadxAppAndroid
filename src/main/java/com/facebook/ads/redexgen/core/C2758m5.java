package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C2758m5 implements EA {
    public static String[] A0B = {"ziZaTeBfSFNnIBcgtlZExnB4uOVj2q5B", "5IZt5NWgPCitKNTqtiA", "aLHVXVzU6ljMUMq9dZgrDfQ8JzHl8MF", "mvLcqO7QF6VGSUKAdCZC8bhhp8aLucng", "FQUZNhR4lN6thgMMBkcdaTgoY6ZzypcM", "72R8UBsha86AOqtb805OpiOBiH7oe8El", "AjNBccUrYW9zDFgtuo7TyJwkSvkBJU7y", "GkSBWsvGG5dBFRJxqtw9GV4lDtiTWOM"};
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;
    public final C3T A08;

    @MetaExoPlayerCustomization("This is no longer set in the constructor")
    public final EU A09;
    public final int A0A;

    public C2758m5() {
        this(10000, 25000, 25000, 0.75f);
    }

    public C2758m5(int i7, int i9, int i10, float f5) {
        this(null, -1, i7, i9, i10, 1279, 719, f5, 0.75f, 2000L, C3T.A00);
    }

    public C2758m5(EU eu) {
        this(eu, -1, 10000, 25000, 25000, 1279, 719, 0.75f, 0.75f, 2000L, C3T.A00);
    }

    public C2758m5(@MetaExoPlayerCustomization("No longer set through factory") EU eu, @MetaExoPlayerCustomization("Non standard variable; used in oculus") int i7, @MetaExoPlayerCustomization("Removed from upstream") int i9, int i10, int i11, int i12, int i13, float f5, float f10, long j, C3T c3t) {
        this.A09 = eu;
        this.A0A = i7;
        this.A05 = i9;
        this.A02 = i10;
        this.A06 = i11;
        this.A04 = i12;
        this.A03 = i13;
        this.A00 = f5;
        this.A01 = f10;
        this.A07 = j;
        this.A08 = c3t;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection$AdaptationCheckpoint> */
    private final C11600y A00(C2892oH c2892oH, int[] iArr, int i7, EU eu, AbstractC1393Am<C1474Ds> abstractC1393Am) {
        return new C11600y(c2892oH, iArr, i7, eu, this.A0A, this.A05, this.A02, this.A06, this.A04, this.A03, this.A00, this.A01, this.A07, abstractC1393Am, this.A08);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection$AdaptationCheckpoint>> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.core.EA
    public final InterfaceC2736lj[] A5T(E9[] e9Arr, EU eu, C2773mL c2773mL, Timeline timeline) {
        InterfaceC2736lj interfaceC2736ljA00;
        AbstractC1393Am abstractC1393AmA00 = C11600y.A00(e9Arr);
        InterfaceC2736lj[] interfaceC2736ljArr = new InterfaceC2736lj[e9Arr.length];
        for (int i7 = 0; i7 < e9Arr.length; i7++) {
            E9 e92 = e9Arr[i7];
            if (e92 != null && e92.A02.length != 0) {
                int length = e92.A02.length;
                if (A0B[3].length() != 32) {
                    throw new RuntimeException();
                }
                A0B[1] = "4JDRhnBkti3";
                if (length == 1) {
                    interfaceC2736ljA00 = new C11590x(e92.A01, e92.A02[0], e92.A00);
                } else {
                    interfaceC2736ljA00 = A00(e92.A01, e92.A02, e92.A00, eu, (AbstractC1393Am) abstractC1393AmA00.get(i7));
                }
                interfaceC2736ljArr[i7] = interfaceC2736ljA00;
            }
        }
        return interfaceC2736ljArr;
    }
}
