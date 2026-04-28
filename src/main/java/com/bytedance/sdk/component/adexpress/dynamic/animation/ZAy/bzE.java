package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.ttm.player.MediaFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class bzE extends pc {
    public bzE(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        super(view, zAy);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc
    public List<ObjectAnimator> ZAy() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.JXf, MediaFormat.KEY_ROTATION, 0.0f, this.ed.ys(), 0.0f, this.ed.ys(), 0.0f).setDuration((int) (this.ed.cMH() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(ZAy(duration));
        return arrayList;
    }
}
