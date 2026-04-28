package com.bytedance.bdtracker;

import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.LogUtils;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends c0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long[] f17605h = {10000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3 f17606g;

    public class a implements EventBus.DataFetcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Set f17607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f17608b;

        public a(Set set, boolean z3) {
            this.f17607a = set;
            this.f17608b = z3;
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("$$APP_ID", i0.this.f17428f.f17470m);
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f17607a.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                jSONObject.put("$$UPLOAD_STATUS", this.f17608b ? "success" : "failed");
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public i0(e0 e0Var) {
        super(e0Var);
        this.f17606g = new c3("sender_", e0Var.f17525e);
    }

    public final void a(Set<String> set, boolean z3) {
        if (set == null || set.isEmpty()) {
            return;
        }
        LogUtils.sendJsonFetcher("event_upload_eid", new a(set, z3));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.bdtracker.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c() {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.i0.c():boolean");
    }

    @Override // com.bytedance.bdtracker.c0
    public String d() {
        return "sender";
    }

    @Override // com.bytedance.bdtracker.c0
    public long[] e() {
        return f17605h;
    }

    @Override // com.bytedance.bdtracker.c0
    public boolean f() {
        return true;
    }

    @Override // com.bytedance.bdtracker.c0
    public long g() {
        q1 q1Var = this.f17427e.f17525e;
        return q1Var.a(q1Var.f17893q) ? q1Var.f17893q : q1Var.f17884f.getLong("batch_event_interval", 60000L);
    }

    public boolean a(c4 c4Var) {
        boolean z3;
        JSONObject jSONObject;
        int iA;
        q3 q3Var = this.f17428f.j;
        e0 e0Var = this.f17427e;
        String[] strArrA = q3Var.a(e0Var, e0Var.f17529i.e(), c4Var.f17971l);
        try {
            jSONObject = new JSONObject(new String(c4Var.f17446z));
            jSONObject.put("local_time", System.currentTimeMillis() / 1000);
            iA = this.f17428f.k.a(strArrA, jSONObject, this.f17427e.f17525e);
            z3 = true;
        } catch (Throwable th) {
            th = th;
            z3 = false;
        }
        if (iA == 200) {
            this.f17606g.c();
            c4Var.f17437A = 0;
            try {
                a(c4Var.l(), true);
                this.f17427e.c().a(jSONObject);
            } catch (Throwable th2) {
                th = th2;
                this.f17427e.f17524d.f17455D.error(4, "Send pack failed", th, new Object[0]);
                a(c4Var.l(), false);
            }
            return z3;
        }
        if (iA >= 500 && iA < 600) {
            this.f17606g.b();
        }
        e0 e0Var2 = this.f17427e;
        l2.a(e0Var2.f17535q, 13L, e0Var2.d(), iA);
        this.f17427e.f17524d.f17455D.error(4, "Send pack failed:{}", Integer.valueOf(iA));
        c4Var.f17437A++;
        a(c4Var.l(), false);
        return false;
    }
}
