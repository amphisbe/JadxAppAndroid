package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC2317eS {
    void A9V();

    boolean A9i();

    boolean A9j();

    boolean AAT();

    void AG7(boolean z3, int i7);

    void AJH(int i7);

    void AJM(EnumC2265db enumC2265db, int i7);

    void AJU(int i7);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    EnumC2265db getStartReason();

    EnumC2319eU getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int i7);

    void setBackgroundPlaybackEnabled(boolean z3);

    void setControlsAnchorView(View view);

    void setFullScreen(boolean z3);

    void setRequestedVolume(float f5);

    void setVideoMPD(String str);

    void setVideoStateChangeListener(InterfaceC2320eV interfaceC2320eV);

    void setup(Uri uri);
}
