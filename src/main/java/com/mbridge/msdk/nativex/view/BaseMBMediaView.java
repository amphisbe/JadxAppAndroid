package com.mbridge.msdk.nativex.view;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.d1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.nativex.view.MediaViewPlayerView;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.out.OnMBMediaViewListenerPlus;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.signal.communication.IRewardCommunication;
import com.mbridge.msdk.videocommon.view.MyImageView;
import com.mbridge.msdk.widget.MBAdChoice;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n6.C4034b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseMBMediaView extends LinearLayout implements VideoPlayerStatusListener, IRewardCommunication {
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_1_LANDING_PAGE = 1;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_2_NORMAL_FULLSCREEN = 2;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_3_NORMAL_FULLSCREEN_ENDCARD = 3;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_4_NORMAL_FULLSCREEN_LP = 4;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_6_SMALLVIDEO = 6;
    public static final String TAG = "BaseMBMediaView";
    public static final int WHAT_VIEW_FULL_SCREEN = 2;
    public static final int WHAT_VIEW_SMALL_SCREEN = 1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static int f26749n0 = 2;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static int f26750o0 = 1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private WindVaneWebViewForNV f26751A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private MyImageView f26752B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private ProgressBar f26753C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private View f26754D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private BaseView f26755E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private RelativeLayout f26756F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private RelativeLayout f26757G;
    private TextView H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private ProgressBar f26758I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private RelativeLayout f26759J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f26760K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Handler f26761L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private CampaignEx f26762M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f26763N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f26764O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private double f26765P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private double f26766Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f26767R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f26768S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private w f26769T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private SensorManager f26770U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Sensor f26771V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.download.a f26772W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f26773a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private s f26774a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26775b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private OnMBMediaViewListener f26776b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26777c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private OnMBMediaViewListenerPlus f26778c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26779d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f26780d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26781e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f26782e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26783f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f26784f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f26785g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private RelativeLayout f26786g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26787h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f26788h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f26789i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f26790i0;
    private volatile boolean j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f26791j0;
    private boolean k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Context f26792k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26793l;
    private boolean l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<String> f26794m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Runnable f26795m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<String> f26796n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f26797o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f26798p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AbstractC4530b f26799q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private C4529a f26800r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private w7.b f26801s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f26802t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f26803u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MediaViewPlayerView f26804v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RelativeLayout f26805w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RelativeLayout f26806x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private RelativeLayout f26807y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private WindVaneWebViewForNV f26808z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMBMediaView.this.l();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMBMediaView.this.g();
        }
    }

    public class c extends com.mbridge.msdk.widget.a {
        public c() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            try {
                BaseMBMediaView.this.a(view.getContext());
                if (BaseMBMediaView.this.f26801s != null) {
                    try {
                        BaseMBMediaView.this.f26801s.a();
                        p0.a("omsdk", "bmnv adUserInteraction click");
                    } catch (Exception e2) {
                        p0.b("omsdk", e2.getMessage());
                    }
                }
            } catch (Exception e10) {
                p0.b(BaseMBMediaView.TAG, e10.getMessage());
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseMBMediaView.this.f26798p = true;
            if (BaseMBMediaView.this.f26787h) {
                TextView unused = BaseMBMediaView.this.H;
            }
        }
    }

    public class e extends com.mbridge.msdk.nativex.listener.b {
        public e() {
        }

        @Override // com.mbridge.msdk.nativex.listener.b
        public void a() {
            BaseMBMediaView.this.exitFullScreen();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(BaseMBMediaView.this.f26755E, BaseMBMediaView.this.f26789i);
                if (BaseMBMediaView.this.f26790i0 == 0) {
                    BaseMBMediaView.this.O();
                } else {
                    BaseMBMediaView.this.P();
                }
                BaseMBMediaView.this.u();
                BaseMBMediaView.this.o();
                BaseMBMediaView.this.x();
                if (BaseMBMediaView.this.f26751A != null) {
                    BaseMBMediaView.this.f26751A.orientation(BaseMBMediaView.this.f26789i);
                }
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!BaseMBMediaView.this.f26787h) {
                    BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                    if (baseMBMediaView.a((View) baseMBMediaView)) {
                        BaseMBMediaView.this.a0();
                    } else {
                        BaseMBMediaView.this.A();
                    }
                }
                BaseMBMediaView.this.f26761L.postDelayed(this, 300L);
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }
    }

    public static /* synthetic */ class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26817a;

        static {
            int[] iArr = new int[BaseView.a.values().length];
            f26817a = iArr;
            try {
                iArr[BaseView.a.FULL_MIDDLE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26817a[BaseView.a.FULL_TOP_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public class j extends Handler {
        public j() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            if (message != null) {
                try {
                    int i7 = message.what;
                    if (i7 == 1) {
                        BaseMBMediaView.this.S();
                    } else if (i7 == 3 && (obj = message.obj) != null && (obj instanceof View)) {
                        if (BaseMBMediaView.this.a((View) obj)) {
                            BaseMBMediaView.this.E();
                        }
                    }
                } catch (Exception e2) {
                    p0.b(BaseMBMediaView.TAG, e2.getMessage());
                }
            }
        }
    }

    public class k extends com.mbridge.msdk.widget.a {
        public k() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            try {
                if (!BaseMBMediaView.this.f26787h) {
                    BaseMBMediaView.this.L();
                }
                BaseMBMediaView.this.f26804v.showSoundIndicator(true);
                BaseMBMediaView.this.f26804v.showProgressView(true);
                if (BaseMBMediaView.this.f26779d && !BaseMBMediaView.this.f26787h && (BaseMBMediaView.this.f26754D == null || BaseMBMediaView.this.f26754D.getParent() == null)) {
                    if (!BaseMBMediaView.this.f26804v.halfLoadingViewisVisible() && BaseMBMediaView.this.f26804v.isPlaying()) {
                        BaseMBMediaView.this.a();
                        return;
                    }
                    p0.c(BaseMBMediaView.TAG, "is loading or no playing return;");
                    return;
                }
                if (BaseMBMediaView.this.f26787h) {
                    p0.c(BaseMBMediaView.TAG, "fullScreenShowUI");
                    BaseMBMediaView.this.l();
                    return;
                }
                if (BaseMBMediaView.this.f26792k0 != null) {
                    BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                    baseMBMediaView.a(baseMBMediaView.f26792k0);
                } else {
                    BaseMBMediaView.this.a(view.getContext());
                }
                if (BaseMBMediaView.this.f26801s != null) {
                    try {
                        BaseMBMediaView.this.f26801s.a();
                        p0.a("omsdk", "mnv adUserInteraction click");
                    } catch (Exception e2) {
                        p0.b("omsdk", e2.getMessage());
                    }
                }
            } catch (Throwable th) {
                p0.b(BaseMBMediaView.TAG, th.getMessage(), th);
            }
        }
    }

    public class l implements com.mbridge.msdk.foundation.same.image.c {

        public class a extends com.mbridge.msdk.widget.a {
            public a() {
            }

            @Override // com.mbridge.msdk.widget.a
            public void a(View view) {
                if (BaseMBMediaView.this.f26792k0 == null) {
                    BaseMBMediaView.this.a(view.getContext());
                } else {
                    BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                    baseMBMediaView.a(baseMBMediaView.f26792k0);
                }
            }
        }

        public l() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (BaseMBMediaView.this.f26752B == null || BaseMBMediaView.this.f26774a0 != s.BIG_IMAGE) {
                return;
            }
            if (bitmap != null) {
                BaseMBMediaView.this.f26767R = bitmap.getWidth();
                BaseMBMediaView.this.f26768S = bitmap.getHeight();
                BaseMBMediaView.this.f26752B.setImageUrl(str);
                BaseMBMediaView.this.f26752B.setImageBitmap(bitmap);
            }
            a1.a(BaseMBMediaView.this.f26752B, BaseMBMediaView.this.f26762M.getLocalRequestId(), BaseMBMediaView.this.f26762M.getLocalAllowTrackClick());
            BaseMBMediaView.this.f26752B.setOnClickListener(new a());
        }
    }

    public class m extends com.mbridge.msdk.widget.a {
        public m() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (BaseMBMediaView.this.f26792k0 != null) {
                BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                baseMBMediaView.a(baseMBMediaView.f26792k0);
            } else {
                BaseMBMediaView.this.a(view.getContext());
            }
            p0.c(BaseMBMediaView.TAG, "CLICK WEBVIEW LAYOUT ");
        }
    }

    public class n implements NativeListener.NativeTrackingListener {
        public n() {
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDismissLoading(Campaign campaign) {
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadFinish(Campaign campaign) {
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadProgress(int i7) {
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onDownloadStart(Campaign campaign) {
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            try {
                BaseMBMediaView.this.n();
                BaseMBMediaView.this.m();
                BaseMBMediaView.this.a(campaign, str);
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public boolean onInterceptDefaultLoadingDialog() {
            return true;
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            try {
                BaseMBMediaView.this.n();
                BaseMBMediaView.this.m();
                BaseMBMediaView.this.b(campaign, str);
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.out.NativeListener.NativeTrackingListener
        public void onShowLoading(Campaign campaign) {
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            try {
                BaseMBMediaView.this.Y();
                BaseMBMediaView.this.W();
                BaseMBMediaView.this.c(campaign, str);
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }
    }

    public class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26824a;

        public o(String str) {
            this.f26824a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BaseMBMediaView.this.I();
                BaseMBMediaView.this.c(this.f26824a);
                u0.a(BaseMBMediaView.this.f26762M.getCampaignUnitId(), BaseMBMediaView.this.f26762M, com.mbridge.msdk.foundation.same.a.f25496x);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b(BaseMBMediaView.TAG, e2.getMessage());
                }
            }
        }
    }

    public class p extends MediaViewPlayerView.h {
        public p(MediaViewPlayerView mediaViewPlayerView) {
            super(mediaViewPlayerView);
        }

        @Override // com.mbridge.msdk.nativex.view.MediaViewPlayerView.h
        public void a() {
            int nvT2 = BaseMBMediaView.this.f26762M.getNvT2();
            if (!BaseMBMediaView.this.f26787h || (nvT2 != 3 && nvT2 != 4)) {
                super.a();
                return;
            }
            WindVaneWebViewForNV endCardWebview = BaseMBMediaView.this.getEndCardWebview();
            if (endCardWebview == null) {
                super.a();
                return;
            }
            View viewQ = BaseMBMediaView.this.q();
            if (viewQ == null) {
                super.a();
                return;
            }
            if (nvT2 == 3 && BaseMBMediaView.this.f26782e0) {
                com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(viewQ, BaseMBMediaView.this.f26755E);
                com.mbridge.msdk.mbnative.report.a.a(BaseMBMediaView.this.getContext(), BaseMBMediaView.this.f26762M, BaseMBMediaView.this.f26762M.getCampaignUnitId());
            } else {
                if (nvT2 != 4) {
                    super.a();
                    return;
                }
                com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(viewQ, BaseMBMediaView.this.f26755E);
                String clickURL = BaseMBMediaView.this.f26762M.getClickURL();
                if (!TextUtils.isEmpty(clickURL)) {
                    com.mbridge.msdk.click.a.a(BaseMBMediaView.this.getContext(), BaseMBMediaView.this.f26762M, BaseMBMediaView.this.getUnitId(), BaseMBMediaView.this.getAddNVT2ToNoticeURL(), true, false, com.mbridge.msdk.click.retry.a.f24563o);
                    BaseMBMediaView.this.f26751A.loadUrl(clickURL);
                }
            }
            endCardWebview.webViewShow(BaseMBMediaView.this.f26762M, BaseMBMediaView.this.getUnitId());
            endCardWebview.orientation(BaseMBMediaView.this.f26789i);
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseMBMediaView.this.exitFullScreen();
        }
    }

    public class r implements View.OnKeyListener {
        public r() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i7, KeyEvent keyEvent) {
            try {
                if (keyEvent.getKeyCode() != 4) {
                    return false;
                }
                BaseMBMediaView.this.g();
                return true;
            } catch (Throwable th) {
                p0.b(BaseMBMediaView.TAG, th.getMessage());
                return false;
            }
        }
    }

    public enum s {
        BIG_IMAGE,
        VIDEO,
        GIF
    }

    public static final class t implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<BaseMBMediaView> f26833a;

        public t(BaseMBMediaView baseMBMediaView) {
            this.f26833a = new WeakReference<>(baseMBMediaView);
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseMBMediaView baseMBMediaView = this.f26833a.get();
            if (baseMBMediaView != null) {
                try {
                    if (baseMBMediaView.f26774a0 == null || baseMBMediaView.f26774a0 != s.BIG_IMAGE) {
                        return;
                    }
                    baseMBMediaView.U();
                    baseMBMediaView.f26774a0 = s.VIDEO;
                    baseMBMediaView.changeNoticeURL();
                } catch (Throwable th) {
                    p0.b(BaseMBMediaView.TAG, th.getMessage(), th);
                }
            }
        }
    }

    public static final class v implements com.mbridge.msdk.mbsignalcommon.base.a {
        private v() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.base.a
        public boolean a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (t0.a.b(str)) {
                        t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, (NativeListener.NativeTrackingListener) null);
                        return true;
                    }
                    if (URLUtil.isNetworkUrl(str)) {
                        return false;
                    }
                    t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, (BaseTrackingListener) null);
                    return true;
                }
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
            return false;
        }

        public /* synthetic */ v(j jVar) {
            this();
        }
    }

    public class w implements SensorEventListener {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(BaseMBMediaView.this.f26755E, BaseMBMediaView.this.f26789i);
                    BaseMBMediaView.this.O();
                    BaseMBMediaView.this.u();
                    BaseMBMediaView.this.o();
                    BaseMBMediaView.this.x();
                    if (BaseMBMediaView.this.f26751A != null) {
                        BaseMBMediaView.this.f26751A.orientation(BaseMBMediaView.this.f26789i);
                    }
                } catch (Exception e2) {
                    p0.b(BaseMBMediaView.TAG, e2.getMessage());
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(BaseMBMediaView.this.f26755E, BaseMBMediaView.this.f26789i);
                    BaseMBMediaView.this.P();
                    BaseMBMediaView.this.u();
                    BaseMBMediaView.this.o();
                    BaseMBMediaView.this.x();
                    if (BaseMBMediaView.this.f26751A != null) {
                        BaseMBMediaView.this.f26751A.orientation(BaseMBMediaView.this.f26789i);
                    }
                } catch (Exception e2) {
                    p0.b(BaseMBMediaView.TAG, e2.getMessage());
                }
            }
        }

        private w() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            int iRound;
            if (BaseMBMediaView.this.f26791j0) {
                return;
            }
            try {
                float[] fArr = sensorEvent.values;
                float f5 = -fArr[0];
                float f10 = -fArr[1];
                float f11 = -fArr[2];
                if (((f10 * f10) + (f5 * f5)) * 4.0f >= f11 * f11) {
                    iRound = 90 - Math.round(((float) Math.atan2(-f10, f5)) * 57.29578f);
                    while (iRound >= 360) {
                        iRound -= 360;
                    }
                    while (iRound < 0) {
                        iRound += 360;
                    }
                } else {
                    iRound = -1;
                }
                float allScreenWidth = BaseMBMediaView.this.getAllScreenWidth();
                int iH = u0.h(BaseMBMediaView.this.getContext());
                if ((iRound > 45 && iRound < 135) || (iRound > 225 && iRound < 315)) {
                    if (allScreenWidth < iH || BaseMBMediaView.this.j) {
                        return;
                    }
                    BaseMBMediaView.this.f26789i = true;
                    BaseMBMediaView.this.j = true;
                    BaseMBMediaView.this.f26761L.postDelayed(new a(), 200L);
                    return;
                }
                if (((iRound <= 135 || iRound >= 225) && ((iRound <= 315 || iRound >= 360) && ((iRound < 0 || iRound > 45) && iRound != -1))) || allScreenWidth > iH || !BaseMBMediaView.this.j) {
                    return;
                }
                BaseMBMediaView.this.f26789i = false;
                BaseMBMediaView.this.j = false;
                BaseMBMediaView.this.f26761L.postDelayed(new b(), 200L);
            } catch (Throwable th) {
                p0.b(BaseMBMediaView.TAG, th.getMessage(), th);
            }
        }

        public /* synthetic */ w(BaseMBMediaView baseMBMediaView, j jVar) {
            this();
        }
    }

    public static final class x implements com.mbridge.msdk.videocommon.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<BaseMBMediaView> f26838a;

        public x(BaseMBMediaView baseMBMediaView) {
            this.f26838a = new WeakReference<>(baseMBMediaView);
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str, String str2) {
        }

        @Override // com.mbridge.msdk.videocommon.listener.a
        public void a(String str) {
            BaseMBMediaView baseMBMediaView = this.f26838a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.f26761L.post(new t(baseMBMediaView));
            }
        }
    }

    public static final class y extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<BaseMBMediaView> f26839a;

        public y(BaseMBMediaView baseMBMediaView) {
            this.f26839a = new WeakReference<>(baseMBMediaView);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                BaseMBMediaView baseMBMediaView = this.f26839a.get();
                if (baseMBMediaView == null || baseMBMediaView.f26774a0 == null || baseMBMediaView.f26774a0 != s.BIG_IMAGE) {
                    return;
                }
                baseMBMediaView.R();
                baseMBMediaView.f26774a0 = s.GIF;
                baseMBMediaView.changeNoticeURL();
            } catch (Exception e2) {
                p0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            p0.b(BaseMBMediaView.TAG, "WebView called onRenderProcessGone");
            if (webView != null) {
                try {
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    if (webView instanceof WindVaneWebView) {
                        ((WindVaneWebView) webView).release();
                    } else {
                        webView.destroy();
                    }
                } catch (Throwable th) {
                    p0.b(BaseMBMediaView.TAG, th.getMessage());
                }
            }
            return true;
        }
    }

    public BaseMBMediaView(Context context) {
        super(context);
        this.f26773a = true;
        this.f26775b = true;
        this.f26777c = true;
        this.f26779d = true;
        this.f26781e = true;
        this.f26783f = false;
        this.f26785g = true;
        this.f26787h = false;
        this.f26789i = false;
        this.j = false;
        this.k = true;
        this.f26793l = true;
        this.f26794m = new ArrayList<>();
        this.f26796n = new ArrayList<>();
        this.f26797o = false;
        this.f26798p = false;
        this.f26799q = null;
        this.f26800r = null;
        this.f26801s = null;
        this.f26802t = 0;
        this.f26803u = false;
        this.f26772W = null;
        this.f26774a0 = null;
        this.f26782e0 = false;
        this.f26784f0 = false;
        this.f26791j0 = false;
        this.l0 = false;
        this.f26795m0 = new h();
        b(context);
    }

    private void T() {
        try {
            if (this.f26804v == null) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("adtp", 42);
            if (TextUtils.isEmpty(this.f26762M.getBidToken())) {
                eVar.a(CampaignEx.JSON_KEY_HB, 0);
            } else {
                eVar.a(CampaignEx.JSON_KEY_HB, 1);
            }
            a1.a(this.f26804v, this.f26762M.getLocalRequestId(), this.f26762M.getLocalAllowTrackClick());
            this.f26804v.setOnClickListener(new k());
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        v();
        Z();
    }

    private void V() {
        try {
            u0.a((ImageView) this.f26752B);
            this.f26752B.setVisibility(0);
            this.f26805w.setVisibility(8);
            this.f26807y.setVisibility(8);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        try {
            ProgressBar progressBar = this.f26758I;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void X() {
        try {
            this.f26805w.setVisibility(8);
            this.f26752B.setVisibility(8);
            this.f26807y.setVisibility(0);
            this.f26808z.setVisibility(0);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        try {
            ProgressBar progressBar = this.f26753C;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void Z() {
        try {
            this.f26805w.setVisibility(0);
            this.f26752B.setVisibility(8);
            this.f26807y.setVisibility(8);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView == null || !mediaViewPlayerView.hasPrepare() || this.f26804v.isPlaying() || this.f26804v.isComplete() || !this.f26804v.hasPrepare()) {
                return;
            }
            this.f26804v.startOrPlayVideo();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void b0() {
        w wVar;
        try {
            SensorManager sensorManager = this.f26770U;
            if (sensorManager == null || (wVar = this.f26769T) == null) {
                return;
            }
            sensorManager.unregisterListener(wVar);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void c0() {
        com.mbridge.msdk.videocommon.download.a aVar = this.f26772W;
        if (aVar != null) {
            aVar.b((com.mbridge.msdk.videocommon.listener.a) null);
        }
    }

    private float getAllScreenHeight() {
        try {
            float fH = u0.h(getContext());
            return !this.f26789i ? fH + u0.c(getContext()) : fH;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAllScreenWidth() {
        try {
            float fI = u0.i(getContext());
            return this.f26789i ? fI + u0.c(getContext()) : fI;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
            return 0.0f;
        }
    }

    private int getCDRate() {
        if (getUnitSetting() != null) {
            return getUnitSetting().i();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WindVaneWebViewForNV getEndCardWebview() {
        try {
            WindVaneWebViewForNV windVaneWebViewForNV = this.f26751A;
            if (windVaneWebViewForNV != null && this.f26784f0) {
                return windVaneWebViewForNV;
            }
            if (this.f26784f0) {
                return null;
            }
            b(true);
            return null;
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private String getPlayUrl() {
        try {
            if (this.f26762M == null) {
                return null;
            }
            com.mbridge.msdk.videocommon.download.a aVar = this.f26772W;
            if (aVar != null && aVar.j() == 5) {
                String strK = this.f26772W.k();
                if (new File(strK).exists()) {
                    if (!this.f26772W.q()) {
                        if (this.f26772W.e() == u0.a(new File(strK))) {
                        }
                    }
                    return strK;
                }
            }
            String videoUrlEncode = this.f26762M.getVideoUrlEncode();
            if (z0.b(videoUrlEncode)) {
                return videoUrlEncode;
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
        return null;
    }

    private int getReadyRate() {
        if (getUnitSetting() != null) {
            return getUnitSetting().C();
        }
        return 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUnitId() {
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null || !z0.b(campaignEx.getCampaignUnitId())) {
                return null;
            }
            return this.f26762M.getCampaignUnitId();
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private com.mbridge.msdk.setting.l getUnitSetting() {
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx != null && !z0.a(campaignEx.getCampaignUnitId())) {
                String campaignUnitId = this.f26762M.getCampaignUnitId();
                String strB = com.mbridge.msdk.foundation.controller.c.m().b();
                if (!z0.a(campaignUnitId) && !z0.a(strB)) {
                    com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e(strB, campaignUnitId);
                    return lVarE != null ? lVarE : com.mbridge.msdk.setting.l.i(campaignUnitId);
                }
                return com.mbridge.msdk.setting.l.i(campaignUnitId);
            }
            return null;
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private void setIsFrontDesk(boolean z3) {
        MediaViewPlayerView mediaViewPlayerView = this.f26804v;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.setIsFrontDesk(z3);
        }
    }

    private void setPlayViewParamsDefault(View view) {
        if (view == null) {
            return;
        }
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = -1;
            if (this.f26789i) {
                layoutParams.height = -1;
            } else {
                layoutParams.height = (((int) getAllScreenWidth()) * 9) / 16;
                layoutParams.addRule(13);
            }
            view.setLayoutParams(layoutParams);
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void cai(Object obj, String str) {
        p0.a(TAG, "cai:" + str);
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                String strOptString = new JSONObject(str).optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
                if (TextUtils.isEmpty(strOptString)) {
                    com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "packageName is empty");
                }
                int i7 = u0.c(com.mbridge.msdk.foundation.controller.c.m().d(), strOptString) ? 1 : 2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Module.ResponseKey.Code, com.mbridge.msdk.mbsignalcommon.communication.d.f26665b);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i7);
                    jSONObject.put("data", jSONObject2);
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, e2.getMessage());
                    p0.a(TAG, e2.getMessage());
                }
            } catch (JSONException e10) {
                com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "exception: " + e10.getLocalizedMessage());
                p0.b(TAG, "cai", e10);
            }
        } catch (Throwable th) {
            com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "exception: " + th.getLocalizedMessage());
            p0.b(TAG, "cai", th);
        }
    }

    public boolean canShowVideo() {
        return a(false) == s.VIDEO;
    }

    public void changeNoticeURL() {
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (noticeUrl.contains("is_video")) {
                s sVar = this.f26774a0;
                if (sVar == s.VIDEO) {
                    if (noticeUrl.contains("is_video=2")) {
                        noticeUrl = noticeUrl.replace("is_video=2", "is_video=1");
                    }
                } else if (sVar == s.BIG_IMAGE && noticeUrl.contains("is_video=1")) {
                    noticeUrl = noticeUrl.replace("is_video=1", "is_video=2");
                }
            } else {
                s sVar2 = this.f26774a0;
                String str = sVar2 == s.VIDEO ? "1" : sVar2 == s.BIG_IMAGE ? "2" : "";
                StringBuilder sb2 = new StringBuilder(noticeUrl);
                if (noticeUrl.contains("?")) {
                    sb2.append("&is_video=");
                    sb2.append(str);
                } else {
                    sb2.append("?is_video=");
                    sb2.append(str);
                }
                noticeUrl = sb2.toString();
            }
            this.f26762M.setNoticeUrl(noticeUrl);
        }
    }

    public void destory() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.release();
            }
            c0();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    public void exitFullScreen() {
        try {
            g();
            if (this.f26775b) {
                this.f26804v.onClickPlayButton();
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    public String getAddNVT2ToNoticeURL() {
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null) {
            return null;
        }
        String noticeUrl = campaignEx.getNoticeUrl();
        if (TextUtils.isEmpty(noticeUrl) || noticeUrl.contains(CampaignEx.JSON_KEY_NV_T2)) {
            return noticeUrl;
        }
        return noticeUrl + "&nv_t2=" + this.f26762M.getNvT2();
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void getEndScreenInfo(Object obj, String str) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f26762M);
            String strA = a(arrayList, getUnitId(), "MAL_16.9.91,3.0.1");
            String strEncodeToString = !TextUtils.isEmpty(strA) ? Base64.encodeToString(strA.getBytes(), 2) : "";
            p0.b(TAG, "getEndScreenInfo-mCampaign.name:" + this.f26762M.getAppName());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, strEncodeToString);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.mbridge.msdk.nativex.view.mbfullview.BaseView getFullScreenViewByStyle(android.content.Context r3, com.mbridge.msdk.nativex.view.mbfullview.BaseView.a r4) {
        /*
            r2 = this;
            int[] r0 = com.mbridge.msdk.nativex.view.BaseMBMediaView.i.f26817a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L17
            r1 = 2
            if (r0 == r1) goto L10
            r3 = 0
            goto L1d
        L10:
            com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView r0 = new com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView
            r0.<init>(r3)
        L15:
            r3 = r0
            goto L1d
        L17:
            com.mbridge.msdk.nativex.view.mbfullview.MBridgeFullView r0 = new com.mbridge.msdk.nativex.view.mbfullview.MBridgeFullView
            r0.<init>(r3)
            goto L15
        L1d:
            if (r3 == 0) goto L22
            r3.setStytle(r4)
        L22:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.BaseMBMediaView.getFullScreenViewByStyle(android.content.Context, com.mbridge.msdk.nativex.view.mbfullview.BaseView$a):com.mbridge.msdk.nativex.view.mbfullview.BaseView");
    }

    public float getMediaContentAspectRatio() {
        float f5 = 0.0f;
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx != null) {
                String videoResolution = !TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) ? this.f26762M.getVideoResolution() : this.f26762M.getImageSize();
                if (!TextUtils.isEmpty(videoResolution)) {
                    if (videoResolution.split(TextureRenderKeys.KEY_IS_X).length == 2) {
                        f5 = Integer.parseInt(r3[0]) / Integer.parseInt(r3[1]);
                    }
                }
                p0.b(TAG, "resource ratio is : " + f5);
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
        return f5;
    }

    public BaseView.a handleViewStyleResult(Context context) {
        int nvT2 = this.f26762M.getNvT2();
        if (nvT2 == 1) {
            a(context);
        } else {
            if (nvT2 == 2 || nvT2 == 3 || nvT2 == 4) {
                return BaseView.a.FULL_MIDDLE_VIEW;
            }
            if (nvT2 == 6) {
                return BaseView.a.FULL_TOP_VIEW;
            }
        }
        return null;
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void handlerPlayableException(Object obj, String str) {
    }

    public void hideEndCardWebViewCloseBtn() {
        ImageView imageView = this.f26788h0;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        this.f26788h0.setVisibility(8);
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void install(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        try {
            Context context = this.f26792k0;
            if (context != null) {
                a(context);
            } else {
                if (!(obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) || (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f26708b) == null) {
                    return;
                }
                a(windVaneWebView.getContext());
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    public boolean ismCurIsFullScreen() {
        return this.f26787h;
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void notifyCloseBtn(Object obj, String str) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.f26777c) {
                B();
            }
            this.f26785g = isHardwareAccelerated();
            this.f26790i0 = getOrientation();
            N();
            this.f26761L.postDelayed(this.f26795m0, 300L);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingEnd() {
        p0.c("omsdk", "base media end");
        w7.b bVar = this.f26801s;
        if (bVar != null) {
            v7.i iVar = bVar.f38561a;
            android.support.v4.media.session.a.c(iVar);
            iVar.f38338e.a("bufferFinish", null);
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingStart(String str) {
        p0.c("omsdk", "base media start");
        w7.b bVar = this.f26801s;
        if (bVar != null) {
            v7.i iVar = bVar.f38561a;
            android.support.v4.media.session.a.c(iVar);
            iVar.f38338e.a("bufferStart", null);
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onBufferingTimeOut(String str) {
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f26791j0) {
            int i7 = this.f26790i0;
            int i9 = configuration.orientation;
            if (i7 == i9) {
                return;
            }
            this.f26790i0 = i9;
            this.f26789i = i9 == 0;
            this.j = this.f26790i0 == 0;
            this.f26761L.postDelayed(new g(), 200L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.f26799q != null) {
                MediaViewPlayerView mediaViewPlayerView = this.f26804v;
                if (mediaViewPlayerView != null) {
                    mediaViewPlayerView.unregisterView();
                }
                this.f26799q.c();
                this.f26799q = null;
            }
            if (this.f26801s != null) {
                this.f26801s = null;
            }
            if (this.f26800r != null) {
                this.f26800r = null;
            }
            this.f26761L.removeCallbacks(this.f26795m0);
            C();
            b0();
            c0();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        try {
            this.f26763N = getHeight();
            int width = getWidth();
            this.f26764O = width;
            if (width == 0) {
                this.f26764O = getMeasuredWidth();
            }
            if (this.f26763N == 0) {
                this.f26763N = getMeasuredHeight();
            }
            if (this.f26764O == 0 && this.f26763N == 0) {
                this.f26764O = (int) getAllScreenWidth();
            }
            s sVar = this.f26774a0;
            if (sVar != s.VIDEO || this.f26787h) {
                if (sVar == s.BIG_IMAGE && !this.f26787h) {
                    o();
                    return;
                } else {
                    if (sVar != s.GIF || this.f26787h) {
                        return;
                    }
                    x();
                    return;
                }
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (this.f26763N == 0 || ((layoutParams != null && layoutParams.height == -2) || (layoutParams != null && layoutParams.height == -1))) {
                this.f26763N = (int) ((((double) this.f26764O) * this.f26766Q) / this.f26765P);
            }
            u();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayCompleted() {
        w7.b bVar = this.f26801s;
        if (bVar != null) {
            v7.i iVar = bVar.f38561a;
            android.support.v4.media.session.a.c(iVar);
            iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null);
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayError(String str) {
        try {
            p0.c("error", str);
            o oVar = new o(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(oVar);
            } else {
                oVar.run();
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgress(int i7, int i9) {
        int i10;
        String str;
        b(i7);
        a(i7, i9);
        w7.b bVar = this.f26801s;
        if (bVar != null) {
            int i11 = (i7 * 100) / i9;
            int i12 = ((i7 + 1) * 100) / i9;
            v7.i iVar = bVar.f38561a;
            if (i11 <= 25 && 25 < i12) {
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a("firstQuartile", null);
            } else if (i11 <= 50 && 50 < i12) {
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, null);
            } else if (i11 <= 75 && 75 < i12) {
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a("thirdQuartile", null);
            }
        }
        if (getReadyRate() == 100 || this.l0) {
            return;
        }
        int cDRate = getCDRate();
        int readyRate = getReadyRate();
        if (readyRate == 0) {
            return;
        }
        if (cDRate > readyRate) {
            cDRate = readyRate / 2;
        }
        if (cDRate < 0 || i7 < (i10 = (i9 * cDRate) / 100)) {
            return;
        }
        if (this.f26762M.getAdType() == 94 || this.f26762M.getAdType() == 287) {
            str = this.f26762M.getRequestId() + this.f26762M.getId() + this.f26762M.getVideoUrlEncode();
        } else {
            str = this.f26762M.getId() + this.f26762M.getVideoUrlEncode() + this.f26762M.getBidToken();
        }
        com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(getUnitId(), str);
        if (aVarA != null) {
            aVarA.v();
            this.l0 = true;
            p0.b(TAG, "CDRate is : " + i10 + " and start download !");
        }
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayProgressMS(int i7, int i9) {
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlaySetDataSourceError(String str) {
        p0.c("errorstr", str);
    }

    @Override // com.mbridge.msdk.playercommon.VideoPlayerStatusListener
    public void onPlayStarted(int i7) {
        w7.b bVar = this.f26801s;
        if (bVar != null) {
            try {
                bVar.d(i7, this.f26783f ? 1.0f : 0.0f);
            } catch (IllegalArgumentException e2) {
                p0.a("omsdk", e2.getMessage());
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        try {
            this.f26781e = z3;
            if (this.f26774a0 == s.VIDEO) {
                setIsFrontDesk(z3);
            }
            r();
            requestLayout();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        p0.b(TAG, "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "params is null");
            return;
        }
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (contextD == null) {
            try {
                if ((obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f26708b) != null) {
                    contextD = windVaneWebView.getContext();
                }
            } catch (Exception e2) {
                p0.b(TAG, e2.getMessage());
            }
        }
        if (contextD == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt == 1) {
                com.mbridge.msdk.click.c.c(contextD, strOptString);
            } else if (iOptInt == 2) {
                com.mbridge.msdk.click.c.e(contextD, strOptString);
            }
        } catch (JSONException e10) {
            p0.b(TAG, e10.getMessage());
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    public void setAllowLoopPlay(boolean z3) {
        this.f26775b = z3;
    }

    public void setAllowScreenChange(boolean z3) {
        this.f26777c = z3;
    }

    public void setAllowVideoRefresh(boolean z3) {
        this.f26773a = z3;
    }

    public void setFollowActivityOrientation(boolean z3) {
        this.f26791j0 = z3;
    }

    public void setFullScreenViewBackgroundColor(int i7) {
        this.f26802t = i7;
    }

    public void setIsAllowFullScreen(boolean z3) {
        this.f26779d = z3;
    }

    public void setNativeAd(Campaign campaign) {
        String str;
        if (campaign == null) {
            return;
        }
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null || campaignEx != campaign) {
                M();
                p();
                CampaignEx campaignEx2 = (CampaignEx) campaign;
                this.f26762M = campaignEx2;
                if (campaignEx2.getMediaViewHolder() == null) {
                    CampaignEx.b bVar = new CampaignEx.b();
                    bVar.f25254a = this.f26762M.getAdvImpList();
                    this.f26762M.setMediaViewHolder(bVar);
                }
                if (this.f26762M.getAdType() == 94 || this.f26762M.getAdType() == 287) {
                    str = this.f26762M.getRequestId() + this.f26762M.getId() + this.f26762M.getVideoUrlEncode();
                } else {
                    str = this.f26762M.getId() + this.f26762M.getVideoUrlEncode() + this.f26762M.getBidToken();
                }
                this.f26772W = com.mbridge.msdk.videocommon.download.b.getInstance().a(getUnitId(), str);
                if (this.f26797o) {
                    if (this.f26799q != null) {
                        MediaViewPlayerView mediaViewPlayerView = this.f26804v;
                        if (mediaViewPlayerView != null) {
                            mediaViewPlayerView.unregisterView();
                        }
                        this.f26799q.c();
                        this.f26799q = null;
                    }
                    if (this.f26801s != null) {
                        this.f26801s = null;
                    }
                    if (this.f26800r != null) {
                        this.f26800r = null;
                    }
                }
                CampaignEx campaignEx3 = this.f26762M;
                if (campaignEx3 != null && campaignEx3.isActiveOm()) {
                    this.f26799q = com.mbridge.msdk.omsdk.b.a(getContext(), TextUtils.isEmpty(this.f26762M.getVideoUrlEncode()), this.f26762M.getOmid(), this.f26762M.getRequestId(), this.f26762M.getId(), getUnitId(), "", this.f26762M.getRequestIdNotice());
                }
                if (this.f26797o) {
                    N();
                }
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    public void setOnMediaViewListener(OnMBMediaViewListener onMBMediaViewListener) {
        this.f26776b0 = onMBMediaViewListener;
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void setOrientation(Object obj, String str) {
    }

    public void setProgressVisibility(boolean z3) {
        this.k = z3;
        MediaViewPlayerView mediaViewPlayerView = this.f26804v;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.showProgressView(z3);
        }
    }

    public void setSoundIndicatorVisibility(boolean z3) {
        this.f26793l = z3;
        MediaViewPlayerView mediaViewPlayerView = this.f26804v;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.showSoundIndicator(z3);
        }
    }

    public void setVideoSoundOnOff(boolean z3) {
        this.f26783f = z3;
        MediaViewPlayerView mediaViewPlayerView = this.f26804v;
        if (mediaViewPlayerView != null) {
            if (z3) {
                mediaViewPlayerView.openSound();
            } else {
                mediaViewPlayerView.closeSound();
            }
        }
    }

    public void showEndCardWebViewCloseBtn() {
        ImageView imageView = this.f26788h0;
        if (imageView == null || imageView.getVisibility() == 0) {
            return;
        }
        this.f26788h0.setVisibility(0);
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    new JSONObject(str).optInt("state", 1);
                } catch (Exception e2) {
                    p0.b(TAG, e2.getMessage());
                }
            }
            p0.b(TAG, "SHOW CLOSE BTN ");
            showEndCardWebViewCloseBtn();
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, a(0));
        } catch (Exception e10) {
            p0.b(TAG, e10.getMessage());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(obj, a(1));
        }
    }

    @Override // com.mbridge.msdk.video.signal.communication.BaseIRewardCommunication
    public void triggerCloseBtn(Object obj, String str) {
        try {
            exitFullScreen();
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, a(0));
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(obj, a(1));
        }
    }

    public void updateViewManger(boolean z3) {
        com.mbridge.msdk.nativex.view.mbfullview.a aVarA = com.mbridge.msdk.nativex.view.mbfullview.a.a(getContext());
        if (aVarA != null) {
            try {
                aVarA.a(this.f26755E);
                aVarA.a(z3, !this.f26804v.isComplete(), this.f26755E);
                aVarA.a(z3, this.f26755E, this.f26780d0);
            } catch (NullPointerException e2) {
                e2.printStackTrace();
                return;
            }
        }
        BaseView baseView = this.f26755E;
        if (!(baseView instanceof MBridgeTopFullView) || aVarA == null) {
            return;
        }
        aVarA.a(!z3, baseView);
    }

    public class f extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public f() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            BaseMBMediaView.this.f26782e0 = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            BaseMBMediaView.this.f26782e0 = false;
        }
    }

    public static final class u implements com.mbridge.msdk.nativex.listener.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<BaseMBMediaView> f26834a;

        public u(BaseMBMediaView baseMBMediaView) {
            this.f26834a = new WeakReference<>(baseMBMediaView);
        }

        @Override // com.mbridge.msdk.nativex.listener.a
        public void a() {
            BaseMBMediaView baseMBMediaView = this.f26834a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.K();
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.a
        public void b() {
            BaseMBMediaView baseMBMediaView = this.f26834a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.G();
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.a
        public void c() {
            BaseMBMediaView baseMBMediaView = this.f26834a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.H();
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.a
        public void d() {
            BaseMBMediaView baseMBMediaView = this.f26834a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.J();
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.a
        public void a(String str) {
            BaseMBMediaView baseMBMediaView = this.f26834a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.a(str);
            }
        }

        @Override // com.mbridge.msdk.nativex.listener.a
        public void b(String str) {
            BaseMBMediaView baseMBMediaView = this.f26834a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.b(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView != null && mediaViewPlayerView.hasPrepare() && this.f26804v.isPlaying()) {
                z();
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void B() {
        try {
            SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
            this.f26770U = sensorManager;
            this.f26771V = sensorManager.getDefaultSensor(1);
            w wVar = new w(this, null);
            this.f26769T = wVar;
            this.f26770U.registerListener(wVar, this.f26771V, 2);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void C() {
        Handler handler = this.f26761L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void D() {
        if (this.f26762M.isReportClick()) {
            return;
        }
        this.f26762M.setReportClick(true);
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || campaignEx.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().d() == null) {
            return;
        }
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().d(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || campaignEx.getMediaViewHolder() == null) {
            return;
        }
        com.mbridge.msdk.foundation.controller.c.m().a(getContext());
        com.mbridge.msdk.mbnative.report.b.a(this.f26762M, getContext(), getUnitId(), (com.mbridge.msdk.mbnative.listener.a) null);
        CampaignEx.b mediaViewHolder = this.f26762M.getMediaViewHolder();
        if (!mediaViewHolder.f25263l && this.f26774a0 == s.VIDEO && z0.b(this.f26762M.getImpressionURL())) {
            mediaViewHolder.f25263l = true;
            String impressionURL = this.f26762M.getImpressionURL();
            if (!impressionURL.contains("is_video=1")) {
                StringBuilder sb2 = new StringBuilder(impressionURL);
                if (impressionURL.contains("?")) {
                    sb2.append("&is_video=1");
                } else {
                    sb2.append("?is_video=1");
                }
                impressionURL = sb2.toString();
            }
            Context context = getContext();
            CampaignEx campaignEx2 = this.f26762M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), impressionURL, false, true, com.mbridge.msdk.click.retry.a.f24561m);
        }
    }

    private void F() {
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || campaignEx.getMediaViewHolder() == null || this.f26762M.getMediaViewHolder().f25258e || TextUtils.isEmpty(this.f26762M.getCampaignUnitId()) || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().c() == null) {
            return;
        }
        this.f26762M.getMediaViewHolder().f25258e = true;
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f25259f || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().m() == null) {
            return;
        }
        mediaViewHolder.f25259f = true;
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().m(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f25260g || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().n() == null) {
            return;
        }
        mediaViewHolder.f25260g = true;
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().n(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || campaignEx.getMediaViewHolder() == null || this.f26762M.getMediaViewHolder().f25257d || TextUtils.isEmpty(this.f26762M.getCampaignUnitId()) || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().i() == null) {
            return;
        }
        this.f26762M.getMediaViewHolder().f25257d = true;
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().i(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f25262i || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().p() == null) {
            return;
        }
        mediaViewHolder.f25262i = true;
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().p(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.j || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().s() == null) {
            return;
        }
        mediaViewHolder.j = true;
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().s(), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.f26762M;
        if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.k || this.f26762M.getNativeVideoTracking() == null || this.f26762M.getNativeVideoTracking().t() == null) {
            return;
        }
        mediaViewHolder.k = true;
        Context context = getContext();
        CampaignEx campaignEx2 = this.f26762M;
        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.f26762M.getNativeVideoTracking().t(), false, false);
    }

    private void M() {
        this.f26781e = true;
        this.f26785g = true;
        this.f26787h = false;
        this.f26789i = false;
        this.j = false;
        this.f26798p = false;
    }

    private void N() {
        AbstractC4530b abstractC4530b;
        try {
            this.f26774a0 = a(true);
            changeNoticeURL();
            s sVar = this.f26774a0;
            if (sVar == s.BIG_IMAGE) {
                CampaignEx campaignEx = this.f26762M;
                if (campaignEx != null && TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) && (abstractC4530b = this.f26799q) != null) {
                    try {
                        abstractC4530b.d(this.f26752B);
                        this.f26800r = C4529a.a(this.f26799q);
                        this.f26799q.f();
                        C4529a c4529a = this.f26800r;
                        if (c4529a != null) {
                            c4529a.b();
                        }
                    } catch (Exception e2) {
                        p0.a("omsdk", e2.getMessage());
                    }
                }
                V();
                i();
            } else if (sVar == s.VIDEO) {
                U();
            } else if (sVar == s.GIF) {
                j();
                R();
            }
            this.f26797o = true;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        try {
            if (this.f26757G == null && this.f26788h0 == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 30.0f), u0.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            if (this.f26780d0 == 0 && com.mbridge.msdk.foundation.tools.e.a(getContext())) {
                layoutParams.rightMargin = u0.c(getContext()) + u0.a(getContext(), 8.0f);
            } else {
                layoutParams.rightMargin = u0.a(getContext(), 8.0f);
            }
            layoutParams.topMargin = u0.a(getContext(), 8.0f);
            RelativeLayout relativeLayout = this.f26757G;
            if (relativeLayout != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.f26788h0;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            updateViewManger(true);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        try {
            if (this.f26757G == null && this.f26788h0 == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 30.0f), u0.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = u0.a(getContext(), 8.0f);
            layoutParams.rightMargin = u0.a(getContext(), 8.0f);
            RelativeLayout relativeLayout = this.f26757G;
            if (relativeLayout != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.f26788h0;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            updateViewManger(false);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void Q() {
        try {
            this.f26754D.setFocusableInTouchMode(true);
            this.f26754D.requestFocus();
            this.f26754D.setOnKeyListener(new r());
            this.f26754D.setOnClickListener(new a());
            this.f26757G.setOnClickListener(new b());
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx != null) {
                a1.a(this.H, campaignEx.getLocalRequestId(), this.f26762M.getLocalAllowTrackClick());
            }
            this.H.setOnClickListener(new c());
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        try {
            if (getVisibility() != 0) {
                return;
            }
            CampaignEx campaignEx = this.f26762M;
            if (com.mbridge.msdk.foundation.tools.g.b(campaignEx, this.f26792k0, this, campaignEx.getImpReportType())) {
                com.mbridge.msdk.setting.l unitSetting = getUnitSetting();
                int i7 = 0;
                int iS = unitSetting != null ? unitSetting.s() : 0;
                CampaignEx campaignEx2 = this.f26762M;
                if (campaignEx2 == null || campaignEx2.getImpReportType() != 1) {
                    i7 = iS;
                }
                Message messageObtainMessage = this.f26761L.obtainMessage();
                messageObtainMessage.what = 3;
                messageObtainMessage.obj = this;
                this.f26761L.sendMessageDelayed(messageObtainMessage, (i7 == 0 ? 0L : ((long) i7) * 1000) + 300);
            }
            if (this.f26774a0 == s.VIDEO) {
                MediaViewPlayerView mediaViewPlayerView = this.f26804v;
                if (mediaViewPlayerView == null) {
                    b();
                    return;
                }
                if (this.f26762M != mediaViewPlayerView.getCampaign()) {
                    this.f26804v.release();
                    b();
                    if (getParent() != null) {
                        ((View) getParent()).invalidate();
                    }
                    requestLayout();
                }
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void e() {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onVideoAdClicked(this.f26762M);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onVideoAdClicked(this.f26762M);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void f() {
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null || campaignEx.getNativeVideoTracking() == null) {
                return;
            }
            String[] strArrC = this.f26762M.getNativeVideoTracking().c();
            int i7 = this.f26789i ? f26749n0 : f26750o0;
            for (String str : strArrC) {
                if (!TextUtils.isEmpty(str)) {
                    Context context = getContext();
                    CampaignEx campaignEx2 = this.f26762M;
                    com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), str + "&orienation=" + i7, false, false);
                }
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            FrameLayout frameLayout = (FrameLayout) getRootView().findViewById(R.id.content);
            FrameLayout frameLayout2 = (FrameLayout) getRootView().findViewById(100);
            RelativeLayout relativeLayout = (RelativeLayout) getRootView().findViewById(101);
            RelativeLayout relativeLayout2 = (RelativeLayout) getRootView().findViewById(103);
            if (relativeLayout2 == null && relativeLayout != null) {
                relativeLayout2 = (RelativeLayout) relativeLayout.findViewById(103);
            }
            RelativeLayout relativeLayout3 = (RelativeLayout) getRootView().findViewById(h0.a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            if (relativeLayout3 == null && relativeLayout2 != null) {
                relativeLayout3 = (RelativeLayout) relativeLayout2.findViewById(h0.a(getContext(), "mbridge_full_rl_playcontainer", "id"));
            }
            RelativeLayout relativeLayout4 = (RelativeLayout) getRootView().findViewById(h0.a(getContext(), "mbridge_full_player_parent", "id"));
            if (relativeLayout4 == null && relativeLayout3 != null) {
                relativeLayout4 = (RelativeLayout) relativeLayout3.findViewById(h0.a(getContext(), "mbridge_full_player_parent", "id"));
            }
            ProgressBar progressBar = (ProgressBar) getRootView().findViewById(h0.a(getContext(), "mbridge_full_pb_loading", "id"));
            RelativeLayout relativeLayout5 = (RelativeLayout) getRootView().findViewById(h0.a(getContext(), "mbridge_full_rl_install", "id"));
            LinearLayout linearLayout = (LinearLayout) getRootView().findViewById(h0.a(getContext(), "mbridge_full_ll_pro_dur", "id"));
            ViewGroup viewGroup = frameLayout2 != null ? (ViewGroup) frameLayout2.getParent() : null;
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(linearLayout);
            } else if (linearLayout != null && linearLayout.getParent() != null) {
                ((ViewGroup) linearLayout.getParent()).removeView(linearLayout);
            }
            RelativeLayout relativeLayout6 = this.f26786g0;
            if (relativeLayout6 != null) {
                if (relativeLayout2 != null) {
                    relativeLayout2.removeView(relativeLayout6);
                } else if (relativeLayout6.getParent() != null) {
                    ((ViewGroup) this.f26786g0.getParent()).removeView(this.f26786g0);
                }
                this.f26751A.setBackListener(null);
                this.f26751A.setObject(null);
                this.f26751A = null;
                this.f26786g0 = null;
            }
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(relativeLayout5);
            } else if (relativeLayout5 != null && relativeLayout5.getParent() != null) {
                ((ViewGroup) relativeLayout5.getParent()).removeView(relativeLayout5);
            }
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(progressBar);
            } else if (progressBar != null && progressBar.getParent() != null) {
                ((ViewGroup) progressBar.getParent()).removeView(progressBar);
            }
            if (relativeLayout4 != null) {
                relativeLayout4.removeView(this.f26804v);
            }
            if (relativeLayout3 != null) {
                relativeLayout3.removeView(relativeLayout4);
            } else if (relativeLayout4 != null && relativeLayout4.getParent() != null) {
                ((ViewGroup) relativeLayout4.getParent()).removeView(relativeLayout4);
            }
            if (relativeLayout2 != null) {
                relativeLayout2.removeView(relativeLayout3);
            } else if (relativeLayout3 == null || relativeLayout3.getParent() == null) {
                BaseView baseView = this.f26755E;
                if (baseView != null) {
                    baseView.removeView(this.f26756F);
                }
            } else {
                ((ViewGroup) relativeLayout3.getParent()).removeView(relativeLayout3);
            }
            if (relativeLayout != null) {
                relativeLayout.removeView(relativeLayout2);
            } else if (relativeLayout2 == null || relativeLayout2.getParent() == null) {
                View view = this.f26754D;
                if (view != null) {
                    ((ViewGroup) view).removeView(this.f26755E);
                    ((ViewGroup) this.f26754D.getParent()).removeView(this.f26754D);
                }
            } else {
                ((ViewGroup) relativeLayout2.getParent()).removeView(relativeLayout2);
            }
            if (frameLayout != null) {
                if (relativeLayout != null) {
                    frameLayout.removeView(relativeLayout);
                } else {
                    frameLayout.removeView(this.f26754D);
                    if (this.f26754D.getParent() != null) {
                        ((ViewGroup) this.f26754D.getParent()).removeView(this.f26754D);
                        this.f26754D.setVisibility(8);
                    }
                }
            }
            setVisibility(0);
            requestLayout();
            if (viewGroup != null) {
                if (this.f26804v.getParent() != null && this.f26804v.getParent() != viewGroup) {
                    ((ViewGroup) this.f26804v.getParent()).removeView(this.f26804v);
                }
                viewGroup.addView(this.f26804v, this.f26760K);
                viewGroup.removeView(frameLayout2);
                viewGroup.invalidate();
            }
            d();
            this.f26787h = false;
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.setExitFullScreen();
                if (this.f26783f) {
                    this.f26804v.openSound();
                } else {
                    this.f26804v.closeSound();
                }
                this.f26804v.gonePauseView();
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void h() {
        try {
            e();
            if (this.f26762M != null && !z0.a(getUnitId())) {
                D();
                com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(getContext(), getUnitId());
                aVar.a(new n());
                aVar.a(this.f26762M);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void i() {
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null) {
                return;
            }
            String imageUrl = campaignEx.getImageUrl();
            if (z0.a(imageUrl) || getContext() == null) {
                return;
            }
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(imageUrl, new l());
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void j() {
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null) {
                return;
            }
            String gifUrl = campaignEx.getGifUrl();
            if (z0.a(gifUrl) || getContext() == null) {
                return;
            }
            this.f26808z.loadDataWithBaseURL(null, "<!DOCTYPE html><html lang=\"en\"><head>  <meta charset=\"UTF-8\">  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\">  <title>Document</title>  <style>  *{    margin: 0;    padding: 0;  }  html, body{    width: 100%;    height: 100%;  }  body{    background-image: url('gifUrl');    background-position: center;    background-size: contain;    background-repeat: no-repeat;  }  </style></head><body></body></html>".replace("gifUrl", gifUrl), "text/html", "utf-8", null);
            this.f26808z.setInterceptTouch(true);
            CampaignEx campaignEx2 = this.f26762M;
            if (campaignEx2 != null) {
                a1.a(this.f26807y, campaignEx2.getLocalRequestId(), this.f26762M.getLocalAllowTrackClick());
            }
            this.f26807y.setOnClickListener(new m());
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private boolean k() {
        try {
            this.f26756F = this.f26755E.getMBridgeFullPlayContainer();
            this.f26759J = this.f26755E.getMBridgeFullPlayerParent();
            this.f26757G = this.f26755E.getMBridgeFullClose();
            this.H = this.f26755E.getMBridgeFullTvInstall();
            this.f26758I = this.f26755E.getMBridgeFullPb();
            return true;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView == null) {
                return;
            }
            mediaViewPlayerView.onClickPlayerView();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            ProgressBar progressBar = this.f26758I;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            ProgressBar progressBar = this.f26753C;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        int i7;
        int i9;
        int i10;
        try {
            if (this.f26774a0 != s.BIG_IMAGE || (i7 = this.f26764O) == 0 || (i9 = this.f26768S) == 0 || (i10 = this.f26767R) == 0) {
                return;
            }
            int i11 = (i7 * i9) / i10;
            MyImageView myImageView = this.f26752B;
            if (myImageView == null || i11 == 0) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) myImageView.getLayoutParams();
            layoutParams.width = this.f26764O;
            layoutParams.height = i11;
            this.f26752B.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void p() {
        try {
            this.f26789i = u0.i(getContext()) >= u0.h(getContext());
            this.j = this.f26789i;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View q() {
        try {
            this.f26786g0 = new RelativeLayout(getContext());
            this.f26786g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            ImageView imageView = new ImageView(getContext());
            this.f26788h0 = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 30.0f), u0.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = u0.a(getContext(), 8.0f);
            layoutParams.rightMargin = u0.a(getContext(), 8.0f);
            this.f26788h0.setLayoutParams(layoutParams);
            this.f26788h0.setBackgroundResource(h0.a(getContext(), "mbridge_nativex_close", "drawable"));
            this.f26788h0.setOnClickListener(new q());
            this.f26751A.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.f26786g0.addView(this.f26751A);
            this.f26786g0.addView(this.f26788h0);
            return this.f26786g0;
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private void r() {
        try {
            if (this.f26787h) {
                MediaViewPlayerView mediaViewPlayerView = this.f26804v;
                if (mediaViewPlayerView == null) {
                    p0.b(TAG, "fullscreen playerview is null return");
                } else if (!this.f26781e) {
                    mediaViewPlayerView.pause();
                } else if (mediaViewPlayerView.isPlaying()) {
                    p0.c(TAG, "fullscreen windowfocuse true isPlaying do nothing return");
                } else {
                    MediaViewPlayerView mediaViewPlayerView2 = this.f26804v;
                    if (mediaViewPlayerView2 != null && !mediaViewPlayerView2.isComplete() && !this.f26804v.getIsActiviePause()) {
                        this.f26804v.onClickPlayButton();
                    }
                }
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void s() {
        try {
            p();
            a(this.f26756F, getAllScreenWidth(), getAllScreenHeight());
            com.mbridge.msdk.nativex.view.mbfullview.a.a(getContext()).a(this.f26755E, this.f26789i);
            if (this.f26789i) {
                O();
            } else {
                P();
            }
            this.f26761L.postDelayed(new d(), 3000L);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void t() {
        this.f26761L = new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        try {
            if (this.f26774a0 != s.VIDEO || this.f26805w == null) {
                return;
            }
            int allScreenWidth = (int) getAllScreenWidth();
            int iH = u0.h(getContext());
            if (this.f26787h) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f26756F.getLayoutParams();
                layoutParams.width = allScreenWidth;
                layoutParams.height = iH;
                layoutParams.addRule(13);
                this.f26756F.setLayoutParams(layoutParams);
            } else {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f26805w.getLayoutParams();
                layoutParams2.width = this.f26764O;
                layoutParams2.height = this.f26763N;
                layoutParams2.addRule(13);
                this.f26805w.setLayoutParams(layoutParams2);
            }
            S();
            if (this.f26787h) {
                a(this.f26804v, allScreenWidth, iH);
            } else {
                a(this.f26804v, this.f26764O, this.f26763N);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void v() {
        String[] strArrSplit;
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null || z0.a(campaignEx.getVideoResolution()) || (strArrSplit = this.f26762M.getVideoResolution().split(TextureRenderKeys.KEY_IS_X)) == null || strArrSplit.length != 2) {
                return;
            }
            String str = strArrSplit[0];
            String str2 = strArrSplit[1];
            double dM = u0.m(str);
            double dM2 = u0.m(str2);
            if (dM <= 0.0d || dM2 <= 0.0d) {
                return;
            }
            this.f26765P = dM;
            this.f26766Q = dM2;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void w() {
        int iA = h0.a(getContext(), "mbridge_nativex_mbmediaview", TtmlNode.TAG_LAYOUT);
        if (!h0.a(iA)) {
            p0.b(TAG, "can not find mediaview resource");
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(iA, (ViewGroup) null);
        this.f26806x = (RelativeLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_rl_mediaview_root", "id"));
        this.f26805w = (RelativeLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_ll_playerview_container", "id"));
        this.f26752B = (MyImageView) viewInflate.findViewById(h0.a(getContext(), "mbridge_my_big_img", "id"));
        this.f26753C = (ProgressBar) viewInflate.findViewById(h0.a(getContext(), "mbridge_native_pb", "id"));
        this.f26807y = (RelativeLayout) viewInflate.findViewById(h0.a(getContext(), "mbridge_nativex_webview_layout", "id"));
        this.f26808z = (WindVaneWebViewForNV) viewInflate.findViewById(h0.a(getContext(), "mbridge_nativex_webview_layout_webview", "id"));
        this.f26806x.setClickable(true);
        addView(viewInflate, -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        RelativeLayout relativeLayout;
        int i7;
        int i9;
        try {
            if (this.f26774a0 == s.GIF) {
                int i10 = this.f26764O;
                if (i10 != 0 && (i7 = this.f26768S) != 0 && (i9 = this.f26767R) != 0) {
                    int i11 = (i10 * i7) / i9;
                    RelativeLayout relativeLayout2 = this.f26807y;
                    if (relativeLayout2 != null && i11 != 0) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams();
                        layoutParams.width = this.f26764O;
                        layoutParams.height = i11;
                        layoutParams.addRule(13);
                        this.f26807y.setLayoutParams(layoutParams);
                    }
                } else if (i10 != 0 && (relativeLayout = this.f26807y) != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                    int i12 = this.f26764O;
                    layoutParams2.width = i12;
                    layoutParams2.height = (i12 * MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_CREATE_TIME) / TTVideoEngineInterface.PLAYER_OPTION_ENABLE_FAST_STOP;
                    layoutParams2.addRule(13);
                    this.f26807y.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private boolean y() {
        com.mbridge.msdk.setting.l unitSetting;
        try {
            unitSetting = getUnitSetting();
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
        if (unitSetting == null) {
            return false;
        }
        int iL = unitSetting.L();
        if (iL == 1) {
            return u0.n(getContext());
        }
        if (iL == 2) {
            return false;
        }
        return iL == 3 ? !r0.a().a("s_a_w_n_c", true) || u0.l(getContext()) : u0.n(getContext());
    }

    private void z() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.pause();
            }
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    public void setOnMediaViewListener(OnMBMediaViewListenerPlus onMBMediaViewListenerPlus) {
        this.f26778c0 = onMBMediaViewListenerPlus;
    }

    private void d() {
        try {
            this.f26804v.showSoundIndicator(this.f26793l);
            this.f26804v.showProgressView(this.k);
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onExitFullscreen();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onExitFullscreen();
            }
            w7.b bVar = this.f26801s;
            if (bVar != null) {
                w7.c cVar = w7.c.NORMAL;
                v7.i iVar = bVar.f38561a;
                android.support.v4.media.session.a.c(iVar);
                JSONObject jSONObject = new JSONObject();
                B7.b.b(jSONObject, "state", cVar);
                iVar.f38338e.a("playerStateChange", jSONObject);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void c() {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onEnterFullscreen();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onEnterFullscreen();
            }
            w7.b bVar = this.f26801s;
            if (bVar != null) {
                w7.c cVar = w7.c.FULLSCREEN;
                v7.i iVar = bVar.f38561a;
                android.support.v4.media.session.a.c(iVar);
                JSONObject jSONObject = new JSONObject();
                B7.b.b(jSONObject, "state", cVar);
                iVar.f38338e.a("playerStateChange", jSONObject);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void b(Context context) {
        try {
            t();
            w();
            this.f26792k0 = context;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onFinishRedirection(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onFinishRedirection(campaign, str);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onRedirectionFailed(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onRedirectionFailed(campaign, str);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onStartRedirection(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onStartRedirection(campaign, str);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    public void a(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f26796n.contains(str)) {
                return;
            }
            this.f26796n.add(str);
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onVideoComplete();
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    public void b(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.f26794m.contains(str)) {
                return;
            }
            this.f26794m.add(str);
            OnMBMediaViewListener onMBMediaViewListener = this.f26776b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onVideoStart();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.f26778c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onVideoStart();
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context) {
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.mbridge.msdk.foundation.entity.n nVar;
        try {
            com.mbridge.msdk.foundation.db.n nVarA = com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(getContext()));
            if (!TextUtils.isEmpty(this.f26762M.getNoticeUrl())) {
                int iS = l0.s(getContext());
                nVar = new com.mbridge.msdk.foundation.entity.n("2000021", iS, this.f26762M.getNoticeUrl(), str, l0.a(getContext(), iS));
            } else if (TextUtils.isEmpty(this.f26762M.getClickURL())) {
                nVar = null;
            } else {
                int iS2 = l0.s(getContext());
                nVar = new com.mbridge.msdk.foundation.entity.n("2000021", iS2, this.f26762M.getClickURL(), str, l0.a(getContext(), iS2));
            }
            if (nVar != null) {
                nVar.b(this.f26762M.getId());
                nVar.v(this.f26762M.getVideoUrlEncode());
                nVar.m(str);
                nVar.n(this.f26762M.getRequestId());
                nVar.o(this.f26762M.getRequestIdNotice());
                nVar.u(getUnitId());
                nVarA.a(nVar);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private s a(boolean z3) {
        s sVar;
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null) {
                return null;
            }
            if (z0.a(campaignEx.getVideoUrlEncode())) {
                s sVar2 = z0.b(this.f26762M.getImageUrl()) ? s.BIG_IMAGE : null;
                if (!z0.b(this.f26762M.getGifUrl())) {
                    return sVar2;
                }
                if (z0.a(this.f26762M.getImageUrl())) {
                    sVar2 = s.GIF;
                }
                this.f26808z.setWebViewClient(new y(this));
                j();
                return sVar2;
            }
            if (this.f26785g && this.f26772W != null) {
                if (z0.b(this.f26762M.getVideoUrlEncode()) && z0.a(this.f26762M.getImageUrl())) {
                    sVar = s.VIDEO;
                } else {
                    if (!z0.b(this.f26762M.getVideoUrlEncode()) || !z0.b(this.f26762M.getImageUrl())) {
                        return null;
                    }
                    if (com.mbridge.msdk.videocommon.download.l.a(this.f26772W, getReadyRate())) {
                        return s.VIDEO;
                    }
                    s sVar3 = s.BIG_IMAGE;
                    if (!z3 || !this.f26773a) {
                        return sVar3;
                    }
                    this.f26772W.b(new x(this));
                    return sVar3;
                }
            } else {
                sVar = s.BIG_IMAGE;
            }
            return sVar;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
            return s.BIG_IMAGE;
        }
    }

    private void b() {
        AbstractC4530b abstractC4530b;
        try {
            if (this.f26762M == null) {
                p0.c(TAG, "campaign is null addPlayerView return");
            }
            MediaViewPlayerView mediaViewPlayerView = this.f26804v;
            if (mediaViewPlayerView != null && mediaViewPlayerView.getParent() != null) {
                ((ViewGroup) this.f26804v.getParent()).removeView(this.f26804v);
            }
            Z();
            MediaViewPlayerView mediaViewPlayerView2 = new MediaViewPlayerView(getContext());
            this.f26804v = mediaViewPlayerView2;
            mediaViewPlayerView2.showProgressView(this.k);
            this.f26804v.showSoundIndicator(this.f26793l);
            if (this.f26783f) {
                this.f26804v.openSound();
            } else {
                this.f26804v.closeSound();
            }
            this.f26804v.setAllowLoopPlay(this.f26775b);
            this.f26804v.initPlayerViewData(getPlayUrl(), this.f26762M, y(), this, this.f26772W, getUnitId());
            this.f26804v.setOnMediaViewPlayerViewListener(new u(this));
            this.f26805w.addView(this.f26804v, -1, -1);
            T();
            abstractC4530b = this.f26799q;
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
        if (abstractC4530b != null) {
            MediaViewPlayerView mediaViewPlayerView3 = this.f26804v;
            if (mediaViewPlayerView3 != null) {
                mediaViewPlayerView3.registerView(abstractC4530b);
            }
            this.f26800r = C4529a.a(this.f26799q);
            this.f26801s = w7.b.b(this.f26799q);
            this.f26799q.f();
            this.f26800r.d(new C4034b());
            MediaViewPlayerView mediaViewPlayerView4 = this.f26804v;
            if (mediaViewPlayerView4 != null) {
                mediaViewPlayerView4.setVideoEvents(this.f26801s);
            }
            try {
                C4529a c4529a = this.f26800r;
                if (c4529a != null) {
                    c4529a.b();
                    return;
                }
                return;
            } catch (Exception e2) {
                p0.a("omsdk", e2.getMessage());
                return;
            }
            p0.b(TAG, th.getMessage());
        }
    }

    public BaseMBMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26773a = true;
        this.f26775b = true;
        this.f26777c = true;
        this.f26779d = true;
        this.f26781e = true;
        this.f26783f = false;
        this.f26785g = true;
        this.f26787h = false;
        this.f26789i = false;
        this.j = false;
        this.k = true;
        this.f26793l = true;
        this.f26794m = new ArrayList<>();
        this.f26796n = new ArrayList<>();
        this.f26797o = false;
        this.f26798p = false;
        this.f26799q = null;
        this.f26800r = null;
        this.f26801s = null;
        this.f26802t = 0;
        this.f26803u = false;
        this.f26772W = null;
        this.f26774a0 = null;
        this.f26782e0 = false;
        this.f26784f0 = false;
        this.f26791j0 = false;
        this.l0 = false;
        this.f26795m0 = new h();
        b(context);
    }

    private boolean c(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(View view) {
        try {
            return !d1.a(view, this.f26762M == null ? 0 : r1.getImpReportType());
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
            return false;
        }
    }

    @SuppressLint({"ResourceType"})
    public void a() {
        WindowInsets rootWindowInsets;
        CampaignEx campaignEx;
        try {
            if (getRootView() != null && (getRootView() instanceof ViewGroup)) {
                BaseView.a aVarHandleViewStyleResult = handleViewStyleResult(getContext());
                if (aVarHandleViewStyleResult == null) {
                    return;
                }
                BaseView fullScreenViewByStyle = getFullScreenViewByStyle(getContext(), aVarHandleViewStyleResult);
                this.f26755E = fullScreenViewByStyle;
                if (fullScreenViewByStyle != null && k()) {
                    com.mbridge.msdk.nativex.view.mbfullview.a aVarA = com.mbridge.msdk.nativex.view.mbfullview.a.a(getContext());
                    BaseView baseView = this.f26755E;
                    aVarA.a(baseView.style, this.f26762M, baseView);
                    this.f26787h = true;
                    this.f26798p = false;
                    MediaViewPlayerView mediaViewPlayerView = this.f26804v;
                    if (mediaViewPlayerView != null) {
                        mediaViewPlayerView.setEnterFullScreen();
                        this.f26804v.setIsActivePause(false);
                    }
                    c();
                    FrameLayout frameLayout = (FrameLayout) getRootView().findViewById(R.id.content);
                    RelativeLayout relativeLayout = new RelativeLayout(getContext());
                    this.f26754D = relativeLayout;
                    relativeLayout.setClickable(true);
                    ViewGroup viewGroup = (ViewGroup) this.f26804v.getParent();
                    int childCount = viewGroup.getChildCount();
                    int i7 = 0;
                    while (i7 < childCount && viewGroup.getChildAt(i7) != this.f26804v) {
                        i7++;
                    }
                    this.f26760K = i7;
                    FrameLayout frameLayout2 = new FrameLayout(getContext());
                    frameLayout2.setId(100);
                    viewGroup.addView(frameLayout2, i7, new ViewGroup.LayoutParams(getWidth(), getHeight()));
                    viewGroup.removeView(this.f26804v);
                    ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    relativeLayout.setId(101);
                    new RelativeLayout.LayoutParams(-1, -1);
                    this.f26759J.addView(this.f26804v, new RelativeLayout.LayoutParams(-1, -1));
                    if (this.f26759J != null && (campaignEx = this.f26762M) != null && campaignEx.getPrivacyButtonTemplateVisibility() != 0) {
                        try {
                            MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.c.m().d());
                            mBAdChoice.setCampaign(this.f26762M);
                            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f), u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f));
                            layoutParams2.addRule(11);
                            layoutParams2.addRule(12);
                            this.f26759J.addView(mBAdChoice, layoutParams2);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (this.f26803u) {
                        a(frameLayout);
                    }
                    frameLayout.addView(relativeLayout, layoutParams);
                    int i9 = i.f26817a[this.f26755E.style.ordinal()] != 2 ? -16777216 : -1;
                    int i10 = this.f26802t;
                    if (i10 != 0) {
                        relativeLayout.setBackgroundColor(i10);
                    } else {
                        relativeLayout.setBackgroundColor(i9);
                    }
                    this.f26755E.setId(103);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                    int[] iArr = new int[2];
                    frameLayout.getLocationInWindow(iArr);
                    int i11 = iArr[1];
                    this.f26780d0 = i11;
                    if (i11 == 0 && (rootWindowInsets = getRootWindowInsets()) != null) {
                        layoutParams3.setMargins(0, rootWindowInsets.getStableInsetTop(), 0, 0);
                    }
                    relativeLayout.addView(this.f26755E, layoutParams3);
                    s();
                    Q();
                    MediaViewPlayerView mediaViewPlayerView2 = this.f26804v;
                    if (mediaViewPlayerView2 != null) {
                        mediaViewPlayerView2.openSound();
                        MediaViewPlayerView mediaViewPlayerView3 = this.f26804v;
                        mediaViewPlayerView3.setMediaViewPlayListener(new p(mediaViewPlayerView3));
                    }
                    b(false);
                    F();
                    return;
                }
                return;
            }
            p0.c(TAG, "rootView is null");
        } catch (Exception e10) {
            p0.b(TAG, e10.getMessage());
        }
    }

    private void b(int i7) {
        CampaignEx.b mediaViewHolder;
        Map<Integer, String> map;
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f25255b || (map = mediaViewHolder.f25254a) == null || map.size() <= 0) {
                return;
            }
            Map<Integer, String> map2 = mediaViewHolder.f25254a;
            Iterator<Map.Entry<Integer, String>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Integer, String> next = it.next();
                Integer key = next.getKey();
                String value = next.getValue();
                if (i7 >= key.intValue() && !TextUtils.isEmpty(value)) {
                    Context context = getContext();
                    CampaignEx campaignEx2 = this.f26762M;
                    com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), value, false, false);
                    it.remove();
                }
            }
            if (map2.size() <= 0) {
                mediaViewHolder.f25255b = true;
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void b(boolean z3) {
        try {
            int nvT2 = this.f26762M.getNvT2();
            if (this.f26751A == null) {
                WindVaneWebViewForNV windVaneWebViewForNV = new WindVaneWebViewForNV(getContext());
                this.f26751A = windVaneWebViewForNV;
                windVaneWebViewForNV.setObject(this);
                this.f26751A.setBackListener(new e());
                this.f26751A.setWebViewListener(new f());
            }
            if (nvT2 != 3) {
                if (nvT2 == 4) {
                    this.f26784f0 = true;
                    CampaignEx campaignEx = this.f26762M;
                    if (campaignEx != null) {
                        com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(campaignEx);
                        aVar.a(this.f26762M.getAppName());
                        this.f26751A.setDownloadListener(aVar);
                        this.f26751A.setFilter(new v(null));
                        return;
                    }
                    return;
                }
                return;
            }
            String str = this.f26762M.getendcard_url();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f26762M.getMediaViewHolder();
            if (str.contains(".zip") && str.contains(ResourceManager.KEY_MD5FILENAME)) {
                String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(str);
                if (z0.b(h5ResAddress)) {
                    this.f26784f0 = true;
                    this.f26751A.loadUrl(h5ResAddress);
                    return;
                }
                return;
            }
            String htmlContentFromUrl = HTMLResourceManager.getInstance().getHtmlContentFromUrl(str);
            if (z0.b(htmlContentFromUrl)) {
                p0.a(TAG, "load html...");
                this.f26784f0 = true;
                this.f26751A.loadDataWithBaseURL(str, htmlContentFromUrl, "text/html", "UTF-8", null);
            }
        } catch (Exception e2) {
            p0.b(TAG, e2.getMessage());
        }
    }

    private void a(FrameLayout frameLayout) {
        BitmapDrawable bitmapDrawableA;
        if (frameLayout == null || (bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.m().a(getUnitId(), this.f26762M.getAdType())) == null) {
            return;
        }
        ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
        u0.a(imageView, bitmapDrawableA, getResources().getDisplayMetrics());
        this.f26755E.addView(imageView, new RelativeLayout.LayoutParams(-1, -1));
        AbstractC4530b abstractC4530b = this.f26799q;
        if (abstractC4530b != null) {
            abstractC4530b.a(imageView, v7.e.f38322d);
        }
    }

    private void a(View view, float f5, float f10) {
        if (view == null) {
            return;
        }
        try {
            double d9 = this.f26765P;
            double d10 = 0.0d;
            if (d9 > 0.0d) {
                double d11 = this.f26766Q;
                if (d11 > 0.0d) {
                    double d12 = d9 / d11;
                    if (f5 > 0.0f && f10 > 0.0f) {
                        d10 = f5 / f10;
                    }
                    double dA = u0.a(Double.valueOf(d12));
                    double dA2 = u0.a(Double.valueOf(d10));
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f26805w.getLayoutParams();
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
                    boolean z3 = c(getContext()) && this.f26789i;
                    int i7 = -1;
                    if (dA > dA2) {
                        double d13 = (((double) f5) * this.f26766Q) / this.f26765P;
                        layoutParams2.width = -1;
                        if (!z3) {
                            i7 = (int) d13;
                        }
                        layoutParams2.height = i7;
                        layoutParams2.addRule(13);
                        layoutParams.width = this.f26764O;
                        layoutParams.height = (int) d13;
                        layoutParams.addRule(13);
                    } else if (dA < dA2) {
                        double d14 = ((double) f10) * d12;
                        layoutParams2.width = z3 ? -1 : (int) d14;
                        layoutParams2.height = -1;
                        layoutParams2.addRule(13);
                        layoutParams.width = (int) d14;
                        layoutParams.height = this.f26763N;
                        layoutParams.addRule(13);
                    } else {
                        layoutParams2.width = -1;
                        layoutParams2.height = -1;
                        layoutParams.width = this.f26764O;
                        layoutParams.height = this.f26763N;
                        layoutParams.addRule(13);
                    }
                    if (!this.f26787h) {
                        this.f26805w.setLayoutParams(layoutParams);
                    }
                    view.setLayoutParams(layoutParams2);
                    return;
                }
            }
            setPlayViewParamsDefault(view);
        } catch (Throwable th) {
            p0.b(TAG, th.getMessage());
        }
    }

    private void a(int i7, int i9) {
        CampaignEx.b mediaViewHolder;
        try {
            CampaignEx campaignEx = this.f26762M;
            if (campaignEx == null || (mediaViewHolder = campaignEx.getMediaViewHolder()) == null || mediaViewHolder.f25261h || i9 == 0) {
                return;
            }
            List<Map<Integer, String>> listO = this.f26762M.getNativeVideoTracking().o();
            int i10 = ((i7 + 1) * 100) / i9;
            if (listO != null) {
                int i11 = 0;
                while (i11 < listO.size()) {
                    Map<Integer, String> map = listO.get(i11);
                    if (map != null && map.size() > 0) {
                        Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<Integer, String> next = it.next();
                            int iIntValue = next.getKey().intValue();
                            String value = next.getValue();
                            if (iIntValue <= i10 && !TextUtils.isEmpty(value)) {
                                Context context = getContext();
                                CampaignEx campaignEx2 = this.f26762M;
                                com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), new String[]{value}, false, true);
                                it.remove();
                                listO.remove(i11);
                                i11--;
                            }
                        }
                    }
                    i11++;
                }
                if (listO.size() <= 0) {
                    mediaViewHolder.f25261h = true;
                }
            }
        } catch (Throwable unused) {
            p0.b(TAG, "reportPlayPercentageData error");
        }
    }

    private String a(int i7) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, i7);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
        } catch (Throwable unused) {
            p0.b(TAG, "code to string is error");
        }
        return "";
    }

    private String a(List<CampaignEx> list, String str, String str2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray camplistToJson = CampaignEx.parseCamplistToJson(list);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("campaignList", camplistToJson);
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject.put("sdk_info", str2);
                    return jSONObject.toString();
                }
            } catch (Exception e2) {
                p0.b(TAG, e2.getMessage());
            }
        }
        return null;
    }
}
