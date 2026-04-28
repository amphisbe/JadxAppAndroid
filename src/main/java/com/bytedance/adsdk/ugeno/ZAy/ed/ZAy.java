package com.bytedance.adsdk.ugeno.ZAy.ed;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.ZAy.ys;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy {
    protected Map<Float, String> JXf;
    protected Context ZAy;
    protected String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected ys f17219pc;
    protected com.bytedance.adsdk.ugeno.ed.JXf qQ;
    protected List<PropertyValuesHolder> HFI = new ArrayList();
    protected List<Keyframe> ys = new ArrayList();

    public ZAy(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, Map<Float, String> map) {
        this.ZAy = context;
        this.ed = str;
        this.JXf = map;
        this.f17219pc = ys.ZAy(this.ed);
        this.qQ = jXf;
    }

    public abstract TypeEvaluator HFI();

    public void JXf() {
        Map<Float, String> map = this.JXf;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.JXf;
        if (map2 instanceof TreeMap) {
            Float f5 = (Float) ((TreeMap) map2).lastKey();
            if (f5.floatValue() != 100.0f) {
                ZAy(100.0f, this.JXf.get(f5));
            }
        }
    }

    public abstract void ZAy(float f5, String str);

    public boolean ZAy() {
        Map<Float, String> map = this.JXf;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.JXf.containsKey(Float.valueOf(0.0f));
    }

    public abstract void ed();

    public void pc() {
        Map<Float, String> map = this.JXf;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!ZAy()) {
            ed();
        }
        for (Map.Entry<Float, String> entry : this.JXf.entrySet()) {
            if (entry != null) {
                ZAy(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        JXf();
    }

    public List<PropertyValuesHolder> ys() {
        String strEd = this.f17219pc.ed();
        pc();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strEd, (Keyframe[]) this.ys.toArray(new Keyframe[0]));
        TypeEvaluator typeEvaluatorHFI = HFI();
        if (typeEvaluatorHFI != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorHFI);
        }
        this.HFI.add(propertyValuesHolderOfKeyframe);
        return this.HFI;
    }
}
