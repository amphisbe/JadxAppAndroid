package com.bytedance.adsdk.ugeno.ed;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy<E extends ViewGroup> extends JXf {
    protected List<JXf<View>> ZAy;

    public ZAy(Context context) {
        this(context, null);
    }

    public List<JXf<View>> JEb() {
        return this.ZAy;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public JXf JXf(String str) {
        JXf<T> jXfHFI;
        if (!TextUtils.isEmpty(str) && cMH(str) != null) {
            return this;
        }
        for (JXf<View> jXf : this.ZAy) {
            if (jXf != null && (jXfHFI = jXf.HFI(str)) != 0) {
                return jXfHFI;
            }
        }
        return null;
    }

    public void ZAy(JXf jXf) {
        if (jXf == null) {
            return;
        }
        this.ZAy.add(jXf);
        View viewPar = jXf.par();
        if (viewPar != null) {
            ((ViewGroup) this.ys).addView(viewPar);
        }
    }

    public C0061ZAy cMH() {
        return new C0061ZAy(this);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
    }

    public ZAy(Context context, ZAy zAy) {
        super(context, zAy);
        this.ZAy = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public JXf ed(String str) {
        JXf<T> jXfYs;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.QgL)) {
            return this;
        }
        for (JXf<View> jXf : this.ZAy) {
            if (jXf != null && (jXfYs = jXf.ys(str)) != 0) {
                return jXfYs;
            }
        }
        return null;
    }

    public void ZAy(JXf jXf, ViewGroup.LayoutParams layoutParams) {
        if (jXf == null) {
            return;
        }
        this.ZAy.add(jXf);
        View viewPar = jXf.par();
        if (viewPar != null) {
            ((ViewGroup) this.ys).addView(viewPar, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public JXf ZAy(String str) {
        JXf<T> jXfPc;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.par)) {
            return this;
        }
        for (JXf<View> jXf : this.ZAy) {
            if (jXf != null && (jXfPc = jXf.pc(str)) != 0) {
                return jXfPc;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ed.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0061ZAy {
        protected float CjQ;
        protected boolean GEA;
        protected float HFI;
        protected float JEb;
        protected boolean NJ;
        protected float QgL;
        protected float TH;
        protected boolean VN;
        protected boolean YF;
        protected boolean blP;
        protected float bzE;
        protected float cMH;
        protected boolean hjQ;
        protected boolean lw;
        protected boolean nZD;
        protected float par;
        protected float qQ;
        protected boolean uLe;
        protected ViewGroup.LayoutParams ycf;
        protected float ys;
        protected ZAy zJF;
        protected float ZAy = -2.0f;
        protected float ed = -2.0f;
        protected float JXf = 0.0f;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        protected float f17236pc = 0.0f;

        public C0061ZAy(ZAy zAy) {
            this.zJF = zAy;
        }

        public void ZAy(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            str.getClass();
            switch (str) {
                case "paddingLeft":
                    this.par = CjQ.ZAy(context, str2);
                    this.NJ = true;
                    break;
                case "minWidth":
                    this.JXf = CjQ.ZAy(context, str2);
                    break;
                case "height":
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.ed = -1.0f;
                        break;
                    } else {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.ed = CjQ.ZAy(context, str2);
                        } else {
                            this.ed = -2.0f;
                        }
                        break;
                    }
                    break;
                case "margin":
                    this.ys = CjQ.ZAy(context, str2);
                    break;
                case "marginTop":
                    this.CjQ = CjQ.ZAy(context, str2);
                    this.lw = true;
                    break;
                case "padding":
                    this.cMH = CjQ.ZAy(context, str2);
                    this.GEA = true;
                    break;
                case "marginBottom":
                    this.JEb = CjQ.ZAy(context, str2);
                    this.hjQ = true;
                    break;
                case "minHeight":
                    this.f17236pc = CjQ.ZAy(context, str2);
                    break;
                case "paddingTop":
                    this.QgL = CjQ.ZAy(context, str2);
                    this.YF = true;
                    break;
                case "width":
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.ZAy = -1.0f;
                        break;
                    } else {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.ZAy = CjQ.ZAy(context, str2);
                        } else {
                            this.ZAy = -2.0f;
                        }
                        break;
                    }
                    break;
                case "paddingBottom":
                    this.bzE = CjQ.ZAy(context, str2);
                    this.blP = true;
                    break;
                case "paddingRight":
                    this.TH = CjQ.ZAy(context, str2);
                    this.uLe = true;
                    break;
                case "marginRight":
                    this.qQ = CjQ.ZAy(context, str2);
                    this.nZD = true;
                    break;
                case "marginLeft":
                    this.HFI = CjQ.ZAy(context, str2);
                    this.VN = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.ZAy + ", mHeight=" + this.ed + ", mMargin=" + this.ys + ", mMarginLeft=" + this.HFI + ", mMarginRight=" + this.qQ + ", mMarginTop=" + this.CjQ + ", mMarginBottom=" + this.JEb + ", mParams=" + this.ycf + '}';
        }

        public ViewGroup.LayoutParams ZAy() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.ZAy, (int) this.ed);
            marginLayoutParams.leftMargin = (int) (this.VN ? this.HFI : this.ys);
            marginLayoutParams.rightMargin = (int) (this.nZD ? this.qQ : this.ys);
            marginLayoutParams.topMargin = (int) (this.lw ? this.CjQ : this.ys);
            marginLayoutParams.bottomMargin = (int) (this.hjQ ? this.JEb : this.ys);
            return marginLayoutParams;
        }
    }
}
