package Za;

import java.util.Collection;
import java.util.List;
import ka.C3804T;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0669h implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0671j f8994b;

    public /* synthetic */ C0669h(AbstractC0671j abstractC0671j, int i7) {
        this.f8993a = i7;
        this.f8994b = abstractC0671j;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        Collection collectionE;
        switch (this.f8993a) {
            case 0:
                C0670i supertypes = (C0670i) obj;
                AbstractC0671j currentTypeConstructor = this.f8994b;
                Intrinsics.checkNotNullParameter(currentTypeConstructor, "this$0");
                Intrinsics.checkNotNullParameter(supertypes, "supertypes");
                C3804T c3804tI = currentTypeConstructor.i();
                List superTypes = supertypes.f8995a;
                C0669h neighbors = new C0669h(currentTypeConstructor, 1);
                C0669h reportLoop = new C0669h(currentTypeConstructor, 2);
                c3804tI.getClass();
                Intrinsics.checkNotNullParameter(currentTypeConstructor, "currentTypeConstructor");
                Intrinsics.checkNotNullParameter(superTypes, "superTypes");
                Intrinsics.checkNotNullParameter(neighbors, "neighbors");
                Intrinsics.checkNotNullParameter(reportLoop, "reportLoop");
                if (superTypes.isEmpty()) {
                    AbstractC0685y abstractC0685yG = currentTypeConstructor.g();
                    List listX = abstractC0685yG != null ? Yb.l.X(abstractC0685yG) : null;
                    if (listX == null) {
                        listX = K9.w.f4882a;
                    }
                    superTypes = listX;
                }
                List listC1 = superTypes instanceof List ? (List) superTypes : null;
                if (listC1 == null) {
                    listC1 = K9.t.c1(superTypes);
                }
                List listL = currentTypeConstructor.l(listC1);
                Intrinsics.checkNotNullParameter(listL, "<set-?>");
                supertypes.f8996b = listL;
                return J9.A.f4453a;
            case 1:
                P it = (P) obj;
                AbstractC0671j this$0 = this.f8994b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.getClass();
                AbstractC0671j abstractC0671j = it instanceof AbstractC0671j ? (AbstractC0671j) it : null;
                if (abstractC0671j != null) {
                    collectionE = K9.t.Q0(abstractC0671j.h(false), ((C0670i) abstractC0671j.f8998b.invoke()).f8995a);
                } else {
                    collectionE = it.e();
                    Intrinsics.checkNotNullExpressionValue(collectionE, "getSupertypes(...)");
                }
                return collectionE;
            default:
                AbstractC0685y it2 = (AbstractC0685y) obj;
                AbstractC0671j this$02 = this.f8994b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                this$02.m(it2);
                return J9.A.f4453a;
        }
    }
}
