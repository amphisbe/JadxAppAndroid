package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@MetaExoPlayerCustomization("Should be package private once we migrate to Factory pattern")
public interface InterfaceC1431Cb {
    void A5q();

    long A7S();

    void AA3(InterfaceC2861nl interfaceC2861nl, Uri uri, Map<String, List<String>> map, long j, long j9, GY gy) throws IOException;

    int AGc(C1553Gt c1553Gt) throws IOException;

    void AGr();

    void AIM(long j, long j9);
}
