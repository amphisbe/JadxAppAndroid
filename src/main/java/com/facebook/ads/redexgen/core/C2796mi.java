package com.facebook.ads.redexgen.core;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2796mi implements InterfaceC1403Aw {
    public MediaCodecInfo[] A00;
    public final int A01;

    public C2796mi(boolean z3, boolean z7) {
        int i7;
        if (z3 || z7) {
            i7 = 1;
        } else {
            i7 = 0;
        }
        this.A01 = i7;
    }

    @EnsuresNonNull({"mediaCodecInfos"})
    private void A00() {
        if (this.A00 == null) {
            this.A00 = new MediaCodecList(this.A01).getCodecInfos();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1403Aw
    public final int A7H() {
        A00();
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1403Aw
    public final MediaCodecInfo A7I(int i7) {
        A00();
        return this.A00[i7];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1403Aw
    public final boolean AAI(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1403Aw
    public final boolean AAJ(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC1403Aw
    public final boolean AIK() {
        return true;
    }
}
