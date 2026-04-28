package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdtracker.l0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e2 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f17552e;

    public e2(Context context, q1 q1Var, s1 s1Var) {
        super(true, false, false);
        this.f17552e = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "ServerId";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        SharedPreferences sharedPreferences = this.f17552e.f17884f;
        String string = sharedPreferences.getString("device_id", null);
        s1.a(jSONObject, "device_id", string);
        String string2 = sharedPreferences.getString("bd_did", null);
        s1.a(jSONObject, "bd_did", string2);
        String string3 = sharedPreferences.getString("install_id", null);
        String string4 = sharedPreferences.getString(this.f17552e.e(), null);
        s1.a(jSONObject, "install_id", string3);
        s1.a(jSONObject, "ssid", string4);
        long j = 0;
        long j9 = sharedPreferences.getLong("register_time", 0L);
        if ((l0.b.a(string3) && ((l0.b.a(string) || l0.b.a(string2)) && l0.b.a(string4))) || j9 == 0) {
            j = j9;
        } else {
            this.f17552e.f17884f.edit().putLong("register_time", 0L).apply();
        }
        jSONObject.put("register_time", j);
        return true;
    }
}
