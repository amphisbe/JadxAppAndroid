package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.Vgq;
import com.bytedance.sdk.component.utils.YF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.bzE;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.ms;
import com.bytedance.sdk.openadsdk.core.uH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;
import com.bytedance.sdk.openadsdk.pc.JXf;
import com.bytedance.sdk.openadsdk.pc.QgL;
import com.bytedance.sdk.openadsdk.pc.par;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.blP;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.cMH.pc {
    private int Al;
    protected HFI.ZAy Bc;
    protected int Dvk;
    protected hjQ GEA;
    protected String HFI;
    protected ms JEb;
    protected ImageView JXf;
    protected com.bytedance.sdk.openadsdk.multipro.ed.ZAy OB;
    protected String RMZ;
    protected com.bytedance.sdk.openadsdk.core.QgL.ed.HFI TH;
    protected bzE Vgq;
    protected com.bytedance.sdk.component.JEb.HFI ZAy;
    protected com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI Ztl;
    protected String bE;
    protected long bzE;
    protected int cMH;
    protected ImageView ed;
    protected com.bytedance.sdk.openadsdk.core.widget.ZAy hjQ;
    private int iXK;
    protected TextView lw;
    protected RelativeLayout nZD;
    protected QgL pOH;
    protected FrameLayout par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected TextView f18356pc;
    protected String qQ;
    protected Button uH;
    private ILoader yZ;
    protected TextView ycf;
    protected Context ys;
    protected TextView zJF;
    protected int QgL = -1;
    protected int NJ = 0;
    protected int uLe = 0;
    protected int YF = 0;
    protected int blP = 0;
    protected String VN = "ダウンロード";
    protected boolean lU = false;
    protected boolean gp = false;
    protected boolean ms = true;
    protected boolean uBq = false;
    protected String SEt = null;
    protected AtomicBoolean DZJ = new AtomicBoolean(true);
    protected JSONArray NK = null;
    private final AtomicInteger RW = new AtomicInteger(0);
    private final AtomicInteger uk = new AtomicInteger(0);
    private final AtomicInteger Dh = new AtomicInteger(0);
    int XC = -1;
    protected com.bytedance.sdk.openadsdk.core.ed.ZAy Zv = null;
    private final JXf.ed qld = new JXf.ed() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf.ed
        public void ZAy(boolean z3) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.lU = z3;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (!z3) {
                DZJ.ZAy((View) TTVideoLandingPageActivity.this.ZAy, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.par.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity2.YF;
                marginLayoutParams.height = tTVideoLandingPageActivity2.blP;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity2.uLe;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity2.NJ;
                tTVideoLandingPageActivity2.par.setLayoutParams(marginLayoutParams);
                return;
            }
            DZJ.ZAy((View) TTVideoLandingPageActivity.this.ZAy, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.par.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity3.uLe = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity3.NJ = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity3.YF = marginLayoutParams2.width;
            tTVideoLandingPageActivity3.blP = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity3.par.setLayoutParams(marginLayoutParams2);
        }
    };
    private final Vgq.ZAy bkN = new Vgq.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.Vgq.ZAy
        public void ZAy(Context context, Intent intent, boolean z3, final int i7) {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy(i7);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ZAy(int i7) {
            com.bytedance.sdk.component.JEb.HFI hfi;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.Dvk == 0 && i7 != 0 && (hfi = tTVideoLandingPageActivity.ZAy) != null && (str = tTVideoLandingPageActivity.SEt) != null) {
                hfi.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi2 = TTVideoLandingPageActivity.this.TH;
            if (hfi2 != null && hfi2.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.gp && tTVideoLandingPageActivity2.Dvk != i7) {
                    tTVideoLandingPageActivity2.TH.getNativeVideoController().JXf(i7);
                }
            }
            TTVideoLandingPageActivity.this.Dvk = i7;
        }
    };

    public static class ZAy extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap ZAy;
        private final WeakReference<com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed> ed;

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapZAy = com.bytedance.sdk.component.adexpress.pc.ZAy.ZAy(uLe.ZAy(), this.ZAy, 25);
                if (bitmapZAy == null) {
                    return null;
                }
                return new BitmapDrawable(uLe.ZAy().getResources(), bitmapZAy);
            } catch (Throwable th) {
                VN.JXf("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private ZAy(Bitmap bitmap, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed edVar) {
            this.ZAy = bitmap;
            this.ed = new WeakReference<>(edVar);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed> weakReference;
            if (drawable == null || (weakReference = this.ed) == null || weakReference.get() == null) {
                return;
            }
            this.ed.get().ZAy(drawable);
        }
    }

    private void GEA() {
        ms msVar = new ms(this);
        this.JEb = msVar;
        msVar.ed(this.ZAy).JXf(this.HFI).pc(this.qQ).ed(this.cMH).ZAy(this.GEA).ZAy(this.GEA.ocr()).ZAy(this.ZAy).ed("landingpage_split_screen").ys(this.GEA.yt());
    }

    private void NJ() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi;
        if (this.lU && (hfi = this.TH) != null && hfi.getNativeVideoController() != null) {
            this.TH.getNativeVideoController().ys(null, null);
            this.lU = false;
        } else if (!VN() || this.DZJ.getAndSet(true)) {
            super.onBackPressed();
        } else {
            nZD();
            ZAy(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean VN() {
        return !TextUtils.isEmpty(this.SEt) && this.SEt.contains("__luban_sdk");
    }

    private void YF() {
        if (this.TH == null || blP()) {
            return;
        }
        this.TH.bzE();
    }

    private boolean blP() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi == null || hfi.getNativeVideoController() == null) {
            return true;
        }
        return this.TH.getNativeVideoController().TH();
    }

    private void bzE() {
        hjQ hjq = this.GEA;
        if (hjq == null || hjq.Ds() != 4) {
            return;
        }
        this.Vgq.setVisibility(0);
        Button button = (Button) findViewById(NJ.igG);
        this.uH = button;
        if (button != null) {
            ZAy(pc());
            this.uH.setOnClickListener(this.Zv);
            this.uH.setOnTouchListener(this.Zv);
        }
    }

    private void nZD() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.JEb.ZAy("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void uLe() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi == null || hfi.getNativeVideoController() == null || blP()) {
            return;
        }
        this.TH.bzE();
    }

    public long CjQ() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi == null || hfi.getNativeVideoController() == null) {
            return 0L;
        }
        return this.TH.getNativeVideoController().JEb();
    }

    public int JEb() {
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi == null || hfi.getNativeVideoController() == null) {
            return 0;
        }
        return this.TH.getNativeVideoController().cMH();
    }

    public abstract View JXf();

    public void QgL() {
        Vgq.ZAy(this.bkN, this.ys);
    }

    public void TH() {
        try {
            Vgq.ZAy(this.bkN);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean ZAy() {
        return true;
    }

    public void cMH() {
        hjQ hjq = this.GEA;
        if (hjq == null || hjq.Ds() != 4) {
            return;
        }
        DZJ.ZAy((View) this.nZD, 0);
        String strBVN = !TextUtils.isEmpty(this.GEA.BVN()) ? this.GEA.BVN() : !TextUtils.isEmpty(this.GEA.Uw()) ? this.GEA.Uw() : !TextUtils.isEmpty(this.GEA.gK()) ? this.GEA.gK() : "";
        if (this.GEA.DX() != null && this.GEA.DX().ZAy() != null) {
            DZJ.ZAy((View) this.hjQ, 0);
            DZJ.ZAy((View) this.lw, 4);
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.GEA.DX(), this.hjQ, this.GEA);
        } else if (!TextUtils.isEmpty(strBVN)) {
            DZJ.ZAy((View) this.hjQ, 4);
            DZJ.ZAy((View) this.lw, 0);
            this.lw.setText(strBVN.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.GEA.sl())) {
            this.zJF.setText(this.GEA.sl());
        }
        if (!TextUtils.isEmpty(strBVN)) {
            this.ycf.setText(strBVN);
        }
        DZJ.ZAy((View) this.ycf, 0);
        DZJ.ZAy((View) this.zJF, 0);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        NJ();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bzE();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String strBVN;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.bzE.ys()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            uLe.ed(this);
        } catch (Throwable unused2) {
        }
        this.Dvk = YF.JXf(getApplicationContext());
        try {
            setContentView(JXf());
            this.ys = this;
            Intent intent = getIntent();
            this.uBq = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.bzE = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra2 != null) {
                    try {
                        this.GEA = com.bytedance.sdk.openadsdk.core.ed.ZAy(new JSONObject(stringExtra2));
                    } catch (Exception unused3) {
                    }
                }
                hjQ hjq = this.GEA;
                if (hjq != null) {
                    this.QgL = hjq.GZ();
                }
                this.HFI = intent.getStringExtra("adid");
                this.qQ = intent.getStringExtra("log_extra");
                strBVN = intent.getStringExtra("web_title");
                this.bE = intent.getStringExtra("gecko_id");
                this.RMZ = intent.getStringExtra("event_tag");
                this.cMH = intent.getIntExtra("source", -1);
                this.SEt = intent.getStringExtra("url");
            } else {
                hjQ hjqZAy = uH.ZAy().ZAy(uH.ZAy(intent));
                this.GEA = hjqZAy;
                if (hjqZAy != null) {
                    this.QgL = hjqZAy.GZ();
                    this.HFI = this.GEA.dsM();
                    this.qQ = this.GEA.ae();
                    strBVN = this.GEA.BVN();
                    this.bE = this.GEA.HhT();
                    this.SEt = this.GEA.CjQ();
                    this.cMH = this.GEA.cMH();
                    this.RMZ = this.GEA.JEb();
                } else {
                    strBVN = null;
                }
            }
            if (this.GEA == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.bE)) {
                this.yZ = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ed();
                int iZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.yZ, this.bE);
                this.Al = iZAy;
                this.iXK = iZAy > 0 ? 2 : 0;
            }
            if (stringExtra != null) {
                try {
                    this.OB = com.bytedance.sdk.openadsdk.multipro.ed.ZAy.ZAy(new JSONObject(stringExtra));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.ed.ZAy zAy = this.OB;
                if (zAy != null) {
                    this.bzE = zAy.qQ;
                }
            }
            if (bundle != null) {
                this.GEA = uH.ZAy().ZAy(bundle.getInt("meta_index", -1));
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.bzE = j;
                }
            }
            ys();
            par();
            GEA();
            ZAy(4);
            if (this.ZAy != null) {
                com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf.ZAy(this.ys).ZAy(true).ed(false).ZAy(this.ZAy.getWebView());
                QgL qgLEd = new QgL(this.GEA, this.ZAy.getWebView(), new par() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.pc.par
                    public void ZAy(int i7) {
                        JXf.ZAy.ZAy(TTVideoLandingPageActivity.this.Al, TTVideoLandingPageActivity.this.Dh.get(), TTVideoLandingPageActivity.this.uk.get(), TTVideoLandingPageActivity.this.RW.get() - TTVideoLandingPageActivity.this.uk.get(), TTVideoLandingPageActivity.this.GEA, "landingpage_split_screen", i7);
                    }
                }, this.iXK).ed(true);
                this.pOH = qgLEd;
                this.Bc = qgLEd.ZAy;
                qgLEd.ZAy("landingpage_split_screen");
            }
            com.bytedance.sdk.component.JEb.HFI hfi = this.ZAy;
            if (hfi != null) {
                hfi.setLandingPage(true);
                this.ZAy.setTag("landingpage_split_screen");
                this.ZAy.setMaterialMeta(this.GEA.mqH());
                this.ZAy.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.ys(this.ys, this.JEb, this.HFI, this.pOH, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.bE)) {
                                return super.shouldInterceptRequest(webView, str);
                            }
                            TTVideoLandingPageActivity.this.RW.incrementAndGet();
                            WebResourceResponseModel webResourceResponseModelZAy = com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(TTVideoLandingPageActivity.this.yZ, TTVideoLandingPageActivity.this.bE, str);
                            if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.uk.incrementAndGet();
                                return webResourceResponseModelZAy.getWebResourceResponse();
                            }
                            if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.Dh.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        } catch (Throwable th) {
                            VN.ZAy("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(webView, str);
                        }
                    }
                });
                com.bytedance.sdk.component.JEb.HFI hfi2 = this.ZAy;
                hfi2.setUserAgentString(blP.ZAy(hfi2.getWebView(), 7502));
            }
            com.bytedance.sdk.component.JEb.HFI hfi3 = this.ZAy;
            if (hfi3 != null) {
                hfi3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(this.GEA, "landingpage_split_screen", this.iXK);
            nZD.ZAy(this.ZAy, this.SEt);
            this.ZAy.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ZAy.pc(this.JEb, this.pOH) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.pc, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i7) {
                    super.onProgressChanged(webView, i7);
                }
            });
            this.ZAy.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j9) {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI hfi4 = tTVideoLandingPageActivity.Ztl;
                    if (hfi4 != null) {
                        hfi4.JXf(tTVideoLandingPageActivity.GEA);
                    }
                }
            });
            TextView textView = this.f18356pc;
            if (textView != null) {
                if (TextUtils.isEmpty(strBVN)) {
                    strBVN = com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_web_title_default");
                }
                textView.setText(strBVN);
            }
            QgL();
            HFI();
            bzE();
            JXf.ZAy.ZAy(SystemClock.elapsedRealtime() - jElapsedRealtime, this.GEA, "landingpage_split_screen", this.yZ, this.bE);
        } catch (Throwable unused5) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TH();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.GEA.cMH(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.JEb.HFI hfi = this.ZAy;
        if (hfi != null) {
            com.bytedance.sdk.openadsdk.core.Dvk.ZAy(hfi.getWebView());
        }
        this.ZAy = null;
        ms msVar = this.JEb;
        if (msVar != null) {
            msVar.QgL();
        }
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi2 = this.TH;
        if (hfi2 != null && hfi2.getNativeVideoController() != null) {
            this.TH.getNativeVideoController().ys();
        }
        this.TH = null;
        this.GEA = null;
        QgL qgL = this.pOH;
        if (qgL != null) {
            qgL.pc(true);
        }
        if (!TextUtils.isEmpty(this.bE)) {
            JXf.ZAy.ZAy(this.uk.get(), this.RW.get(), this.GEA);
        }
        com.bytedance.sdk.openadsdk.qQ.ed.ZAy().ZAy(this.yZ);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        YF();
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi == null || hfi.getNativeVideoController() == null) {
            return;
        }
        ZAy(this.TH.getNativeVideoController());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.ms) {
            uLe();
        }
        this.ms = false;
        ms msVar = this.JEb;
        if (msVar != null) {
            msVar.par();
        }
        QgL qgL = this.pOH;
        if (qgL != null) {
            qgL.qQ();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        int iZAy = this.GEA != null ? uH.ZAy().ZAy(this.GEA) : -1;
        this.XC = iZAy;
        bundle.putInt("meta_index", iZAy);
        bundle.putLong("video_play_position", this.bzE);
        bundle.putBoolean("is_complete", this.gp);
        long jHFI = this.bzE;
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi != null && hfi.getNativeVideoController() != null) {
            jHFI = this.TH.getNativeVideoController().HFI();
        }
        bundle.putLong("video_play_position", jHFI);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.XC >= 0) {
            uH.ZAy().JXf(this.XC);
            this.XC = -1;
        }
        com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, this.GEA);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        QgL qgL = this.pOH;
        if (qgL != null) {
            qgL.CjQ();
        }
    }

    public void par() {
        if (this.GEA == null) {
            return;
        }
        this.Ztl = com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this, this.RMZ);
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.core.ed.ZAy(this, this.GEA, this.RMZ, this.cMH);
        this.Zv = zAy;
        zAy.ZAy(false);
        this.Zv.JXf(true);
        this.zJF.setOnClickListener(this.Zv);
        this.zJF.setOnTouchListener(this.Zv);
        this.Zv.ZAy(this.Ztl);
    }

    public abstract boolean qQ();

    public void HFI() {
        if (qQ()) {
            try {
                com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = new com.bytedance.sdk.openadsdk.core.QgL.ed.HFI(this.ys, this.GEA, true, null);
                this.TH = hfi;
                if (hfi.getNativeVideoController() != null) {
                    this.TH.getNativeVideoController().ZAy(false);
                }
                if (this.gp) {
                    this.par.setVisibility(0);
                    this.par.removeAllViews();
                    this.par.addView(this.TH);
                    this.TH.ed(true);
                } else {
                    if (!this.uBq) {
                        this.bzE = 0L;
                    }
                    if (this.OB != null && this.TH.getNativeVideoController() != null) {
                        this.TH.getNativeVideoController().JXf(this.OB.qQ);
                        this.TH.getNativeVideoController().pc(this.OB.ys);
                        this.TH.ZAy(uLe.pc().ed(String.valueOf(this.GEA.mwh())), "landingPageInit");
                    }
                    if (this.TH.ZAy(this.bzE, this.ms, this.gp)) {
                        this.par.setVisibility(0);
                        this.par.removeAllViews();
                        this.par.addView(this.TH);
                    }
                    if (this.TH.getNativeVideoController() != null) {
                        this.TH.getNativeVideoController().ZAy(false);
                        this.TH.getNativeVideoController().ZAy(this.qld);
                    }
                }
                String strZAy = this.GEA.sSc().get(0).ZAy();
                com.bytedance.sdk.openadsdk.JEb.pc.ZAy().ZAy(strZAy).ZAy(this.GEA.sSc().get(0).ed()).ed(this.GEA.sSc().get(0).JXf()).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())).JXf(2).ZAy(new com.bytedance.sdk.openadsdk.JEb.ed(this.GEA, strZAy, new com.bytedance.sdk.component.ys.NJ() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.ys.NJ
                    public void ZAy(int i7, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.ys.NJ
                    public void ZAy(com.bytedance.sdk.component.ys.par parVar) {
                        try {
                            Object objEd = parVar.ed();
                            if (objEd instanceof Bitmap) {
                                new ZAy((Bitmap) objEd, TTVideoLandingPageActivity.this.TH.getNativeVideoController().QgL()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.TH.findViewById(520093726).setOnTouchListener(null);
                this.TH.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e2) {
                VN.JXf("TTVideoLandingPage", e2.getMessage());
                if (this.TH == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e2);
                }
            }
            if (this.Dvk == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.hjQ.ZAy(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void ed() {
        NJ();
    }

    public String pc() {
        hjQ hjq = this.GEA;
        if (hjq != null && !TextUtils.isEmpty(hjq.sl())) {
            this.VN = this.GEA.sl();
        }
        return this.VN;
    }

    public void ys() {
        this.Vgq = (bzE) findViewById(NJ.bkN);
        this.ZAy = (com.bytedance.sdk.component.JEb.HFI) findViewById(NJ.Zv);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.ed = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectZAy;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.ZAy != null) {
                        HFI.ZAy zAy = tTVideoLandingPageActivity.Bc;
                        if (zAy != null) {
                            zAy.ZAy();
                        }
                        if (TTVideoLandingPageActivity.this.ZAy.JEb()) {
                            TTVideoLandingPageActivity.this.ZAy.cMH();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.VN()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = TTVideoLandingPageActivity.this.TH;
                        if (hfi == null || hfi.getNativeVideoController() == null) {
                            jSONObjectZAy = null;
                        } else {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                            jSONObjectZAy = pOH.ZAy(tTVideoLandingPageActivity2.GEA, tTVideoLandingPageActivity2.TH.getNativeVideoController().qQ(), TTVideoLandingPageActivity.this.TH.getNativeVideoController().par());
                        }
                        JSONObject jSONObject = jSONObjectZAy;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(tTVideoLandingPageActivity3.GEA, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.CjQ(), TTVideoLandingPageActivity.this.JEb(), jSONObject, (com.bytedance.sdk.openadsdk.pc.qQ) null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi = this.TH;
        if (hfi != null) {
            hfi.setIsAutoPlay(this.uBq);
        }
        ImageView imageView2 = (ImageView) findViewById(NJ.pOH);
        this.JXf = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    JSONObject jSONObjectZAy;
                    com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi2 = TTVideoLandingPageActivity.this.TH;
                    if (hfi2 != null) {
                        if (hfi2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectZAy = pOH.ZAy(tTVideoLandingPageActivity.GEA, tTVideoLandingPageActivity.TH.getNativeVideoController().qQ(), TTVideoLandingPageActivity.this.TH.getNativeVideoController().par());
                        } else {
                            jSONObjectZAy = null;
                        }
                        JSONObject jSONObject = jSONObjectZAy;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(tTVideoLandingPageActivity2.GEA, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.CjQ(), TTVideoLandingPageActivity.this.JEb(), jSONObject, (com.bytedance.sdk.openadsdk.pc.qQ) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.f18356pc = (TextView) findViewById(NJ.pNG);
        this.par = (FrameLayout) findViewById(NJ.OB);
        this.nZD = (RelativeLayout) findViewById(NJ.DZJ);
        this.lw = (TextView) findViewById(NJ.bE);
        this.ycf = (TextView) findViewById(NJ.Bc);
        this.zJF = (TextView) findViewById(NJ.XC);
        this.hjQ = (com.bytedance.sdk.openadsdk.core.widget.ZAy) findViewById(NJ.NK);
        cMH();
    }

    private void ZAy(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.uH) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.uH == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.uH.setText(str);
            }
        });
    }

    private void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf) {
        this.gp = this.gp || jXf.TH();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.gp));
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(jXf.HFI()));
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(jXf.qQ() + jXf.JEb()));
        com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("sp_multi_native_video_data", "key_video_duration", Long.valueOf(jXf.JEb()));
    }

    private void ZAy(final int i7) {
        if (this.JXf == null || !VN()) {
            return;
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                DZJ.ZAy((View) TTVideoLandingPageActivity.this.JXf, i7);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.cMH.pc
    public void ZAy(boolean z3, JSONArray jSONArray) {
        if (!z3 || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.NK = jSONArray;
    }
}
