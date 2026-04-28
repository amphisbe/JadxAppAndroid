package com.bytedance.adsdk.ZAy.ed.ed.ZAy;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cMH implements com.bytedance.adsdk.ZAy.ed.ed.ZAy {
    private com.bytedance.adsdk.ZAy.ed.ZAy.ZAy JXf;
    private com.bytedance.adsdk.ZAy.ed.ed.ZAy[] ZAy;
    private String ed;

    public cMH(String str) {
        this.ed = str;
    }

    public void ZAy(com.bytedance.adsdk.ZAy.ed.ed.ZAy[] zAyArr) {
        this.ZAy = zAyArr;
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public String ed() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.ed);
        sb2.append("(");
        com.bytedance.adsdk.ZAy.ed.ed.ZAy[] zAyArr = this.ZAy;
        if (zAyArr != null && zAyArr.length > 0) {
            int i7 = 0;
            while (true) {
                com.bytedance.adsdk.ZAy.ed.ed.ZAy[] zAyArr2 = this.ZAy;
                if (i7 >= zAyArr2.length) {
                    break;
                }
                sb2.append(zAyArr2[i7].ed());
                sb2.append(",");
                i7++;
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public Object ZAy(Map<String, JSONObject> map) {
        com.bytedance.adsdk.ZAy.ed.ZAy.ZAy zAy = new com.bytedance.adsdk.ZAy.ed.ZAy.ZAy();
        this.JXf = zAy;
        zAy.ZAy(this.ed);
        Object[] objArr = new Object[this.ZAy.length];
        int i7 = 0;
        while (true) {
            com.bytedance.adsdk.ZAy.ed.ed.ZAy[] zAyArr = this.ZAy;
            if (i7 >= zAyArr.length) {
                this.JXf.ZAy(objArr);
                return com.bytedance.adsdk.ZAy.par.ZAy(this.ed).ZAy(map.get("default_key"), objArr);
            }
            com.bytedance.adsdk.ZAy.ed.ed.ZAy zAy2 = zAyArr[i7];
            if (zAy2 != null) {
                objArr[i7] = zAy2.ZAy(map);
            }
            i7++;
        }
    }

    @Override // com.bytedance.adsdk.ZAy.ed.ed.ZAy
    public com.bytedance.adsdk.ZAy.ed.pc.ys ZAy() {
        return com.bytedance.adsdk.ZAy.ed.pc.ed.METHOD;
    }
}
