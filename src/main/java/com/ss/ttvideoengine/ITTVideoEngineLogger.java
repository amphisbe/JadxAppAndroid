package com.ss.ttvideoengine;

import com.ss.ttvideoengine.utils.Error;

/* JADX INFO: loaded from: classes4.dex */
public interface ITTVideoEngineLogger {
    void initLogger();

    void logBeginToPlay();

    void logBufferingEnd(int i7);

    void logBufferingStart(int i7, int i9);

    void logCompletion();

    void logError(Error error);

    void logLoopAgain();

    void logPrepareBeforePlay();

    void logPrepareEnd();

    void logPrepareStart();

    void logRetry(Error error, int i7);

    void logSeek(int i7);

    void logSeekCompletion();

    void logSetDataSource();

    void logSetSurface(String str);

    void logStop(int i7);

    void logVideoRenderStart();

    void logVideoSizeChanged(int i7, int i9);
}
