package com.bytedance.adsdk.ugeno.yoga.ed;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ZAy;
import com.bytedance.adsdk.ugeno.ed.ZAy;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import com.bytedance.adsdk.ugeno.yoga.HFI;
import com.bytedance.adsdk.ugeno.yoga.TH;
import com.bytedance.adsdk.ugeno.yoga.bzE;
import com.bytedance.adsdk.ugeno.yoga.cMH;
import com.bytedance.adsdk.ugeno.yoga.ed.JXf;
import com.bytedance.adsdk.ugeno.yoga.pc;
import com.bytedance.adsdk.ugeno.yoga.ys;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends com.bytedance.adsdk.ugeno.ed.ZAy<JXf> {
    private bzE DE;
    private com.bytedance.adsdk.ugeno.yoga.ZAy JA;
    private ys JJJ;
    private HFI NfI;
    private cMH gK;
    private com.bytedance.adsdk.ugeno.yoga.ZAy tnr;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.ed.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0065ZAy extends ZAy.C0061ZAy {
        private boolean Bc;
        private boolean DZJ;
        public int Dvk;
        private boolean NK;
        public float OB;
        public float RMZ;
        public int SEt;
        public int Vgq;
        private boolean XC;
        public float Ztl;
        private boolean bE;
        public int gp;
        public int lU;
        public int ms;
        private boolean pOH;
        public int uBq;
        public float uH;

        public C0065ZAy(com.bytedance.adsdk.ugeno.ed.ZAy zAy) {
            super(zAy);
            this.Vgq = 1;
            this.uH = 0.0f;
            this.Ztl = 1.0f;
            this.lU = com.bytedance.adsdk.ugeno.yoga.ZAy.AUTO.ZAy();
            this.RMZ = -1.0f;
            this.gp = TH.RELATIVE.ZAy();
        }

        private void pc() {
            com.bytedance.adsdk.ugeno.ed.ZAy zAy = this.zJF;
            if (zAy instanceof ZAy) {
                if (((ZAy) zAy).iXK() == ys.ROW && this.zJF.Dvk() == -2 && this.ZAy == -1.0f && !this.zJF.XC()) {
                    this.ZAy = -2.0f;
                    this.Ztl = 1.0f;
                    this.uH = 1.0f;
                    this.pOH = true;
                    this.RMZ = -1.0f;
                }
                if (((ZAy) this.zJF).iXK() == ys.COLUMN && this.zJF.OB() == -2 && this.ed == -1.0f && !this.zJF.XC()) {
                    this.ed = -2.0f;
                    this.Ztl = 1.0f;
                    this.uH = 1.0f;
                    this.pOH = true;
                    this.RMZ = -1.0f;
                }
            }
        }

        public boolean JXf() {
            float f5 = this.ZAy;
            if (f5 == -1.0f && this.ed == -1.0f) {
                return false;
            }
            return f5 == -2.0f || this.ed == -2.0f;
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
        public JXf.ZAy ZAy() {
            pc();
            JXf.ZAy zAy = new JXf.ZAy((int) this.ZAy, (int) this.ed);
            zAy.QgL((int) (this.VN ? this.HFI : this.ys));
            zAy.bzE((int) (this.nZD ? this.qQ : this.ys));
            zAy.par((int) (this.lw ? this.CjQ : this.ys));
            zAy.TH((int) (this.hjQ ? this.JEb : this.ys));
            zAy.ZAy(this.Vgq);
            zAy.ys(this.lU);
            zAy.ed(this.uH);
            zAy.JXf(this.Ztl);
            zAy.NJ(this.JXf);
            zAy.uLe(this.f17236pc);
            if (this.pOH) {
                zAy.pc(this.RMZ);
            }
            zAy.HFI(this.gp);
            if (this.DZJ) {
                zAy.qQ(this.ms);
            }
            if (this.NK) {
                zAy.JEb(this.uBq);
            }
            if (this.bE) {
                zAy.CjQ(this.SEt);
            }
            if (this.Bc) {
                zAy.cMH(this.Dvk);
            }
            if (this.XC && JXf()) {
                float f5 = this.OB;
                if (f5 > 0.0f) {
                    zAy.GEA(f5);
                    zAy.JXf(0.0f);
                    zAy.ed(0.0f);
                }
            }
            return zAy;
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        public String toString() {
            StringBuilder sb2 = new StringBuilder("LayoutParams{mOrder=");
            sb2.append(this.Vgq);
            sb2.append(", mFlexGrow=");
            sb2.append(this.uH);
            sb2.append(", mFlexShrink=");
            sb2.append(this.Ztl);
            sb2.append(", mAlignSelf=");
            sb2.append(this.lU);
            sb2.append(", mFlexBasis=");
            sb2.append(this.RMZ);
            sb2.append(", mPosition=");
            sb2.append(this.gp);
            sb2.append(", mTop=");
            sb2.append(this.ms);
            sb2.append(", mBottom=");
            sb2.append(this.uBq);
            sb2.append(", mLeft=");
            sb2.append(this.SEt);
            sb2.append(", mRight=");
            return e.h(sb2, this.Dvk, '}');
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        public void ZAy(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.ZAy(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasis":
                    this.pOH = true;
                    float fZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, -1.0f);
                    this.RMZ = fZAy;
                    this.RMZ = CjQ.ZAy(context, fZAy);
                    break;
                case "bottom":
                    this.NK = true;
                    this.uBq = (int) CjQ.ZAy(context, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0));
                    break;
                case "top":
                    this.DZJ = true;
                    this.ms = (int) CjQ.ZAy(context, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0));
                    break;
                case "left":
                    this.bE = true;
                    this.SEt = (int) CjQ.ZAy(context, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0));
                    break;
                case "order":
                    this.Vgq = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1);
                    break;
                case "ratio":
                    this.XC = true;
                    this.OB = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                    break;
                case "right":
                    this.Bc = true;
                    this.Dvk = (int) CjQ.ZAy(context, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0));
                    break;
                case "position":
                    this.gp = TH.ZAy(str2).ZAy();
                    break;
                case "flexShrink":
                    this.Ztl = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.uH = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.lU = com.bytedance.adsdk.ugeno.yoga.ZAy.ZAy(str2).ZAy();
                    break;
            }
        }
    }

    public ZAy(Context context) {
        super(context);
        this.JJJ = ys.ROW;
        this.DE = bzE.NO_WRAP;
        this.NfI = HFI.FLEX_START;
        com.bytedance.adsdk.ugeno.yoga.ZAy zAy = com.bytedance.adsdk.ugeno.yoga.ZAy.STRETCH;
        this.tnr = zAy;
        this.JA = zAy;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void Ztl() {
        ImageView.ScaleType scaleType;
        if (this.bE) {
            com.bytedance.adsdk.ugeno.ys.ZAy().ed().ZAy(this.JEb, this.pOH, new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.yoga.ed.ZAy.1
                @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
                public void ZAy(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT != null) {
                            com.bytedance.adsdk.ugeno.core.HFI unused = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT;
                            String unused2 = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).pOH;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT != null) {
                        com.bytedance.adsdk.ugeno.core.HFI unused3 = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT;
                        String unused4 = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).pOH;
                    }
                    final Bitmap bitmapZAy = CjQ.ZAy(((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).ed, bitmap, (int) ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).NK);
                    if (bitmapZAy != null) {
                        CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.ed.ZAy.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ZAy.this.ZAy(new BitmapDrawable(bitmapZAy));
                            }
                        });
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.JEb.pc.ZAy zAy = new com.bytedance.adsdk.ugeno.JEb.pc.ZAy(this.ed);
        com.bytedance.adsdk.ugeno.ys.ZAy().ed().ZAy(this.JEb, this.pOH, zAy, this.ys.getWidth(), this.ys.getHeight(), new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.yoga.ed.ZAy.2
            @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
            public void ZAy(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT != null) {
                        com.bytedance.adsdk.ugeno.core.HFI unused = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT;
                        String unused2 = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).pOH;
                        return;
                    }
                    return;
                }
                if (((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT != null) {
                    com.bytedance.adsdk.ugeno.core.HFI unused3 = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).bhT;
                    String unused4 = ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).pOH;
                }
            }
        });
        if (!this.Bc || (scaleType = this.DZJ) == ImageView.ScaleType.FIT_XY) {
            zAy.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            zAy.setScaleType(scaleType);
        }
        zAy.setCornerRadius(this.XC);
        JXf.ZAy zAy2 = new JXf.ZAy(-1, -1);
        zAy2.HFI(TH.ABSOLUTE.ZAy());
        T t10 = this.ys;
        if (t10 instanceof JXf) {
            ((JXf) t10).addView(zAy, 0, zAy2);
            ZAy(zAy);
        }
    }

    public ys iXK() {
        return this.JJJ;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public JXf ZAy() {
        JXf jXf = new JXf(this.ed);
        jXf.ZAy(this);
        this.gK = jXf.getYogaNode();
        return jXf;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void bzE() {
        if (this.gp) {
            this.gK.ed(pc.ALL, this.Vgq);
        }
        if (this.ms) {
            this.gK.ed(pc.LEFT, this.uH);
        }
        if (this.uBq) {
            this.gK.ed(pc.RIGHT, this.Ztl);
        }
        if (this.SEt) {
            this.gK.ed(pc.TOP, this.lU);
        }
        if (this.Dvk) {
            this.gK.ed(pc.BOTTOM, this.RMZ);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        this.gK.ZAy(this.JJJ);
        this.gK.ZAy(this.DE);
        this.gK.ZAy(this.NfI);
        this.gK.ZAy(this.tnr);
        this.gK.JXf(this.JA);
        this.gK.ZAy(true);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public C0065ZAy cMH() {
        return new C0065ZAy(this);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(Drawable drawable) {
        ImageView.ScaleType scaleType;
        com.bytedance.adsdk.ugeno.JEb.pc.ZAy zAy = new com.bytedance.adsdk.ugeno.JEb.pc.ZAy(this.ed);
        zAy.setImageDrawable(drawable);
        if (this.Bc && (scaleType = this.DZJ) != ImageView.ScaleType.FIT_XY) {
            zAy.setScaleType(scaleType);
        } else {
            zAy.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        zAy.setCornerRadius(this.XC);
        JXf.ZAy zAy2 = new JXf.ZAy(-1, -1);
        zAy2.HFI(TH.ABSOLUTE.ZAy());
        T t10 = this.ys;
        if (t10 instanceof JXf) {
            ((JXf) t10).addView(zAy, 0, zAy2);
            ZAy(zAy);
        }
    }

    private void ZAy(final com.bytedance.adsdk.ugeno.JEb.pc.ZAy zAy) {
        this.ys.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.ed.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                cMH cmhZAy;
                if (((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).ys == null || (cmhZAy = ((JXf) ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).ys).ZAy(zAy)) == null) {
                    return;
                }
                cmhZAy.pc(((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).ys.getWidth());
                cmhZAy.HFI(((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).ys.getHeight());
                zAy.setCornerRadius(((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).XC);
                ((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this).ys.requestLayout();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        super.ZAy(jXf);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, ViewGroup.LayoutParams layoutParams) {
        if (jXf == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.add(jXf);
        View viewPar = jXf.par();
        if (viewPar != null) {
            ((JXf) this.ys).addView(viewPar, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.tnr = com.bytedance.adsdk.ugeno.yoga.ZAy.ZAy(str2);
                break;
            case "flexDirection":
                this.JJJ = ys.ZAy(str2);
                break;
            case "alignContent":
                this.JA = com.bytedance.adsdk.ugeno.yoga.ZAy.ZAy(str2);
                break;
            case "flexWrap":
                this.DE = bzE.ZAy(str2);
                break;
            case "justifyContent":
                this.NfI = HFI.ZAy(str2);
                break;
        }
    }
}
