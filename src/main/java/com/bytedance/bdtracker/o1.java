package com.bytedance.bdtracker;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class o1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q1 f17842e;

    public o1(q1 q1Var) {
        super(true, false);
        this.f17842e = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Cdid";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        String strA = g5.a(this.f17842e.f17884f);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        jSONObject.put("cdid", strA);
        return true;
    }
}
