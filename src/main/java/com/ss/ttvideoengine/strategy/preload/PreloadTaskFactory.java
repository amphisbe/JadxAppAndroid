package com.ss.ttvideoengine.strategy.preload;

import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.source.DirectUrlSource;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;
import com.ss.ttvideoengine.source.VideoModelSource;

/* JADX INFO: loaded from: classes4.dex */
public interface PreloadTaskFactory {
    default PreloaderURLItem createUrlItem(DirectUrlSource directUrlSource, long j) {
        return new PreloaderURLItem(directUrlSource, j);
    }

    default PreloaderVidItem createVidItem(VidPlayAuthTokenSource vidPlayAuthTokenSource, long j) {
        return new PreloaderVidItem(vidPlayAuthTokenSource, j);
    }

    default PreloaderVideoModelItem createVideoModelItem(VideoModelSource videoModelSource, long j) {
        return new PreloaderVideoModelItem(videoModelSource, j);
    }
}
