package com.mbridge.msdk.video.dynview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.bt.module.orglistener.f;
import com.mbridge.msdk.video.module.MBridgeBaseView;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeOrderCampView extends MBridgeBaseView {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MBridgeOrderCampView f29487m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<CampaignEx> f29488n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f29489o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f29490p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f29491q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f29492r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f29493s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private FeedBackButton f29494t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f29495u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f29496v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.c f29497w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.mbridge.msdk.video.dynview.listener.b f29498x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f29499y;

    public class a implements com.mbridge.msdk.video.dynview.listener.c {
        public a() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.c
        public void a(CampaignEx campaignEx, int i7) {
            if (campaignEx != null) {
                try {
                    MBridgeOrderCampView.this.setCampaign(campaignEx);
                    campaignEx.setClickTempSource(2);
                    campaignEx.setTriggerClickSource(2);
                    MBridgeOrderCampView.this.a(campaignEx, 0, i7);
                } catch (Exception e2) {
                    p0.b(MBridgeBaseView.TAG, e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.dynview.listener.c
        public void close() {
            MBridgeOrderCampView.this.g();
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
        }
    }

    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f29504a;

        public d(String str) {
            this.f29504a = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.mbridge.msdk.click.c.e(((MBridgeBaseView) MBridgeOrderCampView.this).f29585a, this.f29504a);
        }
    }

    public MBridgeOrderCampView(Context context) {
        super(context);
        this.f29496v = false;
        this.f29497w = new a();
        this.f29499y = false;
    }

    private void f() {
        if (this.f29495u == null) {
            return;
        }
        g gVarH = N.h(h.b());
        if (gVarH == null) {
            this.f29495u.setVisibility(8);
            return;
        }
        String strC = gVarH.c();
        if (TextUtils.isEmpty(strC)) {
            this.f29495u.setVisibility(8);
        }
        this.f29495u.setOnClickListener(new d(strC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            e eVar = new e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f29586b);
        } catch (Throwable th) {
            p0.a(MBridgeBaseView.TAG, th.getMessage());
        }
        try {
            com.mbridge.msdk.video.dynview.moffer.a.a().b();
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null) {
            aVar.a(104, "");
        }
    }

    public void createView(ViewGroup viewGroup) {
        if (this.f29488n == null) {
            com.mbridge.msdk.video.dynview.listener.b bVar = this.f29498x;
            if (bVar != null) {
                bVar.b();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("order_view_callback", this.f29497w);
        com.mbridge.msdk.video.dynview.b.a().a(new com.mbridge.msdk.video.dynview.wrapper.c().b(com.mbridge.msdk.foundation.controller.c.m().d(), this.f29488n), new b(viewGroup), map);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        this.f29487m = this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        JSONException e2;
        JSONObject jSONObject;
        super.onAttachedToWindow();
        if (this.f29488n == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f29488n.size(); i7++) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e10) {
                e2 = e10;
                jSONObject = null;
            }
            try {
                jSONObject.put("camp_position", i7);
            } catch (JSONException e11) {
                e2 = e11;
                e2.printStackTrace();
            }
            com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
            if (aVar != null) {
                aVar.a(110, jSONObject);
            }
        }
    }

    public void setCampOrderViewBuildCallback(com.mbridge.msdk.video.dynview.listener.b bVar) {
        this.f29498x = bVar;
    }

    public void setCampaignExes(List<CampaignEx> list) {
        this.f29488n = list;
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11) {
        this.f29489o = i7;
        this.f29490p = i9;
        this.f29491q = i10;
        this.f29492r = i11;
        setViewStatus();
    }

    public void setRewarded(boolean z3) {
        this.f29499y = z3;
    }

    public void setViewStatus() {
        MBridgeOrderCampView mBridgeOrderCampView = this.f29487m;
        if (mBridgeOrderCampView == null || !this.f29499y) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) mBridgeOrderCampView.findViewById(filterFindViewId(this.f29496v, "mbridge_native_order_camp_controller"));
        this.f29494t = (FeedBackButton) this.f29487m.findViewById(filterFindViewId(this.f29496v, "mbridge_native_order_camp_feed_btn"));
        this.f29495u = (ImageView) this.f29487m.findViewById(filterFindViewId(this.f29496v, "mbridge_iv_link"));
        if (relativeLayout != null) {
            relativeLayout.setPadding(this.f29489o, this.f29491q, this.f29490p, this.f29492r);
        }
        if (this.f29494t != null) {
            try {
                e();
            } catch (Exception e2) {
                p0.b(MBridgeBaseView.TAG, e2.getMessage());
            }
        }
        if (this.f29495u != null) {
            try {
                f();
            } catch (Exception e10) {
                p0.b(MBridgeBaseView.TAG, e10.getMessage());
            }
        }
    }

    public void startAlphaAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        this.f29487m.startAnimation(alphaAnimation);
    }

    public void startTranslateAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation.setDuration(500L);
        this.f29487m.startAnimation(translateAnimation);
    }

    private void e() {
        List<CampaignEx> list = this.f29488n;
        if (list == null || list.get(0) == null) {
            FeedBackButton feedBackButton = this.f29494t;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        this.f29493s = this.f29488n.get(0).getCampaignUnitId();
        this.f29586b = this.f29488n.get(0);
        com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29493s, "_2"), this.f29586b);
        if (this.f29494t == null) {
            return;
        }
        if (!com.mbridge.msdk.foundation.feedback.b.b().a()) {
            this.f29494t.setVisibility(8);
        } else {
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29493s, "_2"), new c());
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29493s, "_2"), this.f29494t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, int i7, int i9) {
        JSONException e2;
        JSONObject jSONObject;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.f() + "";
                }
                String str2 = str;
                j.a(com.mbridge.msdk.foundation.controller.c.m().d(), "order_view_click" + str2, campaignEx.getCampaignUnitId(), campaignEx.isBidCampaign(), campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), str2);
            } catch (Exception e10) {
                p0.b(MBridgeBaseView.TAG, e10.getMessage());
            }
        }
        try {
            jSONObject = new JSONObject();
        } catch (JSONException e11) {
            e2 = e11;
            jSONObject = null;
        }
        try {
            jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(i7));
            jSONObject.put("camp_position", i9);
        } catch (JSONException e12) {
            e2 = e12;
            e2.printStackTrace();
        }
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null) {
            aVar.a(105, jSONObject);
        }
    }

    public MBridgeOrderCampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29496v = false;
        this.f29497w = new a();
        this.f29499y = false;
    }

    public class b implements com.mbridge.msdk.video.dynview.listener.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f29501a;

        public b(ViewGroup viewGroup) {
            this.f29501a = viewGroup;
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                try {
                    MBridgeOrderCampView.this.f29487m.addView(aVar.b());
                    MBridgeOrderCampView.this.f29496v = aVar.c();
                    this.f29501a.removeAllViews();
                    this.f29501a.addView(MBridgeOrderCampView.this.f29487m);
                    f.a(com.mbridge.msdk.foundation.controller.c.m().d(), (List<CampaignEx>) MBridgeOrderCampView.this.f29488n, ((CampaignEx) MBridgeOrderCampView.this.f29488n.get(0)).getCampaignUnitId());
                    MBridgeOrderCampView.this.setViewStatus();
                    if (MBridgeOrderCampView.this.f29498x != null) {
                        MBridgeOrderCampView.this.f29498x.a();
                    }
                } catch (Exception e2) {
                    p0.b(MBridgeBaseView.TAG, e2.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            try {
                f.a(com.mbridge.msdk.foundation.controller.c.m().d(), (List<CampaignEx>) MBridgeOrderCampView.this.f29488n, ((CampaignEx) MBridgeOrderCampView.this.f29488n.get(0)).getCampaignUnitId(), aVar.b());
                if (MBridgeOrderCampView.this.f29498x != null) {
                    MBridgeOrderCampView.this.f29498x.b();
                }
            } catch (Exception e2) {
                p0.b(MBridgeBaseView.TAG, e2.getMessage());
            }
        }
    }
}
