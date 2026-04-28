package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GEA extends pc {
    public GEA(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        float f5;
        float fZAy = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.ed.HFI());
        float fZAy2 = com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), this.ed.qQ());
        float f10 = 0.0f;
        if ("reverse".equals(this.ed.NJ())) {
            f5 = fZAy2;
            fZAy2 = 0.0f;
            f10 = fZAy;
            fZAy = 0.0f;
        } else {
            f5 = 0.0f;
        }
        if (com.bytedance.sdk.component.adexpress.pc.ed.ZAy(this.JXf.getContext())) {
            fZAy = -fZAy;
            f10 = -f10;
        }
        this.JXf.setTranslationX(fZAy);
        this.JXf.setTranslationY(fZAy2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "translationX", fZAy, f10).setDuration((int) (this.ed.cMH() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.JXf, "translationY", fZAy2, f5).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        arrayList.add(ZAy(duration2));
        return arrayList;
    }
}
