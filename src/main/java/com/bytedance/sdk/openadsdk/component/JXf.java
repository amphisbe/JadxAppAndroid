package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.N;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.HFI;
import com.bytedance.sdk.openadsdk.component.JEb.ys;
import com.bytedance.sdk.openadsdk.core.ed.ed;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.widget.NJ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uLe;
import com.bytedance.sdk.openadsdk.core.ys.CjQ;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.uLe;
import com.google.android.gms.internal.consent_sdk.a;
import com.kuaishou.weapon.p0.t;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    protected FrameLayout CjQ;
    private PAGLogoView GEA;
    protected final int HFI;
    protected View JEb;
    protected final boolean JXf;
    private CjQ NJ;
    protected final com.bytedance.sdk.openadsdk.component.CjQ.ZAy QgL;
    private RelativeLayout TH;
    private CjQ VN;
    private com.bytedance.sdk.openadsdk.core.ys.pc Vgq;
    private uLe YF;
    protected final Activity ZAy;
    private View Ztl;
    private CjQ blP;
    private ImageView bzE;
    protected com.bytedance.sdk.openadsdk.core.ys.pc cMH;
    protected final hjQ ed;
    private final com.bytedance.sdk.openadsdk.component.JEb.CjQ hjQ = new com.bytedance.sdk.openadsdk.component.JEb.CjQ();
    private float lw;
    private float nZD;
    protected CjQ par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected final FrameLayout f18407pc;
    protected int qQ;
    private NJ uH;
    private ImageView uLe;
    private com.bytedance.sdk.openadsdk.component.CjQ.JXf ycf;
    protected final com.bytedance.sdk.openadsdk.component.ZAy ys;
    private CjQ zJF;

    public static class ZAy implements HFI.JXf {
        WeakReference<Activity> ZAy;
        private final WeakReference<JXf> ed;

        public ZAy(Activity activity, JXf jXf) {
            this.ZAy = new WeakReference<>(activity);
            this.ed = new WeakReference<>(jXf);
        }

        @Override // com.bytedance.sdk.openadsdk.component.HFI.JXf
        public void ZAy(Object obj) {
            JXf jXf;
            if (this.ZAy.get() == null || this.ZAy.get().isFinishing() || (jXf = this.ed.get()) == null) {
                return;
            }
            jXf.ZAy(obj);
        }
    }

    public static class ed implements uLe.ZAy {
        private final WeakReference<JXf> ZAy;

        public ed(JXf jXf) {
            this.ZAy = new WeakReference<>(jXf);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.uLe.ZAy
        public void ZAy() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.uLe.ZAy
        public void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar) {
            JXf jXf;
            if (!edVar.ys() || (jXf = this.ZAy.get()) == null) {
                return;
            }
            jXf.ZAy(edVar);
            if (edVar.ed() != null) {
                jXf.ZAy(edVar.ZAy());
            }
        }
    }

    public JXf(Activity activity, hjQ hjq, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.ZAy zAy, int i7, boolean z3, com.bytedance.sdk.openadsdk.component.CjQ.ZAy zAy2) {
        this.ZAy = activity;
        this.ed = hjq;
        this.f18407pc = frameLayout;
        this.qQ = i7;
        this.JXf = z3;
        this.ys = zAy;
        this.HFI = hjq.mwh();
        this.QgL = zAy2;
    }

    private void CjQ() {
        boolean z3;
        this.hjQ.ZAy();
        this.NJ.setText(this.ed.sl());
        if (this.ed.zJF()) {
            JEb();
            return;
        }
        if (this.JXf) {
            ed(0);
            ZAy(8);
            if (ZAy(this.CjQ)) {
                this.ys.JXf();
            } else {
                this.ys.pc();
            }
            HFI.ZAy(this.ed, new ZAy(this.ZAy, this), 25);
        } else {
            ed(8);
            ZAy(0);
            cMH();
            this.ys.JXf();
        }
        boolean z7 = true;
        if (this.zJF == null) {
            z3 = false;
        } else {
            if (TextUtils.isEmpty(this.ed.gK())) {
                if (this.ed.VR() != null) {
                    this.zJF.setText(this.ed.VR().ed());
                }
                z3 = false;
            } else {
                this.zJF.setText(this.ed.gK());
            }
            z3 = true;
        }
        if (this.Vgq != null) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.ed.DX(), this.Vgq, this.ed);
        }
        NJ nj = this.uH;
        if (nj != null) {
            DZJ.ZAy((TextView) null, nj, this.ed);
            if (this.ed.VR() == null || this.ed.VR().pc() < 0.0d) {
                this.uH.setVisibility(8);
                z7 = z3;
            }
        } else {
            z7 = z3;
        }
        View view = this.Ztl;
        if (view != null) {
            view.setVisibility(z7 ? 0 : 8);
        }
    }

    private void JEb() {
        if (this.blP != null) {
            if (this.ed.VR() != null && !TextUtils.isEmpty(this.ed.VR().ed())) {
                this.blP.setText(this.ed.VR().ed());
            } else if (TextUtils.isEmpty(this.ed.gK())) {
                this.blP.setVisibility(8);
            } else {
                this.blP.setText(this.ed.gK());
            }
        }
        if (this.VN != null) {
            if (TextUtils.isEmpty(this.ed.BVN())) {
                this.VN.setVisibility(8);
            } else {
                this.VN.setText(this.ed.BVN());
            }
        }
        if (this.YF != null && this.ed.DX() != null && !TextUtils.isEmpty(this.ed.DX().ZAy())) {
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.ed.DX().ZAy(), this.ed.DX().ed(), this.ed.DX().JXf(), this.YF, this.ed);
        }
        this.ys.JXf();
    }

    private void cMH() {
        YF yf = this.ed.sSc().get(0);
        com.bytedance.sdk.openadsdk.utils.uLe.ZAy(new com.bytedance.sdk.openadsdk.YF.ZAy(yf.ZAy(), yf.qQ()), yf.ed(), yf.JXf(), new ed(this), com.bytedance.sdk.openadsdk.component.qQ.ZAy.ed(TextUtils.isEmpty(yf.qQ()) ? com.bytedance.sdk.component.utils.ys.ZAy(yf.ZAy()) : yf.qQ()).getParent(), 25);
    }

    public void HFI() {
        this.JEb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.JXf.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.ZAy zAy = JXf.this.ys;
                if (zAy != null) {
                    zAy.ed(view);
                }
            }
        });
        this.cMH.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.JXf.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.ZAy zAy = JXf.this.ys;
                if (zAy != null) {
                    zAy.ZAy(view);
                }
            }
        });
    }

    public void JXf() {
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf = this.ycf;
        if (jXf != null) {
            jXf.QgL();
        }
    }

    public JSONObject ZAy(JSONObject jSONObject) {
        return null;
    }

    public void ed() {
        if (this.ed.Jk()) {
            this.ys.JXf();
        } else {
            CjQ();
        }
    }

    public int pc() {
        return -1;
    }

    public com.bytedance.sdk.openadsdk.component.CjQ.JXf qQ() {
        return this.ycf;
    }

    public void ys() {
    }

    public void ZAy(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.JEb.JXf pcVar = new com.bytedance.sdk.openadsdk.component.JEb.pc(this.ZAy, this.ed);
        int iUk = this.ed.uk();
        if (iUk == 5) {
            pcVar = new com.bytedance.sdk.openadsdk.component.JEb.HFI(this.ZAy, this.ed);
        } else if (iUk == 4) {
            pcVar = new com.bytedance.sdk.openadsdk.component.JEb.ys(this.ZAy, this.ed);
        }
        this.TH = pcVar;
        viewGroup.addView(pcVar);
        this.uLe = pcVar.getBackImage();
        this.CjQ = pcVar.getVideoContainer();
        this.bzE = pcVar.getImageView();
        this.NJ = pcVar.getClickButton();
        this.GEA = pcVar.getAdLogo();
        this.zJF = pcVar.getAdTitleTextView();
        this.Vgq = pcVar.getAdIconView();
        this.uH = pcVar.getScoreBar();
        this.Ztl = pcVar.getOverlayLayout();
        if (this.ed.zJF()) {
            this.YF = pcVar.getIconOnlyView();
            this.blP = pcVar.getTitle();
            this.VN = pcVar.getContent();
        }
        if (pcVar.getDspAdChoice() != null) {
            pcVar.getDspAdChoice().ZAy(14, this.ed);
        }
        if (!this.ed.Jk()) {
            this.hjQ.ZAy(pcVar, this.ed, this.lw, this.nZD, this.JXf);
        }
        this.JEb = pcVar.getTopDisLike();
        this.cMH = pcVar.getTopSkip();
        this.par = pcVar.getTopCountDown();
        if (pcVar instanceof com.bytedance.sdk.openadsdk.component.JEb.ys) {
            ((com.bytedance.sdk.openadsdk.component.JEb.ys) pcVar).setRenderListener(new ys.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.JXf.1
                @Override // com.bytedance.sdk.openadsdk.component.JEb.ys.ZAy
                public void ZAy(View view, int i7) {
                    JXf.this.ys.ys();
                }
            });
        }
    }

    private void ed(int i7) {
        DZJ.ZAy((View) this.CjQ, i7);
    }

    public void ZAy() {
        this.GEA.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.JXf.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    JXf jXf = JXf.this;
                    TTWebsiteActivity.ZAy(jXf.ZAy, jXf.ed, "open_ad");
                } catch (Throwable th) {
                    VN.JXf("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        HFI();
        if (this.ed.Jk()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.ZAy.ZAy ZAy2 = com.bytedance.sdk.openadsdk.component.ZAy.ed.ZAy(this.ed, this.ZAy, this.QgL);
        ZAy2.ZAy(new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.component.JXf.3
            @Override // com.bytedance.sdk.openadsdk.core.ed.ed.ZAy
            public void ZAy(View view, int i7) {
                JXf.this.ys.ys();
            }
        });
        ZAy2.ZAy(this.ycf);
        if (this.ed.RW() == 1) {
            this.TH.setOnClickListener(ZAy2);
            this.TH.setOnTouchListener(ZAy2);
        }
        this.NJ.setOnClickListener(ZAy2);
        this.NJ.setOnTouchListener(ZAy2);
    }

    public boolean ZAy(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.CjQ.JXf jXf = new com.bytedance.sdk.openadsdk.component.CjQ.JXf(this.ZAy);
        this.ycf = jXf;
        return jXf.ZAy(frameLayout, this.ys, this.ed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.uLe.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.uLe.ZAy().getResources(), (Bitmap) obj));
            }
        } catch (Throwable unused) {
            VN.JXf("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.YF.ZAy.ed edVar) {
        if (edVar.ed() != null) {
            this.bzE.setImageBitmap(edVar.ed());
            return;
        }
        Drawable drawablePc = edVar.pc();
        if (drawablePc != null) {
            this.bzE.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (Build.VERSION.SDK_INT >= 28 && a.s(drawablePc)) {
                a.g(drawablePc).start();
            }
            this.bzE.setImageDrawable(drawablePc);
            return;
        }
        if (this.ed.sSc() == null || this.ed.sSc().get(0) == null) {
            return;
        }
        Drawable drawableZAy = com.bytedance.sdk.openadsdk.utils.uLe.ZAy(edVar.JXf(), this.ed.sSc().get(0).ed());
        this.bzE.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.bzE.setImageDrawable(drawableZAy);
    }

    public void ZAy(int i7) {
        DZJ.ZAy((View) this.bzE, i7);
    }

    public void ZAy(float f5, float f10) {
        this.lw = f5;
        this.nZD = f10;
    }

    public void ZAy(int i7, boolean z3) {
        CjQ cjQ;
        if (this.cMH == null || (cjQ = this.par) == null) {
            return;
        }
        if (z3) {
            if (cjQ.getVisibility() != 8) {
                this.par.setVisibility(8);
            }
            if (this.cMH.getVisibility() != 0) {
                this.cMH.setVisibility(0);
                return;
            }
            return;
        }
        this.par.setText(N.i(i7, t.f21490g));
        if (this.par.getVisibility() != 0) {
            this.par.setVisibility(0);
        }
    }
}
