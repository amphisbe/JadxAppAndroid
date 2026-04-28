package com.bytedance.sdk.shortplay.a;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.d;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.vodsetting.Module;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements VideoEngineCallback, VideoEngineInfoListener, VideoInfoListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public TTVideoEngine f18988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f18989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a f18990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f18992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IVideoModel f18993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f18994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final View f18995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final PSSDK.DetailPageConfig f18996i;
    private final com.bytedance.sdk.shortplay.a.a.h j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f18998m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f18999n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f19000o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f19001p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f19002q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f19003r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19004s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f19005t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f19006u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f19007v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f19008w;

    public interface a {
        void a(int i7);

        void a(long j);

        void a(PSSDK.VideoPlayInfo videoPlayInfo);

        void a(Error error);

        void a_();

        void b(int i7);

        void b_();

        void c();

        void d();

        void e();
    }

    public r(Context context, View view, PSSDK.DetailPageConfig detailPageConfig, com.bytedance.sdk.shortplay.a.a.h hVar) {
        this.f18994g = context;
        this.f18995h = view;
        this.f18996i = detailPageConfig;
        this.j = hVar;
    }

    public static /* synthetic */ void c(r rVar) {
        a aVar = rVar.f18990c;
        if (aVar != null) {
            aVar.e();
        }
    }

    public static /* synthetic */ void d(r rVar) {
        a aVar = rVar.f18990c;
        if (aVar != null) {
            aVar.a_();
        }
    }

    private void g() {
        int playbackState;
        TTVideoEngine tTVideoEngine = this.f18988a;
        if (tTVideoEngine != null) {
            playbackState = tTVideoEngine.getPlaybackState();
            if (playbackState == 1) {
                return;
            }
        } else {
            playbackState = 0;
        }
        final String strD = this.j.d();
        final boolean z3 = playbackState == 2;
        d.a("player_play", this.f18989b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.1
            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", z3 ? 2 : 1);
                    jSONObject.put("action_id", strD);
                    if (!z3) {
                        r.this.j.a(jSONObject);
                    }
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }

    public static /* synthetic */ void j(r rVar) {
        a aVar = rVar.f18990c;
        if (aVar != null) {
            aVar.d();
        }
    }

    public final long f() {
        if (this.f19005t <= 0) {
            return 0L;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f19005t;
        this.f19005t = 0L;
        return jElapsedRealtime;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i7) {
        this.f19008w = i7 / 100.0f;
        a aVar = this.f18990c;
        if (aVar != null) {
            aVar.a(this.k);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCompletion(final TTVideoEngine tTVideoEngine) {
        n.b(new n.a("onCompletion") { // from class: com.bytedance.sdk.shortplay.a.r.14
            @Override // java.lang.Runnable
            public final void run() {
                r.j(r.this);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i7) {
        i iVar;
        int i9 = i7 / 1000;
        if (i9 == this.k) {
            return;
        }
        this.k = i9;
        a aVar = this.f18990c;
        if (aVar != null) {
            aVar.a(i9);
        }
        boolean z3 = this.f18996i.playSingleItem;
        if (!z3 && !this.f19003r && this.k >= 10.0f && !z3) {
            this.f19003r = true;
            q.b(this.f18989b);
        }
        com.bytedance.sdk.shortplay.a.a.h hVar = this.j;
        if (hVar == null || (iVar = this.f18989b) == null) {
            return;
        }
        hVar.onProgressChange(iVar.f18878a, iVar.f18879b.index, this.k, tTVideoEngine.getDuration() / 1000);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onError(final Error error) {
        i iVar;
        int i7 = error.code;
        if ((i7 != -499897 && i7 != -499898) || (iVar = this.f18989b) == null || iVar.f18881d || iVar.f18882e) {
            n.b(new n.a("onError") { // from class: com.bytedance.sdk.shortplay.a.r.3
                @Override // java.lang.Runnable
                public final void run() {
                    r.a(r.this, error);
                }
            });
        } else {
            iVar.f18881d = true;
            f.a(iVar, new PSSDK.ActionResultListener() { // from class: com.bytedance.sdk.shortplay.a.r.2
                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onFail(PSSDK.ErrorInfo errorInfo) {
                    n.b(new n.a("onError") { // from class: com.bytedance.sdk.shortplay.a.r.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            r.a(r.this, error);
                        }
                    });
                }

                @Override // com.bytedance.sdk.shortplay.api.PSSDK.ActionResultListener
                public final void onSuccess() {
                    r.this.f18988a = null;
                    r.this.a(true);
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public final boolean onFetchedVideoInfo(VideoModel videoModel) {
        a(videoModel);
        return false;
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onFrameDraw(int i7, Map map) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onLoadStateChanged(final TTVideoEngine tTVideoEngine, final int i7) {
        n.b(new n.a("onLoadStateChanged") { // from class: com.bytedance.sdk.shortplay.a.r.8
            @Override // java.lang.Runnable
            public final void run() {
                r.a(r.this, i7);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, final int i7) {
        i iVar;
        com.bytedance.sdk.shortplay.a.c.a aVar;
        if (i7 == 1) {
            this.f19000o = true;
            this.f19005t = SystemClock.elapsedRealtime();
            if (!this.f18991d) {
                onPrepared(tTVideoEngine);
            }
            if (this.f18993f == null && (iVar = this.f18989b) != null && (aVar = iVar.f18880c) != null) {
                a(aVar.f18775a);
            }
        }
        this.f18997l = i7;
        if (this.f18990c != null) {
            n.b(new n.a("onPlayerStateChanged") { // from class: com.bytedance.sdk.shortplay.a.r.7
                @Override // java.lang.Runnable
                public final void run() {
                    r.this.f18990c.b(i7);
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepare(final TTVideoEngine tTVideoEngine) {
        this.f19001p = false;
        this.f19002q = false;
        this.f18998m = SystemClock.elapsedRealtime();
        n.b(new n.a("onPrepare") { // from class: com.bytedance.sdk.shortplay.a.r.9
            @Override // java.lang.Runnable
            public final void run() {
                r.c(r.this);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onPrepared(final TTVideoEngine tTVideoEngine) {
        n.b(new n.a("onPrepared") { // from class: com.bytedance.sdk.shortplay.a.r.10
            @Override // java.lang.Runnable
            public final void run() {
                r.a(r.this, tTVideoEngine);
            }
        });
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onRenderStart(final TTVideoEngine tTVideoEngine) {
        this.f19006u = true;
        n.b(new n.a("onRenderStart") { // from class: com.bytedance.sdk.shortplay.a.r.11
            @Override // java.lang.Runnable
            public final void run() {
                r.d(r.this);
            }
        });
        if (this.f18988a != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.f18998m;
            if (j > 0) {
                this.f18999n = jElapsedRealtime - j;
            } else {
                this.f18999n = 0L;
            }
            final String strD = this.j.d();
            d.a("player_render_start", this.f18989b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.12
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("action_id", strD);
                        jSONObject.put("start_play_cost_time", r.this.f18999n);
                        jSONObject.put("is_pre_render", r.this.f19001p);
                        jSONObject.put("is_hit_cache", r.this.f19002q);
                        r.this.j.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
            d.a("player_user_exp_time", this.f18989b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.r.13
                @Override // com.bytedance.sdk.shortplay.a.d.a
                public final JSONObject a() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("is_pre_render", r.this.f19001p);
                        jSONObject.put("is_hit_cache", r.this.f19002q);
                        long jC = r.this.j.c(r.this.f18989b);
                        jSONObject.put("duration", jElapsedRealtime - jC);
                        int i7 = 1;
                        jSONObject.put("scene", r.this.f18996i.playSingleItem ? 1 : 2);
                        if (r.this.f18989b.f18886i > r.this.f18989b.f18885h) {
                            jSONObject.put("unlock_duration", r.this.f18989b.f18886i - r.this.f18989b.f18885h);
                        }
                        r.this.f18989b.f18885h = 0L;
                        r.this.f18989b.f18886i = 0L;
                        if (r.this.f18989b.f18883f >= jC) {
                            jSONObject.put("net_duration", r.this.f18989b.f18884g - r.this.f18989b.f18883f);
                        } else if (r.this.f18989b.f18884g > jC) {
                            jSONObject.put("net_duration", r.this.f18989b.f18884g - jC);
                        }
                        r.this.f18989b.f18883f = 0L;
                        r.this.f18989b.f18884g = 0L;
                        if (r.this.f18989b.f18879b.index != r.this.f18996i.startPlayIndex) {
                            i7 = 0;
                        }
                        jSONObject.put("is_start_index", i7);
                        r.this.j.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        if (videoEngineInfos != null && videoEngineInfos.getKey().equals(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE)) {
            videoEngineInfos.getUsingMDLPlayTaskKey();
            this.f19002q = videoEngineInfos.getUsingMDLHitCacheSize() > 0;
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i7, int i9) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStatusException(int i7) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoStreamBitrateChanged(Resolution resolution, int i7) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final void onVideoURLRouteFailed(Error error, String str) {
    }

    public final void a() {
        TTVideoEngine tTVideoEngine = this.f18988a;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() == 2) {
            return;
        }
        this.f18988a.pause();
    }

    public final boolean c() {
        return this.f18988a != null && this.f18997l == 2;
    }

    public final boolean d() {
        return this.f19000o && this.f19006u;
    }

    public final void e() {
        this.f19000o = false;
        this.f19006u = false;
        TTVideoEngine tTVideoEngine = this.f18988a;
        if (tTVideoEngine != null && !tTVideoEngine.isReleased()) {
            this.f18988a.releaseAsync();
        }
        this.f19007v = 0;
    }

    public final void a(int i7) {
        TTVideoEngine tTVideoEngine = this.f18988a;
        if (tTVideoEngine == null) {
            this.f19007v = i7;
        } else {
            tTVideoEngine.seekTo(i7 * 1000, new SeekCompletionListener() { // from class: com.bytedance.sdk.shortplay.a.r.5
                @Override // com.ss.ttvideoengine.SeekCompletionListener
                public final void onCompletion(boolean z3) {
                }
            });
        }
    }

    public final void b(boolean z3) {
        TTVideoEngine tTVideoEngine = this.f18988a;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIsMute(z3);
        }
    }

    public final void a(i iVar) {
        this.f18989b = iVar;
        this.f19000o = false;
        this.f19006u = false;
        this.f18991d = false;
        this.f19004s = false;
        this.f19003r = false;
        this.f19001p = false;
        this.f19002q = false;
    }

    public final boolean b() {
        TTVideoEngine tTVideoEngine;
        return (this.f18997l != 1 || (tTVideoEngine = this.f18988a) == null || tTVideoEngine.isReleased()) ? false : true;
    }

    public static /* synthetic */ void a(r rVar, int i7) {
        a aVar;
        if (i7 == 0) {
            a aVar2 = rVar.f18990c;
            if (aVar2 != null) {
                aVar2.c();
                return;
            }
            return;
        }
        if (i7 == 1) {
            a aVar3 = rVar.f18990c;
            if (aVar3 != null) {
                aVar3.c();
                return;
            }
            return;
        }
        if (i7 != 2) {
            if (i7 == 3 && (aVar = rVar.f18990c) != null) {
                aVar.c();
                return;
            }
            return;
        }
        a aVar4 = rVar.f18990c;
        if (aVar4 != null) {
            aVar4.b_();
        }
    }

    public static /* synthetic */ void a(r rVar, TTVideoEngine tTVideoEngine) {
        IVideoModel iVideoModel;
        rVar.f18991d = true;
        if (!rVar.f19004s && (iVideoModel = tTVideoEngine.getIVideoModel()) != null) {
            rVar.a(iVideoModel);
        }
        a aVar = rVar.f18990c;
        if (aVar != null) {
            aVar.a(tTVideoEngine.getDuration());
        }
    }

    public static /* synthetic */ void a(r rVar, Error error) {
        a aVar = rVar.f18990c;
        if (aVar != null) {
            aVar.a(error);
        }
        d.a("player_error", rVar.f18989b, (ShortPlay) null, new d.a() { // from class: com.bytedance.sdk.shortplay.a.d.7
            public AnonymousClass7() {
            }

            @Override // com.bytedance.sdk.shortplay.a.d.a
            public final JSONObject a() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(Module.ResponseKey.Code, error.code);
                    jSONObject.put("internal_code", error.internalCode);
                    jSONObject.put("description", error.description);
                    jSONObject.put("domain", error.domain);
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
        e.a("play error ".concat(String.valueOf(error)));
    }

    public final void a(Resolution resolution) {
        IVideoModel iVideoModel;
        if (this.f18990c == null || (iVideoModel = this.f18993f) == null) {
            return;
        }
        this.f19004s = true;
        final PSSDK.VideoPlayInfo videoPlayInfo = new PSSDK.VideoPlayInfo(iVideoModel.getSupportResolutions(), resolution);
        n.b(new n.a("onFetchedVideoInfo") { // from class: com.bytedance.sdk.shortplay.a.r.4
            @Override // java.lang.Runnable
            public final void run() {
                r.this.f18990c.a(videoPlayInfo);
            }
        });
    }

    private void a(IVideoModel iVideoModel) {
        this.f18993f = iVideoModel;
        Resolution[] supportResolutions = iVideoModel.getSupportResolutions();
        TTVideoEngine tTVideoEngine = this.f18988a;
        Resolution currentResolution = tTVideoEngine != null ? tTVideoEngine.getCurrentResolution() : null;
        Resolution resolution = m.f18916a;
        int i7 = 0;
        if (resolution != null && resolution != currentResolution && this.f18988a != null) {
            for (Resolution resolution2 : supportResolutions) {
                Resolution resolution3 = m.f18916a;
                if (resolution2 == resolution3) {
                    this.f18988a.configResolution(resolution3);
                    currentResolution = m.f18916a;
                }
            }
        }
        Resolution resolution4 = m.f18916a;
        if (resolution4 != null && resolution4 != currentResolution && this.f18988a != null) {
            int length = supportResolutions.length;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                Resolution resolution5 = supportResolutions[i7];
                Resolution resolution6 = m.f18916a;
                if (resolution5 == resolution6) {
                    this.f18988a.configResolution(resolution6);
                    currentResolution = m.f18916a;
                    break;
                }
                i7++;
            }
        }
        a(currentResolution);
    }

    public final void a(boolean z3) {
        TTVideoEngine tTVideoEngine = this.f18988a;
        if (tTVideoEngine == null || tTVideoEngine.isReleased()) {
            a(this.f18989b);
            TTVideoEngine tTVideoEngineA = s.a(this.f18994g, this.f18989b, false);
            this.f18988a = tTVideoEngineA;
            if (tTVideoEngineA == null) {
                if (!z3) {
                    g();
                }
                onError(new Error("engineObtainFail", -1000));
                return;
            }
            this.f19001p = tTVideoEngineA.isPrepared();
            this.f18988a.setLooping(!this.f18996i.autoPlayNextEnable);
            this.f18988a.setDisplayMode(this.f18995h, this.f18996i.displayMode);
            this.f18988a.setVideoEngineCallback(this);
            this.f18988a.setVideoInfoListener(this);
            this.f18988a.setVideoEngineInfoListener(this);
            Surface surface = this.f18992e;
            if (surface != null) {
                this.f18988a.setSurface(surface);
            }
            int iB = this.j.b(this.f18989b);
            if (iB > 0) {
                com.bytedance.sdk.shortplay.a.c.a aVar = this.f18989b.f18880c;
                int i7 = (aVar == null || ((long) iB) <= aVar.f18776b) ? iB : 0;
                if (i7 > 0) {
                    this.f18988a.setStartTime(i7 * 1000);
                }
            }
        }
        if (this.f18988a != null) {
            if (!z3) {
                g();
            }
            this.f18998m = SystemClock.elapsedRealtime();
            this.f18988a.play();
        }
    }
}
