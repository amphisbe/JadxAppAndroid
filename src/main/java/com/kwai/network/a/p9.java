package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.DataCheckRuleMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class p9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataCheckRuleMap f22982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f22983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W9.l f22985d;

    public p9(Object obj, String dataTypeKey, W9.l lVar) {
        Intrinsics.checkNotNullParameter(dataTypeKey, "dataTypeKey");
        this.f22983b = obj;
        this.f22984c = dataTypeKey;
        this.f22985d = lVar;
        this.f22982a = ea.f21993b.a();
    }

    public static final /* synthetic */ void a(p9 p9Var, String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        p9Var.getClass();
        JSONObject jSONObject3 = new JSONObject();
        W9.l lVar = p9Var.f22985d;
        if (lVar != null) {
        }
        u8.a(jSONObject3, jSONObject);
        jSONObject3.put("data_type", p9Var.f22984c);
        jSONObject3.put("data_error", jSONObject2);
        gc.a("AdDataMonitor", "onErrorDetected eventId:" + str + ", message:" + jSONObject3);
        ((d9) c9.f21865e).b(str, jSONObject3);
    }
}
