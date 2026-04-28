package com.ss.ttvideoengine;

import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.utils.Error;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface VideoEngineListener {
    @Deprecated
    void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i7);

    @Deprecated
    void onCompletion(TTVideoEngine tTVideoEngine);

    @Deprecated
    void onError(Error error);

    @Deprecated
    default void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
    }

    @Deprecated
    void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i7);

    @Deprecated
    void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i7);

    @Deprecated
    void onPrepare(TTVideoEngine tTVideoEngine);

    @Deprecated
    void onPrepared(TTVideoEngine tTVideoEngine);

    @Deprecated
    default void onRefreshSurface(TTVideoEngine tTVideoEngine) {
    }

    @Deprecated
    void onRenderStart(TTVideoEngine tTVideoEngine);

    @Deprecated
    default int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return 0;
    }

    @Deprecated
    void onStreamChanged(TTVideoEngine tTVideoEngine, int i7);

    @Deprecated
    default void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
    }

    @Deprecated
    void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i7, int i9);

    @Deprecated
    void onVideoStatusException(int i7);
}
