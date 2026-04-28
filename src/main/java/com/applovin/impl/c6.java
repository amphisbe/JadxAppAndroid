package com.applovin.impl;

import com.applovin.impl.C1108m0;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c6 extends e6 {
    public c6(String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
    }

    private JSONObject a(b4 b4Var) {
        JSONObject jSONObjectE = e();
        JsonUtils.putString(jSONObjectE, "result", b4Var.b());
        Map mapA = b4Var.a();
        if (mapA != null) {
            JsonUtils.putJSONObject(jSONObjectE, MetricsSQLiteCacheKt.METRICS_PARAMS, new JSONObject(mapA));
        }
        return jSONObjectE;
    }

    public abstract void b(JSONObject jSONObject);

    @Override // com.applovin.impl.e6
    public int g() {
        return ((Integer) this.f16225a.a(l4.f14447b1)).intValue();
    }

    public abstract b4 h();

    public abstract void i();

    @Override // java.lang.Runnable
    public void run() {
        b4 b4VarH = h();
        if (b4VarH == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Pending reward not found");
            }
            i();
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.a(this.f16226b, "Reporting pending reward: " + b4VarH + "...");
        }
        a(a(b4VarH), new a());
    }

    public class a implements C1108m0.e {
        public a() {
        }

        @Override // com.applovin.impl.C1108m0.e
        public void a(String str, JSONObject jSONObject, int i7) {
            c6.this.b(jSONObject);
        }

        @Override // com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, JSONObject jSONObject) {
            c6.this.a(i7);
        }
    }
}
