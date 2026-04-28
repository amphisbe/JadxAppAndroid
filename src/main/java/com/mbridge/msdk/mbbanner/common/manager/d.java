package com.mbridge.msdk.mbbanner.common.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.d1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbanner.view.MBBannerWebView;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.widget.MBAdChoice;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import v7.AbstractC4530b;
import v7.C4529a;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.communication.b f26252A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC4530b f26253B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private C4529a f26254C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f26257F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f26258G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.mbbanner.common.listener.c f26261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f26262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected CampaignEx f26263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final MBBannerView f26264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f26265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBBannerWebView f26266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f26267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f26268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26269i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f26273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final String f26274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f26275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f26276r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.mbridge.msdk.click.a f26278t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<CampaignEx> f26279u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnTouchListener f26281w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f26283y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f26277s = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f26280v = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f26282x = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f26284z = MBInterstitialActivity.WEB_LOAD_TIME;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Handler f26255D = new e(Looper.getMainLooper());

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.task.a f26256E = new f();
    private final View.OnClickListener H = new g();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.a f26259I = new h();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.mbridge.msdk.mbsignalcommon.listener.b f26260J = new c();

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f26286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f26287b;

        public b(Context context, CampaignEx campaignEx) {
            this.f26286a = context;
            this.f26287b = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.g.a(this.f26286a)).b(this.f26287b.getId());
            } catch (Exception e2) {
                p0.b("BannerShowManager", e2.getMessage());
            }
        }
    }

    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                if (d.this.f26253B != null) {
                    d dVar = d.this;
                    dVar.f26254C = C4529a.a(dVar.f26253B);
                    if (d.this.f26254C != null) {
                        d.this.f26254C.c();
                        d.this.f26254C.b();
                    }
                }
            } catch (Throwable th) {
                p0.a("BannerShowManager", th.getMessage());
            }
        }
    }

    public class f extends com.mbridge.msdk.foundation.same.task.a {
        public f() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z3) {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880045);
            bVar.b(d.this.f26263c.getLocalRequestId());
            d.this.a(bVar);
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            if (dVar.f26273o) {
                dVar.f26277s = 1;
                d.this.b();
            }
        }
    }

    public class h implements com.mbridge.msdk.mbbanner.common.listener.a {
        public h() {
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void a(CampaignEx campaignEx) {
            d.this.a(campaignEx, false, "");
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void close() {
            d.this.f26277s = 2;
            d.this.b();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void readyStatus(int i7) {
            if (i7 != 1) {
                d.this.g();
            } else {
                d.this.p();
                d.this.a("", 1);
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void toggleCloseBtn(int i7) {
            if (i7 == 2) {
                d.this.e();
            } else {
                d.this.n();
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void triggerCloseBtn(String str) {
            d.this.f26277s = 2;
            d.this.b();
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void a(boolean z3) {
            d dVar = d.this;
            if (dVar.f26261a != null) {
                dVar.f26272n = z3;
                if (z3) {
                    d.this.f26261a.a();
                } else {
                    d.this.f26261a.d();
                }
            }
        }

        @Override // com.mbridge.msdk.mbbanner.common.listener.a
        public void a(boolean z3, String str) {
            try {
                if (d.this.f26261a != null) {
                    if (TextUtils.isEmpty(str)) {
                        d.this.f26261a.c();
                        d.this.f26261a.onLeaveApp();
                    } else {
                        CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(CampaignEx.campaignToJsonObject(d.this.f26263c));
                        campaignWithBackData.setClickTempSource(2);
                        campaignWithBackData.setClickType(2);
                        campaignWithBackData.setTriggerClickSource(2);
                        campaignWithBackData.setClickURL(str);
                        d.this.a(campaignWithBackData, z3, str);
                    }
                }
            } catch (Exception e2) {
                p0.b("BannerShowManager", e2.getMessage());
            }
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f26266f != null) {
                    String str = d.this.f26280v == 2 ? "false" : "true";
                    d.this.f26266f.evaluateJavascript("(function() {\n    var videos = document.getElementsByTagName('video');\n    for (var i = 0; i < videos.length; i++) {\n    videos[i].muted = " + str + ";\n    }\n    var audios = document.getElementsByTagName('audio');\n    for (var i = 0; i < audios.length; i++) {\n    audios[i].muted = " + str + ";\n    }\n    })()", null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public class j implements View.OnTouchListener {
        public j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            d.this.f26257F = motionEvent.getRawX();
            d.this.f26258G = motionEvent.getRawY();
            p0.b("BannerShowManager", d.this.f26257F + "  " + d.this.f26258G);
            return false;
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.a(BannerUtils.managerCampaignEX(com.mbridge.msdk.mbsignalcommon.communication.d.a(d.this.f26257F, d.this.f26258G), d.this.f26263c), false, "");
        }
    }

    public class l implements com.mbridge.msdk.foundation.same.image.c {
        public l() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880039);
            bVar.b(d.this.f26276r);
            d.this.a(bVar);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (d.this.f26265e != null) {
                d.this.f26265e.setImageBitmap(bitmap);
            }
            d.this.k = true;
            d.this.o();
            d.this.n();
            d.this.m();
            d dVar = d.this;
            if (dVar.f26273o) {
                return;
            }
            dVar.p();
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.p();
        }
    }

    public d(MBBannerView mBBannerView, com.mbridge.msdk.mbbanner.common.listener.c cVar, String str, String str2, boolean z3, com.mbridge.msdk.setting.l lVar) {
        this.f26262b = z3;
        this.f26264d = mBBannerView;
        this.f26274p = str2;
        this.f26275q = str;
        this.f26261a = new com.mbridge.msdk.mbbanner.common.listener.e(cVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        MBBannerView mBBannerView;
        v7.e eVar = v7.e.f38322d;
        if (this.k && !this.f26270l && this.f26261a != null) {
            this.f26270l = true;
            this.f26255D.removeCallbacks(this.f26256E);
            CampaignEx campaignEx = this.f26263c;
            if (campaignEx != null && !campaignEx.isCallbacked()) {
                this.f26263c.setCallbacked(true);
                this.f26261a.a(this.f26279u);
                com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f26263c.getMaitve(), this.f26263c.getMaitve_src());
            }
        }
        if (this.k && this.f26269i && this.j && this.f26270l && this.f26263c != null && !d()) {
            boolean zA = a();
            if (!zA && (mBBannerView = this.f26264d) != null) {
                mBBannerView.postDelayed(new m(), 1000L);
            }
            if (this.f26271m && zA) {
                p0.b("BannerShowManager", "onBannerWebViewShow && transInfoToMraid");
                int[] iArr = new int[2];
                this.f26264d.getLocationInWindow(iArr);
                com.mbridge.msdk.mbbanner.common.communication.a.a(this.f26266f, iArr[0], iArr[1]);
                com.mbridge.msdk.mbbanner.common.communication.a.a(this.f26266f, iArr[0], iArr[1], this.f26264d.getWidth(), this.f26264d.getHeight());
                this.f26271m = false;
                this.f26282x = 1;
                if (!TextUtils.isEmpty(this.f26263c.getImageUrl())) {
                    com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.f26263c.getImageUrl());
                }
                l();
            }
            p0.b("BannerShowManager", "showSuccessed:" + this.f26263c.getId());
            CampaignEx campaignEx2 = this.f26263c;
            if (!zA) {
                campaignEx2.setReport(false);
                return;
            }
            ImageView imageView = this.f26265e;
            if (imageView == null || imageView.getVisibility() != 0) {
                List<CampaignEx> list = this.f26279u;
                if (list != null && list.size() > 0) {
                    campaignEx2 = this.f26279u.get(0);
                    boolean z3 = false;
                    int i7 = 0;
                    for (int i9 = 0; i9 < this.f26279u.size(); i9++) {
                        if (!this.f26279u.get(i9).isHasMBTplMark() && (i9 == 0 || !this.f26279u.get(i9).isReport())) {
                            a(this.f26279u.get(i9), com.mbridge.msdk.foundation.controller.c.m().d(), this.f26274p);
                            this.f26279u.get(i9).setReport(true);
                            com.mbridge.msdk.foundation.same.buffer.b.a(this.f26274p, this.f26279u.get(i9), "banner");
                            i7 = i9;
                            z3 = true;
                        }
                    }
                    if (z3) {
                        b(this.f26279u.get(i7), com.mbridge.msdk.foundation.controller.c.m().d(), this.f26274p);
                        c(this.f26279u.get(i7), com.mbridge.msdk.foundation.controller.c.m().d(), this.f26274p);
                    }
                }
            } else {
                CampaignEx campaignEx3 = this.f26263c;
                if (campaignEx3 != null) {
                    b(campaignEx3);
                    this.f26263c.setReport(true);
                    this.f26282x = 2;
                    com.mbridge.msdk.foundation.same.buffer.b.a(this.f26274p, this.f26263c, "banner");
                }
            }
            this.f26273o = true;
            if (campaignEx2 == null || this.f26261a == null || d1.a(this.f26264d, campaignEx2.getImpReportType())) {
                return;
            }
            this.f26261a.a(this.f26263c);
            try {
                CampaignEx campaignEx4 = this.f26263c;
                if (campaignEx4 != null && campaignEx4.isActiveOm()) {
                    Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                    MBBannerWebView mBBannerWebView = this.f26266f;
                    AbstractC4530b abstractC4530bA = com.mbridge.msdk.omsdk.b.a(contextD, mBBannerWebView, mBBannerWebView.getUrl(), this.f26263c);
                    this.f26253B = abstractC4530bA;
                    if (abstractC4530bA != null) {
                        try {
                            abstractC4530bA.d(this.f26266f);
                            ImageView imageView2 = this.f26267g;
                            if (imageView2 != null) {
                                this.f26253B.a(imageView2, v7.e.f38320b);
                            }
                            ImageView imageView3 = this.f26265e;
                            if (imageView3 != null) {
                                this.f26253B.a(imageView3, eVar);
                            }
                            this.f26253B.f();
                        } catch (Exception e2) {
                            p0.a("OMSDK", e2.getMessage());
                        }
                    } else {
                        CampaignEx campaignEx5 = this.f26263c;
                        if (campaignEx5 != null) {
                            new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx5.getRequestId(), this.f26263c.getRequestIdNotice(), this.f26263c.getId(), this.f26274p, "fetch OM failed, context null");
                        }
                    }
                }
            } catch (Exception unused) {
                CampaignEx campaignEx6 = this.f26263c;
                if (campaignEx6 != null) {
                    new com.mbridge.msdk.foundation.same.report.h(com.mbridge.msdk.foundation.controller.c.m().d()).a(campaignEx6.getRequestId(), this.f26263c.getRequestIdNotice(), this.f26263c.getId(), this.f26274p, "fetch OM failed, context null");
                }
            }
            this.f26255D.sendEmptyMessageDelayed(1, 1000L);
            BitmapDrawable bitmapDrawableA = com.mbridge.msdk.foundation.controller.c.m().a(this.f26274p, this.f26263c.getAdType());
            if (bitmapDrawableA != null) {
                if (this.f26268h == null) {
                    this.f26268h = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
                }
                if (this.f26268h.getVisibility() != 0) {
                    this.f26268h.setVisibility(0);
                }
                u0.a(this.f26268h, bitmapDrawableA, this.f26264d.getResources().getDisplayMetrics());
                if (this.f26268h.getParent() == null) {
                    this.f26264d.addView(this.f26268h, new ViewGroup.LayoutParams(-1, -1));
                }
                AbstractC4530b abstractC4530b = this.f26253B;
                if (abstractC4530b != null) {
                    abstractC4530b.a(this.f26268h, eVar);
                }
            }
        }
    }

    private boolean q() {
        String strA = a(this.f26263c);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        if (this.f26264d != null) {
            if (this.f26266f == null) {
                try {
                    MBBannerWebView mBBannerWebView = new MBBannerWebView(com.mbridge.msdk.foundation.controller.c.m().d());
                    this.f26266f = mBBannerWebView;
                    mBBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    this.f26266f.setWebViewClient(new com.mbridge.msdk.mbbanner.view.a(this.f26274p, this.f26279u, this.f26259I));
                } catch (Throwable unused) {
                    a(com.mbridge.msdk.foundation.error.a.a(880029), 1);
                    return false;
                }
            }
            ImageView imageView = this.f26265e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (this.f26266f.getVisibility() != 0) {
                this.f26266f.setVisibility(0);
            }
            if (this.f26266f.getParent() == null) {
                this.f26264d.addView(this.f26266f);
                a(this.f26263c.isMraid());
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL));
            if (TextUtils.isEmpty(this.f26263c.getBidToken())) {
                eVar.a(CampaignEx.JSON_KEY_HB, 0);
            } else {
                eVar.a(CampaignEx.JSON_KEY_HB, 1);
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, this.f26263c.getLocalRequestId());
            cVarA.a(CampaignEx.KEY_LOCAL_CHECK_STATE, eVar);
            a1.a(this.f26266f, cVarA.o(), this.f26263c.getLocalAllowTrackClick());
            if (this.f26263c.isMraid()) {
                m();
            }
            n();
            com.mbridge.msdk.mbbanner.common.communication.b bVar = new com.mbridge.msdk.mbbanner.common.communication.b(this.f26264d.getContext(), this.f26275q, this.f26274p);
            this.f26252A = bVar;
            bVar.a(this.f26279u);
            this.f26252A.a(this.f26259I);
            this.f26252A.a(this.f26283y);
            this.f26266f.setWebViewListener(this.f26260J);
            this.f26266f.setObject(this.f26252A);
            this.f26266f.loadUrl(strA);
            MBBannerWebView mBBannerWebView2 = this.f26266f;
            if (mBBannerWebView2 != null) {
                mBBannerWebView2.postDelayed(new i(), 1000L);
            }
        } else {
            a(com.mbridge.msdk.foundation.error.a.a(880046), 2);
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880046);
            bVar2.b(this.f26276r);
            a(bVar2);
        }
        return true;
    }

    public void a(CampaignEx campaignEx, boolean z3, String str) {
        throw null;
    }

    private synchronized boolean d() {
        boolean zIsReport;
        zIsReport = this.f26263c.isReport();
        if (!zIsReport) {
            this.f26263c.setReport(true);
        }
        return zIsReport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        ImageView imageView;
        if (this.f26262b && (imageView = this.f26267g) != null && imageView.getVisibility() == 0) {
            this.f26267g.setVisibility(8);
            this.f26267g.setOnClickListener(null);
            if (this.f26264d == null || this.f26267g.getParent() == null) {
                return;
            }
            this.f26264d.removeView(this.f26267g);
        }
    }

    private void f() {
        if (this.f26262b && this.f26267g == null) {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            this.f26267g = imageView;
            imageView.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_banner_close", "drawable"));
            this.f26267g.setVisibility(8);
            this.f26267g.setContentDescription("closeButton");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void g() {
        if (this.f26264d == null) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880046);
            bVar.b(this.f26276r);
            a(bVar);
            return;
        }
        MBBannerWebView mBBannerWebView = this.f26266f;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            this.f26264d.removeView(this.f26266f);
        }
        if (this.f26265e == null) {
            this.f26265e = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            this.f26281w = new j();
            this.f26265e.setOnClickListener(new k());
        }
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL));
        if (TextUtils.isEmpty(this.f26263c.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, this.f26263c.getLocalRequestId()).a(CampaignEx.KEY_LOCAL_CHECK_STATE, eVar);
        a1.a(this.f26265e, this.f26263c.getLocalRequestId(), this.f26263c.getLocalAllowTrackClick(), this.f26281w);
        String imageUrl = this.f26263c.getImageUrl();
        if (!TextUtils.isEmpty(imageUrl)) {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(imageUrl, new l());
            return;
        }
        com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880047);
        bVar2.b(this.f26276r);
        a(bVar2);
    }

    private void i() {
        AbstractC4530b abstractC4530b = this.f26253B;
        if (abstractC4530b != null) {
            abstractC4530b.c();
            this.f26253B = null;
            p0.a("omsdk", " adSession.finish() ");
        }
    }

    private void j() {
        try {
            CampaignEx campaignEx = this.f26263c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, campaignEx.getLocalRequestId());
                cVarA.g(this.f26282x);
                cVarA.b(true);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000152", cVarA, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
            }
        } catch (Throwable th) {
            p0.b("BannerShowManager", th.getMessage());
        }
    }

    private void k() {
        try {
            CampaignEx campaignEx = this.f26263c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, campaignEx.getLocalRequestId());
                cVarA.g(this.f26282x);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("close_click_type", Integer.valueOf(this.f26277s));
                eVar.a(CampaignEx.JSON_KEY_CREATIVE_ID, Long.valueOf(this.f26263c.getCreativeId()));
                com.mbridge.msdk.mbbanner.common.report.a.a("2000069", cVarA, eVar);
            }
        } catch (Throwable th) {
            p0.b("BannerShowManager", th.getMessage());
        }
    }

    private void l() {
        try {
            CampaignEx campaignEx = this.f26263c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, campaignEx.getLocalRequestId());
                cVarA.g(this.f26282x);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000133", cVarA, (com.mbridge.msdk.foundation.same.report.metrics.e) null);
            }
        } catch (Throwable th) {
            p0.b("BannerShowManager", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.f26264d == null) {
            return;
        }
        CampaignEx campaignEx = this.f26263c;
        if (campaignEx == null || campaignEx.getPrivacyButtonTemplateVisibility() == 1) {
            MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.c.m().d());
            mBAdChoice.setCampaign(this.f26263c);
            mBAdChoice.setFeedbackDialogEventListener(new a());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(N.a(6.0f), N.a(6.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            this.f26264d.addView(mBAdChoice, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        ImageView imageView;
        if (!this.f26262b || (imageView = this.f26267g) == null) {
            return;
        }
        if (imageView.getVisibility() != 0) {
            this.f26267g.setVisibility(0);
            this.f26267g.setOnClickListener(this.H);
        }
        if (this.f26267g.getParent() != null || this.f26264d == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(N.a(12.0f), N.a(12.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        this.f26264d.addView(this.f26267g, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f26265e != null) {
            MBBannerWebView mBBannerWebView = this.f26266f;
            if (mBBannerWebView != null) {
                mBBannerWebView.setVisibility(8);
            }
            if (this.f26265e.getVisibility() != 0) {
                this.f26265e.setVisibility(0);
            }
            this.f26282x = 2;
            if (this.f26264d != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                this.f26265e.setScaleType(ImageView.ScaleType.FIT_XY);
                if (this.f26265e.getParent() == null) {
                    this.f26264d.addView(this.f26265e, layoutParams);
                }
                a(true);
            }
        }
    }

    public void h() {
        i();
        com.mbridge.msdk.mbbanner.common.report.a.a(this.f26263c, this.f26274p);
        if (this.f26261a != null) {
            this.f26261a = null;
        }
        MBBannerWebView mBBannerWebView = this.f26266f;
        if (mBBannerWebView != null) {
            mBBannerWebView.setWebViewListener(null);
        }
        if (this.f26260J != null) {
            this.f26260J = null;
        }
        ImageView imageView = this.f26267g;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.f26265e;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        MBBannerView mBBannerView = this.f26264d;
        if (mBBannerView != null) {
            mBBannerView.removeAllViews();
        }
        MBBannerWebView mBBannerWebView2 = this.f26266f;
        if (mBBannerWebView2 != null) {
            mBBannerWebView2.release();
        }
        com.mbridge.msdk.mbbanner.common.communication.b bVar = this.f26252A;
        if (bVar != null) {
            bVar.a();
        }
        if (this.f26259I != null) {
            this.f26259I = null;
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f26274p);
        com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p);
    }

    public void c(boolean z3) {
        this.f26262b = z3;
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
                p0.b("BannerShowManager", th.getMessage());
            }
        }
    }

    public void b(CampaignUnit campaignUnit) {
        CampaignEx campaignExA = a(campaignUnit);
        this.f26263c = campaignExA;
        if (campaignExA == null) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880043);
            bVar.b(this.f26276r);
            a(bVar);
            return;
        }
        if (!com.mbridge.msdk.foundation.tools.g.a(campaignExA, (Context) null, this.f26264d, campaignExA.getImpReportType())) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880044);
            bVar2.b(this.f26276r);
            a(bVar2);
            return;
        }
        this.f26255D.removeCallbacks(this.f26256E);
        f();
        this.k = false;
        this.f26270l = false;
        this.f26273o = false;
        if (!TextUtils.isEmpty(this.f26263c.getBannerHtml()) || !TextUtils.isEmpty(this.f26263c.getBannerUrl())) {
            com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, this.f26263c);
        }
        this.f26255D.postDelayed(this.f26256E, MBInterstitialActivity.WEB_LOAD_TIME);
        if (q()) {
            return;
        }
        if (!TextUtils.isEmpty(this.f26263c.getBannerHtml()) || !TextUtils.isEmpty(this.f26263c.getBannerUrl())) {
            a(com.mbridge.msdk.foundation.error.a.a(880048), 2);
        }
        g();
    }

    public void d(boolean z3) {
        this.j = z3;
        p();
    }

    public class c extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public c() {
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            d.this.k = true;
            com.mbridge.msdk.mbbanner.common.communication.a.a(webView);
            d.this.f26271m = true;
            CampaignEx campaignEx = d.this.f26263c;
            if (campaignEx == null || campaignEx.isHasMBTplMark()) {
                return;
            }
            d.this.p();
            d.this.a("", 1);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880000);
            bVar.c(i7 + " WebView receive error: " + i7 + "  message : " + str);
            bVar.b(d.this.f26276r);
            d.this.a(bVar);
            d.this.a(str, 2);
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView) {
            d.this.g();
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
                p0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f26266f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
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
                p0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f26266f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f26266f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.manager.d$d, reason: collision with other inner class name */
    public class C0230d implements com.mbridge.msdk.foundation.feedback.a {
        public C0230d() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
            String string;
            d.this.f26264d.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f26266f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
            String string;
            d.this.f26264d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f26266f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
            String string;
            d.this.f26264d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                    jSONObject.put(NotificationCompat.CATEGORY_STATUS, 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                p0.b("BannerShowManager", th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) d.this.f26266f, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public void a(boolean z3, int i7) {
        this.f26283y = i7;
        if (i7 != 0) {
            this.f26262b = z3;
            return;
        }
        com.mbridge.msdk.setting.l lVarE = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.f26274p);
        if (lVarE != null) {
            this.f26262b = lVarE.g() == 1;
        }
    }

    public int c() {
        return this.f26282x;
    }

    private CampaignEx a(CampaignUnit campaignUnit) {
        if (campaignUnit != null) {
            ArrayList<CampaignEx> ads = campaignUnit.getAds();
            this.f26279u = ads;
            if (ads != null && ads.size() > 0) {
                return this.f26279u.get(0);
            }
        }
        return null;
    }

    private String a(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            String bannerUrl = campaignEx.getBannerUrl();
            if (!TextUtils.isEmpty(bannerUrl)) {
                return bannerUrl;
            }
            String bannerHtml = campaignEx.getBannerHtml();
            File file = new File(bannerHtml);
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                return bannerHtml;
            }
            return "file:////" + bannerHtml;
        } catch (Throwable th) {
            p0.b("BannerShowManager", th.getMessage());
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        k();
        MBBannerWebView mBBannerWebView = this.f26266f;
        if (mBBannerWebView != null && mBBannerWebView.getParent() != null) {
            this.f26264d.removeView(this.f26266f);
        }
        ImageView imageView = this.f26265e;
        if (imageView != null && imageView.getParent() != null) {
            this.f26265e.setVisibility(8);
            this.f26264d.removeView(this.f26265e);
        }
        ImageView imageView2 = this.f26267g;
        if (imageView2 != null && imageView2.getParent() != null) {
            this.f26264d.removeView(this.f26267g);
            this.f26267g.setVisibility(8);
        }
        com.mbridge.msdk.foundation.feedback.b.b().d(this.f26274p);
        ImageView imageView3 = this.f26268h;
        if (imageView3 != null && imageView3.getParent() != null) {
            this.f26264d.removeView(this.f26268h);
            this.f26268h.setVisibility(8);
        }
        BannerUtils.inserCloseId(this.f26274p, this.f26279u);
        j();
        com.mbridge.msdk.mbbanner.common.listener.c cVar = this.f26261a;
        if (cVar != null) {
            cVar.b();
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.foundation.error.b bVar) {
        if (this.f26263c == null || d()) {
            return;
        }
        this.f26255D.removeCallbacks(this.f26256E);
        com.mbridge.msdk.mbbanner.common.listener.c cVar = this.f26261a;
        if (cVar != null) {
            cVar.a(bVar);
        }
    }

    private boolean a() {
        if (this.f26264d == null) {
            return false;
        }
        CampaignEx campaignEx = this.f26263c;
        return (d1.a(this.f26264d, campaignEx != null ? campaignEx.getImpReportType() : 0) || this.f26272n) ? false : true;
    }

    private void a(CampaignEx campaignEx, Context context, String str) {
        if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
            new Thread(new b(context, campaignEx)).start();
            com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, com.mbridge.msdk.click.retry.a.f24561m);
        }
        if (TextUtils.isEmpty(str) || campaignEx.getNativeVideoTracking() == null || campaignEx.getNativeVideoTracking().k() == null) {
            return;
        }
        com.mbridge.msdk.click.a.a(context, campaignEx, str, campaignEx.getNativeVideoTracking().k(), false, false);
    }

    public void a(int i7, int i9, int i10, int i11) {
        if (i7 == i10 && i9 == i11) {
            return;
        }
        com.mbridge.msdk.mbbanner.common.communication.a.a((WebView) this.f26266f, i7, i9);
    }

    private void a(boolean z3) {
        if (this.f26264d != null) {
            View viewA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f26274p);
            if (com.mbridge.msdk.foundation.feedback.b.b().a() && z3 && viewA != null) {
                ViewGroup viewGroup = (ViewGroup) viewA.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewA);
                }
                viewA.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewA.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.mbridge.msdk.foundation.feedback.b.f25411e, com.mbridge.msdk.foundation.feedback.b.f25410d);
                }
                layoutParams.addRule(12);
                viewA.setLayoutParams(layoutParams);
                this.f26264d.addView(viewA);
            }
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f26274p, new C0230d());
            this.f26263c.setCampaignUnitId(this.f26274p);
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f26274p, this.f26263c);
        }
    }

    public void b(boolean z3) {
        this.f26269i = z3;
        p();
    }

    private void b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            a(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f26274p);
            b(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f26274p);
            c(campaignEx, com.mbridge.msdk.foundation.controller.c.m().d(), this.f26274p);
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
                p0.b("BannerShowManager", th.getMessage());
            }
        }
    }

    public void a(String str) {
        this.f26276r = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i7) {
        try {
            CampaignEx campaignEx = this.f26263c;
            if (campaignEx != null) {
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.mbbanner.common.report.a.a(this.f26274p, campaignEx.getLocalRequestId());
                cVarA.g(this.f26282x);
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("result", Integer.valueOf(i7));
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                eVar.a("reason", str);
                cVarA.d(TextUtils.isEmpty(this.f26263c.getBannerUrl()) ? 2 : 1);
                com.mbridge.msdk.mbbanner.common.report.a.a("2000068", cVarA, eVar);
            }
        } catch (Throwable th) {
            p0.b("BannerShowManager", th.getMessage());
        }
    }
}
