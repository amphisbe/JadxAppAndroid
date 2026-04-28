package com.mbridge.msdk.video.module;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.shake.MBShakeView;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeNativeEndCardView extends MBridgeNativeEndCardViewDiff {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private LinearLayout f29697A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Runnable f29698B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Runnable f29699C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private RelativeLayout f29700D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private com.mbridge.msdk.video.signal.factory.b f29701E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f29702F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f29703G;
    private boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f29704I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f29705J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AlphaAnimation f29706K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f29707L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f29708M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int f29709N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f29710O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Bitmap f29711P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private View f29712Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private FeedBackButton f29713R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private String f29714S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private CampaignUnit f29715T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private MBShakeView f29716U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private com.mbridge.msdk.shake.b f29717V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private MBridgeBaitClickView f29718W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f29719a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f29720b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private String f29721c0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ViewGroup f29722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ViewGroup f29723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f29724o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f29725p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f29726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f29727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f29728s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f29729t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f29730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f29731v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f29732w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f29733x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f29734y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private LinearLayout f29735z;

    public class a extends com.mbridge.msdk.widget.a {
        public a() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (MBridgeNativeEndCardView.this.ctaView != null) {
                if (!com.mbridge.msdk.util.b.a()) {
                    MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
                    MBridgeNativeEndCardView.this.c(0);
                } else if (MBridgeNativeEndCardView.this.checkProgressBarIntercepted()) {
                    MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
                    MBridgeNativeEndCardView.this.c(0);
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBridgeNativeEndCardView.this.f29700D != null) {
                CampaignEx campaignEx = MBridgeNativeEndCardView.this.f29586b;
                if (campaignEx != null && !campaignEx.isDynamicView() && MBridgeNativeEndCardView.this.f29586b.getAdSpaceT() != 2) {
                    MBridgeNativeEndCardView.this.f29700D.setPadding(MBridgeNativeEndCardView.this.f29707L, MBridgeNativeEndCardView.this.f29709N, MBridgeNativeEndCardView.this.f29708M, MBridgeNativeEndCardView.this.f29710O);
                    MBridgeNativeEndCardView.this.f29700D.startAnimation(MBridgeNativeEndCardView.this.f29706K);
                }
                MBridgeNativeEndCardView.this.f29700D.setVisibility(0);
            }
            if (MBridgeNativeEndCardView.this.f29712Q != null && MBridgeNativeEndCardView.this.f29712Q.getVisibility() != 0 && MBridgeNativeEndCardView.this.f29703G) {
                MBridgeNativeEndCardView.this.f29712Q.setVisibility(0);
            }
            MBridgeNativeEndCardView.this.f();
        }
    }

    public class c implements com.mbridge.msdk.foundation.feedback.a {
        public c() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            MBridgeNativeEndCardView.this.f29704I = true;
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            MBridgeNativeEndCardView.this.f29704I = false;
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            MBridgeNativeEndCardView.this.f29704I = false;
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(5);
            MBridgeNativeEndCardView.this.c(0);
        }
    }

    public class e extends com.mbridge.msdk.shake.b {
        public e(int i7, int i9) {
            super(i7, i9);
        }

        @Override // com.mbridge.msdk.shake.b
        public void a() {
            if ((com.mbridge.msdk.util.b.a() && MBridgeNativeEndCardView.this.checkChinaShakeState()) || MBridgeNativeEndCardView.this.f29704I || !MBridgeNativeEndCardView.this.H) {
                return;
            }
            MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
            mBridgeNativeEndCardView.f29590f = 0.0f;
            mBridgeNativeEndCardView.f29591g = 0.0f;
            mBridgeNativeEndCardView.f29586b.setTriggerClickSource(5);
            MBridgeNativeEndCardView.this.c(4);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
            MBridgeNativeEndCardView.this.c(0);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
            MBridgeNativeEndCardView.this.f29586b.setClickType(1);
            MBridgeNativeEndCardView.this.c(2);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
            MBridgeNativeEndCardView.this.f29586b.setClickType(1);
            MBridgeNativeEndCardView.this.c(2);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeNativeEndCardView.this.f29703G = true;
            if (MBridgeNativeEndCardView.this.f29712Q != null) {
                MBridgeNativeEndCardView.this.f29712Q.setVisibility(0);
            }
        }
    }

    public class k implements com.mbridge.msdk.foundation.same.image.c {
        public k() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            try {
                if (MBridgeNativeEndCardView.this.f29726q != null) {
                    MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                    if (mBridgeNativeEndCardView.f29592h) {
                        mBridgeNativeEndCardView.f29726q.setBackground(null);
                    }
                    MBridgeNativeEndCardView.this.f29726q.setImageBitmap(bitmap);
                }
                MBridgeNativeEndCardView.this.setBannerBackGroundBlurBimap(bitmap);
            } catch (Throwable unused) {
                if (MBridgeNativeEndCardView.this.f29725p != null) {
                    MBridgeNativeEndCardView.this.f29725p.setVisibility(4);
                }
            }
        }
    }

    public class l implements com.mbridge.msdk.foundation.feedback.a {
        public l() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            MBridgeNativeEndCardView.this.f29704I = true;
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            MBridgeNativeEndCardView.this.f29704I = false;
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            MBridgeNativeEndCardView.this.f29704I = false;
        }
    }

    public class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f29748a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                if (mBridgeNativeEndCardView.f29592h) {
                    mBridgeNativeEndCardView.f29725p.setBackground(null);
                }
                p0.b("async", "执行异步加载图");
                MBridgeNativeEndCardView.this.f29725p.setImageBitmap(MBridgeNativeEndCardView.this.f29711P);
            }
        }

        public m(Bitmap bitmap) {
            this.f29748a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
            mBridgeNativeEndCardView.f29711P = mBridgeNativeEndCardView.blurBitmap(this.f29748a);
            if (MBridgeNativeEndCardView.this.f29711P == null || MBridgeNativeEndCardView.this.f29711P.isRecycled() || MBridgeNativeEndCardView.this.f29725p == null) {
                return;
            }
            MBridgeNativeEndCardView.this.f29725p.post(new a());
        }
    }

    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeNativeEndCardView.this.f29702F) {
                MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
                MBridgeNativeEndCardView.this.c(1);
            }
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeNativeEndCardView.this.f29592h) {
                try {
                    com.mbridge.msdk.video.dynview.moffer.a.a().b();
                } catch (Exception e2) {
                    p0.b(MBridgeBaseView.TAG, e2.getMessage());
                }
                try {
                    CampaignEx campaignEx = MBridgeNativeEndCardView.this.f29586b;
                    if (campaignEx != null) {
                        String strA = b1.a(campaignEx.getendcard_url(), "ecid");
                        String strA2 = b1.a(MBridgeNativeEndCardView.this.f29586b.getendcard_url(), "mof");
                        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                        eVar.a("type", "choseFromTwoClose");
                        eVar.a("endcard_id", strA);
                        eVar.a("mof", strA2);
                        com.mbridge.msdk.video.module.report.a.a("2000103", MBridgeNativeEndCardView.this.f29586b, eVar);
                    }
                } catch (Exception e10) {
                    if (MBridgeConstans.DEBUG) {
                        e10.printStackTrace();
                    }
                }
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar2.a("type", 2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar2);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000134", MBridgeNativeEndCardView.this.f29586b);
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
            MBridgeNativeEndCardView.this.notifyListener.a(104, "");
        }
    }

    public class p extends com.mbridge.msdk.widget.a {
        public p() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(1);
            MBridgeNativeEndCardView.this.c(0);
        }
    }

    public class q extends com.mbridge.msdk.widget.a {
        public q() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (MBridgeNativeEndCardView.this.ctaView != null) {
                if (!com.mbridge.msdk.util.b.a()) {
                    MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
                    MBridgeNativeEndCardView.this.c(0);
                } else if (MBridgeNativeEndCardView.this.checkProgressBarIntercepted()) {
                    MBridgeNativeEndCardView.this.f29586b.setTriggerClickSource(2);
                    MBridgeNativeEndCardView.this.c(0);
                }
            }
        }
    }

    public MBridgeNativeEndCardView(Context context) {
        super(context);
        this.f29702F = false;
        this.f29703G = false;
        this.H = false;
        this.f29704I = false;
        this.f29705J = 0;
        this.f29719a0 = false;
        this.f29720b0 = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBannerBackGroundBlurBimap(Bitmap bitmap) {
        try {
            com.mbridge.msdk.foundation.same.threadpool.a.a().execute(new m(bitmap));
        } catch (Exception e2) {
            p0.a(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @TargetApi(17)
    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_4444);
            RenderScript renderScriptCreate = RenderScript.create(this.f29585a.getApplicationContext());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(25.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean canBackPress() {
        View view = this.f29712Q;
        return view != null && view.getVisibility() == 0;
    }

    public void clearMoreOfferBitmap() {
        CampaignUnit campaignUnit;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView() || (campaignUnit = this.f29715T) == null || campaignUnit.getAds() == null || this.f29715T.getAds().size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx2 : this.f29715T.getAds()) {
            if (!TextUtils.isEmpty(campaignEx2.getIconUrl())) {
                com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx2.getIconUrl());
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
    }

    public boolean isDyXmlSuccess() {
        return this.f29719a0;
    }

    public void notifyShowListener() {
        this.notifyListener.a(110, "");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f29698B == null) {
            this.f29698B = new i();
        }
        Runnable runnable = this.f29698B;
        if (runnable != null) {
            postDelayed(runnable, this.f29705J * 1000);
            if (!this.H) {
                this.H = true;
            }
            m();
        }
        e();
        g();
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f29698B;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f29699C;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        if (this.f29717V != null) {
            com.mbridge.msdk.shake.a.a().b(this.f29717V);
            this.f29717V = null;
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            RelativeLayout relativeLayout = this.f29700D;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            int i7 = configuration.orientation;
            this.f29588d = i7;
            if (i7 == 2) {
                removeView(this.f29722m);
                b(this.f29723n);
            } else {
                removeView(this.f29723n);
                b(this.f29722m);
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeNativeEndCardViewDiff
    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.f29701E = bVar;
        try {
            if (this.f29586b == null || !this.f29589e) {
                return;
            }
            h();
        } catch (Throwable th) {
            p0.a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    public void release() {
        try {
            removeAllViews();
            AlphaAnimation alphaAnimation = this.f29706K;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            this.f29698B = null;
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void setCloseBtnDelay(int i7) {
        this.f29705J = i7;
    }

    public void setLayout() {
        if (this.f29592h) {
            i();
        } else {
            j();
        }
    }

    public void setMoreOfferCampaignUnit(CampaignUnit campaignUnit) {
        MBShakeView mBShakeView;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isDynamicView()) {
            return;
        }
        this.f29715T = campaignUnit;
        if (campaignUnit == null || campaignUnit.getAds() == null || this.f29715T.getAds().size() <= 5 || (mBShakeView = this.f29716U) == null) {
            return;
        }
        mBShakeView.setPadding(0, 0, 0, u0.a(getContext(), 5.0f));
    }

    public void setNotchPadding(int i7, int i9, int i10, int i11) {
        p0.b(MBridgeBaseView.TAG, "NOTCH NativeEndCard ".concat(String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11))));
        this.f29707L = i7;
        this.f29708M = i9;
        this.f29709N = i10;
        this.f29710O = i11;
        o();
    }

    public void setOnPause() {
        this.H = false;
    }

    public void setOnResume() {
        this.H = true;
    }

    public void setUnitId(String str) {
        this.f29714S = str;
    }

    private void e() {
        int i7;
        MBridgeBaitClickView mBridgeBaitClickView;
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || !campaignEx.isDynamicView()) {
                return;
            }
            String endScreenUrl = this.f29586b.getendcard_url();
            if (TextUtils.isEmpty(endScreenUrl)) {
                endScreenUrl = this.f29586b.getEndScreenUrl();
            }
            String strA = b1.a(endScreenUrl, "bait_click");
            try {
                i7 = Integer.parseInt(strA);
            } catch (Throwable th) {
                p0.b(MBridgeBaseView.TAG, th.getMessage());
                i7 = 1;
            }
            if (TextUtils.isEmpty(strA) || i7 == 0 || (mBridgeBaitClickView = this.f29718W) == null) {
                return;
            }
            mBridgeBaitClickView.setVisibility(0);
            this.f29718W.init(1342177280, i7);
            if (this.f29586b.getEcTemplateId() == 1302) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(1342177280);
                gradientDrawable.setStroke(0, -65536);
                gradientDrawable.setCornerRadius(25.0f);
                this.f29718W.setBackground(gradientDrawable);
            }
            this.f29718W.startAnimation();
            a1.a(this.f29718W, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
            this.f29718W.setOnClickListener(new f());
        } catch (Throwable th2) {
            p0.b(MBridgeBaseView.TAG, th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f29714S);
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29714S, "_2"), this.f29586b);
        }
        if (!com.mbridge.msdk.foundation.feedback.b.b().a()) {
            FeedBackButton feedBackButton = this.f29713R;
            if (feedBackButton != null) {
                feedBackButton.setVisibility(8);
                return;
            }
            return;
        }
        com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29714S, "_2"), new c());
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f29714S + "_1");
        if (this.f29713R != null) {
            com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), this.f29714S, "_2"), this.f29713R);
        }
    }

    private void g() {
        int i7;
        int i9;
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || !campaignEx.isDynamicView()) {
                return;
            }
            String endScreenUrl = this.f29586b.getendcard_url();
            if (TextUtils.isEmpty(endScreenUrl)) {
                endScreenUrl = this.f29586b.getEndScreenUrl();
            }
            String strA = b1.a(endScreenUrl, "shake_show");
            String strA2 = b1.a(endScreenUrl, "shake_strength");
            String strA3 = b1.a(endScreenUrl, "shake_time");
            if (!TextUtils.isEmpty(strA) && strA.equals("1") && this.f29716U == null) {
                MBridgeBaitClickView mBridgeBaitClickView = this.f29718W;
                if (mBridgeBaitClickView != null) {
                    mBridgeBaitClickView.setVisibility(8);
                }
                MBShakeView mBShakeView = new MBShakeView(getContext());
                this.f29716U = mBShakeView;
                mBShakeView.initView(this.f29586b.getAdCall(), true);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                if (isLandscape()) {
                    layoutParams.addRule(13);
                } else {
                    layoutParams.addRule(2, filterFindViewId(this.f29719a0, "mbridge_iv_logo"));
                    layoutParams.addRule(14);
                    this.f29716U.setPadding(0, 0, 0, u0.a(getContext(), 20.0f));
                }
                this.f29716U.setLayoutParams(layoutParams);
                RelativeLayout relativeLayout = this.f29724o;
                if (relativeLayout != null && relativeLayout.isShown()) {
                    this.f29724o.addView(this.f29716U);
                    TextView textView = this.ctaView;
                    if (textView != null) {
                        textView.setVisibility(4);
                    }
                    a1.a(this.f29716U, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
                    this.f29716U.setOnClickListener(new d());
                    int i10 = 10;
                    if (!TextUtils.isEmpty(strA2) && (i9 = Integer.parseInt(strA2)) > 0) {
                        i10 = i9;
                    }
                    int i11 = 5000;
                    if (!TextUtils.isEmpty(strA3) && (i7 = Integer.parseInt(strA3)) > 0) {
                        i11 = i7 * 1000;
                    }
                    this.f29717V = new e(i10, i11);
                    com.mbridge.msdk.shake.a.a().a(this.f29717V);
                }
            }
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void h() {
        com.mbridge.msdk.foundation.same.image.b.a(this.f29585a.getApplicationContext()).a(this.f29586b.getImageUrl(), new k());
        com.mbridge.msdk.foundation.same.image.b.a(this.f29585a.getApplicationContext()).a(this.f29586b.getIconUrl(), new com.mbridge.msdk.video.module.listener.impl.j(this.f29727r, N.a(8.0f)));
        this.f29732w.setText(this.f29586b.getAppName());
        TextView textView = this.ctaView;
        if (textView != null) {
            textView.setText(this.f29586b.getAdCall());
        }
        TextView textView2 = this.f29733x;
        if (textView2 != null) {
            textView2.setText(this.f29586b.getAppDesc());
        }
        TextView textView3 = this.f29734y;
        if (textView3 != null) {
            textView3.setText(this.f29586b.getNumberRating() + ")");
        }
        this.f29735z.removeAllViews();
        double rating = this.f29586b.getRating();
        if (rating <= 0.0d) {
            rating = 5.0d;
        }
        LinearLayout linearLayout = this.f29735z;
        if (linearLayout instanceof StarLevelView) {
            ((StarLevelView) linearLayout).initScore(rating);
        }
        LinearLayout linearLayout2 = this.f29735z;
        if (linearLayout2 instanceof MBridgeLevelLayoutView) {
            ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, this.f29586b.getNumberRating());
        }
        LinearLayout linearLayout3 = this.f29735z;
        if (linearLayout3 instanceof MBStarLevelLayoutView) {
            ((MBStarLevelLayoutView) linearLayout3).setRating((int) rating);
        }
        LinearLayout linearLayout4 = this.f29697A;
        if (linearLayout4 != null && (linearLayout4 instanceof MBHeatLevelLayoutView)) {
            ((MBHeatLevelLayoutView) linearLayout4).setHeatCount(this.f29586b.getNumberRating());
        }
        if (!TextUtils.isEmpty(this.f29586b.getendcard_url()) && this.f29586b.getendcard_url().contains("alecfc=1")) {
            this.f29702F = true;
        }
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.f29728s.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
            this.f29721c0 = "AD";
        } else {
            this.f29728s.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
            this.f29721c0 = "广告";
        }
        if (this.f29720b0 == 0) {
            ImageView imageView = this.f29728s;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            ImageView imageView2 = this.f29730u;
            if (imageView2 != null) {
                imageView2.setVisibility(4);
            }
            TextView textView4 = this.f29729t;
            if (textView4 != null) {
                textView4.setVisibility(0);
                this.f29729t.setText(this.f29721c0);
            }
        }
        u0.a(2, this.f29731v, this.f29586b, this.f29585a, true, new l());
        if (this.f29703G) {
            return;
        }
        this.f29712Q.setVisibility(8);
    }

    private void i() throws Throwable {
        com.mbridge.msdk.video.dynview.c cVarA = new com.mbridge.msdk.video.dynview.wrapper.c().a(getContext(), this.f29586b, this.f29593i, com.mbridge.msdk.util.b.a() ? "cn_" : "en_");
        this.f29720b0 = cVarA.o();
        com.mbridge.msdk.video.dynview.b.a().a(cVarA, new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        int iK = k();
        if (h0.a(iK)) {
            this.f29589e = b(iK);
            l();
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null) {
                campaignEx.setECTemplateRenderSucc(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[PHI: r3
  0x001d: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:20:0x002b, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int k() {
        /*
            r6 = this;
            int r0 = r6.k
            java.lang.String r1 = "mbridge_reward_endcard_native_land"
            java.lang.String r2 = "mbridge_reward_endcard_native_half_landscape"
            java.lang.String r3 = "mbridge_reward_endcard_native_hor"
            java.lang.String r4 = "mbridge_reward_endcard_native_half_portrait"
            if (r0 != 0) goto L1f
            boolean r0 = r6.j
            if (r0 == 0) goto L11
            r3 = r4
        L11:
            boolean r0 = r6.isLandscape()
            if (r0 == 0) goto L1d
            boolean r0 = r6.j
            if (r0 == 0) goto L32
        L1b:
            r1 = r2
            goto L32
        L1d:
            r1 = r3
            goto L32
        L1f:
            r5 = 1
            if (r0 != r5) goto L28
            boolean r5 = r6.j
            if (r5 == 0) goto L2a
            r3 = r4
            goto L2a
        L28:
            java.lang.String r3 = ""
        L2a:
            r4 = 2
            if (r0 != r4) goto L1d
            boolean r0 = r6.j
            if (r0 == 0) goto L32
            goto L1b
        L32:
            int r0 = r6.findLayout(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeNativeEndCardView.k():int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        d();
        if (!this.f29589e) {
            this.notifyListener.a(104, "");
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
        this.f29706K = alphaAnimation;
        alphaAnimation.setDuration(200L);
    }

    private void m() {
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || !campaignEx.isDynamicView()) {
                return;
            }
            String endScreenUrl = this.f29586b.getendcard_url();
            if (TextUtils.isEmpty(endScreenUrl)) {
                endScreenUrl = this.f29586b.getEndScreenUrl();
            }
            String strA = b1.a(endScreenUrl, "alac");
            if (TextUtils.isEmpty(strA) || !strA.equals("1") || this.f29586b.getAutoShowStoreMiniCard() == 1) {
                return;
            }
            postDelayed(new g(), 1000L);
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void n() {
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx == null || campaignEx.getAutoShowStoreMiniCard() == 0 || TextUtils.isEmpty(this.f29586b.getDeepLinkURL())) {
                return;
            }
            long showStoreMiniCardDelayTime = this.f29586b.getShowStoreMiniCardDelayTime();
            if (showStoreMiniCardDelayTime == 0) {
                showStoreMiniCardDelayTime = 1;
            }
            if (this.f29699C == null) {
                this.f29699C = new h();
            }
            postDelayed(this.f29699C, showStoreMiniCardDelayTime * 1000);
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    private void o() {
        RelativeLayout relativeLayout;
        if (!this.f29589e || (relativeLayout = this.f29700D) == null) {
            return;
        }
        relativeLayout.postDelayed(new b(), 200L);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void d() {
        if (this.f29589e) {
            a1.a(this.f29724o, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
            this.f29724o.setOnClickListener(new n());
            this.f29712Q.setOnClickListener(new o());
            TextView textView = this.ctaView;
            if (textView != null) {
                a1.a(textView, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
                this.ctaView.setOnClickListener(new p());
            }
            a1.a(this.f29727r, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
            this.f29727r.setOnClickListener(new q());
            a1.a(this.f29726q, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
            this.f29726q.setOnClickListener(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i7) {
        JSONObject jSONObject;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null && campaignEx.isDynamicView()) {
            try {
                CampaignEx.c rewardTemplateMode = this.f29586b.getRewardTemplateMode();
                String str = "";
                if (rewardTemplateMode != null) {
                    str = rewardTemplateMode.f() + "";
                }
                com.mbridge.msdk.foundation.same.report.j.a(com.mbridge.msdk.foundation.controller.c.m().d(), "end_card_click", this.f29586b.getCampaignUnitId(), this.f29586b.isBidCampaign(), this.f29586b.getRequestId(), this.f29586b.getRequestIdNotice(), this.f29586b.getId(), str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        try {
            jSONObject = new JSONObject();
        } catch (JSONException e10) {
            e = e10;
            jSONObject = null;
        }
        try {
            jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(i7));
            if (this.f29586b.getDynamicTempCode() == 5) {
                jSONObject.put("camp_position", 0);
            }
        } catch (JSONException e11) {
            e = e11;
            e.printStackTrace();
        }
        this.f29586b.setClickTempSource(2);
        this.notifyListener.a(105, jSONObject);
    }

    private void b(View view) {
        if (view == null) {
            setLayout();
            preLoadData(this.f29701E);
        } else {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            addView(view);
            a(view);
            d();
        }
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(View view) {
        try {
            this.f29724o = (RelativeLayout) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_native_ec_layout"));
            this.f29726q = (ImageView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_adbanner"));
            this.f29727r = (ImageView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_icon"));
            this.f29728s = (ImageView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_flag"));
            this.f29729t = (TextView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_tv_flag"));
            this.f29730u = (ImageView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_logo"));
            this.f29731v = (ImageView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_link"));
            this.f29732w = (TextView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_tv_apptitle"));
            this.f29735z = (LinearLayout) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_sv_starlevel"));
            this.f29697A = (LinearLayout) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_sv_heat_count_level"));
            this.f29712Q = view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_close"));
            this.ctaView = (TextView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_tv_cta"));
            this.f29713R = (FeedBackButton) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_native_endcard_feed_btn"));
            this.f29700D = (RelativeLayout) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_native_ec_controller"));
            this.f29725p = (ImageView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_iv_adbanner_bg"));
            this.f29718W = (MBridgeBaitClickView) findViewById(filterFindViewId(this.f29719a0, "mbridge_animation_click_view"));
            this.f29733x = (TextView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_tv_appdesc"));
            if (this.f29592h) {
                ImageView imageView = this.f29726q;
                if (imageView != null && (imageView instanceof RoundImageView)) {
                    ((RoundImageView) imageView).setBorderRadius(10);
                }
                ImageView imageView2 = this.f29727r;
                if (imageView2 != null && (imageView2 instanceof RoundImageView)) {
                    ((RoundImageView) imageView2).setBorderRadius(10);
                }
                return isNotNULL(this.f29726q, this.f29727r, this.f29732w, this.f29735z, this.f29712Q, this.ctaView);
            }
            TextView textView = (TextView) view.findViewById(filterFindViewId(this.f29719a0, "mbridge_tv_number"));
            this.f29734y = textView;
            return isNotNULL(this.f29726q, this.f29727r, this.f29732w, this.f29733x, textView, this.f29735z, this.f29712Q, this.ctaView);
        } catch (Throwable th) {
            p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29702F = false;
        this.f29703G = false;
        this.H = false;
        this.f29704I = false;
        this.f29705J = 0;
        this.f29719a0 = false;
        this.f29720b0 = 1;
    }

    public class j implements com.mbridge.msdk.video.dynview.listener.h {
        public j() {
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.a aVar) {
            if (aVar != null) {
                MBridgeNativeEndCardView.this.addView(aVar.b());
                MBridgeNativeEndCardView.this.f29719a0 = aVar.c();
                if (MBridgeNativeEndCardView.this.ctaViewCanGet(aVar.b(), MBridgeNativeEndCardView.this.f29719a0)) {
                    MBridgeNativeEndCardView mBridgeNativeEndCardView = MBridgeNativeEndCardView.this;
                    mBridgeNativeEndCardView.f29589e = mBridgeNativeEndCardView.a(aVar.b());
                    MBridgeNativeEndCardView.this.l();
                } else {
                    MBridgeNativeEndCardView.this.f29719a0 = false;
                    MBridgeNativeEndCardView mBridgeNativeEndCardView2 = MBridgeNativeEndCardView.this;
                    mBridgeNativeEndCardView2.f29592h = false;
                    mBridgeNativeEndCardView2.j();
                }
                MBridgeNativeEndCardView mBridgeNativeEndCardView3 = MBridgeNativeEndCardView.this;
                CampaignEx campaignEx = mBridgeNativeEndCardView3.f29586b;
                if (campaignEx != null) {
                    campaignEx.setECTemplateRenderSucc(mBridgeNativeEndCardView3.f29719a0);
                }
            }
        }

        @Override // com.mbridge.msdk.video.dynview.listener.h
        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            p0.b(MBridgeBaseView.TAG, "errorMsg:" + aVar.b());
        }
    }

    private boolean b(int i7) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.f29587c.inflate(i7, (ViewGroup) null);
            this.f29723n = viewGroup;
            addView(viewGroup);
            return a(this.f29723n);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f29587c.inflate(i7, (ViewGroup) null);
        this.f29722m = viewGroup2;
        addView(viewGroup2);
        return a(this.f29722m);
    }

    public MBridgeNativeEndCardView(Context context, AttributeSet attributeSet, boolean z3, int i7, boolean z7, int i9, int i10) {
        super(context, attributeSet, z3, i7, z7, i9, i10);
        this.f29702F = false;
        this.f29703G = false;
        this.H = false;
        this.f29704I = false;
        this.f29705J = 0;
        this.f29719a0 = false;
        this.f29720b0 = 1;
    }
}
