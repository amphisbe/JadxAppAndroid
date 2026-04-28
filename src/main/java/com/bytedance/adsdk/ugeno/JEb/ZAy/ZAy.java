package com.bytedance.adsdk.ugeno.JEb.ZAy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.JEb.HFI.ed;
import com.bytedance.adsdk.ugeno.ZAy;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import com.bytedance.adsdk.ugeno.qQ.ZAy;
import com.bytedance.adsdk.ugeno.qQ.pc;
import com.bytedance.adsdk.ugeno.ys;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends ed {
    private String DE;
    private int Ds;
    private boolean EQP;
    private boolean Ey;
    private String JA;
    private String NfI;
    private ZAy.C0063ZAy Zj;
    private int gK;
    private String tnr;

    public ZAy(Context context) {
        super(context);
        this.NfI = "row";
    }

    private void pc() {
        if (TextUtils.isEmpty(this.DE)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setCompoundDrawables(null, null, null, null);
        if (!this.DE.startsWith("local://")) {
            ys.ZAy().ed().ZAy(this.JEb, this.DE, new ZAy.InterfaceC0058ZAy() { // from class: com.bytedance.adsdk.ugeno.JEb.ZAy.ZAy.1
                @Override // com.bytedance.adsdk.ugeno.ZAy.InterfaceC0058ZAy
                public void ZAy(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    CjQ.ZAy(new Runnable() { // from class: com.bytedance.adsdk.ugeno.JEb.ZAy.ZAy.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ZAy.this.ed(new BitmapDrawable(((JXf) ZAy.this).ed.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.DE.replace("local://", "");
            Context context = this.ed;
            ed(CjQ.ZAy(context, pc.ed(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void Bc() {
        super.Bc();
        if (this.Ey) {
            ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setTextColor(((ed) this).JJJ);
        }
        if (this.EQP) {
            if (this.ocr) {
                ZAy(this.Tw);
            } else {
                pc(this.OB);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void bE() {
        super.bE();
        if (this.Ey) {
            ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setTextColor(this.Ds);
        }
        if (this.EQP) {
            if (this.ocr) {
                ZAy(this.Zj);
            } else {
                pc(this.gK);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.HFI.ed, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        pc();
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.HFI.ed, com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "direction":
                this.NfI = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.Ds = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                this.Ey = true;
                break;
            case "image":
                this.DE = str2;
                break;
            case "highlightImage":
                this.tnr = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.qQ.ZAy.JXf(str2)) {
                    this.ocr = true;
                    this.Zj = com.bytedance.adsdk.ugeno.qQ.ZAy.ed(str2);
                } else {
                    this.gK = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                    this.ocr = false;
                }
                this.EQP = true;
                break;
            case "highlightBackgroundImage":
                this.JA = str2;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ed(android.graphics.drawable.Drawable r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r4.NfI
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1781065991: goto L2d;
                case -1354837162: goto L23;
                case -207799939: goto L19;
                case 113114: goto Lf;
                default: goto Le;
            }
        Le:
            goto L37
        Lf:
            java.lang.String r1 = "row"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 3
            goto L38
        L19:
            java.lang.String r1 = "row_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = 0
            goto L38
        L23:
            java.lang.String r1 = "column"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = r3
            goto L38
        L2d:
            java.lang.String r1 = "column_reverse"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L37
            r0 = r2
            goto L38
        L37:
            r0 = -1
        L38:
            r1 = 0
            if (r0 == 0) goto L57
            if (r0 == r3) goto L4f
            if (r0 == r2) goto L47
            T extends android.view.View r0 = r4.ys
            com.bytedance.adsdk.ugeno.JEb.HFI.ZAy r0 = (com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r5, r1, r1, r1)
            return
        L47:
            T extends android.view.View r0 = r4.ys
            com.bytedance.adsdk.ugeno.JEb.HFI.ZAy r0 = (com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r1, r5)
            return
        L4f:
            T extends android.view.View r0 = r4.ys
            com.bytedance.adsdk.ugeno.JEb.HFI.ZAy r0 = (com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r5, r1, r1)
            return
        L57:
            T extends android.view.View r0 = r4.ys
            com.bytedance.adsdk.ugeno.JEb.HFI.ZAy r0 = (com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) r0
            r0.setCompoundDrawablesWithIntrinsicBounds(r1, r1, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.JEb.ZAy.ZAy.ed(android.graphics.drawable.Drawable):void");
    }
}
