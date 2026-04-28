package com.mbridge.msdk.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.bytedance.vodsetting.FetcherListener;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.c0;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.bt.module.orglistener.h;
import com.mbridge.msdk.video.signal.container.AbstractJSContainer;
import com.mbridge.msdk.video.signal.impl.a;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.widget.FeedBackButton;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import n6.C4034b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;
import v7.AbstractC4530b;
import v7.C4529a;
import v7.i;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeBTContainer extends AbstractJSContainer implements com.mbridge.msdk.video.signal.c {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private static final String f29193V = "MBridgeBTContainer";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f29194A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f29195B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f29196C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f29197D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private List<CampaignEx> f29198E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private List<com.mbridge.msdk.videocommon.download.a> f29199F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.listener.a f29200G;
    private h H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private h f29201I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.mbridge.msdk.video.bt.module.listener.b f29202J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private String f29203K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private String f29204L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private String f29205M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f29206N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f29207O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f29208P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.d f29209Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.metrics.c f29210R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private AbstractC4530b f29211S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private w7.b f29212T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private C4529a f29213U;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f29214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f29215s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FrameLayout f29216t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MBridgeBTLayout f29217u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WindVaneWebView f29218v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LayoutInflater f29219w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Context f29220x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f29221y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ImageView f29222z;

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeBTContainer.this.onAdClose();
        }
    }

    public static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<CampaignEx> f29227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f29228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f29230d;

        public e(List<CampaignEx> list, Context context, String str, String str2) {
            this.f29227a = list;
            this.f29228b = context;
            this.f29229c = str;
            this.f29230d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<CampaignEx> list = this.f29227a;
            if (list == null || list.size() <= 0) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.db.e.a(g.a(this.f29228b)).a(this.f29229c, this.f29227a);
                com.mbridge.msdk.videocommon.cache.a.a().b(this.f29230d, this.f29227a.get(0).getAdType());
            } catch (Exception unused) {
                p0.a(MBridgeBTContainer.f29193V, "remove campaign failed");
            }
        }
    }

    public class f extends a.C0300a {
        private f() {
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(boolean z3) {
            super.a(z3);
            if (MBridgeBTContainer.this.f29212T != null) {
                try {
                    MBridgeBTContainer.this.f29212T.a();
                    p0.a("omsdk", "btc adUserInteraction click");
                } catch (Exception e2) {
                    p0.a("omsdk", e2.getMessage());
                }
            }
            MBridgeBTContainer.this.f29201I.a(z3, ((AbstractJSContainer) MBridgeBTContainer.this).f30249e, ((AbstractJSContainer) MBridgeBTContainer.this).f30248d);
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            super.onFinishRedirection(campaign, str);
            t0.a(campaign, MBridgeBTContainer.this.f29216t);
            if (campaign == null || !(campaign instanceof CampaignEx)) {
                return;
            }
            try {
                CampaignEx campaignEx = (CampaignEx) campaign;
                String strOptString = new JSONObject(MBridgeBTContainer.this.getJSVideoModule().getCurrentProgress()).optString(NotificationCompat.CATEGORY_PROGRESS, "");
                if (campaignEx.getLinkType() == 3 && campaignEx.getEndcard_click_result() == 2 && strOptString.equals("1.0") && ((AbstractJSContainer) MBridgeBTContainer.this).f30247c != null) {
                    if (MBridgeBTContainer.this.f29195B) {
                        MBridgeBTContainer.this.onAdClose();
                    } else {
                        ((AbstractJSContainer) MBridgeBTContainer.this).f30247c.finish();
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void onInitSuccess() {
            super.onInitSuccess();
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            super.onRedirectionFailed(campaign, str);
            t0.a(campaign, MBridgeBTContainer.this.f29216t);
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            super.onStartRedirection(campaign, str);
            t0.b(campaign, MBridgeBTContainer.this.f29216t);
        }

        public /* synthetic */ f(MBridgeBTContainer mBridgeBTContainer, a aVar) {
            this();
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a(int i7, String str) {
            super.a(i7, str);
        }

        @Override // com.mbridge.msdk.video.signal.impl.a.C0300a, com.mbridge.msdk.video.signal.a.InterfaceC0299a
        public void a() {
            super.a();
        }
    }

    public MBridgeBTContainer(Context context) {
        super(context);
        this.f29214r = 0;
        this.f29215s = 1;
        this.f29194A = false;
        this.f29195B = true;
        this.f29197D = false;
        this.f29211S = null;
        this.f29212T = null;
        this.f29213U = null;
        init(context);
    }

    public void addNativeCloseButtonWhenWebViewCrash() {
        try {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            int iA = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 48.0f);
            int iA2 = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA);
            layoutParams.setMargins(iA2, iA2, iA2, iA2);
            layoutParams.gravity = 5;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_close", "drawable"));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setOnClickListener(new d());
            addView(imageView);
        } catch (Throwable th) {
            p0.b(f29193V, th.getMessage());
        }
    }

    public void appendSubView(MBridgeBTContainer mBridgeBTContainer, MBTempContainer mBTempContainer, JSONObject jSONObject) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (jSONObject != null) {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                int iOptInt = jSONObject.optInt(TtmlNode.LEFT, FetcherListener.ErrorOverRetryTimesCode);
                int iOptInt2 = jSONObject.optInt("top", FetcherListener.ErrorOverRetryTimesCode);
                int iOptInt3 = jSONObject.optInt(TtmlNode.RIGHT, FetcherListener.ErrorOverRetryTimesCode);
                int iOptInt4 = jSONObject.optInt("bottom", FetcherListener.ErrorOverRetryTimesCode);
                if (iOptInt != -999 && contextD != null) {
                    layoutParams.leftMargin = u0.a(contextD, iOptInt);
                }
                if (iOptInt2 != -999 && contextD != null) {
                    layoutParams.topMargin = u0.a(contextD, iOptInt2);
                }
                if (iOptInt3 != -999 && contextD != null) {
                    layoutParams.rightMargin = u0.a(contextD, iOptInt3);
                }
                if (iOptInt4 != -999 && contextD != null) {
                    layoutParams.bottomMargin = u0.a(contextD, iOptInt4);
                }
                int iOptInt5 = jSONObject.optInt("width");
                int iOptInt6 = jSONObject.optInt("height");
                if (iOptInt5 > 0) {
                    layoutParams.width = iOptInt5;
                }
                if (iOptInt6 > 0) {
                    layoutParams.height = iOptInt6;
                }
            }
            mBridgeBTContainer.addView(mBTempContainer, layoutParams);
            mBTempContainer.setActivity(this.f30247c);
            mBTempContainer.setMute(this.j);
            mBTempContainer.setBidCampaign(this.f29194A);
            mBTempContainer.setIV(this.k);
            mBTempContainer.setBigOffer(this.f29195B);
            mBTempContainer.setIVRewardEnable(this.f30255m, this.f30256n, this.f30257o);
            mBTempContainer.setShowRewardListener(this.f29201I);
            mBTempContainer.setCampaignDownLoadTask(c(mBTempContainer.getCampaign()));
            mBTempContainer.setMBridgeTempCallback(k());
            mBTempContainer.setWebViewFront(getJSCommon().b());
            mBTempContainer.init(this.f29220x);
            mBTempContainer.onCreate();
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    public void broadcast(String str, JSONObject jSONObject) {
        if (this.f29218v != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Module.ResponseKey.Code, this.f29214r);
                jSONObject2.put("id", this.f29196C);
                jSONObject2.put("eventName", str);
                jSONObject2.put("data", jSONObject);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29218v, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.mbridge.msdk.video.bt.component.d.c().a((WebView) this.f29218v, "broadcast", this.f29196C);
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void click(int i7, String str) {
    }

    public int findID(String str) {
        return h0.a(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return h0.a(getContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public C4529a getAdEvents() {
        return this.f29213U;
    }

    public AbstractC4530b getAdSession() {
        return this.f29211S;
    }

    public List<CampaignEx> getCampaigns() {
        return this.f29198E;
    }

    public w7.b getVideoEvents() {
        return this.f29212T;
    }

    @Override // com.mbridge.msdk.video.signal.e
    public void handlerH5Exception(int i7, String str) {
    }

    public void init(Context context) {
        this.f29220x = context;
        this.f29219w = LayoutInflater.from(context);
    }

    public void onAdClose() {
        Activity activity = this.f30247c;
        if (activity != null) {
            activity.finish();
        }
    }

    public void onBackPressed() {
        try {
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || linkedHashMapB.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapB.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onBackPressed();
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onBackPressed();
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onBackPressed();
                }
            }
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || linkedHashMapB.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapB.values()) {
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTWebView) {
                    ((MBridgeBTWebView) view).onConfigurationChanged(configuration);
                } else if (view instanceof MBridgeBTLayout) {
                    ((MBridgeBTLayout) view).onConfigurationChanged(configuration);
                }
            }
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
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
    public void onCreate(boolean z3) {
        String cMPTEntryUrl;
        CampaignEx campaignEx;
        try {
            int iFindLayout = findLayout("mbridge_bt_container");
            if (!h0.a(iFindLayout)) {
                b("mbridge_bt_container layout null");
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.f29219w.inflate(iFindLayout, this);
            this.f29216t = frameLayout;
            if (frameLayout == null) {
                b("ViewIds null");
                return;
            }
            this.f29204L = "";
            List<CampaignEx> list = this.f29198E;
            if (list == null || list.size() <= 0) {
                cMPTEntryUrl = "";
            } else {
                CampaignEx campaignEx2 = this.f29198E.get(0);
                cMPTEntryUrl = campaignEx2.getCMPTEntryUrl();
                this.f29204L = campaignEx2.getRequestId();
                this.f29205M = campaignEx2.getCurrentLocalRid();
            }
            this.f29218v = c(this.f30248d + "_" + this.f29204L + "_" + cMPTEntryUrl);
            com.mbridge.msdk.videocommon.a.e(this.f30248d + "_" + this.f29204L + "_" + cMPTEntryUrl);
            l();
            WindVaneWebView windVaneWebView = this.f29218v;
            if (windVaneWebView == null) {
                List<CampaignEx> list2 = this.f29198E;
                if (list2 == null || list2.size() <= 0 || (campaignEx = this.f29198E.get(0)) == null || !(z3 || campaignEx.isDynamicView())) {
                    b("big template webview is null");
                    return;
                } else {
                    a(this.f29220x);
                    return;
                }
            }
            com.mbridge.msdk.video.signal.factory.b bVar = new com.mbridge.msdk.video.signal.factory.b(this.f30247c, this, windVaneWebView);
            registerJsFactory(bVar);
            this.f29218v.setApiManagerJSFactory(bVar);
            if (this.f29218v.getParent() != null) {
                b("preload template webview is null or load error");
                return;
            }
            RelativeLayout.LayoutParams layoutParams = null;
            if (this.f29218v.getObject() instanceof k) {
                bVar.a((k) this.f29218v.getObject());
                if (this.f29218v != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.mbridge.msdk.foundation.same.a.f25484l, u0.d(getContext()));
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", this.f30252h.c());
                        jSONObject2.put("amount", this.f30252h.a());
                        jSONObject2.put("id", this.f30253i);
                        jSONObject.put("userId", this.f30251g);
                        jSONObject.put("reward", jSONObject2);
                        jSONObject.put("playVideoMute", this.j);
                        jSONObject.put(GearStrategyConsts.EV_EXTRA_INFO, this.f29208P);
                    } catch (JSONException e2) {
                        p0.a(f29193V, e2.getMessage());
                    } catch (Exception e10) {
                        p0.a(f29193V, e10.getMessage());
                    }
                    this.f29201I = new com.mbridge.msdk.video.bt.module.orglistener.c(k(), "");
                    String string = jSONObject.toString();
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("type", 1);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000133", this.f29198E, eVar);
                    } catch (Exception unused) {
                    }
                    getJSNotifyProxy().a(string);
                    getJSCommon().b(true);
                    getJSCommon().a(new f(this, 0 == true ? 1 : 0));
                }
                ((com.mbridge.msdk.video.signal.impl.d) getJSCommon()).f30284m.onInitSuccess();
            }
            this.f29218v.setBackgroundColor(0);
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || !linkedHashMapB.containsKey(this.f29196C)) {
                b("big template webviewLayout is null");
                return;
            }
            View view = linkedHashMapB.get(this.f29196C);
            if (view instanceof MBridgeBTLayout) {
                MBridgeBTLayout mBridgeBTLayout = (MBridgeBTLayout) view;
                this.f29217u = mBridgeBTLayout;
                try {
                    WindVaneWebView windVaneWebView2 = (WindVaneWebView) mBridgeBTLayout.getBtWebView();
                    k kVar = (k) windVaneWebView2.getObject();
                    kVar.setAdEvents(this.f29213U);
                    kVar.setVideoEvents(this.f29212T);
                    kVar.setAdSession(this.f29211S);
                    windVaneWebView2.setObject(kVar);
                } catch (Exception e11) {
                    p0.b(f29193V, e11.getMessage());
                }
                com.mbridge.msdk.foundation.feedback.b.b().a(this.f30248d + "_1", new a());
                this.f29217u.addView(this.f29218v, 0, new FrameLayout.LayoutParams(-1, -1));
                com.mbridge.msdk.foundation.feedback.b.b().d(this.f30248d + "_2");
                FeedBackButton feedBackButtonA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f30248d + "_1");
                if (com.mbridge.msdk.foundation.feedback.b.b().a() && feedBackButtonA != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonA.getLayoutParams();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.f25411e, com.mbridge.msdk.foundation.feedback.b.f25410d);
                    }
                    layoutParams.topMargin = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 10.0f);
                    layoutParams.leftMargin = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 10.0f);
                    feedBackButtonA.setLayoutParams(layoutParams);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonA.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonA);
                    }
                    this.f29217u.addView(feedBackButtonA);
                }
                this.f29217u.setTag(this.f29196C);
                linkedHashMapB.put(this.f29196C, this.f29217u);
                Iterator<View> it = linkedHashMapB.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    View next = it.next();
                    if (next instanceof MBridgeBTRootLayout) {
                        MBridgeBTRootLayout mBridgeBTRootLayout = (MBridgeBTRootLayout) next;
                        this.f29203K = mBridgeBTRootLayout.getInstanceId();
                        this.f29216t.addView(mBridgeBTRootLayout, new FrameLayout.LayoutParams(-1, -1));
                        break;
                    }
                }
                linkedHashMapB.remove(this.f29203K);
                linkedHashMapB.put(this.f29203K, this);
            }
            com.mbridge.msdk.video.bt.component.d.c().a(this.f30248d, this.j);
            com.mbridge.msdk.video.bt.component.d.c().d(this.f29196C, this.f29204L);
            com.mbridge.msdk.video.bt.component.d.c().d(this.f29203K, this.f29204L);
            com.mbridge.msdk.video.bt.component.d.c().a(this.f30248d + "_" + this.f29204L, this.f30247c);
            try {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new e(this.f29198E, getContext().getApplicationContext(), this.f30248d, this.f30249e));
            } catch (Throwable unused2) {
                p0.a(f29193V, "remove campaign failed");
            }
            List<CampaignEx> list3 = this.f29198E;
            if (list3 == null || list3.size() <= 0) {
                return;
            }
            a(this.f30250f, this.f29198E.get(0));
        } catch (Throwable th) {
            b("onCreate exception " + th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        if (this.f29197D) {
            return;
        }
        this.f29197D = true;
        if (this.f29211S != null) {
            p0.b("omsdk", "btc onDestroy");
            this.f29211S.c();
        }
        super.onDestroy();
        com.mbridge.msdk.video.bt.component.d.c().h(this.f30248d + "_" + this.f29204L);
        try {
            WindVaneWebView windVaneWebView = this.f29218v;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.f29218v.clearWebView();
                this.f29218v.release();
            }
            if (this.f29202J != null) {
                this.f29202J = null;
            }
            if (this.f29200G != null) {
                this.f29200G = null;
            }
            if (this.f29220x != null) {
                this.f29220x = null;
            }
            List<CampaignEx> list = this.f29198E;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.f29198E) {
                    if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                        com.mbridge.msdk.videocommon.a.e(this.f30248d + "_" + campaignEx.getRequestId() + "_" + campaignEx.getRewardTemplateMode().e());
                    }
                }
                com.mbridge.msdk.video.dynview.energize.a.a().d();
            }
            com.mbridge.msdk.video.bt.component.d.c().a(this.f29196C);
            com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d);
            com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L).remove(this.f29196C);
            com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L).remove(this.f29203K);
            com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L).clear();
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onPause() {
        CampaignEx campaignEx;
        super.onPause();
        List<CampaignEx> list = this.f29198E;
        if (list != null && list.size() > 0 && (campaignEx = this.f29198E.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.energize.a.a().b();
        }
        try {
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || linkedHashMapB.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapB.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onPause();
                }
            }
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onResume() {
        CampaignEx campaignEx;
        super.onResume();
        List<CampaignEx> list = this.f29198E;
        if (list != null && list.size() > 0 && (campaignEx = this.f29198E.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.energize.a.a().c();
        }
        if (com.mbridge.msdk.foundation.feedback.b.f25412f) {
            return;
        }
        try {
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || linkedHashMapB.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapB.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onResume();
                }
            }
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void onStop() {
        CampaignEx campaignEx;
        super.onStop();
        List<CampaignEx> list = this.f29198E;
        if (list != null && list.size() > 0 && (campaignEx = this.f29198E.get(0)) != null && campaignEx.isDynamicView()) {
            com.mbridge.msdk.video.dynview.energize.a.a().d();
        }
        try {
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || linkedHashMapB.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapB.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).onStop();
                }
            }
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.c
    public void reactDeveloper(Object obj, String str) {
        JSONObject jSONObjectOptJSONObject;
        int i7;
        if (this.f29200G == null || TextUtils.isEmpty(str)) {
            a(obj, "listener is null");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            String strOptString = jSONObject.optString("unitId", getUnitId());
            String strOptString2 = jSONObject.optString(MBridgeConstans.PLACEMENT_ID, getPlacementId());
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            CampaignEx campaignEx = this.f29198E.get(0);
            boolean z3 = true;
            if (iOptInt == 1 && jSONObjectOptJSONObject2 != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("expired");
                if (campaignEx != null) {
                    if (zOptBoolean) {
                        campaignEx.setSpareOfferFlag(1);
                    } else {
                        campaignEx.setSpareOfferFlag(0);
                    }
                }
            }
            setCBT(campaignEx);
            switch (iOptInt) {
                case 1:
                    this.f29200G.a();
                    this.f29200G.a(2, strOptString2, strOptString);
                    a(obj);
                    break;
                case 2:
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("error") : null;
                    this.f29200G.a(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("msg") : "");
                    this.f29200G.a(4, strOptString2, strOptString);
                    a(obj);
                    break;
                case 3:
                    this.f29200G.b(strOptString2, strOptString);
                    this.f29200G.a(5, strOptString2, strOptString);
                    a(obj);
                    break;
                case 4:
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("type", 2);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000147", this.f29198E, eVar);
                    } catch (Throwable th) {
                        p0.b(f29193V, th.getMessage());
                    }
                    this.f29200G.a(strOptString2, strOptString);
                    this.f29200G.a(6, strOptString2, strOptString);
                    a(obj);
                    break;
                case 5:
                    this.f29200G.a(jSONObject.optBoolean("isAutoClick"), strOptString2, strOptString);
                    a(obj);
                    break;
                case 6:
                    if (jSONObjectOptJSONObject2 != null) {
                        if (jSONObjectOptJSONObject2.optInt("convert") != 1) {
                            z3 = false;
                        }
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("reward");
                        String strOptString3 = jSONObjectOptJSONObject2.optString(GearStrategyConsts.EV_EXTRA_INFO);
                        if (!TextUtils.isEmpty(strOptString3)) {
                            this.f29208P = strOptString3;
                        }
                    } else {
                        z3 = false;
                        jSONObjectOptJSONObject = null;
                    }
                    CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject2.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                    com.mbridge.msdk.videocommon.entity.c cVarA = com.mbridge.msdk.videocommon.entity.c.a(jSONObjectOptJSONObject);
                    if (cVarA == null) {
                        cVarA = this.f30252h;
                    }
                    this.f29200G.a(7, strOptString2, strOptString);
                    try {
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar2.a("type", 2);
                        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar2);
                    } catch (Exception e2) {
                        if (MBridgeConstans.DEBUG) {
                            e2.printStackTrace();
                        }
                    }
                    if (this.k && ((i7 = this.f30255m) == com.mbridge.msdk.foundation.same.a.H || i7 == com.mbridge.msdk.foundation.same.a.f25459I)) {
                        this.f29200G.a(this.f29206N, this.f29207O);
                    }
                    if (!z3) {
                        cVarA.a(0);
                        p0.a("omsdk", "bt videoEvents :" + this.f29212T);
                        w7.b bVar = this.f29212T;
                        if (bVar != null) {
                            try {
                                i iVar = bVar.f38561a;
                                android.support.v4.media.session.a.c(iVar);
                                iVar.f38338e.a("skipped", null);
                                this.f29212T = null;
                            } catch (Exception e10) {
                                p0.a("omsdk", e10.getMessage());
                            }
                        }
                    }
                    this.f29200G.a(z3, cVarA);
                    p0.a(f29193V, "sendToServerRewardInfo");
                    if (!this.k && z3) {
                        if (campaignWithBackData != null) {
                            com.mbridge.msdk.video.module.report.b.a(campaignWithBackData, cVarA, strOptString, this.f30251g, this.f29208P);
                        } else {
                            com.mbridge.msdk.video.module.report.b.a(campaignEx, cVarA, strOptString, this.f30251g, this.f29208P);
                        }
                    }
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", campaignWithBackData);
                    a(obj);
                    break;
                default:
                    a(obj);
                    break;
            }
        } catch (JSONException e11) {
            a(obj, e11.getMessage());
            p0.a(f29193V, e11.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.signal.c
    public void reportUrls(Object obj, String str) {
        p0.a(f29193V, "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                int iOptInt = jSONObject.optInt("type");
                String strA = u0.a(jSONObject.optString("url"), "&tun=", l0.y() + "");
                int iOptInt2 = jSONObject.optInt("report");
                if (iOptInt2 == 0) {
                    Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                    List<CampaignEx> list = this.f29198E;
                    com.mbridge.msdk.click.a.a(contextD, list != null ? list.get(0) : null, "", strA, false, iOptInt != 0);
                } else {
                    Context contextD2 = com.mbridge.msdk.foundation.controller.c.m().d();
                    List<CampaignEx> list2 = this.f29198E;
                    com.mbridge.msdk.click.a.a(contextD2, list2 != null ? list2.get(0) : null, "", strA, false, iOptInt != 0, iOptInt2);
                }
            }
            b(obj, "");
        } catch (Throwable th) {
            p0.b(f29193V, "reportUrls", th);
        }
    }

    public void setAdEvents(C4529a c4529a) {
        this.f29213U = c4529a;
    }

    public void setAdSession(AbstractC4530b abstractC4530b) {
        this.f29211S = abstractC4530b;
    }

    public void setBTContainerCallback(com.mbridge.msdk.video.bt.module.listener.a aVar) {
        this.f29200G = aVar;
    }

    public void setCBT(CampaignEx campaignEx) {
        if (campaignEx != null) {
            if (campaignEx.getSpareOfferFlag() != 1) {
                campaignEx.setCbt(0);
                return;
            }
            com.mbridge.msdk.videocommon.setting.c cVar = this.f30250f;
            if (cVar != null) {
                if (cVar.A() == 1) {
                    campaignEx.setCbt(1);
                } else {
                    campaignEx.setCbt(0);
                }
            }
        }
    }

    public void setCampaignDownLoadTasks(List<com.mbridge.msdk.videocommon.download.a> list) {
        this.f29199F = list;
    }

    public void setCampaigns(List<CampaignEx> list) {
        CampaignEx campaignEx;
        this.f29198E = list;
        String currentLocalRid = "";
        if (list != null) {
            try {
                if (list.size() > 0 && (campaignEx = list.get(0)) != null) {
                    currentLocalRid = campaignEx.getCurrentLocalRid();
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(currentLocalRid)) {
            this.f29210R = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
        }
        if (this.f29210R == null) {
            this.f29210R = new com.mbridge.msdk.foundation.same.report.metrics.c();
        }
        this.f29210R.i(currentLocalRid);
        this.f29210R.b(list);
    }

    public void setChoiceOneCallback(com.mbridge.msdk.video.dynview.listener.d dVar) {
        this.f29209Q = dVar;
    }

    public void setDeveloperExtraData(String str) {
        this.f29208P = str;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f30259q = bVar;
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11, int i12) {
        try {
            String strA = c0.a(i7, i9, i10, i11, i12);
            p0.b(f29193V, strA);
            WindVaneWebView windVaneWebView = this.f29218v;
            if (windVaneWebView != null && (windVaneWebView.getObject() instanceof k) && !TextUtils.isEmpty(strA)) {
                ((k) this.f29218v.getObject()).a(strA);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29218v, "oncutoutfetched", Base64.encodeToString(strA.getBytes(), 0));
            }
            a(i9, i11, i10, i12);
            com.mbridge.msdk.video.bt.component.d.c().a(i7, i9, i10, i11, i12);
            LinkedHashMap<String, View> linkedHashMapB = com.mbridge.msdk.video.bt.component.d.c().b(this.f30248d, this.f29204L);
            if (linkedHashMapB == null || linkedHashMapB.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapB.values()) {
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).setNotchPadding(i9, i10, i11, i12);
                }
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).setNotchPadding(i7, i9, i10, i11, i12);
                }
                if ((view instanceof WindVaneWebView) && !TextUtils.isEmpty(strA)) {
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(view, "oncutoutfetched", Base64.encodeToString(strA.getBytes(), 0));
                }
            }
        } catch (Throwable th) {
            p0.a(f29193V, th.getMessage());
        }
    }

    public void setShowRewardVideoListener(h hVar) {
        this.H = hVar;
    }

    public void setVideoEvents(w7.b bVar) {
        this.f29212T = bVar;
    }

    private WindVaneWebView c(String str) {
        a.C0301a c0301aB = com.mbridge.msdk.videocommon.a.b(str);
        if (c0301aB == null) {
            return null;
        }
        this.f29196C = c0301aB.a();
        p0.a(f29193V, "get BT wraper.getTag = " + this.f29196C);
        c0301aB.a("");
        return c0301aB.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                HashMap map = new HashMap();
                List<com.mbridge.msdk.foundation.entity.d> listA = com.mbridge.msdk.foundation.db.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx.getCampaignUnitId(), campaignEx.getRequestId());
                if (listA == null || listA.size() <= 0 || listA.get(0) == null) {
                    return;
                }
                int iC = listA.get(0).c();
                String strB = listA.get(0).b();
                if (iC == 1) {
                    map.put("encrypt_p=", "encrypt_p=" + strB);
                    map.put("irlfa=", "irlfa=1");
                    for (Map.Entry entry : map.entrySet()) {
                        campaignEx.setOnlyImpressionURL(campaignEx.getOnlyImpressionURL().replaceAll((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private com.mbridge.msdk.video.bt.module.listener.b k() {
        if (this.f29202J == null) {
            this.f29202J = new c();
        }
        return this.f29202J;
    }

    private void l() {
        AbstractC4530b abstractC4530b = this.f29211S;
        if (abstractC4530b != null) {
            try {
                abstractC4530b.d(this);
                this.f29211S.f();
                p0.a("omsdk", "btc:  adSession.start();");
                if (this.f29213U != null) {
                    p0.a("omsdk", "btc:   adEvents.loaded");
                    this.f29213U.d(new C4034b());
                    p0.a("omsdk", "btc:   adEvents.impressionOccurred");
                    this.f29213U.b();
                }
            } catch (Exception e2) {
                p0.a("omsdk", e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.container.AbstractJSContainer
    public void b(String str) {
        h hVar = this.H;
        if (hVar != null) {
            hVar.a(this.f29210R, str);
        }
        super.b(str);
    }

    public void e(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, this.f30248d, it.next(), false, true);
                }
            } catch (Throwable th) {
                p0.b(f29193V, th.getMessage());
            }
        }
    }

    public class a implements com.mbridge.msdk.foundation.feedback.a {
        public a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBridgeBTContainer.f29193V, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBridgeBTContainer.f29193V, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b(MBridgeBTContainer.f29193V, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    private void a(Context context) {
        if (this.f29209Q == null) {
            b("ChoiceOneCallback is null");
            return;
        }
        HashMap map = new HashMap();
        map.put("choice_one_callback", this.f29209Q);
        com.mbridge.msdk.video.dynview.b.a().a(context, this.f29198E, new b(), map);
    }

    private com.mbridge.msdk.videocommon.download.a c(CampaignEx campaignEx) {
        List<com.mbridge.msdk.videocommon.download.a> list = this.f29199F;
        if (list == null || campaignEx == null) {
            return null;
        }
        for (com.mbridge.msdk.videocommon.download.a aVar : list) {
            if (aVar.c().getId().equals(campaignEx.getId())) {
                p0.a(f29193V, "tempContainer task initSuccess");
                return aVar;
            }
        }
        return null;
    }

    public class c implements com.mbridge.msdk.video.bt.module.listener.b {
        public c() {
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void a(String str) {
            if (MBridgeBTContainer.this.f29218v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, ((AbstractJSContainer) MBridgeBTContainer.this).f30249e);
                    jSONObject2.put("unitId", ((AbstractJSContainer) MBridgeBTContainer.this).f30248d);
                    jSONObject.put("data", jSONObject2);
                    p0.a(MBridgeBTContainer.f29193V, " BT Call H5 onAdShow " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(MBridgeBTContainer.f29193V, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewPlayStart", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void b(String str, String str2, String str3) {
            if (MBridgeBTContainer.this.f29218v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                    jSONObject2.put("unitId", str3);
                    jSONObject.put("data", jSONObject2);
                    p0.a(MBridgeBTContainer.f29193V, " BT Call H5 onVideoAdClicked " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(MBridgeBTContainer.f29193V, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void c(String str, String str2, String str3) {
            if (MBridgeBTContainer.this.f29218v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                    jSONObject2.put("unitId", str3);
                    jSONObject.put("data", jSONObject2);
                    p0.a(MBridgeBTContainer.f29193V, " BT Call H5 onEndcardShow " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(MBridgeBTContainer.f29193V, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewEndcardShowSuccess", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void a(String str, boolean z3, com.mbridge.msdk.videocommon.entity.c cVar) {
            if (MBridgeBTContainer.this.f29218v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    if (cVar != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("name", cVar.c());
                        jSONObject3.put("amount", cVar.a());
                        jSONObject2.put("reward", jSONObject3);
                    }
                    jSONObject2.put("isComplete", z3);
                    jSONObject2.put("convert", z3 ? 1 : 2);
                    jSONObject.put("data", jSONObject2);
                    p0.a(MBridgeBTContainer.f29193V, " BT Call H5 onAdClose " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(MBridgeBTContainer.f29193V, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewDismissed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void a(boolean z3, int i7) {
            MBridgeBTContainer.this.f29206N = z3;
            MBridgeBTContainer.this.f29207O = i7;
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void a(String str, String str2) {
            if (MBridgeBTContainer.this.f29218v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, ((AbstractJSContainer) MBridgeBTContainer.this).f30249e);
                    jSONObject2.put("unitId", ((AbstractJSContainer) MBridgeBTContainer.this).f30248d);
                    jSONObject2.put("error", str2);
                    jSONObject.put("data", jSONObject2);
                    p0.a(MBridgeBTContainer.f29193V, " BT Call H5 onShowFail " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(MBridgeBTContainer.f29193V, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewPlayFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void a(String str, String str2, String str3) {
            if (MBridgeBTContainer.this.f29218v != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", str);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("convert", true);
                    jSONObject2.put(MBridgeConstans.PLACEMENT_ID, str2);
                    jSONObject2.put("unitId", str3);
                    jSONObject.put("data", jSONObject2);
                    p0.a(MBridgeBTContainer.f29193V, " BT Call H5 onVideoComplete " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(MBridgeBTContainer.f29193V, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeBTContainer.this.f29218v, "onSubPlayTemplateViewPlayCompleted", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }

        @Override // com.mbridge.msdk.video.bt.module.listener.b
        public void a(String str, int i7, String str2, String str3) {
            if (MBridgeBTContainer.this.H != null) {
                MBridgeBTContainer.this.H.a(i7, str2, str3);
            }
        }
    }

    public MBridgeBTContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29214r = 0;
        this.f29215s = 1;
        this.f29194A = false;
        this.f29195B = true;
        this.f29197D = false;
        this.f29211S = null;
        this.f29212T = null;
        this.f29213U = null;
        init(context);
    }

    private void a(int i7, int i9, int i10, int i11) {
        TextView textView;
        FrameLayout.LayoutParams layoutParams;
        List<CampaignEx> list = this.f29198E;
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            if (!this.f29198E.get(0).isDynamicView() || (textView = this.f29221y) == null || (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) == null) {
                return;
            }
            if (i7 > 0) {
                layoutParams.leftMargin = i7;
            }
            if (i10 > 0) {
                layoutParams.rightMargin = i10;
            }
            if (i9 > 0) {
                layoutParams.topMargin = i9;
            }
            if (i11 > 0) {
                layoutParams.bottomMargin = i11;
            }
            this.f29221y.setLayoutParams(layoutParams);
            if (this.f29222z != null) {
                try {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.f29222z.getLayoutParams());
                    layoutParams2.leftMargin = layoutParams.rightMargin;
                    layoutParams2.topMargin = layoutParams.topMargin;
                    this.f29222z.setLayoutParams(layoutParams2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e10) {
            p0.b(f29193V, e10.getMessage());
        }
    }

    public class b implements com.mbridge.msdk.video.dynview.listener.h {
        public b() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            CampaignEx campaignEx;
            String string;
            if (aVar != null) {
                if (MBridgeBTContainer.this.f29216t == null || aVar.b() == null) {
                    MBridgeBTContainer.this.b("nativeview is null");
                    return;
                }
                MBridgeBTContainer.this.f29216t.removeAllViews();
                MBridgeBTContainer.this.f29216t.addView(aVar.b());
                MBridgeBTContainer mBridgeBTContainer = MBridgeBTContainer.this;
                mBridgeBTContainer.f29221y = (TextView) mBridgeBTContainer.findViewById(mBridgeBTContainer.findID("mbridge_choice_one_countdown_tv"));
                MBridgeBTContainer mBridgeBTContainer2 = MBridgeBTContainer.this;
                mBridgeBTContainer2.f29222z = (ImageView) mBridgeBTContainer2.findViewById(mBridgeBTContainer2.findID("mbridge_iv_link"));
                if (MBridgeBTContainer.this.f29200G != null) {
                    MBridgeBTContainer.this.f29200G.a();
                    MBridgeBTContainer.this.f29200G.a(2, ((AbstractJSContainer) MBridgeBTContainer.this).f30249e, ((AbstractJSContainer) MBridgeBTContainer.this).f30248d);
                }
                if (MBridgeBTContainer.this.f29198E == null || MBridgeBTContainer.this.f29198E.size() <= 0 || (campaignEx = (CampaignEx) MBridgeBTContainer.this.f29198E.get(0)) == null) {
                    return;
                }
                if (campaignEx.isBidCampaign()) {
                    MBridgeBTContainer.this.d(campaignEx);
                }
                String onlyImpressionURL = campaignEx.getOnlyImpressionURL();
                com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), ((AbstractJSContainer) MBridgeBTContainer.this).f30248d);
                int iA = cVarC != null ? cVarC.A() : 1;
                if (campaignEx.getSpareOfferFlag() == 1) {
                    StringBuilder sbC = AbstractC4428f.c(onlyImpressionURL, "&to=1&cbt=");
                    sbC.append(campaignEx.getCbt());
                    sbC.append("&tmorl=");
                    sbC.append(iA);
                    string = sbC.toString();
                } else {
                    StringBuilder sbC2 = AbstractC4428f.c(onlyImpressionURL, "&to=0&cbt=");
                    sbC2.append(campaignEx.getCbt());
                    sbC2.append("&tmorl=");
                    sbC2.append(iA);
                    string = sbC2.toString();
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx, ((AbstractJSContainer) MBridgeBTContainer.this).f30248d, string, false, true, com.mbridge.msdk.click.retry.a.f24562n);
                com.mbridge.msdk.foundation.same.buffer.b.f25513l.put(campaignEx.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                MBridgeBTContainer.this.e(campaignEx);
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("type", "choseFromTwoShow");
                    com.mbridge.msdk.video.module.report.a.a("2000103", campaignEx, eVar);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        e2.printStackTrace();
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            String str;
            if (aVar != null) {
                str = "errorCode:" + aVar.a() + "Msg:" + aVar.b();
            } else {
                str = "";
            }
            MBridgeBTContainer.this.b("nativeview is null" + str);
        }
    }
}
