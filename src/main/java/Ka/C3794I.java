package ka;

import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: ka.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3794I implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.c f33977b;

    public /* synthetic */ C3794I(Ia.c cVar, int i7) {
        this.f33976a = i7;
        this.f33977b = cVar;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f33976a) {
            case 0:
                Ia.c it = (Ia.c) obj;
                Ia.c fqName = this.f33977b;
                Intrinsics.checkNotNullParameter(fqName, "$fqName");
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!it.d() && Intrinsics.areEqual(it.e(), fqName));
            default:
                InterfaceC3861h it2 = (InterfaceC3861h) obj;
                Ia.c fqName2 = this.f33977b;
                Intrinsics.checkNotNullParameter(fqName2, "$fqName");
                Intrinsics.checkNotNullParameter(it2, "it");
                return it2.d(fqName2);
        }
    }
}
