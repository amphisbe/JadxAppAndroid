package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.blP;
import com.bytedance.sdk.openadsdk.core.JXf.qQ;
import com.bytedance.sdk.openadsdk.core.ed.ed;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.qQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.NK;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.zJF;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private final boolean CjQ;
    private final Context HFI;
    private boolean JEb;
    private qQ QgL;
    protected pc ZAy;
    private long blP;
    private boolean bzE;
    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI cMH;
    protected AdSlot ed;
    private VN par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private hjQ f18482pc;
    private PAGBannerAdWrapperListener ys;
    private String JXf = "banner_ad";
    private long qQ = 0;
    private final AtomicBoolean TH = new AtomicBoolean(false);
    private final int GEA = 1;
    private final int NJ = 0;
    private int uLe = -1;
    private final View.OnAttachStateChangeListener YF = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (ZAy.this.uLe == 0 || ZAy.this.JEb) {
                return;
            }
            ZAy zAy = ZAy.this;
            zAy.ZAy(zAy.ZAy.getCurView(), ZAy.this.f18482pc);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (ZAy.this.bzE) {
                ZAy.this.uLe = 0;
            } else {
                ZAy.this.HFI();
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.JXf.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0112ZAy extends com.bytedance.sdk.component.CjQ.CjQ {
        WeakReference<ZAy> JXf;
        boolean ZAy;
        hjQ ed;

        public C0112ZAy(boolean z3, hjQ hjq, ZAy zAy) {
            super("ReportWindowFocusChangedAdShow");
            this.ZAy = z3;
            this.ed = hjq;
            this.JXf = new WeakReference<>(zAy);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<ZAy> weakReference = this.JXf;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.JXf.get().ed(this.ZAy, this.ed);
        }
    }

    public ZAy(Context context, hjQ hjq, AdSlot adSlot, qQ qQVar, boolean z3) {
        this.bzE = false;
        this.HFI = context;
        this.f18482pc = hjq;
        this.ed = adSlot;
        this.QgL = qQVar;
        this.bzE = z3;
        ZAy(context, hjq, adSlot);
        this.CjQ = false;
        this.JEb = false;
    }

    private void QgL() {
        this.f18482pc.ZAy(SystemClock.elapsedRealtime());
        this.ZAy.ys();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cMH() {
        QgL();
    }

    private qQ.ZAy par() {
        return new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.7
            @Override // com.bytedance.sdk.openadsdk.core.JXf.qQ.ZAy
            public void ZAy() {
                int width = ZAy.this.par.getWidth();
                int height = ZAy.this.par.getHeight();
                View viewZAy = ZAy(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                ZAy.this.par.lw();
                ZAy.this.par.removeAllViews();
                ZAy.this.par.addView(viewZAy, new ViewGroup.LayoutParams(width, height));
                ZAy.this.par.setClickCreativeListener(null);
                ZAy.this.par.setClickListener(null);
                if (ZAy.this.ys != null) {
                    ZAy.this.ys.onAdDismissed();
                }
                ZAy.this.JEb = true;
            }

            private View ZAy(boolean z3) {
                com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(ZAy.this.HFI);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                jXf.setBackgroundColor(-1);
                jXf.setLayoutParams(layoutParams);
                View view = new View(ZAy.this.HFI);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                jXf.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.ys.JXf jXf2 = new com.bytedance.sdk.openadsdk.core.ys.JXf(ZAy.this.HFI);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z3) {
                    jXf2.setBackground(com.bytedance.sdk.component.utils.hjQ.JXf(ZAy.this.HFI, "tt_ad_closed_background_300_250"));
                } else {
                    jXf2.setBackground(com.bytedance.sdk.component.utils.hjQ.JXf(ZAy.this.HFI, "tt_ad_closed_background_320_50"));
                }
                jXf.addView(jXf2, layoutParams3);
                PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(ZAy.this.HFI, ZAy.this.f18482pc);
                pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z3) {
                    int iEd = DZJ.ed(ZAy.this.HFI, 16.0f);
                    layoutParams4.width = DZJ.ed(ZAy.this.HFI, 77.0f);
                    layoutParams4.height = DZJ.ed(ZAy.this.HFI, 14.0f);
                    layoutParams4.leftMargin = iEd;
                    layoutParams4.topMargin = iEd;
                } else {
                    int iEd2 = DZJ.ed(ZAy.this.HFI, 8.0f);
                    layoutParams4.width = DZJ.ed(ZAy.this.HFI, 45.0f);
                    layoutParams4.height = DZJ.ed(ZAy.this.HFI, 8.18f);
                    layoutParams4.leftMargin = iEd2;
                    layoutParams4.topMargin = iEd2;
                }
                jXf2.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams4);
                com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(ZAy.this.HFI);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                cjQ.setAlpha(0.5f);
                cjQ.setLines(1);
                cjQ.setText(com.bytedance.sdk.component.utils.hjQ.ZAy(ZAy.this.HFI, "tt_ad_is_closed"));
                if (z3) {
                    cjQ.setTextSize(18.0f);
                } else {
                    cjQ.setTextSize(12.0f);
                }
                jXf2.addView(cjQ, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.ZAy(ZAy.this.HFI, ZAy.this.f18482pc, ZAy.this.JXf);
                    }
                };
                pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(onClickListener);
                cjQ.setOnClickListener(onClickListener);
                return jXf;
            }
        };
    }

    public void CjQ() {
        pc pcVar = this.ZAy;
        if (pcVar instanceof JXf) {
            ((JXf) pcVar).ed();
        }
    }

    public void HFI() {
        this.uLe = 1;
        this.ZAy.pc();
    }

    public void JEb() {
        pc pcVar = this.ZAy;
        if (pcVar instanceof JXf) {
            ((JXf) pcVar).ZAy();
        }
    }

    public com.bytedance.sdk.openadsdk.multipro.ed.ZAy JXf() {
        pc pcVar = this.ZAy;
        if (pcVar instanceof JXf) {
            return ((JXf) pcVar).getVideoModel();
        }
        return null;
    }

    public void pc() {
        ed(this.f18482pc);
        this.qQ = 0L;
    }

    public void qQ() {
        if (this.ZAy != null) {
            try {
                HFI();
                this.ZAy.removeOnAttachStateChangeListener(this.YF);
            } catch (Throwable unused) {
            }
        }
    }

    public void ys() {
        this.qQ = System.currentTimeMillis();
    }

    public boolean ed() {
        return this.ZAy instanceof JXf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(boolean z3, hjQ hjq) {
        try {
            if (z3) {
                this.qQ = System.currentTimeMillis();
            } else {
                if (this.qQ <= 0 || this.par == null) {
                    return;
                }
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.qQ);
                this.qQ = 0L;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(strValueOf, hjq, this.JXf, this.par.getAdShowTime());
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("PAGBannerAdImpl", e2.getMessage());
        }
    }

    public void ZAy(int i7) {
        pc pcVar = this.ZAy;
        if (pcVar != null) {
            pcVar.setCurrentIndex(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed(hjQ hjq) {
        if (this.qQ <= 0 || hjq == null) {
            return;
        }
        try {
            if (this.par != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.qQ);
                this.qQ = 0L;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy(strValueOf, hjq, this.JXf, this.par.getAdShowTime());
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.VN.JXf("PAGBannerAdImpl", e2.getMessage());
        }
    }

    public void ZAy(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        CjQ cjQ = new CjQ(pAGBannerAdInteractionCallback);
        this.ys = cjQ;
        this.ZAy.setExpressInteractionListener(cjQ);
    }

    public void ZAy(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        CjQ cjQ = new CjQ(pAGBannerAdInteractionListener);
        this.ys = cjQ;
        this.ZAy.setExpressInteractionListener(cjQ);
    }

    public View ZAy() {
        com.bytedance.sdk.openadsdk.utils.ed.ZAy(this.f18482pc);
        IPMiBroadcastReceiver.ZAy(this.HFI, this.f18482pc);
        return this.ZAy;
    }

    private void ZAy(Context context, hjQ hjq, AdSlot adSlot) {
        if (hjq.JA() != null) {
            JXf jXf = new JXf(context, hjq, adSlot, this.bzE);
            this.ZAy = jXf;
            jXf.addOnAttachStateChangeListener(this.YF);
        } else {
            pc pcVar = new pc(context, hjq, adSlot, this.bzE);
            this.ZAy = pcVar;
            pcVar.addOnAttachStateChangeListener(this.YF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(boolean z3, hjQ hjq) {
        if (z3 && this.f18482pc.xt() && !this.f18482pc.lw()) {
            this.f18482pc.HFI(true);
            hjQ hjq2 = this.f18482pc;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq2, this.JXf, hjq2.axB());
        }
        Dvk.ed(new C0112ZAy(z3, hjq, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(View view, VN vn, hjQ hjq, String str, qQ.ZAy zAy) {
        com.bytedance.sdk.openadsdk.core.JEb.ed().ZAy(str, zAy);
        this.qQ = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            if (vn != null) {
                jSONObject.put("dynamic_show_type", vn.getDynamicShowType());
                vn.ZAy(jSONObject, hjq);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put(TextureRenderKeys.KEY_IS_ALPHA, view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(hjq, this.JXf, jSONObject);
            com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(hjq);
        } catch (JSONException unused2) {
            com.bytedance.sdk.component.utils.VN.JXf("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.ys;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, hjq.Ds());
        }
        if (hjq.If()) {
            pOH.ZAy(hjq, view);
        }
    }

    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI ZAy(hjQ hjq) {
        if (hjq.Ds() == 4) {
            return com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.qQ.ZAy(this.HFI, this.JXf);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final VN vn, final hjQ hjq) {
        com.bytedance.sdk.openadsdk.core.qQ qQVar;
        if (vn == null || hjq == null) {
            return;
        }
        this.f18482pc = hjq;
        this.cMH = ZAy(hjq);
        this.par = vn;
        final String strZAy = zJF.ZAy();
        final qQ.ZAy zAyPar = par();
        vn.setClosedListenerKey(strZAy);
        vn.setBannerClickClosedListener(zAyPar);
        vn.setBackupListener(new com.bytedance.sdk.component.adexpress.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.2
            @Override // com.bytedance.sdk.component.adexpress.ed.JXf
            public boolean ZAy(ViewGroup viewGroup, int i7) {
                try {
                    vn.VN();
                    if (!ZAy.this.f18482pc.EuA()) {
                        ed edVar = new ed(vn.getContext());
                        edVar.setClosedListenerKey(strZAy);
                        edVar.ZAy(ZAy.this.f18482pc, vn, ZAy.this.cMH);
                        edVar.setAdInteractionListener(ZAy.this.ys);
                        return true;
                    }
                    JEb jEb = new JEb(vn.getContext());
                    jEb.setClosedListenerKey(strZAy);
                    jEb.ZAy(ZAy.this.f18482pc, vn, ZAy.this.cMH);
                    jEb.setAdInteractionListener(ZAy.this.ys);
                    vn.setVastVideoHelper(jEb);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.CjQ) {
            com.bytedance.sdk.openadsdk.core.qQ qQVarZAy = ZAy(vn);
            if (qQVarZAy == null) {
                qQVarZAy = new com.bytedance.sdk.openadsdk.core.qQ(this.HFI, vn, this.QgL.ZAy());
                vn.addView(qQVarZAy);
            }
            qQVar = qQVarZAy;
            qQVar.setAdType(1);
            qQVar.setCallback(new qQ.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.3
                @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
                public void ZAy(boolean z3) {
                    ZAy.this.ZAy(z3, hjq);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
                public void ed() {
                    ZAy zAy = ZAy.this;
                    zAy.ed(zAy.f18482pc);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
                public void ZAy() {
                    if (ZAy.this.uLe != 0) {
                        ZAy.this.cMH();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qQ.ZAy
                public void ZAy(View view) {
                    if (ZAy.this.TH.compareAndSet(false, true)) {
                        ZAy.this.ZAy(view, vn, hjq, strZAy, zAyPar);
                    }
                    pc pcVar = ZAy.this.ZAy;
                    if (pcVar == null || pcVar.getCurView() == null) {
                        return;
                    }
                    ZAy.this.ZAy.getCurView().cMH();
                    ZAy.this.ZAy.getCurView().YF();
                    ZAy.this.ZAy.setIsShow(true);
                }
            });
        } else {
            NK.ZAy(vn, true, 1, this.QgL.ZAy(), new NK.ed() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.4
                @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
                public void ZAy(boolean z3) {
                    ZAy.this.ZAy(z3, hjq);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
                public void ed() {
                    ZAy zAy = ZAy.this;
                    zAy.ed(zAy.f18482pc);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
                public void ZAy() {
                    if (ZAy.this.uLe != 0) {
                        ZAy.this.cMH();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.NK.ed
                public void ZAy(View view, boolean z3) {
                    if (!z3) {
                        com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(ZAy.this.f18482pc, 8);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(ZAy.this.f18482pc, 4);
                    if (ZAy.this.TH.compareAndSet(false, true)) {
                        ZAy.this.ZAy(view, vn, hjq, strZAy, zAyPar);
                    }
                    pc pcVar = ZAy.this.ZAy;
                    if (pcVar == null || pcVar.getCurView() == null) {
                        return;
                    }
                    ZAy.this.ZAy.getCurView().cMH();
                    ZAy.this.ZAy.getCurView().YF();
                    ZAy.this.ZAy.setIsShow(true);
                }
            }, null);
            qQVar = null;
        }
        Context contextZAy = com.bytedance.sdk.component.utils.ed.ZAy(vn);
        if (contextZAy == null) {
            contextZAy = this.HFI;
        }
        com.bytedance.sdk.openadsdk.core.CjQ.JEb jEb = new com.bytedance.sdk.openadsdk.core.CjQ.JEb(contextZAy, hjq, this.JXf, 2);
        jEb.ZAy(vn);
        jEb.ZAy(this);
        jEb.ZAy(this.cMH);
        jEb.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.5
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i7) {
                if (ZAy.this.ys != null) {
                    ZAy.this.ys.onAdClicked();
                }
            }
        });
        vn.setClickListener(jEb);
        com.bytedance.sdk.openadsdk.core.CjQ.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.CjQ.CjQ(this.HFI, hjq, this.JXf, 2);
        cjQ.ZAy((View) vn);
        cjQ.ZAy(this);
        cjQ.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.6
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i7) {
                if (ZAy.this.ys != null) {
                    ZAy.this.ys.onAdClicked();
                }
            }
        });
        VN vn2 = this.par;
        if (vn2 instanceof blP) {
            cjQ.ZAy(((blP) vn2).getVideoController());
        }
        cjQ.ZAy(this.cMH);
        vn.setClickCreativeListener(cjQ);
        if (this.CjQ) {
            return;
        }
        qQVar.setNeedCheckingShow(true);
    }

    private com.bytedance.sdk.openadsdk.core.qQ ZAy(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            try {
                View childAt = viewGroup.getChildAt(i7);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.qQ) {
                    return (com.bytedance.sdk.openadsdk.core.qQ) childAt;
                }
            } catch (Exception unused) {
            }
            return null;
        }
        return null;
    }

    public void ZAy(final com.bytedance.sdk.openadsdk.ZAy.ZAy.ed edVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.blP > 500) {
            this.blP = jCurrentTimeMillis;
            pc pcVar = this.ZAy;
            if (pcVar instanceof JXf) {
                pcVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ZAy.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((JXf) ZAy.this.ZAy).ZAy(edVar);
                    }
                }, 500L);
            }
        }
    }
}
