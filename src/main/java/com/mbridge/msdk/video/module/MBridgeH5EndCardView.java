package com.mbridge.msdk.video.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.AdError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.out.Campaign;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import java.io.File;
import java.util.HashMap;
import m.AbstractC3879d;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeH5EndCardView extends MBridgeH5EndCardViewDiff {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f29651A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f29652B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29653C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f29654D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f29655E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f29656F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f29657G;
    private boolean H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f29658I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f29659J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private String f29660K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    Handler f29661L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f29662M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f29663N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    boolean f29664O;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected View f29665m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected RelativeLayout f29666n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected ImageView f29667o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected WindVaneWebView f29668p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f29669q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Handler f29670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected String f29671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f29672t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f29673u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f29674v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f29675w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f29676x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f29677y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f29678z;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            if (MBridgeH5EndCardView.this.f29653C) {
                MBridgeH5EndCardView.this.notifyListener.a(122, "");
            }
            MBridgeH5EndCardView.this.notifyListener.a(103, "");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeH5EndCardView.this.onCloseViewClick();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            try {
                p0.a(MBridgeBaseView.TAG, "webviewshow");
                try {
                    int[] iArr = new int[2];
                    MBridgeH5EndCardView.this.f29668p.getLocationOnScreen(iArr);
                    p0.b(MBridgeBaseView.TAG, "coordinate:" + iArr[0] + "--" + iArr[1]);
                    JSONObject jSONObject = new JSONObject();
                    Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                    if (contextD != null) {
                        jSONObject.put("startX", u0.b(contextD, iArr[0]));
                        jSONObject.put("startY", u0.b(contextD, iArr[1]));
                        jSONObject.put(com.mbridge.msdk.foundation.same.a.f25484l, u0.d(contextD));
                    }
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                    string = "";
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.f29668p, "webviewshow", Base64.encodeToString(string.toString().getBytes(), 2));
                MBridgeH5EndCardView.this.notifyListener.a(109, "");
                MBridgeH5EndCardView.this.i();
                MBridgeH5EndCardView.this.startCounterEndCardShowTimer();
                com.mbridge.msdk.mbsignalcommon.windvane.f fVarA = com.mbridge.msdk.mbsignalcommon.windvane.f.a();
                MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
                fVarA.a((WebView) mBridgeH5EndCardView.f29668p, "oncutoutfetched", Base64.encodeToString(mBridgeH5EndCardView.f29660K.getBytes(), 0));
                MBridgeH5EndCardView.this.e();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeH5EndCardView f29685a;

        public f(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f29685a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            try {
                Thread.sleep(300L);
            } catch (InterruptedException e2) {
                p0.b("CloseRunnable", e2.getMessage());
            }
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f29685a;
            if (mBridgeH5EndCardView == null || (handler = mBridgeH5EndCardView.f29661L) == null) {
                return;
            }
            handler.sendEmptyMessage(100);
        }
    }

    public class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeH5EndCardView f29687a;

        public g(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f29687a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f29687a;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f29678z) {
                return;
            }
            this.f29687a.f29678z = true;
            this.f29687a.f29672t = false;
            MBridgeH5EndCardView.this.reportRenderResult("timeout", 5);
            this.f29687a.notifyListener.a(127, "");
            p0.a(MBridgeBaseView.TAG, "notify TYPE_NOTIFY_SHOW_NATIVE_ENDCARD");
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeH5EndCardView f29689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29690b;

        public h(MBridgeH5EndCardView mBridgeH5EndCardView, int i7) {
            this.f29689a = mBridgeH5EndCardView;
            this.f29690b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f29689a;
            if (mBridgeH5EndCardView == null || mBridgeH5EndCardView.f29586b == null) {
                return;
            }
            try {
                if (mBridgeH5EndCardView.f29677y) {
                    p0.c(MBridgeBaseView.TAG, "insertEndCardReadyState hasInsertLoadEndCardReport true return");
                    return;
                }
                this.f29689a.f29677y = true;
                n nVar = new n("m_download_end", 12, (this.f29690b * 1000) + "", this.f29689a.f29586b.getendcard_url(), this.f29689a.f29586b.getId(), this.f29689a.unitId, "ready timeout", (z0.b(this.f29689a.f29586b.getendcard_url()) && this.f29689a.f29586b.getendcard_url().contains(".zip")) ? "1" : "2");
                try {
                    if (this.f29689a.f29586b.getAdType() == 287) {
                        nVar.a("3");
                    } else if (this.f29689a.f29586b.getAdType() == 94) {
                        nVar.a("1");
                    } else if (this.f29689a.f29586b.getAdType() == 42) {
                        nVar.a("2");
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                nVar.n(this.f29689a.f29586b.getRequestId());
                nVar.k(this.f29689a.f29586b.getCurrentLocalRid());
                nVar.o(this.f29689a.f29586b.getRequestIdNotice());
                nVar.a(this.f29689a.f29586b.getAdSpaceT());
                this.f29689a.isLoadSuccess();
            } catch (Throwable th) {
                p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    public class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeH5EndCardView f29691a;

        public i(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f29691a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f29691a;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.f29657G = true;
            }
        }
    }

    public class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeH5EndCardView f29693a;

        public j(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f29693a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f29693a;
            if (mBridgeH5EndCardView != null) {
                mBridgeH5EndCardView.H = true;
            }
        }
    }

    public class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MBridgeH5EndCardView f29695a;

        public k(MBridgeH5EndCardView mBridgeH5EndCardView) {
            this.f29695a = mBridgeH5EndCardView;
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeH5EndCardView mBridgeH5EndCardView = this.f29695a;
            if (mBridgeH5EndCardView != null) {
                if (!mBridgeH5EndCardView.f29658I) {
                    MBridgeH5EndCardView.this.setCloseVisible(0);
                }
                this.f29695a.f29654D = true;
            }
        }
    }

    public MBridgeH5EndCardView(Context context) {
        super(context);
        this.f29669q = false;
        this.f29670r = new Handler();
        this.f29672t = false;
        this.f29673u = false;
        this.f29674v = false;
        this.f29675w = 1;
        this.f29676x = 1;
        this.f29677y = false;
        this.f29678z = false;
        this.f29651A = 1;
        this.f29652B = 0L;
        this.f29653C = false;
        this.f29654D = false;
        this.f29655E = false;
        this.f29656F = false;
        this.f29657G = false;
        this.H = false;
        this.f29658I = false;
        this.f29659J = false;
        this.f29660K = "";
        this.f29661L = new a(Looper.getMainLooper());
        this.f29662M = false;
        this.f29663N = false;
        this.f29664O = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        int i7 = getResources().getConfiguration().orientation;
        String str = AdError.UNDEFINED_DOMAIN;
        if (i7 != 0) {
            if (i7 == 1) {
                str = "portrait";
            } else if (i7 == 2) {
                str = "landscape";
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, str);
            jSONObject.put("locked", "true");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        HashMap mapR = Z1.a.r("placementType", "Interstitial", "state", DataLoaderHelper.PRELOAD_DEFAULT_SCENE);
        mapR.put("viewable", "true");
        mapR.put("currentAppOrientation", jSONObject);
        if (getContext() instanceof Activity) {
            float fN = l0.n(getContext());
            float fM = l0.m(getContext());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f5 = displayMetrics.widthPixels;
            float f10 = displayMetrics.heightPixels;
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(this.f29668p, fN, fM);
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f29668p, f5, f10);
        }
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().b(this.f29668p, r7.getLeft(), this.f29668p.getTop(), this.f29668p.getWidth(), this.f29668p.getHeight());
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f29668p, r13.getLeft(), this.f29668p.getTop(), this.f29668p.getWidth(), this.f29668p.getHeight());
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f29668p, mapR);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f29668p, com.mbridge.msdk.mbsignalcommon.mraid.d.f26677f);
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f29668p);
    }

    public boolean canBackPress() {
        ImageView imageView = this.f29667o;
        return imageView != null && imageView.getVisibility() == 0;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void close() {
        try {
            onCloseViewClick();
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    public void excuteEndCardShowTask(int i7) {
        this.f29670r.postDelayed(new h(this, i7), i7 * 1000);
    }

    public void excuteTask() {
        if (this.f29674v || this.f29675w <= -1) {
            return;
        }
        this.f29670r.postDelayed(new k(this), this.f29675w * 1000);
    }

    public void executeEndCardShow(int i7) {
        this.f29670r.postDelayed(new g(this), i7 * 1000);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void expand(String str, boolean z3) {
    }

    public RelativeLayout.LayoutParams getContentLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public CampaignEx getMraidCampaign() {
        return this.f29586b;
    }

    public String getURL() {
        String endScreenUrl;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null) {
            this.f29653C = false;
            return null;
        }
        this.f29653C = true;
        if (campaignEx.isMraid()) {
            this.f29674v = false;
            String mraid = this.f29586b.getMraid();
            if (TextUtils.isEmpty(mraid)) {
                return this.f29586b.getEndScreenUrl();
            }
            File file = new File(mraid);
            try {
                if (file.exists() && file.isFile() && file.canRead()) {
                    endScreenUrl = "file:////" + mraid;
                } else {
                    endScreenUrl = this.f29586b.getEndScreenUrl();
                }
                return endScreenUrl;
            } catch (Throwable th) {
                if (!MBridgeConstans.DEBUG) {
                    return mraid;
                }
                th.printStackTrace();
                return mraid;
            }
        }
        String str = this.f29586b.getendcard_url();
        if (z0.a(str)) {
            this.f29674v = false;
            return this.f29586b.getEndScreenUrl();
        }
        this.f29674v = true;
        String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(str);
        if (!TextUtils.isEmpty(h5ResAddress)) {
            StringBuilder sbC = AbstractC4428f.c(h5ResAddress, "&native_adtype=");
            sbC.append(this.f29586b.getAdType());
            return sbC.toString();
        }
        try {
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.toLowerCase().endsWith(".zip")) {
                String endScreenUrl2 = this.f29586b.getEndScreenUrl();
                if (TextUtils.isEmpty(endScreenUrl2)) {
                    return null;
                }
                this.f29674v = false;
                excuteTask();
                return endScreenUrl2;
            }
        } catch (Throwable th2) {
            p0.b(MBridgeBaseView.TAG, th2.getMessage());
        }
        StringBuilder sbC2 = AbstractC4428f.c(str, "&native_adtype=");
        sbC2.append(this.f29586b.getAdType());
        return sbC2.toString();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void handlerPlayableException(String str) {
        if (this.f29673u) {
            return;
        }
        this.f29673u = true;
        this.f29672t = false;
        if (this.f29586b != null) {
            n nVar = new n();
            nVar.n(this.f29586b.getRequestId());
            nVar.o(this.f29586b.getRequestIdNotice());
            nVar.b(this.f29586b.getId());
            nVar.m(str);
            com.mbridge.msdk.foundation.same.report.g.a(nVar, this.f29585a.getApplicationContext(), this.unitId);
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_endcard_h5");
        if (h0.a(iFindLayout)) {
            View viewInflate = this.f29587c.inflate(iFindLayout, (ViewGroup) null);
            this.f29665m = viewInflate;
            try {
                this.f29589e = a(viewInflate);
            } catch (Exception unused) {
                this.f29589e = false;
            }
            addView(this.f29665m, getContentLayoutParams());
            d();
            j();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void install(CampaignEx campaignEx) {
    }

    public boolean isLoadSuccess() {
        return this.f29672t;
    }

    public boolean isPlayable() {
        return this.f29674v;
    }

    public void j() {
        if (this.f29589e) {
            setMatchParent();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.video.signal.h
    public void notifyCloseBtn(int i7) {
        if (i7 == 0) {
            this.f29655E = true;
        } else {
            if (i7 != 1) {
                return;
            }
            this.f29656F = true;
        }
    }

    public void onBackPress() {
        boolean z3;
        if (this.f29654D || (((z3 = this.f29655E) && this.f29656F) || (!(z3 || !this.f29657G || this.f29664O) || (!z3 && this.H && this.f29664O)))) {
            onCloseViewClick();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.mbridge.msdk.foundation.same.report.metrics.d] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.mbridge.msdk.foundation.entity.CampaignEx] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:18:0x0057). Please report as a decompilation issue!!! */
    public void onCloseViewClick() {
        Object objB = "";
        int i7 = 119;
        int i9 = 103;
        try {
            if (this.f29668p != null) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29668p, "onSystemDestory", "");
                new Thread(new f(this)).start();
            } else {
                this.notifyListener.a(103, "");
                this.notifyListener.a(119, "webview is null when closing webview");
            }
        } catch (Exception e2) {
            this.notifyListener.a(i9, objB);
            this.notifyListener.a(i7, "close webview exception" + e2.getMessage());
            p0.a(MBridgeBaseView.TAG, e2.getMessage());
        }
        try {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("type", 2);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000152", eVar);
            objB = com.mbridge.msdk.foundation.same.report.metrics.d.b();
            i7 = "2000134";
            i9 = this.f29586b;
            objB.a("2000134", i9);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onFinishRedirection(Campaign campaign, String str) {
        if (campaign == null) {
            return;
        }
        t0.a(campaign, this);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onRedirectionFailed(Campaign campaign, String str) {
        if (campaign == null) {
            return;
        }
        t0.a(campaign, this);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        orientation(configuration);
    }

    @Override // com.mbridge.msdk.out.BaseTrackingListener
    public void onStartRedirection(Campaign campaign, String str) {
        t0.b(campaign, this);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 != 0 || this.f29659J) {
            return;
        }
        this.f29659J = true;
        setFocusableInTouchMode(true);
        requestFocus();
        requestFocusFromTouch();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        if (z3) {
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(this.f29668p, "true");
        } else {
            com.mbridge.msdk.mbsignalcommon.mraid.a.a().c(this.f29668p, "false");
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void open(String str) {
        super.open(str);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void orientation(Configuration configuration) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (configuration.orientation == 2) {
                jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, "landscape");
            } else {
                jSONObject.put(AdUnitActivity.EXTRA_ORIENTATION, "portrait");
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) this.f29668p, AdUnitActivity.EXTRA_ORIENTATION, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        String url = getURL();
        if (!this.f29589e || this.f29586b == null || TextUtils.isEmpty(url) || this.f29668p == null) {
            reportRenderResult("PL URL IS NULL", 3);
            this.notifyListener.a(127, "");
            this.notifyListener.a(129, "");
        } else {
            this.f29652B = System.currentTimeMillis();
            try {
                reportRenderResult("start", 0);
            } catch (Exception unused) {
            }
            com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(this.f29586b);
            aVar.a(this.f29586b.getAppName());
            this.f29668p.setDownloadListener(aVar);
            this.f29668p.setCampaignId(this.f29586b.getId());
            this.f29668p.setTempTypeForMetrics(3);
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null) {
                this.f29668p.setCampaignEx(campaignEx);
            }
            setCloseVisible(8);
            this.f29668p.setApiManagerJSFactory(bVar);
            if (this.f29586b.isMraid()) {
                this.f29668p.setMraidObject(this);
            }
            boolean z3 = url.contains("wfr=1") || url.contains("wfl=1");
            a1.a(this.f29668p, this.f29586b.getLocalRequestId(), this.f29586b.getLocalAllowTrackClick());
            this.f29668p.setWebViewListener(new c(z3));
            if (TextUtils.isEmpty(this.f29586b.getMraid())) {
                h();
            }
            setHtmlSource(HTMLResourceManager.getInstance().getHtmlContentFromUrl(url));
            if (TextUtils.isEmpty(this.f29671s)) {
                this.f29668p.loadUrl(url);
            } else {
                this.f29668p.loadDataWithBaseURL(url, this.f29671s, "text/html", "UTF-8", null);
            }
        }
        this.f29664O = false;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void readyStatus(int i7) {
    }

    public void release() {
        Handler handler = this.f29670r;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f29670r = null;
        }
        Handler handler2 = this.f29661L;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f29661L = null;
        }
        this.f29666n.removeAllViews();
        this.f29668p.release();
        this.f29668p = null;
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void reportOpen(String str) {
        CampaignEx mraidCampaign = getMraidCampaign();
        if (mraidCampaign != null) {
            new com.mbridge.msdk.foundation.same.report.h(getContext()).a(mraidCampaign.getRequestId(), mraidCampaign.getRequestIdNotice(), mraidCampaign.getId(), this.unitId, str, this.f29586b.isBidCampaign());
        }
    }

    public void reportRenderResult(String str, int i7) {
        if (this.f29586b == null || this.f29673u) {
            return;
        }
        n nVar = new n();
        nVar.n(this.f29586b.getRequestId());
        nVar.o(this.f29586b.getRequestIdNotice());
        nVar.b(this.f29586b.getId());
        nVar.d(i7);
        nVar.e(String.valueOf(System.currentTimeMillis() - this.f29652B));
        nVar.m(str);
        String str2 = "2";
        if (this.f29586b.getAdType() == 287) {
            nVar.a("3");
        } else if (this.f29586b.getAdType() == 94) {
            nVar.a("1");
        } else if (this.f29586b.getAdType() == 42) {
            nVar.a("2");
        }
        if (this.f29586b.isMraid()) {
            nVar.b(n.f25357N);
        } else {
            nVar.g(this.f29586b.getendcard_url());
            if (z0.b(this.f29586b.getendcard_url()) && this.f29586b.getendcard_url().contains(".zip")) {
                str2 = "1";
            }
            nVar.f(str2);
            nVar.b(n.f25358O);
        }
        com.mbridge.msdk.foundation.same.report.g.b(nVar, this.unitId, this.f29586b);
    }

    public void setCloseDelayShowTime(int i7) {
        this.f29675w = i7;
    }

    public void setCloseVisible(int i7) {
        if (this.f29589e) {
            this.f29667o.setVisibility(i7);
        }
    }

    public void setCloseVisibleForMraid(int i7) {
        if (this.f29589e) {
            this.f29658I = true;
            if (i7 == 4) {
                this.f29667o.setImageDrawable(new ColorDrawable(16711680));
            } else {
                this.f29667o.setImageResource(findDrawable("mbridge_reward_close"));
            }
            this.f29667o.setVisibility(0);
        }
    }

    public void setError(boolean z3) {
        this.f29673u = z3;
    }

    public void setHtmlSource(String str) {
        this.f29671s = str;
    }

    public void setLoadPlayable(boolean z3) {
        this.f29664O = z3;
    }

    public void setNotchValue(String str, int i7, int i9, int i10, int i11) {
        if (!TextUtils.isEmpty(str)) {
            this.f29660K = str;
        }
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx == null || campaignEx.getAdSpaceT() == 2) {
            return;
        }
        p0.b(MBridgeBaseView.TAG, "NOTCH H5ENDCARD ".concat(String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i7), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11))));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f29667o.getLayoutParams();
        int iA = u0.a(getContext(), 20.0f);
        layoutParams.setMargins(i7 + iA, i10 + iA, i9 + iA, i11 + iA);
        this.f29667o.setLayoutParams(layoutParams);
    }

    public void setPlayCloseBtnTm(int i7) {
        this.f29676x = i7;
    }

    public void setUnitId(String str) {
        this.unitId = str;
    }

    public void startCounterEndCardShowTimer() {
        try {
            String str = this.f29586b.getendcard_url();
            if (z0.b(str) && str.contains("wfl=1")) {
                String[] strArrSplit = str.split("&");
                int iA = 15;
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        if (z0.b(str2) && str2.contains("timeout") && str2.split("=") != null && str2.split("=").length > 0) {
                            iA = u0.a((Object) str2.split("=")[1]);
                        }
                    }
                }
                executeEndCardShow(iA);
            }
        } catch (Throwable th) {
            p0.a(MBridgeBaseView.TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.video.signal.h
    public void toggleCloseBtn(int i7) {
        int visibility = this.f29667o.getVisibility();
        if (i7 == 1) {
            this.f29654D = true;
            visibility = 0;
        } else if (i7 == 2) {
            this.f29654D = false;
            if (this.f29664O) {
                g();
            } else {
                f();
            }
            visibility = 8;
        }
        setCloseVisible(visibility);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff, com.mbridge.msdk.mbsignalcommon.mraid.b
    public void useCustomClose(boolean z3) {
        try {
            setCloseVisibleForMraid(z3 ? 4 : 0);
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }

    public void volumeChange(double d9) {
        com.mbridge.msdk.mbsignalcommon.mraid.a.a().a(this.f29668p, d9);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeH5EndCardViewDiff
    public void webviewshow() {
        WindVaneWebView windVaneWebView = this.f29668p;
        if (windVaneWebView != null) {
            windVaneWebView.post(new d());
        }
    }

    private void f() {
        if (this.f29662M || this.f29655E) {
            return;
        }
        this.f29662M = true;
        int i7 = this.f29675w;
        if (i7 == 0) {
            this.f29657G = true;
            return;
        }
        this.f29657G = false;
        if (i7 > -1) {
            this.f29670r.postDelayed(new i(this), this.f29675w * 1000);
        }
    }

    private void g() {
        if (this.f29663N || this.f29655E) {
            return;
        }
        this.f29663N = true;
        int i7 = this.f29676x;
        if (i7 == 0) {
            this.H = true;
            return;
        }
        this.H = false;
        if (i7 > -1) {
            this.f29670r.postDelayed(new j(this), this.f29676x * 1000);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h() {
        /*
            r7 = this;
            java.lang.String r0 = "wfr=1"
            java.lang.String r1 = "="
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3b
            r7.f29652B = r2     // Catch: java.lang.Throwable -> L3b
            com.mbridge.msdk.foundation.entity.CampaignEx r2 = r7.f29586b     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = r2.getendcard_url()     // Catch: java.lang.Throwable -> L3b
            com.mbridge.msdk.videocommon.setting.b r3 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch: java.lang.Throwable -> L3b
            com.mbridge.msdk.foundation.controller.c r4 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = r4.b()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r5 = r7.unitId     // Catch: java.lang.Throwable -> L3b
            com.mbridge.msdk.videocommon.setting.c r3 = r3.c(r4, r5)     // Catch: java.lang.Throwable -> L3b
            boolean r4 = r7.f29674v     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto La1
            boolean r4 = com.mbridge.msdk.foundation.tools.z0.b(r2)     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto La1
            boolean r4 = r2.contains(r0)     // Catch: java.lang.Throwable -> L3b
            if (r4 != 0) goto L3d
            if (r3 == 0) goto La1
            int r4 = r3.v()     // Catch: java.lang.Throwable -> L3b
            if (r4 <= 0) goto La1
            goto L3d
        L3b:
            r0 = move-exception
            goto L98
        L3d:
            boolean r0 = r2.contains(r0)     // Catch: java.lang.Throwable -> L3b
            r4 = 20
            if (r0 == 0) goto L80
            java.lang.String r0 = "&"
            java.lang.String[] r0 = r2.split(r0)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L8d
            int r2 = r0.length     // Catch: java.lang.Throwable -> L3b
            if (r2 <= 0) goto L8d
            int r2 = r0.length     // Catch: java.lang.Throwable -> L3b
            r3 = 0
        L52:
            if (r3 >= r2) goto L8d
            r5 = r0[r3]     // Catch: java.lang.Throwable -> L3b
            boolean r6 = com.mbridge.msdk.foundation.tools.z0.b(r5)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L7d
            java.lang.String r6 = "to"
            boolean r6 = r5.contains(r6)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L7d
            java.lang.String[] r6 = r5.split(r1)     // Catch: java.lang.Throwable -> L3b
            if (r6 == 0) goto L7d
            java.lang.String[] r6 = r5.split(r1)     // Catch: java.lang.Throwable -> L3b
            int r6 = r6.length     // Catch: java.lang.Throwable -> L3b
            if (r6 <= 0) goto L7d
            java.lang.String[] r0 = r5.split(r1)     // Catch: java.lang.Throwable -> L3b
            r1 = 1
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L3b
            int r0 = com.mbridge.msdk.foundation.tools.u0.a(r0)     // Catch: java.lang.Throwable -> L3b
            goto L8e
        L7d:
            int r3 = r3 + 1
            goto L52
        L80:
            if (r3 == 0) goto L8d
            int r0 = r3.v()     // Catch: java.lang.Throwable -> L3b
            if (r0 <= 0) goto L8d
            int r0 = r3.v()     // Catch: java.lang.Throwable -> L3b
            goto L8e
        L8d:
            r0 = r4
        L8e:
            if (r0 < 0) goto L94
            r7.excuteEndCardShowTask(r0)     // Catch: java.lang.Throwable -> L3b
            goto La1
        L94:
            r7.excuteEndCardShowTask(r4)     // Catch: java.lang.Throwable -> L3b
            goto La1
        L98:
            java.lang.String r1 = r0.getMessage()
            java.lang.String r2 = "MBridgeBaseView"
            com.mbridge.msdk.foundation.tools.p0.b(r2, r1, r0)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeH5EndCardView.h():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            CampaignEx campaignEx = this.f29586b;
            if (campaignEx != null) {
                campaignEx.setCampaignUnitId(this.unitId);
                com.mbridge.msdk.foundation.feedback.b.b().d(this.unitId + "_1");
                com.mbridge.msdk.foundation.feedback.b.b().a(this.unitId + "_2", this.f29586b);
            }
            CampaignEx campaignEx2 = this.f29586b;
            if (campaignEx2 == null || !campaignEx2.isMraid()) {
                return;
            }
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            imageView.setBackgroundResource(h0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "mbridge_reward_notice", "drawable"));
            ImageView imageView2 = this.f29667o;
            RelativeLayout.LayoutParams layoutParams = imageView2 != null ? (RelativeLayout.LayoutParams) imageView2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f), u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f));
            layoutParams2.addRule(9);
            layoutParams2.addRule(10);
            if (layoutParams != null) {
                layoutParams2.leftMargin = layoutParams.rightMargin;
                layoutParams2.topMargin = layoutParams.topMargin;
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
            } else {
                layoutParams2.leftMargin = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f);
                layoutParams2.topMargin = u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f);
            }
            addView(imageView, layoutParams2);
            u0.a(4, imageView, this.f29586b, com.mbridge.msdk.foundation.controller.c.m().d(), false, new e());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void d() {
        super.d();
        if (this.f29589e) {
            this.f29667o.setOnClickListener(new b());
        }
    }

    private boolean a(View view) {
        this.f29667o = (ImageView) view.findViewById(findID("mbridge_windwv_close"));
        this.f29666n = (RelativeLayout) view.findViewById(findID("mbridge_windwv_content_rl"));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext());
        this.f29668p = windVaneWebView;
        CampaignEx campaignEx = this.f29586b;
        if (campaignEx != null) {
            windVaneWebView.setLocalRequestId(campaignEx.getCurrentLocalRid());
        }
        this.f29668p.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f29666n.addView(this.f29668p);
        return isNotNULL(this.f29667o, this.f29668p);
    }

    public class e implements com.mbridge.msdk.foundation.feedback.a {
        public e() {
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
                p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.f29668p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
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
                p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.f29668p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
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
                p0.b(MBridgeBaseView.TAG, th.getMessage(), th);
                string = "";
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a((WebView) MBridgeH5EndCardView.this.f29668p, "onFeedbackAlertStatusNotify", Base64.encodeToString(string.getBytes(), 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:6|7|(1:14)(1:11)|15|(1:17)(2:18|(1:20)(8:22|23|50|24|(1:26)(2:29|(1:31)(2:32|(1:34)))|49|37|(1:55)(4:41|(1:43)(1:44)|45|56)))|21|23|50|24|(0)(0)|49|37|(2:39|55)(1:54)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088 A[Catch: all -> 0x002a, NullPointerException -> 0x008e, TryCatch #0 {NullPointerException -> 0x008e, blocks: (B:24:0x007e, B:26:0x0088, B:29:0x0090, B:31:0x009a, B:32:0x009e, B:34:0x00a8), top: B:50:0x007e, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090 A[Catch: all -> 0x002a, NullPointerException -> 0x008e, TryCatch #0 {NullPointerException -> 0x008e, blocks: (B:24:0x007e, B:26:0x0088, B:29:0x0090, B:31:0x009a, B:32:0x009e, B:34:0x00a8), top: B:50:0x007e, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r18, boolean r20) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeH5EndCardView.a(long, boolean):void");
    }

    public MBridgeH5EndCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29669q = false;
        this.f29670r = new Handler();
        this.f29672t = false;
        this.f29673u = false;
        this.f29674v = false;
        this.f29675w = 1;
        this.f29676x = 1;
        this.f29677y = false;
        this.f29678z = false;
        this.f29651A = 1;
        this.f29652B = 0L;
        this.f29653C = false;
        this.f29654D = false;
        this.f29655E = false;
        this.f29656F = false;
        this.f29657G = false;
        this.H = false;
        this.f29658I = false;
        this.f29659J = false;
        this.f29660K = "";
        this.f29661L = new a(Looper.getMainLooper());
        this.f29662M = false;
        this.f29663N = false;
        this.f29664O = false;
    }

    public class c extends com.mbridge.msdk.mbsignalcommon.listener.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f29681a;

        public c(boolean z3) {
            this.f29681a = z3;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, String str) {
            super.a(webView, str);
            MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
            if (mBridgeH5EndCardView.f29673u) {
                return;
            }
            mBridgeH5EndCardView.f29672t = true;
            mBridgeH5EndCardView.notifyListener.a(100, "");
            if (MBridgeH5EndCardView.this.f29586b != null) {
                n nVar = new n();
                nVar.n(MBridgeH5EndCardView.this.f29586b.getRequestId());
                nVar.o(MBridgeH5EndCardView.this.f29586b.getRequestIdNotice());
                nVar.b(MBridgeH5EndCardView.this.f29586b.getId());
                nVar.d(1);
                nVar.e(String.valueOf(System.currentTimeMillis() - MBridgeH5EndCardView.this.f29652B));
                nVar.m("onPageFinished");
                String str2 = "2";
                if (MBridgeH5EndCardView.this.f29586b.getAdType() == 287) {
                    nVar.a("3");
                } else if (MBridgeH5EndCardView.this.f29586b.getAdType() == 94) {
                    nVar.a("1");
                } else if (MBridgeH5EndCardView.this.f29586b.getAdType() == 42) {
                    nVar.a("2");
                }
                if (MBridgeH5EndCardView.this.f29586b.isMraid()) {
                    nVar.b(n.f25357N);
                } else {
                    nVar.g(MBridgeH5EndCardView.this.f29586b.getendcard_url());
                    if (z0.b(MBridgeH5EndCardView.this.f29586b.getendcard_url()) && MBridgeH5EndCardView.this.f29586b.getendcard_url().contains(".zip")) {
                        str2 = "1";
                    }
                    nVar.f(str2);
                    nVar.b(n.f25358O);
                }
                MBridgeH5EndCardView mBridgeH5EndCardView2 = MBridgeH5EndCardView.this;
                com.mbridge.msdk.foundation.same.report.g.b(nVar, mBridgeH5EndCardView2.unitId, mBridgeH5EndCardView2.f29586b);
            }
            MBridgeH5EndCardView.this.notifyListener.a(120, "");
            if (this.f29681a) {
                return;
            }
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("type", 3);
                eVar.a("result", 1);
                com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", MBridgeH5EndCardView.this.f29586b, eVar);
            } catch (Throwable th) {
                p0.b("WindVaneWebView", th.getMessage());
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void b(WebView webView, int i7) {
            super.b(webView, i7);
            MBridgeH5EndCardView.this.f29651A = i7;
            if (MBridgeH5EndCardView.this.f29678z) {
                return;
            }
            MBridgeH5EndCardView.this.f29678z = true;
            if (i7 == 1) {
                MBridgeH5EndCardView.this.reportRenderResult("success", 4);
            } else {
                MBridgeH5EndCardView.this.notifyListener.a(127, "");
                MBridgeH5EndCardView.this.reportRenderResult("failed", 6);
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7, String str, String str2) {
            super.a(webView, i7, str, str2);
            MBridgeH5EndCardView mBridgeH5EndCardView = MBridgeH5EndCardView.this;
            if (mBridgeH5EndCardView.f29673u) {
                return;
            }
            mBridgeH5EndCardView.notifyListener.a(118, "onReceivedError " + i7 + str);
            MBridgeH5EndCardView.this.reportRenderResult(str, 3);
            MBridgeH5EndCardView.this.notifyListener.a(127, "");
            MBridgeH5EndCardView.this.notifyListener.a(129, "");
            MBridgeH5EndCardView.this.f29673u = true;
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView, int i7) {
            super.a(webView, i7);
            StringBuilder sbQ = AbstractC3879d.q(i7, "h5EncardView readyStatus:", "- isError");
            sbQ.append(MBridgeH5EndCardView.this.f29673u);
            p0.c("WindVaneWebView", sbQ.toString());
            MBridgeH5EndCardView.this.f29651A = i7;
            if (!MBridgeH5EndCardView.this.f29673u) {
                MBridgeH5EndCardView.this.a(System.currentTimeMillis() - MBridgeH5EndCardView.this.f29652B, false);
            }
            if (this.f29681a) {
                try {
                    com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                    eVar.a("type", 3);
                    eVar.a("result", Integer.valueOf(i7));
                    com.mbridge.msdk.foundation.same.report.metrics.d.b().a("2000155", MBridgeH5EndCardView.this.f29586b, eVar);
                } catch (Throwable th) {
                    p0.b("WindVaneWebView", th.getMessage());
                }
            }
        }

        @Override // com.mbridge.msdk.mbsignalcommon.listener.b, com.mbridge.msdk.mbsignalcommon.windvane.c
        public void a(WebView webView) {
            super.a(webView);
            MBridgeH5EndCardView.this.setCloseVisible(0);
        }
    }

    private static void a(n nVar, CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.videocommon.setting.c cVarC = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.m().b(), campaignEx.getCampaignUnitId());
            if (cVarC != null) {
                nVar.s(cVarC.x());
            }
            com.mbridge.msdk.videocommon.setting.a aVarC = com.mbridge.msdk.videocommon.setting.b.b().c();
            if (aVarC != null) {
                nVar.r(aVarC.f());
            }
        } catch (Exception e2) {
            p0.b(MBridgeBaseView.TAG, e2.getMessage());
        }
    }
}
