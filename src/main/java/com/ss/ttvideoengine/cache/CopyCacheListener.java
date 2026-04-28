package com.ss.ttvideoengine.cache;

import com.ss.ttvideoengine.DataLoaderHelper;

/* JADX INFO: loaded from: classes4.dex */
public interface CopyCacheListener {
    void onCopyComplete(boolean z3, int i7, String str);

    default void onFileInfo(DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo) {
    }
}
