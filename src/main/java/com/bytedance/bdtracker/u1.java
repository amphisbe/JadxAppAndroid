package com.bytedance.bdtracker;

import android.content.Context;
import com.bytedance.applog.util.HardwareUtils;
import com.bytedance.bdtracker.l0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class u1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s1 f17980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q1 f17981g;

    public u1(Context context, q1 q1Var, s1 s1Var) {
        super(false, false);
        this.f17979e = context;
        this.f17980f = s1Var;
        this.f17981g = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "DeviceParams";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        q1 q1Var = this.f17981g;
        if (q1Var.f17881c.isOperatorInfoEnabled() && !q1Var.a("carrier")) {
            String operatorName = HardwareUtils.getOperatorName(this.f17979e);
            if (l0.b.d(operatorName)) {
                s1.a(jSONObject, "carrier", operatorName);
            }
            String operatorMccMnc = HardwareUtils.getOperatorMccMnc(this.f17979e);
            if (l0.b.d(operatorMccMnc)) {
                s1.a(jSONObject, "mcc_mnc", operatorMccMnc);
            }
        }
        s1.a(jSONObject, "clientudid", ((m4) this.f17980f.f17930h).a());
        s1.a(jSONObject, "openudid", ((m4) this.f17980f.f17930h).c());
        return true;
    }
}
