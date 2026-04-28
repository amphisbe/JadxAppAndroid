package ea;

import ja.C3726n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3787B;
import kotlin.jvm.internal.Intrinsics;
import pa.C4226b;
import pa.C4227c;
import qa.AbstractC4285c;

/* JADX INFO: loaded from: classes4.dex */
public final class Q implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f31499b;

    public /* synthetic */ Q(T t10, int i7) {
        this.f31498a = i7;
        this.f31499b = t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // W9.a
    public final Object invoke() throws Ja.q {
        ?? X9;
        String[] strArr;
        switch (this.f31498a) {
            case 0:
                T this$0 = this.f31499b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                ba.z zVar = T.f31503h[0];
                C4226b fileClass = (C4226b) this$0.f31504c.invoke();
                if (fileClass == null) {
                    return Sa.n.f7370b;
                }
                ba.z zVar2 = D.f31480b[0];
                Object objInvoke = this$0.f31481a.invoke();
                Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
                a2.f fVar = ((pa.f) objInvoke).f36099b;
                Intrinsics.checkNotNullParameter(fileClass, "fileClass");
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fVar.f9078d;
                Class cls = fileClass.f36091a;
                Ia.b bVarA = AbstractC4285c.a(cls);
                Object obj = concurrentHashMap.get(bVarA);
                if (obj == null) {
                    Ia.b bVarA2 = AbstractC4285c.a(cls);
                    Ca.b bVar = fileClass.f36092b;
                    Ca.a aVar = Ca.a.f1035h;
                    Ba.f fVar2 = (Ba.f) fVar.f9076b;
                    Ca.a aVar2 = (Ca.a) bVar.f1041d;
                    if (aVar2 == aVar) {
                        String[] strArr2 = aVar2 == aVar ? (String[]) bVar.f1043f : null;
                        List listI = strArr2 != null ? Yb.d.I(strArr2) : null;
                        if (listI == null) {
                            listI = K9.w.f4882a;
                        }
                        X9 = new ArrayList();
                        Iterator it = listI.iterator();
                        while (it.hasNext()) {
                            Ia.c topLevelFqName = new Ia.c(Qa.b.c((String) it.next()).f6756a.replace('/', '.'));
                            Intrinsics.checkNotNullExpressionValue(topLevelFqName, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
                            Ia.c cVarE = topLevelFqName.e();
                            C4226b c4226bN = com.facebook.appevents.g.n((C4227c) fVar.f9077c, new Ia.b(cVarE, com.mbridge.msdk.video.bt.component.e.c(cVarE, "parent(...)", topLevelFqName, "shortName(...)")), jb.m.j(fVar2.c().f7997c));
                            if (c4226bN != null) {
                                X9.add(c4226bN);
                            }
                        }
                    } else {
                        X9 = Yb.l.X(fileClass);
                    }
                    InterfaceC3787B interfaceC3787B = fVar2.c().f7996b;
                    Ia.c cVar = bVarA2.f4102a;
                    C3726n c3726n = new C3726n(interfaceC3787B, cVar, 1);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((Iterable) X9).iterator();
                    while (it2.hasNext()) {
                        Xa.t tVarA = fVar2.a(c3726n, (C4226b) it2.next());
                        if (tVarA != null) {
                            arrayList.add(tVarA);
                        }
                    }
                    Sa.o oVarL = Yb.l.L("package " + cVar + " (" + fileClass + ')', K9.t.c1(arrayList));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, oVarL);
                    obj = objPutIfAbsent == null ? oVarL : objPutIfAbsent;
                }
                Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
                return (Sa.o) obj;
            default:
                T this$02 = this.f31499b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.getClass();
                ba.z zVar3 = T.f31503h[0];
                C4226b c4226b = (C4226b) this$02.f31504c.invoke();
                if (c4226b == null) {
                    return null;
                }
                Ca.b bVar2 = c4226b.f36092b;
                String[] strArr3 = (String[]) bVar2.f1043f;
                if (strArr3 == null || (strArr = (String[]) bVar2.f1045h) == null) {
                    return null;
                }
                J9.j jVarH = Ha.h.h(strArr3, strArr);
                return new J9.o((Ha.g) jVarH.f4471a, (Da.C) jVarH.f4472b, (Ha.f) bVar2.f1042e);
        }
    }
}
