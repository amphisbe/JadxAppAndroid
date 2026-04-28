package com.bytedance.sdk.openadsdk.pc;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.util.WebViewJsUtil;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.blP;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QgL {
    private static final int[] JXf = {10, 30, 50, 75, 100};
    private volatile long Al;
    private final AtomicInteger Bc;
    private final AtomicBoolean CjQ;
    private boolean DZJ;
    private volatile long Dh;
    private WeakReference<WebView> Dvk;
    private final Context GEA;
    private int HFI;
    private final AtomicBoolean JEb;
    private com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI NJ;
    private par NK;
    private boolean OB;
    private boolean QgL;
    private long RMZ;
    private int RW;
    private final AtomicInteger SEt;
    private String TH;
    private boolean VN;
    private String Vgq;
    private final AtomicInteger XC;
    private com.bytedance.sdk.openadsdk.VN.CjQ YF;
    public HFI.ZAy ZAy;
    private final AtomicBoolean Zei;
    private long Ztl;
    private final AtomicBoolean Zv;
    private volatile long bE;
    private long bkN;
    private JEb blP;
    private String bzE;
    private final AtomicBoolean cMH;
    AtomicBoolean ed;
    private String gon;
    private long gp;
    private long hjQ;
    private final AtomicBoolean iXK;
    private long lU;
    private long lw;
    private boolean ms;
    private int nZD;
    private com.bytedance.sdk.openadsdk.pc.pc.ys pOH;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private int f18644pc;
    private final AtomicBoolean qQ;
    private String qld;
    private final boolean uBq;
    private long uH;
    private boolean uLe;
    private volatile long uk;
    private volatile int yZ;
    private int ycf;
    private long ys;
    private final hjQ zJF;

    public class ZAy {
        private ZAy() {
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i7 = 0;
            try {
                int iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    i7 = 100;
                } else if (iIntValue >= 0) {
                    i7 = iIntValue;
                }
            } catch (Throwable unused) {
            }
            QgL.this.SEt.set(i7);
        }
    }

    public QgL(hjQ hjq, WebView webView, par parVar, int i7) {
        this(hjq, webView);
        this.NK = parVar;
        this.RW = i7;
    }

    private boolean JEb() {
        hjQ hjq;
        return this.DZJ && (hjq = this.zJF) != null && hjq.uH();
    }

    private int cMH() {
        WeakReference<WebView> weakReference = this.Dvk;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null) {
                    if (webBackForwardListCopyBackForwardList.getCurrentIndex() == 0) {
                        return 1;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public void CjQ() {
        if (("landingpage".equals(this.Vgq) || "landingpage_endcard".equals(this.Vgq) || "landingpage_split_screen".equals(this.Vgq) || "landingpage_direct".equals(this.Vgq) || "aggregate_page".equals(this.Vgq) || "landingpage_split_ceiling".equals(this.Vgq)) && this.HFI == 2) {
            if (this.Ztl > 0 || !JXf()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - Math.max(this.uH, this.Ztl);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("load_status", this.HFI);
                    jSONObject.put("max_scroll_percent", this.SEt.get());
                    jSONObject.put("jump_times", this.Bc.getAndSet(0));
                    jSONObject.put("click_times", this.XC.getAndSet(0));
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                this.cMH.set(true);
                ZAy("stay_page", jSONObject, Math.min(jCurrentTimeMillis, TTAdConstant.AD_MAX_EVENT_TIME));
                com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("landingPause", this.zJF, this.gon);
            }
        }
    }

    public void HFI() {
        if (JEb() && this.Dh > 0 && this.Al > 0 && !this.iXK.getAndSet(true)) {
            JXf.ed(this.Al - this.Dh, this.zJF, this.qld, (String) null);
        }
    }

    public void qQ() {
        if (this.gp == 0) {
            this.gp = System.currentTimeMillis();
        }
        this.uH = System.currentTimeMillis();
        if ("landingpage".equals(this.Vgq) || "landingpage_endcard".equals(this.Vgq) || "landingpage_split_screen".equals(this.Vgq) || "landingpage_direct".equals(this.Vgq) || "aggregate_page".equals(this.Vgq)) {
            if (this.Zei.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("landingStart", this.zJF, this.gon);
            } else {
                com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("landingContinue", this.zJF, this.gon);
            }
        }
        if (VN.HFI(this.zJF) || VN.ed(this.zJF)) {
            ZAy(true, SystemClock.elapsedRealtime());
        }
    }

    public boolean JXf() {
        return this.DZJ;
    }

    public com.bytedance.sdk.openadsdk.pc.pc.ys ed() {
        return this.pOH;
    }

    public void pc() {
        if (JEb()) {
            this.uk = SystemClock.elapsedRealtime();
            JXf.ZAy(this.zJF, this.qld);
        }
    }

    public void ys() {
        if (JEb()) {
            this.Dh = SystemClock.elapsedRealtime();
            HFI();
        }
    }

    public void JXf(boolean z3) {
        this.DZJ = z3;
    }

    public QgL ed(boolean z3) {
        this.OB = z3;
        return this;
    }

    public QgL(hjQ hjq, WebView webView) {
        this(hjq, webView, false);
    }

    private String JXf(String str) {
        return WebViewJsUtil.JS_URL_PREFIX.concat(String.valueOf(str));
    }

    public hjQ ZAy() {
        return this.zJF;
    }

    public void ed(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.qld = str;
    }

    public QgL(hjQ hjq, WebView webView, boolean z3) {
        this.f18644pc = 0;
        this.ys = -1L;
        this.HFI = 1;
        this.qQ = new AtomicBoolean(false);
        this.CjQ = new AtomicBoolean(false);
        this.JEb = new AtomicBoolean(false);
        this.cMH = new AtomicBoolean(false);
        this.par = -1;
        this.VN = false;
        this.nZD = 0;
        this.ed = new AtomicBoolean(false);
        this.Vgq = "landingpage";
        this.uH = 0L;
        this.Ztl = 0L;
        this.lU = 0L;
        this.RMZ = 0L;
        this.gp = 0L;
        this.ms = false;
        this.uBq = false;
        this.SEt = new AtomicInteger(0);
        this.OB = false;
        this.DZJ = false;
        this.bE = 0L;
        this.Bc = new AtomicInteger(0);
        this.XC = new AtomicInteger(0);
        this.Zv = new AtomicBoolean(false);
        this.yZ = 0;
        this.RW = -1;
        this.iXK = new AtomicBoolean(false);
        this.Zei = new AtomicBoolean(false);
        Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        this.GEA = contextZAy;
        this.zJF = hjq;
        if (webView == null) {
            return;
        }
        this.VN = z3;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.Dvk = weakReference;
        WebView webView2 = weakReference.get();
        if (webView2 == null) {
            return;
        }
        if (hjq != null && hjq.Ey()) {
            com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = new com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI(webView2, hjq, contextZAy, this.VN);
            this.NJ = hfi;
            this.ZAy = hfi.JXf();
        }
        if (hjq != null && hjq.Mr() && com.bytedance.sdk.openadsdk.core.settings.TH.JA().qzz()) {
            this.blP = new JEb(hjq, webView, this.VN);
        }
        if (webView instanceof com.bytedance.sdk.component.JEb.ys) {
            this.bkN = ((com.bytedance.sdk.component.JEb.ys) webView2).ZAy;
        } else {
            this.bkN = System.currentTimeMillis();
        }
        try {
            webView2.addJavascriptInterface(new ZAy(), "JS_LANDING_PAGE_LOG_OBJ");
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.ZAy("LandingPageLog", "addJavascriptInterface exception", e2);
        }
        if (hjq != null && hjq.Dte() != null) {
            this.ys = hjq.Dte().optLong("page_id", -1L);
        }
        this.gon = String.valueOf(SystemClock.elapsedRealtime());
    }

    public void ZAy(boolean z3) {
        if (z3) {
            this.nZD = 1;
        }
    }

    public void pc(boolean z3) {
        WeakReference<WebView> weakReference = this.Dvk;
        WebView webView = weakReference != null ? weakReference.get() : null;
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.ZAy("LandingPageLog", "removeJavascriptInterface exception", e2);
            }
        }
        if (this.CjQ.compareAndSet(false, true)) {
            ZAy(z3, "1");
            if (this.OB) {
                JXf.ZAy(this.zJF, this.Vgq, System.currentTimeMillis() - this.gp, this.RW, cMH());
            }
        } else if (this.HFI == 2 && !this.cMH.get()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("load_status", this.HFI);
                jSONObject.put("max_scroll_percent", this.SEt.get());
                jSONObject.put("jump_times", this.Bc.getAndSet(0));
                jSONObject.put("click_times", this.XC.getAndSet(0));
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
            } catch (JSONException unused) {
            }
            ZAy("stay_page", jSONObject, 0L);
        }
        if ("landingpage".equals(this.Vgq) || "landingpage_endcard".equals(this.Vgq) || "landingpage_split_screen".equals(this.Vgq) || "landingpage_direct".equals(this.Vgq) || "aggregate_page".equals(this.Vgq) || "landingpage_split_ceiling".equals(this.Vgq)) {
            com.bytedance.sdk.openadsdk.HFI.ed.ZAy().ZAy("landingFinish", this.zJF, this.gon);
        }
    }

    public void ZAy(par parVar) {
        this.NK = parVar;
    }

    public void ed(WebView webView, String str, boolean z3) {
        JEb jEb = this.blP;
        if (jEb == null || !z3) {
            return;
        }
        jEb.ZAy(webView, str);
    }

    public void ZAy(long j) {
        this.Ztl = j;
    }

    public void ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = this.NJ;
        if (hfi != null) {
            hfi.ZAy(str);
        }
        JEb jEb = this.blP;
        if (jEb != null) {
            jEb.JXf(str);
        }
        this.Vgq = str;
    }

    public void ed(int i7) {
        com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = this.NJ;
        if (hfi == null || !this.uLe) {
            return;
        }
        hfi.ZAy(i7);
    }

    public void ZAy(int i7) {
        this.RW = i7;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.pc.pc.ys ysVar) {
        this.pOH = ysVar;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.VN.CjQ cjQ) {
        this.YF = cjQ;
    }

    public void ZAy(WebView webView, int i7) {
        if (webView == null) {
            return;
        }
        if (this.bE == 0) {
            this.bE = SystemClock.elapsedRealtime();
        }
        if (this.lU == 0 && i7 > 0) {
            this.lU = System.currentTimeMillis();
        } else if (this.RMZ == 0 && i7 == 100) {
            this.RMZ = System.currentTimeMillis();
        }
        if (this.f18644pc != JXf.length && ("landingpage".equals(this.Vgq) || "landingpage_endcard".equals(this.Vgq) || "landingpage_split_screen".equals(this.Vgq) || "landingpage_direct".equals(this.Vgq) || "aggregate_page".equals(this.Vgq))) {
            int i9 = this.f18644pc;
            while (true) {
                int[] iArr = JXf;
                if (i9 >= iArr.length || i7 < iArr[this.f18644pc]) {
                    break;
                }
                int i10 = i9 + 1;
                this.f18644pc = i10;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", webView.getUrl());
                    long j = this.ys;
                    if (j != -1) {
                        jSONObject.put("page_id", j);
                    }
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("pct", iArr[i9]);
                } catch (Exception unused) {
                }
                ZAy("progress_load_finish", jSONObject);
                i9 = i10;
            }
        }
        if (i7 == 100) {
            ZAy(false, SystemClock.elapsedRealtime());
            ZAy(webView.getUrl(), NotificationCompat.CATEGORY_PROGRESS, Math.min(this.RMZ - this.lU, TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    private void ZAy(String str, String str2, long j) {
        if (this.JEb.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (str.length() > 200) {
                    int iIndexOf = str.indexOf(38, 200);
                    int i7 = 300;
                    if (iIndexOf == -1 || iIndexOf > 300) {
                        iIndexOf = str.indexOf(63);
                    }
                    if (iIndexOf != -1 && iIndexOf <= 300) {
                        i7 = iIndexOf;
                    }
                    str = str.substring(0, i7);
                }
                jSONObject.put("url", str);
                jSONObject.put("type", str2);
            } catch (Throwable unused) {
            }
            ZAy("load_finish_progress", jSONObject, j);
        }
    }

    public void ZAy(WebView webView, String str, Bitmap bitmap, boolean z3, int i7) {
        this.uLe = z3;
        this.ycf++;
        com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = this.NJ;
        if (hfi != null && z3) {
            hfi.ed(str);
            this.NJ.ed();
        }
        JEb jEb = this.blP;
        if (jEb != null && z3) {
            jEb.ZAy(str, i7);
        }
        WeakReference<WebView> weakReference = this.Dvk;
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            try {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView2.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentIndex() > this.yZ) {
                    this.Bc.incrementAndGet();
                }
                this.yZ = webBackForwardListCopyBackForwardList.getCurrentIndex();
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.VN.ZAy("LandingPageLog", "copyBackForwardList exception", e2);
            }
        }
        if (this.bE == 0) {
            this.bE = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.ys();
        }
        if (this.qQ.compareAndSet(false, true)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                int i9 = this.RW;
                if (i9 >= 0) {
                    jSONObject.putOpt("preload_status", Integer.valueOf(i9));
                }
            } catch (Exception unused) {
            }
            ZAy("load_start", jSONObject);
        }
    }

    public void ZAy(WebView webView, String str, boolean z3) {
        ZAy(false, SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = this.NJ;
        if (hfi != null && z3) {
            hfi.ZAy();
        }
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.HFI();
        }
        JEb jEb = this.blP;
        if (jEb != null && z3) {
            jEb.ZAy(str);
        }
        if (webView != null && !this.ms && this.OB) {
            this.ms = true;
            com.bytedance.sdk.component.utils.bzE.ZAy(webView, "javascript:\nfunction sendScroll(){\n   var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n   var clientH = window.innerHeight || document.documentElement.clientHeight;\n   var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n   var validH = scrollH + clientH;\n   var result = (validH/totalH*100).toFixed(2);\n   console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n   window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n}\nsendScroll();\nwindow.addEventListener('scroll', function(e){\n    sendScroll();\n});");
        }
        if (this.CjQ.compareAndSet(false, true)) {
            if (this.HFI != 3) {
                this.HFI = 2;
            }
            this.uH = System.currentTimeMillis();
            boolean z7 = this.HFI == 2;
            int iCMH = cMH();
            if (z7) {
                long j = this.RMZ - this.lU;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.par);
                    jSONObject.put("error_msg", this.TH);
                    jSONObject.put("error_url", this.bzE);
                    int i7 = this.RW;
                    if (i7 >= 0) {
                        jSONObject.put("preload_status", i7);
                    }
                    jSONObject.put("first_page", iCMH);
                    jSONObject.putOpt("render_type", "h5");
                    jSONObject.putOpt("render_type_2", 0);
                    jSONObject.put("url", this.zJF.qOE());
                    jSONObject.put("preload_h5_type", this.zJF.RMZ());
                } catch (Exception unused) {
                }
                ZAy(z3, "0");
                long jMin = Math.min(j, TTAdConstant.AD_MAX_EVENT_TIME);
                ZAy("load_finish", jSONObject, jMin);
                if (JEb()) {
                    this.Al = SystemClock.elapsedRealtime();
                    HFI();
                    JXf.ZAy(this.zJF, this.qld, this.Al - this.uk);
                }
                ZAy(str, "load_finish", jMin);
                par parVar = this.NK;
                if (parVar != null) {
                    parVar.ZAy(iCMH);
                    return;
                }
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, this.par);
                jSONObject2.put("error_msg", this.TH);
                jSONObject2.put("error_url", this.bzE);
                jSONObject2.put("first_page", iCMH);
                int i9 = this.RW;
                if (i9 >= 0) {
                    jSONObject2.put("preload_status", i9);
                }
                jSONObject2.putOpt("render_type", "h5");
                jSONObject2.putOpt("render_type_2", 0);
                jSONObject2.put("url", this.zJF.qOE());
                jSONObject2.put("preload_h5_type", this.zJF.RMZ());
            } catch (Exception unused2) {
            }
            ZAy(z3, "2");
            ZAy("load_fail", jSONObject2);
            if (JEb()) {
                JXf.ZAy(this.zJF, this.qld, SystemClock.elapsedRealtime() - this.uk, this.par, this.TH, this.bzE);
            }
            if (this.QgL) {
                jSONObject2.remove("render_type");
                jSONObject2.remove("render_type_2");
                ZAy("load_fail_main", jSONObject2);
            }
        }
    }

    public void ZAy(WebView webView, int i7, String str, String str2, String str3, boolean z3) {
        com.bytedance.sdk.openadsdk.pc.pc.ys ysVar = this.pOH;
        if (ysVar != null) {
            ysVar.ZAy((JSONObject) null);
        }
        if ((str3 == null || !str3.startsWith("image")) && this.HFI != 2) {
            this.HFI = 3;
        }
        this.par = i7;
        this.TH = str;
        this.bzE = str2;
        this.QgL = z3;
    }

    public void ZAy(com.bytedance.sdk.component.JEb.HFI hfi) {
        int iIXK;
        Bitmap bitmapZAy;
        hjQ hjq;
        if ((!"landingpage".equals(this.Vgq) && !"landingpage_endcard".equals(this.Vgq) && !"landingpage_split_screen".equals(this.Vgq) && !"landingpage_direct".equals(this.Vgq) && !"aggregate_page".equals(this.Vgq)) || (iIXK = com.bytedance.sdk.openadsdk.core.uLe.pc().iXK()) == 0 || new Random().nextInt(100) + 1 > iIXK || hfi == null || hfi.getWebView() == null || hfi.getVisibility() != 0 || (bitmapZAy = DZJ.ZAy(hfi)) == null || (hjq = this.zJF) == null) {
            return;
        }
        DZJ.ZAy(hjq, this.Vgq, "landing_page_blank", bitmapZAy, hfi.getUrl(), this.ys);
    }

    private void ZAy(String str, JSONObject jSONObject) {
        ZAy(str, jSONObject, -1L);
    }

    private void ZAy(final String str, final JSONObject jSONObject, final long j) {
        if (!this.OB || this.zJF == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.VN.CjQ cjQ = this.YF;
        final int iOB = cjQ != null ? cjQ.OB() : -1;
        JXf.ZAy(System.currentTimeMillis(), this.zJF, this.Vgq, str, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.QgL.1
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject2 = null;
                if (jSONObject != null) {
                    try {
                        boolean zEd = Ztl.ed(QgL.this.zJF);
                        int i7 = 0;
                        jSONObject.put("is_playable", zEd ? 1 : 0);
                        jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.QgL.JXf.ZAy.ZAy().ZAy(QgL.this.zJF) ? 1 : 0);
                        if (zEd && ("load_finish".equals(str) || "load_fail".equals(str))) {
                            jSONObject.put("playable_has_show", iOB);
                        }
                        if (com.bytedance.sdk.openadsdk.TH.ZAy.JXf(QgL.this.zJF)) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("is_lp_pre_render", QgL.this.nZD);
                            jSONObject.put("pag_json_data", jSONObject3.toString());
                        }
                        if ("stay_page".equals(str)) {
                            JSONObject jSONObject4 = jSONObject;
                            if (QgL.this.ycf <= 1) {
                                i7 = 1;
                            }
                            jSONObject4.put("first_page", i7);
                        }
                    } catch (JSONException unused) {
                    }
                    try {
                        JSONObject jSONObject5 = new JSONObject();
                        try {
                            jSONObject5.put("ad_extra_data", jSONObject.toString());
                            long j9 = j;
                            if (j9 > 0) {
                                jSONObject5.put("duration", j9);
                            }
                        } catch (JSONException unused2) {
                        }
                        jSONObject2 = jSONObject5;
                    } catch (JSONException unused3) {
                    }
                }
                String unused4 = QgL.this.Vgq;
                return jSONObject2;
            }
        });
    }

    public void ZAy(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = this.NJ;
        if (hfi != null && this.uLe) {
            hfi.ZAy(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.bE != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.XC.incrementAndGet();
                if (this.Zv.getAndSet(true)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("url", this.zJF.qOE());
                } catch (JSONException unused) {
                }
                ZAy("click_time", jSONObject, Math.max(SystemClock.elapsedRealtime() - this.bE, 0L));
            }
        }
    }

    public void ZAy(String str, boolean z3) {
        com.bytedance.sdk.openadsdk.core.widget.ZAy.HFI hfi = this.NJ;
        if (hfi != null && z3) {
            hfi.JXf(str);
        }
        JEb jEb = this.blP;
        if (jEb == null || !z3) {
            return;
        }
        jEb.ed(str);
    }

    private void ZAy(boolean z3, final String str) {
        if (z3) {
            final int iCMH = cMH();
            JXf.ZAy(new com.bytedance.sdk.component.CjQ.CjQ("sendPrefLog") { // from class: com.bytedance.sdk.openadsdk.pc.QgL.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.bytedance.sdk.openadsdk.core.settings.qQ qQVarLw = com.bytedance.sdk.openadsdk.core.uLe.pc().lw();
                        boolean zZAy = QgL.this.ZAy(qQVarLw, str);
                        if (zZAy) {
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.qQ.ed)) {
                                QgL.this.ZAy(iCMH, str);
                                return;
                            }
                            if (TextUtils.isEmpty(qQVarLw.JXf) || !zZAy) {
                                return;
                            }
                            String str2 = qQVarLw.JXf;
                            com.bytedance.sdk.component.qQ.ed.ed edVarJXf = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().JXf();
                            edVarJXf.ed(str2);
                            HashMap map = new HashMap();
                            map.put("content-type", "application/json; charset=utf-8");
                            edVarJXf.pc(map);
                            edVarJXf.ZAy(9);
                            edVarJXf.ZAy("sendPrefLog");
                            edVarJXf.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.QgL.2.1
                                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                                }

                                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                                    try {
                                        com.bytedance.sdk.openadsdk.core.settings.qQ.ed = edVar.pc();
                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                        QgL.this.ZAy(iCMH, str);
                                    } catch (Exception e2) {
                                        com.bytedance.sdk.component.utils.VN.ZAy("LandingPageLog", "TTWebViewClient : onPageFinished", e2);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, String str) {
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.settings.qQ.ed)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = new StringBuilder(com.bytedance.sdk.openadsdk.core.settings.qQ.ed);
            jSONObject.putOpt(BidResponsedEx.KEY_CID, ZAy().dsM());
            jSONObject.putOpt("ad_id", ZAy().dsM());
            jSONObject.put("log_extra", ZAy().ae());
            pOH.ZAy(sb2, "\"/** adInfo **/\"", jSONObject.toString());
            pOH.ZAy(sb2, "\"/** first_page **/\"", String.valueOf(i7));
            pOH.ZAy(sb2, "\"/** ix_to_externalurl **/\"", this.ys != -1 ? "1" : "0");
            pOH.ZAy(sb2, "\"/** preload_status **/\"", this.RW == 2 ? "2" : "0");
            pOH.ZAy(sb2, "\"/** scene_state **/\"", str);
            pOH.ZAy(sb2, "\"/** web_init_time **/\"", String.valueOf(this.bkN));
            pOH.ZAy(sb2, "\"/** channel_name **/\"", "\"" + ZAy().HhT() + "\"");
            pOH.ZAy(sb2, "\"/** session_id **/\"", "\"" + UUID.randomUUID().toString() + "\"");
            pOH.ZAy(sb2, "\"/** web_url **/\"", "\"" + ZAy().qOE() + "\"");
            String string = sb2.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            final String strJXf = JXf(string);
            WeakReference<WebView> weakReference = this.Dvk;
            final WebView webView = weakReference != null ? weakReference.get() : null;
            if (TextUtils.isEmpty(strJXf) || webView == null) {
                return;
            }
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pc.QgL.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.utils.bzE.ZAy(webView, strJXf);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.VN.JXf(th.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ZAy(com.bytedance.sdk.openadsdk.core.settings.qQ qQVar, String str) {
        str.getClass();
        switch (str) {
            case "0":
                return qQVar.f18593pc;
            case "1":
                return qQVar.ys;
            case "2":
                return qQVar.HFI;
            default:
                return false;
        }
    }

    public void ZAy(boolean z3, long j) {
        if (z3) {
            this.lw = j;
        } else {
            this.hjQ = j;
        }
        if (this.lw <= 0 || this.hjQ <= 0 || !this.uLe || !this.ed.compareAndSet(false, true)) {
            return;
        }
        ZAy(this.zJF, this.Vgq, this.hjQ - this.lw, this.nZD);
    }

    public static void ZAy(final hjQ hjq, final String str, final long j, final int i7) {
        JXf.ZAy(System.currentTimeMillis(), hjq, str, "lp_feeling_duration", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.pc.QgL.4
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_lp_pre_render", i7);
                    jSONObject3.put("meta_pre_render", hjq.NeL() ? 1 : 0);
                    blP blpNZD = hjq.nZD();
                    if (blpNZD == null) {
                        blpNZD = new blP();
                    }
                    jSONObject3.put("pre_render_status", blpNZD.JXf());
                    jSONObject3.put("pre_render_use_gecko", blpNZD.ed());
                    jSONObject3.put("pre_render_add_type", blpNZD.ZAy());
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put("duration", j);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}
