package ua;

import K9.F;
import K9.x;
import Sa.o;
import Xa.t;
import Yb.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import k6.AbstractC3777b;
import kotlin.jvm.internal.Intrinsics;
import pa.C4226b;
import qa.s;
import wa.C4568a;
import xa.C4614d;
import xa.C4626p;
import za.InterfaceC4748a;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f37891b;

    public /* synthetic */ j(Object obj, int i7) {
        this.f37890a = i7;
        this.f37891b = obj;
    }

    @Override // W9.a
    public final Object invoke() {
        Na.b bVarA;
        Object obj = this.f37891b;
        switch (this.f37890a) {
            case 0:
                k this$0 = (k) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                InterfaceC4748a interfaceC4748a = this$0.f37874d;
                if (interfaceC4748a instanceof qa.g) {
                    Object obj2 = e.f37880a;
                    bVarA = e.a(((qa.g) interfaceC4748a).a());
                } else if (interfaceC4748a instanceof s) {
                    Object obj3 = e.f37880a;
                    bVarA = e.a(l.X(interfaceC4748a));
                } else {
                    bVarA = null;
                }
                Map mapB = bVarA != null ? F.B(new J9.j(c.f37876b, bVarA)) : null;
                if (mapB != null) {
                    return mapB;
                }
                F.x();
                return x.f4883a;
            default:
                C4614d this$02 = (C4614d) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Collection collectionValues = ((Map) U8.b.v(this$02.f38795c.f38851i, C4626p.f38848m[0])).values();
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    t tVarA = ((C4568a) this$02.f38794b.f190b).f38603d.a(this$02.f38795c, (C4226b) it.next());
                    if (tVarA != null) {
                        arrayList.add(tVarA);
                    }
                }
                return (o[]) AbstractC3777b.s(arrayList).toArray(new o[0]);
        }
    }
}
