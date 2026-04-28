package com.mbridge.msdk.splash.manager;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.mbridge.msdk.click.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.splash.view.MBSplashView;
import com.mbridge.msdk.splash.view.MBSplashWebview;
import com.mbridge.msdk.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import v7.AbstractC4530b;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CampaignEx f27692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected MBSplashView f27693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected com.mbridge.msdk.splash.middle.d f27694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f27695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f27697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f27698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f27699i;
    private String j;
    protected MBridgeIds k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f27705q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f27706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Context f27707s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f27709u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f27710v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AbstractC4530b f27711w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f27691a = "SplashShowManager";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected int f27700l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected String f27701m = "点击跳过|";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f27702n = "点击跳过|";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f27703o = "秒";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected String f27704p = "秒后自动关闭";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f27708t = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f27712x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Handler f27713y = new HandlerC0270b(Looper.getMainLooper());

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f27714z = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected j f27690A = new e();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f27696f) {
                b.this.b(1);
                b.this.d(-1);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.splash.manager.b$b, reason: collision with other inner class name */
    public class HandlerC0270b extends Handler {
        public HandlerC0270b(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(@androidx.annotation.NonNull android.os.Message r9) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.manager.b.HandlerC0270b.handleMessage(android.os.Message):void");
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.k();
        }
    }

    public class e implements j {
        public e() {
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            t0.a(campaign, b.this.f27693c);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            t0.a(campaign, b.this.f27693c);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            t0.b(campaign, b.this.f27693c);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f27720a;

        public f(int i7) {
            this.f27720a = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f27720a);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f27722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27723b;

        public g(Context context, CampaignEx campaignEx) {
            this.f27722a = context;
            this.f27723b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(this.f27722a)).b(this.f27723b.getId());
            } catch (Exception unused) {
                p0.b("SplashShowManager", "campain can't insert db");
            }
        }
    }

    public class h implements com.mbridge.msdk.foundation.feedback.a {
        public h() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            b.this.f();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            b.this.g();
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            b.this.g();
        }
    }

    public class i implements com.mbridge.msdk.splash.middle.a {
        private i() {
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(CampaignEx campaignEx) {
            b.this.b(campaignEx, false, "");
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void close() {
            b.this.b(1);
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void toggleCloseBtn(int i7) {
            MBSplashView mBSplashView = b.this.f27693c;
            if (mBSplashView != null) {
                mBSplashView.changeCloseBtnState(i7);
            }
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void triggerCloseBtn(Object obj, String str) {
            b.this.b(1);
        }

        public /* synthetic */ i(b bVar, a aVar) {
            this();
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(int i7) {
            p0.b("SplashShowManager", "resetCountdown" + i7);
            b bVar = b.this;
            bVar.f27700l = i7;
            bVar.f27713y.removeMessages(1);
            b.this.f27713y.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(boolean z3) {
            if (z3) {
                b.this.f27713y.removeMessages(1);
            }
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(boolean z3, String str) {
            try {
                if (b.this.f27694d != null) {
                    if (TextUtils.isEmpty(str)) {
                        b bVar = b.this;
                        bVar.f27694d.a(bVar.k);
                    } else {
                        CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(b.this.f27692b));
                        campaignWithBackData.setClickTempSource(2);
                        campaignWithBackData.setClickType(2);
                        campaignWithBackData.setTriggerClickSource(2);
                        campaignWithBackData.setClickURL(str);
                        b.this.b(campaignWithBackData, true, str);
                    }
                }
            } catch (Exception e2) {
                p0.b("SplashShowManager", e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.splash.middle.a
        public void a(int i7, int i9) {
            if (i7 == 1) {
                b.this.f27713y.removeMessages(1);
            }
            if (i7 == 2) {
                b bVar = b.this;
                bVar.f27700l = i9;
                bVar.f27713y.removeMessages(1);
                b.this.f27713y.sendEmptyMessageDelayed(1, 1000L);
            }
        }
    }

    public b(Context context, String str, String str2) {
        this.f27699i = str2;
        this.j = str;
        this.k = new MBridgeIds(str, str2);
        this.f27707s = context;
        if (this.f27697g == null) {
            TextView textView = new TextView(context);
            this.f27697g = textView;
            textView.setGravity(1);
            this.f27697g.setTextIsSelectable(false);
            this.f27697g.setPadding(u0.a(context, 5.0f), u0.a(context, 5.0f), u0.a(context, 5.0f), u0.a(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f27697g.getLayoutParams();
            this.f27697g.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(u0.a(context, 100.0f), u0.a(context, 50.0f)) : layoutParams);
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() {
        MBSplashView mBSplashView;
        try {
            if (this.f27692b == null) {
                return;
            }
            this.f27706r = true;
            if (this.f27694d != null && (mBSplashView = this.f27693c) != null) {
                if (mBSplashView.getContext() != null && (this.f27693c.getContext() instanceof Activity) && ((Activity) this.f27693c.getContext()).isFinishing()) {
                    p0.a("SplashShowManager", "Activity is finishing");
                }
                if (this.f27693c.isShown()) {
                    this.f27694d.b(this.k);
                } else {
                    this.f27694d.a(this.k, "SplashView or container is not visibility");
                }
            }
            if (!this.f27692b.isReport()) {
                MBSplashView mBSplashView2 = this.f27693c;
                if (mBSplashView2 == null || mBSplashView2.isDynamicView()) {
                    a(this.f27692b);
                } else {
                    b(this.f27692b);
                }
                com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27692b, this.f27699i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void j() {
        String str;
        if (this.f27696f) {
            str = this.f27702n + this.f27700l + this.f27703o;
        } else {
            str = this.f27700l + this.f27704p;
        }
        this.f27697g.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        MBSplashView mBSplashView;
        MBSplashWebview splashWebview;
        View splashWebview2 = this.f27693c.getSplashWebview();
        if (splashWebview2 == null) {
            splashWebview2 = this.f27693c.getSplashNativeView();
        }
        l lVarA = com.mbridge.msdk.foundation.tools.g.a(splashWebview2, this.f27692b.getImpReportType());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f27692b);
        if (lVarA.a()) {
            com.mbridge.msdk.foundation.tools.g.a(arrayList, lVarA);
        } else if (this.f27714z) {
            this.f27714z = false;
            this.f27693c.postDelayed(new c(), 200L);
            return;
        } else {
            com.mbridge.msdk.foundation.tools.g.a(arrayList, lVarA);
            if (this.f27692b.getLocalCheckShow() == 1) {
                a("ad env is not available");
                return;
            }
        }
        CampaignEx campaignEx = this.f27692b;
        if (campaignEx != null && campaignEx.isActiveOm() && (mBSplashView = this.f27693c) != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
            try {
                AbstractC4530b abstractC4530bA = com.mbridge.msdk.omsdk.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), splashWebview, splashWebview.getUrl(), this.f27692b);
                this.f27711w = abstractC4530bA;
                if (abstractC4530bA != null) {
                    splashWebview.setAdSession(abstractC4530bA);
                    this.f27711w.d(splashWebview);
                    this.f27711w.f();
                }
                p0.a("OMSDK", "adSession.start()");
            } catch (Throwable th) {
                p0.a("OMSDK", th.getMessage());
                CampaignEx campaignEx2 = this.f27692b;
                if (campaignEx2 != null) {
                    new com.mbridge.msdk.foundation.same.report.h(splashWebview.getContext()).a(campaignEx2.getRequestId(), this.f27692b.getRequestIdNotice(), this.f27692b.getId(), this.f27699i, Z1.a.n(new StringBuilder("fetch OM failed, exception"), th));
                }
            }
        }
        com.mbridge.msdk.splash.manager.d.b(this.f27699i);
        this.f27713y.removeMessages(1);
        this.f27713y.sendEmptyMessageDelayed(1, 1000L);
        this.f27713y.sendEmptyMessageDelayed(2, 1000L);
        b();
        if (!this.f27692b.isMraid()) {
            a();
        }
        com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27692b.getMaitve(), this.f27692b.getMaitve_src());
        try {
            BitmapDrawable bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.m().a(this.f27699i, this.f27692b.getAdType());
            if (bitmapDrawableA != null) {
                if (this.f27709u == null) {
                    this.f27709u = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                }
                if (this.f27709u.getVisibility() != 0) {
                    this.f27709u.setVisibility(0);
                }
                u0.a(this.f27709u, bitmapDrawableA, this.f27693c.getResources().getDisplayMetrics());
                if (this.f27709u.getParent() == null) {
                    this.f27693c.addView(this.f27709u, new ViewGroup.LayoutParams(-1, -1));
                }
                AbstractC4530b abstractC4530b = this.f27711w;
                if (abstractC4530b != null) {
                    abstractC4530b.a(this.f27709u, v7.e.f38322d);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void b(CampaignEx campaignEx, boolean z3, String str) {
        throw null;
    }

    public void g() {
        MBSplashView mBSplashView;
        Handler handler;
        this.f27708t = true;
        if (this.f27693c != null && this.f27700l > 0 && (handler = this.f27713y) != null) {
            handler.removeMessages(1);
            View splashWebview = this.f27693c.getSplashWebview();
            if (splashWebview == null) {
                splashWebview = this.f27693c.getSplashNativeView();
            }
            CampaignEx campaignEx = this.f27692b;
            if (campaignEx != null ? com.mbridge.msdk.foundation.tools.g.b(campaignEx, null, splashWebview, campaignEx.getImpReportType()) : true) {
                this.f27713y.sendEmptyMessageDelayed(1, 1000L);
            }
        }
        if (com.mbridge.msdk.foundation.feedback.b.f25412f || (mBSplashView = this.f27693c) == null) {
            return;
        }
        mBSplashView.onResume();
        MBSplashWebview splashWebview2 = this.f27693c.getSplashWebview();
        if (splashWebview2 == null || splashWebview2.isDestoryed()) {
            return;
        }
        com.mbridge.msdk.splash.signal.c.a(splashWebview2, "onSystemPause", "");
    }

    public void h() {
        if (this.f27694d != null) {
            this.f27694d = null;
        }
        if (this.f27710v != null) {
            this.f27710v = null;
        }
        if (this.f27712x != null) {
            this.f27712x = null;
        }
        MBSplashView mBSplashView = this.f27693c;
        if (mBSplashView != null) {
            mBSplashView.destroy();
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f27699i);
    }

    private void e() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (contextD != null) {
            String strH = com.mbridge.msdk.foundation.controller.c.m().h();
            int identifier = contextD.getResources().getIdentifier("mbridge_splash_count_time_can_skip", "string", strH);
            int identifier2 = contextD.getResources().getIdentifier("mbridge_splash_count_time_can_skip_not", "string", strH);
            int identifier3 = contextD.getResources().getIdentifier("mbridge_splash_count_time_can_skip_s", "string", strH);
            this.f27702n = contextD.getResources().getString(identifier);
            String string = contextD.getResources().getString(identifier2);
            this.f27704p = string;
            this.f27701m = string;
            this.f27703o = contextD.getResources().getString(identifier3);
            this.f27697g.setBackgroundResource(contextD.getResources().getIdentifier("mbridge_splash_close_bg", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
            this.f27697g.setTextColor(contextD.getResources().getColor(contextD.getResources().getIdentifier("mbridge_splash_count_time_skip_text_color", TtmlNode.ATTR_TTS_COLOR, strH)));
        }
    }

    public void c(int i7) {
        this.f27700l = i7;
    }

    public String d() {
        CampaignEx campaignEx = this.f27692b;
        return (campaignEx == null || campaignEx.getRequestId() == null) ? "" : this.f27692b.getRequestId();
    }

    public void f() {
        Handler handler;
        this.f27708t = false;
        if (this.f27693c != null && this.f27700l > 0 && (handler = this.f27713y) != null) {
            handler.removeMessages(1);
        }
        MBSplashView mBSplashView = this.f27693c;
        if (mBSplashView != null) {
            mBSplashView.onPause();
            MBSplashWebview splashWebview = this.f27693c.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestoryed()) {
                return;
            }
            com.mbridge.msdk.splash.signal.c.a(splashWebview, "onSystemPause", "");
        }
    }

    public String c() {
        ArrayList arrayList = new ArrayList();
        CampaignEx campaignEx = this.f27692b;
        if (campaignEx != null) {
            arrayList.add(campaignEx);
        }
        return com.mbridge.msdk.foundation.same.c.b(arrayList);
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx.isHasMBTplMark()) {
            return;
        }
        a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
        campaignEx.setReport(true);
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f27699i, campaignEx, "splash");
        b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
        c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
    }

    public void a(com.mbridge.msdk.splash.middle.d dVar) {
        this.f27694d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i7) {
        MBSplashView mBSplashView = this.f27693c;
        if (mBSplashView != null) {
            mBSplashView.updateCountdown(i7);
            if (this.f27693c.getSplashSignalCommunicationImpl() != null) {
                this.f27693c.getSplashSignalCommunicationImpl().c(i7);
            }
        }
        if (i7 < 0) {
            this.f27700l = i7;
            return;
        }
        com.mbridge.msdk.splash.middle.d dVar = this.f27694d;
        if (dVar != null) {
            dVar.a(this.k, i7 * 1000);
        }
        if (this.f27698h == null) {
            j();
        }
    }

    public void a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.f27712x);
        }
        this.f27698h = viewGroup;
    }

    private void c(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                List<String> pv_urls = campaignEx.getPv_urls();
                if (pv_urls == null || pv_urls.size() <= 0) {
                    return;
                }
                Iterator<String> it = pv_urls.iterator();
                while (it.hasNext()) {
                    com.mbridge.msdk.click.a.a(context, campaignEx, str, it.next(), false, true);
                }
            } catch (Throwable th) {
                p0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    public void a(CampaignEx campaignEx, MBSplashView mBSplashView) {
        a(this.f27696f);
        this.f27692b = campaignEx;
        this.f27693c = mBSplashView;
        com.mbridge.msdk.splash.signal.b splashSignalCommunicationImpl = mBSplashView.getSplashSignalCommunicationImpl();
        com.mbridge.msdk.splash.signal.b bVar = splashSignalCommunicationImpl;
        if (splashSignalCommunicationImpl == null) {
            com.mbridge.msdk.splash.signal.b bVar2 = new com.mbridge.msdk.splash.signal.b(mBSplashView.getContext(), this.j, this.f27699i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(campaignEx);
            bVar2.a(arrayList);
            bVar = bVar2;
        }
        bVar.b(this.f27700l);
        bVar.a(this.f27696f ? 1 : 0);
        if (this.f27710v == null) {
            this.f27710v = new i(this, null);
        }
        bVar.a(this.f27710v);
        mBSplashView.setSplashSignalCommunicationImpl(bVar);
        boolean zIsHasMBTplMark = campaignEx.isHasMBTplMark();
        View view = this.f27698h;
        if (view == null) {
            if (zIsHasMBTplMark) {
                this.f27697g.setVisibility(8);
            }
            j();
            a(this.f27697g);
            mBSplashView.setCloseView(this.f27697g);
        } else {
            if (zIsHasMBTplMark) {
                view.setVisibility(8);
            }
            a(this.f27698h);
            mBSplashView.setCloseView(this.f27698h);
        }
        a1.a(mBSplashView.getSplashWebview() != null ? mBSplashView.getSplashWebview() : mBSplashView.getSplashNativeView(), this.f27692b.getLocalRequestId(), this.f27692b.getLocalAllowTrackClick(), mBSplashView.getAllowClickSplashTouchListener());
        mBSplashView.show(campaignEx);
        this.f27714z = true;
        k();
    }

    public class d implements com.mbridge.msdk.foundation.feedback.a {
        public d() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            b.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("SplashShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.f27693c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("SplashShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.f27693c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("SplashShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) b.this.f27693c.getSplashWebview(), "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public void b(int i7) {
        CampaignEx campaignEx;
        MBSplashWebview splashWebview;
        MBSplashView mBSplashView = this.f27693c;
        if (mBSplashView != null && (splashWebview = mBSplashView.getSplashWebview()) != null) {
            splashWebview.finishAdSession();
        }
        if (this.f27713y != null && (campaignEx = this.f27692b) != null && campaignEx.isActiveOm()) {
            this.f27713y.postDelayed(new f(i7), 1500L);
        } else {
            a(i7);
        }
    }

    private void b(CampaignEx campaignEx, Context context, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getOnlyImpressionURL())) {
                    return;
                }
                com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.f24562n);
            } catch (Throwable th) {
                p0.b("SplashShowManager", th.getMessage());
            }
        }
    }

    public void b() {
        MBSplashView mBSplashView;
        Context context;
        CampaignEx campaignEx = this.f27692b;
        if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() != 1 || (mBSplashView = this.f27693c) == null || mBSplashView.getSplashWebview() == null || this.f27693c.isDynamicView() || !this.f27692b.isMraid() || (context = this.f27693c.getContext()) == null) {
            return;
        }
        try {
            int iA = h0.a(context, "mbridge_splash_notice", "drawable");
            int iA2 = u0.a(context, 35.0f);
            int iA3 = u0.a(context, 9.0f);
            ImageView imageView = new ImageView(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA2, iA2);
            layoutParams.addRule(9);
            layoutParams.addRule(10);
            layoutParams.setMargins(iA3, iA3, iA3, iA3);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setBackgroundResource(iA);
            u0.a(3, imageView, this.f27692b, context, true, new h());
            this.f27693c.addView(imageView);
        } catch (Throwable th) {
            p0.b("SplashShowManager", th.getMessage());
        }
    }

    private void a() {
        RelativeLayout.LayoutParams layoutParams;
        CampaignEx campaignEx = this.f27692b;
        if (campaignEx != null) {
            campaignEx.setCampaignUnitId(this.f27699i);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27699i, 3);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f27699i, this.f27692b);
        }
        if (com.mbridge.msdk.foundation.feedback.b.b().a()) {
            MBSplashView mBSplashView = this.f27693c;
            if (mBSplashView == null || !mBSplashView.isDynamicView()) {
                com.mbridge.msdk.foundation.feedback.b.b().a(this.f27699i, new d());
                FeedBackButton feedBackButtonA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f27699i);
                if (feedBackButtonA != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonA.getLayoutParams();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.f25411e, com.mbridge.msdk.foundation.feedback.b.f25410d);
                    }
                    layoutParams.topMargin = N.a(10.0f);
                    layoutParams.leftMargin = N.a(10.0f);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonA.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonA);
                    }
                    MBSplashView mBSplashView2 = this.f27693c;
                    if (mBSplashView2 != null) {
                        mBSplashView2.addView(feedBackButtonA, layoutParams);
                    }
                }
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
        a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
        c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
        campaignEx.setReport(true);
        com.mbridge.msdk.foundation.same.buffer.b.a(this.f27699i, campaignEx, "splash");
    }

    private void a(String str) {
        com.mbridge.msdk.splash.middle.d dVar = this.f27694d;
        if (dVar != null) {
            dVar.a(this.k, "web show failed:" + str);
        }
        MBSplashView mBSplashView = this.f27693c;
        if (mBSplashView == null || mBSplashView.getParent() == null || !(this.f27693c.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) this.f27693c.getParent()).removeView(this.f27693c);
    }

    public void a(boolean z3) {
        this.f27696f = z3;
        if (z3) {
            this.f27701m = this.f27702n;
        } else {
            this.f27701m = this.f27704p;
        }
    }

    public void a(CampaignEx campaignEx, boolean z3, String str) {
        if (this.f27695e == null) {
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27699i);
            this.f27695e = aVar;
            aVar.a(this.f27690A);
        }
        campaignEx.setCampaignUnitId(this.f27699i);
        this.f27695e.a(campaignEx);
        if (!this.f27692b.isReportClick()) {
            this.f27692b.setReportClick(true);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
        }
        com.mbridge.msdk.splash.middle.d dVar = this.f27694d;
        if (dVar != null) {
            dVar.a(this.k);
            b(3);
        }
        if (!z3 || TextUtils.isEmpty(str)) {
            return;
        }
        com.mbridge.msdk.splash.report.a.a(campaignEx, this.f27699i, str);
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(this.f27712x);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7) {
        MBSplashView mBSplashView;
        try {
            com.mbridge.msdk.splash.middle.d dVar = this.f27694d;
            if (dVar != null) {
                dVar.a(this.k, i7);
                this.f27694d = null;
                com.mbridge.msdk.splash.report.a.a(this.f27699i, this.f27692b);
            }
            ImageView imageView = this.f27709u;
            if (imageView != null && imageView.getParent() != null && (mBSplashView = this.f27693c) != null) {
                mBSplashView.removeView(this.f27709u);
                this.f27709u.setVisibility(8);
            }
            this.f27706r = false;
            com.mbridge.msdk.splash.report.a.a(this.f27699i, i7, this.f27692b);
            Handler handler = this.f27713y;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e2) {
            p0.b("SplashShowManager", e2.getMessage());
        }
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        com.mbridge.msdk.foundation.controller.c.m().a(context);
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new g(context, campaignEx)).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.f24561m);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().k() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().k(), false, false);
    }
}
