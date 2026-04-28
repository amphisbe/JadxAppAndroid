package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.Ztl;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends FrameLayout {
    private AnimatorSet HFI;
    private ImageView JXf;
    private Context ZAy;
    private ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private TextView f18162pc;
    private uLe ys;

    public JXf(Context context) {
        super(context);
        this.HFI = new AnimatorSet();
        this.ZAy = context;
        ys();
        HFI();
    }

    private void HFI() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.JXf, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.JXf, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.HFI.setDuration(800L);
        this.HFI.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void ys() {
        FrameLayout frameLayout = new FrameLayout(this.ZAy);
        this.ys = new uLe(this.ZAy);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 95.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.ys, layoutParams);
        this.ed = new ImageView(this.ZAy);
        int iZAy = Ztl.ZAy(this.ZAy, 60.0f);
        this.ed.setImageDrawable(com.bytedance.sdk.component.adexpress.pc.CjQ.ZAy(1, null, null, new int[]{iZAy, iZAy}, Integer.valueOf(Ztl.ZAy(this.ZAy, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 75.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.ed, layoutParams2);
        this.JXf = new ImageView(this.ZAy);
        int iZAy2 = Ztl.ZAy(this.ZAy, 50.0f);
        this.JXf.setImageDrawable(com.bytedance.sdk.component.adexpress.pc.CjQ.ZAy(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{iZAy2, iZAy2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 63.0f), (int) com.bytedance.sdk.component.adexpress.pc.qQ.ZAy(this.ZAy, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.JXf, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.ZAy);
        this.f18162pc = textView;
        textView.setTextColor(-1);
        this.f18162pc.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.f18162pc, layoutParams4);
    }

    public void JXf() {
        this.ys.ZAy();
    }

    public void ZAy() {
        this.HFI.start();
    }

    public void ed() {
        this.HFI.cancel();
    }

    public void pc() {
        this.ys.ed();
        this.ys.JXf();
    }

    public void setGuideText(String str) {
        this.f18162pc.setText(str);
    }
}
