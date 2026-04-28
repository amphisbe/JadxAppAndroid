package com.aliyun.player.source;

import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes.dex */
public enum MediaFormat {
    mp4(TTVideoEngineInterface.FORMAT_TYPE_MP4),
    m3u8("m3u8"),
    flv("flv"),
    mp3(TTVideoEngineInterface.FORMAT_TYPE_MP3);

    private String mFormat;

    MediaFormat(String str) {
        this.mFormat = str;
    }

    public String getFormat() {
        return this.mFormat;
    }
}
