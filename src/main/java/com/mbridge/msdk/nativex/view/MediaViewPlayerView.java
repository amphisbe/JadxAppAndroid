package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.videocommon.view.MyImageView;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;
import v7.AbstractC4530b;

/* JADX INFO: loaded from: classes3.dex */
public class MediaViewPlayerView extends LinearLayout implements VideoPlayerStatusListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private static Handler f26844L = new Handler();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f26845A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f26846B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private CampaignEx f26847C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private com.mbridge.msdk.nativex.listener.a f26848D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Timer f26849E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.download.a f26850F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private VideoNativePlayer f26851G;
    private h H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private AbstractC4530b f26852I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private w7.b f26853J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f26854K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f26855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f26861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26863i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile int f26864l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26865m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26866n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextureView f26867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private LinearLayout f26868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Surface f26869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ProgressBar f26870r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MyImageView f26871s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ImageView f26872t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f26873u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f26874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f26875w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f26876x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AnimationDrawable f26877y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AlphaAnimation f26878z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (MediaViewPlayerView.this.k) {
                    MediaViewPlayerView.this.closeSound();
                    if (MediaViewPlayerView.this.f26848D != null) {
                        MediaViewPlayerView.this.f26848D.b();
                    }
                } else {
                    MediaViewPlayerView.this.openSound();
                    if (MediaViewPlayerView.this.f26848D != null) {
                        MediaViewPlayerView.this.f26848D.a();
                    }
                }
            } catch (Throwable th) {
                p0.b("MediaViewPlayerView", th.getMessage());
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                MediaViewPlayerView.this.pause();
                MediaViewPlayerView.this.f26872t.setVisibility(0);
                MediaViewPlayerView.this.n();
                MediaViewPlayerView.this.c();
                if (MediaViewPlayerView.this.f26848D != null) {
                    MediaViewPlayerView.this.f26848D.c();
                }
                MediaViewPlayerView.this.f26859e = true;
            } catch (Throwable th) {
                p0.b("MediaViewPlayerView", th.getMessage(), th);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MediaViewPlayerView.this.onClickPlayButton();
        }
    }

    public class d implements Animation.AnimationListener {
        public d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MediaViewPlayerView.this.f26873u.setVisibility(0);
            MediaViewPlayerView.this.p();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MediaViewPlayerView.this.c();
                MediaViewPlayerView.this.f();
            } catch (Exception e2) {
                p0.b("MediaViewPlayerView", e2.getMessage());
            }
        }
    }

    public class f implements com.mbridge.msdk.foundation.same.image.c {
        public f() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (MediaViewPlayerView.this.f26871s == null || bitmap == null) {
                return;
            }
            MediaViewPlayerView.this.f26871s.setImageUrl(str);
            MediaViewPlayerView.this.f26871s.setImageBitmap(bitmap);
        }
    }

    public class g extends TimerTask {
        public g() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                MediaViewPlayerView.this.gonePauseView();
            } catch (Throwable th) {
                p0.b("MediaViewPlayerView", th.getMessage(), th);
            }
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MediaViewPlayerView f26886a;

        public h(MediaViewPlayerView mediaViewPlayerView) {
            this.f26886a = mediaViewPlayerView;
        }

        public void a() {
            try {
                MediaViewPlayerView mediaViewPlayerView = this.f26886a;
                if (mediaViewPlayerView == null || mediaViewPlayerView.j) {
                    return;
                }
                p0.c("MediaViewPlayerView", "play end and display endcardView");
                this.f26886a.m();
            } catch (Exception e2) {
                p0.b("MediaViewPlayerView", e2.getMessage());
            }
        }
    }

    public class i implements TextureView.SurfaceTextureListener {
        private i() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i9) {
            try {
                MediaViewPlayerView.this.f26869q = new Surface(surfaceTexture);
                MediaViewPlayerView.this.f26861g = true;
                MediaViewPlayerView.this.f26863i = true;
                if (MediaViewPlayerView.this.f26858d) {
                    if (MediaViewPlayerView.this.f26862h) {
                        MediaViewPlayerView.this.f26857c = false;
                        MediaViewPlayerView.this.f26862h = false;
                    }
                    if (!MediaViewPlayerView.this.isComplete() && !MediaViewPlayerView.this.f26859e) {
                        MediaViewPlayerView.this.startOrPlayVideo();
                        return;
                    }
                    MediaViewPlayerView.this.m();
                    return;
                }
                if (MediaViewPlayerView.this.f26856b) {
                    if (MediaViewPlayerView.this.hasPrepare() && MediaViewPlayerView.this.isComplete()) {
                        MediaViewPlayerView.this.m();
                        return;
                    }
                    MediaViewPlayerView.this.startOrPlayVideo();
                    return;
                }
                if (MediaViewPlayerView.this.hasPrepare() && !MediaViewPlayerView.this.isComplete()) {
                    MediaViewPlayerView.this.startOrPlayVideo();
                    return;
                }
                MediaViewPlayerView.this.m();
            } catch (Exception e2) {
                p0.b("MediaViewPlayerView", e2.getMessage());
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            try {
                if (MediaViewPlayerView.this.f26851G != null && MediaViewPlayerView.this.f26851G.isPlayIng()) {
                    MediaViewPlayerView.this.pause();
                }
                MediaViewPlayerView.this.f26857c = true;
                MediaViewPlayerView.this.f26861g = false;
            } catch (Throwable th) {
                p0.b("MediaViewPlayerView", th.getMessage());
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i9) {
            p0.c("MediaViewPlayerView", "onSurfaceTextureSizeChanged ");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        public /* synthetic */ i(MediaViewPlayerView mediaViewPlayerView, a aVar) {
            this();
        }
    }

    public MediaViewPlayerView(Context context) {
        super(context);
        this.f26855a = false;
        this.f26856b = false;
        this.f26857c = false;
        this.f26858d = false;
        this.f26859e = false;
        this.f26860f = false;
        this.f26861g = false;
        this.f26862h = true;
        this.f26863i = false;
        this.j = true;
        this.k = false;
        this.f26864l = -1;
        this.f26865m = true;
        this.f26866n = true;
        this.f26852I = null;
        this.f26853J = null;
        this.f26854K = false;
        g();
    }

    private String getPlayUrl() {
        String str;
        try {
            CampaignEx campaignEx = this.f26847C;
            if (campaignEx == null) {
                return null;
            }
            try {
                if (this.f26850F == null) {
                    if (campaignEx.getAdType() == 287 || this.f26847C.getAdType() == 94) {
                        str = this.f26847C.getRequestId() + this.f26847C.getId() + this.f26847C.getVideoUrlEncode();
                    } else {
                        str = this.f26847C.getId() + this.f26847C.getVideoUrlEncode() + this.f26847C.getBidToken();
                    }
                    this.f26850F = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f26845A, str);
                }
            } catch (Exception e2) {
                p0.b("MediaViewPlayerView", e2.getMessage());
            }
            com.mbridge.msdk.videocommon.download.a aVar = this.f26850F;
            if (aVar != null && aVar.j() == 5) {
                String strK = this.f26850F.k();
                if (new File(strK).exists()) {
                    return strK;
                }
            }
            String videoUrlEncode = this.f26847C.getVideoUrlEncode();
            if (z0.b(videoUrlEncode)) {
                return videoUrlEncode;
            }
        } catch (Exception e10) {
            p0.b("MediaViewPlayerView", e10.getMessage());
        }
        return null;
    }

    public void closeSound() {
        this.k = false;
        try {
            if (this.f26851G != null) {
                this.f26874v.setImageResource(h0.a(getContext(), "mbridge_nativex_sound_close", "drawable"));
                this.f26851G.closeSound();
            }
            try {
                w7.b bVar = this.f26853J;
                if (bVar != null) {
                    bVar.e(0.0f);
                }
            } catch (IllegalArgumentException e2) {
                p0.a("OMSDK", e2.getMessage());
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public boolean curIsFullScreen() {
        return this.f26858d;
    }

    public Campaign getCampaign() {
        return this.f26847C;
    }

    public boolean getIsActiviePause() {
        return this.f26859e;
    }

    public void gonePauseView() {
        Handler handler = f26844L;
        if (handler != null) {
            handler.post(new e());
        }
    }

    public boolean halfLoadingViewisVisible() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.loadingViewIsVisible();
            }
            return false;
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean hasPrepare() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.hasPrepare();
            }
            return false;
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean initPlayerViewData(String str, CampaignEx campaignEx, boolean z3, VideoPlayerStatusListener videoPlayerStatusListener, com.mbridge.msdk.videocommon.download.a aVar, String str2) {
        try {
            if (TextUtils.isEmpty(str) || campaignEx == null) {
                return false;
            }
            this.f26846B = str;
            this.f26856b = z3;
            this.f26847C = campaignEx;
            this.f26850F = aVar;
            this.f26845A = str2;
            this.f26851G.initParameter(campaignEx.getVideoUrlEncode(), true, this.j, this.f26871s, videoPlayerStatusListener);
            h();
            this.f26855a = true;
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
            this.f26855a = false;
        }
        return true;
    }

    public boolean isComplete() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.isComplete();
            }
            return false;
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean isPlaying() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.isPlaying();
            }
            return false;
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingEnd() {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingStart(String str) {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingTimeOut(String str) {
    }

    public void onClickPlayButton() {
        com.mbridge.msdk.nativex.listener.a aVar;
        try {
            e();
            f();
            setIsComplete(false);
            if (this.f26860f) {
                this.f26851G.play();
            } else if (!hasPrepare() || this.f26857c) {
                p0.c("MediaViewPlayerView", "点击播放 playVideo()");
                this.f26851G.replaySameSource(getContext(), this.f26846B, this.f26869q);
            } else {
                p0.c("MediaViewPlayerView", "startOrPlayVideo() hasPrepare():" + hasPrepare() + " mIsNeedToRepeatPrepare:" + this.f26857c);
                startOrPlayVideo();
            }
            if (this.f26859e && (aVar = this.f26848D) != null) {
                aVar.d();
            }
            this.f26859e = false;
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void onClickPlayerView() {
        ImageView imageView;
        try {
            MyImageView myImageView = this.f26871s;
            if ((myImageView == null || myImageView.getVisibility() != 0) && isPlaying() && (imageView = this.f26873u) != null) {
                if (imageView.getVisibility() == 0) {
                    gonePauseView();
                    a();
                    return;
                }
                AlphaAnimation alphaAnimation = this.f26878z;
                if (alphaAnimation != null) {
                    alphaAnimation.cancel();
                }
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                this.f26878z = alphaAnimation2;
                alphaAnimation2.setDuration(300L);
                this.f26878z.setInterpolator(new DecelerateInterpolator());
                this.f26878z.setAnimationListener(new d());
                n();
                this.f26876x.startAnimation(this.f26878z);
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayCompleted() {
        if (this.f26848D != null && !TextUtils.isEmpty(this.f26846B)) {
            this.f26848D.a(this.f26846B);
        }
        h hVar = this.H;
        if (hVar != null) {
            hVar.a();
            return;
        }
        try {
            if (this.j) {
                return;
            }
            this.f26857c = true;
            m();
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayError(String str) {
        try {
            this.f26857c = true;
            m();
            if (this.f26854K) {
                return;
            }
            this.f26851G.play(getContext(), this.f26846B, this.f26869q);
            this.f26854K = true;
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i7, int i9) {
        try {
            e();
            l();
            this.f26859e = false;
            this.f26857c = false;
            this.f26864l = i7;
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgressMS(int i7, int i9) {
        a(i7, i9);
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlaySetDataSourceError(String str) {
        try {
            this.f26857c = true;
            b();
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i7) {
        if (this.f26848D == null || TextUtils.isEmpty(this.f26846B)) {
            return;
        }
        this.f26848D.b(this.f26846B);
    }

    public void openSound() {
        this.k = true;
        try {
            if (this.f26851G != null) {
                this.f26874v.setImageResource(h0.a(getContext(), "mbridge_nativex_sound_open", "drawable"));
                this.f26851G.openSound();
            }
            try {
                w7.b bVar = this.f26853J;
                if (bVar != null) {
                    bVar.e(1.0f);
                    return;
                }
                return;
            } catch (IllegalArgumentException e2) {
                p0.a("OMSDK", e2.getMessage());
                return;
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
        p0.b("MediaViewPlayerView", th.getMessage());
    }

    public void pause() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                videoNativePlayer.pause();
                this.f26860f = true;
            }
            if (this.f26853J != null) {
                p0.b("omsdk", "mediaviewplayerview pause");
                v7.i iVar = this.f26853J.f38561a;
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, null);
            }
            d();
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void playVideo() {
        w7.b bVar;
        try {
            if (this.f26855a && this.f26851G != null) {
                if (!this.f26861g) {
                    m();
                    return;
                }
                if ((!TextUtils.isEmpty(this.f26846B) && this.f26846B.startsWith("http")) || this.f26846B.startsWith("https")) {
                    this.f26846B = getPlayUrl();
                }
                e();
                this.f26851G.play(getContext(), this.f26846B, this.f26869q);
                if ((this.f26860f || this.f26859e) && (bVar = this.f26853J) != null) {
                    this.f26860f = false;
                    bVar.c();
                }
                if (this.k) {
                    this.f26851G.openSound();
                } else {
                    this.f26851G.closeSound();
                }
                this.f26857c = false;
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void registerView(AbstractC4530b abstractC4530b) {
        this.f26852I = abstractC4530b;
        if (abstractC4530b != null) {
            abstractC4530b.d(this);
            LinearLayout linearLayout = this.f26868p;
            v7.e eVar = v7.e.f38322d;
            abstractC4530b.a(linearLayout, eVar);
            abstractC4530b.a(this.f26870r, eVar);
            MyImageView myImageView = this.f26871s;
            v7.e eVar2 = v7.e.f38319a;
            abstractC4530b.a(myImageView, eVar2);
            abstractC4530b.a(this.f26872t, eVar2);
            abstractC4530b.a(this.f26873u, eVar2);
            abstractC4530b.a(this.f26874v, eVar);
        }
    }

    public void release() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                videoNativePlayer.releasePlayer();
                this.f26851G = null;
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setAllowLoopPlay(boolean z3) {
        this.j = z3;
    }

    public void setEnterFullScreen() {
        try {
            p0.c("MediaViewPlayerView", "setEnterFullScreen");
            this.f26858d = true;
            this.f26862h = true;
            this.f26874v.setVisibility(0);
            d();
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void setExitFullScreen() {
        try {
            this.f26858d = false;
            this.f26857c = false;
            this.f26874v.setVisibility(8);
            l();
            e();
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void setIsActivePause(boolean z3) {
        this.f26859e = z3;
    }

    public void setIsComplete(boolean z3) {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                videoNativePlayer.setIsComplete(z3);
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setIsFrontDesk(boolean z3) {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                videoNativePlayer.setIsFrontDesk(z3);
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setMediaViewPlayListener(h hVar) {
        this.H = hVar;
    }

    public void setOnMediaViewPlayerViewListener(com.mbridge.msdk.nativex.listener.a aVar) {
        this.f26848D = aVar;
    }

    public void setVideoEvents(w7.b bVar) {
        this.f26853J = bVar;
    }

    public void showPlayView() {
        this.f26872t.setVisibility(0);
    }

    public void showProgressView(boolean z3) {
        this.f26866n = z3;
        ProgressBar progressBar = this.f26870r;
        if (progressBar != null) {
            progressBar.setVisibility(z3 ? 0 : 4);
        }
    }

    public void showSoundIndicator(boolean z3) {
        this.f26865m = z3;
        if (z3) {
            l();
        } else {
            d();
        }
    }

    public void startOrPlayVideo() {
        try {
            if (!this.f26861g) {
                m();
            } else if (hasPrepare()) {
                o();
            } else {
                playVideo();
            }
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void stop() {
        try {
            VideoNativePlayer videoNativePlayer = this.f26851G;
            if (videoNativePlayer != null) {
                videoNativePlayer.stop();
            }
            d();
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void unregisterView() {
        AbstractC4530b abstractC4530b = this.f26852I;
        if (abstractC4530b != null) {
            abstractC4530b.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f26872t.getVisibility() != 0) {
            this.f26876x.setVisibility(8);
        }
    }

    private void g() {
        try {
            j();
            i();
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    private void h() {
        try {
            CampaignEx campaignEx = this.f26847C;
            if (campaignEx == null) {
                return;
            }
            String imageUrl = campaignEx.getImageUrl();
            if (z0.a(imageUrl) || getContext() == null) {
                return;
            }
            if (com.mbridge.msdk.foundation.same.image.b.a(getContext()).c(imageUrl)) {
                Bitmap bitmapB = com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).b(imageUrl);
                MyImageView myImageView = this.f26871s;
                if (myImageView != null && bitmapB != null) {
                    myImageView.setImageUrl(imageUrl);
                    this.f26871s.setImageBitmap(bitmapB);
                    this.f26871s.setVisibility(0);
                }
            } else {
                com.mbridge.msdk.foundation.same.image.b.a(getContext()).a(imageUrl, new f());
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void i() {
        VideoNativePlayer videoNativePlayer = new VideoNativePlayer();
        this.f26851G = videoNativePlayer;
        videoNativePlayer.setSelfVideoFeedsPlayerListener(this);
    }

    private void j() {
        try {
            a aVar = null;
            View viewInflate = LayoutInflater.from(getContext()).inflate(h0.a(getContext(), "mbridge_nativex_playerview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            if (viewInflate != null) {
                this.f26868p = (LinearLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_ll_loading", "id"));
                TextureView textureView = (TextureView) viewInflate.findViewById(h0.a(getContext(), "mbridge_textureview", "id"));
                this.f26867o = textureView;
                textureView.setKeepScreenOn(true);
                this.f26867o.setSurfaceTextureListener(new i(this, aVar));
                this.f26870r = (ProgressBar) viewInflate.findViewById(h0.a(getContext(), "mbridge_progress", "id"));
                this.f26871s = (MyImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_iv_playend_pic", "id"));
                this.f26872t = (ImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_iv_play", "id"));
                this.f26873u = (ImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_iv_pause", "id"));
                this.f26874v = (ImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_iv_sound", "id"));
                this.f26876x = viewInflate.findViewById(h0.a(getContext(), "mbridge_view_cover", "id"));
                ImageView imageView = (ImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_iv_sound_animation", "id"));
                this.f26875w = imageView;
                AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
                this.f26877y = animationDrawable;
                animationDrawable.start();
                k();
                addView(viewInflate, -1, -1);
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void k() {
        this.f26874v.setOnClickListener(new a());
        this.f26873u.setOnClickListener(new b());
        this.f26872t.setOnClickListener(new c());
    }

    private void l() {
        ImageView imageView;
        if (this.f26858d || (imageView = this.f26875w) == null || imageView.getVisibility() == 0 || !this.f26865m) {
            return;
        }
        this.f26875w.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            this.f26871s.setVisibility(0);
            this.f26872t.setVisibility(0);
            n();
            c();
            this.f26870r.setVisibility(8);
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        this.f26876x.setVisibility(0);
    }

    private void o() {
        w7.b bVar;
        try {
            if (this.f26851G == null) {
                return;
            }
            e();
            if (this.f26863i) {
                this.f26851G.start(this.f26869q);
                this.f26863i = false;
            } else {
                this.f26851G.start();
            }
            if ((this.f26860f || this.f26859e) && (bVar = this.f26853J) != null) {
                this.f26860f = false;
                bVar.c();
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        a();
        this.f26849E = new Timer();
        this.f26849E.schedule(new g(), 2000L);
    }

    private void b() {
        try {
            if (URLUtil.isNetworkUrl(this.f26846B)) {
                return;
            }
            String videoUrlEncode = this.f26847C.getVideoUrlEncode();
            if (z0.b(videoUrlEncode)) {
                this.f26846B = videoUrlEncode;
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f26873u.setVisibility(8);
    }

    private void d() {
        if (this.f26875w.getVisibility() == 0) {
            this.f26875w.setVisibility(8);
        }
    }

    private void e() {
        try {
            this.f26871s.setVisibility(8);
            this.f26872t.setVisibility(8);
            f();
            showProgressView(this.f26866n);
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void a(int i7, int i9) {
        try {
            ProgressBar progressBar = this.f26870r;
            if (progressBar == null || progressBar.getVisibility() != 0) {
                return;
            }
            if (i9 > 0) {
                this.f26870r.setMax(i9);
            }
            if (i7 >= 0) {
                this.f26870r.setProgress(i7 + 1);
            }
        } catch (Throwable th) {
            p0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void a() {
        try {
            Handler handler = f26844L;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Timer timer = this.f26849E;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e2) {
            p0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public MediaViewPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26855a = false;
        this.f26856b = false;
        this.f26857c = false;
        this.f26858d = false;
        this.f26859e = false;
        this.f26860f = false;
        this.f26861g = false;
        this.f26862h = true;
        this.f26863i = false;
        this.j = true;
        this.k = false;
        this.f26864l = -1;
        this.f26865m = true;
        this.f26866n = true;
        this.f26852I = null;
        this.f26853J = null;
        this.f26854K = false;
        g();
    }
}
