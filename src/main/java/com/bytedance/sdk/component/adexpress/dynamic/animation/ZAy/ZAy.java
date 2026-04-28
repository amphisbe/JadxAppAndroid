package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends pc {
    public ZAy(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        float fYF = this.ed.YF() / 100.0f;
        float fBlP = this.ed.blP() / 100.0f;
        if ("reverse".equals(this.ed.NJ()) && this.ed.bzE() <= 0.0d) {
            fBlP = fYF;
            fYF = fBlP;
        }
        this.JXf.setAlpha(fYF);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, TextureRenderKeys.KEY_IS_ALPHA, fYF, fBlP).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        return arrayList;
    }
}
