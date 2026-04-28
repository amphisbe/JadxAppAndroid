package com.bytedance.adsdk.ugeno.JEb.ys;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.ed.JXf;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf<ZAy> {
    private static final int JA = Color.parseColor("#FFC642");
    private static final int gK = Color.parseColor("#e3e3e4");
    private float DE;
    private int JJJ;
    private float NfI;
    private int ZAy;
    private float tnr;

    public ed(Context context) {
        super(context);
        this.ZAy = JA;
        this.JJJ = gK;
        this.DE = 4.0f;
        this.NfI = 20.0f;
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
        if (gp()) {
            ((ZAy) this.ys).ZAy(this.DE, this.ZAy, this.JJJ, this.NfI, (int) this.tnr);
        } else {
            ((ZAy) this.ys).ZAy(this.DE, this.ZAy, this.JJJ, this.NfI, 5);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        str.getClass();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.ZAy = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.JJJ = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2, gK);
                break;
            case "gap":
                this.tnr = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "size":
                this.NfI = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 20.0f);
                break;
            case "score":
                this.DE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 4.0f);
                break;
        }
    }
}
