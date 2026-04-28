package com.ss.ttvideoengine;

/* JADX INFO: loaded from: classes4.dex */
public interface PlayerEventListener {
    void onAudioDecoderOpened(int i7, long j, long j9);

    void onAudioInputFormatChanged(VideoFormatInfo videoFormatInfo);

    void onAudioRenderOpened(int i7, long j, long j9);

    void onMediaOpened(VideoFormatInfo videoFormatInfo, long j, long j9);

    void onVideoDecodedFirstFrame(long j);

    void onVideoDecoderOpened(int i7, long j, long j9);

    void onVideoInputFormatChanged(VideoFormatInfo videoFormatInfo);

    void onVideoRenderOpened(int i7, long j, long j9);
}
