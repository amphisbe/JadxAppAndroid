package Ka;

import K9.H;
import java.util.ArrayList;
import java.util.List;
import ka.InterfaceC3792G;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4046B;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f4889b = new b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f4890c = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f4891d = new b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4892a;

    public /* synthetic */ b(int i7) {
        this.f4892a = i7;
    }

    public static String b(InterfaceC3814i interfaceC3814i) {
        String strK;
        Ia.f name = interfaceC3814i.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String strJ = S3.b.J(name);
        if (interfaceC3814i instanceof W) {
            return strJ;
        }
        InterfaceC3817l interfaceC3817lD = interfaceC3814i.d();
        Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
        if (interfaceC3817lD instanceof InterfaceC3811f) {
            strK = b((InterfaceC3814i) interfaceC3817lD);
        } else if (interfaceC3817lD instanceof InterfaceC3792G) {
            Ia.e eVarI = ((AbstractC4046B) ((InterfaceC3792G) interfaceC3817lD)).f35045e.i();
            Intrinsics.checkNotNullExpressionValue(eVarI, "toUnsafe(...)");
            Intrinsics.checkNotNullParameter(eVarI, "<this>");
            List listE = eVarI.e();
            Intrinsics.checkNotNullExpressionValue(listE, "pathSegments(...)");
            strK = S3.b.K(listE);
        } else {
            strK = null;
        }
        if (strK == null || Intrinsics.areEqual(strK, "")) {
            return strJ;
        }
        return strK + '.' + strJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, ka.i, ka.l] */
    /* JADX WARN: Type inference failed for: r2v6, types: [ka.l] */
    /* JADX WARN: Type inference failed for: r2v7, types: [ka.l] */
    @Override // Ka.c
    public final String a(InterfaceC3814i classifier, i renderer) {
        switch (this.f4892a) {
            case 0:
                Intrinsics.checkNotNullParameter(classifier, "classifier");
                Intrinsics.checkNotNullParameter(renderer, "renderer");
                if (classifier instanceof W) {
                    Ia.f name = ((W) classifier).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    return renderer.O(name, false);
                }
                Ia.e eVarG = La.e.g(classifier);
                Intrinsics.checkNotNullExpressionValue(eVarG, "getFqName(...)");
                return renderer.G(eVarG);
            case 1:
                Intrinsics.checkNotNullParameter(classifier, "classifier");
                Intrinsics.checkNotNullParameter(renderer, "renderer");
                if (classifier instanceof W) {
                    Ia.f name2 = ((W) classifier).getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    return renderer.O(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(classifier.getName());
                    classifier = classifier.d();
                } while (classifier instanceof InterfaceC3811f);
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                return S3.b.K(new H(arrayList));
            default:
                Intrinsics.checkNotNullParameter(classifier, "classifier");
                Intrinsics.checkNotNullParameter(renderer, "renderer");
                return b(classifier);
        }
    }
}
