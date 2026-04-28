package com.kuaishou.weapon.p0;

import android.content.Context;
import com.kwad.sdk.datacollection.KsSafetyPrivateDataController;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f21187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21188b;

    public cf(Context context, int i7) {
        this.f21187a = context;
        this.f21188b = i7;
    }

    public String a(String str) {
        JSONObject jSONObjectA;
        try {
            JSONObject jSONObjectA2 = new ck(str, ci.j).a(this.f21187a);
            if (jSONObjectA2 != null && (jSONObjectA = a()) != null && jSONObjectA.length() != 0) {
                jSONObjectA2.put("module_section", jSONObjectA);
                return jSONObjectA2.toString();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (h.a(this.f21187a, "re_po_rt").b(dd.f21362y, 1) != 1) {
                return null;
            }
            try {
                JSONArray jSONArrayA = new x().a(this.f21187a);
                if (jSONArrayA != null && jSONArrayA.length() > 0) {
                    jSONObject.put("10000", jSONArrayA);
                    jSONObject.put("11301", bf.c(KsSafetyPrivateDataController.getInstance().getSdkType()));
                    jSONObject.put("11302", bf.c(KsSafetyPrivateDataController.getInstance().getSdkVersion()));
                    jSONObject.put("11303", bf.c(KsSafetyPrivateDataController.getInstance().getAppId()));
                }
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
