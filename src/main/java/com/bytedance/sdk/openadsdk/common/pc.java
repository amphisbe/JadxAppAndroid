package com.bytedance.sdk.openadsdk.common;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc implements uH.ZAy {
    private float CjQ;
    private long GEA;
    private int JEb;
    private WebView JXf;
    private boolean NJ;
    private int TH;
    private String VN;
    private final hjQ ZAy;
    private int blP;
    private boolean bzE;
    private long cMH;
    private final boolean ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final com.bytedance.sdk.component.JEb.HFI f18392pc;
    private JXf ys;
    private String HFI = "landingpage";
    private final Handler qQ = new uH(com.bytedance.sdk.openadsdk.core.bzE.ed().getLooper(), this);
    private final AtomicBoolean par = new AtomicBoolean(false);
    private Pattern QgL = null;
    private long YF = -1;
    private final List<Integer> uLe = new ArrayList();

    public pc(hjQ hjq, com.bytedance.sdk.component.JEb.HFI hfi, String str, boolean z3) {
        this.ZAy = hjq;
        this.f18392pc = hfi;
        this.ed = z3;
        ed();
    }

    private void CjQ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_show_interval", SystemClock.elapsedRealtime() - this.YF);
            jSONObject.put("loading_show_timestamp", this.GEA);
            WebView webView = this.JXf;
            jSONObject.put("arbi_current_url", webView != null ? webView.getUrl() : "");
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.ed(this.ZAy, this.HFI, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean HFI() {
        return qQ() > 0 && !this.par.get();
    }

    private void ed() {
        com.bytedance.sdk.component.JEb.HFI hfi = this.f18392pc;
        if (hfi != null) {
            this.JXf = hfi.getWebView();
            View arbitrageLoadingView = this.f18392pc.getArbitrageLoadingView();
            if (arbitrageLoadingView instanceof JXf) {
                this.ys = (JXf) arbitrageLoadingView;
            }
        }
        this.JEb = com.bytedance.sdk.openadsdk.core.settings.TH.JA().pNG();
        this.CjQ = com.bytedance.sdk.openadsdk.core.settings.TH.JA().MG();
    }

    private void pc() {
        Handler handler = this.qQ;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private int qQ() {
        try {
            return this.JXf.copyBackForwardList().getCurrentIndex() + 1;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ys() {
        this.bzE = false;
        if (this.par.getAndSet(true)) {
            return;
        }
        this.cMH = SystemClock.elapsedRealtime();
        this.GEA = System.currentTimeMillis();
        CjQ();
        if (this.ys == null) {
            return;
        }
        WebView webView = this.JXf;
        if (webView != null) {
            this.VN = webView.getUrl();
        }
        this.ys.setVisibility(0);
        this.ys.ZAy(this.ZAy);
        this.ys.ZAy();
        this.ys.setAlpha(this.CjQ);
        this.ys.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.common.pc.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        pc();
        JXf();
    }

    public void JXf(WebView webView, String str, boolean z3) {
        this.uLe.clear();
        this.NJ = z3;
        if (z3) {
            this.bzE = true;
        }
        this.blP = qQ();
    }

    public void ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.HFI = str;
    }

    public void ZAy(WebView webView, String str, boolean z3) {
        if (z3 && HFI()) {
            ZAy();
        }
    }

    private void JXf() {
        Handler handler = this.qQ;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(1, this.JEb);
        }
    }

    public void ZAy(WebView webView, String str) {
        hjQ hjq = this.ZAy;
        if (hjq == null || !com.bytedance.sdk.component.JEb.ed.ZAy(hjq.VN().ed(), str)) {
            return;
        }
        this.TH++;
        com.bytedance.sdk.component.utils.JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.pc.1
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.HFI()) {
                    pc.this.ZAy();
                }
            }
        });
    }

    public void ed(WebView webView, String str, boolean z3) {
        if (!z3 || this.ys == null) {
            return;
        }
        ZAy(1);
    }

    public void ZAy(WebView webView, int i7) {
        JXf jXf = this.ys;
        if (jXf != null) {
            jXf.ZAy(i7);
        }
        if (this.NJ) {
            if (ZAy(i7, 30)) {
                ZAy(30, webView);
            }
            if (ZAy(i7, 50)) {
                ZAy(50, webView);
            }
            if (ZAy(i7, 70)) {
                ZAy(70, webView);
            }
        }
        if (this.ys == null || i7 != 100) {
            return;
        }
        ZAy(1);
    }

    public void ZAy() {
        if (Dvk.HFI()) {
            ys();
        } else {
            com.bytedance.sdk.component.utils.JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.pc.2
                @Override // java.lang.Runnable
                public void run() {
                    pc.this.ys();
                }
            });
        }
    }

    private void ZAy(final int i7) {
        WebView webView = this.JXf;
        if (webView != null && i7 == 1) {
            String url = webView.getUrl();
            if (TextUtils.isEmpty(url) || url.equals(this.VN)) {
                return;
            }
        }
        com.bytedance.sdk.component.utils.JEb.ed().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.pc.4
            @Override // java.lang.Runnable
            public void run() {
                if (pc.this.ys != null) {
                    pc.this.par.set(false);
                    pc.this.ys.ZAy(pc.this.ZAy, pc.this.HFI, i7, pc.this.VN, pc.this.cMH, pc.this.bzE, pc.this.TH, pc.this.GEA);
                    pc.this.TH = 0;
                }
            }
        });
        pc();
    }

    @Override // com.bytedance.sdk.component.utils.uH.ZAy
    public void ZAy(Message message) {
        if (message.what == 1) {
            ZAy(0);
        }
    }

    public void ZAy(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.YF = SystemClock.elapsedRealtime();
        }
    }

    private boolean ZAy(int i7, int i9) {
        if (i7 < i9 || this.uLe.contains(Integer.valueOf(i9)) || this.blP < 2) {
            return false;
        }
        this.uLe.add(Integer.valueOf(i9));
        return true;
    }

    private void ZAy(int i7, WebView webView) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_progress", i7);
            jSONObject.put("progress_timestamp", System.currentTimeMillis());
            jSONObject.put("arbi_current_url", webView.getUrl());
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.pc.JXf.JXf(this.ZAy, this.HFI, jSONObject);
    }
}
