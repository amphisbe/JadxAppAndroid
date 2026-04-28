package com.bytedance.sdk.component.adexpress.dynamic.ZAy;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.JXf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt;
import com.bytedance.sdk.component.adexpress.dynamic.pc.HFI;
import com.bytedance.sdk.component.adexpress.dynamic.ys.CjQ;
import com.bytedance.sdk.component.adexpress.ed.TH;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.component.adexpress.ed.par;
import com.bytedance.sdk.component.adexpress.ed.pc;
import com.bytedance.sdk.component.adexpress.ed.qQ;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.utils.JEb;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements par, pc<DynamicRootView> {
    private AtomicBoolean CjQ = new AtomicBoolean(false);
    private TH HFI;
    private Context JXf;
    private DynamicRootView ZAy;
    private CjQ ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private qQ f18202pc;
    private ScheduledFuture<?> qQ;
    private com.bytedance.sdk.component.adexpress.ed.CjQ ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public class RunnableC0083ZAy implements Runnable {
        private int ed;

        public RunnableC0083ZAy(int i7) {
            this.ed = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ed == 2) {
                ZAy.this.ZAy.callBackRenderFail(ZAy.this.ed instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ ? 127 : 117, null);
            }
        }
    }

    public ZAy(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z3, CjQ cjQ, TH th, com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy zAy) {
        this.JXf = context;
        DynamicRootView dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, z3, th, zAy);
        this.ZAy = dynamicRootView;
        this.ed = cjQ;
        this.HFI = th;
        dynamicRootView.setRenderListener(this);
        this.HFI = th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CjQ() {
        try {
            ScheduledFuture<?> scheduledFuture = this.qQ;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.qQ.cancel(false);
            this.qQ = null;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void HFI() {
        this.HFI.ys().ed(JXf());
        JSONObject jSONObjectJXf = this.HFI.JXf();
        if (com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ZAy(jSONObjectJXf)) {
            this.ed.ZAy(new com.bytedance.sdk.component.adexpress.dynamic.HFI.ed() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy.2
                @Override // com.bytedance.sdk.component.adexpress.dynamic.HFI.ed
                public void ZAy(final com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
                    ZAy.this.CjQ();
                    ZAy.this.HFI.ys().JXf(ZAy.this.JXf());
                    ZAy.this.ZAy(cjQ);
                    ZAy.this.ed(cjQ);
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        ZAy.this.JXf(cjQ);
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ZAy.this.JXf(cjQ);
                            }
                        });
                    }
                    if (ZAy.this.ZAy == null || cjQ == null) {
                        return;
                    }
                    ZAy.this.ZAy.setBgColor(cjQ.ZAy());
                    ZAy.this.ZAy.setBgMaterialCenterCalcColor(cjQ.ed());
                }
            });
            this.ed.ZAy(this.HFI);
            return;
        }
        int i7 = this.ed instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ ? 123 : 113;
        DynamicRootView dynamicRootView = this.ZAy;
        StringBuilder sb2 = new StringBuilder("data null is ");
        sb2.append(jSONObjectJXf == null);
        dynamicRootView.callBackRenderFail(i7, sb2.toString());
    }

    private boolean qQ() {
        DynamicRootView dynamicRootView = this.ZAy;
        return (dynamicRootView == null || dynamicRootView.getChildCount() == 0) ? false : true;
    }

    public DynamicRootView pc() {
        return this.ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        float fQQ;
        float fHFI;
        List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar;
        if (cjQ == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar2 = cjQ.par();
        if (listPar2 == null || listPar2.size() <= 0) {
            fQQ = 0.0f;
        } else {
            fQQ = 0.0f;
            for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ2 : listPar2) {
                if (cjQ2.qQ() > cjQ.qQ() - cjQ2.JEb() || (listPar = cjQ2.par()) == null || listPar.size() <= 0) {
                    fHFI = 0.0f;
                } else {
                    fHFI = 0.0f;
                    for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ3 : listPar) {
                        if (cjQ3.cMH().ed().equals("logo-union")) {
                            fHFI = cjQ3.cMH().HFI();
                            fQQ = ((cjQ.qQ() + (-fHFI)) - cjQ2.qQ()) + cjQ2.cMH().ys().JA();
                        }
                    }
                }
                ed(cjQ2);
                if (fHFI <= -15.0f) {
                    cjQ2.HFI(cjQ2.JEb() - fHFI);
                    cjQ2.pc(cjQ2.qQ() + fHFI);
                    for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ4 : cjQ2.par()) {
                        cjQ4.pc(cjQ4.qQ() - fHFI);
                    }
                }
            }
        }
        com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQQgL = cjQ.QgL();
        if (cjQQgL == null) {
            return;
        }
        float fHFI2 = cjQ.HFI() - cjQQgL.HFI();
        float fQQ2 = cjQ.qQ() - cjQQgL.qQ();
        cjQ.JXf(fHFI2);
        cjQ.pc(fQQ2);
        if (fQQ > 0.0f) {
            cjQ.pc(cjQ.qQ() - fQQ);
            cjQ.HFI(cjQ.JEb() + fQQ);
            for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ5 : cjQ.par()) {
                cjQ5.pc(cjQ5.qQ() + fQQ);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public int JXf() {
        return this.ed instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ ? 3 : 2;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    public void ZAy(qQ qQVar) {
        this.f18202pc = qQVar;
        int iHFI = this.HFI.HFI();
        if (iHFI < 0) {
            this.ZAy.callBackRenderFail(this.ed instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ ? 127 : 117, "time is ".concat(String.valueOf(iHFI)));
            return;
        }
        this.qQ = com.bytedance.sdk.component.adexpress.pc.pc.ZAy(new RunnableC0083ZAy(2), iHFI, TimeUnit.MILLISECONDS);
        if (Looper.getMainLooper() == Looper.myLooper() && this.HFI.JEb() <= 0) {
            HFI();
        } else {
            JEb.ed().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    ZAy.this.HFI();
                }
            }, this.HFI.JEb());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        if (cjQ == null) {
            this.ZAy.callBackRenderFail(this.ed instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ ? 123 : 113, "layoutUnit is null");
            return;
        }
        this.HFI.ys().pc(JXf());
        try {
            this.ZAy.render(cjQ, JXf());
        } catch (Exception e2) {
            int i7 = this.ed instanceof com.bytedance.sdk.component.adexpress.dynamic.ys.qQ ? 128 : 118;
            this.ZAy.callBackRenderFail(i7, "exception is " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar;
        if (cjQ == null || (listPar = cjQ.par()) == null || listPar.size() <= 0) {
            return;
        }
        Collections.sort(listPar, new Comparator<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ZAy.ZAy.3
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ2, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ3) {
                HFI hfiYs = cjQ2.cMH().ys();
                HFI hfiYs2 = cjQ3.cMH().ys();
                if (hfiYs == null || hfiYs2 == null) {
                    return 0;
                }
                return hfiYs.MG() >= hfiYs2.MG() ? 1 : -1;
            }
        });
        for (com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ2 : listPar) {
            if (cjQ2 != null) {
                ZAy(cjQ2);
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.pc
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public DynamicRootView ys() {
        return pc();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ZAy(View view) {
        if (view == 0) {
            return;
        }
        if (view instanceof ViewGroup) {
            int i7 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i7 >= viewGroup.getChildCount()) {
                    break;
                }
                ZAy(viewGroup.getChildAt(i7));
                i7++;
            }
        }
        if (view instanceof SEt) {
            ((SEt) view).ed();
        }
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ed.CjQ cjQ) {
        this.ys = cjQ;
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(bzE bze) {
        if (this.CjQ.get()) {
            return;
        }
        this.CjQ.set(true);
        if (bze.ed() && qQ()) {
            this.ZAy.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f18202pc.ZAy(ys(), bze);
            return;
        }
        this.f18202pc.ZAy(bze.cMH(), bze.JEb());
    }

    public void ed() {
        ZAy(ys());
    }

    @Override // com.bytedance.sdk.component.adexpress.ed.par
    public void ZAy(View view, int i7, JXf jXf) {
        com.bytedance.sdk.component.adexpress.ed.CjQ cjQ = this.ys;
        if (cjQ != null) {
            cjQ.ZAy(view, i7, jXf);
        }
    }
}
