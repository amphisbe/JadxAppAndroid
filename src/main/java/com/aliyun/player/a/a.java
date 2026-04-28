package com.aliyun.player.a;

import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.media.TimedText;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.aliyun.player.ApasaraExternalPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.Options;
import com.aliyun.player.nativeclass.TrackInfo;
import com.cicada.player.utils.Logger;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a extends ApasaraExternalPlayer {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ApasaraExternalPlayer.OnStatusChangedListener f12490A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private ApasaraExternalPlayer.OnVideoRenderedListener f12491B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ApasaraExternalPlayer.OnErrorListener f12492C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ApasaraExternalPlayer.OnEventListener f12493D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ApasaraExternalPlayer.OnStreamInfoGetListener f12494E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ApasaraExternalPlayer.OnStreamSwitchSucListener f12495F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private ApasaraExternalPlayer.OnCaptureScreenListener f12496G;
    private ApasaraExternalPlayer.OnSubtitleListener H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private ApasaraExternalPlayer.OnDRMCallback f12497I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f12498J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f12499K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Map<String, String> f12500L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f12502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediaPlayer f12503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaPlayer.TrackInfo[] f12504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f12505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ApasaraExternalPlayer.PlayerStatus f12506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f12509i;
    private IPlayer.ScaleMode j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f12510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f12511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f12512n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f12513o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f12514p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ApasaraExternalPlayer.OnPreparedListener f12515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ApasaraExternalPlayer.OnLoopingStartListener f12516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ApasaraExternalPlayer.OnCompletionListener f12517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ApasaraExternalPlayer.OnFirstFrameRenderListener f12518t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ApasaraExternalPlayer.OnLoadStatusListener f12519u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ApasaraExternalPlayer.OnAutoPlayStartListener f12520v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ApasaraExternalPlayer.OnSeekStatusListener f12521w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ApasaraExternalPlayer.OnPositionUpdateListener f12522x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ApasaraExternalPlayer.OnBufferPositionUpdateListener f12523y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ApasaraExternalPlayer.OnVideoSizeChangedListener f12524z;

    /* JADX INFO: renamed from: com.aliyun.player.a.a$a, reason: collision with other inner class name */
    public class HandlerC0009a extends Handler {
        public HandlerC0009a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1000) {
                if (a.this.f12506f.getValue() >= ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED.getValue() && a.this.f12506f.getValue() <= ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED.getValue()) {
                    if (a.this.f12523y != null) {
                        a.this.f12523y.onBufferPositionUpdate(a.this.getBufferPosition());
                    }
                    if (a.this.f12522x != null) {
                        a.this.f12522x.onPositionUpdate(a.this.getPlayingPosition());
                    }
                }
                a.this.b();
            }
            super.handleMessage(message);
        }
    }

    public class b implements MediaPlayer.OnBufferingUpdateListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i7) {
            a.this.f12508h = (long) ((r5.getDuration() * ((long) i7)) / 100.0f);
        }
    }

    public class c implements MediaPlayer.OnCompletionListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (a.this.f12517s != null) {
                a.this.f12517s.onCompletion();
            }
            a.this.a(ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION, true);
        }
    }

    public class d implements MediaPlayer.OnErrorListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i9) {
            if (a.this.f12492C != null) {
                a.this.f12492C.onError(ErrorCode.ERROR_UNKNOWN.getValue(), Z1.a.e(i7, i9, "what=", ", extra="));
            }
            a.this.a(ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR, true);
            return true;
        }
    }

    public class e implements MediaPlayer.OnInfoListener {
        public e() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i7, int i9) {
            if (i7 == 702) {
                if (a.this.f12519u == null) {
                    return false;
                }
                a.this.f12519u.onLoadingEnd();
                return false;
            }
            if (i7 == 701) {
                if (a.this.f12519u == null) {
                    return false;
                }
                a.this.f12519u.onLoadingStart();
                return false;
            }
            if (i7 != 3 || a.this.f12518t == null) {
                return false;
            }
            a.this.f12518t.onFirstFrameRender();
            return false;
        }
    }

    public class f implements MediaPlayer.OnPreparedListener {
        public f() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            a aVar = a.this;
            aVar.f12504d = aVar.f12503c.getTrackInfo();
            a.this.a();
            if (a.this.f12514p) {
                if (a.this.f12520v != null) {
                    a.this.f12520v.onAutoPlayStart();
                }
                a.this.a(ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED, false);
                a.this.start();
            } else {
                a.this.a(ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED, true);
                if (a.this.f12515q != null) {
                    a.this.f12515q.onPrepared();
                }
            }
            if (a.this.f12498J >= 0) {
                a aVar2 = a.this;
                aVar2.seekTo(aVar2.f12498J, a.this.f12499K);
                a.this.f12498J = -1L;
            }
        }
    }

    public class g implements MediaPlayer.OnSeekCompleteListener {
        public g() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            if (a.this.f12521w != null) {
                a.this.f12521w.onSeekEnd(false);
            }
        }
    }

    public class h implements MediaPlayer.OnTimedTextListener {
        public h() {
        }

        @Override // android.media.MediaPlayer.OnTimedTextListener
        public void onTimedText(MediaPlayer mediaPlayer, TimedText timedText) {
        }
    }

    public class i implements MediaPlayer.OnVideoSizeChangedListener {
        public i() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i7, int i9) {
            if (a.this.f12524z != null) {
                a.this.f12524z.onVideoSizeChanged(i7, i9);
            }
        }
    }

    public a() {
        this.f12501a = 1000;
        this.f12502b = null;
        this.f12503c = null;
        this.f12504d = null;
        this.f12505e = null;
        this.f12506f = ApasaraExternalPlayer.PlayerStatus.PLAYER_IDLE;
        this.f12507g = null;
        this.f12508h = 0L;
        this.f12509i = 1.0f;
        this.j = IPlayer.ScaleMode.SCALE_ASPECT_FIT;
        this.k = false;
        this.f12510l = false;
        this.f12511m = null;
        this.f12512n = null;
        this.f12513o = 1.0f;
        this.f12514p = false;
        this.f12515q = null;
        this.f12516r = null;
        this.f12517s = null;
        this.f12518t = null;
        this.f12519u = null;
        this.f12520v = null;
        this.f12521w = null;
        this.f12522x = null;
        this.f12523y = null;
        this.f12524z = null;
        this.f12490A = null;
        this.f12491B = null;
        this.f12492C = null;
        this.f12493D = null;
        this.f12494E = null;
        this.f12495F = null;
        this.f12496G = null;
        this.H = null;
        this.f12497I = null;
        this.f12498J = -1L;
        this.f12499K = false;
        this.f12500L = new HashMap();
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void addCustomHttpHeader(String str) {
        Logger.v("MediaPlayer", "addCustomHttpHeader() " + str);
        if (!TextUtils.isEmpty(str) || str.contains(":")) {
            String[] strArrSplit = str.split(":");
            this.f12500L.put(strArrSplit[0], strArrSplit[1]);
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void addExtSubtitle(String str) {
        Logger.v("MediaPlayer", "addExtSubtitle() " + str);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void captureScreen() {
        Logger.v("MediaPlayer", "captureScreen() ");
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public ApasaraExternalPlayer create(Context context, Options options) {
        return new a(context, options);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void enterBackGround(boolean z3) {
        Logger.v("MediaPlayer", "enterBackGround() " + z3);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public long getBufferPosition() {
        Logger.v("MediaPlayer", "getBufferPosition() ");
        return this.f12508h;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int getCurrentStreamIndex(ApasaraExternalPlayer.StreamType streamType) {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "getCurrentStreamIndex() " + streamType);
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if ((playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) && (mediaPlayer = this.f12503c) != null) {
            return mediaPlayer.getSelectedTrack(streamType == ApasaraExternalPlayer.StreamType.ST_TYPE_AUDIO ? 2 : streamType == ApasaraExternalPlayer.StreamType.ST_TYPE_VIDEO ? 1 : streamType == ApasaraExternalPlayer.StreamType.ST_TYPE_SUB ? 4 : 0);
        }
        return -1;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public TrackInfo getCurrentStreamInfo(ApasaraExternalPlayer.StreamType streamType) {
        MediaPlayer.TrackInfo[] trackInfoArr;
        Logger.v("MediaPlayer", "getCurrentStreamInfo() " + streamType);
        int currentStreamIndex = getCurrentStreamIndex(streamType);
        if (currentStreamIndex < 0 || (trackInfoArr = this.f12504d) == null || currentStreamIndex >= trackInfoArr.length) {
            return null;
        }
        return a(trackInfoArr[currentStreamIndex], currentStreamIndex);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public ApasaraExternalPlayer.DecoderType getDecoderType() {
        Logger.v("MediaPlayer", "getDecoderType() ");
        return ApasaraExternalPlayer.DecoderType.DT_HARDWARE;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public long getDuration() {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "getDuration() ");
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if ((playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) && (mediaPlayer = this.f12503c) != null) {
            return Math.max(playerStatus != ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR ? mediaPlayer.getDuration() : 0, 0);
        }
        return 0L;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public long getMasterClockPts() {
        Logger.v("MediaPlayer", "getMasterClockPts() ");
        return 0L;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public IPlayer.MirrorMode getMirrorMode() {
        Logger.v("MediaPlayer", "getMirrorMode() ");
        return IPlayer.MirrorMode.MIRROR_MODE_NONE;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public String getName() {
        return "MediaPlayer";
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public String getOption(String str) {
        Logger.v("MediaPlayer", "getOption() " + str);
        return null;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public ApasaraExternalPlayer.PlayerStatus getPlayerStatus() {
        Logger.v("MediaPlayer", "getPlayerStatus() ");
        return this.f12506f;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public long getPlayingPosition() {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "getPlayingPosition() ");
        long j = this.f12498J;
        if (j >= 0) {
            return j;
        }
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if ((playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_IDLE || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_INITIALZED) && (mediaPlayer = this.f12503c) != null) {
            return mediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public long getPropertyInt(ApasaraExternalPlayer.PropertyKey propertyKey) {
        Logger.v("MediaPlayer", "getPropertyInt() " + propertyKey);
        return 0L;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public long getPropertyLong(ApasaraExternalPlayer.PropertyKey propertyKey) {
        Logger.v("MediaPlayer", "getPropertyLong() " + propertyKey);
        return 0L;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public String getPropertyString(ApasaraExternalPlayer.PropertyKey propertyKey) {
        Logger.v("MediaPlayer", "getPropertyString() " + propertyKey);
        return null;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public IPlayer.RotateMode getRotateMode() {
        Logger.v("MediaPlayer", "getRotateMode() ");
        return IPlayer.RotateMode.ROTATE_0;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public IPlayer.ScaleMode getScaleMode() {
        Logger.v("MediaPlayer", "getScaleMode() ");
        return IPlayer.ScaleMode.SCALE_TO_FILL;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public float getSpeed() {
        Logger.v("MediaPlayer", "getSpeed() ");
        return this.f12513o;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public float getVideoDecodeFps() {
        Logger.v("MediaPlayer", "getVideoDecodeFps() ");
        return 0.0f;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int getVideoHeight() {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "getVideoHeight() ");
        if (this.f12506f == ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR || (mediaPlayer = this.f12503c) == null) {
            return 0;
        }
        return mediaPlayer.getVideoHeight();
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public float getVideoRenderFps() {
        Logger.v("MediaPlayer", "getVideoRenderFps() ");
        return 0.0f;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int getVideoRotation() {
        Logger.v("MediaPlayer", "getVideoRotation() ");
        return 0;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int getVideoWidth() {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "getVideoWidth() ");
        if (this.f12506f == ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR || (mediaPlayer = this.f12503c) == null) {
            return 0;
        }
        return mediaPlayer.getVideoWidth();
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public float getVolume() {
        Logger.v("MediaPlayer", "getVolume() ");
        return this.f12509i;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int invokeComponent(String str) {
        Logger.v("MediaPlayer", "invokeComponent() " + str);
        return 0;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public boolean isAutoPlay() {
        Logger.v("MediaPlayer", "isAutoPlay() ");
        return this.f12514p;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public boolean isLooping() {
        Logger.v("MediaPlayer", "isLooping() ");
        MediaPlayer mediaPlayer = this.f12503c;
        if (mediaPlayer != null) {
            return mediaPlayer.isLooping();
        }
        return false;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public boolean isMute() {
        Logger.v("MediaPlayer", "isMute() ");
        return this.k;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public boolean isSupport(Options options) {
        return options != null && "MediaPlayer".equals(options.get("name"));
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void mute(boolean z3) {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "mute() " + z3);
        this.k = z3;
        if (this.f12506f == ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR || (mediaPlayer = this.f12503c) == null) {
            return;
        }
        float f5 = z3 ? 0.0f : this.f12509i;
        mediaPlayer.setVolume(f5, f5);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void pause() {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "pause() ");
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if ((playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) && (mediaPlayer = this.f12503c) != null) {
            mediaPlayer.pause();
            a(ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED, true);
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void prepare() {
        Logger.v("MediaPlayer", "prepare() ");
        MediaPlayer mediaPlayer = this.f12503c;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            c();
            setScaleMode(this.j);
            setSpeed(this.f12513o);
            setLooping(this.f12510l);
            mute(this.k);
            setVolume(this.f12509i);
            a(ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARING, true);
            this.f12503c.prepareAsync();
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void reLoad() {
        Logger.v("MediaPlayer", "reLoad() ");
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void release() {
        Logger.v("MediaPlayer", "release() ");
        a(ApasaraExternalPlayer.PlayerStatus.PLAYER_IDLE, false);
        MediaPlayer mediaPlayer = this.f12503c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.f12503c = null;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void removeAllCustomHttpHeader() {
        Logger.v("MediaPlayer", "removeAllCustomHttpHeader() ");
        this.f12500L.clear();
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void seekTo(long j, boolean z3) {
        Logger.v("MediaPlayer", "seekTo() " + j + " , accurate = " + z3);
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if (playerStatus != ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED && playerStatus != ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING && playerStatus != ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED && playerStatus != ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) {
            this.f12498J = j;
            this.f12499K = z3;
            return;
        }
        MediaPlayer mediaPlayer = this.f12503c;
        if (mediaPlayer != null) {
            if (z3) {
                mediaPlayer.seekTo(j, 3);
            } else {
                mediaPlayer.seekTo((int) j);
            }
            ApasaraExternalPlayer.OnSeekStatusListener onSeekStatusListener = this.f12521w;
            if (onSeekStatusListener != null) {
                onSeekStatusListener.onSeekStart(false);
            }
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int selectExtSubtitle(int i7, boolean z3) {
        Logger.v("MediaPlayer", "selectExtSubtitle() " + i7 + " , bSelect = " + z3);
        return 0;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setAutoPlay(boolean z3) {
        Logger.v("MediaPlayer", "setAutoPlay() " + z3);
        this.f12514p = z3;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setDataSource(String str) {
        Logger.v("MediaPlayer", "setDataSource() " + str);
        this.f12507g = str;
        if (this.f12503c != null) {
            a(ApasaraExternalPlayer.PlayerStatus.PLAYER_INITIALZED, true);
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setDecoderType(ApasaraExternalPlayer.DecoderType decoderType) {
        Logger.v("MediaPlayer", "setDecoderType() " + decoderType);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setDrmCallback(ApasaraExternalPlayer.OnDRMCallback onDRMCallback) {
        this.f12497I = onDRMCallback;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setDropBufferThreshold(int i7) {
        Logger.v("MediaPlayer", "setDropBufferThreshold() " + i7);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setLooping(boolean z3) {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "setLooping() " + z3);
        this.f12510l = z3;
        if (this.f12506f == ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR || (mediaPlayer = this.f12503c) == null) {
            return;
        }
        mediaPlayer.setLooping(z3);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setMirrorMode(IPlayer.MirrorMode mirrorMode) {
        Logger.v("MediaPlayer", "setMirrorMode() " + mirrorMode);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnAutoPlayStartListener(ApasaraExternalPlayer.OnAutoPlayStartListener onAutoPlayStartListener) {
        this.f12520v = onAutoPlayStartListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnBufferPositionUpdateListener(ApasaraExternalPlayer.OnBufferPositionUpdateListener onBufferPositionUpdateListener) {
        this.f12523y = onBufferPositionUpdateListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnCaptureScreenListener(ApasaraExternalPlayer.OnCaptureScreenListener onCaptureScreenListener) {
        this.f12496G = onCaptureScreenListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnCompletionListener(ApasaraExternalPlayer.OnCompletionListener onCompletionListener) {
        this.f12517s = onCompletionListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnErrorListener(ApasaraExternalPlayer.OnErrorListener onErrorListener) {
        this.f12492C = onErrorListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnEventListener(ApasaraExternalPlayer.OnEventListener onEventListener) {
        this.f12493D = onEventListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnFirstFrameRenderListener(ApasaraExternalPlayer.OnFirstFrameRenderListener onFirstFrameRenderListener) {
        this.f12518t = onFirstFrameRenderListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnLoadStatusListener(ApasaraExternalPlayer.OnLoadStatusListener onLoadStatusListener) {
        this.f12519u = onLoadStatusListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnLoopingStartListener(ApasaraExternalPlayer.OnLoopingStartListener onLoopingStartListener) {
        this.f12516r = onLoopingStartListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnPositionUpdateListener(ApasaraExternalPlayer.OnPositionUpdateListener onPositionUpdateListener) {
        this.f12522x = onPositionUpdateListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnPreparedListener(ApasaraExternalPlayer.OnPreparedListener onPreparedListener) {
        this.f12515q = onPreparedListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnSeekStatusListener(ApasaraExternalPlayer.OnSeekStatusListener onSeekStatusListener) {
        this.f12521w = onSeekStatusListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnStatusChangedListener(ApasaraExternalPlayer.OnStatusChangedListener onStatusChangedListener) {
        this.f12490A = onStatusChangedListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnStreamInfoGetListener(ApasaraExternalPlayer.OnStreamInfoGetListener onStreamInfoGetListener) {
        this.f12494E = onStreamInfoGetListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnStreamSwitchSucListener(ApasaraExternalPlayer.OnStreamSwitchSucListener onStreamSwitchSucListener) {
        this.f12495F = onStreamSwitchSucListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnSubtitleListener(ApasaraExternalPlayer.OnSubtitleListener onSubtitleListener) {
        this.H = onSubtitleListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnVideoRenderedListener(ApasaraExternalPlayer.OnVideoRenderedListener onVideoRenderedListener) {
        this.f12491B = onVideoRenderedListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setOnVideoSizeChangedListener(ApasaraExternalPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.f12524z = onVideoSizeChangedListener;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public int setOption(String str, String str2) {
        Logger.v("MediaPlayer", "setOption() " + str + " : " + str2);
        return 0;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setRefer(String str) {
        Logger.v("MediaPlayer", "setRefer() " + str);
        this.f12511m = str;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setRotateMode(IPlayer.RotateMode rotateMode) {
        Logger.v("MediaPlayer", "setRotateMode() " + rotateMode);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setScaleMode(IPlayer.ScaleMode scaleMode) {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "setScaleMode() " + scaleMode);
        this.j = scaleMode;
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if (playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_IDLE || (mediaPlayer = this.f12503c) == null) {
            return;
        }
        mediaPlayer.setVideoScalingMode(scaleMode == IPlayer.ScaleMode.SCALE_ASPECT_FILL ? 2 : 1);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setSpeed(float f5) {
        Logger.v("MediaPlayer", "setSpeed() " + f5);
        this.f12513o = f5;
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if (playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_IDLE || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED || this.f12503c == null) {
            return;
        }
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(f5);
        this.f12503c.setPlaybackParams(playbackParams);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setSurface(Surface surface) {
        Logger.v("MediaPlayer", "setSurface() " + surface);
        MediaPlayer mediaPlayer = this.f12503c;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(surface);
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setTimeout(int i7) {
        Logger.v("MediaPlayer", "setTimeout() " + i7);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setUserAgent(String str) {
        Logger.v("MediaPlayer", "setUserAgent() " + str);
        this.f12512n = str;
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setVideoBackgroundColor(long j) {
        Logger.v("MediaPlayer", "setVideoBackgroundColor() " + j);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void setVolume(float f5) {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "setVolume() " + f5);
        this.f12509i = f5;
        if (this.f12506f == ApasaraExternalPlayer.PlayerStatus.PLAYER_ERROR || this.k || (mediaPlayer = this.f12503c) == null) {
            return;
        }
        mediaPlayer.setVolume(f5, f5);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void start() {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "start() ");
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if ((playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) && (mediaPlayer = this.f12503c) != null) {
            mediaPlayer.start();
            a(ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING, true);
        }
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public void stop() {
        MediaPlayer mediaPlayer;
        ApasaraExternalPlayer.PlayerStatus playerStatus;
        Logger.v("MediaPlayer", "stop() ");
        ApasaraExternalPlayer.PlayerStatus playerStatus2 = this.f12506f;
        if ((playerStatus2 != ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED && playerStatus2 != ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING && playerStatus2 != ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED && playerStatus2 != ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED && playerStatus2 != ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) || (mediaPlayer = this.f12503c) == null || playerStatus2 == (playerStatus = ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED)) {
            return;
        }
        mediaPlayer.stop();
        a(playerStatus, true);
    }

    @Override // com.aliyun.player.ApasaraExternalPlayer
    public ApasaraExternalPlayer.StreamType switchStream(int i7) {
        MediaPlayer mediaPlayer;
        Logger.v("MediaPlayer", "switchStream() " + i7);
        ApasaraExternalPlayer.PlayerStatus playerStatus = this.f12506f;
        if ((playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PLAYING || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_PAUSED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED || playerStatus == ApasaraExternalPlayer.PlayerStatus.PLAYER_COMPLETION) && (mediaPlayer = this.f12503c) != null) {
            mediaPlayer.selectTrack(i7);
            MediaPlayer.TrackInfo[] trackInfoArr = this.f12504d;
            if (trackInfoArr == null) {
                return ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN;
            }
            int trackType = trackInfoArr[i7].getTrackType();
            return trackType == 2 ? ApasaraExternalPlayer.StreamType.ST_TYPE_AUDIO : trackType == 4 ? ApasaraExternalPlayer.StreamType.ST_TYPE_SUB : trackType == 1 ? ApasaraExternalPlayer.StreamType.ST_TYPE_VIDEO : trackType == 0 ? ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN : ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN;
        }
        return ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN;
    }

    private a(Context context, Options options) {
        this.f12501a = 1000;
        this.f12502b = null;
        this.f12503c = null;
        this.f12504d = null;
        this.f12505e = null;
        this.f12506f = ApasaraExternalPlayer.PlayerStatus.PLAYER_IDLE;
        this.f12507g = null;
        this.f12508h = 0L;
        this.f12509i = 1.0f;
        this.j = IPlayer.ScaleMode.SCALE_ASPECT_FIT;
        this.k = false;
        this.f12510l = false;
        this.f12511m = null;
        this.f12512n = null;
        this.f12513o = 1.0f;
        this.f12514p = false;
        this.f12515q = null;
        this.f12516r = null;
        this.f12517s = null;
        this.f12518t = null;
        this.f12519u = null;
        this.f12520v = null;
        this.f12521w = null;
        this.f12522x = null;
        this.f12523y = null;
        this.f12524z = null;
        this.f12490A = null;
        this.f12491B = null;
        this.f12492C = null;
        this.f12493D = null;
        this.f12494E = null;
        this.f12495F = null;
        this.f12496G = null;
        this.H = null;
        this.f12497I = null;
        this.f12498J = -1L;
        this.f12499K = false;
        this.f12500L = new HashMap();
        this.f12502b = context;
        Looper looperMyLooper = Looper.myLooper();
        this.f12505e = new HandlerC0009a(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.f12503c = mediaPlayer;
        mediaPlayer.setOnBufferingUpdateListener(new b());
        this.f12503c.setOnCompletionListener(new c());
        this.f12503c.setOnErrorListener(new d());
        this.f12503c.setOnInfoListener(new e());
        this.f12503c.setOnPreparedListener(new f());
        this.f12503c.setOnSeekCompleteListener(new g());
        this.f12503c.setOnTimedTextListener(new h());
        this.f12503c.setOnVideoSizeChangedListener(new i());
    }

    private void c() {
        if (this.f12503c == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = this.f12511m;
        if (str != null) {
            map.put("Referer", str);
        }
        String str2 = this.f12512n;
        if (str2 != null) {
            map.put(Command.HTTP_HEADER_USER_AGENT, str2);
        }
        map.putAll(this.f12500L);
        try {
            this.f12503c.setDataSource(this.f12502b, Uri.parse(this.f12507g), map);
        } catch (IOException e2) {
            e2.printStackTrace();
            ApasaraExternalPlayer.OnErrorListener onErrorListener = this.f12492C;
            if (onErrorListener != null) {
                onErrorListener.onError(ErrorCode.ERROR_GENERAL_EIO.getValue(), "set dataSource error :" + e2.getMessage());
            }
        }
    }

    private TrackInfo a(MediaPlayer.TrackInfo trackInfo, int i7) {
        TrackInfo trackInfo2 = new TrackInfo();
        trackInfo2.index = i7;
        int trackType = trackInfo.getTrackType();
        trackInfo2.mType = trackType == 2 ? TrackInfo.Type.TYPE_AUDIO : trackType == 1 ? TrackInfo.Type.TYPE_VIDEO : trackType == 4 ? TrackInfo.Type.TYPE_SUBTITLE : TrackInfo.Type.TYPE_VOD;
        trackInfo2.description = trackInfo.getLanguage();
        return trackInfo2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.f12505e.removeMessages(1000);
        if (this.f12506f.getValue() < ApasaraExternalPlayer.PlayerStatus.PLAYER_PREPARED.getValue() || this.f12506f.getValue() > ApasaraExternalPlayer.PlayerStatus.PLAYER_STOPPED.getValue()) {
            return;
        }
        this.f12505e.sendEmptyMessageDelayed(1000, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f12494E == null || this.f12504d == null) {
            return;
        }
        MediaInfo mediaInfo = new MediaInfo();
        TrackInfo[] trackInfoArr = new TrackInfo[this.f12504d.length];
        int i7 = 0;
        while (true) {
            MediaPlayer.TrackInfo[] trackInfoArr2 = this.f12504d;
            if (i7 >= trackInfoArr2.length) {
                mediaInfo.setTrackInfos(trackInfoArr);
                mediaInfo.setDuration((int) getDuration());
                this.f12494E.OnStreamInfoGet(mediaInfo);
                return;
            }
            trackInfoArr[i7] = a(trackInfoArr2[i7], i7);
            i7++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ApasaraExternalPlayer.PlayerStatus playerStatus, boolean z3) {
        ApasaraExternalPlayer.OnStatusChangedListener onStatusChangedListener;
        if (this.f12506f != playerStatus) {
            this.f12506f = playerStatus;
            if (z3 && (onStatusChangedListener = this.f12490A) != null) {
                onStatusChangedListener.onStatusChanged(playerStatus.getValue(), playerStatus.getValue());
            }
        }
        b();
    }
}
