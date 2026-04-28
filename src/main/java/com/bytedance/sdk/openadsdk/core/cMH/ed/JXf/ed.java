package com.bytedance.sdk.openadsdk.core.cMH.ed.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.QgL;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.pc;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends com.bytedance.adsdk.ugeno.ed.ZAy<ZAy> {
    private JSONArray DE;
    private int JJJ;
    private int NfI;

    public ed(Context context) {
        super(context);
        this.JJJ = 0;
        this.NfI = 0;
    }

    private void JXf() {
        List<JXf<View>> list = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy;
        if (list == null || list.isEmpty()) {
            return;
        }
        JXf<View> jXf = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.get(0);
        if (this.DE == null) {
            return;
        }
        for (int i7 = 0; i7 < this.DE.length(); i7++) {
            QgL qgL = new QgL(this.ed);
            qgL.ZAy(this.gMv);
            try {
                JSONObject jSONObjectOptJSONObject = this.DE.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.f17235pc.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.f17235pc.put("$item", jSONObjectOptJSONObject);
                    }
                    ((ZAy) this.ys).ZAy(qgL.ZAy(jXf.RMZ(), this.f17235pc, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void pc() {
        for (int i7 = 0; i7 < ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.size(); i7++) {
            JXf<View> jXf = ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.get(i7);
            if (jXf != null) {
                QgL qgL = new QgL(this.ed);
                qgL.ZAy(this.gMv);
                ((ZAy) this.ys).ZAy(qgL.ZAy(jXf.RMZ(), this.f17235pc, (JSONObject) null));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T extends android.view.View, android.view.View] */
    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public View ZAy() {
        try {
            ZAy zAy = new ZAy(this.ed);
            this.ys = zAy;
            zAy.ZAy((pc) this);
        } catch (Throwable unused) {
            this.ys = new View(this.ed);
        }
        return this.ys;
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy, com.bytedance.adsdk.ugeno.ed.JXf
    public void ed() {
        super.ed();
        T t10 = this.ys;
        if (t10 instanceof ZAy) {
            ((ZAy) t10).setOrientation(this.JJJ);
            ((ZAy) this.ys).ZAy(this);
            if (this.NfI == 1) {
                pc();
            } else {
                JXf();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.JXf
    public void ZAy(String str, String str2) {
        super.ZAy(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.getClass();
        switch (str) {
            case "driveMode":
                this.NfI = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str2, 0);
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.JJJ = 1;
                    break;
                } else {
                    this.JJJ = 0;
                    break;
                }
                break;
            case "dataList":
                this.DE = com.bytedance.adsdk.ugeno.qQ.ed.ZAy(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(JXf jXf) {
        if (jXf == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.add(jXf);
    }

    @Override // com.bytedance.adsdk.ugeno.ed.ZAy
    public void ZAy(JXf jXf, ViewGroup.LayoutParams layoutParams) {
        if (jXf == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ed.ZAy) this).ZAy.add(jXf);
    }
}
