package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.tracker.network.v;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i extends h<JSONObject> implements v.a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final j<JSONObject> f28876C;

    public i(int i7, String str, String str2, long j, j<JSONObject> jVar) {
        super(i7, str, 0, str2, j);
        this.f28876C = jVar;
        a((v.a) this);
    }

    private void b(v<JSONObject> vVar) {
        j<JSONObject> jVar = this.f28876C;
        if (jVar != null) {
            try {
                jVar.b(this, vVar, vVar.f29004c.f28852a);
            } catch (Exception e2) {
                p0.b(h.f28870B, e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public void a(JSONObject jSONObject) {
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public v<JSONObject> a(q qVar) {
        try {
            String str = new String(qVar.f28930b, StandardCharsets.UTF_8);
            if (qVar.f28929a == 204) {
                v<JSONObject> vVarA = v.a(new JSONObject(), com.mbridge.msdk.tracker.network.toolbox.f.a(qVar));
                a(vVarA, qVar);
                return vVarA;
            }
            v<JSONObject> vVarA2 = v.a(new JSONObject(str), com.mbridge.msdk.tracker.network.toolbox.f.a(qVar));
            a(vVarA2, qVar);
            return vVarA2;
        } catch (JSONException e2) {
            p0.b(h.f28870B, e2.getMessage());
            v<JSONObject> vVarA3 = v.a(new s(e2));
            b(vVarA3);
            return vVarA3;
        } catch (Throwable th) {
            v<JSONObject> vVarA4 = v.a(new a0(th));
            b(vVarA4);
            return vVarA4;
        }
    }

    private void a(v<JSONObject> vVar, q qVar) {
        j<JSONObject> jVar = this.f28876C;
        if (jVar != null) {
            try {
                jVar.a(this, vVar, qVar);
            } catch (Exception e2) {
                p0.b(h.f28870B, e2.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.v.a
    public void a(b0 b0Var) {
        b(v.a(b0Var));
    }
}
