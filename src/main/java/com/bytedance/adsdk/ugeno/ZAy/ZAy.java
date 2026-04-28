package com.bytedance.adsdk.ugeno.ZAy;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.ZAy.JXf;
import com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends AnimatorListenerAdapter {
    private String CjQ;
    private int HFI = 1;
    private ed JEb;
    private ValueAnimator JXf;
    private com.bytedance.adsdk.ugeno.ed.JXf ZAy;
    private JXf ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Context f17214pc;
    private com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy qQ;
    private int ys;

    public ZAy(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, JXf jXf2) {
        this.ZAy = jXf;
        this.ed = jXf2;
        this.f17214pc = context;
    }

    public void JXf() {
        ValueAnimator valueAnimator = this.JXf;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void ZAy() {
        ValueAnimator valueAnimator = this.JXf;
        if (valueAnimator == null || this.HFI == 0 || this.ys == Integer.MIN_VALUE) {
            return;
        }
        valueAnimator.start();
    }

    public void ed() {
        ValueAnimator valueAnimator = this.JXf;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        ed edVar = this.JEb;
        if (edVar != null) {
            edVar.ed();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        ed edVar = this.JEb;
        if (edVar != null) {
            edVar.ZAy();
        }
    }

    public ValueAnimator pc() {
        String key;
        com.bytedance.adsdk.ugeno.ZAy.ed.ZAy jXf;
        JXf jXf2 = this.ed;
        if (jXf2 == null || this.ZAy == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapEd = jXf2.ed();
        ArrayList arrayList = new ArrayList();
        if (mapEd != null && !mapEd.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapEd.entrySet()) {
                if (entry != null) {
                    key = entry.getKey();
                    String strJXf = ys.ZAy(key).JXf();
                    strJXf.getClass();
                    switch (strJXf) {
                        case "int":
                            jXf = new com.bytedance.adsdk.ugeno.ZAy.ed.JXf(this.f17214pc, this.ZAy, key, entry.getValue());
                            break;
                        case "float":
                            jXf = new com.bytedance.adsdk.ugeno.ZAy.ed.ed(this.f17214pc, this.ZAy, key, entry.getValue());
                            break;
                        case "point":
                            jXf = new com.bytedance.adsdk.ugeno.ZAy.ed.pc(this.f17214pc, this.ZAy, key, entry.getValue());
                            break;
                        default:
                            jXf = null;
                            break;
                    }
                    if (jXf != null) {
                        arrayList.addAll(jXf.ys());
                    }
                }
            }
        }
        JSONObject jSONObjectZAy = this.ed.ZAy();
        if (jSONObjectZAy != null) {
            com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy ZAy = ZAy.C0059ZAy.ZAy(this.ZAy, jSONObjectZAy);
            this.qQ = ZAy;
            if (ZAy != null) {
                arrayList.addAll(ZAy.JXf());
            }
        }
        final View viewPar = this.ZAy.par();
        if (viewPar == null) {
            return null;
        }
        final JXf.ZAy zAyQQ = this.ed.qQ();
        if (zAyQQ != null) {
            viewPar.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.ZAy.ZAy.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = viewPar.getWidth();
                    int height = viewPar.getHeight();
                    viewPar.setPivotX(pc.ZAy(zAyQQ.ZAy, width));
                    viewPar.setPivotY(pc.ZAy(zAyQQ.ed, height));
                }
            });
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewPar, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.ys = pc.ZAy(this.ed.pc());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.ed.JXf());
        int i7 = this.ys;
        if (i7 != Integer.MIN_VALUE) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i7);
        }
        this.HFI = this.ed.cMH();
        this.CjQ = this.ed.JEb();
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.ed.HFI());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(pc.ZAy(this.ed.ys()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(pc.ed(this.ed.CjQ()));
        objectAnimatorOfPropertyValuesHolder.addListener(this);
        this.JXf = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }

    public String ys() {
        return this.CjQ;
    }

    public void ed(Canvas canvas) {
        com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ed(canvas);
        }
    }

    public void ZAy(ed edVar) {
        this.JEb = edVar;
    }

    public void ZAy(Canvas canvas) {
        com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ZAy(canvas);
        }
    }

    public void ZAy(int i7, int i9) {
        com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy zAy = this.qQ;
        if (zAy != null) {
            zAy.ZAy(i7, i9);
        }
    }
}
