package com.bytedance.sdk.openadsdk.core.CjQ;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.CjQ.ys;
import com.bytedance.sdk.openadsdk.core.Ztl;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private ScheduledFuture<?> CjQ;
    private int HFI;
    private int JEb;
    private ZAy JXf;
    com.bytedance.sdk.openadsdk.core.model.hjQ ZAy;
    private final Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.ed.GEA f18462pc;
    private int qQ;
    private VN ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.CjQ.JXf$JXf, reason: collision with other inner class name */
    public interface InterfaceC0108JXf {
        void ZAy();

        void ZAy(int i7, int i9);

        void ZAy(String str);

        void ed(String str);
    }

    public static class ZAy implements com.bytedance.sdk.component.adexpress.ed.pc<View>, ys.ed {
        private FrameLayout CjQ;
        private PAGExpressAdWrapperListener GEA;
        private final int HFI;
        private com.bytedance.sdk.openadsdk.core.model.hjQ JEb;
        private TTDislikeDialogAbstract JXf;
        private ys QgL;
        private int TH;
        AtomicBoolean ZAy = new AtomicBoolean(false);
        private com.bytedance.sdk.component.adexpress.ed.qQ bzE;
        private final int cMH;
        private com.bytedance.sdk.openadsdk.JXf.JXf ed;
        private String par;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private String f18463pc;
        private final int qQ;
        private final Context ys;

        public ZAy(Context context, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, int i7, int i9, String str, int i10) {
            this.par = str;
            if (hjq != null && hjq.RU()) {
                this.par = "fullscreen_interstitial_ad";
            }
            this.ys = context;
            this.HFI = i7;
            this.qQ = i9;
            this.JEb = hjq;
            this.cMH = DZJ.ed(context, 3.0f);
            this.TH = i10;
            HFI();
        }

        private ys CjQ() {
            ys ysVarEd = pc.ZAy().ed();
            this.QgL = ysVarEd;
            if (ysVarEd == null) {
                this.QgL = new ys(this.ys);
            }
            pc.ZAy().JXf(this.QgL);
            this.QgL.ZAy(this.JEb, this, this.par);
            this.QgL.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.QgL;
        }

        private void HFI() {
            FrameLayout frameLayout = new FrameLayout(this.ys);
            this.CjQ = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.HFI, this.qQ);
            }
            layoutParams.width = this.HFI;
            layoutParams.height = this.qQ;
            layoutParams.gravity = 17;
            this.CjQ.setLayoutParams(layoutParams);
            ys ysVarCjQ = CjQ();
            this.CjQ.addView(ysVarCjQ);
            View viewQQ = qQ();
            this.CjQ.addView(viewQQ);
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JEb;
            if (hjq != null && hjq.RU()) {
                ysVarCjQ.setBackgroundColor(-16777216);
                ysVarCjQ.ZAy(((Activity) this.ys).findViewById(com.bytedance.sdk.openadsdk.utils.NJ.ufH), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            ysVarCjQ.ZAy(viewQQ, friendlyObstructionPurpose);
            Context context = this.ys;
            if (context == null || !(context instanceof Activity)) {
                return;
            }
            View viewFindViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.NJ.Jk);
            if (viewFindViewById != null) {
                ysVarCjQ.ZAy(viewFindViewById, friendlyObstructionPurpose);
            }
            View viewFindViewById2 = ((Activity) this.ys).findViewById(com.bytedance.sdk.openadsdk.utils.NJ.ATA);
            if (viewFindViewById2 != null) {
                ysVarCjQ.ZAy(viewFindViewById2, friendlyObstructionPurpose);
            }
        }

        private View qQ() {
            PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.ys, this.JEb);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.JEb;
            if (hjq == null || !hjq.RU()) {
                int i7 = this.cMH;
                layoutParams.topMargin = i7;
                layoutParams.leftMargin = i7;
            } else {
                layoutParams.leftMargin = DZJ.ed(this.ys, 20.0f);
                layoutParams.bottomMargin = DZJ.ed(this.ys, 20.0f);
                layoutParams.gravity = 8388691;
            }
            pAGLogoViewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams);
            pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.JXf.ZAy.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTWebsiteActivity.ZAy(ZAy.this.ys, ZAy.this.JEb, ZAy.this.par);
                }
            });
            return pAGLogoViewCreatePAGLogoViewByMaterial;
        }

        @Override // com.bytedance.sdk.component.adexpress.ed.pc
        public int JXf() {
            return 5;
        }

        @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
        public View ZAy() {
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
        public void k_() {
            if (this.bzE != null) {
                com.bytedance.sdk.component.adexpress.ed.bzE bze = new com.bytedance.sdk.component.adexpress.ed.bzE();
                bze.ZAy(true);
                bze.ZAy(DZJ.JXf(this.ys, this.HFI));
                bze.ed(DZJ.JXf(this.ys, this.qQ));
                this.bzE.ZAy(this.CjQ, bze);
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.ed.pc
        public View ys() {
            return this.CjQ;
        }

        @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
        public View ed() {
            FrameLayout frameLayout = this.CjQ;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        public void pc() {
            this.CjQ = null;
            this.ed = null;
            this.JXf = null;
            this.bzE = null;
            this.JEb = null;
            ys ysVar = this.QgL;
            if (ysVar != null) {
                ysVar.NJ();
                pc.ZAy().ZAy(this.QgL);
            }
            this.ZAy.set(true);
        }

        @Override // com.bytedance.sdk.component.adexpress.ed.pc
        public void ZAy(com.bytedance.sdk.component.adexpress.ed.qQ qQVar) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq;
            if (this.ZAy.get()) {
                return;
            }
            if (this.ys != null && (hjq = this.JEb) != null) {
                this.bzE = qQVar;
                if (TextUtils.isEmpty(hjq.Xs())) {
                    qQVar.ZAy(106, "dsp data is null");
                    return;
                } else {
                    this.QgL.VN();
                    return;
                }
            }
            qQVar.ZAy(106, "material null");
        }

        public void ZAy(Ztl ztl) {
            if (ztl instanceof com.bytedance.sdk.openadsdk.JXf.JXf) {
                this.ed = (com.bytedance.sdk.openadsdk.JXf.JXf) ztl;
            }
        }

        public void ZAy(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.hjQ hjq;
            if (tTDislikeDialogAbstract != null && (hjq = this.JEb) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(hjq.ae(), this.JEb.bZe());
            }
            this.JXf = tTDislikeDialogAbstract;
        }

        public void ZAy(String str) {
            this.f18463pc = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
        public void ZAy(View view, int i7) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.GEA;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.CjQ.ys.ed
        public void ZAy(int i7, int i9) {
            com.bytedance.sdk.component.adexpress.ed.qQ qQVar = this.bzE;
            if (qQVar != null) {
                qQVar.ZAy(i7, "render fail");
            }
        }

        public void ZAy(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.GEA = pAGExpressAdWrapperListener;
        }
    }

    public static class ed implements Runnable {
        InterfaceC0108JXf ZAy;

        public ed(InterfaceC0108JXf interfaceC0108JXf) {
            this.ZAy = interfaceC0108JXf;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0108JXf interfaceC0108JXf = this.ZAy;
            if (interfaceC0108JXf != null) {
                interfaceC0108JXf.ZAy(107, 107);
            }
        }
    }

    public JXf(Context context, VN vn, com.bytedance.sdk.openadsdk.core.model.hjQ hjq, String str) {
        this.ZAy = hjq;
        this.ed = context;
        this.ys = vn;
        ZAy(vn);
        this.JXf = new ZAy(context, hjq, this.HFI, this.qQ, str, this.JEb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        try {
            ScheduledFuture<?> scheduledFuture = this.CjQ;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.CjQ.cancel(false);
            this.CjQ = null;
        } catch (Throwable unused) {
        }
    }

    private void ZAy(VN vn) {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.ZAy;
        if (hjq != null && hjq.RU()) {
            this.HFI = -1;
            this.qQ = -1;
            return;
        }
        YF yfZAy = com.bytedance.sdk.openadsdk.core.JXf.ed.ZAy(vn.getExpectExpressWidth(), vn.getExpectExpressHeight());
        this.JEb = yfZAy.ZAy;
        if (vn.getExpectExpressWidth() <= 0 || vn.getExpectExpressHeight() <= 0) {
            int iJXf = DZJ.JXf(this.ed);
            this.HFI = iJXf;
            this.qQ = Float.valueOf(iJXf / yfZAy.ed).intValue();
        } else {
            this.HFI = DZJ.ed(this.ed, vn.getExpectExpressWidth());
            this.qQ = DZJ.ed(this.ed, vn.getExpectExpressHeight());
        }
        int i7 = this.HFI;
        if (i7 <= 0 || i7 <= DZJ.JXf(this.ed)) {
            return;
        }
        this.HFI = DZJ.JXf(this.ed);
        this.qQ = Float.valueOf(this.qQ * (DZJ.JXf(this.ed) / this.HFI)).intValue();
    }

    public void ed() {
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.pc();
            this.JXf = null;
        }
        JXf();
        this.f18462pc = null;
        this.ys = null;
    }

    public void ZAy(com.bytedance.sdk.component.adexpress.ed.GEA gea) {
        this.f18462pc = gea;
    }

    public void ZAy() {
        com.bytedance.sdk.openadsdk.core.model.hjQ hjq = this.ZAy;
        if (hjq != null && hjq.RU()) {
            this.CjQ = Dvk.ZAy().schedule(new ed(this.JXf.QgL), com.bytedance.sdk.openadsdk.core.uLe.pc().ycf(), TimeUnit.MILLISECONDS);
        }
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(new com.bytedance.sdk.component.adexpress.ed.qQ() { // from class: com.bytedance.sdk.openadsdk.core.CjQ.JXf.1
                @Override // com.bytedance.sdk.component.adexpress.ed.qQ
                public void ZAy(View view, com.bytedance.sdk.component.adexpress.ed.bzE bze) {
                    if (JXf.this.ys == null || view == null) {
                        if (JXf.this.f18462pc != null) {
                            JXf.this.f18462pc.a_(106);
                        }
                    } else if (JXf.this.f18462pc != null) {
                        JXf.this.f18462pc.ZAy(JXf.this.JXf, bze);
                    }
                    JXf.this.JXf();
                }

                @Override // com.bytedance.sdk.component.adexpress.ed.qQ
                public void ZAy(int i7, String str) {
                    if (JXf.this.f18462pc != null) {
                        JXf.this.f18462pc.a_(106);
                    }
                    JXf.this.JXf();
                }
            });
            View viewYs = this.JXf.ys();
            this.ys.removeView(viewYs);
            if (viewYs.getParent() != null) {
                ((ViewGroup) viewYs.getParent()).removeView(viewYs);
            }
            this.ys.addView(viewYs, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.ed.GEA gea = this.f18462pc;
        if (gea != null) {
            gea.a_(106);
        }
    }

    public void ZAy(Ztl ztl) {
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(ztl);
        }
    }

    public void ZAy(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(tTDislikeDialogAbstract);
        }
    }

    public void ZAy(String str) {
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(str);
        }
    }

    public void ZAy(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        ZAy zAy = this.JXf;
        if (zAy != null) {
            zAy.ZAy(pAGExpressAdWrapperListener);
        }
    }
}
