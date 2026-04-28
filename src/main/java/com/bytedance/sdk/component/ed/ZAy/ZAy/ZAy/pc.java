package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.par;

/* JADX INFO: loaded from: classes.dex */
public class pc extends par {
    public HFI CjQ;
    public ZAy JEb;

    public pc(par.ZAy zAy) {
        super(zAy);
        HFI hfi = new HFI();
        this.CjQ = hfi;
        this.JEb = new ZAy(hfi.ed());
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.par
    public com.bytedance.sdk.component.ed.ZAy.pc ZAy() {
        return this.CjQ;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.par
    public com.bytedance.sdk.component.ed.ZAy.ed ZAy(QgL qgL) {
        qgL.ZAy(this);
        if (qgL.ed() == null || qgL.ed().ZAy() == null || TextUtils.isEmpty(qgL.ed().ZAy().toString())) {
            return null;
        }
        if (ZAy.ZAy == null || !ZAy.ZAy.ed() || !this.JEb.ys() || "setting".equals(qgL.HFI())) {
            ed edVar = new ed(qgL, this.CjQ);
            this.CjQ.JXf().add(edVar);
            return edVar;
        }
        ed edVar2 = new ed(qgL, this.JEb);
        this.JEb.JXf().add(edVar2);
        return edVar2;
    }
}
