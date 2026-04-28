package Ub;

import K9.w;
import Pb.AbstractC0609q;
import Pb.D;
import Pb.F;
import Pb.InterfaceC0610s;
import Pb.X;
import Pb.r;
import dc.C3340k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    static {
        C3340k c3340k = C3340k.f31224d;
        C4350b.r("\"\\");
        C4350b.r("\t ,=");
    }

    public static final boolean a(X x3) {
        Intrinsics.checkNotNullParameter(x3, "<this>");
        if (Intrinsics.areEqual(x3.f6528a.f6505b, "HEAD")) {
            return false;
        }
        int i7 = x3.f6531d;
        return (((i7 >= 100 && i7 < 200) || i7 == 204 || i7 == 304) && Qb.c.j(x3) == -1 && !"chunked".equalsIgnoreCase(X.f(x3, "Transfer-Encoding"))) ? false : true;
    }

    public static final void b(InterfaceC0610s interfaceC0610s, F url, D headers) {
        List listUnmodifiableList;
        Intrinsics.checkNotNullParameter(interfaceC0610s, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (interfaceC0610s == InterfaceC0610s.f6640b) {
            return;
        }
        Pattern pattern = r.j;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        List listK = headers.k("Set-Cookie");
        int size = listK.size();
        ArrayList arrayList = null;
        for (int i7 = 0; i7 < size; i7++) {
            r rVarC = AbstractC0609q.c((String) listK.get(i7), url);
            if (rVarC != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(rVarC);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            listUnmodifiableList = w.f4882a;
        }
        if (listUnmodifiableList.isEmpty()) {
            return;
        }
        interfaceC0610s.a(url, listUnmodifiableList);
    }
}
