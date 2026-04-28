package com.bytedance.sdk.component.adexpress.ys;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.adexpress.ed.CjQ;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.bytedance.sdk.component.adexpress.ed.par;
import com.bytedance.sdk.component.adexpress.ed.qQ;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.bzE;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy implements com.bytedance.sdk.component.adexpress.ZAy, par, com.bytedance.sdk.component.adexpress.ed.pc<HFI>, com.bytedance.sdk.component.adexpress.theme.ZAy {
    private String CjQ;
    private String JEb;
    protected boolean JXf;
    private TH QgL;
    private boolean TH;
    protected JSONObject ZAy;
    private int bzE;
    private volatile qQ cMH;
    protected boolean ed;
    private CjQ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected HFI f18231pc;
    private Context qQ;
    protected int ys = 8;
    protected AtomicBoolean HFI = new AtomicBoolean(false);

    public ZAy(Context context, TH th, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.ed = false;
        this.qQ = context;
        this.QgL = th;
        this.CjQ = th.pc();
        themeStatusBroadcastReceiver.ZAy(this);
        if (com.bytedance.sdk.component.adexpress.pc.ed()) {
            QgL();
            return;
        }
        HFI hfiTH = TH();
        this.f18231pc = hfiTH;
        if (hfiTH != null) {
            this.ed = true;
            Log.d("WebViewRender", "initWebView: reuse WebView");
        } else {
            Log.d("WebViewRender", "initWebView: create WebView");
            if (com.bytedance.sdk.component.adexpress.pc.ZAy() != null) {
                this.f18231pc = new HFI(com.bytedance.sdk.component.adexpress.pc.ZAy());
            }
        }
    }

    private void QgL() {
        if (this.qQ == null && com.bytedance.sdk.component.adexpress.pc.ZAy() != null) {
            this.qQ = com.bytedance.sdk.component.adexpress.pc.ZAy();
        }
        if (this.qQ != null) {
            HFI hfiTH = TH();
            this.f18231pc = hfiTH;
            if (hfiTH == null) {
                Log.d("WebViewRender", "initWebView: create WebView by act");
                this.f18231pc = new HFI(new MutableContextWrapper(this.qQ.getApplicationContext()));
            } else {
                this.ed = true;
                Log.d("WebViewRender", "initWebView: reuse WebView");
            }
        }
    }

    private HFI TH() {
        return this.QgL.hjQ() ? ys.ZAy().ZAy(this.qQ, this.CjQ) : ys.ZAy().ed(this.qQ, this.CjQ);
    }

    private void bzE() {
        if (this.QgL.hjQ()) {
            ys.ZAy().ed(this.f18231pc);
        } else {
            ys.ZAy().JXf(this.f18231pc);
        }
    }

    public void CjQ() {
        JEb();
        Activity activityZAy = com.bytedance.sdk.component.utils.ed.ZAy(this.f18231pc);
        if (activityZAy != null) {
            this.bzE = ed(activityZAy);
        }
    }

    public void HFI() {
        if (ZAy() == null) {
            return;
        }
        try {
            ZAy().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    public void JEb() {
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public int JXf() {
        return 0;
    }

    public abstract void ZAy(int i7);

    public void cMH() {
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
    public HFI ys() {
        return ZAy();
    }

    public TH par() {
        return this.QgL;
    }

    public void pc() {
        if (this.HFI.get()) {
            return;
        }
        this.HFI.set(true);
        qQ();
        if (this.f18231pc.getParent() != null) {
            ((ViewGroup) this.f18231pc.getParent()).removeView(this.f18231pc);
        }
        if (this.JXf) {
            bzE();
        } else {
            ys.ZAy().ys(this.f18231pc);
        }
    }

    public abstract void qQ();

    private int ed(Activity activity) {
        return activity.hashCode();
    }

    public void ZAy(String str) {
        this.JEb = str;
    }

    public HFI ZAy() {
        return this.f18231pc;
    }

    public void ZAy(CjQ cjQ) {
        this.par = cjQ;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public void ZAy(qQ qQVar) {
        String str;
        this.cMH = qQVar;
        if (ZAy() != null && ZAy().getWebView() != null) {
            if (TextUtils.isEmpty(this.JEb)) {
                this.cMH.ZAy(102, "url is empty");
                return;
            }
            if (!this.QgL.hjQ()) {
                if (!com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ZAy(this.ZAy)) {
                    qQ qQVar2 = this.cMH;
                    StringBuilder sb2 = new StringBuilder("data null is ");
                    sb2.append(this.ZAy == null);
                    qQVar2.ZAy(103, sb2.toString());
                    return;
                }
            } else if (JXf() == 9 && !com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ed(this.ZAy)) {
                qQ qQVar3 = this.cMH;
                StringBuilder sb3 = new StringBuilder("data null is ");
                sb3.append(this.ZAy == null);
                qQVar3.ZAy(103, sb3.toString());
                return;
            }
            this.QgL.ys().ZAy(this.ed);
            if (this.ed) {
                try {
                    int iZJF = this.QgL.zJF();
                    if (this.QgL.hjQ() && iZJF == 1) {
                        this.QgL.JXf();
                        str = "javascript:window.SDK_RESET_RENDER();" + ("window.SDK_INJECT_DATA=" + this.QgL.JXf() + ";") + "window.SDK_TRIGGER_RENDER();";
                    } else {
                        str = "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();";
                    }
                    this.f18231pc.uLe();
                    this.QgL.ys();
                    bzE.ZAy(this.f18231pc.getWebView(), str);
                    return;
                } catch (Exception e2) {
                    ys.ZAy().ys(this.f18231pc);
                    this.cMH.ZAy(102, "load exception is " + e2.getMessage());
                    return;
                }
            }
            HFI hfiZAy = ZAy();
            hfiZAy.uLe();
            this.QgL.ys();
            hfiZAy.a_(this.JEb);
            return;
        }
        qQ qQVar4 = this.cMH;
        StringBuilder sb4 = new StringBuilder("SSWebview null is ");
        sb4.append(ZAy() == null);
        sb4.append(" or Webview is null");
        qQVar4.ZAy(102, sb4.toString());
    }

    public void ZAy(boolean z3) {
        this.TH = z3;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(final com.bytedance.sdk.component.adexpress.ed.bzE bze) {
        if (bze == null) {
            if (this.cMH != null) {
                this.cMH.ZAy(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zEd = bze.ed();
        final float fJXf = (float) bze.JXf();
        final float fPc = (float) bze.pc();
        if (JXf() == 0 && (fJXf <= 0.0f || fPc <= 0.0f)) {
            if (this.cMH != null) {
                this.cMH.ZAy(105, "width is " + fJXf + "height is " + fPc);
                return;
            }
            return;
        }
        this.JXf = zEd;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ZAy(bze, fJXf, fPc);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.ys.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.ZAy(bze, fJXf, fPc);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.component.adexpress.ed.bzE bze, float f5, float f10) {
        bze.cMH();
        boolean z3 = this.JXf;
        if (z3 && !this.TH) {
            ZAy(f5, f10);
            ZAy(this.ys);
            if (this.cMH != null) {
                this.cMH.ZAy(ZAy(), bze);
                return;
            }
            return;
        }
        if (!z3) {
            ys.ZAy().ys(this.f18231pc);
        }
        ZAy(bze.cMH(), bze.JEb());
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(View view, int i7, com.bytedance.sdk.component.adexpress.JXf jXf) {
        CjQ cjQ = this.par;
        if (cjQ != null) {
            cjQ.ZAy(view, i7, jXf);
        }
    }

    private void ZAy(float f5, float f10) {
        this.QgL.ys().ys();
        if (JXf() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ZAy().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            ZAy().setLayoutParams(layoutParams);
            return;
        }
        int iZAy = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.qQ, f5);
        int iZAy2 = (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.qQ, f10);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZAy().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iZAy, iZAy2);
        }
        layoutParams2.width = iZAy;
        layoutParams2.height = iZAy2;
        ZAy().setLayoutParams(layoutParams2);
    }

    private void ZAy(int i7, String str) {
        if (this.cMH != null) {
            this.cMH.ZAy(i7, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ZAy
    public void ZAy(Activity activity) {
        if (this.bzE == 0 || activity == null || activity.hashCode() != this.bzE) {
            return;
        }
        pc();
        cMH();
    }

    public void ZAy(JSONObject jSONObject) {
        this.ZAy = jSONObject;
    }
}
