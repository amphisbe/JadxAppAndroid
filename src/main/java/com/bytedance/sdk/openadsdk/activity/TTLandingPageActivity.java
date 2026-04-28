package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.GEA;
import com.bytedance.sdk.openadsdk.common.QgL;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.bzE;
import com.bytedance.sdk.openadsdk.common.cMH;
import com.bytedance.sdk.openadsdk.core.Dvk;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.pc.par;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.JEb;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.blP;
import com.bytedance.sdk.openadsdk.utils.bzE;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class TTLandingPageActivity extends TTBaseLandingPageActivity {
    private com.bytedance.sdk.openadsdk.core.widget.ZAy.ys Dvk;
    private String GEA;
    private com.bytedance.sdk.component.JEb.HFI HFI;
    private TextView JEb;
    TTAdDislikeToast JXf;
    private ms NJ;
    private boolean OB;
    private Button QgL;
    private QgL RMZ;
    private com.bytedance.sdk.openadsdk.common.pc SEt;
    private com.bytedance.sdk.openadsdk.core.ys.HFI TH;
    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI VN;
    private String YF;
    com.bytedance.sdk.openadsdk.pc.QgL ZAy;
    private int Ztl;
    private hjQ blP;
    private String bzE;
    private Context cMH;
    GEA ed;
    private boolean gp;
    private String hjQ;
    private bzE ms;
    private String nZD;
    private com.bytedance.sdk.openadsdk.common.bzE par;
    private ImageView qQ;
    private HFI.ZAy uBq;
    private int uH;
    private int uLe;
    private ILoader ycf;
    private final AtomicBoolean lw = new AtomicBoolean(true);
    private final AtomicInteger zJF = new AtomicInteger(0);
    private final AtomicInteger Vgq = new AtomicInteger(0);
    private final AtomicInteger lU = new AtomicInteger(0);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final AtomicBoolean f18351pc = new AtomicBoolean(false);
    final AtomicBoolean ys = new AtomicBoolean(false);
    private String pOH = "ダウンロード";

    public static class JXf implements View.OnTouchListener {
        private final WeakReference<com.bytedance.sdk.openadsdk.pc.QgL> ZAy;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.pc> ed;

        public JXf(com.bytedance.sdk.openadsdk.pc.QgL qgL, com.bytedance.sdk.openadsdk.common.pc pcVar) {
            this.ZAy = new WeakReference<>(qgL);
            this.ed = new WeakReference<>(pcVar);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ZAy.get();
            if (qgL != null) {
                qgL.ZAy(motionEvent);
            }
            com.bytedance.sdk.openadsdk.common.pc pcVar = this.ed.get();
            if (pcVar == null) {
                return false;
            }
            pcVar.ZAy(motionEvent);
            return false;
        }
    }

    public static class ZAy implements par {
        private final String JXf;
        private final int ZAy;
        private final hjQ ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final WeakReference<TTLandingPageActivity> f18352pc;

        public ZAy(int i7, hjQ hjq, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.ZAy = i7;
            this.ed = hjq;
            this.JXf = str;
            this.f18352pc = new WeakReference<>(tTLandingPageActivity);
        }

        @Override // com.bytedance.sdk.openadsdk.pc.par
        public void ZAy(int i7) {
            TTLandingPageActivity tTLandingPageActivity = this.f18352pc.get();
            if (tTLandingPageActivity != null) {
                JXf.ZAy.ZAy(this.ZAy, tTLandingPageActivity.Vgq.get(), tTLandingPageActivity.lU.get(), tTLandingPageActivity.zJF.get() - tTLandingPageActivity.lU.get(), this.ed, this.JXf, i7);
            }
        }
    }

    public static class ed implements View.OnScrollChangeListener {
        private final WeakReference<com.bytedance.sdk.openadsdk.pc.QgL> ZAy;

        public ed(com.bytedance.sdk.openadsdk.pc.QgL qgL) {
            this.ZAy = new WeakReference<>(qgL);
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i7, int i9, int i10, int i11) {
            com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ZAy.get();
            if (qgL != null) {
                qgL.ed(i9);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean ZAy() {
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        JEb();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        ys();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ZAy(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.bzE.ys()) {
            finish();
            return;
        }
        try {
            uLe.ed(this);
        } catch (Throwable unused) {
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intent intent = getIntent();
        if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
            this.OB = intent.getBooleanExtra("only_loading", false);
        } else {
            hjQ hjqZAy = uH.ZAy().ZAy(uH.ZAy(intent));
            this.blP = hjqZAy;
            if (hjqZAy != null) {
                this.OB = hjqZAy.par();
            }
        }
        try {
            setContentView(pc());
            this.nZD = "";
            ed(4);
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.blP = com.bytedance.sdk.openadsdk.core.ed.ZAy(new JSONObject(stringExtra));
                    } catch (Exception e2) {
                        VN.ZAy("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e2);
                    }
                }
                this.nZD = intent.getStringExtra("url");
                this.YF = intent.getStringExtra("event_tag");
                this.uLe = intent.getIntExtra("source", -1);
                this.bzE = intent.getStringExtra("adid");
                this.GEA = intent.getStringExtra("log_extra");
                this.hjQ = intent.getStringExtra("gecko_id");
            } else {
                hjQ hjq = this.blP;
                if (hjq != null) {
                    this.bzE = hjq.dsM();
                    this.GEA = this.blP.ae();
                    this.hjQ = this.blP.HhT();
                    this.nZD = this.blP.CjQ();
                    this.uLe = this.blP.cMH();
                    this.YF = this.blP.JEb();
                }
            }
            if (this.blP == null) {
                finish();
                return;
            }
            qQ();
            if (!TextUtils.isEmpty(this.hjQ)) {
                this.ycf = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ed();
                int iZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.ycf, this.hjQ);
                this.uH = iZAy;
                this.Ztl = iZAy > 0 ? 2 : 0;
            }
            this.cMH = this;
            if (this.HFI != null) {
                com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(this).ZAy(false).ed(false).ZAy(this.HFI.getWebView());
            }
            com.bytedance.sdk.component.JEb.HFI hfi = this.HFI;
            if (hfi != null && hfi.getWebView() != null) {
                com.bytedance.sdk.openadsdk.pc.QgL qgLEd = new com.bytedance.sdk.openadsdk.pc.QgL(this.blP, this.HFI.getWebView(), new ZAy(this.uH, this.blP, "landingpage", this), this.Ztl).ed(true);
                this.ZAy = qgLEd;
                this.uBq = qgLEd.ZAy;
                this.SEt = pOH.ZAy(this.blP, this.HFI, this.cMH, this.YF);
            }
            CjQ();
            com.bytedance.sdk.component.JEb.HFI hfi2 = this.HFI;
            if (hfi2 != null) {
                hfi2.setLandingPage(true);
                this.HFI.setTag("landingpage");
                this.HFI.setMaterialMeta(this.blP.mqH());
            }
            com.bytedance.sdk.openadsdk.core.widget.ZAy.ys ysVar = new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(this.cMH, this.NJ, this.bzE, this.SEt, this.ZAy, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.TH != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.TH.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.RMZ != null) {
                        TTLandingPageActivity.this.RMZ.ed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.hjQ)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.zJF.incrementAndGet();
                        WebResourceResponseModel webResourceResponseModelZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(TTLandingPageActivity.this.ycf, TTLandingPageActivity.this.hjQ, str);
                        if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.lU.incrementAndGet();
                            return webResourceResponseModelZAy.getWebResourceResponse();
                        }
                        if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getMsg() == 2) {
                            TTLandingPageActivity.this.Vgq.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(webView, str);
                    } catch (Throwable th) {
                        VN.ZAy("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.Dvk = ysVar;
            ysVar.ZAy(this.blP);
            this.Dvk.ZAy("landingpage");
            com.bytedance.sdk.component.JEb.HFI hfi3 = this.HFI;
            if (hfi3 != null) {
                hfi3.setWebViewClient(this.Dvk);
                com.bytedance.sdk.component.JEb.HFI hfi4 = this.HFI;
                if (hfi4 != null) {
                    hfi4.setUserAgentString(blP.ZAy(hfi4.getWebView(), 7502));
                }
                com.bytedance.sdk.component.JEb.HFI hfi5 = this.HFI;
                if (hfi5 != null) {
                    hfi5.setMixedContentMode(0);
                }
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.blP, "landingpage", this.Ztl);
            com.bytedance.sdk.component.JEb.HFI hfi6 = this.HFI;
            if (hfi6 != null) {
                nZD.ZAy(hfi6, this.nZD);
                this.HFI.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.NJ, this.ZAy, this.SEt) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i7) {
                        super.onProgressChanged(webView, i7);
                        if (TTLandingPageActivity.this.RMZ != null) {
                            TTLandingPageActivity.this.RMZ.ZAy(i7);
                        }
                        if (TTLandingPageActivity.this.TH == null || TTLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        if (i7 == 100 && TTLandingPageActivity.this.TH.isShown()) {
                            TTLandingPageActivity.this.TH.setVisibility(8);
                        } else {
                            TTLandingPageActivity.this.TH.setProgress(i7);
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView, String str) {
                        super.onReceivedTitle(webView, str);
                        if (TTLandingPageActivity.this.JEb != null) {
                            TextView textView = TTLandingPageActivity.this.JEb;
                            if (TextUtils.isEmpty(str)) {
                                str = com.bytedance.sdk.component.utils.hjQ.ZAy(TTLandingPageActivity.this, "tt_web_title_default");
                            }
                            textView.setText(str);
                        }
                    }
                });
                if (this.HFI.getWebView() != null) {
                    this.HFI.getWebView().setOnScrollChangeListener(new ed(this.ZAy));
                    this.HFI.getWebView().setOnTouchListener(new JXf(this.ZAy, this.SEt));
                }
                this.HFI.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                    @Override // android.webkit.DownloadListener
                    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        if (TTLandingPageActivity.this.VN != null) {
                            TTLandingPageActivity.this.VN.JXf(TTLandingPageActivity.this.blP);
                        }
                    }
                });
            }
            ys();
            bzE bzeZAy = com.bytedance.sdk.openadsdk.utils.JEb.ZAy(this, new JEb.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // com.bytedance.sdk.openadsdk.utils.JEb.ZAy
                public View ZAy() {
                    return TTLandingPageActivity.this.qQ;
                }

                @Override // com.bytedance.sdk.openadsdk.utils.JEb.ZAy
                public void ed() {
                }
            });
            this.ms = bzeZAy;
            bzeZAy.ZAy(0L);
            JXf.ZAy.ZAy(SystemClock.elapsedRealtime() - jElapsedRealtime, this.blP, "landingpage", this.ycf, this.hjQ);
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.JEb.HFI hfi;
        super.onDestroy();
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ZAy;
        if (qgL != null && (hfi = this.HFI) != null) {
            qgL.ZAy(hfi);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.JEb.HFI hfi2 = this.HFI;
        if (hfi2 != null) {
            Dvk.ZAy(hfi2.getWebView());
        }
        this.HFI = null;
        ms msVar = this.NJ;
        if (msVar != null) {
            msVar.QgL();
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL2 = this.ZAy;
        if (qgL2 != null) {
            qgL2.pc(true);
        }
        if (!TextUtils.isEmpty(this.hjQ)) {
            JXf.ZAy.ZAy(this.lU.get(), this.zJF.get(), this.blP);
        }
        com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.ycf);
        bzE bze = this.ms;
        if (bze != null) {
            bze.JXf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        bzE bze = this.ms;
        if (bze != null) {
            bze.ed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ms msVar = this.NJ;
        if (msVar != null) {
            msVar.par();
        }
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ZAy;
        if (qgL != null) {
            qgL.qQ();
        }
        if (!this.gp) {
            this.gp = true;
            ZAy(4);
        }
        bzE bze = this.ms;
        if (bze != null) {
            bze.ZAy();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, this.blP);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.pc.QgL qgL = this.ZAy;
        if (qgL != null) {
            qgL.CjQ();
        }
    }

    private void CjQ() {
        ms msVar = new ms(this);
        this.NJ = msVar;
        msVar.ed(this.HFI).JXf(this.bzE).pc(this.GEA).ZAy(this.blP).ed(this.uLe).ZAy(this.blP.ocr()).ys(this.blP.yt()).ZAy(this.HFI).ed("landingpage");
    }

    private String HFI() {
        hjQ hjq = this.blP;
        if (hjq != null && !TextUtils.isEmpty(hjq.sl())) {
            this.pOH = this.blP.sl();
        }
        return this.pOH;
    }

    private void JEb() {
        if (cMH() && !this.lw.getAndSet(true)) {
            par();
            ed(0);
        } else {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                VN.JXf("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        }
    }

    private void QgL() {
        try {
            if (this.ed == null) {
                GEA gea = new GEA(this.cMH, this.blP);
                this.ed = gea;
                gea.setDislikeSource("landing_page");
                this.ed.setCallback(new GEA.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ZAy(View view) {
                        TTLandingPageActivity.this.f18351pc.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ed(View view) {
                        TTLandingPageActivity.this.f18351pc.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.GEA.ZAy
                    public void ZAy(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.ys.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.ys.set(true);
                        TTLandingPageActivity.this.bzE();
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.ed);
            if (this.JXf == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.cMH);
                this.JXf = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    private void TH() {
        TTAdDislikeToast tTAdDislikeToast = this.JXf;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bzE() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.JXf) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cMH() {
        return !TextUtils.isEmpty(this.nZD) && this.nZD.contains("__luban_sdk");
    }

    private void par() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.NJ.ZAy("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private View pc() {
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        if (Build.VERSION.SDK_INT >= 35) {
            jXf.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(this);
        ysVar.setOrientation(1);
        jXf.addView(ysVar, new FrameLayout.LayoutParams(-1, -1));
        View bze = new com.bytedance.sdk.openadsdk.common.bzE(this, new bzE.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.common.bzE.ZAy
            public View ZAy(Context context) {
                return new cMH(context);
            }
        });
        bze.setId(NJ.gon);
        ysVar.addView(bze, new LinearLayout.LayoutParams(-1, DZJ.ed(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        ysVar.addView(jXf2, layoutParams);
        com.bytedance.sdk.component.JEb.HFI hfi = new com.bytedance.sdk.component.JEb.HFI(this);
        hfi.setId(NJ.Zv);
        jXf2.addView(hfi, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.common.bzE bze2 = new com.bytedance.sdk.openadsdk.common.bzE(this, new bzE.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.common.bzE.ZAy
            public View ZAy(Context context) {
                return new com.bytedance.sdk.openadsdk.common.qQ(context);
            }
        });
        bze2.setId(NJ.bkN);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        jXf2.addView(bze2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.ys.HFI hfi2 = new com.bytedance.sdk.openadsdk.core.ys.HFI(this, null, R.style.Widget.ProgressBar.Horizontal);
        hfi2.setId(NJ.f18684Ka);
        hfi2.setProgress(1);
        hfi2.setVisibility(8);
        hfi2.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, DZJ.ed(this, 3.0f));
        layoutParams3.gravity = 49;
        jXf2.addView(hfi2, layoutParams3);
        QgL qgL = new QgL(this);
        qgL.setOnlyLoading(this.OB);
        qgL.setId(520093721);
        jXf.addView(qgL, new FrameLayout.LayoutParams(-1, -1));
        return jXf;
    }

    private void qQ() {
        com.bytedance.sdk.component.JEb.HFI hfi = (com.bytedance.sdk.component.JEb.HFI) findViewById(NJ.Zv);
        this.HFI = hfi;
        pOH.ZAy(this.blP, hfi);
        this.par = (com.bytedance.sdk.openadsdk.common.bzE) findViewById(NJ.bkN);
        com.bytedance.sdk.openadsdk.common.bzE bze = (com.bytedance.sdk.openadsdk.common.bzE) findViewById(NJ.gon);
        QgL qgL = (QgL) findViewById(520093721);
        this.RMZ = qgL;
        if (qgL != null) {
            qgL.ZAy(this.blP);
            this.RMZ.ZAy();
        }
        if (bze != null) {
            bze.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.HFI != null) {
                        if (TTLandingPageActivity.this.uBq != null) {
                            TTLandingPageActivity.this.uBq.ZAy();
                        }
                        if (TTLandingPageActivity.this.HFI.JEb()) {
                            TTLandingPageActivity.this.HFI.cMH();
                        } else if (TTLandingPageActivity.this.cMH()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.qQ = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.JEb = (TextView) findViewById(NJ.pNG);
        com.bytedance.sdk.openadsdk.core.ys.HFI hfi2 = (com.bytedance.sdk.openadsdk.core.ys.HFI) findViewById(NJ.f18684Ka);
        this.TH = hfi2;
        if (hfi2 != null) {
            hfi2.setVisibility(0);
        }
        View viewFindViewById = findViewById(NJ.qzz);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTLandingPageActivity.this.JXf();
                }
            });
        }
    }

    private void ys() {
        hjQ hjq = this.blP;
        if (hjq == null || hjq.Ds() != 4) {
            return;
        }
        com.bytedance.sdk.openadsdk.common.bzE bze = this.par;
        if (bze != null) {
            bze.setVisibility(0);
        }
        Button button = (Button) findViewById(NJ.igG);
        this.QgL = button;
        if (button != null) {
            ZAy(HFI());
            if (this.VN == null) {
                this.VN = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this, TextUtils.isEmpty(this.YF) ? pOH.ed(this.uLe) : this.YF);
            }
            com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.core.ed.ZAy(this, this.blP, this.YF, this.uLe);
            zAy.ZAy(false);
            this.QgL.setOnClickListener(zAy);
            this.QgL.setOnTouchListener(zAy);
            zAy.JXf(true);
            zAy.ZAy(this.VN);
        }
    }

    public void JXf() {
        if (isFinishing()) {
            return;
        }
        if (this.ys.get()) {
            TH();
            return;
        }
        if (this.ed == null) {
            QgL();
        }
        GEA gea = this.ed;
        if (gea != null) {
            gea.ZAy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void ed() {
        JEb();
    }

    private void ZAy(int i7) {
        int i9;
        if (i7 == 1 || (i9 = Build.VERSION.SDK_INT) == 26) {
            return;
        }
        if (i9 == 27) {
            try {
                setRequestedOrientation(i7);
            } catch (Throwable unused) {
            }
        } else {
            setRequestedOrientation(i7);
        }
    }

    private void ed(final int i7) {
        if (this.qQ == null || !cMH()) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                DZJ.ZAy((View) TTLandingPageActivity.this.qQ, i7);
            }
        });
    }

    private void ZAy(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.QgL) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.QgL == null || TTLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTLandingPageActivity.this.QgL.setText(str);
            }
        });
    }
}
