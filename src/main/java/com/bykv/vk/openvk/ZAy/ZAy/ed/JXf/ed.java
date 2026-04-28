package com.bykv.vk.openvk.ZAy.ZAy.ed.JXf;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.ZAy {
    private final Object HFI;
    private final ZAy JXf;
    private final MediaPlayer ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy f16642pc;
    private volatile boolean qQ;
    private Surface ys;

    public static class ZAy implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<ed> ZAy;

        public ZAy(ed edVar) {
            this.ZAy = new WeakReference<>(edVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i7) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    edVar.ZAy(i7);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    edVar.JXf();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i9) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    return edVar.ZAy(i7, i9);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i7, int i9) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    return edVar.ed(i7, i9);
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    edVar.ed();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    edVar.pc();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i7, int i9) {
            try {
                ed edVar = this.ZAy.get();
                if (edVar != null) {
                    edVar.ZAy(i7, i9, 1, 1);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public ed() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.HFI = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.ed = mediaPlayer;
        }
        ZAy(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.JXf = new ZAy(this);
        uLe();
    }

    private void NJ() {
        com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy zAy = this.f16642pc;
        if (zAy != null) {
            try {
                zAy.close();
            } catch (Throwable unused) {
            }
            this.f16642pc = null;
        }
    }

    private void YF() {
        try {
            Surface surface = this.ys;
            if (surface != null) {
                surface.release();
                this.ys = null;
            }
        } catch (Throwable unused) {
        }
    }

    private void ZAy(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable unused) {
                declaredField.setAccessible(false);
            }
        } catch (Throwable unused2) {
        }
    }

    private void uLe() {
        this.ed.setOnPreparedListener(this.JXf);
        this.ed.setOnBufferingUpdateListener(this.JXf);
        this.ed.setOnCompletionListener(this.JXf);
        this.ed.setOnSeekCompleteListener(this.JXf);
        this.ed.setOnVideoSizeChangedListener(this.JXf);
        this.ed.setOnErrorListener(this.JXf);
        this.ed.setOnInfoListener(this.JXf);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void CjQ() throws Throwable {
        this.ed.pause();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public int GEA() {
        MediaPlayer mediaPlayer = this.ed;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void HFI() throws Throwable {
        this.ed.start();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void JEb() {
        MediaPlayer mediaPlayer = this.ed;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void JXf(boolean z3) throws Throwable {
        this.ed.setLooping(z3);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void QgL() throws Throwable {
        synchronized (this.HFI) {
            try {
                if (!this.qQ) {
                    this.ed.release();
                    this.qQ = true;
                    YF();
                    NJ();
                    ZAy();
                    uLe();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void TH() throws Throwable {
        try {
            this.ed.reset();
        } catch (Throwable unused) {
        }
        NJ();
        ZAy();
        uLe();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public int bzE() {
        MediaPlayer mediaPlayer = this.ed;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public long cMH() {
        try {
            return this.ed.getCurrentPosition();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ed(boolean z3) throws Throwable {
        this.ed.setScreenOnWhilePlaying(z3);
    }

    public void finalize() throws Throwable {
        super.finalize();
        YF();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public long par() {
        try {
            return this.ed.getDuration();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void pc(boolean z3) throws Throwable {
        MediaPlayer mediaPlayer = this.ed;
        if (mediaPlayer == null) {
            return;
        }
        if (z3) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void qQ() throws Throwable {
        this.ed.stop();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public PlaybackParams ys() throws IllegalStateException {
        return this.ed.getPlaybackParams();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.HFI) {
            try {
                if (!this.qQ && surfaceHolder != null && surfaceHolder.getSurface() != null && this.ZAy) {
                    this.ed.setDisplay(surfaceHolder);
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(Surface surface) {
        YF();
        this.ys = surface;
        this.ed.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.ed edVar) throws Throwable {
        this.ed.setPlaybackParams(this.ed.getPlaybackParams().setSpeed(edVar.ZAy()));
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.ed.setDataSource(uri.getPath());
        } else {
            this.ed.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(FileDescriptor fileDescriptor) throws Throwable {
        this.ed.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public synchronized void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        this.f16642pc = com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ZAy(), jXf);
        com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed.JXf.ZAy(jXf);
        this.ed.setDataSource(this.f16642pc);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ed.JXf.JXf
    public void ZAy(long j, int i7) throws Throwable {
        if (i7 == 0) {
            this.ed.seekTo((int) j, 0);
            return;
        }
        if (i7 == 1) {
            this.ed.seekTo((int) j, 1);
            return;
        }
        if (i7 == 2) {
            this.ed.seekTo((int) j, 2);
        } else if (i7 != 3) {
            this.ed.seekTo((int) j);
        } else {
            this.ed.seekTo((int) j, 3);
        }
    }
}
