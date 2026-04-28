package com.mbridge.msdk.video.signal;

/* JADX INFO: loaded from: classes3.dex */
public interface f {
    void configurationChanged(int i7, int i9, int i10);

    boolean endCardShowing();

    void hideAlertWebview();

    void ivRewardAdsWithoutVideo(String str);

    boolean miniCardShowing();

    void readyStatus(int i7);

    void resizeMiniCard(int i7, int i9, int i10);

    boolean showAlertWebView();

    void showEndcard(int i7);

    void showMiniCard(int i7, int i9, int i10, int i11, int i12);

    void showVideoClickView(int i7);

    void showVideoEndCover();
}
