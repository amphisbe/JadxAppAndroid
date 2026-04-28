package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends pc {
    public HFI(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        float f5 = this.JXf.getLayoutParams().width;
        this.JXf.setTranslationX(f5);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, "translationX", f5, 0.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.JXf, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        arrayList.add(ZAy(duration2));
        return arrayList;
    }
}
