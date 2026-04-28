package com.kuaishou.weapon.p0;

import android.content.Context;
import com.kwad.sdk.datacollection.KsSafetyPrivateDataController;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21190b;

    public cg(Context context, int i7) {
        this.f21189a = context;
        this.f21190b = i7;
    }

    public String a(String str) {
        JSONObject jSONObjectA;
        try {
            JSONObject jSONObjectA2 = new ck(str, ci.j).a(this.f21189a);
            if (jSONObjectA2 == null || (jSONObjectA = a()) == null) {
                return null;
            }
            jSONObjectA2.put("module_section", jSONObjectA);
            return jSONObjectA2.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public JSONObject a() {
        JSONArray jSONArrayA;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            if (!WeaponHI.as) {
                return null;
            }
            h hVarA = h.a(this.f21189a, "re_po_rt");
            int iB = hVarA.b(dd.f21352o, 0);
            boolean zE = hVarA.e("a1_p_s_p_s");
            boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
            if (iB == 1 && ((zE || zE2) && (jSONArrayA = new w(this.f21189a).a(0)) != null)) {
                jSONObject.put("10000", jSONArrayA);
                try {
                    jSONObject.put("11301", bf.c(KsSafetyPrivateDataController.getInstance().getSdkType()));
                    jSONObject.put("11302", bf.c(KsSafetyPrivateDataController.getInstance().getSdkVersion()));
                    jSONObject.put("11303", bf.c(KsSafetyPrivateDataController.getInstance().getAppId()));
                } catch (Throwable unused) {
                }
                jSONObject.put("11007", System.currentTimeMillis() - jCurrentTimeMillis);
                jSONObject.put("11017", jSONObject.toString().length());
                return jSONObject;
            }
        } catch (Throwable unused2) {
        }
        return null;
    }
}
