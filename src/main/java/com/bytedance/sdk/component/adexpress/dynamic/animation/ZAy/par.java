package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class par extends pc {
    public par(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 == null || !(viewGroup2 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys)) {
                return;
            }
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
            if (viewGroup3 == null || !(viewGroup3 instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ys)) {
                return;
            }
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        float f5;
        float fPar = (float) this.ed.par();
        float fQgL = (float) this.ed.QgL();
        String strNJ = this.ed.NJ();
        float f10 = 1.0f;
        if ("reverse".equals(strNJ) || "alternate-reverse".equals(strNJ)) {
            f5 = 1.0f;
        } else {
            f5 = fQgL;
            fQgL = 1.0f;
            f10 = fPar;
            fPar = 1.0f;
        }
        this.JXf.setTag(2097610710, this.ed.ed());
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "scaleX", fPar, f10).setDuration((int) (this.ed.cMH() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.JXf, "scaleY", fQgL, f5).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        arrayList.add(ZAy(duration2));
        return arrayList;
    }
}
