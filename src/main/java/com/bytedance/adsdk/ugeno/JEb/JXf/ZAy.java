package com.bytedance.adsdk.ugeno.JEb.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.JEb.pc.JXf;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy extends JXf {
    private int tnr;

    public ZAy(Context context) {
        super(context);
        this.tnr = -16777216;
    }

    private String TH(String str) {
        String strPar = par(str);
        return TextUtils.isEmpty(strPar) ? "" : "local://".concat(String.valueOf(strPar));
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.pc.JXf
    public String JXf() {
        return "drawable";
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.pc.JXf, com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        str.getClass();
        if (str.equals("textColor")) {
            this.tnr = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.JEb.pc.JXf, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        ((JXf) this).ZAy = TH(((JXf) this).ZAy);
        super.ed();
        ((com.bytedance.adsdk.ugeno.JEb.pc.ZAy) this.ys).setColorFilter(this.tnr);
        ((com.bytedance.adsdk.ugeno.JEb.pc.ZAy) this.ys).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public abstract String par(String str);
}
