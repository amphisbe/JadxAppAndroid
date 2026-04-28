package com.ss.ttvideoengine;

/* JADX INFO: loaded from: classes4.dex */
public interface DataLoaderResourceProvider {
    default String getCacheDir() {
        return null;
    }

    String getKey();

    long getPreloadSize();

    String[] getUrls();
}
