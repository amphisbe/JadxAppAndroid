package com.bytedance.sdk.component.adexpress.HFI;

import android.content.Context;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class par extends FrameLayout {
    private final QgL JXf;
    private final TextView ZAy;
    private final ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final RotateAnimation f18176pc;

    public par(Context context) {
        super(context);
        addView(com.bytedance.sdk.component.adexpress.JXf.ZAy.pc(context));
        this.ZAy = (TextView) findViewById(2097610742);
        this.ed = (ImageView) findViewById(2097610745);
        this.JXf = (QgL) findViewById(2097610744);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 30.0f, 1, 0.65f, 1, 0.9f);
        this.f18176pc = rotateAnimation;
        rotateAnimation.setDuration(300L);
        rotateAnimation.setRepeatMode(2);
        rotateAnimation.setRepeatCount(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable getHaloAnimation() {
        return new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.par.1
            @Override // java.lang.Runnable
            public void run() {
                par.this.ed.startAnimation(par.this.f18176pc);
                par.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.par.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        par.this.JXf.ZAy(4);
                    }
                }, 100L);
                par.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.par.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        par.this.JXf.ZAy(4);
                    }
                }, 300L);
                par parVar = par.this;
                parVar.postDelayed(parVar.getHaloAnimation(), 1200L);
            }
        };
    }

    public void setText(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "Slide or click to jump to the details page or third-party application";
        }
        TextView textView = this.ZAy;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void ZAy() {
        postDelayed(getHaloAnimation(), 300L);
    }

    public void ed() {
        this.f18176pc.cancel();
    }
}
