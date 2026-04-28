package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.C1127w0;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.z7;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class v1 extends r1 implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final w1 f16091N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private MediaPlayer f16092O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final View f16093P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    protected final AppLovinVideoView f16094Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    protected final C1083a f16095R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected final com.applovin.impl.adview.g f16096S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    protected C1092e0 f16097T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    protected final ImageView f16098U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    protected com.applovin.impl.adview.l f16099V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected final ProgressBar f16100W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    protected ProgressBar f16101X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    protected ImageView f16102Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final e f16103Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final d f16104a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final Handler f16105b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final Handler f16106c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    protected final C1127w0 f16107d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    protected final C1127w0 f16108e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final boolean f16109f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected boolean f16110g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected long f16111h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f16112i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f16113j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected boolean f16114k0;
    private boolean l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final AtomicBoolean f16115m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final AtomicBoolean f16116n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private long f16117o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private long f16118p0;

    public class a implements C1127w0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f16119a;

        public a(int i7) {
            this.f16119a = i7;
        }

        @Override // com.applovin.impl.C1127w0.b
        public void a() {
            if (v1.this.f16097T != null) {
                long seconds = ((long) this.f16119a) - TimeUnit.MILLISECONDS.toSeconds(r0.f16094Q.getCurrentPosition());
                if (seconds <= 0) {
                    v1.this.f15383v = true;
                } else if (v1.this.R()) {
                    v1.this.f16097T.setProgress((int) seconds);
                }
            }
        }

        @Override // com.applovin.impl.C1127w0.b
        public boolean b() {
            return v1.this.R();
        }
    }

    public class b implements C1127w0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f16121a;

        public b(Integer num) {
            this.f16121a = num;
        }

        @Override // com.applovin.impl.C1127w0.b
        public void a() {
            v1 v1Var = v1.this;
            if (v1Var.f16114k0) {
                v1Var.f16100W.setVisibility(8);
            } else {
                v1.this.f16100W.setProgress((int) ((v1Var.f16094Q.getCurrentPosition() / v1.this.f16111h0) * this.f16121a.intValue()));
            }
        }

        @Override // com.applovin.impl.C1127w0.b
        public boolean b() {
            return !v1.this.f16114k0;
        }
    }

    public class c implements C1127w0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f16123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f16124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Long f16125c;

        public c(long j, Integer num, Long l9) {
            this.f16123a = j;
            this.f16124b = num;
            this.f16125c = l9;
        }

        @Override // com.applovin.impl.C1127w0.b
        public void a() {
            v1.this.f16101X.setProgress((int) ((v1.this.f15379r / this.f16123a) * this.f16124b.intValue()));
            v1 v1Var = v1.this;
            v1Var.f15379r = this.f16125c.longValue() + v1Var.f15379r;
        }

        @Override // com.applovin.impl.C1127w0.b
        public boolean b() {
            return v1.this.f15379r < this.f16123a;
        }
    }

    public class d implements z7.a {
        private d() {
        }

        @Override // com.applovin.impl.z7.a
        public void a(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            v1.this.a("video_button");
        }

        @Override // com.applovin.impl.z7.a
        public void b(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            v1.this.a(lVar.getAndClearLastClickEvent(), (Bundle) null);
        }

        @Override // com.applovin.impl.z7.a
        public void c(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Fully Watched from video button...");
            }
            v1.this.f15361K = true;
        }

        @Override // com.applovin.impl.z7.a
        public void d(com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            v1.this.V();
        }

        public /* synthetic */ d(v1 v1Var, a aVar) {
            this();
        }

        @Override // com.applovin.impl.z7.a
        public void a(com.applovin.impl.adview.l lVar, Bundle bundle) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            v1.this.a(lVar.getAndClearLastClickEvent(), bundle);
        }

        @Override // com.applovin.impl.z7.a
        public void b(Uri uri, com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            x6.c(uri, v1.this.f15372i.getController().g(), v1.this.f15365b);
        }

        @Override // com.applovin.impl.z7.a
        public void a(Uri uri, com.applovin.impl.adview.l lVar) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            x6.a(uri, v1.this.f15372i.getController(), v1.this.f15365b);
        }
    }

    public class e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        private e() {
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            v1.this.a(motionEvent, (Bundle) null);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "Video completed");
            }
            v1.this.l0 = true;
            v1 v1Var = v1.this;
            if (!v1Var.f15381t) {
                v1Var.U();
            } else if (v1Var.i()) {
                v1.this.B();
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i9) {
            v1.this.g(AbstractC4549a.f("Video view error (", i7, ",", i9, ")"));
            v1.this.f16094Q.start();
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i7, int i9) {
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", AbstractC4549a.f("MediaPlayer Info: (", i7, ", ", i9, ")"));
            }
            if (i7 == 701) {
                v1.this.T();
                return false;
            }
            if (i7 != 3) {
                if (i7 != 702) {
                    return false;
                }
                v1.this.F();
                return false;
            }
            v1.this.f16107d0.b();
            v1 v1Var = v1.this;
            if (v1Var.f16096S != null) {
                v1Var.Q();
            }
            v1.this.F();
            if (!v1.this.H.b()) {
                return false;
            }
            v1.this.w();
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            v1.this.f16092O = mediaPlayer;
            mediaPlayer.setOnInfoListener(v1.this.f16103Z);
            mediaPlayer.setOnErrorListener(v1.this.f16103Z);
            float f5 = !v1.this.f16110g0 ? 1 : 0;
            mediaPlayer.setVolume(f5, f5);
            v1.this.f15382u = (int) TimeUnit.MILLISECONDS.toSeconds(mediaPlayer.getDuration());
            v1.this.d(mediaPlayer.getDuration());
            v1.this.P();
            com.applovin.impl.sdk.o oVar = v1.this.f15366c;
            if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + v1.this.f16092O);
            }
        }

        public /* synthetic */ e(v1 v1Var, a aVar) {
            this();
        }
    }

    public class f implements View.OnClickListener {
        private f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v1 v1Var = v1.this;
            if (view == v1Var.f16096S) {
                v1Var.V();
                return;
            }
            if (view == v1Var.f16098U) {
                v1Var.W();
            } else if (com.applovin.impl.sdk.o.a()) {
                v1.this.f15366c.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }

        public /* synthetic */ f(v1 v1Var, a aVar) {
            this();
        }
    }

    public v1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.f16091N = new w1(this.f15364a, this.f15367d, this.f15365b);
        a aVar = null;
        this.f16102Y = null;
        e eVar = new e(this, aVar);
        this.f16103Z = eVar;
        d dVar = new d(this, aVar);
        this.f16104a0 = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f16105b0 = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.f16106c0 = handler2;
        C1127w0 c1127w0 = new C1127w0(handler, this.f15365b);
        this.f16107d0 = c1127w0;
        this.f16108e0 = new C1127w0(handler2, this.f15365b);
        boolean zQ0 = this.f15364a.Q0();
        this.f16109f0 = zQ0;
        this.f16110g0 = a7.e(this.f15365b);
        this.f16113j0 = -1;
        this.f16115m0 = new AtomicBoolean();
        this.f16116n0 = new AtomicBoolean();
        this.f16117o0 = -2L;
        this.f16118p0 = 0L;
        if (!bVar.hasVideoUrl()) {
            throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
        }
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
        this.f16094Q = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(eVar);
        appLovinVideoView.setOnCompletionListener(eVar);
        appLovinVideoView.setOnErrorListener(eVar);
        bVar.h().putString("video_view_address", r7.a(appLovinVideoView));
        View view = new View(activity);
        this.f16093P = view;
        boolean z3 = false;
        view.setBackgroundColor(Color.argb(254, 0, 0, 0));
        if (((Boolean) kVar.a(l4.f14514k1)).booleanValue()) {
            view.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.f14499i0, activity, eVar));
        } else {
            appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.f14499i0, activity, eVar));
            view.setOnTouchListener(new com.applovin.impl.adview.q(1));
        }
        f fVar = new f(this, aVar);
        if (bVar.o0() >= 0) {
            com.applovin.impl.adview.g gVar = new com.applovin.impl.adview.g(bVar.e0(), activity);
            this.f16096S = gVar;
            gVar.setVisibility(8);
            gVar.setOnClickListener(fVar);
        } else {
            this.f16096S = null;
        }
        if (a(this.f16110g0, kVar)) {
            ImageView imageView = new ImageView(activity);
            this.f16098U = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setClickable(true);
            imageView.setOnClickListener(fVar);
            e(this.f16110g0);
        } else {
            this.f16098U = null;
        }
        String strL0 = bVar.l0();
        if (StringUtils.isValidString(strL0)) {
            z7 z7Var = new z7(kVar);
            z7Var.a(new WeakReference(dVar));
            com.applovin.impl.adview.l lVar = new com.applovin.impl.adview.l(bVar.k0(), bVar, z7Var, activity);
            this.f16099V = lVar;
            lVar.a(strL0);
        } else {
            this.f16099V = null;
        }
        if (zQ0) {
            C1083a c1083a = new C1083a(activity, ((Integer) kVar.a(l4.f14537n2)).intValue(), R.attr.progressBarStyleLarge);
            this.f16095R = c1083a;
            c1083a.setColor(Color.parseColor("#75FFFFFF"));
            c1083a.setBackgroundColor(Color.parseColor("#00000000"));
            c1083a.setVisibility(8);
            AppLovinCommunicator.getInstance(activity).subscribe(this, "video_caching_failed");
        } else {
            this.f16095R = null;
        }
        int iD = d();
        if (((Boolean) kVar.a(l4.f14388S1)).booleanValue() && iD > 0) {
            z3 = true;
        }
        if (this.f16097T == null && z3) {
            this.f16097T = new C1092e0(activity);
            int iT = bVar.t();
            this.f16097T.setTextColor(iT);
            this.f16097T.setTextSize(((Integer) kVar.a(l4.f14382R1)).intValue());
            this.f16097T.setFinishedStrokeColor(iT);
            this.f16097T.setFinishedStrokeWidth(((Integer) kVar.a(l4.f14375Q1)).intValue());
            this.f16097T.setMax(iD);
            this.f16097T.setProgress(iD);
            c1127w0.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1L), new a(iD));
        }
        if (!bVar.v0()) {
            this.f16100W = null;
            return;
        }
        Long l9 = (Long) kVar.a(l4.f14515k2);
        Integer num = (Integer) kVar.a(l4.f14522l2);
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleHorizontal);
        this.f16100W = progressBar;
        a(progressBar, bVar.u0(), num.intValue());
        c1127w0.a("PROGRESS_BAR", l9.longValue(), new b(num));
    }

    private void N() {
        com.applovin.impl.adview.l lVar;
        q7 q7VarM0 = this.f15364a.m0();
        if (q7VarM0 == null || !q7VarM0.j() || this.f16114k0 || (lVar = this.f16099V) == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new com.applovin.impl.sdk.z(this, lVar.getVisibility() == 4, q7VarM0.h(), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (this.f16114k0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
                return;
            }
            return;
        }
        if (this.f15365b.m0().isApplicationPaused()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.k("AppLovinFullscreenActivity", "Skip video resume - app paused");
                return;
            }
            return;
        }
        if (this.f16113j0 < 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "Invalid last video position");
                return;
            }
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Resuming video at position " + this.f16113j0 + "ms for MediaPlayer: " + this.f16092O);
        }
        this.f16094Q.seekTo(this.f16113j0);
        this.f16094Q.start();
        this.f16107d0.b();
        this.f16113j0 = -1;
        a(new R0(this, 4), 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (this.f16116n0.compareAndSet(false, true)) {
            a(this.f16096S, this.f15364a.o0(), new R0(this, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    private void e(boolean z3) {
        if (AbstractC1104k0.d()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.f15367d.getDrawable(z3 ? com.applovin.sdk.R.drawable.applovin_ic_unmute_to_mute : com.applovin.sdk.R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.f16098U.setScaleType(ImageView.ScaleType.FIT_XY);
                this.f16098U.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        ImageViewUtils.setImageUri(this.f16098U, z3 ? this.f15364a.Q() : this.f15364a.j0(), this.f15365b);
    }

    private void f(boolean z3) {
        this.f16112i0 = D();
        if (z3) {
            this.f16094Q.pause();
        } else {
            this.f16094Q.stopPlayback();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        b8.a(this.f16099V, str, "AppLovinFullscreenActivity", this.f15365b);
    }

    @Override // com.applovin.impl.r1
    public void B() {
        this.f16091N.a(this.f15373l);
        this.f15378q = SystemClock.elapsedRealtime();
    }

    public void P() {
        long jZ;
        long millis;
        if (this.f15364a.Y() >= 0 || this.f15364a.Z() >= 0) {
            if (this.f15364a.Y() >= 0) {
                jZ = this.f15364a.Y();
            } else {
                com.applovin.impl.sdk.ad.a aVar = (com.applovin.impl.sdk.ad.a) this.f15364a;
                long j = this.f16111h0;
                long j9 = j > 0 ? j : 0L;
                if (aVar.f1()) {
                    int iP1 = (int) ((com.applovin.impl.sdk.ad.a) this.f15364a).p1();
                    if (iP1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iP1);
                    } else {
                        int iS = (int) aVar.s();
                        if (iS > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iS);
                        }
                    }
                    j9 += millis;
                }
                jZ = (long) ((((double) this.f15364a.Z()) / 100.0d) * j9);
            }
            c(jZ);
        }
    }

    public boolean R() {
        return (this.f15383v || this.f16114k0 || !this.f16094Q.isPlaying()) ? false : true;
    }

    public boolean S() {
        return i() && !G();
    }

    public void T() {
        AppLovinSdkUtils.runOnUiThread(new R0(this, 2));
    }

    public void U() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        f(this.f15364a.m1());
        long jW = this.f15364a.W();
        if (jW > 0) {
            this.f15379r = 0L;
            Long l9 = (Long) this.f15365b.a(l4.f14583t2);
            Integer num = (Integer) this.f15365b.a(l4.f14607w2);
            ProgressBar progressBar = new ProgressBar(this.f15367d, null, R.attr.progressBarStyleHorizontal);
            this.f16101X = progressBar;
            a(progressBar, this.f15364a.V(), num.intValue());
            this.f16108e0.a("POSTITIAL_PROGRESS_BAR", l9.longValue(), new c(jW, num, l9));
            this.f16108e0.b();
        }
        this.f16091N.a(this.k, this.j, this.f15372i, this.f16101X);
        StringBuilder sb2 = new StringBuilder("javascript:al_onPoststitialShow(");
        sb2.append(this.f15386y);
        sb2.append(",");
        a(AbstractC3879d.p(sb2, this.f15387z, ");"), this.f15364a.H());
        if (this.k != null) {
            if (this.f15364a.s() >= 0) {
                a(this.k, this.f15364a.s(), new R0(this, 6));
            } else {
                this.k.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = this.k;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        ProgressBar progressBar2 = this.f16101X;
        if (progressBar2 != null) {
            arrayList.add(new u3(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.f15364a.getAdEventTracker().b(this.f15372i, arrayList);
        q();
        this.f16114k0 = true;
    }

    public void V() {
        this.f16117o0 = SystemClock.elapsedRealtime() - this.f16118p0;
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", Z1.a.g(this.f16117o0, "ms", new StringBuilder("Attempting to skip video with skip time: ")));
        }
        if (!S()) {
            E();
            return;
        }
        w();
        o();
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
        }
        this.H.e();
    }

    public void W() {
        MediaPlayer mediaPlayer = this.f16092O;
        if (mediaPlayer == null) {
            return;
        }
        try {
            float f5 = this.f16110g0 ? 1.0f : 0.0f;
            mediaPlayer.setVolume(f5, f5);
            boolean z3 = !this.f16110g0;
            this.f16110g0 = z3;
            e(z3);
            a(this.f16110g0, 0L);
        } catch (Throwable unused) {
        }
    }

    public void d(long j) {
        this.f16111h0 = j;
    }

    public void g(String str) {
        if (com.applovin.impl.sdk.o.a()) {
            com.applovin.impl.sdk.o oVar = this.f15366c;
            StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("Encountered media error: ", str, " for ad: ");
            sbK.append(this.f15364a);
            oVar.b("AppLovinFullscreenActivity", sbK.toString());
        }
        if (this.f16115m0.compareAndSet(false, true)) {
            if (((Boolean) this.f15365b.a(l4.f14342L0)).booleanValue()) {
                this.f15365b.H().d(this.f15364a, com.applovin.impl.sdk.k.o());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = this.f15357F;
            if (appLovinAdDisplayListener instanceof f2) {
                ((f2) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            String str2 = this.f15364a instanceof b7 ? "handleVastVideoError" : "handleVideoError";
            this.f15365b.E().a(str2, str, this.f15364a);
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("source", str2);
            CollectionUtils.putStringIfValid("error_message", str, mapHashMap);
            this.f15365b.g().a(y1.f16348s, this.f15364a, mapHashMap);
            a("media_error");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    @Override // com.applovin.impl.r1
    public void n() {
        super.a(D(), this.f16109f0, G(), this.f16117o0);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.f15364a.getAdIdNumber() && this.f16109f0) {
                int i7 = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && i7 >= 200 && i7 < 300) || this.l0 || this.f16094Q.isPlaying()) {
                    return;
                }
                g("Video cache error during stream. ResponseCode=" + i7 + ", exception=" + string);
            }
        }
    }

    @Override // com.applovin.impl.r1
    public void s() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.d("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (((Boolean) this.f15365b.a(l4.f14385R5)).booleanValue()) {
                b8.b(this.f16099V);
                this.f16099V = null;
            }
            if (this.f16109f0) {
                AppLovinCommunicator.getInstance(this.f15367d).unsubscribe(this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.f16094Q;
            if (appLovinVideoView != null) {
                appLovinVideoView.pause();
                this.f16094Q.stopPlayback();
            }
            MediaPlayer mediaPlayer = this.f16092O;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.s();
    }

    @Override // com.applovin.impl.r1
    public void w() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Pausing video");
        }
        this.f16113j0 = this.f16094Q.getCurrentPosition();
        this.f16094Q.pause();
        this.f16107d0.c();
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Paused video at position " + this.f16113j0 + "ms");
        }
    }

    @Override // com.applovin.impl.r1
    public void x() {
        a((ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        C1083a c1083a = this.f16095R;
        if (c1083a != null) {
            c1083a.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        C1083a c1083a = this.f16095R;
        if (c1083a != null) {
            c1083a.a();
            C1083a c1083a2 = this.f16095R;
            Objects.requireNonNull(c1083a2);
            a(new M(c1083a2, 10), 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.f16117o0 = -1L;
        this.f16118p0 = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        C1083a c1083a = this.f16095R;
        if (c1083a != null) {
            c1083a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        this.f15378q = SystemClock.elapsedRealtime();
    }

    public int D() {
        long currentPosition = this.f16094Q.getCurrentPosition();
        if (this.l0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.f16111h0) * 100.0f) : this.f16112i0;
    }

    public void E() {
        this.f15386y++;
        if (this.f15364a.E()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            a("video_skip");
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "Skipping video...");
            }
            U();
        }
    }

    public void F() {
        AppLovinSdkUtils.runOnUiThread(new R0(this, 3));
    }

    public boolean G() {
        if (this.f15361K && this.f15364a.j1()) {
            return true;
        }
        return H();
    }

    public boolean H() {
        return D() >= this.f15364a.q0();
    }

    @Override // com.applovin.impl.r1
    public void b(boolean z3) {
        super.b(z3);
        if (z3) {
            b(0L);
            if (this.f16114k0) {
                this.f16108e0.b();
                return;
            }
            return;
        }
        if (this.f16114k0) {
            this.f16108e0.c();
        } else {
            w();
        }
    }

    @Override // com.applovin.impl.r1
    public void f() {
        super.f();
        B();
    }

    @Override // com.applovin.impl.r1
    public void a(ViewGroup viewGroup) {
        String str;
        this.f16091N.a(this.f16098U, this.f16096S, this.f16099V, this.f16095R, this.f16100W, this.f16097T, this.f16094Q, this.f16093P, this.f15372i, this.j, this.f16102Y, viewGroup);
        if (AbstractC1104k0.g() && (str = this.f15365b.n0().getExtraParameters().get("audio_focus_request")) != null) {
            this.f16094Q.setAudioFocusRequest(Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (a(!this.f16109f0)) {
            return;
        }
        this.f16094Q.setVideoURI(this.f15364a.w0());
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null) {
            kVar.b();
        }
        this.f16094Q.start();
        if (this.f16109f0) {
            T();
        }
        this.f15372i.renderAd(this.f15364a);
        if (this.f16096S != null) {
            this.f15365b.q0().a(new f6(this.f15365b, "scheduleSkipButton", new R0(this, 5)), r5.b.TIMEOUT, this.f15364a.p0(), true);
        }
        super.c(this.f16110g0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z3, long j) {
        if (z3) {
            r7.a(this.f16099V, j, (Runnable) null);
        } else {
            r7.b(this.f16099V, j, (Runnable) null);
        }
    }

    @Override // com.applovin.impl.r1
    public void b(long j) {
        a(new R0(this, 0), j);
    }

    @Override // com.applovin.impl.c2.a
    public void b() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    @Override // com.applovin.impl.r1
    public void g() {
        super.g();
        this.f16091N.a(this.f16099V);
        this.f16091N.a((View) this.f16096S);
        if (!i() || this.f16114k0) {
            B();
        }
    }

    @Override // com.applovin.impl.r1
    public void a(String str, long j) {
        super.a(str, j);
        if (this.f16099V == null || j < 0 || !StringUtils.isValidString(str)) {
            return;
        }
        a(new E(22, this, str), j);
    }

    private void a(ProgressBar progressBar, int i7, int i9) {
        progressBar.setMax(i9);
        progressBar.setPadding(0, 0, 0, 0);
        if (AbstractC1104k0.d()) {
            progressBar.setProgressTintList(ColorStateList.valueOf(i7));
        }
    }

    @Override // com.applovin.impl.r1
    public void a(String str) {
        this.f16107d0.a();
        this.f16108e0.a();
        this.f16105b0.removeCallbacksAndMessages(null);
        this.f16106c0.removeCallbacksAndMessages(null);
        if (!((Boolean) this.f15365b.a(l4.f14526l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = this.f15364a;
            if (bVar != null) {
                bVar.a(str);
            }
            n();
        }
        super.a(str);
    }

    public void a(MotionEvent motionEvent, Bundle bundle) {
        Context context;
        if (this.f15364a.P0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f15366c.a("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri uriN0 = this.f15364a.n0();
            if (uriN0 != null) {
                if (!((Boolean) this.f15365b.a(l4.f14612x)).booleanValue() || (context = this.f15367d) == null) {
                    AppLovinAdView appLovinAdView = this.f15372i;
                    context = appLovinAdView != null ? appLovinAdView.getContext() : com.applovin.impl.sdk.k.o();
                }
                this.f15365b.k().trackAndLaunchVideoClick(this.f15364a, uriN0, motionEvent, bundle, this, context);
                l2.a(this.f15356E, this.f15364a);
                this.f15387z++;
                return;
            }
            return;
        }
        N();
    }

    private static boolean a(boolean z3, com.applovin.impl.sdk.k kVar) {
        if (!((Boolean) kVar.a(l4.f14456c2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) kVar.a(l4.f14463d2)).booleanValue() || z3) {
            return true;
        }
        return ((Boolean) kVar.a(l4.f14478f2)).booleanValue();
    }

    @Override // com.applovin.impl.c2.a
    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f15366c.a("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        E();
    }
}
