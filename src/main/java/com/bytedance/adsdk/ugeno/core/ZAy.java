package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private String HFI;
    private List<C0060ZAy> JXf;
    private String ZAy;
    private float ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private long f17223pc;
    private long ys;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0060ZAy {
        private float[] CjQ;
        private float HFI;
        private String JEb;
        private String JXf;
        private long ZAy;
        private String cMH;
        private float ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private long f17224pc;
        private float qQ;
        private String ys;

        public float[] CjQ() {
            return this.CjQ;
        }

        public float HFI() {
            return this.HFI;
        }

        public String JEb() {
            return this.JEb;
        }

        public String JXf() {
            return this.JXf;
        }

        public long ZAy() {
            return this.ZAy;
        }

        public String cMH() {
            return this.cMH;
        }

        public float ed() {
            return this.ed;
        }

        public long pc() {
            return this.f17224pc;
        }

        public float qQ() {
            return this.qQ;
        }

        public String ys() {
            return this.ys;
        }

        public void JXf(float f5) {
            this.qQ = f5;
        }

        public void ZAy(long j) {
            this.ZAy = j;
        }

        public void ed(long j) {
            this.f17224pc = j;
        }

        public void pc(String str) {
            this.JEb = str;
        }

        public void JXf(String str) {
            this.cMH = str;
        }

        public void ZAy(float f5) {
            this.ed = f5;
        }

        public void ed(String str) {
            this.ys = str;
        }

        public void ZAy(String str) {
            this.JXf = str;
        }

        public void ed(float f5) {
            this.HFI = f5;
        }

        public void ZAy(float[] fArr) {
            this.CjQ = fArr;
        }

        public static C0060ZAy ZAy(JSONObject jSONObject, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
            if (jSONObject == null) {
                return null;
            }
            C0060ZAy c0060ZAy = new C0060ZAy();
            c0060ZAy.ZAy(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0060ZAy.ZAy(-1.0f);
            } else {
                try {
                    c0060ZAy.ZAy(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0060ZAy.ZAy(0.0f);
                }
            }
            c0060ZAy.ZAy(jSONObject.optString("loopMode"));
            c0060ZAy.ed(jSONObject.optString("type"));
            if (TextUtils.equals(c0060ZAy.ys(), "ripple")) {
                c0060ZAy.JXf(jSONObject.optString("rippleColor"));
            }
            View viewPar = jXf.par();
            Context context = viewPar != null ? viewPar.getContext() : null;
            if (TextUtils.equals(c0060ZAy.ys(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                String strZAy = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("valueTo"), jXf.QgL());
                int iZAy = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(jSONObject.optString("valueFrom"));
                int iZAy2 = com.bytedance.adsdk.ugeno.qQ.ZAy.ZAy(strZAy);
                c0060ZAy.ed(iZAy);
                c0060ZAy.JXf(iZAy2);
            } else if ((TextUtils.equals(c0060ZAy.ys(), "translateX") || TextUtils.equals(c0060ZAy.ys(), "translateY")) && context != null) {
                try {
                    float fZAy = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(context, (float) jSONObject.optDouble("valueFrom"));
                    float fZAy2 = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(context, (float) jSONObject.optDouble("valueTo"));
                    c0060ZAy.ed(fZAy);
                    c0060ZAy.JXf(fZAy2);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                c0060ZAy.ed((float) jSONObject.optDouble("valueFrom"));
                c0060ZAy.JXf((float) jSONObject.optDouble("valueTo"));
            }
            c0060ZAy.pc(jSONObject.optString("interpolator"));
            String strZAy2 = com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("startDelay"), jXf.QgL());
            Log.d("TAG", "createAnimationModel: ");
            c0060ZAy.ed(com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(strZAy2, 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i7 = 0;
                if ((TextUtils.equals(c0060ZAy.ys(), "translateX") || TextUtils.equals(c0060ZAy.ys(), "translateY")) && context != null) {
                    while (i7 < jSONArrayOptJSONArray.length()) {
                        fArr[i7] = com.bytedance.adsdk.ugeno.qQ.CjQ.ZAy(context, (float) ZAy.ZAy(jSONArrayOptJSONArray.optString(i7), jXf.QgL()));
                        i7++;
                    }
                } else {
                    while (i7 < jSONArrayOptJSONArray.length()) {
                        fArr[i7] = (float) ZAy.ZAy(jSONArrayOptJSONArray.optString(i7), jXf.QgL());
                        i7++;
                    }
                }
                c0060ZAy.ZAy(fArr);
            }
            return c0060ZAy;
        }
    }

    public String HFI() {
        return this.HFI;
    }

    public List<C0060ZAy> JXf() {
        return this.JXf;
    }

    public String ZAy() {
        return this.ZAy;
    }

    public float ed() {
        return this.ed;
    }

    public long pc() {
        return this.f17223pc;
    }

    public long ys() {
        return this.ys;
    }

    public void ZAy(String str) {
        this.ZAy = str;
    }

    public void ed(long j) {
        this.ys = j;
    }

    public void ZAy(float f5) {
        this.ed = f5;
    }

    public void ed(String str) {
        this.HFI = str;
    }

    public void ZAy(List<C0060ZAy> list) {
        this.JXf = list;
    }

    public void ZAy(long j) {
        this.f17223pc = j;
    }

    public static ZAy ZAy(String str, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ZAy(new JSONObject(str), jXf);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static ZAy ZAy(JSONObject jSONObject, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        return ZAy(jSONObject, null, jXf);
    }

    public static ZAy ZAy(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.ed.JXf jXf) {
        if (jSONObject == null) {
            return null;
        }
        ZAy zAy = new ZAy();
        zAy.ZAy(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            zAy.ZAy(-1.0f);
        } else {
            try {
                zAy.ZAy(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                zAy.ZAy(0.0f);
            }
        }
        zAy.ZAy(jSONObject.optLong("duration", 0L));
        zAy.ed(com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy(jSONObject.optString("startDelay"), jXf.QgL()), 0L));
        zAy.ed(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.qQ.ed.ZAy(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0060ZAy.ZAy(jSONObjectOptJSONObject, jXf));
            }
            zAy.ZAy(arrayList);
        }
        return zAy;
    }

    public static double ZAy(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.qQ.JXf.ZAy(com.bytedance.adsdk.ugeno.JXf.ed.ZAy((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
