package com.kwai.network.a;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class qn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qn f23137b = new qn();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaPlayer f23138a;

    public synchronized void a() {
    }

    public synchronized void b() {
        try {
            MediaPlayer mediaPlayer = this.f23138a;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.f23138a.release();
            }
            this.f23138a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
