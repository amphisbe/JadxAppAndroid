package com.ss.ttvideoengine.preRender;

import com.ss.ttvideoengine.TTVideoEngine;

/* JADX INFO: loaded from: classes4.dex */
public interface PlayBufferListener {
    void onCacheEnd(TTVideoEngine tTVideoEngine);

    void onCacheSize(TTVideoEngine tTVideoEngine, long j);
}
