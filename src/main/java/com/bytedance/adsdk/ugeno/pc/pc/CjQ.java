package com.bytedance.adsdk.ugeno.pc.pc;

import android.content.Context;
import com.bytedance.adsdk.ugeno.pc.HFI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends JXf {
    private int QgL;
    private int TH;
    private int par;

    public CjQ(Context context) {
        super(context);
        this.par = -1;
        this.QgL = -1;
        this.TH = -1;
    }

    @Override // com.bytedance.adsdk.ugeno.pc.pc.JXf
    public boolean ZAy(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            int iZAy = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(String.valueOf(objArr[0]), -1);
            int iZAy2 = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(String.valueOf(objArr[1]), -1);
            int iZAy3 = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(String.valueOf(objArr[2]), -1);
            Map<String, String> map = this.ys;
            if (map == null || map.isEmpty()) {
                HashMap map2 = new HashMap();
                AbstractC4549a.n(iZAy, iZAy2, "fromIndex", "toIndex", map2);
                map2.put("type", Integer.valueOf(iZAy3));
                Iterator<HFI.ZAy> it = this.JXf.ed().iterator();
                while (it.hasNext()) {
                    it.next().ed(map2);
                }
                this.ZAy.ZAy(this.ed, this.HFI, this.JXf.ed());
            } else {
                this.par = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("fromIndex"), -1);
                this.QgL = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("toIndex"), -1);
                int iZAy4 = com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(this.ys.get("type"), -1);
                this.TH = iZAy4;
                if (iZAy == this.par && iZAy2 == this.QgL && iZAy3 == iZAy4) {
                    this.ZAy.ZAy(this.ed, this.HFI, this.JXf.ed());
                }
            }
        }
        return false;
    }
}
