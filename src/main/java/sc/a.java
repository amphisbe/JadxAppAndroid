package sc;

import J9.n;
import Pb.D;
import Pb.G;
import Pb.H;
import Pb.O;
import Pb.Q;
import Pb.W;
import Pb.X;
import Ub.g;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import dc.C3340k;
import dc.J;
import i4.C3677h;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import lc.b;
import lc.c;
import lc.d;
import lc.e;
import lc.f;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f37357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f37358b;

    public a(f cacheStrategy) {
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        this.f37357a = cacheStrategy;
        this.f37358b = C8.a.l(new C3677h(11));
    }

    public final boolean a(e... eVarArr) {
        e eVar = this.f37357a.f34289c;
        for (e eVar2 : eVarArr) {
            if (eVar2 == eVar) {
                return true;
            }
        }
        return false;
    }

    public final X b(Q request, long j) {
        X xA;
        Rb.f fVarH;
        Object value = this.f37358b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String str = this.f37357a.f34287a;
        d dVar = ((lc.a) value).f34266a;
        dVar.getClass();
        if (str == null) {
            str = request.f6504a.f6421i;
        }
        C3340k c3340k = C3340k.f31224d;
        try {
            fVarH = dVar.f34281b.h(C4350b.r(str).c(SameMD5.TAG).e());
        } catch (IOException unused) {
        }
        if (fVarH == null) {
            xA = null;
        } else {
            try {
                c cVar = new c((J) fVarH.f7099c.get(0));
                D d9 = cVar.f34277g;
                String strB = d9.b(CommonGatewayClient.HEADER_CONTENT_TYPE);
                String strB2 = d9.b("Content-Length");
                W w9 = new W();
                Intrinsics.checkNotNullParameter(request, "request");
                w9.f6517a = request;
                O protocol = cVar.f34274d;
                Intrinsics.checkNotNullParameter(protocol, "protocol");
                w9.f6518b = protocol;
                w9.f6519c = cVar.f34275e;
                String message = cVar.f34276f;
                Intrinsics.checkNotNullParameter(message, "message");
                w9.f6520d = message;
                w9.c(d9);
                w9.f6523g = new b(fVarH, strB, strB2);
                w9.f6521e = cVar.f34278h;
                w9.k = cVar.f34279i;
                w9.f6526l = cVar.j;
                xA = w9.a();
            } catch (IOException unused2) {
                Qb.c.c(fVarH);
                xA = null;
            }
        }
        if (xA == null) {
            return null;
        }
        if (j == Long.MAX_VALUE || System.currentTimeMillis() - xA.f6537l <= j) {
            return xA;
        }
        return null;
    }

    @Override // Pb.H
    public final X intercept(G chain) throws B0.a {
        X xB;
        Intrinsics.checkNotNullParameter(chain, "chain");
        e eVar = e.f34283b;
        boolean zA = a(eVar, e.f34284c);
        Q q10 = ((g) chain).f7891e;
        f fVar = this.f37357a;
        if (zA) {
            xB = b(q10, fVar.f34288b);
            if (xB == null) {
                if (a(eVar)) {
                    throw new B0.a("Cache read failed");
                }
                xB = null;
            }
        } else {
            xB = null;
        }
        if (xB != null) {
            return xB;
        }
        try {
            X xB2 = ((g) chain).b(q10);
            if (a(e.f34282a)) {
                return xB2;
            }
            Object value = this.f37358b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            X xA = ((lc.a) value).a(xB2, fVar.f34287a);
            Intrinsics.checkNotNull(xA);
            return xA;
        } catch (Throwable th) {
            X xB3 = a(e.f34285d) ? b(q10, fVar.f34288b) : null;
            if (xB3 != null) {
                return xB3;
            }
            throw th;
        }
    }
}
