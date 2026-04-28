package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends pc {
    public CjQ(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "rippleValue", 0.0f, 1.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        ((ViewGroup) this.JXf.getParent()).setClipChildren(false);
        ((ViewGroup) this.JXf.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.JXf.getParent().getParent().getParent()).setClipChildren(false);
        this.JXf.setTag(2097610712, this.ed.CjQ());
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        return arrayList;
    }
}
