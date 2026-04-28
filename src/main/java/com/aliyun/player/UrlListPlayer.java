package com.aliyun.player;

import com.aliyun.player.nativeclass.PreloadConfig;

/* JADX INFO: loaded from: classes.dex */
public interface UrlListPlayer extends IListPlayer, UrlPlayer {
    void addUrl(String str, String str2);

    void addUrl(String str, String str2, PreloadConfig preloadConfig);

    IPlayer getPreRenderPlayer();

    boolean moveTo(String str);

    boolean moveToNext();

    boolean moveToNextWithPrerendered();

    boolean moveToPrev();

    void updatePreloadConfig(PreloadConfig preloadConfig);

    void updatePreloadConfig(String str, PreloadConfig preloadConfig);
}
