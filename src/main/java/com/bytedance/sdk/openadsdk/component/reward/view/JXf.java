package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends com.bytedance.sdk.openadsdk.core.CjQ.ZAy {
    private int GEA;
    private int NJ;
    private boolean TH;
    private com.bytedance.sdk.openadsdk.core.ed.ys VN;
    private View YF;
    private float ZAy;
    private FrameLayout blP;
    private int bzE;
    private View uLe;

    public JXf(Context context, String str) {
        super(context, str);
        this.NJ = 1;
        this.ed = context;
    }

    private void CjQ() {
        com.bytedance.sdk.openadsdk.bzE.pc pcVar = new com.bytedance.sdk.openadsdk.bzE.pc(this.ed);
        this.uLe = pcVar;
        ed(pcVar);
        pc();
    }

    private void JEb() {
        com.bytedance.sdk.openadsdk.bzE.HFI hfi = new com.bytedance.sdk.openadsdk.bzE.HFI(this.ed);
        this.uLe = hfi;
        ed(hfi);
        pc();
        HFI();
    }

    private void QgL() {
        com.bytedance.sdk.openadsdk.bzE.qQ qQVar = new com.bytedance.sdk.openadsdk.bzE.qQ(this.ed);
        this.uLe = qQVar;
        ed(qQVar);
        pc();
    }

    private void TH() {
        com.bytedance.sdk.openadsdk.bzE.JEb jEb = new com.bytedance.sdk.openadsdk.bzE.JEb(this.ed);
        this.uLe = jEb;
        ed(jEb);
        pc();
        HFI();
    }

    private void cMH() {
        com.bytedance.sdk.openadsdk.bzE.CjQ cjQ = new com.bytedance.sdk.openadsdk.bzE.CjQ(this.ed);
        this.uLe = cjQ;
        ed(cjQ);
        pc();
    }

    private float getHeightDp() {
        return DZJ.JXf(this.ed, DZJ.QgL(this.ed));
    }

    private float getWidthDp() {
        return DZJ.JXf(this.ed, DZJ.TH(this.ed));
    }

    private void par() {
        View ysVar = new com.bytedance.sdk.openadsdk.bzE.ys(this.ed);
        this.uLe = ysVar;
        ed(ysVar);
        this.blP = (FrameLayout) this.uLe.findViewById(NJ.tnr);
        ImageView imageView = (ImageView) this.uLe.findViewById(NJ.JA);
        TextView textView = (TextView) this.uLe.findViewById(NJ.gK);
        View viewFindViewById = this.uLe.findViewById(520093739);
        ZAy(this.blP, imageView);
        textView.setText(getDescription());
        JXf(this.blP);
        JXf(imageView);
        JXf(textView);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.JXf);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.JXf.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JXf.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JXf.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JXf.this).HFI);
                } catch (Throwable th) {
                    VN.JXf("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void qQ() {
        com.bytedance.sdk.openadsdk.bzE.ed edVar = new com.bytedance.sdk.openadsdk.bzE.ed(this.ed);
        this.uLe = edVar;
        ed(edVar);
        pc();
        HFI();
    }

    @Override // com.bytedance.sdk.openadsdk.core.CjQ.ZAy
    public void ZAy(View view, int i7, com.bytedance.sdk.openadsdk.core.model.NJ nj) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.blP;
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.ed.ys ysVar) {
        this.VN = ysVar;
    }

    public void setIsMute(boolean z3) {
        this.TH = z3;
        View view = this.YF;
        if (view != null && (view instanceof com.bytedance.sdk.openadsdk.core.QgL.ed.HFI)) {
            ((com.bytedance.sdk.openadsdk.core.QgL.ed.HFI) view).ZAy(z3, "interactionStyle");
        }
    }

    private void HFI() {
        TextView textView = (TextView) this.uLe.findViewById(NJ.DE);
        if (textView != null) {
            textView.setText(getDescription());
            JXf(textView);
        }
    }

    private void JXf() {
        com.bytedance.sdk.openadsdk.bzE.ZAy zAy = new com.bytedance.sdk.openadsdk.bzE.ZAy(this.ed);
        this.uLe = zAy;
        ed(zAy);
        pc();
        HFI();
    }

    private void ed() {
        this.qQ = DZJ.ed(this.ed, this.bzE);
        this.CjQ = DZJ.ed(this.ed, this.GEA);
        int i7 = (int) (this.ZAy * 1000.0f);
        if (this.NJ == 1) {
            if (i7 == 666) {
                ys();
                return;
            }
            if (i7 == 1000) {
                JXf();
                return;
            }
            if (i7 == 1500) {
                par();
                return;
            } else if (i7 == 1777) {
                TH();
                return;
            } else {
                ZAy(0.562f);
                QgL();
                return;
            }
        }
        if (i7 == 562) {
            JEb();
            return;
        }
        if (i7 == 666) {
            qQ();
            return;
        }
        if (i7 == 1000) {
            JXf();
        } else if (i7 == 1500) {
            CjQ();
        } else {
            ZAy(1.777f);
            cMH();
        }
    }

    private void pc() {
        this.blP = (FrameLayout) this.uLe.findViewById(NJ.tnr);
        ImageView imageView = (ImageView) this.uLe.findViewById(NJ.NfI);
        uLe ule = (uLe) this.uLe.findViewById(NJ.bhT);
        TextView textView = (TextView) this.uLe.findViewById(NJ.JJJ);
        TextView textView2 = (TextView) this.uLe.findViewById(NJ.RUe);
        View viewFindViewById = this.uLe.findViewById(520093739);
        if (!TextUtils.isEmpty(this.JXf.sl())) {
            textView2.setText(this.JXf.sl());
        }
        ZAy(this.blP, imageView);
        if (this.JXf.DX() != null && !TextUtils.isEmpty(this.JXf.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.JXf.DX().ZAy(), this.JXf.DX().ed(), this.JXf.DX().JXf(), ule, this.JXf);
        }
        textView.setText(getTitle());
        JXf(this.blP);
        JXf(imageView);
        JXf(ule);
        JXf(textView);
        JXf(textView2);
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.JXf);
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.JXf.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.ZAy(((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JXf.this).ed, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JXf.this).JXf, ((com.bytedance.sdk.openadsdk.core.CjQ.ZAy) JXf.this).HFI);
                } catch (Throwable th) {
                    VN.JXf("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    private void ys() {
        com.bytedance.sdk.openadsdk.bzE.JXf jXf = new com.bytedance.sdk.openadsdk.bzE.JXf(this.ed);
        this.uLe = jXf;
        ed(jXf);
        pc();
        HFI();
    }

    public void ZAy(hjQ hjq, float f5, int i7, int i9, int i10) {
        this.ZAy = f5;
        this.NJ = i7;
        this.JXf = hjq;
        this.HFI = "fullscreen_interstitial_ad";
        this.bzE = i9;
        this.GEA = i10;
        ZAy(this.JEb);
        ed();
    }

    private void JXf(View view) {
        if (view == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ed.ed zAy = this.VN;
        if (zAy == null) {
            Context context = this.ed;
            hjQ hjq = this.JXf;
            String str = this.HFI;
            zAy = new com.bytedance.sdk.openadsdk.core.ed.ZAy(context, hjq, str, pOH.ZAy(str));
            zAy.ZAy(ZAy(this.JXf, this.ed));
        }
        view.setOnTouchListener(zAy);
        view.setOnClickListener(zAy);
    }

    private void ZAy(FrameLayout frameLayout, ImageView imageView) {
        hjQ hjq = this.JXf;
        if (hjq == null) {
            return;
        }
        boolean zYs = hjQ.ys(hjq);
        if (this.JXf.JA() != null && zYs) {
            DZJ.ZAy((View) imageView, 8);
            DZJ.ZAy((View) frameLayout, 0);
        } else {
            ZAy(imageView);
            DZJ.ZAy((View) imageView, 0);
            DZJ.ZAy((View) frameLayout, 8);
        }
    }

    private void ed(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    private void ZAy(ImageView imageView) {
        List<YF> listSSc;
        YF yf;
        hjQ hjq = this.JXf;
        if (hjq == null || (listSSc = hjq.sSc()) == null || listSSc.size() <= 0 || (yf = listSSc.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yf).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(this.JXf, yf.ZAy(), imageView));
    }

    private com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI ZAy(hjQ hjq, Context context) {
        if (hjq != null && hjq.Ds() == 4) {
            return new com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.pc(context, this.HFI);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(float r10) {
        /*
            r9 = this;
            float r0 = r9.getHeightDp()
            float r1 = r9.getWidthDp()
            int r2 = r9.NJ
            r3 = 2
            if (r2 != r3) goto L16
            float r2 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.min(r0, r1)
            goto L1e
        L16:
            float r2 = java.lang.Math.min(r0, r1)
            float r0 = java.lang.Math.max(r0, r1)
        L1e:
            int r1 = r9.NJ
            if (r1 == r3) goto L38
            android.content.Context r1 = r9.ed
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r1 = com.bytedance.sdk.openadsdk.utils.DZJ.JXf(r1)
            if (r1 == 0) goto L38
            android.content.Context r1 = r9.ed
            float r4 = com.bytedance.sdk.openadsdk.utils.DZJ.ZAy()
            int r1 = com.bytedance.sdk.openadsdk.utils.DZJ.JXf(r1, r4)
            float r1 = (float) r1
            float r0 = r0 - r1
        L38:
            int r1 = r9.NJ
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1120403456(0x42c80000, float:100.0)
            r6 = 1101004800(0x41a00000, float:20.0)
            r7 = 20
            r8 = 0
            if (r1 == r3) goto L5b
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L71
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 == 0) goto L71
            float r2 = r2 - r6
            float r2 = r2 - r6
            float r2 = r2 / r10
            float r0 = r0 - r2
            float r0 = r0 / r4
            float r10 = java.lang.Math.max(r0, r8)
            int r10 = (int) r10
            r0 = r7
            r1 = r0
            r7 = r10
            goto L75
        L5b:
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 == 0) goto L71
            int r1 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r1 == 0) goto L71
            float r0 = r0 - r6
            float r0 = r0 - r6
            float r0 = r0 * r10
            float r2 = r2 - r0
            float r2 = r2 / r4
            float r10 = java.lang.Math.max(r2, r8)
            int r10 = (int) r10
            r0 = r10
            r1 = r0
            r10 = r7
            goto L75
        L71:
            r7 = 0
            r10 = r7
            r0 = r10
            r1 = r0
        L75:
            android.content.Context r2 = r9.ed
            float r3 = (float) r7
            int r2 = com.bytedance.sdk.openadsdk.utils.DZJ.ed(r2, r3)
            android.content.Context r3 = r9.ed
            float r10 = (float) r10
            int r10 = com.bytedance.sdk.openadsdk.utils.DZJ.ed(r3, r10)
            android.content.Context r3 = r9.ed
            float r0 = (float) r0
            int r0 = com.bytedance.sdk.openadsdk.utils.DZJ.ed(r3, r0)
            android.content.Context r3 = r9.ed
            float r1 = (float) r1
            int r1 = com.bytedance.sdk.openadsdk.utils.DZJ.ed(r3, r1)
            android.content.Context r3 = r9.ed
            android.app.Activity r3 = (android.app.Activity) r3
            android.view.Window r3 = r3.getWindow()
            android.view.View r3 = r3.getDecorView()
            r3.setPadding(r0, r2, r1, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.view.JXf.ZAy(float):void");
    }
}
