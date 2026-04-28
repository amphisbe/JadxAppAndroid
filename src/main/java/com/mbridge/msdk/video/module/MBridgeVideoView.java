package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters;
import com.mbridge.msdk.dycreator.baseview.rewardpopview.MBAcquireRewardPopView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView;
import com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.dialog.MBAlertDialog;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import v7.AbstractC4530b;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeVideoView extends MBridgeBaseView implements com.mbridge.msdk.video.signal.j {

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private static int f29771R0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private static int f29772S0 = 0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private static int f29773T0 = 0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private static int f29774U0 = 0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private static int f29775V0 = 0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private static boolean f29776W0 = false;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private static long f29777X0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f29778A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f29779A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private FrameLayout f29780B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f29781B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private MBridgeClickCTAView f29782C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f29783C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.factory.b f29784D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private AcquireRewardPopViewParameters f29785D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f29786E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private MBAcquireRewardPopView f29787E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f29788F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f29789F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private RelativeLayout f29790G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private RelativeLayout f29791G0;
    private boolean H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private CollapsibleWebView f29792H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f29793I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private RelativeLayout f29794I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f29795J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f29796J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private String f29797K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private int f29798K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f29799L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f29800L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f29801M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private boolean f29802M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f29803N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private w f29804N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private MBAlertDialog f29805O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private boolean f29806O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private com.mbridge.msdk.widget.dialog.b f29807P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private Runnable f29808P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private String f29809Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private final Runnable f29810Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private double f29811R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private double f29812S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f29813T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f29814U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f29815V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f29816W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f29817a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f29818b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f29819c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f29820d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f29821e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f29822f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f29823g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f29824h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private AbstractC4530b f29825i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private w7.b f29826j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private String f29827k0;
    private int l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f29828m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f29829m0;
    public List<CampaignEx> mCampOrderViewData;
    public int mCampaignSize;
    public int mCurrPlayNum;
    public int mCurrentPlayProgressTime;
    public int mMuteSwitch;
    public PlayerView mPlayerView;
    public SoundImageView mSoundImageView;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f29830n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f29831n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f29832o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f29833o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f29834p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f29835p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ProgressBar f29836q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f29837q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private FeedBackButton f29838r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f29839r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f29840s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f29841s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MBridgeSegmentsProgressBar f29842t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f29843t0;
    public TextView tvFlag;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.mbridge.msdk.video.module.listener.a f29844u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f29845u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private u f29846v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f29847v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f29848w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f29849w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.a f29850x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private AlphaAnimation f29851x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.f f29852y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private MBridgeBaitClickView f29853y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f29854z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f29855z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeVideoView.this.f29820d0 = true;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f29857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f29858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f29859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f29860d;

        public b(int i7, int i9, int i10, int i11) {
            this.f29857a = i7;
            this.f29858b = i9;
            this.f29859c = i10;
            this.f29860d = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeVideoView.this.f29832o == null) {
                return;
            }
            MBridgeVideoView.this.f29832o.setVisibility(0);
            CampaignEx campaignEx = MBridgeVideoView.this.f29586b;
            if (campaignEx == null || campaignEx.getAdSpaceT() == 2) {
                return;
            }
            MBridgeVideoView.this.f29832o.setPadding(this.f29857a, this.f29858b, this.f29859c, this.f29860d);
            MBridgeVideoView.this.f29832o.startAnimation(MBridgeVideoView.this.f29851x0);
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bitmap f29863a;

            /* JADX INFO: renamed from: com.mbridge.msdk.video.module.MBridgeVideoView$c$a$a, reason: collision with other inner class name */
            public class RunnableC0297a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Bitmap f29865a;

                public RunnableC0297a(Bitmap bitmap) {
                    this.f29865a = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    MBridgeVideoView.this.f29834p.setVisibility(0);
                    MBridgeVideoView.this.f29834p.setImageBitmap(this.f29865a);
                }
            }

            public a(Bitmap bitmap) {
                this.f29863a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    MBridgeVideoView.this.f29834p.post(new RunnableC0297a(z.a(this.f29863a, 10)));
                } catch (Exception e2) {
                    p0.b(MBridgeBaseView.TAG, e2.getMessage());
                }
            }
        }

        public c() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            p0.b(MBridgeBaseView.TAG, str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap != null) {
                try {
                    if (bitmap.isRecycled() || MBridgeVideoView.this.f29834p == null) {
                        return;
                    }
                    com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new a(bitmap));
                } catch (Throwable th) {
                    p0.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
        }
    }

    public class d implements CollapsibleWebView.e {
        public d() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.e
        public void a(View view, Map<String, String> map) {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.e
        public void b(View view, Map<String, String> map) {
            String str;
            String str2;
            str = "";
            if (map != null) {
                String str3 = map.get("url");
                str = str3 != null ? str3 : "";
                str2 = map.get("description");
            } else {
                str2 = "";
            }
            a(str, str2);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.e
        public void a(View view, String str) {
            JSONObject jSONObject;
            if (MBridgeVideoView.this.f29796J0) {
                return;
            }
            MBridgeVideoView.this.f29796J0 = true;
            if (MBridgeVideoView.this.f29791G0 != null && MBridgeVideoView.this.f29791G0.getVisibility() != 0) {
                MBridgeVideoView.this.f29791G0.setVisibility(0);
            }
            Context context = MBridgeVideoView.this.getContext();
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.click.a.a(context, mBridgeVideoView.f29586b, mBridgeVideoView.getUnitId(), MBridgeVideoView.this.f29586b.getNoticeUrl(), true, false, com.mbridge.msdk.click.retry.a.f24563o);
            try {
                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                new com.mbridge.msdk.click.a(mBridgeVideoView2.f29585a, mBridgeVideoView2.f29809Q).c(MBridgeVideoView.this.f29586b);
            } catch (Exception unused) {
            }
            com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), MBridgeVideoView.this.f29586b);
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("result", 1);
            if (MBridgeVideoView.this.f29844u != null) {
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException e2) {
                    e = e2;
                    jSONObject = null;
                }
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.a(0));
                } catch (JSONException e10) {
                    e = e10;
                    e.printStackTrace();
                }
                MBridgeVideoView.this.f29844u.a(131, jSONObject);
                MBridgeVideoView.this.f29586b.setClickType(1);
                MBridgeVideoView.this.f29586b.setClickTempSource(1);
                MBridgeVideoView.this.f29586b.setTriggerClickSource(2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000149", MBridgeVideoView.this.f29586b);
                eVar.a("type", 9);
                ArrayList arrayList = new ArrayList();
                arrayList.add("web_view");
                eVar.a("click_path", arrayList.toString());
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000150", MBridgeVideoView.this.f29586b, eVar);
            }
            eVar.a("url", str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", MBridgeVideoView.this.f29586b, eVar);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CollapsibleWebView.e
        public void b(View view, String str) {
            a(str, "timeout");
        }

        private void a(String str, String str2) {
            if (MBridgeVideoView.this.f29796J0) {
                return;
            }
            MBridgeVideoView.this.f29796J0 = true;
            if (str == null) {
                str = "";
            }
            if (MBridgeVideoView.this.f29791G0 != null && MBridgeVideoView.this.f29791G0.getVisibility() == 0) {
                MBridgeVideoView.this.f29791G0.setVisibility(8);
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("result", 2);
            eVar.a("url", str);
            eVar.a("reason", str2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_render", MBridgeVideoView.this.f29586b, eVar);
        }
    }

    public class e extends WebViewClient {
        public e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            p0.b(MBridgeBaseView.TAG, "WebView called onRenderProcessGone");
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
                    p0.b(MBridgeBaseView.TAG, th.getMessage());
                }
            }
            return true;
        }
    }

    public class f implements CommonWebView.h {
        public f() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.h
        public void a() {
            if (MBridgeVideoView.this.f29794I0 != null) {
                MBridgeVideoView.this.f29794I0.setVisibility(0);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(NotificationCompat.CATEGORY_STATUS, 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_zoom", MBridgeVideoView.this.f29586b, eVar);
            }
            if (MBridgeVideoView.this.f29792H0 != null) {
                MBridgeVideoView.this.f29792H0.setCustomizedToolBarMarginWidthPixel(0, 0, 0, 0);
            }
            MBridgeVideoView.this.p();
        }
    }

    public class g implements CommonWebView.h {
        public g() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.commonwebview.CommonWebView.h
        public void a() {
            if (MBridgeVideoView.this.f29794I0 != null) {
                MBridgeVideoView.this.f29794I0.setVisibility(8);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(NotificationCompat.CATEGORY_STATUS, 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_webview_zoom", MBridgeVideoView.this.f29586b, eVar);
            }
            if (MBridgeVideoView.this.f29792H0 != null) {
                MBridgeVideoView.this.f29792H0.setCustomizedToolBarMarginWidthPixel(0, MBridgeVideoView.this.f29798K0, 0, 0);
            }
            MBridgeVideoView.this.o();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeVideoView.this.f29794I0 != null) {
                MBridgeVideoView.this.f29794I0.setVisibility(0);
            }
            if (MBridgeVideoView.this.f29791G0 != null) {
                MBridgeVideoView.this.f29791G0.setVisibility(8);
            }
            if (MBridgeVideoView.this.f29841s0) {
                return;
            }
            MBridgeVideoView.this.p();
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            if (mBridgeVideoView.notifyListener != null) {
                mBridgeVideoView.f29586b.setTriggerClickSource(2);
                MBridgeVideoView.this.b("bait_click_clicked");
            }
        }
    }

    public class j implements AcquireRewardPopViewBehaviourListener {
        public j() {
        }

        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
        public void onOutOfContentClicked(float f5, float f10) {
            if (MBridgeVideoView.this.f29844u != null) {
                MBridgeVideoView.this.f29844u.a(105, "");
            }
        }

        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
        public void onReceivedFail(String str) {
            MBridgeVideoView.this.f29795J = false;
            if (com.mbridge.msdk.util.b.b()) {
                MBridgeVideoView.this.setCover(false);
            }
            MBridgeVideoView.this.p();
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView.f29586b, mBridgeVideoView.f29809Q, MBridgeVideoView.this.f29855z0, 2, str);
        }

        @Override // com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewBehaviourListener
        public void onReceivedSuccess(int i7) {
            MBridgeVideoView.this.f29795J = false;
            if (com.mbridge.msdk.util.b.b()) {
                MBridgeVideoView.this.setCover(false);
            }
            int videoCompleteTime = MBridgeVideoView.this.getVideoCompleteTime() - i7;
            MBridgeVideoView.this.f29586b.setVideoCompleteTime(videoCompleteTime);
            MBridgeVideoView.this.p();
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
            if (aVar != null) {
                aVar.a(130, Integer.valueOf(videoCompleteTime));
            }
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView.f29586b, mBridgeVideoView.f29809Q, MBridgeVideoView.this.f29855z0, 1, "");
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeVideoView.this.f29780B != null) {
                MBridgeVideoView.this.f29780B.setVisibility(8);
            }
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeVideoView.this.f29779A0 <= 0) {
                MBridgeVideoView.this.showRewardPopView();
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                mBridgeVideoView.removeCallbacks(mBridgeVideoView.f29810Q0);
            } else {
                MBridgeVideoView.W(MBridgeVideoView.this);
                MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                mBridgeVideoView2.postDelayed(mBridgeVideoView2.f29810Q0, 1000L);
            }
        }
    }

    public class n implements PlayerView.OnPlayerViewVisibleListener {
        public n() {
        }

        @Override // com.mbridge.msdk.playercommon.PlayerView.OnPlayerViewVisibleListener
        public void playerViewVisibleCallback() {
            if (MBridgeVideoView.this.f29848w) {
                return;
            }
            MBridgeVideoView.this.f29848w = true;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            if (mBridgeVideoView.notifyListener == null || mBridgeVideoView.f29846v == null) {
                return;
            }
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            mBridgeVideoView2.notifyListener.a(20, mBridgeVideoView2.f29846v);
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeVideoView.this.notifyListener != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                MBridgeVideoView.this.f29586b.setClickTempSource(1);
                MBridgeVideoView.this.f29586b.setTriggerClickSource(2);
                MBridgeVideoView.this.notifyListener.a(1, jSONObject);
            }
            if (MBridgeVideoView.this.f29826j0 != null) {
                try {
                    MBridgeVideoView.this.f29826j0.a();
                    p0.a("omsdk", "play video view:  click");
                } catch (Exception e10) {
                    p0.b("omsdk", e10.getMessage());
                }
            }
            MBridgeVideoView.this.setCTALayoutVisibleOrGone();
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoView.this.f29586b.setClickTempSource(1);
            MBridgeVideoView.this.f29586b.setTriggerClickSource(2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_player_click", MBridgeVideoView.this.f29586b);
            if (MBridgeVideoView.this.notifyListener != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.j, MBridgeVideoView.this.mPlayerView.buildH5JsonObject(0));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                MBridgeVideoView.this.notifyListener.a(1, jSONObject);
            }
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            Integer num = 2;
            PlayerView playerView = MBridgeVideoView.this.mPlayerView;
            if (playerView != null) {
                eVar.a("mute_state", Boolean.valueOf(playerView.isSilent()));
                if (MBridgeVideoView.this.mPlayerView.isSilent()) {
                    num = 1;
                }
            }
            if (num.intValue() == 1) {
                MBridgeVideoView.this.mMuteSwitch = 2;
            } else {
                MBridgeVideoView.this.mMuteSwitch = 1;
            }
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
            if (aVar != null) {
                aVar.a(5, num);
            }
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_sound_click", MBridgeVideoView.this.f29586b, eVar);
        }
    }

    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000148", MBridgeVideoView.this.f29586b, eVar);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
            if (!MBridgeVideoView.this.f29823g0) {
                CampaignEx campaignEx = MBridgeVideoView.this.f29586b;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || MBridgeVideoView.this.f29586b.getRewardTemplateMode().f() != 5002010 || !MBridgeVideoView.this.f29841s0) {
                    MBridgeVideoView.this.y();
                    return;
                }
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                if (mBridgeVideoView.notifyListener != null) {
                    mBridgeVideoView.f29800L0 = true;
                    MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
                    mBridgeVideoView2.notifyListener.a(2, mBridgeVideoView2.c(mBridgeVideoView2.f29841s0));
                    return;
                }
                return;
            }
            MBridgeVideoView.this.f29847v0 = true;
            CampaignEx campaignEx2 = MBridgeVideoView.this.f29586b;
            if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && MBridgeVideoView.this.f29586b.getRewardTemplateMode().f() == 5002010 && MBridgeVideoView.this.f29841s0) {
                MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                if (mBridgeVideoView3.notifyListener != null) {
                    mBridgeVideoView3.f29800L0 = true;
                    MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                    mBridgeVideoView4.notifyListener.a(2, mBridgeVideoView4.c(mBridgeVideoView4.f29841s0));
                    return;
                }
                return;
            }
            if (MBridgeVideoView.this.f29839r0) {
                MBridgeVideoView.this.y();
                return;
            }
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
            if (aVar != null) {
                aVar.a(123, "");
            }
        }
    }

    public class s implements com.mbridge.msdk.widget.dialog.b {
        public s() {
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            MBridgeVideoView.this.f29793I = false;
            MBridgeVideoView.this.f29837q0 = true;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.f29793I);
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView2.f29585a, mBridgeVideoView2.f29586b, mBridgeVideoView2.f29827k0, MBridgeVideoView.this.f29809Q, 1, 1, 1);
            if (MBridgeVideoView.this.f29823g0 && MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                MBridgeVideoView mBridgeVideoView3 = MBridgeVideoView.this;
                if (mBridgeVideoView3.notifyListener != null) {
                    mBridgeVideoView3.f29800L0 = true;
                    MBridgeVideoView mBridgeVideoView4 = MBridgeVideoView.this;
                    mBridgeVideoView4.notifyListener.a(2, mBridgeVideoView4.c(mBridgeVideoView4.f29841s0));
                    return;
                }
                return;
            }
            if (MBridgeVideoView.this.f29823g0 && MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.f25459I) {
                MBridgeVideoView.this.p();
                return;
            }
            MBridgeVideoView mBridgeVideoView5 = MBridgeVideoView.this;
            if (mBridgeVideoView5.notifyListener != null) {
                mBridgeVideoView5.f29800L0 = true;
                MBridgeVideoView.this.notifyListener.a(2, "");
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            MBridgeVideoView.this.f29793I = false;
            MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
            mBridgeVideoView.setShowingAlertViewCover(mBridgeVideoView.f29793I);
            if (MBridgeVideoView.this.f29823g0 && (MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.f25459I || MBridgeVideoView.this.l0 == com.mbridge.msdk.foundation.same.a.H)) {
                MBridgeVideoView.this.f29835p0 = true;
                com.mbridge.msdk.video.module.listener.a aVar = MBridgeVideoView.this.notifyListener;
                if (aVar != null) {
                    aVar.a(124, "");
                }
                MBridgeVideoView.this.f29845u0 = true;
                MBridgeVideoView.this.gonePlayingCloseView();
            }
            MBridgeVideoView.this.p();
            MBridgeVideoView mBridgeVideoView2 = MBridgeVideoView.this;
            com.mbridge.msdk.foundation.same.report.j.a(mBridgeVideoView2.f29585a, mBridgeVideoView2.f29586b, mBridgeVideoView2.f29827k0, MBridgeVideoView.this.f29809Q, 1, 0, 1);
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
        }
    }

    public class t implements com.mbridge.msdk.foundation.feedback.a {
        public t() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            MBridgeVideoView.this.o();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            MBridgeVideoView.this.p();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            MBridgeVideoView.this.p();
        }
    }

    public interface u {
        void a();
    }

    public static class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29890c;

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ProgressData{curPlayPosition=");
            sb2.append(this.f29888a);
            sb2.append(", allDuration=");
            return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f29889b, '}');
        }
    }

    public static final class w extends DefaultVideoPlayerStatusListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeVideoView f29891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f29894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f29895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private w7.b f29896f;
        private boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f29900l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private CampaignEx f29901m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f29902n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f29903o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private v f29897g = new v();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f29898h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f29899i = false;
        private boolean j = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f29904p = false;

        public w(MBridgeVideoView mBridgeVideoView) {
            this.f29891a = mBridgeVideoView;
            if (mBridgeVideoView != null) {
                this.f29900l = mBridgeVideoView.getUnitId();
                this.f29901m = mBridgeVideoView.getCampaign();
            }
        }

        private void c() {
            int i7;
            CampaignEx campaignEx;
            String str;
            if (!r0.a().a("h_c_r_w_p_c", false) || (i7 = this.f29902n) == 100 || this.f29903o != 0 || this.f29904p || i7 == 0 || (campaignEx = this.f29901m) == null) {
                return;
            }
            try {
                if (campaignEx.getAdType() == 94 || this.f29901m.getAdType() == 287) {
                    str = this.f29901m.getRequestId() + this.f29901m.getId() + this.f29901m.getVideoUrlEncode();
                } else {
                    str = this.f29901m.getId() + this.f29901m.getVideoUrlEncode() + this.f29901m.getBidToken();
                }
                com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f29900l, str);
                if (aVarA != null) {
                    aVarA.v();
                    this.f29904p = true;
                    if (MBridgeConstans.DEBUG) {
                        p0.b("DefaultVideoPlayerStatusListener", "CDRate is : 0  and start download when player create!");
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b("DefaultVideoPlayerStatusListener", e2.getMessage());
                }
            }
        }

        private void e() {
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            if (mBridgeVideoView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mBridgeVideoView.f29828m.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = N.a(25.0f);
                this.f29891a.f29828m.setLayoutParams(layoutParams);
            }
            int iA = N.a(5.0f);
            this.f29891a.f29828m.setPadding(iA, 0, iA, 0);
        }

        public int b() {
            return this.f29894d;
        }

        public void d() {
            this.f29891a = null;
            boolean unused = MBridgeVideoView.f29776W0 = false;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                w7.b bVar = this.f29896f;
                if (bVar != null) {
                    v7.i iVar = bVar.f38561a;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("bufferFinish", null);
                    p0.a("omsdk", "play:  videoEvents.bufferFinish()");
                }
                this.f29891a.notifyListener.a(14, "");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                if (this.f29896f != null) {
                    p0.a("omsdk", "play:  videoEvents.bufferStart()");
                    v7.i iVar = this.f29896f.f38561a;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("bufferStart", null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onBufferingTimeOut(String str) {
            try {
                this.f29891a.notifyListener.a(13, "");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayCompleted() {
            MBridgeVideoView mBridgeVideoView;
            super.onPlayCompleted();
            this.f29891a.f29841s0 = true;
            CampaignEx campaignEx = this.f29901m;
            if (campaignEx != null) {
                if (this.k && campaignEx.getRewardTemplateMode() != null && this.f29901m.getRewardTemplateMode().f() == 5002010) {
                    this.f29891a.f29828m.setText("0");
                } else {
                    this.f29891a.f29828m.setText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                }
                this.f29901m.setVideoPlayProgress(100);
                if (this.f29901m.getAdSpaceT() == 2) {
                    this.f29891a.f29830n.setVisibility(4);
                    if (this.f29891a.f29838r != null) {
                        this.f29891a.f29838r.setClickable(false);
                    }
                    SoundImageView soundImageView = this.f29891a.mSoundImageView;
                    if (soundImageView != null) {
                        soundImageView.setClickable(false);
                    }
                }
            } else {
                this.f29891a.f29828m.setText("0");
            }
            w7.b bVar = this.f29896f;
            if (bVar != null) {
                v7.i iVar = bVar.f38561a;
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, null);
                p0.a("omsdk", "play:  videoEvents.complete()");
            }
            this.f29891a.mPlayerView.setClickable(false);
            String strC = this.f29891a.c(true);
            CampaignEx campaignEx2 = this.f29901m;
            if (campaignEx2 != null && campaignEx2.getRewardTemplateMode() != null && this.f29901m.getRewardTemplateMode().f() == 5002010) {
                this.f29891a.x();
            }
            CampaignEx campaignEx3 = this.f29901m;
            if (campaignEx3 != null && campaignEx3.getDynamicTempCode() == 5 && (mBridgeVideoView = this.f29891a) != null && mBridgeVideoView.f29850x != null) {
                MBridgeVideoView mBridgeVideoView2 = this.f29891a;
                if (mBridgeVideoView2.mCampaignSize > mBridgeVideoView2.mCurrPlayNum) {
                    HashMap map = new HashMap();
                    map.put("position", Integer.valueOf(this.f29891a.mCurrPlayNum));
                    int i7 = this.f29891a.mMuteSwitch;
                    if (i7 != 0) {
                        map.put("mute", Integer.valueOf(i7));
                    }
                    this.f29891a.f29850x.a(map);
                    return;
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.f29891a;
            if (mBridgeVideoView3 != null) {
                mBridgeVideoView3.notifyListener.a(121, "");
                this.f29891a.notifyListener.a(11, strC);
            }
            int i9 = this.f29893c;
            this.f29892b = i9;
            this.f29891a.mCurrentPlayProgressTime = i9;
            boolean unused = MBridgeVideoView.f29776W0 = true;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayError(String str) {
            N.B("errorStr", str, "DefaultVideoPlayerStatusListener");
            super.onPlayError(str);
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.notifyListener.a(12, str);
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayProgress(int i7, int i9) {
            CampaignEx campaignEx;
            int videoCompleteTime;
            super.onPlayProgress(i7, i9);
            if (MBridgeVideoView.f29777X0 == 0) {
                long unused = MBridgeVideoView.f29777X0 = System.currentTimeMillis();
            }
            if (!this.f29891a.f29802M0 && this.f29891a.f29852y != null) {
                this.f29891a.f29802M0 = true;
                this.f29891a.f29852y.a();
            }
            if (this.f29891a.f29589e) {
                CampaignEx campaignEx2 = this.f29901m;
                if (campaignEx2 != null) {
                    videoCompleteTime = campaignEx2.getVideoCompleteTime();
                    if (videoCompleteTime <= 0) {
                        videoCompleteTime = i9;
                    }
                    com.mbridge.msdk.foundation.feedback.b.b().b(this.f29901m.getCampaignUnitId() + "_1", i7);
                } else {
                    videoCompleteTime = 0;
                }
                CampaignEx campaignEx3 = this.f29901m;
                if (campaignEx3 != null && campaignEx3.isDynamicView() && this.f29901m.getDynamicTempCode() == 5) {
                    try {
                        b(videoCompleteTime, this.f29891a.f29854z, i7);
                    } catch (Exception e2) {
                        p0.b("DefaultVideoPlayerStatusListener", e2.getMessage());
                    }
                } else {
                    a(videoCompleteTime, i9, i7);
                    this.f29897g.f29888a = i7;
                }
            }
            this.f29893c = i9;
            v vVar = this.f29897g;
            vVar.f29889b = i9;
            vVar.f29890c = this.f29891a.f29845u0;
            this.f29892b = i7;
            if (this.f29891a.f29840s != null) {
                this.f29891a.f29840s.setTag("" + this.f29892b);
            }
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            mBridgeVideoView.mCurrentPlayProgressTime = i7;
            mBridgeVideoView.notifyListener.a(15, this.f29897g);
            w7.b bVar = this.f29896f;
            if (bVar != null) {
                int i10 = (i7 * 100) / i9;
                int i11 = ((i7 + 1) * 100) / i9;
                v7.i iVar = bVar.f38561a;
                if (i10 <= 25 && 25 < i11 && !this.f29898h) {
                    this.f29898h = true;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("firstQuartile", null);
                    p0.a("omsdk", "play:  videoEvents.firstQuartile()");
                } else if (i10 <= 50 && 50 < i11 && !this.f29899i) {
                    this.f29899i = true;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT, null);
                    p0.a("omsdk", "play:  videoEvents.midpoint()");
                } else if (i10 <= 75 && 75 < i11 && !this.j) {
                    this.j = true;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("thirdQuartile", null);
                    p0.a("omsdk", "play:  videoEvents.thirdQuartile()");
                }
            }
            if (this.f29891a.f29823g0 && !this.f29891a.f29833o0 && this.f29891a.l0 == com.mbridge.msdk.foundation.same.a.f25459I) {
                this.f29891a.y();
            }
            try {
                MBridgeVideoView mBridgeVideoView2 = this.f29891a;
                if (mBridgeVideoView2 != null && mBridgeVideoView2.f29842t != null) {
                    int i12 = (i7 * 100) / i9;
                    this.f29891a.f29842t.setProgress(i12, this.f29891a.mCurrPlayNum - 1);
                    this.f29901m.setVideoPlayProgress(i12);
                }
                MBridgeVideoView mBridgeVideoView3 = this.f29891a;
                if (mBridgeVideoView3 != null) {
                    int i13 = mBridgeVideoView3.f29788F != -5 ? this.f29891a.f29788F : this.f29891a.f29786E;
                    if (i13 != -1 && i7 == i13 && (campaignEx = this.f29891a.f29586b) != null && campaignEx.isDynamicView()) {
                        this.f29891a.setCTALayoutVisibleOrGone();
                    }
                }
            } catch (Throwable th) {
                p0.b("DefaultVideoPlayerStatusListener", th.getMessage());
            }
            a(i7, i9);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public void onPlayStarted(int i7) {
            PlayerView playerView;
            CampaignEx campaignEx;
            super.onPlayStarted(i7);
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.g();
            }
            if (!this.f29895e) {
                MBridgeVideoView mBridgeVideoView2 = this.f29891a;
                if (mBridgeVideoView2 != null) {
                    mBridgeVideoView2.f29778A = true;
                    this.f29891a.notifyListener.a(10, this.f29897g);
                }
                this.f29895e = true;
            }
            this.f29894d = i7;
            CampaignEx campaignEx2 = this.f29901m;
            if (campaignEx2 != null) {
                int videoCompleteTime = campaignEx2.getVideoCompleteTime();
                if (videoCompleteTime <= 0) {
                    videoCompleteTime = i7;
                }
                if (this.f29901m.isDynamicView()) {
                    b(videoCompleteTime);
                } else {
                    a(videoCompleteTime);
                }
            }
            MBridgeVideoView mBridgeVideoView3 = this.f29891a;
            if (mBridgeVideoView3 != null && mBridgeVideoView3.f29836q != null) {
                this.f29891a.f29836q.setMax(i7);
            }
            MBridgeVideoView mBridgeVideoView4 = this.f29891a;
            if (mBridgeVideoView4 != null && mBridgeVideoView4.f29832o != null && (campaignEx = this.f29901m) != null && campaignEx.getAdSpaceT() == 2) {
                this.f29891a.f29832o.setVisibility(0);
            }
            MBridgeVideoView mBridgeVideoView5 = this.f29891a;
            if (mBridgeVideoView5 != null && mBridgeVideoView5.f29828m != null && this.f29891a.f29828m.getVisibility() == 0) {
                this.f29891a.f();
            }
            boolean unused = MBridgeVideoView.f29776W0 = false;
            if (this.f29891a != null && this.f29901m.isDynamicView()) {
                if (this.f29891a.f29788F != -5) {
                    if (this.f29891a.f29788F == 0) {
                        this.f29891a.setCTALayoutVisibleOrGone();
                    }
                } else if (this.f29891a.f29786E == 0) {
                    this.f29891a.setCTALayoutVisibleOrGone();
                }
            }
            MBridgeVideoView mBridgeVideoView6 = this.f29891a;
            if (mBridgeVideoView6 != null) {
                mBridgeVideoView6.showMoreOfferInPlayTemplate();
                this.f29891a.showBaitClickView();
                this.f29891a.q();
            }
            if (this.f29896f != null) {
                try {
                    MBridgeVideoView mBridgeVideoView7 = this.f29891a;
                    this.f29896f.d(i7, (mBridgeVideoView7 == null || (playerView = mBridgeVideoView7.mPlayerView) == null) ? 0.0f : playerView.getVolume());
                    p0.a("omsdk", "play video view:  videoEvents.start");
                } catch (Exception e2) {
                    p0.b("omsdk", e2.getMessage());
                }
            }
        }

        public void a(CampaignEx campaignEx) {
            this.f29901m = campaignEx;
        }

        public void b(int i7, int i9) {
            this.f29902n = i7;
            this.f29903o = i9;
            c();
        }

        public void a(boolean z3) {
            this.k = z3;
        }

        public void a(String str) {
            this.f29900l = str;
        }

        private void b(int i7) {
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            if (mBridgeVideoView == null || mBridgeVideoView.f29828m == null) {
                return;
            }
            String str = "mbridge_reward_video_time_count_num_bg";
            if (this.f29901m.getDynamicTempCode() == 5) {
                MBridgeVideoView mBridgeVideoView2 = this.f29891a;
                if (mBridgeVideoView2.mCurrPlayNum > 1 && i7 <= 0) {
                    mBridgeVideoView2.f29828m.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                    e();
                    return;
                }
            }
            if (i7 > 0) {
                if (!this.k || this.f29901m.getDynamicTempCode() == 5) {
                    e();
                }
            } else {
                str = "mbridge_reward_shape_progress";
            }
            CampaignEx campaignEx = this.f29901m;
            if (campaignEx != null && campaignEx.getUseSkipTime() == 1 && this.k) {
                e();
            }
            this.f29891a.f29828m.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, "drawable"));
        }

        public int a() {
            return this.f29892b;
        }

        private void a(int i7) {
            if (i7 > 0) {
                this.f29891a.f29828m.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_time_count_num_bg", "drawable"));
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, N.a(30.0f));
                int iA = N.a(5.0f);
                layoutParams.addRule(1, h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_native_endcard_feed_btn", "id"));
                layoutParams.setMargins(iA, 0, 0, 0);
                this.f29891a.f29828m.setPadding(iA, 0, iA, 0);
                this.f29891a.f29828m.setLayoutParams(layoutParams);
                return;
            }
            this.f29891a.f29828m.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_shape_progress", "drawable"));
        }

        private void b(int i7, int i9, int i10) {
            int i11;
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            if (mBridgeVideoView == null) {
                return;
            }
            String strI = (String) mBridgeVideoView.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
            String str = (String) this.f29891a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string"));
            if (i7 >= 0) {
                if (this.f29901m.getUseSkipTime() == 1) {
                    int iMin = Math.min(this.f29891a.f29799L, i7);
                    if (iMin >= i7 || iMin <= 0) {
                        i11 = i7 - i10;
                        if (this.k) {
                            if (i11 <= 0) {
                                this.f29891a.f29828m.setVisibility(4);
                            } else {
                                str = (String) this.f29891a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                            }
                        }
                    } else {
                        i11 = iMin - i10;
                        if (i11 <= 0) {
                            i11 = i7 - i10;
                            if (this.k) {
                                this.f29891a.f29828m.setVisibility(4);
                            }
                        } else {
                            str = (String) this.f29891a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string"));
                        }
                    }
                } else {
                    i11 = i7 - i10;
                }
                if (i11 > 0) {
                    strI = N.i(i11, str);
                }
            } else {
                i11 = i9 - i10;
                if (i11 > 0) {
                    strI = i7 <= 0 ? N.i(i11, "") : N.i(i11, str);
                } else if (i7 <= 0) {
                    strI = "0";
                }
            }
            this.f29897g.f29888a = i10;
            this.f29891a.f29828m.setText(strI);
            if (this.f29891a.f29836q != null && this.f29891a.f29836q.getVisibility() == 0) {
                this.f29891a.f29836q.setProgress(i10);
            }
            if (i11 >= this.f29891a.f29783C0 || this.f29891a.f29787E0 == null || !this.f29891a.f29795J) {
                return;
            }
            this.f29891a.f29787E0.onTimeLessThanReduce(i11);
        }

        private void a(int i7, int i9) {
            int i10;
            String str;
            int i11 = this.f29902n;
            if (i11 == 100 || this.f29904p || i11 == 0) {
                return;
            }
            if (this.f29903o > i11) {
                this.f29903o = i11 / 2;
            }
            int i12 = this.f29903o;
            if (i12 < 0 || i7 < (i10 = (i9 * i12) / 100)) {
                return;
            }
            if (this.f29901m.getAdType() != 94 && this.f29901m.getAdType() != 287) {
                str = this.f29901m.getId() + this.f29901m.getVideoUrlEncode() + this.f29901m.getBidToken();
            } else {
                str = this.f29901m.getRequestId() + this.f29901m.getId() + this.f29901m.getVideoUrlEncode();
            }
            com.mbridge.msdk.videocommon.download.a aVarA = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f29900l, str);
            if (aVarA != null) {
                aVarA.v();
                this.f29904p = true;
                p0.b("DefaultVideoPlayerStatusListener", "CDRate is : " + i10 + " and start download !");
            }
        }

        private void a(int i7, int i9, int i10) {
            String strI;
            MBridgeVideoView mBridgeVideoView = this.f29891a;
            if (mBridgeVideoView == null) {
                return;
            }
            if (this.k) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i9 - i10);
                strI = sb2.toString();
            } else {
                if (i7 > i9) {
                    i7 = i9;
                }
                int i11 = i7 <= 0 ? i9 - i10 : i7 - i10;
                if (i11 <= 0) {
                    i11 = 0;
                    strI = i7 <= 0 ? "0" : (String) mBridgeVideoView.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_complete", "string"));
                } else if (i7 <= 0) {
                    strI = N.i(i11, "");
                } else {
                    strI = i11 + ((String) this.f29891a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left", "string")));
                }
                if (i11 < this.f29891a.f29783C0 && this.f29891a.f29787E0 != null && this.f29891a.f29795J) {
                    this.f29891a.f29787E0.onTimeLessThanReduce(i11);
                }
            }
            CampaignEx campaignEx = this.f29901m;
            if (campaignEx != null && campaignEx.getUseSkipTime() == 1) {
                int iMin = Math.min(this.f29891a.f29799L, i9);
                if (iMin >= i7 || iMin < 0) {
                    int i12 = i7 - i10;
                    if (this.k) {
                        if (i12 > 0) {
                            strI = i12 + ((String) this.f29891a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                        } else if (i12 == 0) {
                            this.f29891a.f29828m.setVisibility(4);
                        }
                    }
                } else {
                    int i13 = iMin - i10;
                    if (i13 > 0) {
                        strI = i13 + ((String) this.f29891a.getContext().getResources().getText(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_video_view_reward_time_left_skip_time", "string")));
                    } else if (this.k && i13 == 0) {
                        this.f29891a.f29828m.setVisibility(4);
                    }
                }
            }
            this.f29891a.f29828m.setText(strI);
            if (this.f29891a.f29836q == null || this.f29891a.f29836q.getVisibility() != 0) {
                return;
            }
            this.f29891a.f29836q.setProgress(i10);
        }
    }

    public MBridgeVideoView(Context context) {
        super(context);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.f29848w = false;
        this.f29854z = 0;
        this.H = false;
        this.f29793I = false;
        this.f29795J = false;
        this.f29809Q = "";
        this.f29813T = false;
        this.f29814U = false;
        this.f29815V = false;
        this.f29816W = false;
        this.f29817a0 = false;
        this.f29818b0 = false;
        this.f29819c0 = false;
        this.f29820d0 = false;
        this.f29821e0 = false;
        this.f29823g0 = false;
        this.f29824h0 = 2;
        this.f29833o0 = false;
        this.f29835p0 = false;
        this.f29837q0 = false;
        this.f29839r0 = true;
        this.f29841s0 = false;
        this.f29843t0 = false;
        this.f29845u0 = false;
        this.f29847v0 = false;
        this.f29849w0 = false;
        this.f29855z0 = 0;
        this.f29779A0 = 5;
        this.f29781B0 = 5;
        this.f29783C0 = 5;
        this.f29789F0 = false;
        this.f29796J0 = false;
        this.f29798K0 = 0;
        this.f29800L0 = false;
        this.f29802M0 = false;
        this.f29804N0 = new w(this);
        this.f29806O0 = false;
        this.f29808P0 = new k();
        this.f29810Q0 = new m();
    }

    public static /* synthetic */ int W(MBridgeVideoView mBridgeVideoView) {
        int i7 = mBridgeVideoView.f29779A0;
        mBridgeVideoView.f29779A0 = i7 - 1;
        return i7;
    }

    private int getCDRate() {
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29809Q, false).g();
    }

    private int getVideoAllDuration() {
        try {
            w wVar = this.f29804N0;
            int iB = wVar != null ? wVar.b() : 0;
            return iB == 0 ? this.f29586b.getVideoLength() : iB;
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVideoCompleteTime() {
        int videoCompleteTime = 0;
        try {
            int videoAllDuration = getVideoAllDuration();
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null) {
                return videoAllDuration;
            }
            videoCompleteTime = campaignEx.getVideoCompleteTime();
            if (this.f29586b.getDynamicTempCode() != 5 && videoCompleteTime > videoAllDuration) {
                videoCompleteTime = videoAllDuration;
            }
            if (videoCompleteTime <= 0) {
                return videoAllDuration;
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
        return videoCompleteTime;
    }

    private void setBlurBackgroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, new c());
    }

    private void setPlayerViewRadius(int i7) {
        if (i7 > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(u0.a(getContext(), i7));
            gradientDrawable.setColor(-1);
            gradientDrawable.setStroke(1, 0);
            setBackground(gradientDrawable);
            this.mPlayerView.setBackground(gradientDrawable);
            setClipToOutline(true);
            this.mPlayerView.setClipToOutline(true);
        }
    }

    private void t() {
    }

    public void addCTAView() {
        if (this.f29780B == null) {
            return;
        }
        if (this.f29782C == null) {
            MBridgeClickCTAView mBridgeClickCTAView = new MBridgeClickCTAView(getContext());
            this.f29782C = mBridgeClickCTAView;
            mBridgeClickCTAView.setCampaign(this.f29586b);
            this.f29782C.setUnitId(this.f29809Q);
            com.mbridge.msdk.video.module.listener.a aVar = this.f29844u;
            if (aVar != null) {
                this.f29782C.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.i(aVar));
            }
            this.f29782C.preLoadData(this.f29784D);
        }
        this.f29780B.addView(this.f29782C);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void alertWebViewShowed() {
        this.f29793I = true;
        setShowingAlertViewCover(true);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void closeVideoOperate(int i7, int i9) {
        if (i7 == 1) {
            this.f29847v0 = true;
            if (getVisibility() == 0) {
                y();
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000148", this.f29586b, eVar);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f29586b);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
        if (i9 == 1) {
            gonePlayingCloseView();
        } else if (i9 == 2) {
            if (this.f29845u0 && getVisibility() == 0) {
                return;
            }
            x();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
        this.f29813T = true;
        showVideoLocation(0, 0, u0.g(this.f29585a), u0.f(this.f29585a), 0, 0, 0, 0, 0);
        videoOperate(1);
        if (this.f29799L == 0) {
            closeVideoOperate(-1, 2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void dismissAllAlert() {
        MBAlertDialog mBAlertDialog = this.f29805O;
        if (mBAlertDialog != null) {
            mBAlertDialog.dismiss();
        }
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null) {
            aVar.a(125, "");
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewHeight() {
        return f29775V0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewLeft() {
        return f29773T0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewRadius() {
        return f29771R0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewTop() {
        return f29772S0;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public int getBorderViewWidth() {
        return f29774U0;
    }

    public int getBufferTimeout() {
        return this.f29801M;
    }

    public int getCloseAlert() {
        return this.f29803N;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public String getCurrentProgress() {
        try {
            int iA = this.f29804N0.a();
            CampaignEx campaignEx = this.f29586b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, a(iA, videoLength));
            jSONObject.put("time", iA);
            jSONObject.put("duration", videoLength + "");
            return jSONObject.toString();
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            return JsonUtils.EMPTY_JSON;
        }
    }

    public int getMute() {
        return this.f29824h0;
    }

    public String getPlayURL() {
        return this.f29797K;
    }

    public String getUnitId() {
        return this.f29809Q;
    }

    public int getVideoSkipTime() {
        return this.f29799L;
    }

    public void gonePlayingCloseView() {
        if (this.f29589e && this.f29830n.getVisibility() != 8) {
            this.f29830n.setVisibility(8);
            this.f29817a0 = false;
        }
        i();
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void hideAlertView(int i7) {
        if (this.f29793I) {
            this.f29793I = false;
            this.f29833o0 = true;
            setShowingAlertViewCover(false);
            com.mbridge.msdk.foundation.same.report.j.a(this.f29585a, this.f29586b, com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29809Q, false).c(), this.f29809Q, 1, i7, 1);
            if (i7 == 0) {
                p();
                if (this.f29823g0) {
                    int i9 = this.l0;
                    if (i9 == com.mbridge.msdk.foundation.same.a.f25459I || i9 == com.mbridge.msdk.foundation.same.a.H) {
                        this.f29835p0 = true;
                        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
                        if (aVar != null) {
                            aVar.a(124, "");
                        }
                        CampaignEx campaignEx = this.f29586b;
                        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f29586b.getRewardTemplateMode().f() == 5002010) {
                            x();
                            return;
                        } else {
                            this.f29845u0 = true;
                            gonePlayingCloseView();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            this.f29837q0 = true;
            boolean z3 = this.f29823g0;
            if (z3 && this.l0 == com.mbridge.msdk.foundation.same.a.f25459I) {
                p();
                return;
            }
            if (z3 && this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                com.mbridge.msdk.video.module.listener.a aVar2 = this.notifyListener;
                if (aVar2 != null) {
                    this.f29800L0 = true;
                    aVar2.a(2, c(this.f29841s0));
                    return;
                }
                return;
            }
            com.mbridge.msdk.video.module.listener.a aVar3 = this.notifyListener;
            if (aVar3 != null) {
                this.f29800L0 = true;
                aVar3.a(2, "");
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    @Override // com.mbridge.msdk.video.signal.j
    public boolean isH5Canvas() {
        return getLayoutParams().height < u0.f(this.f29585a.getApplicationContext());
    }

    public boolean isInstDialogShowing() {
        return this.f29789F0;
    }

    public boolean isMiniCardShowing() {
        return this.f29816W;
    }

    public boolean isRewardPopViewShowing() {
        return this.f29795J;
    }

    public boolean isShowingAlertView() {
        return this.f29793I;
    }

    public boolean isShowingTransparent() {
        return this.f29821e0;
    }

    public boolean isfront() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return false;
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int childCount = viewGroup.getChildCount();
        int i7 = iIndexOfChild + 1;
        boolean z3 = false;
        while (i7 <= childCount - 1) {
            if (viewGroup.getChildAt(i7).getVisibility() == 0 && this.f29816W) {
                return false;
            }
            i7++;
            z3 = true;
        }
        return z3;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void notifyCloseBtn(int i7) {
        if (i7 == 0) {
            this.f29818b0 = true;
            this.f29820d0 = false;
        } else if (i7 == 1) {
            this.f29819c0 = true;
        }
    }

    public void notifyVideoClose() {
        this.f29800L0 = true;
        this.notifyListener.a(2, "");
    }

    public void onActivityPause() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f29787E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onPause();
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityResume() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f29787E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onResume();
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onActivityStop() {
        try {
            MBAcquireRewardPopView mBAcquireRewardPopView = this.f29787E0;
            if (mBAcquireRewardPopView != null) {
                mBAcquireRewardPopView.onStop();
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void onBackPress() {
        boolean z3;
        if (this.f29816W || this.f29793I || this.f29835p0) {
            return;
        }
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f29586b.getRewardTemplateMode().f() == 5002010 && (z3 = this.f29841s0)) {
            com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
            if (aVar != null) {
                this.f29800L0 = true;
                aVar.a(2, c(z3));
                return;
            }
            return;
        }
        if (this.f29817a0) {
            y();
            return;
        }
        boolean z7 = this.f29818b0;
        if (z7 && this.f29819c0) {
            y();
        } else {
            if (z7 || !this.f29820d0) {
                return;
            }
            y();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CampaignEx campaignEx = this.f29586b;
        if ((campaignEx == null || !campaignEx.isDynamicView()) && this.f29589e && this.f29813T) {
            u();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.f29808P0 != null) {
                getHandler().removeCallbacks(this.f29808P0);
            }
            if (this.f29855z0 != 0) {
                removeCallbacks(this.f29810Q0);
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29784D = bVar;
        if (!this.f29589e) {
            com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
            if (aVar != null) {
                aVar.a(12, "MBridgeVideoView initSuccess false");
            }
        } else if (!TextUtils.isEmpty(this.f29797K) && this.f29586b != null) {
            AbstractC4530b abstractC4530b = this.f29825i0;
            if (abstractC4530b != null) {
                abstractC4530b.d(this.mPlayerView);
                SoundImageView soundImageView = this.mSoundImageView;
                v7.e eVar = v7.e.f38322d;
                if (soundImageView != null) {
                    this.f29825i0.a(soundImageView, eVar);
                }
                this.f29825i0.a(this.f29828m, eVar);
                this.f29825i0.a(this.f29830n, v7.e.f38319a);
            }
            k();
            this.mPlayerView.initBufferIngParam(this.f29801M);
            this.mPlayerView.initVFPData(this.f29797K, this.f29586b.getVideoUrlEncode(), this.f29804N0);
            soundOperate(this.f29824h0, -1, null);
        }
        f29776W0 = false;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressBarOperate(int i7) {
        ProgressBar progressBar;
        if (this.f29589e) {
            if (i7 == 1) {
                ProgressBar progressBar2 = this.f29836q;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(8);
                    return;
                }
                return;
            }
            if (i7 != 2 || (progressBar = this.f29836q) == null) {
                return;
            }
            progressBar.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void progressOperate(int i7, int i9) {
        if (this.f29589e) {
            p0.c(MBridgeBaseView.TAG, "progressOperate progress:" + i7);
            CampaignEx campaignEx = this.f29586b;
            int videoLength = campaignEx != null ? campaignEx.getVideoLength() : 0;
            if (i7 > 0 && i7 <= videoLength && this.mPlayerView != null) {
                p0.c(MBridgeBaseView.TAG, "progressOperate progress:" + i7);
                this.mPlayerView.seekTo(i7 * 1000);
            }
            if (i9 == 1) {
                this.f29828m.setVisibility(8);
            } else if (i9 == 2) {
                this.f29828m.setVisibility(0);
            }
            if (this.f29828m.getVisibility() == 0) {
                f();
            }
        }
    }

    public void releasePlayer() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null && !this.f29815V) {
                playerView.release();
                if (!TextUtils.isEmpty(this.f29797K)) {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    long jCurrentTimeMillis = f29777X0;
                    if (jCurrentTimeMillis != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - f29777X0;
                    }
                    eVar.a("duration", Long.valueOf(jCurrentTimeMillis));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f29586b, eVar);
                }
            }
            w wVar = this.f29804N0;
            if (wVar != null) {
                wVar.d();
            }
            if (this.f29844u != null) {
                this.f29844u = null;
            }
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f29825i0 = abstractC4530b;
    }

    public void setBufferTimeout(int i7) {
        this.f29801M = i7;
    }

    public void setCTALayoutVisibleOrGone() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || this.f29780B == null) {
            return;
        }
        if (campaignEx.getRewardTemplateMode() == null || this.f29586b.getRewardTemplateMode().f() != 902) {
            int i7 = this.f29788F;
            if (i7 != -5) {
                if (i7 == -3) {
                    return;
                }
                if (this.f29782C == null) {
                    addCTAView();
                }
                if (this.f29788F == -1) {
                    if (this.f29780B.getVisibility() != 0) {
                        this.f29780B.setVisibility(0);
                        postDelayed(this.f29808P0, 3000L);
                    } else {
                        this.f29780B.setVisibility(8);
                        getHandler().removeCallbacks(this.f29808P0);
                    }
                }
                if (this.f29788F >= 0) {
                    this.f29780B.setVisibility(0);
                    return;
                }
                return;
            }
            if (this.f29786E < -1) {
                return;
            }
            if (this.f29782C == null) {
                addCTAView();
            }
            int i9 = this.f29786E;
            if (i9 >= 0) {
                this.f29780B.setVisibility(0);
                return;
            }
            if (i9 == -1) {
                if (this.f29780B.getVisibility() != 0) {
                    this.f29780B.setVisibility(0);
                    postDelayed(this.f29808P0, 3000L);
                } else {
                    this.f29780B.setVisibility(8);
                    getHandler().removeCallbacks(this.f29808P0);
                }
            }
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.listener.a aVar, List<CampaignEx> list, int i7, int i9) {
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar;
        this.f29850x = aVar;
        this.mCampaignSize = list.size();
        this.mCurrPlayNum = i7;
        this.f29854z = i9;
        this.mCampOrderViewData = list;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || campaignEx.getDynamicTempCode() != 5) {
            CampaignEx campaignEx2 = this.f29586b;
            if (campaignEx2 == null || campaignEx2.getProgressBarShow() != 1 || (mBridgeSegmentsProgressBar = this.f29842t) == null) {
                return;
            }
            mBridgeSegmentsProgressBar.init(1, 3);
            this.f29842t.setVisibility(0);
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar2 = this.f29842t;
        if (mBridgeSegmentsProgressBar2 == null || this.mCampOrderViewData == null) {
            return;
        }
        if (this.mCampaignSize > 1) {
            mBridgeSegmentsProgressBar2.setVisibility(0);
            this.f29842t.init(this.mCampaignSize, 2);
            for (int i10 = 0; i10 < this.mCampOrderViewData.size(); i10++) {
                int videoPlayProgress = this.mCampOrderViewData.get(i10).getVideoPlayProgress();
                if (videoPlayProgress > 0) {
                    this.f29842t.setProgress(videoPlayProgress, i10);
                }
                if (this.mCampOrderViewData.get(i10).isRewardPopViewShowed) {
                    this.H = true;
                }
            }
            return;
        }
        CampaignEx campaignEx3 = this.f29586b;
        if (campaignEx3 == null || campaignEx3.getProgressBarShow() != 1) {
            this.f29842t.setVisibility(8);
            return;
        }
        MBridgeSegmentsProgressBar mBridgeSegmentsProgressBar3 = this.f29842t;
        if (mBridgeSegmentsProgressBar3 != null) {
            mBridgeSegmentsProgressBar3.init(1, 3);
            this.f29842t.setVisibility(0);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        w wVar = this.f29804N0;
        if (wVar != null) {
            wVar.a(campaignEx);
            this.f29804N0.b(a(campaignEx), getCDRate());
        }
    }

    public void setCloseAlert(int i7) {
        this.f29803N = i7;
    }

    public void setContainerViewOnNotifyListener(com.mbridge.msdk.video.module.listener.a aVar) {
        this.f29844u = aVar;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setCover(boolean z3) {
        if (this.f29589e) {
            this.mPlayerView.setIsCovered(z3);
        }
    }

    public void setDialogRole(int i7) {
        this.f29839r0 = i7 == 1;
        p0.b(MBridgeBaseView.TAG, i7 + " " + this.f29839r0);
    }

    public void setIPlayVideoViewLayoutCallBack(com.mbridge.msdk.video.dynview.listener.f fVar) {
        this.f29852y = fVar;
    }

    public void setIVRewardEnable(int i7, int i9, int i10) {
        this.l0 = i7;
        this.f29829m0 = i9;
        this.f29831n0 = i10;
    }

    public void setInstDialogState(boolean z3) {
        PlayerView playerView;
        this.f29789F0 = z3;
        if (!com.mbridge.msdk.util.b.a() || (playerView = this.mPlayerView) == null) {
            return;
        }
        playerView.setIsCovered(z3);
    }

    public void setIsIV(boolean z3) {
        this.f29823g0 = z3;
        w wVar = this.f29804N0;
        if (wVar != null) {
            wVar.a(z3);
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setMiniEndCardState(boolean z3) {
        this.f29816W = z3;
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11) {
        RelativeLayout relativeLayout;
        try {
            p0.b(MBridgeBaseView.TAG, "NOTCH VideoView ".concat(String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11))));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
            int i12 = layoutParams.leftMargin;
            int i13 = layoutParams.rightMargin;
            int i14 = layoutParams.topMargin;
            int i15 = layoutParams.bottomMargin;
            this.f29798K0 = i10;
            if (Math.max(Math.max(i12, i13), Math.max(i14, i15)) <= Math.max(Math.max(i7, i9), Math.max(i10, i11)) && (relativeLayout = this.f29832o) != null) {
                relativeLayout.postDelayed(new b(i7, i10, i9, i11), 200L);
            }
            if (this.f29828m.getVisibility() == 0) {
                f();
            }
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setPlayURL(String str) {
        this.f29797K = str;
    }

    public void setPlayerViewAttachListener(u uVar) {
        this.f29846v = uVar;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setScaleFitXY(int i7) {
        this.f29822f0 = i7;
    }

    public void setShowingAlertViewCover(boolean z3) {
        MBAcquireRewardPopView mBAcquireRewardPopView;
        if (z3 && (mBAcquireRewardPopView = this.f29787E0) != null && this.f29795J && this.f29793I) {
            mBAcquireRewardPopView.onPause();
        }
        this.mPlayerView.setIsCovered(z3);
    }

    public void setShowingTransparent(boolean z3) {
        this.f29821e0 = z3;
    }

    public void setSoundState(int i7) {
        this.f29824h0 = i7;
    }

    public void setUnitId(String str) {
        this.f29809Q = str;
        w wVar = this.f29804N0;
        if (wVar != null) {
            wVar.a(str);
        }
    }

    public void setVideoEvents(w7.b bVar) {
        this.f29826j0 = bVar;
        w wVar = this.f29804N0;
        if (wVar != null) {
            wVar.f29896f = bVar;
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            playerView.setVideoEvents(bVar);
        }
    }

    public void setVideoLayout(CampaignEx campaignEx) {
        if (campaignEx != null) {
            this.f29586b = campaignEx;
            this.f29592h = campaignEx.isDynamicView();
        }
        if (this.f29592h) {
            a(this, campaignEx);
        } else {
            h();
        }
    }

    public void setVideoSkipTime(int i7) {
        this.f29799L = i7;
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void setVisible(int i7) {
        setVisibility(i7);
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showAlertView() {
        CampaignEx campaignEx;
        if (this.f29816W) {
            return;
        }
        if (this.f29807P == null) {
            this.f29807P = new s();
        }
        if (this.f29805O == null) {
            MBAlertDialog mBAlertDialog = new MBAlertDialog(getContext(), this.f29807P);
            this.f29805O = mBAlertDialog;
            AbstractC4530b abstractC4530b = this.f29825i0;
            if (abstractC4530b != null) {
                abstractC4530b.a(mBAlertDialog.getWindow().getDecorView(), v7.e.f38321c);
            }
        }
        if (this.f29823g0) {
            this.f29805O.makeIVAlertView(this.l0, this.f29809Q);
        } else {
            this.f29805O.makeRVAlertView(this.f29809Q);
        }
        PlayerView playerView = this.mPlayerView;
        if (playerView != null) {
            if (playerView.isComplete() && ((campaignEx = this.f29586b) == null || campaignEx.getRewardTemplateMode() == null || this.f29586b.getRewardTemplateMode().f() != 5002010)) {
                return;
            }
            this.f29805O.show();
            this.f29833o0 = true;
            this.f29793I = true;
            setShowingAlertViewCover(true);
            String strC = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29809Q, false).c();
            this.f29827k0 = strC;
            com.mbridge.msdk.foundation.same.report.j.a(this.f29585a, this.f29586b, strC, this.f29809Q, 1, 1);
        }
    }

    public void showBaitClickView() {
        int i7;
        MBridgeBaitClickView mBridgeBaitClickView;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.f29586b.getRewardTemplateMode() == null) {
            return;
        }
        String strE = this.f29586b.getRewardTemplateMode().e();
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            String strA = b1.a(strE, "bait_click");
            if (TextUtils.isEmpty(strA) || (i7 = Integer.parseInt(strA)) == 0 || (mBridgeBaitClickView = this.f29853y0) == null) {
                return;
            }
            mBridgeBaitClickView.setVisibility(0);
            this.f29853y0.init(i7);
            this.f29853y0.startAnimation();
            this.f29853y0.setOnClickListener(new i());
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showIVRewardAlertView(String str) {
        this.notifyListener.a(8, "");
    }

    public void showMoreOfferInPlayTemplate() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || this.f29790G == null || !campaignEx.isDynamicView() || this.f29586b.getRewardTemplateMode() == null) {
            return;
        }
        String strE = this.f29586b.getRewardTemplateMode().e();
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            String strA = b1.a(strE, "mof");
            if (TextUtils.isEmpty(strA) || Integer.parseInt(strA) != 1) {
                return;
            }
            com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f29586b, this, new com.mbridge.msdk.video.module.listener.impl.i(this.f29844u), 1);
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void showRewardPopView() {
        AcquireRewardPopViewParameters acquireRewardPopViewParameters;
        MBAcquireRewardPopView mBAcquireRewardPopView = this.f29787E0;
        if (mBAcquireRewardPopView == null || (acquireRewardPopViewParameters = this.f29785D0) == null) {
            return;
        }
        try {
            mBAcquireRewardPopView.init(acquireRewardPopViewParameters);
            this.f29787E0.setVisibility(0);
            setCover(true);
            o();
            this.f29795J = true;
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null) {
                campaignEx.isRewardPopViewShowed = true;
            }
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void showVideoLocation(int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        float f5;
        if (this.f29589e) {
            this.f29832o.setPadding(0, 0, 0, 0);
            setVisibility(0);
            if (this.f29832o.getVisibility() != 0) {
                this.f29832o.setVisibility(0);
            }
            if (this.f29828m.getVisibility() == 0) {
                f();
            }
            if (!b(i10, i11) || this.f29813T) {
                u();
                return;
            }
            f29772S0 = i13;
            f29773T0 = i14;
            f29774U0 = i15 + 4;
            f29775V0 = i16 + 4;
            float f10 = i10 / i11;
            try {
                f5 = (float) (this.f29811R / this.f29812S);
            } catch (Throwable th) {
                p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                f5 = 0.0f;
            }
            if (i12 > 0) {
                f29771R0 = i12;
                setPlayerViewRadius(i12);
            }
            if (Math.abs(f10 - f5) > 0.1f && this.f29822f0 != 1) {
                u();
                videoOperate(1);
                return;
            }
            u();
            if (!this.f29821e0) {
                setLayoutParam(i9, i7, i10, i11);
                return;
            }
            setLayoutCenter(i10, i11);
            if (f29776W0) {
                this.notifyListener.a(114, "");
            } else {
                this.notifyListener.a(116, "");
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i7, int i9) {
        soundOperate(i7, i9, "2");
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void videoOperate(int i7) {
        p0.a(MBridgeBaseView.TAG, "VideoView videoOperate:" + i7);
        if (this.f29589e) {
            if (i7 == 1) {
                if (getVisibility() == 0 && isfront()) {
                    p0.a(MBridgeBaseView.TAG, "VideoView videoOperate:play");
                    RelativeLayout relativeLayout = this.f29794I0;
                    if ((relativeLayout != null && relativeLayout.getVisibility() != 0) || this.f29793I || com.mbridge.msdk.foundation.feedback.b.f25412f) {
                        return;
                    }
                    if (!com.mbridge.msdk.util.b.a()) {
                        p();
                        return;
                    } else {
                        if (this.f29816W || this.f29789F0) {
                            return;
                        }
                        p();
                        return;
                    }
                }
                return;
            }
            if (i7 == 2) {
                if (getVisibility() == 0 && isfront()) {
                    p0.a(MBridgeBaseView.TAG, "VideoView videoOperate:pause");
                    o();
                    return;
                }
                return;
            }
            if (i7 == 3) {
                if (this.f29815V) {
                    return;
                }
                this.mPlayerView.stop();
                CampaignEx campaignEx = this.f29586b;
                if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f29586b.getRewardTemplateMode().f() != 5002010) {
                    this.mPlayerView.release();
                    this.f29815V = true;
                    if (TextUtils.isEmpty(this.f29797K)) {
                        return;
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    long jCurrentTimeMillis = f29777X0;
                    if (jCurrentTimeMillis != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - f29777X0;
                    }
                    eVar.a("duration", Long.valueOf(jCurrentTimeMillis));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f29586b, eVar);
                    return;
                }
                return;
            }
            if (i7 == 5) {
                if (com.mbridge.msdk.util.b.a()) {
                    this.f29789F0 = true;
                    if (this.f29815V) {
                        return;
                    }
                    o();
                    return;
                }
                return;
            }
            if (i7 == 4) {
                if (com.mbridge.msdk.util.b.a()) {
                    this.f29789F0 = false;
                    if (this.f29815V || isMiniCardShowing()) {
                        return;
                    }
                    p();
                    return;
                }
                return;
            }
            if (i7 != 6 || this.f29815V) {
                return;
            }
            this.mPlayerView.release();
            this.f29815V = true;
            if (TextUtils.isEmpty(this.f29797K)) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
            long jCurrentTimeMillis2 = f29777X0;
            if (jCurrentTimeMillis2 != 0) {
                jCurrentTimeMillis2 = System.currentTimeMillis() - f29777X0;
            }
            eVar2.a("duration", Long.valueOf(jCurrentTimeMillis2));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000146", this.f29586b, eVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        w wVar;
        RelativeLayout relativeLayout;
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null || this.f29586b.getRewardTemplateMode().f() != 5002010 || (relativeLayout = this.f29794I0) == null || relativeLayout.getVisibility() == 0) {
                if (!this.f29814U) {
                    boolean zPlayVideo = this.mPlayerView.playVideo();
                    CampaignEx campaignEx2 = this.f29586b;
                    if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() != 2 && !zPlayVideo && (wVar = this.f29804N0) != null) {
                        wVar.onPlayError("play video failed");
                    }
                    this.f29814U = true;
                    return;
                }
                MBAcquireRewardPopView mBAcquireRewardPopView = this.f29787E0;
                if (mBAcquireRewardPopView != null && this.f29795J) {
                    mBAcquireRewardPopView.onResume();
                }
                if (this.f29795J) {
                    return;
                }
                if (!com.mbridge.msdk.util.b.a()) {
                    w();
                } else {
                    if (this.f29789F0 || this.f29793I) {
                        return;
                    }
                    this.mPlayerView.setIsCovered(false);
                    w();
                }
            }
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        String strE;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.H) {
            return;
        }
        if (!TextUtils.isEmpty(this.f29586b.getMof_template_url())) {
            strE = this.f29586b.getMof_template_url();
        } else if (this.f29586b.getRewardTemplateMode() == null) {
            return;
        } else {
            strE = this.f29586b.getRewardTemplateMode().e();
        }
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        try {
            String strA = b1.a(strE, "guideShow");
            String strA2 = b1.a(strE, "guideDelay");
            String strA3 = b1.a(strE, "guideTime");
            String strA4 = b1.a(strE, "guideRewardTime");
            if (!TextUtils.isEmpty(strA)) {
                this.f29855z0 = Integer.parseInt(strA);
            }
            if (!TextUtils.isEmpty(strA2)) {
                int i7 = Integer.parseInt(strA2);
                this.f29779A0 = i7;
                if (i7 > 10 || i7 < 3) {
                    this.f29779A0 = 5;
                }
            }
            if (!TextUtils.isEmpty(strA3)) {
                int i9 = Integer.parseInt(strA3);
                this.f29781B0 = i9;
                if (i9 > 10 || i9 < 3) {
                    this.f29781B0 = 5;
                }
            }
            if (!TextUtils.isEmpty(strA4)) {
                int i10 = Integer.parseInt(strA4);
                this.f29783C0 = i10;
                if (i10 > 10 || i10 < 5) {
                    this.f29783C0 = 5;
                }
            }
            int i11 = this.f29855z0;
            if (i11 > 0 && i11 <= 2) {
                int videoCompleteTime = getVideoCompleteTime();
                if (videoCompleteTime == 0 || videoCompleteTime > this.f29779A0) {
                    int i12 = videoCompleteTime - this.f29779A0;
                    if (i12 >= 0 && this.f29783C0 > i12) {
                        this.f29783C0 = i12;
                    }
                    int videoAllDuration = getVideoAllDuration();
                    if (this.f29783C0 >= videoAllDuration) {
                        this.f29783C0 = videoAllDuration - this.f29779A0;
                    }
                    if (this.f29779A0 >= videoAllDuration) {
                        return;
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(this.f29586b.getAppName());
                    com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
                    this.f29785D0 = new AcquireRewardPopViewParameters.Builder("", this.f29809Q, this.f29855z0, gVarB != null ? gVarB.k() : "US").setAutoDismissTime(this.f29781B0).setReduceTime(this.f29783C0).setBehaviourListener(new j()).setRightAnswerList(arrayList).build();
                    postDelayed(this.f29810Q0, 1000L);
                }
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void r() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || campaignEx.getAdSpaceT() != 2 || this.tvFlag == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.tvFlag.setText("AD");
        } else {
            this.tvFlag.setText("广告");
        }
    }

    private void s() {
        int iB;
        int iF;
        float fG = u0.g(this.f29585a);
        float f5 = u0.f(this.f29585a);
        double d9 = this.f29811R;
        if (d9 > 0.0d) {
            double d10 = this.f29812S;
            if (d10 > 0.0d && fG > 0.0f && f5 > 0.0f) {
                double d11 = d9 / d10;
                double d12 = fG / f5;
                p0.c(MBridgeBaseView.TAG, "videoWHDivide:" + d11 + "  screenWHDivide:" + d12);
                double dA = u0.a(Double.valueOf(d11));
                double dA2 = u0.a(Double.valueOf(d12));
                p0.c(MBridgeBaseView.TAG, "videoWHDivideFinal:" + dA + "  screenWHDivideFinal:" + dA2);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
                if (dA > dA2) {
                    double d13 = (((double) fG) * this.f29812S) / this.f29811R;
                    layoutParams.width = -1;
                    layoutParams.height = (int) d13;
                    layoutParams.gravity = 17;
                } else if (dA < dA2) {
                    layoutParams.width = (int) (((double) f5) * d11);
                    layoutParams.height = -1;
                    layoutParams.gravity = 17;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                }
                try {
                    CampaignEx campaignEx = this.f29586b;
                    if (campaignEx != null && campaignEx.isDynamicView()) {
                        if (this.f29586b.getRewardTemplateMode() != null) {
                            iF = this.f29586b.getRewardTemplateMode().f();
                            iB = this.f29586b.getRewardTemplateMode().b();
                        } else {
                            iB = this.f29585a.getResources().getConfiguration().orientation;
                            iF = MediaPlayer.MEDIA_PLAYER_OPTION_SET_PRECISE_CACHE;
                        }
                        if (iF == 102 || iF == 202) {
                            if (iB == 1) {
                                layoutParams.width = -1;
                                layoutParams.gravity = 17;
                                layoutParams.height = (int) (this.f29812S / (this.f29811R / ((double) fG)));
                            } else {
                                layoutParams.height = -1;
                                layoutParams.gravity = 17;
                                layoutParams.width = (int) (((double) f5) * d11);
                            }
                        }
                        if (iF == 202 && !TextUtils.isEmpty(this.f29586b.getImageUrl())) {
                            setBlurBackgroundImage(this.f29586b.getImageUrl());
                        }
                        if (iF == 302 || iF == 802 || iF == 5002010) {
                            double d14 = this.f29811R;
                            double d15 = this.f29812S;
                            if (d14 / d15 > 1.0d) {
                                layoutParams.width = -1;
                                layoutParams.height = (int) ((d15 * ((double) fG)) / d14);
                            } else {
                                int iA = u0.a(getContext(), 220.0f);
                                layoutParams.width = (int) ((this.f29811R * ((double) iA)) / this.f29812S);
                                layoutParams.height = iA;
                            }
                        }
                    }
                } catch (Throwable th) {
                    p0.b(MBridgeBaseView.TAG, th.getMessage());
                }
                this.mPlayerView.setLayoutParams(layoutParams);
                setMatchParent();
                return;
            }
        }
        v();
    }

    private void u() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null) {
            return;
        }
        if (campaignEx.getAdSpaceT() == 2) {
            t();
        } else {
            s();
        }
    }

    private void v() {
        try {
            setLayoutParam(0, 0, -1, -1);
            if (isLandscape() || !this.f29589e) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mPlayerView.getLayoutParams();
            int iG = u0.g(this.f29585a);
            layoutParams.width = -1;
            layoutParams.height = (iG * 9) / 16;
            layoutParams.gravity = 17;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void w() {
        if (this.f29841s0) {
            if (!this.f29843t0) {
                this.mPlayerView.seekToEndFrame();
            }
            this.f29843t0 = true;
        } else {
            this.mPlayerView.onResume();
        }
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || campaignEx.isRewardPopViewShowed) {
            return;
        }
        post(this.f29810Q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (!this.f29589e || this.f29830n.getVisibility() == 0) {
            return;
        }
        if (!this.f29592h || this.f29778A) {
            this.f29830n.setVisibility(0);
        }
        this.f29817a0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        int i7;
        com.mbridge.msdk.video.module.listener.a aVar;
        boolean z3;
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f29586b.getRewardTemplateMode().f() == 5002010 && this.f29800L0 && !(z3 = this.f29841s0)) {
                com.mbridge.msdk.video.module.listener.a aVar2 = this.notifyListener;
                if (aVar2 != null) {
                    this.f29800L0 = true;
                    aVar2.a(2, c(z3));
                    return;
                }
                return;
            }
            if (!this.f29823g0 || ((i7 = this.l0) != com.mbridge.msdk.foundation.same.a.H && i7 != com.mbridge.msdk.foundation.same.a.f25459I)) {
                CampaignEx campaignEx2 = this.f29586b;
                if (campaignEx2 == null || campaignEx2.getAdSpaceT() == 2) {
                    com.mbridge.msdk.video.module.listener.a aVar3 = this.notifyListener;
                    if (aVar3 != null) {
                        this.f29800L0 = true;
                        aVar3.a(2, "");
                        return;
                    }
                    return;
                }
                boolean zM = m();
                if (zM && this.f29803N == 1 && !this.f29821e0) {
                    o();
                    com.mbridge.msdk.video.module.listener.a aVar4 = this.notifyListener;
                    if (aVar4 != null) {
                        aVar4.a(8, "");
                        return;
                    }
                    return;
                }
                if (this.notifyListener != null) {
                    this.f29800L0 = true;
                    if (this.f29586b.getAdType() == 94 && !zM) {
                        this.notifyListener.a(17, "");
                    }
                    this.notifyListener.a(2, c(!zM));
                    return;
                }
                return;
            }
            if (this.f29833o0) {
                if (i7 != com.mbridge.msdk.foundation.same.a.f25459I || (aVar = this.notifyListener) == null) {
                    return;
                }
                this.f29800L0 = true;
                aVar.a(2, c(this.f29841s0));
                return;
            }
            if (i7 == com.mbridge.msdk.foundation.same.a.f25459I && this.f29847v0) {
                com.mbridge.msdk.video.module.listener.a aVar5 = this.notifyListener;
                if (aVar5 != null) {
                    this.f29800L0 = true;
                    aVar5.a(2, c(this.f29841s0));
                    return;
                }
                return;
            }
            if (this.f29839r0) {
                int curPosition = this.mPlayerView.getCurPosition() / 1000;
                int videoLength = (int) ((curPosition / (this.mPlayerView.getDuration() == 0 ? this.f29586b.getVideoLength() : this.mPlayerView.getDuration())) * 100.0f);
                if (this.l0 == com.mbridge.msdk.foundation.same.a.H) {
                    o();
                    int i9 = this.f29829m0;
                    if (i9 == com.mbridge.msdk.foundation.same.a.f25460J && videoLength >= this.f29831n0) {
                        com.mbridge.msdk.video.module.listener.a aVar6 = this.notifyListener;
                        if (aVar6 != null) {
                            this.f29800L0 = true;
                            aVar6.a(2, c(this.f29841s0));
                            return;
                        }
                        return;
                    }
                    if (i9 == com.mbridge.msdk.foundation.same.a.f25461K && curPosition >= this.f29831n0) {
                        com.mbridge.msdk.video.module.listener.a aVar7 = this.notifyListener;
                        if (aVar7 != null) {
                            this.f29800L0 = true;
                            aVar7.a(2, c(this.f29841s0));
                            return;
                        }
                        return;
                    }
                    com.mbridge.msdk.video.module.listener.a aVar8 = this.notifyListener;
                    if (aVar8 != null) {
                        aVar8.a(8, "");
                    }
                }
                if (this.l0 == com.mbridge.msdk.foundation.same.a.f25459I) {
                    int i10 = this.f29829m0;
                    if (i10 == com.mbridge.msdk.foundation.same.a.f25460J && videoLength >= this.f29831n0) {
                        o();
                        com.mbridge.msdk.video.module.listener.a aVar9 = this.notifyListener;
                        if (aVar9 != null) {
                            aVar9.a(8, "");
                            return;
                        }
                        return;
                    }
                    if (i10 != com.mbridge.msdk.foundation.same.a.f25461K || curPosition < this.f29831n0) {
                        return;
                    }
                    o();
                    com.mbridge.msdk.video.module.listener.a aVar10 = this.notifyListener;
                    if (aVar10 != null) {
                        aVar10.a(8, "");
                    }
                }
            }
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.j
    public void soundOperate(int i7, int i9, String str) {
        com.mbridge.msdk.video.module.listener.a aVar;
        SoundImageView soundImageView;
        if (this.f29589e) {
            this.f29824h0 = i7;
            if (i7 == 1) {
                this.f29784D.getJSCommon().g(i7);
                SoundImageView soundImageView2 = this.mSoundImageView;
                if (soundImageView2 != null) {
                    soundImageView2.setSoundStatus(false);
                }
                this.mPlayerView.closeSound();
                try {
                    w7.b bVar = this.f29826j0;
                    if (bVar != null) {
                        bVar.e(0.0f);
                        p0.a("omsdk", "play video view:  mute");
                    }
                } catch (Exception e2) {
                    p0.a("OMSDK", e2.getMessage());
                }
            } else if (i7 == 2) {
                this.f29784D.getJSCommon().g(i7);
                SoundImageView soundImageView3 = this.mSoundImageView;
                if (soundImageView3 != null) {
                    soundImageView3.setSoundStatus(true);
                }
                this.mPlayerView.openSound();
                try {
                    w7.b bVar2 = this.f29826j0;
                    if (bVar2 != null) {
                        bVar2.e(1.0f);
                        p0.a("omsdk", "play video view:  unmute");
                    }
                } catch (Exception e10) {
                    p0.a("OMSDK", e10.getMessage());
                }
            }
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null && campaignEx.isDynamicView()) {
                SoundImageView soundImageView4 = this.mSoundImageView;
                if (soundImageView4 != null) {
                    soundImageView4.setVisibility(0);
                }
            } else if (i9 == 1) {
                SoundImageView soundImageView5 = this.mSoundImageView;
                if (soundImageView5 != null) {
                    soundImageView5.setVisibility(8);
                }
            } else if (i9 == 2 && (soundImageView = this.mSoundImageView) != null) {
                soundImageView.setVisibility(0);
            }
        }
        if (str == null || !str.equals("2") || (aVar = this.notifyListener) == null) {
            return;
        }
        aVar.a(7, Integer.valueOf(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(boolean z3) {
        if (!this.f29823g0) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!this.f29833o0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.f25457F);
            }
            if (this.f29837q0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.f25455D);
            }
            if (this.f29835p0) {
                jSONObject.put("Alert_window_status", com.mbridge.msdk.foundation.same.a.f25456E);
            }
            jSONObject.put("complete_info", z3 ? 1 : 2);
            return jSONObject.toString();
        } catch (Exception unused) {
            p0.b(MBridgeBaseView.TAG, "getIVRewardStatusString ERROR");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f29809Q);
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29809Q, "_1"), this.f29586b);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            if (this.f29838r != null) {
                com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29809Q, "_1"), this.f29838r);
            }
        } else {
            FeedBackButton feedBackButton = this.f29838r;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        CollapsibleWebView collapsibleWebView = this.f29792H0;
        if (collapsibleWebView == null || this.f29586b == null || !TextUtils.isEmpty(collapsibleWebView.getUrl())) {
            return;
        }
        this.f29792H0.loadUrl(this.f29586b.getClickURL());
        this.f29792H0.setToolBarTitle(this.f29586b.getAppName());
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        if (gVarH == null) {
            gVarH = com.mbridge.msdk.setting.h.b().a();
        }
        this.f29792H0.setPageLoadTimtout((int) gVarH.o0());
        this.f29792H0.setPageLoadListener(new d());
        this.f29792H0.setWebViewClient(new e());
        this.f29792H0.setCollapseListener(new f());
        this.f29792H0.setExpandListener(new g());
        this.f29792H0.setExitsClickListener(new h());
    }

    private void h() {
        int iFindLayout = findLayout("mbridge_reward_videoview_item");
        if (h0.a(iFindLayout)) {
            this.f29587c.inflate(iFindLayout, this);
            n();
        }
        f29776W0 = false;
        r();
    }

    private void i() {
        if (this.f29806O0 || this.f29820d0 || this.f29818b0) {
            return;
        }
        this.f29806O0 = true;
        int i7 = this.f29799L;
        if (i7 < 0) {
            return;
        }
        if (i7 == 0) {
            this.f29820d0 = true;
        } else {
            new Handler().postDelayed(new a(), this.f29799L * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView() || this.f29780B == null) {
            return;
        }
        if (this.f29782C == null) {
            addCTAView();
        }
        if (this.f29780B.getVisibility() != 0) {
            this.f29780B.setVisibility(0);
            postDelayed(this.f29808P0, 3000L);
        } else {
            this.f29780B.setVisibility(8);
            getHandler().removeCallbacks(this.f29808P0);
        }
    }

    private void k() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !z0.b(campaignEx.getVideoResolution())) {
            return;
        }
        String videoResolution = this.f29586b.getVideoResolution();
        p0.c(MBridgeBaseView.TAG, "MBridgeBaseView videoResolution:" + videoResolution);
        String[] strArrSplit = videoResolution.split(TextureRenderKeys.KEY_IS_X);
        if (strArrSplit.length == 2) {
            if (u0.m(strArrSplit[0]) > 0.0d) {
                this.f29811R = u0.m(strArrSplit[0]);
            }
            if (u0.m(strArrSplit[1]) > 0.0d) {
                this.f29812S = u0.m(strArrSplit[1]);
            }
            p0.c(MBridgeBaseView.TAG, "MBridgeBaseView mVideoW:" + this.f29811R + "  mVideoH:" + this.f29812S);
        }
        if (this.f29811R <= 0.0d) {
            this.f29811R = 1280.0d;
        }
        if (this.f29812S <= 0.0d) {
            this.f29812S = 720.0d;
        }
    }

    private boolean l() {
        try {
            this.mPlayerView = (PlayerView) findViewById(filterFindViewId(this.f29849w0, "mbridge_vfpv"));
            this.mSoundImageView = (SoundImageView) findViewById(filterFindViewId(this.f29849w0, "mbridge_sound_switch"));
            this.f29828m = (TextView) findViewById(filterFindViewId(this.f29849w0, "mbridge_tv_count"));
            View viewFindViewById = findViewById(filterFindViewId(this.f29849w0, "mbridge_rl_playing_close"));
            this.f29830n = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(4);
            }
            this.f29832o = (RelativeLayout) findViewById(filterFindViewId(this.f29849w0, "mbridge_top_control"));
            this.f29834p = (ImageView) findViewById(filterFindViewId(this.f29849w0, "mbridge_videoview_bg"));
            this.f29836q = (ProgressBar) findViewById(filterFindViewId(this.f29849w0, "mbridge_video_progress_bar"));
            this.f29838r = (FeedBackButton) findViewById(filterFindViewId(this.f29849w0, "mbridge_native_endcard_feed_btn"));
            this.f29840s = (ImageView) findViewById(filterFindViewId(this.f29849w0, "mbridge_iv_link"));
            this.f29791G0 = (RelativeLayout) findViewById(filterFindViewId(this.f29849w0, "mbridge_reward_scale_webview_layout"));
            this.f29794I0 = (RelativeLayout) findViewById(filterFindViewId(this.f29849w0, "mbridge_reward_header_layout"));
            if (this.f29791G0 != null) {
                CollapsibleWebView collapsibleWebView = new CollapsibleWebView(getContext());
                this.f29792H0 = collapsibleWebView;
                this.f29791G0.addView(collapsibleWebView, new RelativeLayout.LayoutParams(-1, -1));
            }
            u0.a(1, this.f29840s, this.f29586b, this.f29585a, false, new t());
            this.f29842t = (MBridgeSegmentsProgressBar) findViewById(filterFindViewId(this.f29849w0, "mbridge_reward_segment_progressbar"));
            this.f29780B = (FrameLayout) findViewById(filterFindViewId(this.f29849w0, "mbridge_reward_cta_layout"));
            this.f29853y0 = (MBridgeBaitClickView) findViewById(filterFindViewId(this.f29849w0, "mbridge_animation_click_view"));
            this.f29790G = (RelativeLayout) findViewById(filterFindViewId(this.f29849w0, "mbridge_reward_moreoffer_layout"));
            this.f29787E0 = (MBAcquireRewardPopView) findViewById(filterFindViewId(this.f29849w0, "mbridge_reward_popview"));
            this.tvFlag = (TextView) findViewById(filterFindViewId(this.f29849w0, "mbridge_tv_flag"));
            return isNotNULL(this.mPlayerView, this.mSoundImageView, this.f29828m, this.f29830n);
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    private boolean m() {
        int videoCompleteTime = getVideoCompleteTime();
        int curPosition = (this.mPlayerView.getCurPosition() / 1000) + 1;
        if (this.f29586b.getDynamicTempCode() != 5 || this.mCurrPlayNum <= 1) {
            if ((videoCompleteTime > 0 && curPosition < videoCompleteTime) || videoCompleteTime == 0) {
                return true;
            }
        } else if (videoCompleteTime != 0 && videoCompleteTime > 0 && curPosition < videoCompleteTime) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        PlayerView playerView;
        boolean zL = l();
        this.f29589e = zL;
        if (!zL) {
            p0.b(MBridgeBaseView.TAG, "MBridgeVideoView init fail");
        }
        if (r0.a().a("i_l_s_t_r_i", false) && (playerView = this.mPlayerView) != null) {
            playerView.setNotifyListener(new n());
        }
        d();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.f29851x0 = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        try {
            PlayerView playerView = this.mPlayerView;
            if (playerView != null) {
                playerView.onPause();
                CampaignEx campaignEx = this.f29586b;
                if (campaignEx != null && !campaignEx.isRewardPopViewShowed) {
                    removeCallbacks(this.f29810Q0);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    this.mPlayerView.setIsCovered(this.f29789F0 || this.f29793I || this.f29795J);
                }
                CampaignEx campaignEx2 = this.f29586b;
                if (campaignEx2 == null || campaignEx2.getNativeVideoTracking() == null || this.f29586b.isHasReportAdTrackPause()) {
                    return;
                }
                this.f29586b.setHasReportAdTrackPause(true);
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                CampaignEx campaignEx3 = this.f29586b;
                com.mbridge.msdk.click.a.a(contextD, campaignEx3, this.f29809Q, campaignEx3.getNativeVideoTracking().n(), false, false);
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void d() {
        super.d();
        if (this.f29589e) {
            a1.a(this.mPlayerView, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
            if (this.f29592h) {
                if (com.mbridge.msdk.video.dynview.util.a.b(this.f29586b) == -1 || com.mbridge.msdk.video.dynview.util.a.b(this.f29586b) == 100) {
                    this.mPlayerView.setOnClickListener(new o());
                }
            } else {
                this.mPlayerView.setOnClickListener(new p());
            }
            SoundImageView soundImageView = this.mSoundImageView;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(new q());
            }
            this.f29830n.setOnClickListener(new r());
        }
    }

    private boolean b(int i7, int i9) {
        return i7 > 0 && i9 > 0 && u0.g(this.f29585a) >= i7 && u0.f(this.f29585a) >= i9;
    }

    private void a(ViewGroup viewGroup, CampaignEx campaignEx) {
        com.mbridge.msdk.video.dynview.c cVarB = new com.mbridge.msdk.video.dynview.wrapper.c().b(viewGroup, campaignEx);
        com.mbridge.msdk.video.dynview.b.a().a(cVarB, new l(viewGroup, campaignEx, cVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        JSONException e2;
        JSONObject jSONObject;
        if (this.f29844u != null) {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null) {
                campaignEx.setClickTempSource(1);
                try {
                    CampaignEx.c rewardTemplateMode = this.f29586b.getRewardTemplateMode();
                    String str2 = "";
                    if (rewardTemplateMode != null) {
                        str2 = rewardTemplateMode.f() + "";
                    }
                    com.mbridge.msdk.foundation.same.report.j.a(this.f29585a, str, this.f29586b.getCampaignUnitId(), this.f29586b.isBidCampaign(), this.f29586b.getRequestId(), this.f29586b.getRequestIdNotice(), this.f29586b.getId(), str2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e11) {
                e2 = e11;
                jSONObject = null;
            }
            try {
                jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(0));
            } catch (JSONException e12) {
                e2 = e12;
                e2.printStackTrace();
            }
            this.f29844u.a(105, jSONObject);
            if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                try {
                    com.mbridge.msdk.video.module.report.b.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), this.f29586b);
                } catch (Exception e13) {
                    p0.b(MBridgeBaseView.TAG, e13.getMessage());
                }
            }
        }
    }

    private String a(int i7, int i9) {
        if (i9 != 0) {
            try {
                return u0.a(Double.valueOf(i7 / i9)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return N.i(i9, "");
    }

    public class l implements com.mbridge.msdk.video.dynview.listener.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f29875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f29876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.video.dynview.c f29877c;

        public class a extends com.mbridge.msdk.widget.a {
            public a() {
            }

            @Override // com.mbridge.msdk.widget.a
            public void a(View view) {
                if (view instanceof TextView) {
                    MBridgeVideoView.this.f29586b.setTriggerClickSource(1);
                } else {
                    MBridgeVideoView.this.f29586b.setTriggerClickSource(2);
                }
                if (MBridgeVideoView.this.f29586b.getRewardTemplateMode() == null || MBridgeVideoView.this.f29586b.getRewardTemplateMode().f() != 902) {
                    MBridgeVideoView.this.b("video_play_click");
                } else {
                    MBridgeVideoView.this.j();
                }
            }
        }

        public l(ViewGroup viewGroup, CampaignEx campaignEx, com.mbridge.msdk.video.dynview.c cVar) {
            this.f29875a = viewGroup;
            this.f29876b = campaignEx;
            this.f29877c = cVar;
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                if (this.f29875a != null && aVar.b() != null) {
                    aVar.b().setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f29875a.addView(aVar.b());
                }
                if (aVar.a() != null) {
                    for (View view : aVar.a()) {
                        a1.a(view, this.f29876b.getLocalRequestId(), this.f29876b.getLocalAllowTrackClick());
                        view.setOnClickListener(new a());
                    }
                }
                MBridgeVideoView.this.f29849w0 = aVar.c();
                MBridgeVideoView.this.n();
                boolean unused = MBridgeVideoView.f29776W0 = false;
                MBridgeVideoView mBridgeVideoView = MBridgeVideoView.this;
                CampaignEx campaignEx = mBridgeVideoView.f29586b;
                if (campaignEx != null) {
                    campaignEx.setTemplateRenderSucc(mBridgeVideoView.f29849w0);
                }
                MBridgeVideoView.this.f29786E = this.f29877c.j();
                MBridgeVideoView.this.f29788F = this.f29877c.e();
            }
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            p0.b(MBridgeBaseView.TAG, "errorMsg：" + aVar.b());
        }
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getReady_rate() != -1) {
                return campaignEx.getReady_rate();
            }
            return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29809Q, false).w();
        }
        return com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f29809Q, false).w();
    }

    public MBridgeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCampaignSize = 1;
        this.mCurrPlayNum = 1;
        this.mCurrentPlayProgressTime = 0;
        this.mMuteSwitch = 0;
        this.f29848w = false;
        this.f29854z = 0;
        this.H = false;
        this.f29793I = false;
        this.f29795J = false;
        this.f29809Q = "";
        this.f29813T = false;
        this.f29814U = false;
        this.f29815V = false;
        this.f29816W = false;
        this.f29817a0 = false;
        this.f29818b0 = false;
        this.f29819c0 = false;
        this.f29820d0 = false;
        this.f29821e0 = false;
        this.f29823g0 = false;
        this.f29824h0 = 2;
        this.f29833o0 = false;
        this.f29835p0 = false;
        this.f29837q0 = false;
        this.f29839r0 = true;
        this.f29841s0 = false;
        this.f29843t0 = false;
        this.f29845u0 = false;
        this.f29847v0 = false;
        this.f29849w0 = false;
        this.f29855z0 = 0;
        this.f29779A0 = 5;
        this.f29781B0 = 5;
        this.f29783C0 = 5;
        this.f29789F0 = false;
        this.f29796J0 = false;
        this.f29798K0 = 0;
        this.f29800L0 = false;
        this.f29802M0 = false;
        this.f29804N0 = new w(this);
        this.f29806O0 = false;
        this.f29808P0 = new k();
        this.f29810Q0 = new m();
    }
}
