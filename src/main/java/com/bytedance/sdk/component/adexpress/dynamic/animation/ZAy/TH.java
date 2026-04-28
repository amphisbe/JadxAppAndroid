package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TH extends pc {
    public TH(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        View view = this.JXf;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.par)) {
            View view2 = (View) this.JXf.getParent();
            this.JXf = view2;
            ((ViewGroup) view2).setClipChildren(true);
            ((ViewGroup) this.JXf.getParent()).setClipChildren(true);
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "stretchValue", 0.0f, 1.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        return arrayList;
    }
}
