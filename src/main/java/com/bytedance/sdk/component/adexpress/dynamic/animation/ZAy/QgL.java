package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class QgL extends pc {
    public QgL(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        int i7;
        int i9;
        this.JXf.setTag(2097610711, Integer.valueOf(this.ed.pc()));
        View view = this.JXf;
        if (view == null || !com.bytedance.sdk.component.adexpress.pc.ed.ZAy(view.getContext())) {
            i7 = 0;
            i9 = 1;
        } else {
            i9 = 0;
            i7 = 1;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "shineValue", i7, i9).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        return arrayList;
    }
}
