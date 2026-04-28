package com.kwai.network.a;

import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class jp {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static jp f22460b = new jp(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RMS_MONITOR_ENABLE, "视频prepared失败");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static jp f22461c = new jp(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_DB_VALUE, "视频播放失败");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static jp f22462d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22463a;

    static {
        new jp(10103, "path is null or empty string");
        f22462d = new jp(10104, "manifest解析失败");
    }

    public jp(int i7, String str) {
        this.f22463a = i7;
    }
}
