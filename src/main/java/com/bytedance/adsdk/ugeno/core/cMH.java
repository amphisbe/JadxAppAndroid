package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.core.ZAy;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private int HFI;
    private AnimatorSet JXf = new AnimatorSet();
    Paint ZAy;
    private ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private View f17226pc;
    private String qQ;
    private int ys;

    public cMH(View view, ZAy zAy) {
        this.f17226pc = view;
        this.ed = zAy;
        Paint paint = new Paint();
        this.ZAy = paint;
        paint.setAntiAlias(true);
    }

    public void ed() {
        AnimatorSet animatorSet = this.JXf;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void ZAy() {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        List<ZAy.C0060ZAy> listJXf = this.ed.JXf();
        if (listJXf == null || listJXf.size() <= 0) {
            return;
        }
        for (ZAy.C0060ZAy c0060ZAy : listJXf) {
            if (c0060ZAy != null) {
                objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0060ZAy.ZAy());
                if (TextUtils.equals(c0060ZAy.ys(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0060ZAy.ys(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0060ZAy.ys());
                }
                objectAnimator.setStartDelay(c0060ZAy.pc());
                objectAnimator.setTarget(this.f17226pc);
                if (TextUtils.equals(c0060ZAy.ys(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setIntValues((int) c0060ZAy.HFI(), (int) c0060ZAy.qQ());
                    Log.d("UGenAnimation", "playAnimation: from = " + c0060ZAy.HFI() + "; to=" + c0060ZAy.qQ());
                } else {
                    objectAnimator.setFloatValues(c0060ZAy.HFI(), c0060ZAy.qQ());
                }
                int iEd = (int) this.ed.ed();
                if (iEd != 0) {
                    objectAnimator.setRepeatCount(iEd);
                } else {
                    objectAnimator.setRepeatCount((int) c0060ZAy.ed());
                }
                if (TextUtils.equals(c0060ZAy.ys(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strHFI = this.ed.HFI();
                if (TextUtils.isEmpty(strHFI)) {
                    strHFI = c0060ZAy.JXf();
                }
                if (TextUtils.equals(strHFI, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0060ZAy.CjQ() != null && c0060ZAy.CjQ().length > 0) {
                    objectAnimator.setFloatValues(c0060ZAy.CjQ());
                }
                if (TextUtils.equals(c0060ZAy.ys(), "rotationX")) {
                    this.f17226pc.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.cMH.1
                        @Override // java.lang.Runnable
                        public void run() {
                            cMH.this.f17226pc.setPivotX(cMH.this.f17226pc.getWidth() / 2.0f);
                            cMH.this.f17226pc.setPivotY(cMH.this.f17226pc.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0060ZAy.ys(), "ripple")) {
                    this.qQ = c0060ZAy.cMH();
                }
                String strJEb = c0060ZAy.JEb();
                strJEb.getClass();
                switch (strJEb) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.ed.pc() != 0) {
            this.JXf.setDuration(this.ed.pc());
        }
        this.JXf.setStartDelay(this.ed.ys());
        if (TextUtils.equals(this.ed.ZAy(), "sequentially")) {
            this.JXf.playSequentially(arrayList);
        } else {
            this.JXf.playTogether(arrayList);
        }
        this.JXf.start();
    }

    public void ZAy(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.qQ)) {
                return;
            }
            this.ZAy.setColor(com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(this.qQ));
            this.ZAy.setAlpha(90);
            ((ViewGroup) this.f17226pc.getParent()).setClipChildren(true);
            canvas.drawCircle(this.ys, this.HFI, Math.min(r0, r2) * 2 * iAnimation.getRipple(), this.ZAy);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void ZAy(int i7, int i9) {
        this.ys = i7 / 2;
        this.HFI = i9 / 2;
    }
}
