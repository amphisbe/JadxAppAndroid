package Va;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends C1.E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ia.c f8051e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Ia.c fqName, Fa.f nameResolver, Fa.g typeTable, Xa.m mVar) {
        super(nameResolver, typeTable, mVar);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        this.f8051e = fqName;
    }

    @Override // C1.E
    public final Ia.c c() {
        return this.f8051e;
    }
}
