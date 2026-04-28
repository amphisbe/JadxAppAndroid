package com.bytedance.bdtracker;

import android.content.Context;
import android.telephony.TelephonyManager;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g2 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17569e;

    public g2(Context context) {
        super(true, false);
        this.f17569e = context;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "SimCountry";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        TelephonyManager telephonyManager = (TelephonyManager) this.f17569e.getSystemService("phone");
        if (telephonyManager == null) {
            return true;
        }
        s1.a(jSONObject, "sim_region", telephonyManager.getSimCountryIso());
        return true;
    }
}
