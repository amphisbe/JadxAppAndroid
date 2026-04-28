package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.ss.texturerender.TextureRenderKeys;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends lw {
    private AnimatorSet JXf;
    private TextView ZAy;
    private View ed;

    public qQ(Context context) {
        super(context);
        this.JXf = new AnimatorSet();
        ed(context);
    }

    private void ed(Context context) {
        View viewZAy = com.bytedance.sdk.component.adexpress.JXf.ZAy.ZAy(context);
        this.ed = viewZAy;
        addView(viewZAy);
        setClipChildren(false);
        this.ZAy = (TextView) findViewById(2097610748);
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ed, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ed, TextureRenderKeys.KEY_IS_ALPHA, 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.JXf.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.JXf.setDuration(1000L);
        this.JXf.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.lw
    public void ZAy(Context context) {
    }

    public void setButtonText(String str) {
        if (this.ZAy == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.ZAy.setText(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.lw
    public void ZAy() {
        pc();
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.lw
    public void ed() {
        this.JXf.cancel();
    }
}
