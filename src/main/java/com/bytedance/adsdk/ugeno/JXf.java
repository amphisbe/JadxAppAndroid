package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class JXf extends com.bytedance.adsdk.ugeno.ed.ZAy<com.bytedance.adsdk.ugeno.HFI.ed> {
    private boolean DE;
    private float DX;
    private int Ds;
    private float EQP;
    private int Ey;
    private float JA;
    private String JJJ;
    private com.bytedance.adsdk.ugeno.ed.JXf Jve;
    private JSONArray Mr;
    private float NNl;
    private boolean NfI;
    private float Wml;
    private boolean Zj;
    private String gK;
    private float tnr;

    public JXf(Context context) {
        super(context);
        this.DE = true;
        this.NfI = true;
        this.tnr = 0.0f;
        this.JA = 2000.0f;
        this.gK = "normal";
        this.Zj = true;
        this.Ds = Color.parseColor("#666666");
        this.Ey = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        JSONArray jSONArray = this.Mr;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).qQ((int) this.NNl).CjQ((int) this.DX).JEb((int) this.Wml).JXf(this.Zj).ys(this.Ey).HFI(this.Ds).JXf(this.gK).pc(this.DE).ys(this.EQP).ZAy(this.NfI).pc((int) this.JA).JXf(this.Zj);
        for (int i7 = 0; i7 < this.Mr.length(); i7++) {
            QgL qgL = new QgL(this.ed);
            qgL.ZAy(this.gMv);
            com.bytedance.adsdk.ugeno.ed.JXf<View> jXfEd = qgL.ed(this.Jve.RMZ(), null);
            qgL.ed(this.Mr.optJSONObject(i7));
            ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).ZAy(jXfEd);
        }
        if (this.NfI) {
            ((com.bytedance.adsdk.ugeno.HFI.ed) this.ys).JXf();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public View ZAy() {
        com.bytedance.adsdk.ugeno.HFI.ed edVar = new com.bytedance.adsdk.ugeno.HFI.ed(this.ed);
        this.ys = edVar;
        edVar.ZAy((pc) this);
        return this.ys;
    }

    public void ZAy(com.bytedance.adsdk.ugeno.HFI.JXf jXf) {
        T t10 = this.ys;
        if (t10 != 0) {
            ((com.bytedance.adsdk.ugeno.HFI.ed) t10).setOnPageChangeListener(jXf);
        }
    }

    public void ZAy(int i7) {
        T t10 = this.ys;
        if (t10 != 0) {
            ((com.bytedance.adsdk.ugeno.HFI.ed) t10).TH(i7);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        this.Jve = jXf;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.getClass();
        switch (str) {
            case "delayStart":
                this.tnr = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f);
                break;
            case "indicatorColor":
                this.Ds = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                break;
            case "nextMargin":
                this.Wml = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "effect":
                this.gK = str2;
                break;
            case "direction":
                this.JJJ = str2;
                break;
            case "indicator":
                this.Zj = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "previousMargin":
                this.DX = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "loop":
                this.DE = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "speed":
                this.JA = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 500.0f);
                break;
            case "pageCount":
                this.EQP = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 1.0f);
                break;
            case "pageMargin":
                this.NNl = CjQ.ZAy(this.ed, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.Ey = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str2);
                break;
            case "autoplay":
                this.NfI = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, true);
                break;
            case "dataList":
                this.Mr = com.bytedance.adsdk.ugeno.qQ.ed.ZAy(str2, (JSONArray) null);
                break;
        }
    }
}
