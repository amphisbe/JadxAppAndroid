package com.mbridge.msdk.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.c0;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.mraid.d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletSchemeCallBack;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.impl.a;
import com.mbridge.msdk.videocommon.a;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.List;
import n6.C4034b;
import org.json.JSONException;
import org.json.JSONObject;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public class MBTempContainer extends MBTempContainerDiff {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f29128s0 = "MBTempContainer";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f29129A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f29130B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29131C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f29132D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f29133E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f29134F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f29135G;
    private int H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private String f29136I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f29137J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private List<CampaignEx> f29138K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f29139L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.metrics.c f29140M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected boolean f29141N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private LayoutInflater f29142O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    protected boolean f29143P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    protected k f29144Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    protected WindVaneWebView f29145R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected MBridgeContainerView f29146S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    protected Handler f29147T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f29148U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f29149V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected Runnable f29150W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    protected Runnable f29151a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private View f29152b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f29153c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f29154d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f29155e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f29156f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f29157g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f29158h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f29159i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f29160j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f29161k0;
    private boolean l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.mraid.d f29162m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private AbstractC4530b f29163n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private w7.b f29164o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private C4529a f29165p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Runnable f29166q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f29167r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f29168r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CampaignEx f29169s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.download.a f29170t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.orglistener.h f29171u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.listener.b f29172v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.a f29173w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f29174x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f29175y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.factory.b f29176z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBTempContainer.this.f29152b0.setVisibility(8);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBTempContainer.this.getActivityProxy().a() == 0) {
                MBTempContainer.this.defaultLoad(-1, "WebView load timeout");
            } else {
                MBTempContainer.this.f29148U = -3;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBTempContainer.this.getActivityProxy().a() == 0) {
                MBTempContainer.this.defaultLoad(-3, "Signal Communication connect timeout");
            } else {
                MBTempContainer.this.f29148U = -4;
            }
        }
    }

    public class d implements MBridgeVideoView.u {
        public d() {
        }

        @Override // com.mbridge.msdk.video.module.MBridgeVideoView.u
        public void a() {
            if (MBTempContainer.this.f29169s != null) {
                MBTempContainer.this.l();
                if (!MBTempContainer.this.f29169s.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).f30258p || MBTempContainer.this.f29169s.isCampaignIsFiltered()) {
                    MBTempContainer.this.f29171u.a(MBTempContainer.this.f29140M);
                }
                com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.f29169s, ((AbstractJSContainer) MBTempContainer.this).f30248d, MBTempContainer.this.f29174x);
            }
        }
    }

    public class e implements com.mbridge.msdk.video.dynview.listener.f {
        public e() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.f
        public void a() {
            MBTempContainer.this.w();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBTempContainer.this.f29152b0 != null) {
                MBTempContainer.this.f29152b0.setVisibility(8);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractJSContainer) MBTempContainer.this).f30247c != null) {
                ((AbstractJSContainer) MBTempContainer.this).f30247c.finish();
            }
        }
    }

    public class i implements d.b {
        public i() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.mraid.d.b
        public void a(double d9) {
            MBridgeContainerView mBridgeContainerView;
            p0.b(MBTempContainer.f29128s0, "volume is : " + d9);
            try {
                if (!MBTempContainer.this.f29169s.isMraid() || (mBridgeContainerView = MBTempContainer.this.f29146S) == null || mBridgeContainerView.getH5EndCardView() == null) {
                    return;
                }
                MBTempContainer.this.f29146S.getH5EndCardView().volumeChange(d9);
            } catch (Exception e2) {
                p0.b(MBTempContainer.f29128s0, e2.getMessage());
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBTempContainer.this.f29152b0.setBackgroundColor(0);
            MBTempContainer.this.f29152b0.setVisibility(0);
            MBTempContainer.this.f29152b0.bringToFront();
        }
    }

    public interface k {

        public static class a implements k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f29187a = false;

            @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.k
            public void a(boolean z3) {
                this.f29187a = z3;
            }

            @Override // com.mbridge.msdk.video.bt.module.MBTempContainer.k
            public void onError(String str) {
                p0.b("ActivityErrorListener", str);
                this.f29187a = true;
            }
        }

        void a(boolean z3);

        void onError(String str);
    }

    public static final class l extends AppletSchemeCallBack {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CampaignEx f29188a;

        public l(CampaignEx campaignEx) {
            this.f29188a = campaignEx;
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        public void onRequestFailed(int i7, String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                p0.a(MBTempContainer.f29128s0, "request wx scheme failed: errorCode: " + i7 + " errorMessage: " + str);
            }
            try {
                CampaignEx campaignEx = this.f29188a;
                if (campaignEx != null) {
                    campaignEx.setClickURL(str2);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b(MBTempContainer.f29128s0, e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        public void onRequestStart() {
            if (MBridgeConstans.DEBUG) {
                p0.a(MBTempContainer.f29128s0, "start request wx scheme");
            }
        }

        @Override // com.mbridge.msdk.scheme.applet.AppletSchemeCallBack
        public void onRequestSuccess(String str) {
            if (MBridgeConstans.DEBUG) {
                p0.a(MBTempContainer.f29128s0, "request wx scheme success");
            }
            try {
                CampaignEx campaignEx = this.f29188a;
                if (campaignEx != null) {
                    campaignEx.setDeepLinkUrl(str);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    p0.b(MBTempContainer.f29128s0, e2.getMessage());
                }
            }
        }
    }

    public final class m extends com.mbridge.msdk.video.module.listener.impl.a {
        public m(Activity activity, CampaignEx campaignEx) {
            super(activity, campaignEx);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
        @Override // com.mbridge.msdk.video.module.listener.impl.a, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(int r9, java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBTempContainer.m.a(int, java.lang.Object):void");
        }
    }

    public final class n extends com.mbridge.msdk.video.module.listener.impl.f {
        private n() {
        }

        @Override // com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
        public void a(int i7, Object obj) {
            super.a(i7, obj);
            try {
                String string = obj instanceof JSONObject ? obj.toString() : (String) obj;
                if (((AbstractJSContainer) MBTempContainer.this).k && !TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    int iOptInt = jSONObject.optInt("type");
                    int iOptInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                    if (iOptInt == 2) {
                        MBTempContainer.this.f29129A = com.mbridge.msdk.foundation.same.a.f25455D;
                    } else if (iOptInt != 3) {
                        MBTempContainer.this.f29129A = com.mbridge.msdk.foundation.same.a.f25457F;
                    } else {
                        MBTempContainer.this.f29129A = com.mbridge.msdk.foundation.same.a.f25456E;
                    }
                    MBTempContainer.this.f29130B = iOptInt2;
                }
            } catch (Exception unused) {
                p0.b("NotifyListener", "PlayableResultListener ERROR");
            }
            if (i7 == 120) {
                MBTempContainer.this.f29171u.a(((AbstractJSContainer) MBTempContainer.this).f30249e, ((AbstractJSContainer) MBTempContainer.this).f30248d);
            }
            if (i7 == 131) {
                MBTempContainer.this.getJSCommon().click(4, obj != null ? obj.toString() : "");
                return;
            }
            if (i7 == 126) {
                MBTempContainer.this.f29171u.a(false, ((AbstractJSContainer) MBTempContainer.this).f30249e, ((AbstractJSContainer) MBTempContainer.this).f30248d);
                return;
            }
            if (i7 == 127) {
                MBTempContainer.this.f29154d0 = true;
                MBTempContainer.this.f29171u.a(MBTempContainer.this.f29140M);
                MBTempContainer.this.f29171u.a(((AbstractJSContainer) MBTempContainer.this).f30249e, ((AbstractJSContainer) MBTempContainer.this).f30248d);
                MBTempContainer.this.getJSContainerModule().showEndcard(100);
                return;
            }
            switch (i7) {
                case 100:
                    MBTempContainer.this.f29161k0 = true;
                    MBTempContainer mBTempContainer = MBTempContainer.this;
                    mBTempContainer.f29147T.postDelayed(mBTempContainer.f29166q0, 250L);
                    MBTempContainer.this.f29171u.a(MBTempContainer.this.f29140M);
                    break;
                case 101:
                case 102:
                    MBTempContainer.this.getJSCommon().f();
                    break;
                case 103:
                    MBTempContainer.this.f29154d0 = true;
                    if (!MBTempContainer.this.f29169s.isMraid()) {
                        MBTempContainer.this.getJSCommon().f();
                    } else {
                        MBTempContainer.this.onAdClose();
                    }
                    break;
                case 104:
                    MBTempContainer.this.onAdClose();
                    break;
                case 105:
                    if (com.mbridge.msdk.util.b.a()) {
                        MBTempContainer.this.setChinaCTACallBack();
                    }
                    MBTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                    break;
            }
        }

        public /* synthetic */ n(MBTempContainer mBTempContainer, b bVar) {
            this();
        }
    }

    public class o extends a.C0300a {
        private o() {
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(boolean z3) {
            if (MBTempContainer.this.f29164o0 != null) {
                try {
                    MBTempContainer.this.f29164o0.a();
                    p0.a("omsdk", "mbtc adUserInteraction click");
                } catch (Exception e2) {
                    p0.b("omsdk", e2.getMessage());
                }
            }
            super.a(z3);
            MBTempContainer.this.f29171u.a(z3, ((AbstractJSContainer) MBTempContainer.this).f30249e, ((AbstractJSContainer) MBTempContainer.this).f30248d);
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            MBTempContainer.this.f29158h0 = true;
            MBTempContainer.this.m();
            if (campaign != null && (campaign instanceof CampaignEx)) {
                try {
                    CampaignEx campaignEx = (CampaignEx) campaign;
                    String strOptString = new JSONObject(MBTempContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                    if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && strOptString.equals("1.0") && ((AbstractJSContainer) MBTempContainer.this).f30247c != null) {
                        if (((AbstractJSContainer) MBTempContainer.this).f30258p) {
                            MBTempContainer.this.onAdClose();
                        } else {
                            ((AbstractJSContainer) MBTempContainer.this).f30247c.finish();
                        }
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            if (MBTempContainer.this.f29168r0) {
                MBTempContainer.this.onResume();
            }
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void onInitSuccess() {
            super.onInitSuccess();
            MBTempContainer.this.receiveSuccess();
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            MBTempContainer.this.m();
            MBTempContainer.this.f29158h0 = true;
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            MBTempContainer.this.y();
            if (MBTempContainer.this.f29168r0) {
                MBTempContainer.this.onPause();
            }
        }

        public /* synthetic */ o(MBTempContainer mBTempContainer, b bVar) {
            this();
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(int i7, String str) {
            super.a(i7, str);
            MBTempContainer.this.defaultLoad(i7, str);
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a() {
            super.a();
            MBTempContainer mBTempContainer = MBTempContainer.this;
            Handler handler = mBTempContainer.f29147T;
            if (handler != null) {
                handler.removeCallbacks(mBTempContainer.f29150W);
            }
        }
    }

    public final class p extends com.mbridge.msdk.video.module.listener.impl.f {
        private p() {
        }

        @Override // com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
        public void a(int i7, Object obj) {
            super.a(i7, obj);
            if (((AbstractJSContainer) MBTempContainer.this).k) {
                try {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (!TextUtils.isEmpty(str)) {
                            JSONObject jSONObject = new JSONObject(str);
                            MBTempContainer.this.f29129A = jSONObject.getInt("Alert_window_status");
                            MBTempContainer.this.f29130B = jSONObject.getInt("complete_info");
                        }
                    }
                } catch (Exception e2) {
                    p0.b("NotifyListener", e2.getMessage());
                }
            }
            if (i7 != 2) {
                if (i7 == 121) {
                    MBTempContainer.this.f29154d0 = true;
                    MBTempContainer.this.f29171u.b(((AbstractJSContainer) MBTempContainer.this).f30249e, ((AbstractJSContainer) MBTempContainer.this).f30248d);
                    MBTempContainer.this.f29159i0 = false;
                    return;
                }
                if (i7 == 16) {
                    if (com.mbridge.msdk.util.b.a()) {
                        MBTempContainer.this.onAdClose();
                        return;
                    } else {
                        MBTempContainer.this.getJSCommon().f();
                        return;
                    }
                }
                if (i7 == 17) {
                    MBTempContainer.this.f29154d0 = true;
                    MBridgeContainerView mBridgeContainerView = MBTempContainer.this.f29146S;
                    if (mBridgeContainerView != null) {
                        mBridgeContainerView.setRewardStatus(true);
                        return;
                    }
                    return;
                }
                switch (i7) {
                    case 10:
                        MBTempContainer.this.f29159i0 = true;
                        if (MBTempContainer.this.f29169s != null && !r0.a().a("i_l_s_t_r_i", false)) {
                            MBTempContainer.this.l();
                            if (!MBTempContainer.this.f29169s.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).f30258p || MBTempContainer.this.f29169s.isCampaignIsFiltered()) {
                                MBTempContainer.this.f29171u.a(MBTempContainer.this.f29140M);
                            }
                            com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.f29169s, ((AbstractJSContainer) MBTempContainer.this).f30248d, MBTempContainer.this.f29174x);
                            break;
                        }
                        break;
                }
            }
            if (i7 == 12) {
                try {
                } catch (Throwable th) {
                    p0.b("NotifyListener", th.getMessage());
                }
                String string = obj instanceof String ? obj.toString() : "Play error but has no message.";
                com.mbridge.msdk.video.bt.module.orglistener.f.a(MBTempContainer.this.getContext(), MBTempContainer.this.f29169s, ((AbstractJSContainer) MBTempContainer.this).f30248d, string, MBTempContainer.this.f29174x);
                if (!MBTempContainer.this.f29159i0) {
                    if (((AbstractJSContainer) MBTempContainer.this).f30250f.C() == 0) {
                        MBTempContainer.this.f29171u.a(MBTempContainer.this.f29140M, "play error");
                        MBTempContainer.this.f29159i0 = false;
                        MBTempContainer.this.onAdClose();
                        return;
                    } else {
                        MBTempContainer.this.l();
                        if (MBTempContainer.this.f29169s == null || !MBTempContainer.this.f29169s.isDynamicView() || !((AbstractJSContainer) MBTempContainer.this).f30258p || MBTempContainer.this.f29169s.isCampaignIsFiltered()) {
                            MBTempContainer.this.f29171u.a(MBTempContainer.this.f29140M);
                        }
                    }
                }
            }
            MBTempContainer.this.getJSVideoModule().videoOperate(i7 == 2 ? 6 : 3);
            MBTempContainer.this.f29159i0 = false;
            if (MBTempContainer.this.f29164o0 == null || i7 != 2) {
                return;
            }
            p0.b("omsdk", "mbtc skip");
            try {
                v7.i iVar = MBTempContainer.this.f29164o0.f38561a;
                android.support.v4.media.session.a.c(iVar);
                iVar.f38338e.a("skipped", null);
                MBTempContainer.this.f29164o0 = null;
            } catch (Exception e10) {
                p0.a("omsdk", e10.getMessage());
            }
        }

        public /* synthetic */ p(MBTempContainer mBTempContainer, b bVar) {
            this();
        }
    }

    public MBTempContainer(Context context) {
        super(context);
        this.f29174x = 1;
        this.f29175y = "";
        this.f29129A = com.mbridge.msdk.foundation.same.a.f25457F;
        this.f29131C = false;
        this.f29136I = "";
        this.f29138K = new ArrayList();
        this.f29139L = 0;
        this.f29141N = false;
        this.f29143P = false;
        this.f29144Q = new k.a();
        this.f29147T = new Handler();
        this.f29148U = 0;
        this.f29149V = 0;
        this.f29150W = new b();
        this.f29151a0 = new c();
        this.f29153c0 = false;
        this.f29154d0 = false;
        this.f29155e0 = false;
        this.f29157g0 = false;
        this.f29158h0 = false;
        this.f29159i0 = false;
        this.f29160j0 = false;
        this.f29161k0 = false;
        this.l0 = false;
        this.f29163n0 = null;
        this.f29164o0 = null;
        this.f29165p0 = null;
        this.f29166q0 = new f();
        this.f29168r0 = false;
        init(context);
    }

    private int getBufferTimeout() {
        try {
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC == null) {
                com.mbridge.msdk.videocommon.setting.b.b().a();
            }
            if (aVarC != null) {
                return (int) aVarC.i();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 5;
    }

    private int getCloseBtnTime() {
        CampaignEx campaignEx = this.f29169s;
        if (campaignEx == null) {
            return 1;
        }
        boolean zA = u0.a(MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE, campaignEx.getendcard_url());
        int iC = u0.c(this.f29169s.getendcard_url(), MBridgeConstans.DYNAMIC_VIEW_KEY_CLOSE_BTN_DELATE);
        return (!zA || iC < 0) ? this.f29169s.getCbd() > -2 ? this.f29169s.getCbd() : this.f30250f.i() : iC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdClose() {
        int i7;
        try {
            com.mbridge.msdk.video.bt.module.listener.b bVar = this.f29172v;
            if (bVar == null) {
                Activity activity = this.f30247c;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (this.k && ((i7 = this.f30255m) == com.mbridge.msdk.foundation.same.a.H || i7 == com.mbridge.msdk.foundation.same.a.f25459I)) {
                boolean z3 = true;
                if (this.f29130B != 1) {
                    z3 = false;
                }
                bVar.a(z3, this.f29129A);
            }
            this.f29172v.a(this.f29175y, this.f29154d0, this.f30252h);
        } catch (Exception unused) {
            Activity activity2 = this.f30247c;
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    public boolean canBackPress() {
        MBridgeContainerView mBridgeContainerView = this.f29146S;
        return mBridgeContainerView == null || mBridgeContainerView.canBackPress();
    }

    public void defaultLoad(int i7, String str) {
        int i9;
        superDefaultLoad(i7, str);
        CampaignEx campaignEx = this.f29169s;
        if (campaignEx != null && !campaignEx.isDynamicView()) {
            this.f29169s.setTemplateRenderSucc(false);
        }
        if (!isLoadSuccess()) {
            b(i7, str);
            Activity activity = this.f30247c;
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        b bVar = null;
        if (this.f29169s.getPlayable_ads_without_video() == 2) {
            this.f29146S.setCampaign(this.f29169s);
            this.f29146S.addOrderViewData(this.f29138K);
            this.f29146S.setUnitID(this.f30248d);
            this.f29146S.setCloseDelayTime(getCloseBtnTime());
            this.f29146S.setPlayCloseBtnTm(this.f30250f.u());
            this.f29146S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.h(this.f29169s, this.f29170t, this.f30252h, getInnerPlacementId(), this.f30248d, new n(this, bVar), this.f30250f.A(), this.f30258p));
            this.f29146S.preLoadData(this.f29176z);
            this.f29176z.getJSCommon().g(this.j);
            this.f29146S.showPlayableView();
        } else {
            b(i7, str);
            this.f29152b0.setVisibility(8);
            loadModuleDatas();
            int iE = this.f30250f.E();
            int h5CloseType = getH5CloseType();
            int i10 = h5CloseType != 0 ? h5CloseType : iE;
            CampaignEx campaignEx2 = this.f29169s;
            if (campaignEx2 != null && campaignEx2.isDynamicView()) {
                this.mbridgeVideoView.setContainerViewOnNotifyListener(new m(this.f30247c, this.f29169s));
            }
            CampaignEx campaignEx3 = this.f29169s;
            int iF = (campaignEx3 == null || campaignEx3.getVst() <= -2) ? this.f30250f.F() : this.f29169s.getVst();
            CampaignEx campaignEx4 = this.f29169s;
            if (campaignEx4 != null && campaignEx4.getDynamicTempCode() == 5 && (i9 = this.f29174x) > 1) {
                iF = a(iF, i9);
                this.f29169s.setVst(iF);
            }
            int i11 = iF;
            this.mbridgeVideoView.setVideoSkipTime(i11);
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            mBridgeVideoView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.m(mBridgeVideoView, this.f29146S, this.f29169s, this.f30252h, this.f29170t, getInnerPlacementId(), this.f30248d, i10, i11, new p(this, bVar), this.f30250f.A(), this.f30258p, this.f30250f.C()));
            this.mbridgeVideoView.setAdSession(this.f29163n0);
            this.mbridgeVideoView.setVideoEvents(this.f29164o0);
            this.mbridgeVideoView.defaultShow();
            MBridgeContainerView mBridgeContainerView = this.f29146S;
            mBridgeContainerView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.b(this.mbridgeVideoView, mBridgeContainerView, this.f29169s, this.f30252h, this.f29170t, getInnerPlacementId(), this.f30248d, new m(this.f30247c, this.f29169s), this.f30250f.A(), this.f30258p));
            this.f29146S.defaultShow();
        }
        q();
    }

    public int findID(String str) {
        return h0.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return h0.a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public MBridgeContainerView findMBridgeContainerView() {
        return (MBridgeContainerView) findViewById(findID("mbridge_video_templete_container"));
    }

    public MBridgeVideoView findMBridgeVideoView() {
        return (MBridgeVideoView) findViewById(findID("mbridge_video_templete_videoview"));
    }

    public WindVaneWebView findWindVaneWebView() {
        try {
            if (!this.f30258p) {
                a.C0301a c0301aA = this.k ? com.mbridge.msdk.videocommon.a.a(287, this.f29169s) : com.mbridge.msdk.videocommon.a.a(94, this.f29169s);
                if (c0301aA == null || !c0301aA.c()) {
                    return null;
                }
                if (this.k) {
                    com.mbridge.msdk.videocommon.a.b(287, this.f29169s);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f29169s);
                }
                WindVaneWebView windVaneWebViewB = c0301aA.b();
                if (this.f29157g0) {
                    windVaneWebViewB.setWebViewTransparent();
                }
                return windVaneWebViewB;
            }
            CampaignEx campaignEx = this.f29169s;
            if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
                return null;
            }
            a.C0301a c0301aB = com.mbridge.msdk.videocommon.a.b(this.f30248d + "_" + this.f29169s.getId() + "_" + this.f29169s.getRequestId() + "_" + this.f29169s.getRewardTemplateMode().e());
            if (c0301aB != null) {
                return c0301aB.b();
            }
            return null;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }

    public C4529a getAdEvents() {
        return this.f29165p0;
    }

    public AbstractC4530b getAdSession() {
        return this.f29163n0;
    }

    public CampaignEx getCampaign() {
        return this.f29169s;
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public int getH5CloseType() {
        com.mbridge.msdk.video.signal.impl.k kVarB = b(this.f29169s);
        if (kVarB != null) {
            return kVarB.l();
        }
        return 0;
    }

    public int getH5DialogRole() {
        if (getJSCommon() != null) {
            return getJSCommon().d();
        }
        return 1;
    }

    public int getH5MuteState() {
        com.mbridge.msdk.video.signal.impl.k kVarB = b(this.f29169s);
        if (kVarB != null) {
            return kVarB.m();
        }
        return 0;
    }

    public String getInstanceId() {
        return this.f29175y;
    }

    public boolean getIsShowingTransparent() {
        com.mbridge.msdk.video.signal.impl.k kVarB = b(this.f29169s);
        if (kVarB != null) {
            return kVarB.p();
        }
        return false;
    }

    public int getLayoutID() {
        return findLayout(this.f29157g0 ? "mbridge_reward_activity_video_templete_transparent" : "mbridge_reward_activity_video_templete");
    }

    public w7.b getVideoEvents() {
        return this.f29164o0;
    }

    public void init(Context context) {
        this.f29142O = LayoutInflater.from(context);
    }

    public boolean initViews() {
        View viewFindViewById = findViewById(findID("mbridge_video_templete_progressbar"));
        this.f29152b0 = viewFindViewById;
        return viewFindViewById != null;
    }

    public boolean isHasDestoryed() {
        return this.f29131C;
    }

    public boolean isLoadSuccess() {
        return this.f29143P;
    }

    public void loadModuleDatas() {
        int i7;
        int i9;
        int h5MuteState = getH5MuteState();
        if (h5MuteState != 0) {
            this.j = h5MuteState;
        }
        int iE = this.f30250f.E();
        int h5CloseType = getH5CloseType();
        int i10 = h5CloseType != 0 ? h5CloseType : iE;
        this.mbridgeVideoView.setSoundState(this.j);
        this.mbridgeVideoView.setCampaign(this.f29169s);
        this.mbridgeVideoView.setPlayURL(this.f29170t.g());
        CampaignEx campaignEx = this.f29169s;
        int iF = (campaignEx == null || campaignEx.getVst() <= -2) ? this.f30250f.F() : this.f29169s.getVst();
        CampaignEx campaignEx2 = this.f29169s;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (i9 = this.f29174x) > 1) {
            iF = a(iF, i9);
            this.f29169s.setVst(iF);
        }
        this.mbridgeVideoView.setVideoSkipTime(iF);
        this.mbridgeVideoView.setCloseAlert(this.f30250f.h());
        this.mbridgeVideoView.setBufferTimeout(getBufferTimeout());
        int i11 = iF;
        this.mbridgeVideoView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.n(this.f29176z, this.f29169s, this.f30252h, this.f29170t, getInnerPlacementId(), this.f30248d, i10, iF, new p(this, null), this.f30250f.A(), this.f30258p, this.f30250f.C()));
        this.mbridgeVideoView.setShowingTransparent(this.f29157g0);
        this.mbridgeVideoView.setAdSession(this.f29163n0);
        if (this.k && ((i7 = this.f30255m) == com.mbridge.msdk.foundation.same.a.H || i7 == com.mbridge.msdk.foundation.same.a.f25459I)) {
            this.mbridgeVideoView.setIVRewardEnable(i7, this.f30256n, this.f30257o);
            this.mbridgeVideoView.setDialogRole(getH5DialogRole());
        }
        this.f29146S.setCampaign(this.f29169s);
        this.f29146S.addOrderViewData(this.f29138K);
        this.f29146S.setUnitID(this.f30248d);
        this.f29146S.setCloseDelayTime(getCloseBtnTime());
        this.f29146S.setPlayCloseBtnTm(this.f30250f.u());
        this.f29146S.setVideoInteractiveType(this.f30250f.D());
        this.f29146S.setEndscreenType(this.f30250f.m());
        this.f29146S.setVideoSkipTime(i11);
        this.f29146S.setShowingTransparent(this.f29157g0);
        this.f29146S.setJSFactory(this.f29176z);
        this.f29176z.getJSCommon().g(this.j);
        if (this.f29169s.getPlayable_ads_without_video() == 2) {
            this.f29146S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.h(this.f29169s, this.f29170t, this.f30252h, getInnerPlacementId(), this.f30248d, new n(this, null), this.f30250f.A(), this.f30258p));
            this.f29146S.preLoadData(this.f29176z);
            this.f29146S.showPlayableView();
        } else {
            this.f29146S.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.c(this.f29176z, this.f29169s, this.f30252h, this.f29170t, getInnerPlacementId(), this.f30248d, new m(this.f30247c, this.f29169s), this.f30250f.A(), this.f30258p));
            this.f29146S.preLoadData(this.f29176z);
            this.mbridgeVideoView.preLoadData(this.f29176z);
        }
        if (this.f29157g0) {
            this.f29146S.setMBridgeClickMiniCardViewTransparent();
        }
    }

    public void onBackPressed() {
        MBridgeContainerView mBridgeContainerView;
        MBridgeContainerView mBridgeContainerView2;
        MBridgeVideoView mBridgeVideoView;
        MBridgeVideoView mBridgeVideoView2;
        if (this.f29157g0 && (mBridgeVideoView2 = this.mbridgeVideoView) != null) {
            mBridgeVideoView2.notifyVideoClose();
            return;
        }
        CampaignEx campaignEx = this.f29169s;
        if (((campaignEx != null && campaignEx.getRewardTemplateMode() != null && this.f29169s.getRewardTemplateMode().f() == 5002010) || this.f29159i0) && (mBridgeVideoView = this.mbridgeVideoView) != null) {
            if (!mBridgeVideoView.isMiniCardShowing()) {
                this.mbridgeVideoView.onBackPress();
                return;
            }
            MBridgeContainerView mBridgeContainerView3 = this.f29146S;
            if (mBridgeContainerView3 != null) {
                mBridgeContainerView3.onMiniEndcardBackPress();
                return;
            }
            return;
        }
        if (this.f29161k0 && (mBridgeContainerView2 = this.f29146S) != null) {
            mBridgeContainerView2.onPlayableBackPress();
            return;
        }
        if (this.f29160j0 && (mBridgeContainerView = this.f29146S) != null) {
            mBridgeContainerView.onEndcardBackPress();
        }
        if (getJSCommon().a()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().e();
                return;
            }
            return;
        }
        if (!canBackPress()) {
            p0.a(f29128s0, "onBackPressed can't excute");
            return;
        }
        Activity activity = this.f30247c;
        if (activity == null || this.f30258p || this.l0) {
            return;
        }
        this.l0 = true;
        activity.onBackPressed();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate() {
        k();
        try {
            A();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        this.l0 = false;
        try {
            if (this.f30258p) {
                CampaignEx campaignEx = this.f29169s;
                if (campaignEx == null || !campaignEx.isDynamicView()) {
                    this.f29171u = new com.mbridge.msdk.video.bt.module.orglistener.c(this.f29172v, this.f29175y);
                } else {
                    this.f29171u = new com.mbridge.msdk.video.bt.module.orglistener.d(getContext(), this.k, this.f30250f, this.f29169s, this.f29171u, getInnerPlacementId(), this.f30248d);
                }
            } else {
                this.f29171u = new com.mbridge.msdk.video.bt.module.orglistener.d(getContext(), this.k, this.f30250f, this.f29169s, this.f29171u, getInnerPlacementId(), this.f30248d);
            }
            registerErrorListener(new com.mbridge.msdk.video.bt.module.orglistener.e(this.f29140M, this.f29171u));
            a(this.f30250f, this.f29169s);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (!h0.a(layoutID)) {
                b("layoutID not found");
                return;
            }
            View viewInflate = this.f29142O.inflate(layoutID, (ViewGroup) null);
            this.f29167r = viewInflate;
            addView(viewInflate, getContentLayoutParams());
            x();
            if (n()) {
                this.f29143P = true;
                p();
                return;
            }
            this.f29144Q.onError("not found View IDS");
            Activity activity = this.f30247c;
            if (activity != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            b("onCreate error" + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        if (this.f29131C) {
            return;
        }
        this.f29131C = true;
        super.onDestroy();
        try {
            if (com.mbridge.msdk.util.b.a()) {
                setChinaDestroy();
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.releasePlayer();
            }
            WindVaneWebView windVaneWebView = this.f29145R;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f29145R.clearWebView();
                this.f29145R.release();
            }
            if (this.f29172v != null) {
                this.f29172v = null;
            }
            this.f29147T.removeCallbacks(this.f29150W);
            this.f29147T.removeCallbacks(this.f29151a0);
            getJSCommon().release();
            if (this.k) {
                com.mbridge.msdk.setting.h.b().g(this.f30248d);
            }
            if (!this.f29153c0) {
                r();
            }
            if (!this.f29156f0) {
                s();
            }
            com.mbridge.msdk.mbsignalcommon.mraid.d dVar = this.f29162m0;
            if (dVar != null) {
                dVar.d();
            }
            if (this.f29163n0 != null) {
                p0.b("omsdk", "tc onDestroy");
                this.f29163n0.e();
                this.f29163n0.c();
                this.f29163n0 = null;
            }
            if (!this.f30258p) {
                if (isLoadSuccess()) {
                    this.f29147T.postDelayed(new g(), 100L);
                } else {
                    Activity activity = this.f30247c;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }
            if (!this.f29156f0) {
                s();
            }
            com.mbridge.msdk.video.bt.component.d.c().a(this.f29175y);
        } catch (Throwable th) {
            p0.a(f29128s0, th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        super.onPause();
        this.f29155e0 = true;
        try {
            getJSVideoModule().videoOperate(2);
            MBridgeContainerView mBridgeContainerView = this.f29146S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnPause();
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            p0.b(f29128s0, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        Activity activity;
        super.onResume();
        t();
        try {
            if (this.mbridgeVideoView != null && !o() && !this.mbridgeVideoView.isMiniCardShowing() && !com.mbridge.msdk.foundation.feedback.b.f25412f) {
                this.mbridgeVideoView.setCover(false);
            }
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView != null) {
                mBridgeVideoView.onActivityResume();
            }
            MBridgeContainerView mBridgeContainerView = this.f29146S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.setOnResume();
            }
            if (this.f29155e0 && !o() && !com.mbridge.msdk.foundation.feedback.b.f25412f) {
                getJSVideoModule().videoOperate(1);
            }
            Activity activity2 = this.f30247c;
            if (activity2 != null) {
                u0.a(activity2.getWindow().getDecorView());
            }
            if (this.f29157g0 && this.f29158h0 && (activity = this.f30247c) != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            p0.b(f29128s0, th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        super.onStop();
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setCover(true);
            this.mbridgeVideoView.onActivityStop();
        }
    }

    public void preload() {
    }

    public void receiveSuccess() {
        p0.a(f29128s0, "receiveSuccess ,start hybrid");
        this.f29147T.removeCallbacks(this.f29151a0);
        this.f29147T.postDelayed(this.f29166q0, 250L);
    }

    public void registerErrorListener(k kVar) {
        this.f29144Q = kVar;
    }

    public void setAdEvents(C4529a c4529a) {
        this.f29165p0 = c4529a;
        com.mbridge.msdk.video.signal.factory.b bVar = this.f29176z;
        if (bVar == null || bVar.getJSCommon() == null) {
            return;
        }
        this.f29176z.getJSCommon().setAdEvents(c4529a);
    }

    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f29163n0 = abstractC4530b;
        com.mbridge.msdk.video.signal.factory.b bVar = this.f29176z;
        if (bVar != null && bVar.getJSCommon() != null) {
            this.f29176z.getJSCommon().setAdSession(abstractC4530b);
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setAdSession(abstractC4530b);
        }
    }

    public void setCamPlayOrderCallback(com.mbridge.msdk.video.dynview.listener.a aVar, int i7) {
        this.f29173w = aVar;
        this.f29174x = i7;
    }

    public void setCampOrderViewData(List<CampaignEx> list, int i7) {
        if (list != null) {
            this.f29138K = list;
        }
        this.f29139L = i7;
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f29169s = campaignEx;
        if (campaignEx != null) {
            com.mbridge.msdk.foundation.same.report.metrics.c cVarB = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(campaignEx.getCurrentLocalRid());
            this.f29140M = cVarB;
            if (cVarB == null) {
                this.f29140M = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            this.f29140M.i(campaignEx.getCurrentLocalRid());
            this.f29140M.a(campaignEx);
            if (TextUtils.isEmpty(campaignEx.getCampaignUnitId()) && !TextUtils.isEmpty(this.f30248d)) {
                campaignEx.setCampaignUnitId(this.f30248d);
            }
            AppletsModel appletsModel = AppletModelManager.getInstance().get(campaignEx);
            if (appletsModel != null) {
                this.f29168r0 = appletsModel.isSupportWxScheme();
            }
            com.mbridge.msdk.foundation.feedback.b.b().a(campaignEx.getCampaignUnitId() + "_1", campaignEx);
        }
    }

    public void setCampaignDownLoadTask(com.mbridge.msdk.videocommon.download.a aVar) {
        this.f29170t = aVar;
    }

    public void setCampaignExpired(boolean z3) {
        try {
            CampaignEx campaignEx = this.f29169s;
            if (campaignEx != null) {
                if (z3) {
                    campaignEx.setSpareOfferFlag(1);
                    if (!com.mbridge.msdk.util.b.a()) {
                        com.mbridge.msdk.videocommon.setting.c cVar = this.f30250f;
                        if (cVar != null) {
                            if (cVar.A() == 1) {
                                this.f29169s.setCbt(1);
                            } else {
                                this.f29169s.setCbt(0);
                            }
                        }
                    } else if (this.f30254l) {
                        this.f29169s.setCbt(0);
                    } else {
                        com.mbridge.msdk.videocommon.setting.c cVar2 = this.f30250f;
                        if (cVar2 != null) {
                            if (cVar2.A() == 1) {
                                this.f29169s.setCbt(1);
                            } else {
                                this.f29169s.setCbt(0);
                            }
                        }
                    }
                } else {
                    campaignEx.setSpareOfferFlag(0);
                    this.f29169s.setCbt(0);
                }
            }
        } catch (Exception e2) {
            p0.b(f29128s0, e2.getMessage());
        }
    }

    public void setDeveloperExtraData(String str) {
        this.f29137J = str;
    }

    public void setInstanceId(String str) {
        this.f29175y = str;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29176z = bVar;
    }

    public void setMBridgeTempCallback(com.mbridge.msdk.video.bt.module.listener.b bVar) {
        this.f29172v = bVar;
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setMediaPlayerUrl(String str) {
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11, int i12) {
        this.f29132D = i7;
        this.f29133E = i9;
        this.f29134F = i10;
        this.f29135G = i11;
        this.H = i12;
        String strA = c0.a(i7, i9, i10, i11, i12);
        this.f29136I = strA;
        p0.b(f29128s0, strA);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.f29136I)) {
            getJSCommon().a(this.f29136I);
            if (this.f29145R != null && !TextUtils.isEmpty(this.f29136I)) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29145R, "oncutoutfetched", Base64.encodeToString(this.f29136I.getBytes(), 0));
            }
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setNotchPadding(i9, i10, i11, i12);
        }
        MBridgeContainerView mBridgeContainerView = this.f29146S;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.setNotchPadding(i7, i9, i10, i11, i12);
        }
    }

    public void setShowRewardListener(com.mbridge.msdk.video.bt.module.orglistener.h hVar) {
        this.f29171u = hVar;
    }

    public void setShowingTransparent() {
        Activity activity;
        boolean isShowingTransparent = getIsShowingTransparent();
        this.f29157g0 = isShowingTransparent;
        if (isShowingTransparent) {
            return;
        }
        int iA = h0.a(getContext(), "mbridge_reward_theme", TtmlNode.TAG_STYLE);
        if (!h0.a(iA) || (activity = this.f30247c) == null) {
            return;
        }
        activity.setTheme(iA);
    }

    public void setVideoEvents(w7.b bVar) {
        this.f29164o0 = bVar;
        com.mbridge.msdk.video.signal.factory.b bVar2 = this.f29176z;
        if (bVar2 != null && bVar2.getJSCommon() != null) {
            this.f29176z.getJSCommon().setVideoEvents(bVar);
        }
        MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
        if (mBridgeVideoView != null) {
            mBridgeVideoView.setVideoEvents(bVar);
        }
    }

    public void setWebViewFront(int i7) {
        this.f29149V = i7;
    }

    public void superDefaultLoad(int i7, String str) {
        this.f29147T.removeCallbacks(this.f29150W);
        this.f29147T.removeCallbacks(this.f29151a0);
        this.f29144Q.a(true);
        WindVaneWebView windVaneWebView = this.f29145R;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }

    private void A() {
        AppletsModel appletsModel;
        if (this.f29169s == null) {
            return;
        }
        try {
            appletsModel = AppletModelManager.getInstance().get(this.f29169s);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            appletsModel = null;
        }
        if (appletsModel != null) {
            try {
                if (appletsModel.can(0)) {
                    appletsModel.setUserClick(false);
                    appletsModel.requestWxAppletsScheme(0, new l(this.f29169s));
                }
            } catch (Exception e10) {
                appletsModel.clearRequestState();
                if (MBridgeConstans.DEBUG) {
                    e10.printStackTrace();
                }
            }
        }
    }

    private void k() {
        if (this.f30250f == null) {
            this.f30250f = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f30248d, this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            MBridgeVideoView mBridgeVideoView = this.mbridgeVideoView;
            if (mBridgeVideoView == null || mBridgeVideoView.notifyListener == null) {
                eVar.a("notify_listener", 0);
            } else {
                eVar.a("notify_listener", 1);
                com.mbridge.msdk.video.module.listener.a aVar = this.mbridgeVideoView.notifyListener;
                if (aVar instanceof com.mbridge.msdk.video.module.listener.impl.n) {
                    eVar.a("listener_type", 1);
                } else if (aVar instanceof com.mbridge.msdk.video.module.listener.impl.m) {
                    eVar.a("listener_type", 2);
                } else {
                    eVar.a("listener_type", 3);
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = this.f29140M;
            if (cVar != null) {
                cVar.a("2000130", eVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (isLoadSuccess()) {
            this.f30247c.runOnUiThread(new a());
        }
    }

    private void q() {
        AbstractC4530b abstractC4530b = this.f29163n0;
        if (abstractC4530b != null) {
            try {
                MBridgeContainerView mBridgeContainerView = this.f29146S;
                v7.e eVar = v7.e.f38322d;
                abstractC4530b.a(mBridgeContainerView, eVar);
                View view = this.f29152b0;
                if (view != null) {
                    this.f29163n0.a(view, eVar);
                }
                WindVaneWebView windVaneWebView = this.f29145R;
                if (windVaneWebView != null) {
                    this.f29163n0.a(windVaneWebView, eVar);
                }
                this.mbridgeVideoView.setVideoEvents(this.f29164o0);
                this.f29163n0.f();
                if (this.f29165p0 != null) {
                    C4034b c4034b = new C4034b();
                    p0.a("omsdk", "bt:   adEvents.loaded");
                    this.f29165p0.d(c4034b);
                    this.f29165p0.b();
                }
            } catch (Exception e2) {
                p0.a("omsdk", e2.getMessage());
            }
        }
    }

    private void r() {
        CampaignEx campaignEx;
        int i7;
        boolean z3 = true;
        try {
            this.f29153c0 = true;
            CampaignEx campaignEx2 = this.f29169s;
            if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 2) {
                this.f29154d0 = true;
            }
            w7.b bVar = this.f29164o0;
            if (bVar != null && !this.f29154d0) {
                try {
                    v7.i iVar = bVar.f38561a;
                    android.support.v4.media.session.a.c(iVar);
                    iVar.f38338e.a("skipped", null);
                    this.f29164o0 = null;
                } catch (Exception e2) {
                    p0.a("omsdk", e2.getMessage());
                }
            }
            com.mbridge.msdk.video.bt.module.orglistener.h hVar = this.f29171u;
            if (hVar != null) {
                if (this.k && ((i7 = this.f30255m) == com.mbridge.msdk.foundation.same.a.H || i7 == com.mbridge.msdk.foundation.same.a.f25459I)) {
                    if (this.f29130B != 1) {
                        z3 = false;
                    }
                    hVar.a(z3, this.f29129A);
                }
                if (!this.f29154d0) {
                    this.f30252h.a(0);
                }
                this.f29140M.a(this.f29169s);
                this.f29171u.a(this.f29140M, this.f29154d0, this.f30252h);
            }
            this.f29147T.removeCallbacks(this.f29166q0);
            if ((!this.k && !this.f30258p) || ((campaignEx = this.f29169s) != null && campaignEx.isDynamicView())) {
                u();
            }
            if (!this.f30258p) {
                if (this.k) {
                    com.mbridge.msdk.videocommon.a.b(287, this.f29169s);
                } else {
                    com.mbridge.msdk.videocommon.a.b(94, this.f29169s);
                }
            }
            MBridgeContainerView mBridgeContainerView = this.f29146S;
            if (mBridgeContainerView != null) {
                mBridgeContainerView.release();
            }
        } catch (Throwable th) {
            p0.b(f29128s0, th.getMessage(), th);
        }
    }

    private void s() {
        com.mbridge.msdk.foundation.same.report.h hVar = new com.mbridge.msdk.foundation.same.report.h(getContext());
        CampaignEx campaignEx = this.f29169s;
        if (campaignEx != null) {
            hVar.b(campaignEx.getRequestId(), this.f29169s.getRequestIdNotice(), this.f29169s.getId(), this.f30248d, com.mbridge.msdk.mbsignalcommon.mraid.c.b(this.f29169s.getId()), this.f29169s.isBidCampaign());
            com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.f29169s.getId());
            this.f29156f0 = true;
        }
    }

    private void t() {
        int i7 = this.f29148U;
        Runnable runnable = i7 == -3 ? this.f29150W : i7 == -4 ? this.f29151a0 : null;
        if (runnable != null) {
            runnable.run();
            this.f29148U = 0;
        }
    }

    private void u() {
        if (this.f29154d0) {
            if (com.mbridge.msdk.util.b.a() && checkChinaSendToServerDiff(this.f29171u)) {
                return;
            }
            p0.a(f29128s0, "sendToServerRewardInfo");
            com.mbridge.msdk.video.module.report.b.a(this.f29169s, this.f30252h, this.f30248d, this.f30251g, this.f29137J);
        }
    }

    private void v() {
        getJSCommon().setAdEvents(this.f29165p0);
        getJSCommon().setAdSession(this.f29163n0);
        getJSCommon().setVideoEvents(this.f29164o0);
        getJSCommon().g(this.j);
        getJSCommon().setUnitId(this.f30248d);
        getJSCommon().setRewardUnitSetting(this.f30250f);
        getJSCommon().a(new o(this, null));
        CampaignEx campaignEx = this.f29169s;
        if (campaignEx != null) {
            if (campaignEx.isMraid() || this.f29169s.isActiveOm()) {
                com.mbridge.msdk.mbsignalcommon.mraid.d dVar = new com.mbridge.msdk.mbsignalcommon.mraid.d(getContext());
                this.f29162m0 = dVar;
                dVar.c();
                this.f29162m0.a();
                this.f29162m0.a(new i());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("temp_container", getWidth() + TextureRenderKeys.KEY_IS_X + getHeight());
            if (this.f29145R != null) {
                eVar.a("web_view", this.f29145R.getWidth() + TextureRenderKeys.KEY_IS_X + this.f29145R.getHeight());
            }
            if (this.mbridgeVideoView != null) {
                eVar.a("mbridge_video_view", this.mbridgeVideoView.getWidth() + TextureRenderKeys.KEY_IS_X + this.mbridgeVideoView.getHeight());
                if (this.mbridgeVideoView.mPlayerView != null) {
                    eVar.a("player_view", this.mbridgeVideoView.mPlayerView.getWidth() + TextureRenderKeys.KEY_IS_X + this.mbridgeVideoView.mPlayerView.getHeight());
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar = this.f29140M;
            if (cVar != null) {
                cVar.a("2000136", eVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (isLoadSuccess()) {
            this.f30247c.runOnUiThread(new j());
        }
    }

    public boolean n() {
        this.f29145R = findWindVaneWebView();
        MBridgeVideoView mBridgeVideoViewFindMBridgeVideoView = findMBridgeVideoView();
        this.mbridgeVideoView = mBridgeVideoViewFindMBridgeVideoView;
        mBridgeVideoViewFindMBridgeVideoView.setVideoLayout(this.f29169s);
        this.mbridgeVideoView.setIsIV(this.k);
        this.mbridgeVideoView.setUnitId(this.f30248d);
        this.mbridgeVideoView.setCamPlayOrderCallback(this.f29173w, this.f29138K, this.f29174x, this.f29139L);
        if (this.f30258p) {
            this.mbridgeVideoView.setNotchPadding(this.f29133E, this.f29134F, this.f29135G, this.H);
        }
        MBridgeContainerView mBridgeContainerViewFindMBridgeContainerView = findMBridgeContainerView();
        this.f29146S = mBridgeContainerViewFindMBridgeContainerView;
        if (this.f30258p) {
            mBridgeContainerViewFindMBridgeContainerView.setNotchPadding(this.f29132D, this.f29133E, this.f29134F, this.f29135G, this.H);
        }
        if (r0.a().a("i_l_s_t_r_i", false)) {
            this.mbridgeVideoView.setPlayerViewAttachListener(new d());
        }
        this.mbridgeVideoView.setIPlayVideoViewLayoutCallBack(new e());
        return (this.mbridgeVideoView == null || this.f29146S == null || !initViews()) ? false : true;
    }

    public boolean o() {
        if (this.mbridgeVideoView != null) {
            return com.mbridge.msdk.util.b.a() ? this.mbridgeVideoView.isShowingAlertView() || checkChinaShowingAlertViewState() || this.mbridgeVideoView.isRewardPopViewShowing() : this.mbridgeVideoView.isShowingAlertView() || this.mbridgeVideoView.isRewardPopViewShowing();
        }
        return false;
    }

    public void p() {
        ViewGroup viewGroup;
        List<CampaignEx> list;
        WindVaneWebView windVaneWebView = this.f29145R;
        CampaignEx campaignEx = this.f29169s;
        if (campaignEx != null) {
            a1.a(windVaneWebView, campaignEx.getLocalRequestId(), this.f29169s.getLocalAllowTrackClick());
        }
        this.f29176z = new com.mbridge.msdk.video.signal.factory.b(this.f30247c, windVaneWebView, this.mbridgeVideoView, this.f29146S, this.f29169s, new o(this, null));
        CampaignEx campaignEx2 = this.f29169s;
        if (campaignEx2 != null && campaignEx2.getDynamicTempCode() == 5 && (list = this.f29138K) != null) {
            this.f29176z.a(list);
        }
        registerJsFactory(this.f29176z);
        com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f30248d, "_1"), new h());
        q();
        if (windVaneWebView == null) {
            defaultLoad(0, "preload template webview is null or load error");
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f29167r.findViewById(h0.a(getContext(), "mbridge_video_templete_webview_parent", "id"));
        windVaneWebView.setApiManagerJSFactory(this.f29176z);
        if (windVaneWebView.getParent() != null) {
            defaultLoad(0, "preload template webview is null or load error");
            return;
        }
        if (windVaneWebView.getObject() instanceof com.mbridge.msdk.video.signal.impl.k) {
            v();
            getJSContainerModule().readyStatus(((com.mbridge.msdk.video.signal.impl.k) windVaneWebView.getObject()).v());
            z();
            ((com.mbridge.msdk.video.signal.impl.k) windVaneWebView.getObject()).f30284m.onInitSuccess();
            if (this.f30258p) {
                getJSCommon().setWebViewFront(this.f29149V);
            }
        }
        if (getJSCommon().b() == 1 && (viewGroup = (ViewGroup) this.f29167r.findViewById(h0.a(getContext(), "mbridge_video_templete_webview_parent", "id"))) != null) {
            ((ViewGroup) this.f29167r).removeView(viewGroup);
            ((ViewGroup) this.f29167r).addView(viewGroup, 1);
        }
        viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
    }

    public void x() {
        if (this.f29141N) {
            setMatchParent();
        }
    }

    public void z() {
        int iG;
        int iF;
        try {
            if (this.f29145R != null) {
                int i7 = getResources().getConfiguration().orientation;
                if (getIsShowingTransparent()) {
                    iG = u0.i(getContext());
                    iF = u0.h(getContext());
                    if (com.mbridge.msdk.foundation.tools.e.a(getContext())) {
                        int iC = u0.c(getContext());
                        if (i7 == 2) {
                            iG += iC;
                        } else {
                            iF += iC;
                        }
                    }
                } else {
                    iG = u0.g(getContext());
                    iF = u0.f(getContext());
                }
                int iB = this.f29169s.getRewardTemplateMode().b();
                if (a(this.f29169s) == 1) {
                    iB = i7;
                }
                getJSNotifyProxy().a(i7, iB, iG, iF);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.mbridge.msdk.foundation.same.a.f25484l, u0.d(getContext()));
                try {
                    if (this.f30252h != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", this.f30252h.c());
                        jSONObject2.put("amount", this.f30252h.a());
                        jSONObject2.put("id", this.f30253i);
                        jSONObject.put("userId", this.f30251g);
                        jSONObject.put("reward", jSONObject2);
                        jSONObject.put("playVideoMute", this.j);
                        jSONObject.put(GearStrategyConsts.EV_EXTRA_INFO, this.f29137J);
                    }
                } catch (JSONException e2) {
                    p0.a(f29128s0, e2.getMessage());
                } catch (Exception e10) {
                    p0.a(f29128s0, e10.getMessage());
                }
                String string = jSONObject.toString();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000133", this.f29169s, eVar);
                getJSNotifyProxy().a(string);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29145R, "oncutoutfetched", Base64.encodeToString(this.f29136I.getBytes(), 0));
                getJSCommon().b(true);
                if (com.mbridge.msdk.util.b.a()) {
                    setChinaCallBackStatus(this.f29145R);
                }
                loadModuleDatas();
                this.f29147T.postDelayed(this.f29150W, 2000L);
            }
        } catch (Exception e11) {
            if (MBridgeConstans.DEBUG) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void b(String str) {
        com.mbridge.msdk.video.bt.module.orglistener.h hVar = this.f29171u;
        if (hVar != null) {
            hVar.a(this.f29140M, str);
        }
        super.b(str);
    }

    private int a(int i7, int i9) {
        List<CampaignEx> list;
        if (i7 < 0 || (list = this.f29138K) == null || list.size() == 0 || i9 <= 1) {
            return i7;
        }
        int videoLength = 0;
        for (int i10 = 0; i10 < i9 - 1; i10++) {
            if (this.f29138K.get(i10) != null) {
                videoLength += this.f29138K.get(i10).getVideoLength();
            }
        }
        if (i7 > videoLength) {
            return i7 - videoLength;
        }
        return 0;
    }

    private void b(int i7, String str) {
        try {
            com.mbridge.msdk.foundation.entity.n nVar = new com.mbridge.msdk.foundation.entity.n();
            nVar.j("2000037");
            nVar.h("code=" + i7 + ",desc=" + str);
            CampaignEx campaignEx = this.f29169s;
            nVar.t((campaignEx == null || campaignEx.getRewardTemplateMode() == null) ? "" : this.f29169s.getRewardTemplateMode().e());
            nVar.u(this.f30248d);
            CampaignEx campaignEx2 = this.f29169s;
            nVar.b(campaignEx2 != null ? campaignEx2.getId() : "");
            CampaignEx campaignEx3 = this.f29169s;
            if (campaignEx3 != null && !TextUtils.isEmpty(campaignEx3.getRequestId())) {
                nVar.n(this.f29169s.getRequestId());
            }
            CampaignEx campaignEx4 = this.f29169s;
            if (campaignEx4 != null && !TextUtils.isEmpty(campaignEx4.getRequestIdNotice())) {
                nVar.o(this.f29169s.getRequestIdNotice());
            }
            int iS = l0.s(getContext());
            nVar.c(iS);
            nVar.l(l0.a(getContext(), iS));
            com.mbridge.msdk.foundation.same.report.o.i(nVar);
        } catch (Throwable th) {
            p0.b(f29128s0, th.getMessage(), th);
        }
    }

    public class h implements com.mbridge.msdk.foundation.feedback.a {
        public h() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            MBTempContainer.this.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBTempContainer.f29128s0, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBTempContainer.this.f29145R, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            MBTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBTempContainer.f29128s0, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBTempContainer.this.f29145R, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            MBTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBTempContainer.f29128s0, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBTempContainer.this.f29145R, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public MBTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29174x = 1;
        this.f29175y = "";
        this.f29129A = com.mbridge.msdk.foundation.same.a.f25457F;
        this.f29131C = false;
        this.f29136I = "";
        this.f29138K = new ArrayList();
        this.f29139L = 0;
        this.f29141N = false;
        this.f29143P = false;
        this.f29144Q = new k.a();
        this.f29147T = new Handler();
        this.f29148U = 0;
        this.f29149V = 0;
        this.f29150W = new b();
        this.f29151a0 = new c();
        this.f29153c0 = false;
        this.f29154d0 = false;
        this.f29155e0 = false;
        this.f29157g0 = false;
        this.f29158h0 = false;
        this.f29159i0 = false;
        this.f29160j0 = false;
        this.f29161k0 = false;
        this.l0 = false;
        this.f29163n0 = null;
        this.f29164o0 = null;
        this.f29165p0 = null;
        this.f29166q0 = new f();
        this.f29168r0 = false;
        init(context);
    }
}
