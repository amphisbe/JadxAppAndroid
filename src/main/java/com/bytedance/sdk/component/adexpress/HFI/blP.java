package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ss.texturerender.TextureRenderKeys;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class blP extends LinearLayout {
    private LinearLayout CjQ;
    private TextView HFI;
    private int JEb;
    private ImageView JXf;
    private JSONObject QgL;
    private TextView ZAy;
    private int cMH;
    private TextView ed;
    private int par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.utils.ycf f18169pc;
    private ZAy qQ;
    private TextView ys;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.HFI.blP$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (blP.this.JXf != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new ed(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.HFI.blP.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        blP.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.HFI.blP.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                blP.this.JXf.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                blP.this.JXf.startAnimation(rotateAnimation);
            }
        }
    }

    public interface ZAy {
    }

    public static class ed implements Interpolator {
        private ed() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            return f5 <= 0.25f ? (f5 * (-2.0f)) + 0.5f : f5 <= 0.5f ? (f5 * 4.0f) - 1.0f : f5 <= 0.75f ? (f5 * (-4.0f)) + 3.0f : (f5 * 2.0f) - 1.5f;
        }

        public /* synthetic */ ed(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public blP(Context context, View view, int i7, int i9, int i10, JSONObject jSONObject) {
        super(context);
        this.JEb = i7;
        this.cMH = i9;
        this.par = i10;
        this.QgL = jSONObject;
        ZAy(context, view);
    }

    public LinearLayout getShakeLayout() {
        return this.CjQ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.f18169pc == null) {
                this.f18169pc = new com.bytedance.sdk.component.utils.ycf(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.HFI.blP.2
            };
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
    }

    public void setOnShakeViewListener(ZAy zAy) {
        this.qQ = zAy;
    }

    public void setShakeText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.ys.setText(str);
        } else {
            this.ys.setVisibility(8);
            this.HFI.setVisibility(8);
        }
    }

    public void ZAy(Context context, View view) {
        addView(view);
        this.CjQ = (LinearLayout) findViewById(2097610727);
        this.JXf = (ImageView) findViewById(2097610725);
        this.ZAy = (TextView) findViewById(2097610724);
        this.ed = (TextView) findViewById(2097610726);
        this.ys = (TextView) findViewById(2097610723);
        this.HFI = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.CjQ.setBackground(gradientDrawable);
    }

    public void ZAy() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, TextureRenderKeys.KEY_IS_ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }
}
