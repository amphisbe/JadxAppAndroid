package com.applovin.impl;

import com.applovin.impl.C1108m0;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class i6 extends e6 {
    public i6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    private b4 b(JSONObject jSONObject) {
        Map<String, String> mapEmptyMap;
        String string;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(Z1.a.u("results", jSONObject), 0, new JSONObject());
        AbstractC1110n0.c(jSONObject2, this.f16225a);
        AbstractC1110n0.b(jSONObject, this.f16225a);
        AbstractC1110n0.a(jSONObject, this.f16225a);
        try {
            mapEmptyMap = JsonUtils.toStringMap((JSONObject) jSONObject2.get(MetricsSQLiteCacheKt.METRICS_PARAMS));
        } catch (Throwable unused) {
            mapEmptyMap = Collections.emptyMap();
        }
        try {
            string = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            string = IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT;
        }
        return b4.a(string, mapEmptyMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        b4 b4VarB = b(jSONObject);
        a(b4VarB);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Pending reward handled: " + b4VarB);
        }
    }

    public abstract void a(b4 b4Var);

    @Override // com.applovin.impl.e6
    public int g() {
        return ((Integer) this.f16225a.a(l4.f14441a1)).intValue();
    }

    public abstract boolean h();

    @Override // java.lang.Runnable
    public void run() {
        a(e(), new a());
    }

    public class a implements C1108m0.e {
        public a() {
        }

        @Override // com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            if (i6.this.h()) {
                com.applovin.impl.sdk.o oVar = i6.this.f16227c;
                if (com.applovin.impl.sdk.o.a()) {
                    i6 i6Var = i6.this;
                    i6Var.f16227c.b(i6Var.f16226b, "Reward validation succeeded with code " + i7 + " but task was cancelled already");
                }
                com.applovin.impl.sdk.o oVar2 = i6.this.f16227c;
                if (com.applovin.impl.sdk.o.a()) {
                    i6 i6Var2 = i6.this;
                    i6Var2.f16227c.b(i6Var2.f16226b, "Response: " + jSONObject);
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.o oVar3 = i6.this.f16227c;
            if (com.applovin.impl.sdk.o.a()) {
                i6 i6Var3 = i6.this;
                i6Var3.f16227c.a(i6Var3.f16226b, "Reward validation succeeded with code " + i7 + " and response: " + jSONObject);
            }
            i6.this.c(jSONObject);
        }

        @Override // com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            if (i6.this.h()) {
                com.applovin.impl.sdk.o oVar = i6.this.f16227c;
                if (com.applovin.impl.sdk.o.a()) {
                    i6 i6Var = i6.this;
                    i6Var.f16227c.b(i6Var.f16226b, "Reward validation failed with error code " + i7 + " but task was cancelled already");
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.o oVar2 = i6.this.f16227c;
            if (com.applovin.impl.sdk.o.a()) {
                i6 i6Var2 = i6.this;
                i6Var2.f16227c.b(i6Var2.f16226b, N.j(i7, "Reward validation failed with code ", " and error: ", str2));
            }
            i6.this.a(i7);
        }
    }
}
