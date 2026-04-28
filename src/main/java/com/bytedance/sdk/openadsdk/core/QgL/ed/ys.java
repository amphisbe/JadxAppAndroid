package com.bytedance.sdk.openadsdk.core.QgL.ed;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.component.utils.uH;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.YF;
import com.bytedance.sdk.openadsdk.core.widget.blP;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.NJ;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.bytedance.sdk.openadsdk.utils.par;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ys implements com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ZAy, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed<hjQ>, uH.ZAy, ZAy.InterfaceC0128ZAy, YF.ZAy, blP.ed {
    ImageView CjQ;
    private HFI.ZAy Dvk;
    TextView GEA;
    View HFI;
    View JEb;
    ViewGroup JXf;
    TextView NJ;
    private long OB;
    View QgL;
    com.bytedance.sdk.openadsdk.blP.ZAy.ZAy.HFI RMZ;
    boolean SEt;
    com.bytedance.sdk.openadsdk.core.widget.ZAy TH;
    int VN;
    Context Vgq;
    int YF;
    protected final int ZAy;
    ZAy Ztl;
    int blP;
    TextView bzE;
    View cMH;
    protected final int ed;
    com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf gp;
    int hjQ;
    boolean lU;
    boolean lw;
    com.bytedance.sdk.openadsdk.core.ed.ZAy ms;
    boolean nZD;
    private final String pOH;
    ImageView par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed f18497pc;
    View qQ;
    com.bytedance.sdk.openadsdk.core.ed.ZAy uBq;
    blP uH;
    int uLe;
    int ycf;
    ImageView ys;
    hjQ zJF;

    public ys(Context context, ViewGroup viewGroup, boolean z3, int i7, hjQ hjq, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf, boolean z7) {
        this.ZAy = VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266;
        this.ed = 160;
        this.nZD = true;
        this.lU = true;
        this.SEt = true;
        this.pOH = Build.MODEL;
        if (this instanceof pc) {
            return;
        }
        this.Vgq = uLe.ZAy().getApplicationContext();
        pc(z7);
        this.JXf = viewGroup;
        this.nZD = z3;
        this.ycf = i7;
        this.gp = jXf;
        this.zJF = hjq;
        pc(8);
        ZAy(context, this.JXf);
        pc();
        QgL();
    }

    private boolean zJF() {
        return hjQ.ys(this.zJF) && (!com.bytedance.sdk.openadsdk.core.cMH.pc.ZAy(this.zJF.ju()) ? this.zJF.Tw() == null : this.zJF.DE() == null) && this.zJF.th() == 1;
    }

    public void CjQ() {
        DZJ.ys(this.HFI);
    }

    public void GEA() {
        blP blp = this.uH;
        if (blp != null) {
            blp.ZAy(false);
        }
    }

    public void HFI() {
    }

    public void JEb() {
        pc(8);
        if (ycf()) {
            this.f18497pc.setVisibility(8);
        }
        ImageView imageView = this.CjQ;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        pc(8);
        DZJ.ZAy(this.cMH, 8);
        DZJ.ZAy((View) this.par, 8);
        DZJ.ZAy(this.QgL, 8);
        DZJ.ZAy((View) this.TH, 8);
        DZJ.ZAy((View) this.bzE, 8);
        DZJ.ZAy((View) this.GEA, 8);
        blP blp = this.uH;
        if (blp != null) {
            blp.ZAy(true);
        }
    }

    public void JXf(boolean z3) {
    }

    public boolean NJ() {
        return this.Ztl != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void QgL() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.QgL.ed.ys.QgL():void");
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed TH() {
        return this.f18497pc;
    }

    public void VN() {
        ImageView imageView = this.par;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        com.bytedance.sdk.openadsdk.core.widget.ZAy zAy = this.TH;
        if (zAy != null) {
            zAy.setImageBitmap(null);
        }
    }

    public void YF() {
        DZJ.ZAy((View) this.JXf, 0);
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed edVar = this.f18497pc;
        if (edVar != null) {
            DZJ.ZAy(edVar.getView(), 0);
        }
    }

    public void ZAy(int i7) {
    }

    public void blP() {
        try {
            DZJ.ZAy(this.cMH, 8);
            DZJ.ZAy((View) this.par, 8);
            DZJ.ZAy(this.QgL, 8);
            DZJ.ZAy((View) this.TH, 8);
            DZJ.ZAy((View) this.bzE, 8);
            DZJ.ZAy((View) this.GEA, 8);
            DZJ.ZAy((View) this.NJ, 8);
        } catch (Exception unused) {
        }
    }

    public void bzE() {
        if (this.Ztl == null || this.uH != null) {
            return;
        }
        System.currentTimeMillis();
        blP blp = new blP();
        this.uH = blp;
        blp.ZAy(this.Vgq, this.JXf);
        this.uH.ZAy(this.Ztl, this);
        System.currentTimeMillis();
    }

    public boolean cMH() {
        return false;
    }

    public void ed(ViewGroup viewGroup) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy.InterfaceC0128ZAy
    public long getVideoProgress() {
        if (this.OB <= 0) {
            hjQ hjq = this.zJF;
            if (hjq != null && hjq.JA() != null) {
                this.OB = (long) (this.zJF.JA().HFI() * 1000.0d);
            }
            com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf = this.gp;
            if (jXf != null) {
                this.OB = jXf.JEb();
            }
        }
        return this.OB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.YF.ZAy
    public boolean hjQ() {
        blP blp = this.uH;
        return blp != null && blp.ZAy();
    }

    public boolean lw() {
        return this.lw;
    }

    public boolean nZD() {
        return this.nZD;
    }

    public void par() {
        ZAy(true, false);
    }

    public void pc() {
        this.f18497pc.ZAy(this);
        this.ys.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.ys.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ys.this.NJ()) {
                    TextView textView = ys.this.NJ;
                    if (textView == null || textView.getVisibility() != 0) {
                        ys ysVar = ys.this;
                        ysVar.Ztl.ZAy(ysVar, view);
                    }
                }
            }
        });
    }

    public void qQ() {
        hjQ hjq;
        DZJ.HFI(this.HFI);
        DZJ.HFI(this.qQ);
        if (this.CjQ != null && (hjq = this.zJF) != null && hjq.JA() != null && this.zJF.JA().cMH() != null) {
            DZJ.HFI(this.CjQ);
            com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy(this.zJF.JA().cMH(), this.zJF.JA().JXf(), this.zJF.JA().ed(), this.CjQ, this.zJF);
        }
        if (this.ys.getVisibility() == 0) {
            DZJ.ZAy((View) this.ys, 8);
        }
    }

    public void uLe() {
        DZJ.HFI(this.HFI);
        DZJ.HFI(this.qQ);
        if (this.ys.getVisibility() == 0) {
            DZJ.ZAy((View) this.ys, 8);
        }
    }

    public boolean ycf() {
        return (this.ycf & 4) != 4 || this.nZD;
    }

    public void ys() {
    }

    private void HFI(int i7) {
        DZJ.ZAy(this.QgL, i7);
    }

    private int ys(int i7) {
        if (this.blP <= 0 || this.VN <= 0) {
            return 0;
        }
        int iEd = DZJ.ed(this.Vgq, 228.0f);
        int iEd2 = DZJ.ed(this.Vgq, 160.0f);
        int i9 = (int) (this.VN * ((i7 * 1.0f) / this.blP));
        return i9 > iEd ? iEd : i9 < iEd2 ? iEd2 : i9;
    }

    public void JXf(int i7) {
        DZJ.ZAy((View) this.JXf, 0);
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed edVar = this.f18497pc;
        if (edVar != null) {
            edVar.setVisibility(i7);
        }
    }

    public void ZAy(long j) {
    }

    public void ed(boolean z3) {
    }

    public void ZAy(long j, long j9) {
    }

    public boolean ed(int i7) {
        return false;
    }

    public void pc(boolean z3) {
        this.lU = z3;
        if (z3) {
            com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = this.ms;
            if (zAy != null) {
                zAy.ZAy(true);
            }
            com.bytedance.sdk.openadsdk.core.ed.ZAy zAy2 = this.uBq;
            if (zAy2 != null) {
                zAy2.ZAy(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy3 = this.ms;
        if (zAy3 != null) {
            zAy3.ZAy(false);
        }
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy4 = this.uBq;
        if (zAy4 != null) {
            zAy4.ZAy(false);
        }
    }

    public void ZAy(Message message) {
    }

    public void ed(boolean z3, boolean z7) {
        ImageView imageView = this.ys;
        if (imageView != null) {
            if (z3) {
                imageView.setImageDrawable(par.ZAy(this.Vgq, "tt_play_movebar_textpage"));
            } else {
                imageView.setImageDrawable(par.ZAy(this.Vgq, "tt_stop_movebar_textpage"));
            }
        }
    }

    public void JXf(int i7, int i9) {
        this.blP = i7;
        this.VN = i9;
    }

    public void ZAy(View view, boolean z3) {
    }

    public void ZAy(ViewGroup viewGroup) {
    }

    public void JXf(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.JXf.getParent() == null) {
            viewGroup.addView(this.JXf);
        }
        pc(0);
    }

    public void ZAy(String str) {
    }

    public void ed(int i7, int i9) {
        ViewGroup.LayoutParams layoutParams = this.JXf.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i7 == -1 || i7 == -2 || i7 > 0) {
            layoutParams.width = i7;
        }
        if (i9 == -1 || i9 == -2 || i9 > 0) {
            layoutParams.height = i9;
        }
        this.JXf.setLayoutParams(layoutParams);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed
    public View JXf() {
        return this.JXf;
    }

    public /* bridge */ /* synthetic */ void ZAy(Object obj, WeakReference weakReference, boolean z3) {
        ZAy((hjQ) obj, (WeakReference<Context>) weakReference, z3);
    }

    public void ZAy(HFI.ZAy zAy) {
        this.Dvk = zAy;
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed
    public void ed() {
        DZJ.ys(this.HFI);
        DZJ.ys(this.qQ);
        ImageView imageView = this.CjQ;
        if (imageView != null) {
            DZJ.ys(imageView);
        }
    }

    public void ZAy(PAGNativeAd pAGNativeAd) {
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = this.ms;
        if (zAy != null) {
            zAy.ZAy(pAGNativeAd);
        }
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy2 = this.uBq;
        if (zAy2 != null) {
            zAy2.ZAy(pAGNativeAd);
        }
    }

    public void pc(int i7) {
        this.hjQ = i7;
        DZJ.ZAy((View) this.JXf, i7);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ZAy
    public void ed(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f18497pc.getHolder()) {
            return;
        }
        this.lw = false;
        if (NJ()) {
            this.Ztl.ed(this, surfaceHolder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ed] */
    public void ZAy(Context context, View view) {
        ?? jXf;
        System.currentTimeMillis();
        hjQ hjq = this.zJF;
        if ((hjq == null || ((!hjq.qW() && !this.zJF.tA()) || TH.JA().RUe())) && view != null) {
            view.setKeepScreenOn(true);
        }
        com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf2 = this.gp;
        if (jXf2 != null && jXf2.GEA()) {
            jXf = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.pc(this.Vgq);
        } else {
            jXf = new com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.JXf(this.Vgq);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(jXf, 0, layoutParams);
        }
        DZJ.ZAy((View) jXf, 8);
        this.f18497pc = jXf;
        this.ys = (ImageView) view.findViewById(NJ.NNl);
        this.HFI = view.findViewById(NJ.EQP);
        this.qQ = view.findViewById(NJ.Jve);
        this.CjQ = (ImageView) view.findViewById(NJ.Mr);
        this.JEb = view.findViewById(NJ.Zj);
        System.currentTimeMillis();
    }

    public ys(Context context, ViewGroup viewGroup, boolean z3, int i7, hjQ hjq, com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.JXf jXf) {
        this(context, viewGroup, z3, i7, hjq, jXf, true);
    }

    public void ZAy(View view, Context context) {
        View view2;
        if (view == null || context == null || (view2 = this.JEb) == null || view2.getParent() == null || this.cMH != null) {
            return;
        }
        this.cMH = this.JEb;
        this.par = (ImageView) view.findViewById(NJ.Ey);
        this.QgL = view.findViewById(NJ.Ds);
        this.TH = (com.bytedance.sdk.openadsdk.core.widget.ZAy) view.findViewById(NJ.NK);
        this.bzE = (TextView) view.findViewById(NJ.bE);
        this.GEA = (TextView) view.findViewById(NJ.Bc);
        this.NJ = (TextView) view.findViewById(NJ.XC);
    }

    public boolean ZAy(int i7, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.ed edVar, boolean z3) {
        blP blp = this.uH;
        return blp == null || blp.ZAy(i7, edVar, z3);
    }

    public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ZAy zAy) {
        if (zAy instanceof ZAy) {
            this.Ztl = (ZAy) zAy;
            bzE();
        }
    }

    public void ZAy(int i7, int i9) {
        if (i7 == -1) {
            i7 = DZJ.JXf(this.Vgq);
        }
        if (i7 <= 0) {
            return;
        }
        this.uLe = i7;
        if (!nZD() && !cMH() && (this.ycf & 8) != 8) {
            this.YF = ys(i7);
        } else {
            this.YF = i9;
        }
        ed(this.uLe, this.YF);
    }

    public void ZAy() {
        ZAy(false, this.nZD);
        blP();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed
    public void ZAy(boolean z3) {
        this.SEt = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZAy(final com.bytedance.sdk.openadsdk.core.model.hjQ r7, java.lang.ref.WeakReference<android.content.Context> r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.QgL.ed.ys.ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ, java.lang.ref.WeakReference, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final int i7, final String str, final hjQ hjq) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(new CjQ("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.core.QgL.ed.ys.7
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
                    jSONObject.put("description", i7 + ":" + str);
                    jSONObject.put("url", ys.this.zJF.DX().ZAy());
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.pc.JXf.ed(ys.this.zJF, ys.this.zJF != null ? pOH.JXf(hjq.GQ()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ZAy
    public void ZAy(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.f18497pc.getHolder()) {
            return;
        }
        this.lw = true;
        if (NJ()) {
            this.Ztl.ZAy(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ZAy
    public void ZAy(SurfaceHolder surfaceHolder, int i7, int i9, int i10) {
        if (surfaceHolder != this.f18497pc.getHolder()) {
            return;
        }
        NJ();
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ZAy
    public void ZAy(SurfaceTexture surfaceTexture, int i7, int i9) {
        this.lw = true;
        if (NJ()) {
            this.Ztl.ZAy(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.HFI.ZAy
    public boolean ZAy(SurfaceTexture surfaceTexture) {
        this.lw = false;
        if (!NJ()) {
            return true;
        }
        this.Ztl.ed(this, surfaceTexture);
        return true;
    }

    public void ZAy(boolean z3, boolean z7, boolean z10) {
        DZJ.ZAy((View) this.ys, (!z3 || this.HFI.getVisibility() == 0) ? 8 : 0);
    }

    public void ZAy(boolean z3, boolean z7) {
        DZJ.ZAy((View) this.ys, 8);
    }

    @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.pc.ed
    public void ZAy(Drawable drawable) {
        ViewGroup viewGroup = this.JXf;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
