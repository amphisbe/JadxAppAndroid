package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.c0;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONArray f22464a = new JSONArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22465b;

    public class a extends c0.a<String> {
        public a(Class cls) {
            super(cls);
        }

        @Override // com.kwai.network.a.c0.b
        public void a(c0.c cVar, Exception exc, @NonNull c0.b.a aVar) {
            gc.a("ReportNetwork", "自定义埋点上报失败 errCode：" + aVar.f21849a, exc);
            jr.this.a(aVar.f21849a, "自定义埋点上报失败");
        }

        @Override // com.kwai.network.a.c0.b
        public void a(c0.c cVar, Object obj, @NonNull c0.b.a aVar) {
            gc.a("ReportNetwork", "定义埋点上报成功" + jr.this.f22464a);
            jr.this.a();
        }
    }

    public jr(String str) {
        this.f22465b = str;
    }

    public abstract void a();

    public abstract void a(int i7, String str);

    public void a(@NonNull List<er> list) {
        if (list.isEmpty()) {
            return;
        }
        JSONArray jSONArray = this.f22464a;
        for (er erVar : list) {
            JSONObject jSONObject = new JSONObject();
            C3139f.a(jSONObject, "custom_stat_key", erVar.f22034a);
            C3139f.a(jSONObject, "custom_stat_value", erVar.f22035b);
            jSONArray.put(jSONObject);
        }
        b();
    }

    public final void b() {
        s5 s5Var = new s5();
        s5Var.f23368d = this.f22465b;
        s5Var.f23367c.put("eventList", this.f22464a);
        c0 c0Var = (c0) ServiceManager.get(c0.class);
        if (c0Var != null) {
            c0Var.a(s5Var, new a(String.class));
        } else {
            gc.c("ReportNetwork", "自定义埋点上报失败  INetworkService 未注册");
            a(0, "INetworkService 未注册");
        }
    }
}
