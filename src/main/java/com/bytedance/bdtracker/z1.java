package com.bytedance.bdtracker;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class z1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f18084e;

    public z1(Context context) {
        super(true, true);
        this.f18084e = context;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Net";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        s1.a(jSONObject, "access", s4.a(this.f18084e, true));
        return true;
    }
}
