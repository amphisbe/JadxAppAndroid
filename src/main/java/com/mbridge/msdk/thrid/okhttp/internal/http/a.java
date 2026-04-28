package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.kuaishou.weapon.p0.l;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.k f28304a;

    public a(com.mbridge.msdk.thrid.okhttp.k kVar) {
        this.f28304a = kVar;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.r
    public y a(r.a aVar) throws IOException {
        w wVarD = aVar.d();
        w.a aVarF = wVarD.f();
        x xVarA = wVarD.a();
        if (xVarA != null) {
            xVarA.b();
            long jA = xVarA.a();
            if (jA != -1) {
                aVarF.b("Content-Length", Long.toString(jA));
                aVarF.a("Transfer-Encoding");
            } else {
                aVarF.b("Transfer-Encoding", "chunked");
                aVarF.a("Content-Length");
            }
        }
        boolean z3 = false;
        if (wVarD.a("Host") == null) {
            aVarF.b("Host", com.mbridge.msdk.thrid.okhttp.internal.c.a(wVarD.g(), false));
        }
        if (wVarD.a("Connection") == null) {
            aVarF.b("Connection", "Keep-Alive");
        }
        if (wVarD.a("Accept-Encoding") == null && wVarD.a(Command.HTTP_HEADER_RANGE) == null) {
            aVarF.b("Accept-Encoding", l.f21411a);
            z3 = true;
        }
        List<com.mbridge.msdk.thrid.okhttp.j> listA = this.f28304a.a(wVarD.g());
        if (!listA.isEmpty()) {
            aVarF.b("Cookie", a(listA));
        }
        if (wVarD.a(Command.HTTP_HEADER_USER_AGENT) == null) {
            aVarF.b(Command.HTTP_HEADER_USER_AGENT, com.mbridge.msdk.thrid.okhttp.internal.d.a());
        }
        y yVarA = aVar.a(aVarF.a());
        e.a(this.f28304a, wVarD.g(), yVarA.m());
        y.a aVarA = yVarA.o().a(wVarD);
        if (z3 && l.f21411a.equalsIgnoreCase(yVarA.b("Content-Encoding")) && e.b(yVarA)) {
            com.mbridge.msdk.thrid.okio.j jVar = new com.mbridge.msdk.thrid.okio.j(yVarA.d().k());
            aVarA.a(yVarA.m().a().b("Content-Encoding").b("Content-Length").a());
            aVarA.a(new h(yVarA.b(CommonGatewayClient.HEADER_CONTENT_TYPE), -1L, com.mbridge.msdk.thrid.okio.l.a(jVar)));
        }
        return aVarA.a();
    }

    private String a(List<com.mbridge.msdk.thrid.okhttp.j> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (i7 > 0) {
                sb2.append("; ");
            }
            com.mbridge.msdk.thrid.okhttp.j jVar = list.get(i7);
            sb2.append(jVar.a());
            sb2.append('=');
            sb2.append(jVar.b());
        }
        return sb2.toString();
    }
}
