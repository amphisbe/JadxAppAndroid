package com.bytedance.adsdk.ugeno.ZAy.ZAy;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZAy {
    private String JXf;
    protected JSONObject ZAy;
    protected com.bytedance.adsdk.ugeno.ed.JXf ed;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ZAy.ZAy.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0059ZAy {
        public static ZAy ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
            if (jXf == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.getClass();
            switch (strOptString) {
                case "stretch":
                    return new ys(jXf, jSONObject);
                case "ripple":
                    return new ed(jXf, jSONObject);
                case "rub_in":
                    return new JXf(jXf, jSONObject);
                case "shine":
                    return new pc(jXf, jSONObject);
                default:
                    return null;
            }
        }
    }

    public ZAy(com.bytedance.adsdk.ugeno.ed.JXf jXf, JSONObject jSONObject) {
        this.ZAy = jSONObject;
        this.ed = jXf;
        ZAy();
    }

    public abstract List<PropertyValuesHolder> JXf();

    public void ZAy() {
        this.JXf = this.ZAy.optString("type");
        ed();
    }

    public abstract void ZAy(int i7, int i9);

    public abstract void ZAy(Canvas canvas);

    public abstract void ed();

    public abstract void ed(Canvas canvas);

    public String pc() {
        return this.JXf;
    }
}
