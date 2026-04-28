package com.bytedance.adsdk.ugeno.JEb.HFI;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf<ZAy> {
    private float CyS;
    private float DE;

    @Deprecated
    private float DX;

    @Deprecated
    private TextUtils.TruncateAt Ds;
    private float EQP;
    private TextUtils.TruncateAt Ey;
    private int JA;
    protected int JJJ;
    private int Jve;
    private float Mr;
    private boolean NNl;
    private int NfI;

    @Deprecated
    private float Wml;
    protected String ZAy;
    private int Zj;
    private float as;
    private int gK;
    private float qOE;
    private float sSc;
    private int tnr;

    public ed(Context context) {
        super(context);
        this.JJJ = -16777216;
        this.DE = 12.0f;
        this.tnr = Integer.MAX_VALUE;
        this.gK = 8388611;
        this.Ey = TextUtils.TruncateAt.END;
        this.EQP = -1.0f;
        this.Mr = 400.0f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private int GEA(String str) {
        str.getClass();
        byte b8 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.CENTER)) {
                    b8 = 0;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    b8 = 1;
                }
                break;
            case 3317767:
                if (str.equals(TtmlNode.LEFT)) {
                    b8 = 2;
                }
                break;
            case 108511772:
                if (str.equals(TtmlNode.RIGHT)) {
                    b8 = 3;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    b8 = 4;
                }
                break;
        }
        switch (b8) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    private void JEb() {
        float f5 = this.EQP;
        if (f5 <= 3.0f) {
            ((ZAy) this.ys).setLineSpacing(0.0f, f5);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(CjQ.ZAy(this.ed, (f5 - (this.DE * 1.2f)) / 2.0f));
            int paddingTop = ((ZAy) this.ys).getPaddingTop() + iRound;
            int paddingBottom = ((ZAy) this.ys).getPaddingBottom() + iRound;
            T t10 = this.ys;
            ((ZAy) t10).setPadding(((ZAy) t10).getPaddingLeft(), paddingTop, ((ZAy) this.ys).getPaddingRight(), paddingBottom);
            ((ZAy) this.ys).setLineHeight(Math.round(CjQ.ZAy(this.ed, this.EQP)));
        }
    }

    private int NJ(String str) {
        str.getClass();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }

    private TextUtils.TruncateAt QgL(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.Ds = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.Ds = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.Ds = TextUtils.TruncateAt.START;
                break;
            default:
                this.Ds = null;
                break;
        }
        return this.Ds;
    }

    private TextUtils.TruncateAt TH(String str) {
        if (TextUtils.equals(str, DevicePublicKeyStringDef.NONE)) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int bzE(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = r6.hashCode()
            r1 = -1178781136(0xffffffffb9bd3a30, float:-3.6092242E-4)
            r2 = 2
            r3 = 0
            r4 = 1
            if (r0 == r1) goto L2b
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L21
            r1 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r0 == r1) goto L17
            goto L35
        L17:
            java.lang.String r0 = "bold"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = r3
            goto L36
        L21:
            java.lang.String r0 = "normal"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = r2
            goto L36
        L2b:
            java.lang.String r0 = "italic"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L35
            r6 = r4
            goto L36
        L35:
            r6 = -1
        L36:
            if (r6 == 0) goto L3c
            if (r6 == r4) goto L3d
            r2 = r3
            goto L3d
        L3c:
            r2 = r4
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.JEb.HFI.ed.bzE(java.lang.String):int");
    }

    private void pc() {
        ((ZAy) this.ys).setLineSpacing(0.0f, this.EQP);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
    public ZAy ZAy() {
        ZAy zAy = new ZAy(this.ed);
        zAy.ZAy(this);
        return zAy;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        if (TextUtils.equals("null", this.ZAy)) {
            this.ZAy = "";
        }
        par(this.ZAy);
        ((ZAy) this.ys).setTextSize(1, this.DE);
        ((ZAy) this.ys).setTextColor(this.JJJ);
        ((ZAy) this.ys).setLines(this.JA);
        ((ZAy) this.ys).setMaxLines(this.tnr);
        ((ZAy) this.ys).setGravity(this.gK);
        ((ZAy) this.ys).setIncludeFontPadding(false);
        ZAy(this.Zj);
        if (gp()) {
            ZAy(this.Ey);
        } else {
            ZAy(this.Ds);
        }
        if (this.EQP > 0.0f) {
            if (gp()) {
                JEb();
            } else {
                pc();
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        ((ZAy) this.ys).setBreakStrategy(0);
        if (!gp()) {
            ((ZAy) this.ys).setShadowLayer(this.as, this.DX, this.Wml, this.Jve);
        } else if (this.NNl) {
            if (this.as <= 0.0f) {
                this.as = 1.0E-5f;
            }
            ((ZAy) this.ys).setShadowLayer(this.as, this.qOE, this.sSc, this.Jve);
        }
        int i9 = this.NfI;
        if (i9 == 1) {
            ((ZAy) this.ys).setTypeface(Typeface.DEFAULT, i9);
        } else if (i7 >= 28) {
            ((ZAy) this.ys).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.Mr, i9 == 2));
        } else if (this.Mr >= 500.0f) {
            ((ZAy) this.ys).setTypeface(Typeface.DEFAULT, 1);
        }
        if (CjQ.ZAy(this.ed, this.DE) > 0.0f) {
            ((ZAy) this.ys).setLetterSpacing(this.CyS / CjQ.ZAy(this.ed, this.DE));
        }
    }

    public void par(String str) {
        this.ZAy = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.ZAy = "";
        }
        ((ZAy) this.ys).setText(this.ZAy);
    }

    public void ZAy(int i7) {
        this.Zj = i7;
        if (i7 == Integer.MAX_VALUE) {
            return;
        }
        ((ZAy) this.ys).setPaintFlags(i7);
    }

    public void ZAy(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((ZAy) this.ys).setEllipsize(truncateAt);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.as = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "shadowColor":
                this.Jve = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                this.NNl = true;
                break;
            case "shadowOffsetX":
                this.qOE = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.sSc = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "textAlign":
                this.gK = GEA(str2);
                break;
            case "textColor":
                this.JJJ = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                break;
            case "textStyle":
                this.NfI = bzE(str2);
                break;
            case "textSize":
                this.DE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "textDecoration":
                this.Zj = NJ(str2);
                break;
            case "shadowDx":
                this.DX = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "shadowDy":
                this.Wml = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "fontWeight":
                float fZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, -1.0f);
                this.Mr = fZAy;
                if (fZAy < 1.0f || fZAy > 1000.0f) {
                    this.Mr = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.EQP = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1.0f);
                break;
            case "text":
                this.ZAy = str2;
                break;
            case "lines":
                this.JA = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0);
                break;
            case "ellipsis":
                this.Ey = TH(str2);
                break;
            case "maxLines":
                int iZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, Integer.MAX_VALUE);
                this.tnr = iZAy > 0 ? iZAy : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.Ds = QgL(str2);
                break;
            case "letterSpacing":
                this.CyS = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
        }
    }
}
