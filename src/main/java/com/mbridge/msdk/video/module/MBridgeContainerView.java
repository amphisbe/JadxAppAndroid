package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.same.report.g;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.c0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.video.dynview.widget.MBridgeOrderCampView;
import com.mbridge.msdk.video.module.listener.impl.i;
import com.mbridge.msdk.video.module.listener.impl.k;
import com.mbridge.msdk.video.module.listener.impl.l;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeContainerView extends MBridgeBaseView implements f, h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f29612A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f29613B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29614C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f29615D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f29616E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f29617F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f29618G;
    private int H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f29619I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f29620J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f29621K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f29622L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f29623M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f29624N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f29625O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f29626P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.factory.b f29627Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private boolean f29628R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f29629S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private List<CampaignEx> f29630T;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MBridgePlayableView f29631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MBridgeClickCTAView f29632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MBridgeClickMiniCardView f29633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private MBridgeNativeEndCardView f29634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MBridgeH5EndCardView f29635q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MBridgeVastEndCardView f29636r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MBridgeLandingPageView f29637s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private MBridgeVideoEndCoverView f29638t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private MBridgeAlertWebview f29639u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MBridgeOrderCampView f29640v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f29641w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f29642x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f29643y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f29644z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.video.signal.factory.b f29645a;

        public a(com.mbridge.msdk.video.signal.factory.b bVar) {
            this.f29645a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
            mBridgeContainerView.a(this.f29645a, Integer.valueOf(mBridgeContainerView.f29586b.getVideo_end_type()));
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.video.signal.factory.b f29647a;

        public b(com.mbridge.msdk.video.signal.factory.b bVar) {
            this.f29647a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
            mBridgeContainerView.a(this.f29647a, Integer.valueOf(mBridgeContainerView.f29586b.getVideo_end_type()));
        }
    }

    public class c implements com.mbridge.msdk.video.dynview.listener.b {
        public c() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.b
        public void a() {
            com.mbridge.msdk.video.module.listener.a aVar = MBridgeContainerView.this.notifyListener;
            if (aVar != null) {
                aVar.a(117, "");
            }
        }

        @Override // com.mbridge.msdk.video.dynview.listener.b
        public void b() {
            if (MBridgeContainerView.this.f29586b.getAdSpaceT() == 2) {
                MBridgeContainerView.this.showVideoEndCover();
            } else {
                MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                mBridgeContainerView.showEndcard(mBridgeContainerView.f29586b.getVideo_end_type());
            }
        }
    }

    public class d extends i {
        public d(com.mbridge.msdk.video.module.listener.a aVar) {
            super(aVar);
        }

        @Override // com.mbridge.msdk.video.module.listener.impl.i, com.mbridge.msdk.video.module.listener.impl.f, com.mbridge.msdk.video.module.listener.a
        public void a(int i7, Object obj) {
            super.a(i7, obj);
            if (i7 == 100) {
                MBridgeContainerView.this.webviewshow();
                MBridgeContainerView mBridgeContainerView = MBridgeContainerView.this;
                mBridgeContainerView.onConfigurationChanged(mBridgeContainerView.getResources().getConfiguration());
                n nVar = new n();
                nVar.n(MBridgeContainerView.this.f29586b.getRequestId());
                nVar.o(MBridgeContainerView.this.f29586b.getRequestIdNotice());
                nVar.b(MBridgeContainerView.this.f29586b.getId());
                nVar.b(MBridgeContainerView.this.f29586b.isMraid() ? n.f25357N : n.f25358O);
                MBridgeContainerView mBridgeContainerView2 = MBridgeContainerView.this;
                g.d(nVar, mBridgeContainerView2.f29585a, mBridgeContainerView2.f29641w);
            }
        }
    }

    public MBridgeContainerView(Context context) {
        super(context);
        this.f29643y = 1;
        this.f29644z = 1;
        this.f29612A = 1;
        this.f29613B = false;
        this.f29614C = false;
        this.f29615D = false;
        this.f29616E = true;
        this.f29617F = false;
        this.f29618G = false;
        this.f29619I = false;
        this.f29620J = false;
        this.f29628R = false;
        this.f29629S = false;
        this.f29630T = new ArrayList();
    }

    private void addCTAView() {
        if (this.f29632n == null) {
            b(-1);
        }
        if (this.f29632n != null) {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || !campaignEx.isDynamicView()) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(12, -1);
                addView(this.f29632n, 0, layoutParams);
            }
        }
    }

    private void b(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29627Q = bVar;
        if (this.f29638t == null) {
            MBridgeVideoEndCoverView mBridgeVideoEndCoverView = new MBridgeVideoEndCoverView(this.f29585a);
            this.f29638t = mBridgeVideoEndCoverView;
            mBridgeVideoEndCoverView.setCampaign(this.f29586b);
            this.f29638t.setNotifyListener(new i(this.notifyListener));
            this.f29638t.preLoadData(bVar);
        }
    }

    private void e() {
        if (this.f29639u == null) {
            q();
        }
        MBridgeAlertWebview mBridgeAlertWebview = this.f29639u;
        if (mBridgeAlertWebview != null && mBridgeAlertWebview.getParent() != null) {
            removeView(this.f29639u);
        }
        addView(this.f29639u);
    }

    private void f() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            boolean zIsDynamicView = campaignEx.isDynamicView();
            boolean zL = u0.l(this.f29586b.getendcard_url());
            if (zIsDynamicView && !zL && !this.f29586b.isMraid()) {
                j();
                return;
            }
        }
        if (this.f29643y != 2 || this.f29619I) {
            j();
        } else {
            g();
        }
    }

    private void g() {
        if (this.f29635q == null) {
            a(this.f29627Q, (Integer) 2);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView == null || !mBridgeH5EndCardView.isLoadSuccess()) {
            j();
            MBridgeH5EndCardView mBridgeH5EndCardView2 = this.f29635q;
            if (mBridgeH5EndCardView2 != null) {
                mBridgeH5EndCardView2.reportRenderResult("timeout", 3);
                this.f29635q.setError(true);
            }
        } else {
            this.f29619I = true;
            addView(this.f29635q);
            webviewshow();
            onConfigurationChanged(getResources().getConfiguration());
            this.f29635q.excuteTask();
            this.f29635q.setNotchValue(this.f29626P, this.f29621K, this.f29622L, this.f29623M, this.f29624N);
            n nVar = new n();
            nVar.n(this.f29586b.getRequestId());
            nVar.o(this.f29586b.getRequestIdNotice());
            nVar.b(this.f29586b.getId());
            nVar.b(this.f29586b.isMraid() ? n.f25357N : n.f25358O);
            g.d(nVar, this.f29585a, this.f29641w);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView3 = this.f29635q;
        if (mBridgeH5EndCardView3 != null) {
            mBridgeH5EndCardView3.setUnitId(this.f29641w);
        }
    }

    private void h() {
        if (this.f29637s == null) {
            a(this.f29627Q, (Integer) 4);
        }
        this.f29637s.setUnitId(this.f29641w);
        this.f29637s.preLoadData(this.f29627Q);
        addView(this.f29637s);
    }

    private void i() {
        if (this.f29633o == null) {
            b(-2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        if (this.f29615D && this.f29616E) {
            this.f29616E = false;
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        addView(this.f29633o, layoutParams);
    }

    private void j() {
        this.f29643y = 1;
        if (this.f29634p == null) {
            a(this.f29627Q, (Integer) 2);
        }
        addView(this.f29634p);
        onConfigurationChanged(getResources().getConfiguration());
        this.f29634p.notifyShowListener();
        this.f29629S = true;
        bringToFront();
    }

    private void k() {
        if (this.f29631m == null) {
            preLoadData(this.f29627Q);
        }
        addView(this.f29631m);
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.setUnitId(this.f29641w);
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null && campaignEx.isMraid() && this.f29586b.getPlayable_ads_without_video() == 2) {
                this.f29631m.setCloseVisible(0);
            }
            this.f29631m.setNotchValue(this.f29626P, this.f29621K, this.f29622L, this.f29623M, this.f29624N);
        }
    }

    private void l() {
        if (this.f29636r == null) {
            a(this.f29627Q, (Integer) 3);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        addView(this.f29636r, layoutParams);
        this.f29636r.notifyShowListener();
    }

    private void m() {
        if (this.f29638t == null) {
            b(this.f29627Q);
        }
        addView(this.f29638t);
        onConfigurationChanged(getResources().getConfiguration());
        this.f29629S = true;
        bringToFront();
    }

    private boolean n() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup.indexOfChild(this) == viewGroup.getChildCount() - 1;
    }

    private void o() {
        this.f29614C = false;
        this.f29629S = false;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int i7 = 0;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                View childAt = viewGroup.getChildAt(i7);
                if (childAt instanceof MBridgeContainerView) {
                    i7++;
                } else {
                    viewGroup.bringChildToFront(childAt);
                }
            }
        }
    }

    private void p() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null) {
            return;
        }
        String str = campaignEx.getendcard_url();
        int i7 = 404;
        if (!TextUtils.isEmpty(str)) {
            try {
                i7 = Integer.parseInt(b1.a(str, "ecid"));
            } catch (Throwable th) {
                p0.b(MBridgeBaseView.TAG, th.getMessage());
            }
        }
        this.f29634p = new MBridgeNativeEndCardView(this.f29585a, null, true, i7, this.f29586b.getAdSpaceT() == 2, this.k, this.f29586b.getMof_tplid());
        if (this.f29586b.getDynamicTempCode() != 5) {
            this.f29634p.setCampaign(this.f29586b);
            return;
        }
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null && (aVar instanceof k)) {
            ((k) aVar).a(this.f29586b);
        }
        this.f29634p.setCampaign(this.f29586b);
    }

    private void q() {
        if (this.f29639u == null) {
            MBridgeAlertWebview mBridgeAlertWebview = new MBridgeAlertWebview(this.f29585a);
            this.f29639u = mBridgeAlertWebview;
            mBridgeAlertWebview.setUnitId(this.f29641w);
            this.f29639u.setCampaign(this.f29586b);
        }
        this.f29639u.preLoadData(this.f29627Q);
    }

    private void r() {
        setWrapContent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
        }
    }

    public void addOrderViewData(List<CampaignEx> list) {
        if (list == null) {
            return;
        }
        this.f29630T = list;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view == null) {
            p0.b(MBridgeBaseView.TAG, "view is null");
        } else {
            a(view);
            super.addView(view);
        }
    }

    public boolean canBackPress() {
        if (this.f29634p != null) {
            return false;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null) {
            return mBridgeH5EndCardView.canBackPress();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.f29637s;
        if (mBridgeLandingPageView != null) {
            return mBridgeLandingPageView.canBackPress();
        }
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null) {
            return mBridgePlayableView.canBackPress();
        }
        return false;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void configurationChanged(int i7, int i9, int i10) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
        if (mBridgeClickMiniCardView == null || mBridgeClickMiniCardView.getVisibility() != 0) {
            return;
        }
        this.f29633o.resizeMiniCard(i7, i9);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean endCardShowing() {
        return this.f29613B;
    }

    public boolean endcardIsPlayable() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        return mBridgeH5EndCardView != null && mBridgeH5EndCardView.isPlayable();
    }

    public MBridgeH5EndCardView getH5EndCardView() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        return mBridgeH5EndCardView == null ? this.f29631m : mBridgeH5EndCardView;
    }

    public CampaignEx getReSetCampaign() {
        if (!this.f29586b.isDynamicView() || !TextUtils.isEmpty(this.f29586b.getendcard_url())) {
            return null;
        }
        int size = this.f29630T.size();
        int i7 = 0;
        int i9 = 0;
        while (true) {
            if (i9 < size) {
                if (this.f29630T.get(i9) != null && this.f29630T.get(i9).getId() == this.f29586b.getId()) {
                    i7 = i9 - 1;
                    break;
                }
                i9++;
            } else {
                break;
            }
        }
        if (i7 < 0 || i7 >= size || this.f29630T.get(i7) == null) {
            return null;
        }
        return this.f29630T.get(i7);
    }

    public boolean getShowingTransparent() {
        return this.f29615D;
    }

    public String getUnitID() {
        return this.f29641w;
    }

    public int getVideoInteractiveType() {
        return this.f29642x;
    }

    public int getVideoSkipTime() {
        return this.H;
    }

    public void handlerPlayableException(String str) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView == null) {
            f();
            return;
        }
        mBridgeH5EndCardView.handlerPlayableException(str);
        if (this.f29619I) {
            f();
        }
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void hideAlertWebview() {
        if (isLast()) {
            return;
        }
        if (this.f29628R && !this.f29629S) {
            o();
            this.f29628R = false;
        }
        MBridgeAlertWebview mBridgeAlertWebview = this.f29639u;
        if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
            return;
        }
        removeView(this.f29639u);
        MBridgeClickCTAView mBridgeClickCTAView = this.f29632n;
        if (mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null) {
            return;
        }
        r();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        setVisibility(0);
    }

    public void install(CampaignEx campaignEx) {
        this.notifyListener.a(105, campaignEx);
    }

    public boolean isLast() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup != null && viewGroup.indexOfChild(this) == 0;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void ivRewardAdsWithoutVideo(String str) {
        this.notifyListener.a(103, str);
    }

    public boolean miniCardLoaded() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
        return mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.isLoadSuccess();
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean miniCardShowing() {
        return this.f29614C;
    }

    @Override // com.mbridge.msdk.video.signal.h
    public void notifyCloseBtn(int i7) {
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.notifyCloseBtn(i7);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.notifyCloseBtn(i7);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a(configuration, this.f29631m, this.f29632n, this.f29633o, this.f29634p, this.f29635q, this.f29636r, this.f29637s, this.f29638t);
    }

    public void onEndcardBackPress() {
        if (this.f29634p != null || this.f29636r != null) {
            this.notifyListener.a(104, "");
            try {
                com.mbridge.msdk.video.dynview.moffer.a.a().b();
                return;
            } catch (Exception e2) {
                p0.b(MBridgeBaseView.TAG, e2.getMessage());
                return;
            }
        }
        if (this.f29637s != null) {
            this.notifyListener.a(103, "");
            return;
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.onBackPress();
        }
    }

    public void onMiniEndcardBackPress() {
        if (this.f29614C) {
            this.notifyListener.a(107, "");
        }
    }

    public void onPlayableBackPress() {
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.onBackPress();
        }
    }

    public void orientation(Configuration configuration) {
        a(this.f29631m, this.f29633o, this.f29635q, this.f29639u);
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29627Q = bVar;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            if (campaignEx.getPlayable_ads_without_video() == 2) {
                a(bVar);
            } else {
                b(this.f29642x);
                if (this.f29586b.isDynamicView()) {
                    try {
                        a(bVar, Integer.valueOf(this.f29586b.getVideo_end_type()));
                    } catch (Throwable th) {
                        p0.b(MBridgeBaseView.TAG, th.getMessage());
                        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new a(bVar));
                    }
                    if (!u0.l(this.f29586b.getendcard_url())) {
                        try {
                            String strA = b1.a(this.f29586b.getendcard_url(), "mof");
                            if (!TextUtils.isEmpty(strA) && Integer.parseInt(strA) == 1) {
                                com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f29586b, 2);
                            }
                        } catch (Exception e2) {
                            p0.b(MBridgeBaseView.TAG, e2.getMessage());
                        }
                    }
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new b(bVar), getVideoSkipTime());
                }
            }
            q();
        }
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void readyStatus(int i7) {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.readyStatus(i7);
        }
    }

    public void release() {
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.release();
            this.f29635q = null;
        }
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.release();
        }
        MBridgeLandingPageView mBridgeLandingPageView = this.f29637s;
        if (mBridgeLandingPageView != null) {
            mBridgeLandingPageView.release();
        }
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f29634p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.clearMoreOfferBitmap();
            this.f29634p.release();
        }
        if (this.notifyListener != null) {
            this.notifyListener = null;
        }
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void resizeMiniCard(int i7, int i9, int i10) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.resizeMiniCard(i7, i9);
            this.f29633o.setRadius(i10);
            removeAllViews();
            setMatchParent();
            this.f29629S = true;
            bringToFront();
            i();
        }
    }

    public void setCloseDelayTime(int i7) {
        this.f29644z = i7;
    }

    public void setEndscreenType(int i7) {
        this.f29643y = i7;
    }

    public void setJSFactory(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29627Q = bVar;
    }

    public void setMBridgeClickMiniCardViewTransparent() {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMBridgeClickMiniCardViewTransparent();
            this.f29633o.setMBridgeClickMiniCardViewClickable(false);
        }
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11, int i12) {
        p0.b(MBridgeBaseView.TAG, "NOTCH ContainerView ".concat(String.format("%1s-%2s-%3s-%4s-%5s", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i7))));
        this.f29625O = i7;
        this.f29621K = i9;
        this.f29622L = i10;
        this.f29623M = i11;
        this.f29624N = i12;
        this.f29626P = c0.a(i7, i9, i10, i11, i12);
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f29634p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setNotchPadding(i9, i10, i11, i12);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.f29668p != null) {
            mBridgeH5EndCardView.setNotchValue(this.f29626P, i9, i10, i11, i12);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29635q.f29668p, "oncutoutfetched", Base64.encodeToString(this.f29626P.getBytes(), 0));
        }
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null && mBridgePlayableView.f29668p != null) {
            mBridgePlayableView.setNotchValue(this.f29626P, i9, i10, i11, i12);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29631m.f29668p, "oncutoutfetched", Base64.encodeToString(this.f29626P.getBytes(), 0));
        }
        MBridgeOrderCampView mBridgeOrderCampView = this.f29640v;
        if (mBridgeOrderCampView != null) {
            mBridgeOrderCampView.setNotchPadding(i9, i10, i11, i12);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void setNotifyListener(com.mbridge.msdk.video.module.listener.a aVar) {
        super.setNotifyListener(aVar);
        a(aVar, this.f29631m, this.f29632n, this.f29633o, this.f29634p, this.f29635q, this.f29636r, this.f29637s, this.f29638t);
    }

    public void setOnPause() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f29634p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnPause();
        }
    }

    public void setOnResume() {
        MBridgeNativeEndCardView mBridgeNativeEndCardView = this.f29634p;
        if (mBridgeNativeEndCardView != null) {
            mBridgeNativeEndCardView.setOnResume();
        }
    }

    public void setPlayCloseBtnTm(int i7) {
        this.f29612A = i7;
    }

    public void setRewardStatus(boolean z3) {
        this.f29620J = z3;
    }

    public void setShowingTransparent(boolean z3) {
        this.f29615D = z3;
    }

    public void setUnitID(String str) {
        this.f29641w = str;
    }

    public void setVideoInteractiveType(int i7) {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            this.f29642x = i7;
            return;
        }
        int iB = com.mbridge.msdk.video.dynview.util.a.b(this.f29586b);
        if (iB == 100) {
            this.f29642x = i7;
        } else {
            this.f29642x = iB;
        }
    }

    public void setVideoSkipTime(int i7) {
        this.H = i7;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public boolean showAlertWebView() {
        MBridgeAlertWebview mBridgeAlertWebview = this.f29639u;
        if (mBridgeAlertWebview == null || !mBridgeAlertWebview.isLoadSuccess()) {
            return false;
        }
        setMatchParent();
        if (!n() && !this.f29629S) {
            removeAllViews();
            bringToFront();
            this.f29628R = true;
        }
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
        if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
            return false;
        }
        e();
        setBackgroundColor(0);
        this.f29639u.webviewshow();
        return true;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showEndcard(int i7) {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            if (i7 == 1) {
                this.notifyListener.a(104, "");
            } else if (i7 == 100) {
                if (campaignEx.getPlayable_ads_without_video() == 2) {
                    this.f29618G = true;
                }
                a(this.f29631m);
                setMatchParent();
                j();
            } else if (i7 == 3) {
                removeAllViews();
                setMatchParent();
                l();
                this.f29629S = true;
                bringToFront();
            } else if (i7 == 4) {
                this.notifyListener.a(113, "");
                removeAllViews();
                setMatchParent();
                h();
                this.f29629S = true;
                bringToFront();
            } else if (i7 != 5) {
                removeAllViews();
                setMatchParent();
                this.f29629S = true;
                bringToFront();
                f();
                this.notifyListener.a(117, "");
            } else {
                this.notifyListener.a(106, "");
            }
        }
        this.f29613B = true;
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showMiniCard(int i7, int i9, int i10, int i11, int i12) {
        MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
        if (mBridgeClickMiniCardView != null) {
            mBridgeClickMiniCardView.setMiniCardLocation(i7, i9, i10, i11);
            this.f29633o.setRadius(i12);
            this.f29633o.setCloseVisible(8);
            this.f29633o.setClickable(false);
            removeAllViews();
            setMatchParent();
            this.f29629S = true;
            bringToFront();
            i();
            if (this.f29617F) {
                return;
            }
            this.f29617F = true;
            this.notifyListener.a(109, "");
            this.notifyListener.a(117, "");
        }
    }

    public void showOrderCampView() {
        MBridgeOrderCampView mBridgeOrderCampView = new MBridgeOrderCampView(this.f29585a);
        this.f29640v = mBridgeOrderCampView;
        mBridgeOrderCampView.setCampaignExes(this.f29630T);
        com.mbridge.msdk.video.module.listener.a aVar = this.notifyListener;
        if (aVar != null && (aVar instanceof k)) {
            ((k) aVar).a(this.f29630T);
        }
        this.f29640v.setNotifyListener(new i(this.notifyListener));
        this.f29640v.setRewarded(this.f29620J);
        this.f29640v.setNotchPadding(this.f29621K, this.f29622L, this.f29623M, this.f29624N);
        this.f29640v.setCampOrderViewBuildCallback(new c());
        this.f29640v.createView(this);
    }

    public void showPlayableView() {
        if (this.f29586b == null || this.f29618G) {
            return;
        }
        removeAllViews();
        setMatchParent();
        k();
        this.f29629S = true;
        bringToFront();
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoClickView(int i7) {
        if (this.f29586b != null) {
            if (i7 == -1) {
                if (isLast() || endCardShowing()) {
                    return;
                }
                o();
                return;
            }
            if (i7 == 1) {
                if (this.f29613B) {
                    return;
                }
                MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
                if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getParent() != null) {
                    removeView(this.f29635q);
                }
                MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
                if (mBridgeClickMiniCardView != null && mBridgeClickMiniCardView.getParent() != null) {
                    removeView(this.f29633o);
                }
                MBridgeClickCTAView mBridgeClickCTAView = this.f29632n;
                if (mBridgeClickCTAView == null || mBridgeClickCTAView.getParent() == null) {
                    try {
                        CampaignEx campaignEx = this.f29586b;
                        if (campaignEx != null && campaignEx.getPlayable_ads_without_video() == 1) {
                            this.f29629S = true;
                            addCTAView();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (isLast()) {
                    bringToFront();
                    return;
                }
                return;
            }
            if (i7 != 2) {
                return;
            }
            MBridgeClickCTAView mBridgeClickCTAView2 = this.f29632n;
            if (mBridgeClickCTAView2 != null && mBridgeClickCTAView2.getParent() != null) {
                removeView(this.f29632n);
            }
            MBridgeAlertWebview mBridgeAlertWebview = this.f29639u;
            if (mBridgeAlertWebview == null || mBridgeAlertWebview.getParent() == null) {
                MBridgeClickMiniCardView mBridgeClickMiniCardView2 = this.f29633o;
                if (mBridgeClickMiniCardView2 == null || mBridgeClickMiniCardView2.getParent() == null) {
                    try {
                        CampaignEx campaignEx2 = this.f29586b;
                        if (campaignEx2 != null && campaignEx2.getPlayable_ads_without_video() == 1) {
                            setMatchParent();
                            i();
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                if (!miniCardLoaded()) {
                    o();
                    return;
                }
                MBridgeH5EndCardView mBridgeH5EndCardView2 = this.f29635q;
                if (mBridgeH5EndCardView2 != null && mBridgeH5EndCardView2.getParent() != null) {
                    removeView(this.f29635q);
                }
                this.notifyListener.a(112, "");
                CampaignEx campaignEx3 = this.f29586b;
                if (campaignEx3 != null && !campaignEx3.isHasReportAdTrackPause()) {
                    this.f29586b.setHasReportAdTrackPause(true);
                    com.mbridge.msdk.video.module.report.b.c(this.f29585a, this.f29586b);
                }
                if (this.f29615D) {
                    this.notifyListener.a(115, "");
                } else {
                    this.f29629S = true;
                    bringToFront();
                    webviewshow();
                    onConfigurationChanged(getResources().getConfiguration());
                }
                this.f29614C = true;
            }
        }
    }

    @Override // com.mbridge.msdk.video.signal.f
    public void showVideoEndCover() {
        removeAllViews();
        setMatchParent();
        m();
    }

    @Override // com.mbridge.msdk.video.signal.h
    public void toggleCloseBtn(int i7) {
        MBridgePlayableView mBridgePlayableView = this.f29631m;
        if (mBridgePlayableView != null) {
            mBridgePlayableView.toggleCloseBtn(i7);
        }
        MBridgeH5EndCardView mBridgeH5EndCardView = this.f29635q;
        if (mBridgeH5EndCardView != null) {
            mBridgeH5EndCardView.toggleCloseBtn(i7);
        }
    }

    public void triggerCloseBtn(String str) {
        try {
            e eVar = new e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", this.f29586b);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        if (this.f29586b != null) {
            this.notifyListener.a(122, "");
            this.notifyListener.a(104, "");
        }
    }

    public void webviewshow() {
        try {
            e eVar = new e();
            eVar.a("type", 3);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000133", this.f29586b, eVar);
        } catch (Exception unused) {
        }
        b(this.f29631m, this.f29633o, this.f29635q, this.f29639u);
    }

    private void a(View view) {
        if (view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            } catch (Throwable th) {
                p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view != null) {
            a(view);
            super.addView(view, layoutParams);
        } else {
            p0.b(MBridgeBaseView.TAG, "view is null");
        }
    }

    private void a(com.mbridge.msdk.video.signal.factory.b bVar) {
        if (this.f29631m == null) {
            this.f29631m = new MBridgePlayableView(this.f29585a);
        }
        this.f29631m.setCloseDelayShowTime(this.f29644z);
        this.f29631m.setPlayCloseBtnTm(this.f29612A);
        this.f29631m.setCampaign(this.f29586b);
        this.f29631m.setNotifyListener(new d(this.notifyListener));
        this.f29631m.preLoadData(bVar);
    }

    private void b(int i7) {
        if (i7 != -3) {
            if (i7 != -2) {
                if (this.f29632n == null) {
                    this.f29632n = new MBridgeClickCTAView(this.f29585a);
                }
                this.f29632n.setCampaign(this.f29586b);
                this.f29632n.setUnitId(this.f29641w);
                this.f29632n.setNotifyListener(new i(this.notifyListener));
                this.f29632n.preLoadData(this.f29627Q);
                return;
            }
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || campaignEx.getVideo_end_type() != 2) {
                return;
            }
            if (this.f29633o == null) {
                this.f29633o = new MBridgeClickMiniCardView(this.f29585a);
            }
            this.f29633o.setCampaign(this.f29586b);
            MBridgeClickMiniCardView mBridgeClickMiniCardView = this.f29633o;
            mBridgeClickMiniCardView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.g(mBridgeClickMiniCardView, this.notifyListener));
            this.f29633o.preLoadData(this.f29627Q);
            setMatchParent();
            i();
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.video.signal.factory.b bVar, Integer num) {
        CampaignEx campaignEx;
        com.mbridge.msdk.video.module.listener.a aVar;
        CampaignEx campaignEx2;
        this.f29627Q = bVar;
        CampaignEx campaignEx3 = this.f29586b;
        if (campaignEx3 != null) {
            if (num == null) {
                num = Integer.valueOf(campaignEx3.getVideo_end_type());
            }
            if (!isLast()) {
                o();
            }
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue == 3) {
                    if (this.f29636r == null) {
                        this.f29636r = new MBridgeVastEndCardView(this.f29585a);
                    }
                    this.f29636r.setCampaign(this.f29586b);
                    this.f29636r.setNotifyListener(new l(this.notifyListener));
                    this.f29636r.preLoadData(bVar);
                    return;
                }
                if (iIntValue == 4) {
                    if (this.f29637s == null) {
                        this.f29637s = new MBridgeLandingPageView(this.f29585a);
                    }
                    this.f29637s.setCampaign(this.f29586b);
                    this.f29637s.setNotifyListener(new i(this.notifyListener));
                    return;
                }
                if (iIntValue != 5) {
                    if (this.f29643y == 2) {
                        boolean zIsDynamicView = this.f29586b.isDynamicView();
                        boolean zL = u0.l(this.f29586b.getendcard_url());
                        if ((zIsDynamicView && !zL && (campaignEx2 = this.f29586b) != null && !campaignEx2.isMraid()) || (campaignEx = this.f29586b) == null || campaignEx.getAdSpaceT() == 2) {
                            return;
                        }
                        if (this.f29635q == null) {
                            this.f29635q = new MBridgeH5EndCardView(this.f29585a);
                            try {
                                e eVar = new e();
                                eVar.a("type", 3);
                                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000154", this.f29586b, eVar);
                            } catch (Throwable th) {
                                p0.b(MBridgeBaseView.TAG, th.getMessage());
                            }
                        }
                        if (this.f29586b.getDynamicTempCode() == 5 && (aVar = this.notifyListener) != null && (aVar instanceof k)) {
                            ((k) aVar).a(this.f29586b);
                        }
                        this.f29635q.setCampaign(this.f29586b);
                        this.f29635q.setCloseDelayShowTime(this.f29644z);
                        this.f29635q.setNotifyListener(new i(this.notifyListener));
                        this.f29635q.setUnitId(this.f29641w);
                        this.f29635q.setNotchValue(this.f29626P, this.f29621K, this.f29622L, this.f29623M, this.f29624N);
                        this.f29635q.preLoadData(bVar);
                        if (this.f29615D) {
                            return;
                        }
                        addView(this.f29635q);
                        return;
                    }
                    CampaignEx campaignEx4 = this.f29586b;
                    int iB = (campaignEx4 == null || campaignEx4.getRewardTemplateMode() == null) ? 0 : this.f29586b.getRewardTemplateMode().b();
                    if (this.f29634p == null) {
                        CampaignEx campaignEx5 = this.f29586b;
                        if (campaignEx5 != null && campaignEx5.isDynamicView()) {
                            p();
                        } else {
                            Context context = this.f29585a;
                            CampaignEx campaignEx6 = this.f29586b;
                            boolean z3 = campaignEx6 != null && campaignEx6.getAdSpaceT() == 2;
                            CampaignEx campaignEx7 = this.f29586b;
                            MBridgeNativeEndCardView mBridgeNativeEndCardView = new MBridgeNativeEndCardView(context, null, false, -1, z3, iB, campaignEx7 != null ? campaignEx7.getMof_tplid() : 0);
                            this.f29634p = mBridgeNativeEndCardView;
                            mBridgeNativeEndCardView.setCampaign(this.f29586b);
                        }
                    }
                    this.f29634p.setLayout();
                    if (this.f29586b.isDynamicView()) {
                        if (com.mbridge.msdk.video.dynview.moffer.a.a().b(this.f29586b.getRequestId() + "_" + this.f29586b.getId())) {
                            try {
                                com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f29634p, this.f29586b.getRequestId() + "_" + this.f29586b.getId(), new i(this.notifyListener));
                            } catch (Exception e2) {
                                p0.b(MBridgeBaseView.TAG, e2.getMessage());
                            }
                        } else {
                            try {
                                String strA = b1.a(this.f29586b.getendcard_url(), "mof");
                                if (!TextUtils.isEmpty(strA) && Integer.parseInt(strA) == 1) {
                                    com.mbridge.msdk.video.dynview.moffer.a.a().a(this.f29586b, this.f29634p, new i(this.notifyListener), 2);
                                }
                            } catch (Exception e10) {
                                p0.b(MBridgeBaseView.TAG, e10.getMessage());
                            }
                        }
                    }
                    this.f29634p.setUnitId(this.f29641w);
                    this.f29634p.setCloseBtnDelay(this.f29644z);
                    this.f29634p.setNotifyListener(new i(this.notifyListener));
                    this.f29634p.preLoadData(bVar);
                    this.f29634p.setNotchPadding(this.f29621K, this.f29622L, this.f29623M, this.f29624N);
                }
            }
        }
    }

    public MBridgeContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29643y = 1;
        this.f29644z = 1;
        this.f29612A = 1;
        this.f29613B = false;
        this.f29614C = false;
        this.f29615D = false;
        this.f29616E = true;
        this.f29617F = false;
        this.f29618G = false;
        this.f29619I = false;
        this.f29620J = false;
        this.f29628R = false;
        this.f29629S = false;
        this.f29630T = new ArrayList();
    }

    private void b(MBridgeH5EndCardView... mBridgeH5EndCardViewArr) {
        for (MBridgeH5EndCardView mBridgeH5EndCardView : mBridgeH5EndCardViewArr) {
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0 && mBridgeH5EndCardView.getParent() != null && !isLast()) {
                mBridgeH5EndCardView.webviewshow();
            }
        }
    }

    private void a(com.mbridge.msdk.video.module.listener.a aVar, MBridgeBaseView... mBridgeBaseViewArr) {
        for (MBridgeBaseView mBridgeBaseView : mBridgeBaseViewArr) {
            if (mBridgeBaseView != null) {
                if (mBridgeBaseView instanceof MBridgeClickMiniCardView) {
                    mBridgeBaseView.setNotifyListener(new com.mbridge.msdk.video.module.listener.impl.g(this.f29633o, aVar));
                } else {
                    mBridgeBaseView.setNotifyListener(new i(aVar));
                }
            }
        }
    }

    private void a(Configuration configuration, MBridgeBaseView... mBridgeBaseViewArr) {
        for (MBridgeBaseView mBridgeBaseView : mBridgeBaseViewArr) {
            if (mBridgeBaseView != null && (mBridgeBaseView instanceof MBridgeClickMiniCardView)) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            } else if (mBridgeBaseView != null && mBridgeBaseView.getVisibility() == 0 && mBridgeBaseView.getParent() != null && !isLast()) {
                mBridgeBaseView.onSelfConfigurationChanged(configuration);
            }
        }
    }

    private void a(MBridgeH5EndCardView... mBridgeH5EndCardViewArr) {
        for (MBridgeH5EndCardView mBridgeH5EndCardView : mBridgeH5EndCardViewArr) {
            if (mBridgeH5EndCardView != null && mBridgeH5EndCardView.getVisibility() == 0) {
                mBridgeH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }
}
