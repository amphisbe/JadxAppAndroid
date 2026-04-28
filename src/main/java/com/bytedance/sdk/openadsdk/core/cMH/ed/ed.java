package com.bytedance.sdk.openadsdk.core.cMH.ed;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.adsdk.ugeno.JEb.HFI.ed {
    private String DE;
    private String NfI;

    public ed(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.HFI.ed, com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        str.getClass();
        if (str.equals("before")) {
            this.DE = str2;
        } else if (str.equals("after")) {
            this.NfI = str2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.HFI.ed, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        if (TextUtils.isEmpty(this.NfI) || TextUtils.equals(this.NfI, "null")) {
            this.NfI = "";
        }
        if (TextUtils.isEmpty(this.DE) || TextUtils.equals(this.DE, "null")) {
            this.DE = "";
        }
        String str = this.DE + this.NfI;
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ed) this).ZAy = str;
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setText(str);
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.HFI.ed
    public void par(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            str = "";
        }
        if (TextUtils.isEmpty(this.NfI) || TextUtils.equals(this.NfI, "null")) {
            this.NfI = "";
        }
        if (TextUtils.isEmpty(this.DE) || TextUtils.equals(this.DE, "null")) {
            this.DE = "";
        }
        String str2 = this.DE + str + this.NfI;
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ed) this).ZAy = str2;
        ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).setText(str2);
        try {
            float f5 = this.ms ? this.uH : this.Vgq;
            float f10 = this.uBq ? this.Ztl : this.Vgq;
            float fMeasureText = ((com.bytedance.adsdk.ugeno.JEb.HFI.ZAy) this.ys).getPaint().measureText(((com.bytedance.adsdk.ugeno.JEb.HFI.ed) this).ZAy);
            if (fMeasureText >= 0.0f) {
                ys((int) (f5 + fMeasureText + f10));
            }
        } catch (Throwable unused) {
        }
    }
}
