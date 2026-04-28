package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.adexpress.ed.bzE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.GEA;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class QgL {
    View CjQ;
    public VN GEA;
    FrameLayout HFI;
    PAGLogoView JEb;
    protected final com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy JXf;
    com.bytedance.sdk.openadsdk.core.ys.HFI NJ;
    GEA QgL;
    private int VN;
    private final boolean YF;
    private final String blP;
    ImageView cMH;
    final Activity ed;
    private com.bytedance.sdk.openadsdk.core.widget.par hjQ;
    private ys lw;
    private boolean nZD;
    RelativeLayout par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    final hjQ f18446pc;
    View qQ;
    ImageView ys;
    int ZAy = 3;
    protected int TH = 0;
    protected final AtomicBoolean bzE = new AtomicBoolean(false);
    Runnable uLe = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.QgL.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                hjQ hjq = QgL.this.f18446pc;
                if ((hjq == null || !hjq.RU()) && (imageView = QgL.this.ys) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    QgL.this.JXf.SEt.ZAy(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };

    public QgL(com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy) {
        this.JXf = zAy;
        this.ed = zAy.DZJ;
        this.f18446pc = zAy.ed;
        this.blP = zAy.ys;
        this.YF = zAy.f18437pc;
    }

    private void YF() {
        RelativeLayout relativeLayout;
        ys ysVar = (ys) this.JXf.pOH.findViewById(NJ.QgL);
        this.lw = ysVar;
        ysVar.ZAy(this.JXf);
        com.bytedance.sdk.openadsdk.core.widget.par parVar = (com.bytedance.sdk.openadsdk.core.widget.par) this.JXf.pOH.findViewById(NJ.pf);
        this.hjQ = parVar;
        if (parVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
            parVar.ZAy(zAy.ed, zAy.ys, null);
        }
        this.JEb = (PAGLogoView) this.JXf.pOH.findViewById(520093757);
        this.cMH = (ImageView) this.JXf.pOH.findViewById(NJ.If);
        this.ys = (ImageView) this.JXf.pOH.findViewById(520093708);
        this.HFI = (FrameLayout) this.JXf.pOH.findViewById(NJ.par);
        this.qQ = this.JXf.pOH.findViewById(NJ.uLe);
        this.CjQ = this.JXf.pOH.findViewById(NJ.gMv);
        this.par = (RelativeLayout) this.JXf.pOH.findViewById(NJ.ATA);
        GEA gea = this.QgL;
        if (gea == null || gea.pc() == null || (relativeLayout = this.par) == null) {
            return;
        }
        relativeLayout.addView(this.QgL.pc(), new LinearLayout.LayoutParams(-1, -1));
        this.QgL.ed();
    }

    public void CjQ() {
        ys ysVar = this.lw;
        if (ysVar == null) {
            return;
        }
        ysVar.ZAy();
    }

    public void GEA() {
        VN vn = this.GEA;
        if (vn != null) {
            vn.qQ();
        }
    }

    public FrameLayout HFI() {
        return this.HFI;
    }

    public boolean JEb() {
        ImageView imageView = this.ys;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void JXf() {
        this.HFI.removeAllViews();
    }

    public void NJ() {
        VN vn = this.GEA;
        if (vn != null) {
            vn.CjQ();
        }
    }

    public void QgL() {
        try {
            GEA gea = this.QgL;
            if (gea != null) {
                gea.JXf();
            }
            RelativeLayout relativeLayout = this.par;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.par;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void TH() {
        try {
            Activity activity = this.JXf.DZJ;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, com.bytedance.sdk.component.utils.hjQ.JEb(activity, "tt_fade_out"));
            if (animationLoadAnimation == null) {
                this.JXf.OB.QgL();
            } else {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.QgL.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        QgL.this.JXf.OB.QgL();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.JXf.OB.ZAy(animationLoadAnimation);
            }
        } catch (Throwable unused) {
            this.JXf.OB.QgL();
        }
    }

    public boolean ZAy() {
        return true;
    }

    public void bzE() {
        VN vn = this.GEA;
        if (vn != null) {
            vn.HFI();
        }
        ImageView imageView = this.ys;
        if (imageView != null) {
            imageView.removeCallbacks(this.uLe);
        }
    }

    public View cMH() {
        return this.ys;
    }

    public void ed() {
        if (this.nZD) {
            return;
        }
        this.nZD = true;
        this.VN = this.JXf.Al;
        if (ZAy()) {
            GEA gea = new GEA(this.JXf);
            this.QgL = gea;
            gea.ZAy();
        }
        YF();
        Activity activity = this.ed;
        hjQ hjq = this.f18446pc;
        String str = this.blP;
        FrameLayout frameLayout = this.HFI;
        com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
        VN vn = new VN(activity, hjq, str, frameLayout, zAy.NK, zAy.pOH);
        this.GEA = vn;
        vn.ZAy();
    }

    public View par() {
        return this.lw;
    }

    public void pc() {
        if (this.JXf.ed.jBV() && Ztl.JXf(this.JXf.ed)) {
            return;
        }
        DZJ.ZAy((View) this.HFI, 8);
        DZJ.ZAy((View) this.hjQ, 8);
        DZJ.ZAy(this.qQ, 8);
        DZJ.ZAy(this.CjQ, 8);
        ed(8);
        DZJ.ZAy((View) this.ys, 8);
        DZJ.ZAy((View) this.JEb, 8);
        DZJ.ZAy((View) this.par, 8);
        DZJ.ZAy((View) this.cMH, 8);
    }

    public void qQ() {
        if (this.cMH.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.cMH.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.cMH.setLayoutParams(marginLayoutParams);
        }
    }

    public void uLe() {
        com.bytedance.sdk.openadsdk.core.ed.ys ysVarYs = this.JXf.Ztl.ys();
        View view = this.lw;
        if (view == null) {
            view = this.JXf.pOH;
        }
        ysVarYs.onClick(view);
    }

    public void ys() {
        int iMG = this.f18446pc.MG();
        this.ZAy = iMG;
        if (iMG == -200) {
            this.ZAy = uLe.pc().bzE(String.valueOf(this.f18446pc.mwh()));
        }
        if (this.ZAy != -1 || ZAy()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf.cA;
        if ((edVar instanceof com.bytedance.sdk.openadsdk.component.reward.ed.pc) || (edVar instanceof com.bytedance.sdk.openadsdk.component.reward.ed.JXf)) {
            return;
        }
        ed(0);
    }

    public void HFI(int i7) {
        DZJ.ZAy((View) this.ys, i7);
        if (i7 == 0 && !this.JXf.cMH.get() && Ztl.qQ(this.JXf.ed)) {
            com.bytedance.sdk.openadsdk.component.reward.ZAy.ZAy zAy = this.JXf;
            com.bytedance.sdk.openadsdk.pc.JXf.ZAy(zAy.ed, zAy.ys, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.JXf.zEM);
        }
    }

    public void JXf(int i7) {
        hjQ hjq = this.f18446pc;
        if (hjq != null && hjq.jBV() && Ztl.JXf(this.f18446pc)) {
            DZJ.ZAy((View) this.hjQ, i7);
        }
    }

    public void ZAy(boolean z3) {
        DZJ.ZAy((View) this.JEb, Ztl.JXf(this.f18446pc) ? 8 : 0);
        DZJ.ZAy((View) this.cMH, (this.f18446pc.EuA() && this.f18446pc.YF()) ? 0 : 8);
        ed(z3);
        if (this.YF) {
            ys();
        }
    }

    public void ys(int i7) {
        int i9 = this.ZAy;
        if (i9 == -1 || i7 != i9 || this.bzE.get()) {
            return;
        }
        ed(0);
        this.bzE.set(true);
        CjQ();
    }

    public void ZAy(int i7) {
        if (this.NJ == null) {
            this.NJ = new com.bytedance.sdk.openadsdk.core.ys.HFI(this.JXf.DZJ);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.NJ.setLayoutParams(layoutParams);
            this.NJ.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.par.ZAy(this.JXf.DZJ, "tt_video_loading_progress_bar"));
            this.JXf.OB.HFI().addView(this.NJ);
        }
        this.NJ.setVisibility(i7);
    }

    public void ed(boolean z3) {
        ImageView imageView;
        int iZAy;
        if (this.VN != 1 && (imageView = this.ys) != null && z3) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (iZAy = ZAy("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iZAy > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = iZAy;
                }
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ed.ed edVar = this.JXf.cA;
        if ((edVar instanceof com.bytedance.sdk.openadsdk.component.reward.ed.pc) || (edVar instanceof com.bytedance.sdk.openadsdk.component.reward.ed.JXf)) {
            return;
        }
        ed(0);
    }

    public void pc(int i7) {
        DZJ.ZAy((View) this.JEb, i7);
    }

    public void ZAy(int i7, int i9) {
        FrameLayout frameLayout;
        if (this.f18446pc.TGa() == 1 && (frameLayout = this.HFI) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int iJXf = DZJ.JXf((Context) this.ed);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.HFI.getLayoutParams();
            layoutParams.width = iJXf;
            int i10 = (iJXf * 9) / 16;
            layoutParams.height = i10;
            this.HFI.setLayoutParams(layoutParams);
            this.TH = (DZJ.ys(this.ed) - i10) / 2;
        }
    }

    public void ed(int i7) {
        hjQ hjq = this.f18446pc;
        if (hjq != null && hjq.EuA() && com.bytedance.sdk.openadsdk.core.model.GEA.ZAy(this.f18446pc)) {
            DZJ.ZAy((View) this.lw, 8);
        } else {
            DZJ.ZAy((View) this.lw, i7);
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.JXf jXf, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        hjQ hjq;
        if (this.HFI != null && (hjq = this.f18446pc) != null && hjq.igG() != null) {
            if (this.f18446pc.igG().HFI && !VN.ed(this.f18446pc)) {
                ZAy((View.OnClickListener) jXf);
                ZAy(jXf);
            } else {
                ZAy(onClickListener);
            }
        }
        hjQ hjq2 = this.f18446pc;
        if (hjq2 != null && hjq2.TGa() == 1) {
            if (this.f18446pc.igG() != null && (view2 = this.qQ) != null) {
                DZJ.ZAy(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.qQ.getLayoutParams();
                layoutParams.height = this.TH;
                this.qQ.setLayoutParams(layoutParams);
                if (this.f18446pc.igG().ed) {
                    this.qQ.setOnClickListener(jXf);
                    this.qQ.setOnTouchListener(onTouchListener);
                } else {
                    this.qQ.setOnClickListener(onClickListener);
                }
            }
            if (this.f18446pc.igG() != null && (view = this.CjQ) != null) {
                DZJ.ZAy(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.CjQ.getLayoutParams();
                layoutParams2.height = this.TH;
                this.CjQ.setLayoutParams(layoutParams2);
                if (this.f18446pc.igG().f18558pc) {
                    this.CjQ.setOnClickListener(jXf);
                    this.CjQ.setOnTouchListener(onTouchListener);
                } else {
                    this.CjQ.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.JEb;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.QgL.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    try {
                        QgL qgL = QgL.this;
                        TTWebsiteActivity.ZAy(qgL.ed, qgL.f18446pc, qgL.blP);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.VN.JXf("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.cMH;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy((int) DZJ.ZAy(uLe.ZAy(), 14.0f, true), this.cMH, this.JXf.ed);
        }
    }

    private int ZAy(String str) {
        Resources resources = this.ed.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void ZAy(View.OnClickListener onClickListener) {
        DZJ.ZAy(this.HFI, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void ZAy(com.bytedance.sdk.openadsdk.core.ed.JXf jXf) {
        DZJ.ZAy((View) this.HFI, (View.OnTouchListener) jXf, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void ZAy(float f5) {
        DZJ.ZAy(this.ys, f5);
    }

    public void ZAy(Animation animation) {
        RelativeLayout relativeLayout = this.par;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void ZAy(int i7, bzE bze) {
        VN vn = this.GEA;
        if (vn != null) {
            vn.ZAy(i7, bze);
        }
    }
}
