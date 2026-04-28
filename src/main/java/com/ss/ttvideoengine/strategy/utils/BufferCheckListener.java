package com.ss.ttvideoengine.strategy.utils;

import com.ss.ttvideoengine.TTVideoEngine;

/* JADX INFO: loaded from: classes4.dex */
public interface BufferCheckListener {
    void onCacheEnd(TTVideoEngine tTVideoEngine);

    void onCacheSize(TTVideoEngine tTVideoEngine, long j);
}
