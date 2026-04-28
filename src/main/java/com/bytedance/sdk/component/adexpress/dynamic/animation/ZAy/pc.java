package com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class pc implements SEt {
    public View JXf;
    com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Set<ScheduledFuture<?>> f18204pc = new HashSet();
    public List<ObjectAnimator> ZAy = ZAy();

    public class ZAy implements Runnable {
        ObjectAnimator ZAy;
        ScheduledFuture<?> ed;

        public ZAy(ObjectAnimator objectAnimator) {
            this.ZAy = objectAnimator;
        }

        public void ZAy(ScheduledFuture<?> scheduledFuture) {
            this.ed = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf() != null) {
                com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf().JXf().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc.ZAy.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ZAy.this.ZAy.resume();
                    }
                });
                if (this.ed != null) {
                    pc.this.f18204pc.remove(this.ed);
                }
            }
        }
    }

    public pc(View view, com.bytedance.sdk.component.adexpress.dynamic.pc.ZAy zAy) {
        this.JXf = view;
        this.ed = zAy;
    }

    public void JXf() {
        List<ObjectAnimator> list = this.ZAy;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.ed.uLe() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        ZAy zAy = pc.this.new ZAy(objectAnimator);
                        ScheduledFuture<?> scheduledFutureZAy = com.bytedance.sdk.component.adexpress.pc.pc.ZAy(zAy, (long) (pc.this.ed.uLe() * 1000.0d), TimeUnit.MILLISECONDS);
                        zAy.ZAy(scheduledFutureZAy);
                        pc.this.f18204pc.add(scheduledFutureZAy);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }
    }

    public abstract List<ObjectAnimator> ZAy();

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SEt
    public void ed() {
        List<ObjectAnimator> list = this.ZAy;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.f18204pc.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    public ObjectAnimator ZAy(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.ed.bzE() * 1000.0d));
        if (this.ed.GEA() > 0) {
            objectAnimator.setRepeatCount(this.ed.GEA() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.ed.NJ())) {
            if ("alternate".equals(this.ed.NJ()) || "alternate-reverse".equals(this.ed.NJ())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if ("ease-in-out".equals(this.ed.TH())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.ed.NJ())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.ed.NJ())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.ZAy.pc.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    pc.this.JXf.setVisibility(0);
                    if (pc.this.JXf.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HFI) {
                        ((View) pc.this.JXf.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }
}
