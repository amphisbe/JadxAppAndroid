package com.bytedance.adsdk.ugeno.ys;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.ed.ZAy;
import com.bytedance.adsdk.ugeno.ys.ys;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends com.bytedance.adsdk.ugeno.ed.ZAy<ys> {
    private int DE;
    private int JA;
    private int JJJ;
    private int NfI;
    private int tnr;

    public static class ZAy extends ZAy.C0061ZAy {
        public float RMZ;
        public int SEt;
        public int Vgq;
        public float Ztl;
        public int gp;
        public int lU;
        public int ms;
        public int uBq;
        public float uH;

        public ZAy(com.bytedance.adsdk.ugeno.ed.ZAy zAy) {
            super(zAy);
            this.Vgq = 1;
            this.uH = 0.0f;
            this.Ztl = 0.0f;
            this.lU = -1;
            this.RMZ = -1.0f;
            this.gp = -1;
            this.ms = -1;
            this.uBq = 16777215;
            this.SEt = 16777215;
        }

        private float JXf(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float ed(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float pc(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private int ys(String str) {
            str.getClass();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        public String toString() {
            return "LayoutParams{mWidth=" + this.ZAy + ", mHeight=" + this.ed + ", mMargin=" + this.ys + ", mMarginLeft=" + this.HFI + ", mMarginRight=" + this.qQ + ", mMarginTop=" + this.CjQ + ", mMarginBottom=" + this.JEb + ", mParams=" + this.ycf + ", mOrder=" + this.Vgq + ", mFlexGrow=" + this.uH + ", mFlexShrink=" + this.Ztl + ", mAlignSelf=" + this.lU + ", mFlexBasisPercent=" + this.RMZ + ", mMinWidth=" + this.gp + ", mMinHeight=" + this.ms + ", mMaxWidth=" + this.uBq + ", mMaxHeight=" + this.SEt + "} " + super.toString();
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        public void ZAy(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.ZAy(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasisPercent":
                    this.RMZ = pc(str2);
                    break;
                case "order":
                    this.Vgq = ZAy(str2);
                    break;
                case "flexShrink":
                    this.Ztl = JXf(str2);
                    break;
                case "flexGrow":
                    this.uH = ed(str2);
                    break;
                case "alignSelf":
                    this.lU = ys(str2);
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.ed.ZAy.C0061ZAy
        /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
        public ys.ZAy ZAy() {
            ys.ZAy zAy = new ys.ZAy((int) this.ZAy, (int) this.ed);
            ((ViewGroup.MarginLayoutParams) zAy).leftMargin = (int) this.HFI;
            ((ViewGroup.MarginLayoutParams) zAy).rightMargin = (int) this.qQ;
            ((ViewGroup.MarginLayoutParams) zAy).topMargin = (int) this.CjQ;
            ((ViewGroup.MarginLayoutParams) zAy).bottomMargin = (int) this.JEb;
            zAy.JXf(this.Vgq);
            zAy.pc(this.lU);
            zAy.ZAy(this.uH);
            zAy.ed(this.Ztl);
            zAy.JXf(this.RMZ);
            return zAy;
        }

        private int ZAy(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    public HFI(Context context) {
        super(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int GEA(java.lang.String r8) {
        /*
            r7 = this;
            int r0 = r8.hashCode()
            r1 = 5
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 4
            r6 = 1
            switch(r0) {
                case -1881872635: goto L40;
                case -1364013995: goto L36;
                case -932331738: goto L2c;
                case 1384876188: goto L22;
                case 1682480591: goto L18;
                case 1744442261: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4a
        Le:
            java.lang.String r0 = "flex_end"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r6
            goto L4b
        L18:
            java.lang.String r0 = "space_between"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r5
            goto L4b
        L22:
            java.lang.String r0 = "flex_start"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r2
            goto L4b
        L2c:
            java.lang.String r0 = "space_around"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r4
            goto L4b
        L36:
            java.lang.String r0 = "center"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r3
            goto L4b
        L40:
            java.lang.String r0 = "stretch"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L4a
            r8 = r1
            goto L4b
        L4a:
            r8 = -1
        L4b:
            if (r8 == 0) goto L5a
            if (r8 == r6) goto L59
            if (r8 == r3) goto L58
            if (r8 == r4) goto L57
            if (r8 == r5) goto L56
            return r1
        L56:
            return r4
        L57:
            return r5
        L58:
            return r3
        L59:
            return r6
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ys.HFI.GEA(java.lang.String):int");
    }

    private int QgL(String str) {
        str.getClass();
        return !str.equals("wrap") ? 0 : 1;
    }

    private int TH(String str) {
        str.getClass();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int bzE(java.lang.String r7) {
        /*
            r6 = this;
            int r0 = r7.hashCode()
            r1 = 4
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            switch(r0) {
                case -1881872635: goto L35;
                case -1720785339: goto L2b;
                case -1364013995: goto L21;
                case 1384876188: goto L17;
                case 1744442261: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3f
        Ld:
            java.lang.String r0 = "flex_end"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r5
            goto L40
        L17:
            java.lang.String r0 = "flex_start"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r2
            goto L40
        L21:
            java.lang.String r0 = "center"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r4
            goto L40
        L2b:
            java.lang.String r0 = "baseline"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r3
            goto L40
        L35:
            java.lang.String r0 = "stretch"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L3f
            r7 = r1
            goto L40
        L3f:
            r7 = -1
        L40:
            if (r7 == 0) goto L4c
            if (r7 == r5) goto L4b
            if (r7 == r4) goto L4a
            if (r7 == r3) goto L49
            return r1
        L49:
            return r3
        L4a:
            return r4
        L4b:
            return r5
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.ys.HFI.bzE(java.lang.String):int");
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public ys ZAy() {
        ys ysVar = new ys(this.ed);
        ysVar.ZAy(this);
        return ysVar;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public ZAy.C0061ZAy cMH() {
        return new ZAy(this);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        ((ys) this.ys).setFlexDirection(this.JJJ);
        ((ys) this.ys).setFlexWrap(this.DE);
        ((ys) this.ys).setJustifyContent(this.NfI);
        ((ys) this.ys).setAlignItems(this.tnr);
        ((ys) this.ys).setAlignContent(this.JA);
    }

    public int par(String str) {
        str.getClass();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.tnr = bzE(str2);
                break;
            case "flexDirection":
                this.JJJ = par(str2);
                break;
            case "alignContent":
                this.JA = GEA(str2);
                break;
            case "flexWrap":
                this.DE = QgL(str2);
                break;
            case "justifyContent":
                this.NfI = TH(str2);
                break;
        }
    }
}
