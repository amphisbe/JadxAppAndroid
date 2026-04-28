package com.bytedance.adsdk.ugeno.ZAy.ed;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ZAy.ys;
import com.bytedance.adsdk.ugeno.qQ.CjQ;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class pc extends ZAy {
    private List<Keyframe> CjQ;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ZAy.ed.pc$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ZAy;

        static {
            int[] iArr = new int[ys.values().length];
            ZAy = iArr;
            try {
                iArr[ys.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ZAy[ys.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public pc(Context context, com.bytedance.adsdk.ugeno.ed.JXf jXf, String str, Map<Float, String> map) {
        super(context, jXf, str, map);
        this.CjQ = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public TypeEvaluator HFI() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public void ZAy(float f5, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float fOptDouble = (float) jSONArray.optDouble(0);
            float fOptDouble2 = (float) jSONArray.optDouble(1);
            if (this.f17219pc == ys.TRANSLATE) {
                fOptDouble = CjQ.ZAy(this.ZAy, fOptDouble);
                fOptDouble2 = CjQ.ZAy(this.ZAy, fOptDouble2);
            }
            this.ys.add(Keyframe.ofFloat(f5, fOptDouble));
            this.CjQ.add(Keyframe.ofFloat(f5, fOptDouble2));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public void ed() {
        Keyframe keyframeOfFloat;
        Keyframe keyframeOfFloat2;
        int i7 = AnonymousClass1.ZAy[this.f17219pc.ordinal()];
        if (i7 == 1) {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.qQ.GEA());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.qQ.NJ());
        } else if (i7 != 2) {
            keyframeOfFloat = null;
            keyframeOfFloat2 = null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(0.0f, this.qQ.uLe());
            keyframeOfFloat2 = Keyframe.ofFloat(0.0f, this.qQ.YF());
        }
        if (keyframeOfFloat != null) {
            this.ys.add(keyframeOfFloat);
        }
        if (keyframeOfFloat2 != null) {
            this.CjQ.add(keyframeOfFloat2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ZAy.ed.ZAy
    public List<PropertyValuesHolder> ys() {
        String strEd = this.f17219pc.ed();
        pc();
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(strEd + "X", (Keyframe[]) this.ys.toArray(new Keyframe[0]));
        this.HFI.add(propertyValuesHolderOfKeyframe);
        PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(strEd + "Y", (Keyframe[]) this.CjQ.toArray(new Keyframe[0]));
        this.HFI.add(propertyValuesHolderOfKeyframe2);
        TypeEvaluator typeEvaluatorHFI = HFI();
        if (typeEvaluatorHFI != null) {
            propertyValuesHolderOfKeyframe.setEvaluator(typeEvaluatorHFI);
            propertyValuesHolderOfKeyframe2.setEvaluator(typeEvaluatorHFI);
        }
        return this.HFI;
    }
}
