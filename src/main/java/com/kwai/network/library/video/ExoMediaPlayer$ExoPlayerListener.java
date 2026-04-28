package com.kwai.network.library.video;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwai.network.a.b0;
import com.kwai.network.a.gc;
import com.kwai.network.library.keep.IKeepListener;
import f8.C3473b;
import java.lang.ref.WeakReference;
import y0.J;
import y0.O;
import y0.h0;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"UnsafeOptInUsageError"})
public class ExoMediaPlayer$ExoPlayerListener implements IKeepListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<C3473b> f24170a;

    public ExoMediaPlayer$ExoPlayerListener(@NonNull C3473b c3473b) {
        this.f24170a = new WeakReference<>(c3473b);
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener, y0.M
    @Keep
    public void onPlaybackStateChanged(int i7) {
        gc.d("ks_ad_video_log", "playback state changed is " + i7);
        C3473b c3473b = this.f24170a.get();
        if (c3473b != null && i7 == 4) {
            gc.d("ks_ad_video_log", "notifyOnCompletion");
            b0.a.b bVar = c3473b.f22379h;
            if (bVar != null) {
                bVar.a(c3473b);
            }
        }
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener, y0.M
    @Keep
    public void onPlayerError(@NonNull J j) {
        C3473b c3473b = this.f24170a.get();
        if (c3473b == null) {
            return;
        }
        gc.b(j.getCause());
        int i7 = j.f38979a;
        c3473b.a(i7, i7);
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener, y0.M
    @Keep
    public void onPositionDiscontinuity(@NonNull O o9, @NonNull O o10, int i7) {
        C3473b c3473b = this.f24170a.get();
        if (c3473b != null && i7 == 1) {
            gc.d("ks_ad_video_log", "notifyOnSeekComplete");
            b0.a.f fVar = c3473b.j;
            if (fVar != null) {
                fVar.a(c3473b);
            }
        }
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener
    @Keep
    public void onRenderedFirstFrame() {
        C3473b c3473b = this.f24170a.get();
        if (c3473b == null || c3473b.f22375d) {
            return;
        }
        c3473b.i();
        c3473b.h();
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener
    @Keep
    public void onSeekBackIncrementChanged(long j) {
        gc.d("ks_ad_video_log", "onSeekBackIncrementChanged " + j);
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener
    @Keep
    public void onSeekForwardIncrementChanged(long j) {
        gc.d("ks_ad_video_log", "onSeekForwardIncrementChanged " + j);
    }

    @Override // com.kwai.network.library.keep.IKeepListener, androidx.media3.common.Player$Listener
    @Keep
    public void onVideoSizeChanged(@NonNull h0 h0Var) {
        C3473b c3473b = this.f24170a.get();
        if (c3473b == null) {
            return;
        }
        int i7 = h0Var.f39117a;
        b0.a.g gVar = c3473b.k;
        if (gVar != null) {
            gVar.a(c3473b, i7, h0Var.f39118b, 0, 0);
        }
    }
}
