package Xa;

import Da.C0378a;
import Da.C0384g;
import Da.C0401y;
import Da.G;
import Da.Q;
import Da.T;
import Da.f0;
import Va.D;
import Za.B;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.C3862i;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f8535b;

    public /* synthetic */ o(r rVar, int i7) {
        this.f8534a = i7;
        this.f8535b = rVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        List listZ;
        List listZ2;
        Q qA;
        Q qA2;
        Ia.f it = (Ia.f) obj;
        switch (this.f8534a) {
            case 0:
                r this$0 = this.f8535b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                LinkedHashMap linkedHashMap = this$0.f8543a;
                C0378a PARSER = C0401y.f2008v;
                Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                s sVar = this$0.f8551i;
                Collection<C0401y> collection = (bArr == null || (listZ = lb.k.Z(lb.k.S(new q(0, PARSER, new ByteArrayInputStream(bArr), sVar)))) == null) ? K9.w.f4882a : listZ;
                ArrayList arrayList = new ArrayList(collection.size());
                for (C0401y c0401y : collection) {
                    Va.t tVar = (Va.t) sVar.f8553b.f1496i;
                    Intrinsics.checkNotNull(c0401y);
                    v vVarE = tVar.e(c0401y);
                    if (!sVar.r(vVarE)) {
                        vVarE = null;
                    }
                    if (vVarE != null) {
                        arrayList.add(vVarE);
                    }
                }
                sVar.j(it, arrayList);
                return jb.m.e(arrayList);
            case 1:
                r this$02 = this.f8535b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                LinkedHashMap linkedHashMap2 = this$02.f8544b;
                C0378a PARSER2 = G.f1594v;
                Intrinsics.checkNotNullExpressionValue(PARSER2, "PARSER");
                byte[] bArr2 = (byte[]) linkedHashMap2.get(it);
                s sVar2 = this$02.f8551i;
                Collection<G> collection2 = (bArr2 == null || (listZ2 = lb.k.Z(lb.k.S(new q(0, PARSER2, new ByteArrayInputStream(bArr2), sVar2)))) == null) ? K9.w.f4882a : listZ2;
                ArrayList arrayList2 = new ArrayList(collection2.size());
                for (G g10 : collection2) {
                    Va.t tVar2 = (Va.t) sVar2.f8553b.f1496i;
                    Intrinsics.checkNotNull(g10);
                    arrayList2.add(tVar2.f(g10));
                }
                sVar2.k(it, arrayList2);
                return jb.m.e(arrayList2);
            default:
                r this$03 = this.f8535b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                byte[] bArr3 = (byte[]) this$03.f8545c.get(it);
                w wVar = null;
                if (bArr3 != null) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr3);
                    s sVar3 = this$03.f8551i;
                    T proto = (T) T.f1701p.b(byteArrayInputStream, ((Va.j) sVar3.f8553b.f1488a).f8008p);
                    if (proto != null) {
                        Va.t tVar3 = (Va.t) sVar3.f8553b.f1496i;
                        tVar3.getClass();
                        Intrinsics.checkNotNullParameter(proto, "proto");
                        List list = proto.k;
                        Intrinsics.checkNotNullExpressionValue(list, "getAnnotationList(...)");
                        List list2 = list;
                        ArrayList annotations = new ArrayList(K9.q.k0(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (true) {
                            boolean zHasNext = it2.hasNext();
                            D6.e eVar = tVar3.f8044a;
                            if (zHasNext) {
                                C0384g c0384g = (C0384g) it2.next();
                                Intrinsics.checkNotNull(c0384g);
                                annotations.add(tVar3.f8045b.f(c0384g, (Fa.f) eVar.f1489b));
                            } else {
                                Intrinsics.checkNotNullParameter(annotations, "annotations");
                                wVar = new w(((Va.j) eVar.f1488a).f7995a, (InterfaceC3817l) eVar.f1490c, annotations.isEmpty() ? C3860g.f34179a : new C3862i(annotations, 0), com.bumptech.glide.e.q((Fa.f) eVar.f1489b, proto.f1705e), com.facebook.appevents.g.m((f0) Fa.e.f3053d.c(proto.f1704d)), proto, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, (Fa.h) eVar.f1492e, (Ba.h) eVar.f1494g);
                                List list3 = proto.f1706f;
                                Intrinsics.checkNotNullExpressionValue(list3, "getTypeParameterList(...)");
                                D d9 = (D) eVar.a(wVar, list3, (Fa.f) eVar.f1489b, (Fa.g) eVar.f1491d, (Fa.h) eVar.f1492e, (Fa.a) eVar.f1493f).f1495h;
                                List listB = d9.b();
                                Intrinsics.checkNotNullParameter(proto, "<this>");
                                Fa.g typeTable = (Fa.g) eVar.f1491d;
                                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                                int i7 = proto.f1703c;
                                if ((i7 & 4) == 4) {
                                    qA = proto.f1707g;
                                    Intrinsics.checkNotNullExpressionValue(qA, "getUnderlyingType(...)");
                                } else {
                                    if ((i7 & 8) != 8) {
                                        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                                    }
                                    qA = typeTable.a(proto.f1708h);
                                }
                                B bD = d9.d(qA, false);
                                Intrinsics.checkNotNullParameter(proto, "<this>");
                                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                                int i9 = proto.f1703c;
                                if ((i9 & 16) == 16) {
                                    qA2 = proto.f1709i;
                                    Intrinsics.checkNotNullExpressionValue(qA2, "getExpandedType(...)");
                                } else {
                                    if ((i9 & 32) != 32) {
                                        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                                    }
                                    qA2 = typeTable.a(proto.j);
                                }
                                wVar.I0(listB, bD, d9.d(qA2, false));
                            }
                        }
                    }
                }
                return wVar;
        }
    }
}
