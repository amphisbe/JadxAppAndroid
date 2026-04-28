package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.tracker.network.v;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes3.dex */
public class k extends h<String> implements v.a {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final j<String> f28877C;

    public k(int i7, String str, String str2, long j, j<String> jVar) {
        super(i7, str, 0, str2, j);
        this.f28877C = jVar;
        a((v.a) this);
    }

    private void b(v<String> vVar) {
        j<String> jVar = this.f28877C;
        if (jVar != null) {
            try {
                jVar.b(this, vVar, vVar.f29004c.f28852a);
            } catch (Exception e2) {
                p0.b(h.f28870B, "parseNetworkResponse error: ", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.t
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void a(String str) {
    }

    @Override // com.mbridge.msdk.tracker.network.t
    public v<String> a(q qVar) {
        try {
            v<String> vVarA = v.a(new String(qVar.f28930b, StandardCharsets.UTF_8), com.mbridge.msdk.tracker.network.toolbox.f.a(qVar));
            a(vVarA, qVar);
            return vVarA;
        } catch (Throwable th) {
            p0.b(h.f28870B, "parseNetworkResponse error: ", th);
            v<String> vVarA2 = v.a(new a0(th));
            b(vVarA2);
            return vVarA2;
        }
    }

    private void a(v<String> vVar, q qVar) {
        j<String> jVar = this.f28877C;
        if (jVar != null) {
            try {
                jVar.a(this, vVar, qVar);
            } catch (Exception e2) {
                p0.b(h.f28870B, "parseNetworkResponse error: ", e2);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.v.a
    public void a(b0 b0Var) {
        b(v.a(b0Var));
    }
}
