package com.bytedance.adsdk.ugeno.ZAy.ed;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.ZAy.ys;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class JXf extends ZAy {
    public JXf(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, TreeMap<Float, String> treeMap) {
        super(context, jXf, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public TypeEvaluator HFI() {
        return this.f17219pc == ys.BACKGROUND_COLOR ? new ArgbEvaluator() : new IntEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public void ZAy(float f5, String str) {
        this.ys.add(this.f17219pc == ys.BACKGROUND_COLOR ? Keyframe.ofInt(f5, com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(str)) : Keyframe.ofInt(f5, com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(str, 0)));
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public void ed() {
        if (this.f17219pc == ys.BACKGROUND_COLOR) {
            this.ys.add(Keyframe.ofInt(0.0f, this.qQ.DZJ()));
        }
    }
}
