package com.mbridge.msdk.playercommon;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoPlayerStatusListener {
    void onBufferingEnd();

    void onBufferingStart(String str);

    void onBufferingTimeOut(String str);

    void onPlayCompleted();

    void onPlayError(String str);

    void onPlayProgress(int i7, int i9);

    void onPlayProgressMS(int i7, int i9);

    void onPlaySetDataSourceError(String str);

    void onPlayStarted(int i7);
}
