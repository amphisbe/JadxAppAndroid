package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NJ extends pc {
    public NJ(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), 20.0f), 0.0f, -com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(com.bytedance.sdk.component.adexpress.pc.ZAy(), 20.0f), 0.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        return arrayList;
    }
}
