package com.facebook.ads.redexgen.core;

import com.facebook.ads.redexgen.core.InterfaceC1491Ej;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC1488Eg<T extends InterfaceC1491Ej> {
    void ADx(T t10, long j, long j9, boolean z3);

    void ADz(T t10, long j, long j9);

    C1489Eh AE0(T t10, long j, long j9, IOException iOException, int i7);

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "For Media3 Migration Backward Compatibility")
    void AE3(T t10, long j, long j9, int i7);
}
