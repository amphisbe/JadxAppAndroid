package com.ss.ttvideoengine;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface TTVideoEnginePreloadHLSChooseUrlCallback {

    public static class TTVideoEnginePreloadUrlInfo {
        public int preloadSize;
        public String uri;
    }

    List<TTVideoEnginePreloadUrlInfo> chooseUrls(TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylist);
}
