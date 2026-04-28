package na;

import a.AbstractC0687a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3792G;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: na.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4083u implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4084v f35181b;

    public /* synthetic */ C4083u(C4084v c4084v, int i7) {
        this.f35180a = i7;
        this.f35181b = c4084v;
    }

    @Override // W9.a
    public final Object invoke() {
        switch (this.f35180a) {
            case 0:
                C4084v this$0 = this.f35181b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                z zVar = this$0.f35183c;
                zVar.E0();
                return AbstractC0687a.t((C4073k) zVar.k.getValue(), this$0.f35184d);
            case 1:
                C4084v this$02 = this.f35181b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                z zVar2 = this$02.f35183c;
                zVar2.E0();
                return Boolean.valueOf(AbstractC0687a.q((C4073k) zVar2.k.getValue(), this$02.f35184d));
            default:
                C4084v this$03 = this.f35181b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Ya.i iVar = this$03.f35186f;
                ba.z[] zVarArr = C4084v.f35182h;
                if (((Boolean) U8.b.v(iVar, zVarArr[1])).booleanValue()) {
                    return Sa.n.f7370b;
                }
                List list = (List) U8.b.v(this$03.f35185e, zVarArr[0]);
                ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC3792G) it.next()).v());
                }
                z zVar3 = this$03.f35183c;
                Ia.c cVar = this$03.f35184d;
                return Yb.l.L("package view scope for " + cVar + " in " + zVar3.getName(), K9.t.R0(arrayList, new C4055K(zVar3, cVar)));
        }
    }
}
