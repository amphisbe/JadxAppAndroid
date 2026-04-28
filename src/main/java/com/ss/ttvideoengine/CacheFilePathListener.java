package com.ss.ttvideoengine;

import androidx.annotation.NonNull;
import com.ss.ttvideoengine.model.VideoInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface CacheFilePathListener {
    @NonNull
    String cacheFilePath(String str, VideoInfo videoInfo);
}
