package ja;

import ba.z;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ja.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3717e implements jb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3717e f33461a = new C3717e();

    public static InterfaceC3811f a(InterfaceC3811f readOnly) {
        Intrinsics.checkNotNullParameter(readOnly, "readOnly");
        Ia.e eVarG = La.e.g(readOnly);
        String str = C3716d.f33449a;
        Ia.c cVar = (Ia.c) C3716d.k.get(eVarG);
        if (cVar != null) {
            InterfaceC3811f interfaceC3811fI = Pa.e.e(readOnly).i(cVar);
            Intrinsics.checkNotNullExpressionValue(interfaceC3811fI, "getBuiltInClassByFqName(...)");
            return interfaceC3811fI;
        }
        throw new IllegalArgumentException("Given class " + readOnly + " is not a read-only collection");
    }

    public static InterfaceC3811f b(Ia.c fqName, ha.i builtIns) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        String str = C3716d.f33449a;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Ia.b bVar = (Ia.b) C3716d.f33456h.get(fqName.i());
        if (bVar != null) {
            return builtIns.i(bVar.a());
        }
        return null;
    }

    @Override // jb.b
    public Iterable k(Object obj) {
        z[] zVarArr = C3728p.f33490h;
        return ((InterfaceC3809d) obj).a().e();
    }
}
