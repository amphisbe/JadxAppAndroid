package com.bytedance.sdk.openadsdk.core.par.ed;

import com.bytedance.sdk.openadsdk.core.par.ed.JXf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ed extends JXf implements Comparable<ed> {
    private final float ZAy;

    public static class ZAy {
        private final String ZAy;
        private final float ed;
        private JXf.EnumC0134JXf JXf = JXf.EnumC0134JXf.TRACKING_URL;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private boolean f18582pc = false;

        public ZAy(String str, float f5) {
            this.ZAy = str;
            this.ed = f5;
        }

        public ed ZAy() {
            return new ed(this.ed, this.ZAy, this.JXf, Boolean.valueOf(this.f18582pc));
        }
    }

    public boolean ZAy(float f5) {
        return this.ZAy <= f5 && !ys();
    }

    public JSONObject ed() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", JXf());
        jSONObject.put("trackingFraction", this.ZAy);
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.par.ed.JXf
    public void m_() {
        super.m_();
    }

    public String toString() {
        return super.toString();
    }

    private ed(float f5, String str, JXf.EnumC0134JXf enumC0134JXf, Boolean bool) {
        super(str, enumC0134JXf, bool);
        this.ZAy = f5;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
    public int compareTo(ed edVar) {
        if (edVar == null) {
            return 1;
        }
        float f5 = this.ZAy;
        float f10 = edVar.ZAy;
        if (f5 > f10) {
            return 1;
        }
        return f5 < f10 ? -1 : 0;
    }
}
