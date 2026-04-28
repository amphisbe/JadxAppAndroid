package com.ss.ttvideoengine;

import android.view.Surface;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface VideoEngineCallback {
    public static final int AFTER_FIRST_FRAME = 1;
    public static final int BEFORE_FIRST_FRAME = 0;
    public static final int BUFFERING_TYPE_DECODER = 1;
    public static final int BUFFERING_TYPE_NET = 0;
    public static final int BUFFER_START_ACTION_CHANG_RESOLUTION = 2;
    public static final int BUFFER_START_ACTION_NONE = 0;
    public static final int BUFFER_START_ACTION_SEEK = 1;

    default String getEncryptedLocalTime() {
        return null;
    }

    default void onABRPredictBitrate(int i7, int i9) {
    }

    default void onAVBadInterlaced(Map map) {
    }

    default void onBufferEnd(int i7) {
    }

    default void onBufferStart(int i7, int i9, int i10) {
    }

    default void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i7) {
    }

    default void onCompletion(TTVideoEngine tTVideoEngine) {
    }

    default void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i7) {
    }

    default void onError(Error error) {
    }

    default void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
    }

    default void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i7, long j, long j9, Map<Integer, String> map) {
    }

    default void onFrameDraw(int i7, Map map) {
    }

    default void onInfoIdChanged(int i7) {
    }

    default void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i7) {
    }

    default void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i7) {
    }

    default void onPrepare(TTVideoEngine tTVideoEngine) {
    }

    default void onPrepared(TTVideoEngine tTVideoEngine) {
    }

    default void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
    }

    default void onRefreshSurface(TTVideoEngine tTVideoEngine) {
    }

    default void onRenderStart(TTVideoEngine tTVideoEngine) {
    }

    default void onSARChanged(int i7, int i9) {
    }

    default int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return 0;
    }

    default void onStreamChanged(TTVideoEngine tTVideoEngine, int i7) {
    }

    default void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
    }

    default void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i7, int i9) {
    }

    default void onVideoStatusException(int i7) {
    }

    default void onVideoStreamBitrateChanged(Resolution resolution, int i7) {
    }

    default void onVideoURLRouteFailed(Error error, String str) {
    }
}
