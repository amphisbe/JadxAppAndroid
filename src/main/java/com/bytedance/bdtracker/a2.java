package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1 f17396f;

    public a2(Context context, q1 q1Var) {
        super(true, false);
        this.f17395e = context;
        this.f17396f = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Oaid";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        q1 q1Var = this.f17396f;
        SharedPreferences sharedPreferences = q1Var.f17884f;
        if (!q1Var.j()) {
            return true;
        }
        Map mapA = g5.a(this.f17395e);
        if (mapA == null) {
            return false;
        }
        jSONObject.put("oaid", new JSONObject(mapA));
        return true;
    }
}
