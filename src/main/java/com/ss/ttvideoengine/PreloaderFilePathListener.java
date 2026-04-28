package com.ss.ttvideoengine;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.model.VideoInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface PreloaderFilePathListener {
    @Nullable
    String cacheFilePath(String str, VideoInfo videoInfo);
}
