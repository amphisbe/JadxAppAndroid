package com.mbridge.msdk.reward.player;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.reward.adapter.RewardUnitCacheManager;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.video.bt.module.MBTempContainer;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.bt.module.orglistener.h;
import com.mbridge.msdk.video.module.MBridgeVideoView;
import com.mbridge.msdk.video.signal.activity.AbstractJSActivity;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.videocommon.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public class MBRewardVideoActivity extends AbstractJSActivity {
    public static String INTENT_EXTRADATA = "extraData";
    public static String INTENT_ISBID = "isBid";
    public static String INTENT_ISBIG_OFFER = "isBigOffer";
    public static String INTENT_ISIV = "isIV";
    public static String INTENT_IVREWARD_MODETYPE = "ivRewardMode";
    public static String INTENT_IVREWARD_VALUE = "ivRewardValue";
    public static String INTENT_IVREWARD_VALUETYPE = "ivRewardValueType";
    public static String INTENT_LOCAL_REQUEST_ID = "lRid";
    public static String INTENT_MUTE = "mute";
    public static String INTENT_REWARD = "reward";
    public static String INTENT_UNITID = "unitId";
    public static String INTENT_USERID = "userId";
    public static String SAVE_STATE_KEY_REPORT = "hasRelease";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private MBridgeBTContainer f27360A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private WindVaneWebView f27361B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.listener.a f27362C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f27363D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f27364E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f27365F;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private String f27372N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.metrics.c f27373O;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f27375Q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f27387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f27388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f27389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.entity.c f27390i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f27392m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27393n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f27394o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f27397r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.c f27398s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.download.a f27401v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CampaignEx f27402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<com.mbridge.msdk.videocommon.download.a> f27403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<CampaignEx> f27404y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private MBTempContainer f27405z;
    private int j = 2;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f27391l = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f27395p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f27396q = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f27399t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f27400u = false;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f27366G = 1;
    private int H = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f27367I = 0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f27368J = 0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f27369K = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f27370L = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f27371M = 0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f27374P = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private AbstractC4530b f27376R = null;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private w7.b f27377S = null;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private C4529a f27378T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private long f27379U = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private String f27380V = "";

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Boolean f27381W = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f27382X = 0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f27383Y = false;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f27384Z = false;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.a f27385a0 = new a();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.d f27386b0 = new b();

    public class a implements com.mbridge.msdk.video.dynview.listener.a {
        public a() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.a
        public void a(Map<String, Object> map) {
            if (map == null) {
                return;
            }
            if (map.containsKey("mute")) {
                MBRewardVideoActivity.this.j = ((Integer) map.get("mute")).intValue();
            }
            if (map.containsKey("position")) {
                int iIntValue = ((Integer) map.get("position")).intValue();
                if (MBRewardVideoActivity.this.f27404y == null || MBRewardVideoActivity.this.f27404y.size() <= 0 || iIntValue < 1) {
                    return;
                }
                MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
                mBRewardVideoActivity.f27402w = (CampaignEx) mBRewardVideoActivity.f27404y.get(iIntValue);
                MBRewardVideoActivity.m(MBRewardVideoActivity.this);
                int i7 = iIntValue - 1;
                if (MBRewardVideoActivity.this.f27404y.get(i7) != null) {
                    MBRewardVideoActivity mBRewardVideoActivity2 = MBRewardVideoActivity.this;
                    MBRewardVideoActivity.b(mBRewardVideoActivity2, ((CampaignEx) mBRewardVideoActivity2.f27404y.get(i7)).getVideoLength());
                }
                MBRewardVideoActivity mBRewardVideoActivity3 = MBRewardVideoActivity.this;
                MBRewardVideoActivity.this.f27402w.setVideoCompleteTime(mBRewardVideoActivity3.a(mBRewardVideoActivity3.f27402w.getVideoCompleteTime(), MBRewardVideoActivity.this.f27366G));
                MBRewardVideoActivity.this.f27402w.setShowIndex(MBRewardVideoActivity.this.f27366G);
                MBRewardVideoActivity.this.f27402w.setShowType(1);
                MBRewardVideoActivity mBRewardVideoActivity4 = MBRewardVideoActivity.this;
                mBRewardVideoActivity4.c(mBRewardVideoActivity4.f27402w);
            }
        }
    }

    public class d implements com.mbridge.msdk.foundation.feedback.a {
        public d() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            MBRewardVideoActivity.this.onPause();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            MBRewardVideoActivity.this.onResume();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            MBRewardVideoActivity.this.onResume();
        }
    }

    public static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.mbridge.msdk.videocommon.download.a> f27410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f27411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f27412c;

        public e(List<com.mbridge.msdk.videocommon.download.a> list, String str, String str2) {
            this.f27410a = list;
            this.f27411b = str;
            this.f27412c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                List<com.mbridge.msdk.videocommon.download.a> list = this.f27410a;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (com.mbridge.msdk.videocommon.download.a aVar : this.f27410a) {
                    if (aVar != null && aVar.c() != null) {
                        CampaignEx campaignExC = aVar.c();
                        try {
                            AppletModelManager.getInstance().remove(campaignExC);
                        } catch (Exception e2) {
                            if (MBridgeConstans.DEBUG) {
                                p0.b("MBRewardVideoActivity", "AppletModelManager remove error", e2);
                            }
                        }
                        com.mbridge.msdk.videocommon.download.b.getInstance().c(this.f27411b, campaignExC.getRequestId() + campaignExC.getId() + campaignExC.getVideoUrlEncode());
                        if (campaignExC.getRewardTemplateMode() != null) {
                            if (!TextUtils.isEmpty(campaignExC.getRewardTemplateMode().e())) {
                                com.mbridge.msdk.videocommon.a.e(this.f27411b + "_" + campaignExC.getId() + "_" + this.f27412c + "_" + campaignExC.getRewardTemplateMode().e());
                                com.mbridge.msdk.videocommon.a.b(campaignExC.getAdType(), campaignExC);
                            }
                            if (!TextUtils.isEmpty(campaignExC.getCMPTEntryUrl())) {
                                com.mbridge.msdk.videocommon.a.e(this.f27411b + "_" + this.f27412c + "_" + campaignExC.getCMPTEntryUrl());
                            }
                            com.mbridge.msdk.videocommon.cache.a.a().a(this.f27411b, campaignExC);
                        }
                    }
                }
            } catch (Exception e10) {
                p0.a("MBRewardVideoActivity", e10.getMessage());
            }
        }
    }

    public static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.mbridge.msdk.videocommon.download.a> f27413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f27414b;

        public f(String str, List<com.mbridge.msdk.videocommon.download.a> list) {
            this.f27413a = list;
            this.f27414b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                List<com.mbridge.msdk.videocommon.download.a> list = this.f27413a;
                if (list == null || list.size() <= 0) {
                    return;
                }
                for (com.mbridge.msdk.videocommon.download.a aVar : this.f27413a) {
                    if (aVar != null && aVar.c() != null) {
                        com.mbridge.msdk.videocommon.cache.a.a().a(aVar.c(), this.f27414b);
                    }
                }
            } catch (Throwable th) {
                p0.b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    public static /* synthetic */ int m(MBRewardVideoActivity mBRewardVideoActivity) {
        int i7 = mBRewardVideoActivity.f27366G;
        mBRewardVideoActivity.f27366G = i7 + 1;
        return i7;
    }

    public void changeHalfScreenPadding(int i7) {
        int iF;
        int iG;
        int iG2;
        float f5;
        try {
            CampaignEx campaignEx = this.f27402w;
            if (campaignEx == null || campaignEx.getAdSpaceT() != 2) {
                return;
            }
            getWindow().getDecorView().setBackgroundColor(-1728053248);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27405z.getLayoutParams();
            layoutParams.gravity = 17;
            if (this.f27402w.getRewardTemplateMode().b() == 0) {
                if (i7 == 2) {
                    iF = (int) (u0.f(this) * 0.6f);
                    iG2 = u0.g(this);
                    f5 = iG2 * 0.6f;
                } else {
                    iF = (int) (u0.f(this) * 0.6f);
                    iG = u0.g(this);
                    f5 = iG * 0.7f;
                }
            } else if (this.f27402w.getRewardTemplateMode().b() == 2) {
                iF = (int) (u0.f(this) * 0.6f);
                iG2 = u0.g(this);
                f5 = iG2 * 0.6f;
            } else {
                iF = (int) (u0.f(this) * 0.6f);
                iG = u0.g(this);
                f5 = iG * 0.7f;
            }
            int i9 = (int) f5;
            layoutParams.height = iF;
            layoutParams.width = i9;
            this.f27405z.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            p0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    public int findID(String str) {
        return h0.a(getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return h0.a(getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    @Override // android.app.Activity
    public void finish() {
        this.f27383Y = true;
        com.mbridge.msdk.foundation.controller.c.m().b(0);
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.f27405z = null;
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f27387f);
        if (this.f27376R != null) {
            p0.b("omsdk", "mbrewardvideoac finish");
            this.f27376R.e();
            this.f27376R.c();
            this.f27376R = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.f27360A = null;
        }
        super.finish();
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity
    public void onBackPressed() {
        this.f27384Z = true;
        super.onBackPressed();
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onBackPressed();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onBackPressed();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f27405z != null) {
            changeHalfScreenPadding(configuration.orientation);
            this.f27405z.onConfigurationChanged(configuration);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onConfigurationChanged(configuration);
        }
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        List<com.mbridge.msdk.videocommon.download.a> list;
        String cMPTEntryUrl = "";
        super.onCreate(bundle);
        MBridgeConstans.isRewardActivityShowing = true;
        com.mbridge.msdk.foundation.controller.c.m().a(this);
        this.f27379U = SystemClock.elapsedRealtime();
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onCreate" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onCreate");
        try {
            Intent intent = getIntent();
            this.f27387f = intent.getStringExtra(INTENT_UNITID);
            this.f27388g = intent.getStringExtra(MBridgeConstans.PLACEMENT_ID);
            this.f27390i = com.mbridge.msdk.videocommon.entity.c.a(intent.getStringExtra(INTENT_REWARD));
            this.f27389h = intent.getStringExtra(INTENT_USERID);
            this.j = intent.getIntExtra(INTENT_MUTE, 2);
            this.k = intent.getBooleanExtra(INTENT_ISIV, false);
            com.mbridge.msdk.foundation.controller.c.m().b(this.k ? 287 : 94);
            this.f27391l = intent.getBooleanExtra(INTENT_ISBID, false);
            this.f27364E = intent.getStringExtra(INTENT_EXTRADATA);
            boolean booleanExtra = intent.getBooleanExtra("is_refactor", false);
            this.f27374P = booleanExtra;
            if (booleanExtra) {
                this.f27397r = MBridgeGlobalCommon.showRewardListenerMap.get(this.f27387f);
            } else {
                this.f27397r = com.mbridge.msdk.reward.controller.a.f27243f0.get(this.f27387f);
            }
            if (this.k) {
                this.f27392m = intent.getIntExtra(INTENT_IVREWARD_MODETYPE, 0);
                this.f27393n = intent.getIntExtra(INTENT_IVREWARD_VALUETYPE, 0);
                this.f27394o = intent.getIntExtra(INTENT_IVREWARD_VALUE, 0);
            }
            this.f27395p = intent.getBooleanExtra(INTENT_ISBIG_OFFER, false);
            this.f27403x = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.f27387f);
            this.f27404y = com.mbridge.msdk.videocommon.download.b.getInstance().b(this.f27387f);
            int iFindLayout = findLayout("mbridge_more_offer_activity");
            if (!h0.a(iFindLayout)) {
                b("no mbridge_more_offer_activity layout");
                return;
            }
            setContentView(iFindLayout);
            if (TextUtils.isEmpty(this.f27387f)) {
                b("data empty error");
                return;
            }
            IJSFactory bVar = new com.mbridge.msdk.video.signal.factory.b(this);
            this.jsFactory = bVar;
            registerJsFactory(bVar);
            h hVar = this.f27397r;
            if (hVar == null) {
                b("showRewardListener is null");
                return;
            }
            this.f27382X = hVar.hashCode();
            com.mbridge.msdk.videocommon.setting.c cVar = RewardUnitCacheManager.getInstance().get(this.f27388g, this.f27387f);
            this.f27398s = cVar;
            if (cVar == null) {
                com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27387f);
                this.f27398s = cVarC;
                if (cVarC == null) {
                    this.f27398s = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.f27387f, this.k);
                }
            }
            com.mbridge.msdk.videocommon.setting.c cVar2 = this.f27398s;
            if (cVar2 != null) {
                this.f27390i.a(cVar2.d());
                this.f27390i.b(this.f27398s.s());
            }
            com.mbridge.msdk.videocommon.entity.c cVar3 = this.f27390i;
            if (cVar3 != null && cVar3.a() <= 0) {
                this.f27390i.a(1);
            }
            int iA = h0.a(this, "mbridge_reward_activity_open", "anim");
            int iA2 = h0.a(this, "mbridge_reward_activity_stay", "anim");
            if (h0.a(iA) && h0.a(iA2)) {
                overridePendingTransition(iA, iA2);
            }
            if (bundle != null) {
                try {
                    this.f27400u = bundle.getBoolean(SAVE_STATE_KEY_REPORT);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            p0.a("DynamicViewCampaignResourceDownloader", "进入 show，大模板 " + this.f27395p);
            if (!this.f27395p) {
                List<com.mbridge.msdk.videocommon.download.a> list2 = this.f27403x;
                if (list2 != null && list2.size() > 0) {
                    this.f27401v = this.f27403x.get(0);
                }
                com.mbridge.msdk.videocommon.download.a aVar = this.f27401v;
                if (aVar != null) {
                    this.f27402w = aVar.c();
                    this.f27401v.b(true);
                    this.f27401v.d(false);
                    CampaignEx campaignEx = this.f27402w;
                    if (campaignEx != null) {
                        this.f27372N = campaignEx.getCurrentLocalRid();
                        this.f27402w.setShowIndex(1);
                        this.f27402w.setShowType(1);
                        com.mbridge.msdk.reward.controller.a.f27239b0 = this.f27402w.getEcppv();
                        com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27402w.getMaitve(), this.f27402w.getMaitve_src());
                    }
                }
                CampaignEx campaignEx2 = this.f27402w;
                if (campaignEx2 != null && !g.a(campaignEx2, this, (View) null, campaignEx2.getImpReportType())) {
                    b("env is exception");
                    return;
                }
                if (this.f27401v != null && this.f27402w != null && this.f27390i != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f27402w);
                    a(arrayList);
                    b(this.f27402w);
                    j();
                    if (com.mbridge.msdk.util.b.a()) {
                        return;
                    }
                    e();
                    return;
                }
                b("data empty error");
                return;
            }
            a(this.f27404y);
            this.f27363D = "";
            List<CampaignEx> list3 = this.f27404y;
            if (list3 != null && list3.size() > 0) {
                CampaignEx campaignEx3 = this.f27404y.get(0);
                if (!g.a(this.f27404y, this, (View) null, campaignEx3.getImpReportType())) {
                    b("env is exception");
                    return;
                }
                b(campaignEx3);
                cMPTEntryUrl = campaignEx3.getCMPTEntryUrl();
                this.f27363D = campaignEx3.getRequestId();
                this.f27372N = campaignEx3.getCurrentLocalRid();
                com.mbridge.msdk.reward.controller.a.f27239b0 = campaignEx3.getEcppv();
                com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx3.getMaitve(), campaignEx3.getMaitve_src());
            }
            WindVaneWebView windVaneWebViewA = a(this.f27387f + "_" + this.f27363D + "_" + cMPTEntryUrl);
            this.f27361B = windVaneWebViewA;
            if (windVaneWebViewA == null) {
                if (this.f27401v == null && (list = this.f27403x) != null && list.size() > 0) {
                    this.f27401v = this.f27403x.get(0);
                }
                if (this.f27401v == null) {
                    this.f27401v = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.k ? 287 : 94, this.f27387f, this.f27391l);
                }
                com.mbridge.msdk.videocommon.download.a aVar2 = this.f27401v;
                if (aVar2 != null) {
                    this.f27402w = aVar2.c();
                    this.f27401v.b(true);
                    this.f27401v.d(false);
                }
                if (this.f27401v != null && this.f27402w != null && this.f27390i != null) {
                    this.f27395p = false;
                    List<CampaignEx> listA = com.mbridge.msdk.videocommon.cache.a.a().a(this.f27404y);
                    if (listA == null) {
                        b("no available campaign");
                        return;
                    }
                    int size = listA.size();
                    if (size == 0) {
                        b("no available campaign");
                        return;
                    }
                    if (listA.get(0) == null || !listA.get(0).isDynamicView()) {
                        j();
                    } else if (size == 1) {
                        CampaignEx campaignEx4 = listA.get(0);
                        this.f27402w = campaignEx4;
                        if (campaignEx4 != null) {
                            this.f27372N = campaignEx4.getCurrentLocalRid();
                            this.f27402w.setCampaignIsFiltered(true);
                        }
                        c(this.f27402w);
                    } else {
                        b(listA);
                    }
                }
                b("data empty error");
                return;
            }
            b(this.f27404y.get(0));
            WindVaneWebView windVaneWebView = this.f27361B;
            if (windVaneWebView != null) {
                a1.a(windVaneWebView, this.f27404y.get(0).getLocalRequestId(), this.f27404y.get(0).getLocalAllowTrackClick());
                try {
                    k kVar = (k) this.f27361B.getObject();
                    kVar.setAdEvents(this.f27378T);
                    kVar.setAdSession(this.f27376R);
                    kVar.setVideoEvents(this.f27377S);
                    this.f27361B.setObject(kVar);
                } catch (Exception e10) {
                    p0.b("MBRewardVideoActivity", e10.getMessage());
                }
            }
            k();
            if (com.mbridge.msdk.util.b.a()) {
                return;
            }
            e();
        } catch (Throwable th) {
            a(this.f27404y);
            b("onCreate error" + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onDestroy() {
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onDestroy" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onDestroy");
        super.onDestroy();
        f();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("activity_life_cycle", TextUtils.isEmpty(this.f27380V) ? "unKnown" : this.f27380V);
        eVar.a("activity_duration", Long.valueOf(SystemClock.elapsedRealtime() - this.f27379U));
        Boolean bool = this.f27381W;
        eVar.a("is_unexpected_destroy", Integer.valueOf(bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        eVar.a("is_listener_null", Integer.valueOf(this.f27397r == null ? 1 : 2));
        eVar.a("is_called_finish", Integer.valueOf(this.f27383Y ? 1 : 2));
        eVar.a("is_back_pressed", Integer.valueOf(this.f27384Z ? 1 : 2));
        h hVar = this.f27397r;
        eVar.a("is_listener_change", Integer.valueOf(hVar != null ? hVar.hashCode() == this.f27382X ? 1 : 2 : 0));
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000151", this.f27402w, eVar);
        g();
        com.mbridge.msdk.video.module.report.b.a(this.f27387f);
        h();
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onDestroy();
            this.f27405z = null;
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onDestroy();
            this.f27360A = null;
        }
        this.f27385a0 = null;
        this.f27386b0 = null;
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f27387f + "_1");
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f27387f + "_2");
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(this.f27403x, this.f27387f, this.f27363D));
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onPause" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onPause");
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onPause();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onPause();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onRestart" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onRestart");
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onRestart();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onRestart();
        }
    }

    @Override // com.mbridge.msdk.video.signal.activity.AbstractJSActivity, com.mbridge.msdk.activity.MBBaseActivity, android.app.Activity
    public void onResume() {
        MBridgeVideoView mBridgeVideoView;
        super.onResume();
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onResume" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onResume");
        if (com.mbridge.msdk.foundation.feedback.b.f25412f) {
            MBTempContainer mBTempContainer = this.f27405z;
            if (mBTempContainer == null || (mBridgeVideoView = mBTempContainer.mbridgeVideoView) == null) {
                return;
            }
            mBridgeVideoView.setCover(false);
            return;
        }
        com.mbridge.msdk.foundation.controller.c.m().a(this);
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new f(this.f27387f, this.f27403x));
        } catch (Throwable th) {
            p0.b("MBRewardVideoActivity", th.getMessage());
        }
        MBTempContainer mBTempContainer2 = this.f27405z;
        if (mBTempContainer2 != null) {
            mBTempContainer2.onResume();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onResume();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean(SAVE_STATE_KEY_REPORT, this.f27400u);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onStart" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onStart");
        if (com.mbridge.msdk.foundation.feedback.b.f25412f) {
            return;
        }
        new d();
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onStart();
            this.f27402w.setCampaignUnitId(this.f27387f);
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27387f, "_1"), this.f27402w);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStart();
            List<CampaignEx> list = this.f27404y;
            if (list != null && list.size() > 0) {
                CampaignEx campaignEx = this.f27404y.get(0);
                campaignEx.setCampaignUnitId(this.f27387f);
                com.mbridge.msdk.foundation.feedback.b.b().a(this.f27387f + "_1", campaignEx);
            }
        }
        if (this.f27365F) {
            return;
        }
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f27387f + "_1", 1);
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f27387f + "_2");
        this.f27365F = true;
    }

    @Override // android.app.Activity
    public void onStop() {
        this.f27380V = TextUtils.isEmpty(this.f27380V) ? "onStop" : com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f27380V, "_onStop");
        MBridgeConstans.isRewardActivityShowing = false;
        super.onStop();
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.onStop();
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.onStop();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i7) {
        super.setTheme(h0.a(this, "mbridge_transparent_theme", TtmlNode.TAG_STYLE));
    }

    @Override // com.mbridge.msdk.activity.MBBaseActivity
    public void setTopControllerPadding(int i7, int i9, int i10, int i11, int i12) {
        this.f27367I = i9;
        this.f27369K = i10;
        this.f27368J = i11;
        this.f27370L = i12;
        this.f27371M = i7;
        MBTempContainer mBTempContainer = this.f27405z;
        if (mBTempContainer != null) {
            mBTempContainer.setNotchPadding(i7, i9, i10, i11, i12);
        }
        MBridgeBTContainer mBridgeBTContainer = this.f27360A;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.setNotchPadding(i7, i9, i10, i11, i12);
        }
        com.mbridge.msdk.video.dynview.constant.a.a(i7, i9, i10, i11, i12);
    }

    public class c implements com.mbridge.msdk.video.bt.module.listener.a {
        public c() {
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a() {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(MBRewardVideoActivity.this.f27373O);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void b(String str, String str2) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.b(str, str2);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a(boolean z3, com.mbridge.msdk.videocommon.entity.c cVar) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(MBRewardVideoActivity.this.f27373O, z3, cVar);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a(boolean z3, int i7) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(z3, i7);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a(String str) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(MBRewardVideoActivity.this.f27373O, str);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a(boolean z3, String str, String str2) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(z3, str, str2);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a(String str, String str2) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(str, str2);
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.a
        public void a(int i7, String str, String str2) {
            if (MBRewardVideoActivity.this.f27397r != null) {
                MBRewardVideoActivity.this.f27397r.a(i7, str, str2);
            }
        }
    }

    public static /* synthetic */ int b(MBRewardVideoActivity mBRewardVideoActivity, int i7) {
        int i9 = mBRewardVideoActivity.H - i7;
        mBRewardVideoActivity.H = i9;
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(CampaignEx campaignEx) {
        CampaignEx campaignExC;
        try {
            List<com.mbridge.msdk.videocommon.download.a> list = this.f27403x;
            if (list != null && list.size() > 0) {
                for (com.mbridge.msdk.videocommon.download.a aVar : this.f27403x) {
                    if (aVar != null && (campaignExC = aVar.c()) != null && TextUtils.equals(campaignExC.getId(), campaignEx.getId()) && TextUtils.equals(campaignExC.getRequestId(), campaignEx.getRequestId())) {
                        this.f27401v = aVar;
                    }
                }
            }
            this.f27395p = true;
            j();
            MBTempContainer mBTempContainer = this.f27405z;
            if (mBTempContainer != null) {
                mBTempContainer.setNotchPadding(this.f27371M, this.f27367I, this.f27369K, this.f27368J, this.f27370L);
            }
        } catch (Exception e2) {
            p0.b("MBRewardVideoActivity", e2.getMessage());
            b("more offer to one offer exception");
        }
    }

    private void d(CampaignEx campaignEx) {
        com.mbridge.msdk.reward.player.a.a(this, campaignEx, this.f27398s, this.f27387f);
    }

    private void e() {
        try {
            ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
            BitmapDrawable bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.m().a(this.f27387f, this.k ? 287 : 94);
            if (bitmapDrawableA != null) {
                ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                u0.a(imageView, bitmapDrawableA, getResources().getDisplayMetrics());
                ((ViewGroup) ((ViewGroup) ((ViewGroup) viewGroup.getChildAt(0)).getChildAt(1)).getChildAt(0)).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                AbstractC4530b abstractC4530b = this.f27376R;
                if (abstractC4530b != null) {
                    abstractC4530b.a(imageView, v7.e.f38322d);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void f() {
        h hVar = this.f27397r;
        if (hVar == null || !(hVar instanceof com.mbridge.msdk.video.bt.module.orglistener.b)) {
            return;
        }
        try {
            com.mbridge.msdk.video.bt.module.orglistener.b bVar = (com.mbridge.msdk.video.bt.module.orglistener.b) hVar;
            Boolean boolD = bVar.d();
            Boolean boolC = bVar.c();
            if (boolD == null && boolC == null) {
                this.f27381W = null;
            } else {
                Boolean bool = Boolean.FALSE;
                this.f27381W = Boolean.valueOf(bool.equals(boolD) && bool.equals(boolC));
            }
        } catch (Throwable th) {
            p0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    private void g() {
        try {
            Boolean bool = this.f27381W;
            if (bool != null && !bool.booleanValue()) {
                return;
            }
            h hVar = this.f27397r;
            if (hVar != null) {
                hVar.a(this.f27373O, "show fail : unexpected destroy");
            }
        } catch (Throwable th) {
            p0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    private void h() {
        try {
            List<CampaignEx> list = this.f27404y;
            if (list != null && list.size() > 0) {
                Iterator<CampaignEx> it = this.f27404y.iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
            CampaignEx campaignEx = this.f27402w;
            if (campaignEx != null) {
                a(campaignEx);
            }
        } catch (Throwable th) {
            p0.b("MBRewardVideoActivity", th.getMessage());
        }
    }

    private com.mbridge.msdk.video.bt.module.listener.a i() {
        if (this.f27362C == null) {
            this.f27362C = new c();
        }
        return this.f27362C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        List<CampaignEx> list;
        RewardPlus rewardPlus;
        CampaignEx campaignEx;
        List<CampaignEx> list2;
        int iFindID = findID("mbridge_temp_container");
        if (!h0.a(iFindID)) {
            b("no id mbridge_bt_container in mbridge_more_offer_activity layout");
        }
        MBTempContainer mBTempContainer = (MBTempContainer) findViewById(iFindID);
        this.f27405z = mBTempContainer;
        if (mBTempContainer == null) {
            b("env error");
        }
        List<CampaignEx> list3 = this.f27404y;
        if (list3 == null || list3.size() <= 0 || !this.f27404y.get(0).isDynamicView()) {
            this.f27405z.setVisibility(0);
        } else {
            new com.mbridge.msdk.video.dynview.ui.b().a(this.f27405z, 500L);
        }
        changeHalfScreenPadding(-1);
        this.f27405z.setActivity(this);
        this.f27405z.setBidCampaign(this.f27391l);
        this.f27405z.setBigOffer(this.f27395p);
        this.f27405z.setUnitId(this.f27387f);
        this.f27405z.setCampaign(this.f27402w);
        if (this.f27402w.getDynamicTempCode() == 5 && (list2 = this.f27404y) != null && list2.size() > 1) {
            View viewFindViewById = findViewById(findID("mbridge_reward_root_container"));
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(-16777216);
            }
            this.f27405z.removeAllViews();
            this.f27405z.setCampOrderViewData(this.f27404y, this.H);
            this.f27405z.setCamPlayOrderCallback(this.f27385a0, this.f27366G);
        }
        this.f27405z.setCampaignDownLoadTask(this.f27401v);
        this.f27405z.setIV(this.k);
        CampaignEx campaignEx2 = this.f27402w;
        if (campaignEx2 == null || campaignEx2.getAdSpaceT() != 2) {
            this.f27405z.setIVRewardEnable(this.f27392m, this.f27393n, this.f27394o);
        } else {
            this.f27405z.setIVRewardEnable(0, 0, 0);
        }
        this.f27405z.setMute(this.j);
        CampaignEx campaignEx3 = this.f27402w;
        if (((campaignEx3 != null && (rewardPlus = campaignEx3.getRewardPlus()) != null) || ((list = this.f27404y) != null && list.size() > 0 && this.f27404y.get(0) != null && (rewardPlus = this.f27404y.get(0).getRewardPlus()) != null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            com.mbridge.msdk.videocommon.entity.c cVar = new com.mbridge.msdk.videocommon.entity.c(rewardPlus.getName(), rewardPlus.getAmount());
            if (cVar.a() < 0) {
                cVar.a(1);
            }
            this.f27390i = cVar;
        }
        this.f27405z.setReward(this.f27390i);
        this.f27405z.setRewardUnitSetting(this.f27398s);
        this.f27405z.setPlacementId(this.f27388g);
        this.f27405z.setUserId(this.f27389h);
        this.f27405z.setShowRewardListener(this.f27397r);
        this.f27405z.setDeveloperExtraData(this.f27364E);
        this.f27405z.init(this);
        this.f27405z.setAdSession(this.f27376R);
        this.f27405z.setAdEvents(this.f27378T);
        this.f27405z.setVideoEvents(this.f27377S);
        this.f27405z.onCreate();
        if (!com.mbridge.msdk.util.b.a() || (campaignEx = this.f27402w) == null) {
            return;
        }
        d(campaignEx);
    }

    private void k() {
        RewardPlus rewardPlus;
        List<CampaignEx> list;
        int iFindID = findID("mbridge_bt_container");
        if (!h0.a(iFindID)) {
            b("no mbridge_webview_framelayout in mbridge_more_offer_activity layout");
        }
        MBridgeBTContainer mBridgeBTContainer = (MBridgeBTContainer) findViewById(iFindID);
        this.f27360A = mBridgeBTContainer;
        if (mBridgeBTContainer == null) {
            b("env error");
        }
        this.f27360A.setVisibility(0);
        com.mbridge.msdk.video.bt.module.listener.a aVarI = i();
        this.f27362C = aVarI;
        this.f27360A.setBTContainerCallback(aVarI);
        this.f27360A.setShowRewardVideoListener(this.f27397r);
        this.f27360A.setChoiceOneCallback(this.f27386b0);
        this.f27360A.setCampaigns(this.f27404y);
        this.f27360A.setCampaignDownLoadTasks(this.f27403x);
        this.f27360A.setRewardUnitSetting(this.f27398s);
        this.f27360A.setUnitId(this.f27387f);
        this.f27360A.setPlacementId(this.f27388g);
        this.f27360A.setUserId(this.f27389h);
        this.f27360A.setActivity(this);
        CampaignEx campaignEx = this.f27402w;
        if (((campaignEx != null && (rewardPlus = campaignEx.getRewardPlus()) != null) || (this.f27404y.get(0) != null && (rewardPlus = this.f27404y.get(0).getRewardPlus()) != null)) && !TextUtils.isEmpty(rewardPlus.getName()) && rewardPlus.getAmount() > 0) {
            com.mbridge.msdk.videocommon.entity.c cVar = new com.mbridge.msdk.videocommon.entity.c(rewardPlus.getName(), rewardPlus.getAmount());
            if (cVar.a() < 0) {
                cVar.a(1);
            }
            this.f27390i = cVar;
        }
        this.f27360A.setReward(this.f27390i);
        this.f27360A.setIVRewardEnable(this.f27392m, this.f27393n, this.f27394o);
        this.f27360A.setIV(this.k);
        this.f27360A.setMute(this.j);
        this.f27360A.setJSFactory((com.mbridge.msdk.video.signal.factory.b) this.jsFactory);
        this.f27360A.setDeveloperExtraData(this.f27364E);
        this.f27360A.init(this);
        this.f27360A.setAdSession(this.f27376R);
        this.f27360A.setVideoEvents(this.f27377S);
        this.f27360A.setAdEvents(this.f27378T);
        this.f27360A.onCreate(this.f27374P);
        if (!com.mbridge.msdk.util.b.a() || (list = this.f27404y) == null || list.size() <= 0 || this.f27404y.get(0) == null) {
            return;
        }
        d(this.f27404y.get(0));
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.isActiveOm() && this.f27376R == null) {
                    AbstractC4530b abstractC4530bA = com.mbridge.msdk.omsdk.b.a(getApplicationContext(), false, campaignEx.getOmid(), campaignEx.getRequestId(), campaignEx.getId(), this.f27387f, campaignEx.getVideoUrlEncode(), campaignEx.getRequestIdNotice());
                    this.f27376R = abstractC4530bA;
                    if (abstractC4530bA != null) {
                        this.f27378T = C4529a.a(abstractC4530bA);
                        this.f27377S = w7.b.b(this.f27376R);
                    }
                }
            } catch (Throwable th) {
                p0.b("MBRewardVideoActivity", th.getMessage());
            }
        }
    }

    public class b implements com.mbridge.msdk.video.dynview.listener.d {
        public b() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.d
        public void a(CampaignEx campaignEx) {
            if (campaignEx == null) {
                MBRewardVideoActivity.this.b("campaign is null");
                return;
            }
            if (MBRewardVideoActivity.this.f27360A != null) {
                new com.mbridge.msdk.video.dynview.ui.b().b(MBRewardVideoActivity.this.f27360A, 500L);
            }
            MBRewardVideoActivity.this.f27402w = campaignEx;
            MBRewardVideoActivity.this.f27402w.setShowType(2);
            MBRewardVideoActivity mBRewardVideoActivity = MBRewardVideoActivity.this;
            mBRewardVideoActivity.c(mBRewardVideoActivity.f27402w);
        }

        @Override // com.mbridge.msdk.video.dynview.listener.d
        public void a() {
            if (MBRewardVideoActivity.this.f27360A != null) {
                new com.mbridge.msdk.video.dynview.ui.b().b(MBRewardVideoActivity.this.f27360A, 500L);
            }
            MBRewardVideoActivity.this.f27395p = true;
            MBRewardVideoActivity.this.j();
            if (MBRewardVideoActivity.this.f27405z != null) {
                MBRewardVideoActivity.this.f27405z.setNotchPadding(MBRewardVideoActivity.this.f27371M, MBRewardVideoActivity.this.f27367I, MBRewardVideoActivity.this.f27369K, MBRewardVideoActivity.this.f27368J, MBRewardVideoActivity.this.f27370L);
            }
        }
    }

    private WindVaneWebView a(String str) {
        a.C0301a c0301aB = com.mbridge.msdk.videocommon.a.b(str);
        if (c0301aB != null) {
            return c0301aB.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i7, int i9) {
        List<CampaignEx> list = this.f27404y;
        if (list == null || list.size() == 0) {
            return i7;
        }
        int videoLength = 0;
        int videoCompleteTime = 0;
        for (int i10 = 0; i10 < this.f27404y.size(); i10++) {
            if (this.f27404y.get(0) != null) {
                if (i10 == 0) {
                    videoCompleteTime = this.f27404y.get(0).getVideoCompleteTime();
                }
                videoLength += this.f27404y.get(i10).getVideoLength();
            }
        }
        if (i9 == 1) {
            if (i7 == 0) {
                if (videoLength >= 45) {
                    return 45;
                }
            } else if (videoLength > i7) {
                if (i7 > 45) {
                    return 45;
                }
                return i7;
            }
            return videoLength;
        }
        int videoLength2 = 0;
        for (int i11 = 0; i11 < i9 - 1; i11++) {
            if (this.f27404y.get(i11) != null) {
                videoLength2 += this.f27404y.get(i11).getVideoLength();
            }
        }
        if (videoCompleteTime > videoLength2) {
            return videoCompleteTime - videoLength2;
        }
        return 0;
    }

    private void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            int iA = a(campaignEx.getVideoCompleteTime(), this.f27366G);
            this.f27402w = campaignEx;
            campaignEx.setCampaignIsFiltered(true);
            this.f27366G = 1;
            this.f27402w.setVideoCompleteTime(iA);
            this.f27402w.setShowIndex(this.f27366G);
            this.f27402w.setShowType(1);
            c(this.f27402w);
            return;
        }
        b("campaign is less");
    }

    private void b(List<CampaignEx> list) {
        int dynamicTempCode;
        if (list == null) {
            b("no available campaign");
            return;
        }
        if (list.size() == 0) {
            b("no available campaign");
            return;
        }
        if (list.get(0) != null) {
            dynamicTempCode = list.get(0).getDynamicTempCode();
            this.f27372N = list.get(0).getCurrentLocalRid();
        } else {
            dynamicTempCode = 0;
        }
        if (dynamicTempCode != 5) {
            k();
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null) {
                this.H = campaignEx.getVideoLength() + this.H;
            }
        }
        e(list.get(0));
    }

    private void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getImageUrl());
            }
            if (TextUtils.isEmpty(campaignEx.getIconUrl())) {
                return;
            }
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getIconUrl());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void a(List<CampaignEx> list) {
        CampaignEx campaignEx;
        if (this.f27375Q) {
            return;
        }
        List<CampaignEx> list2 = list;
        if (list == null) {
            try {
                if (this.f27395p) {
                    list2 = this.f27404y;
                } else {
                    ArrayList arrayList = new ArrayList();
                    List<com.mbridge.msdk.videocommon.download.a> list3 = this.f27403x;
                    list2 = arrayList;
                    if (list3 != null) {
                        list2 = arrayList;
                        if (list3.get(0) != null) {
                            list2 = arrayList;
                            if (this.f27403x.get(0).c() != null) {
                                arrayList.add(this.f27403x.get(0).c());
                                list2 = arrayList;
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        String currentLocalRid = "";
        if (list2 != null && !list2.isEmpty() && (campaignEx = list2.get(0)) != null) {
            currentLocalRid = campaignEx.getCurrentLocalRid();
        }
        if (!TextUtils.isEmpty(currentLocalRid)) {
            this.f27373O = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
        }
        if (this.f27373O == null) {
            this.f27373O = new com.mbridge.msdk.foundation.same.report.metrics.c();
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f27387f);
            eVar.a(CampaignEx.JSON_KEY_HB, Integer.valueOf(this.f27391l ? 1 : 0));
            eVar.a("adtp", Integer.valueOf(this.k ? 287 : 94));
            eVar.a("lrid", this.f27372N);
            eVar.a("his_reason", "show campaign is null");
            this.f27373O.a("2000129", eVar);
        }
        if (list2 != null) {
            this.f27373O.b(list2);
        }
        this.f27375Q = true;
        com.mbridge.msdk.reward.report.metrics.a.a().a("2000129", this.f27373O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        p0.b("MBRewardVideoActivity", str);
        a(this.f27404y);
        h hVar = this.f27397r;
        if (hVar != null) {
            hVar.a(this.f27373O, str);
        }
        finish();
    }
}
