package Ba;

import Da.C;
import Ja.C0506m;
import ka.C3804T;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import pa.C4226b;
import qa.AbstractC4285c;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Xa.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qa.b f609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qa.b f610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4226b f611d;

    public h(C4226b kotlinClass, C packageProto, Ha.g nameResolver, Xa.l abiStability) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        Qa.b className = new Qa.b(Qa.b.e(AbstractC4285c.a(kotlinClass.f36091a)));
        Intrinsics.checkNotNullExpressionValue(className, "byClassId(...)");
        Ca.b bVar = kotlinClass.f36092b;
        Qa.b bVarC = null;
        String str = ((Ca.a) bVar.f1041d) == Ca.a.f1036i ? (String) bVar.f1039b : null;
        if (str != null && str.length() > 0) {
            bVarC = Qa.b.c(str);
        }
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(packageProto, "packageProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(abiStability, "abiStability");
        this.f609b = className;
        this.f610c = bVarC;
        this.f611d = kotlinClass;
        C0506m packageModuleName = Ga.k.f3400m;
        Intrinsics.checkNotNullExpressionValue(packageModuleName, "packageModuleName");
        Integer num = (Integer) M4.l.o(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    @Override // ka.InterfaceC3803S
    public final void a() {
        C3804T NO_SOURCE_FILE = C3804T.f33985b;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE_FILE, "NO_SOURCE_FILE");
    }

    public final Ia.b b() {
        Ia.c cVar;
        Qa.b bVar = this.f609b;
        String str = bVar.f6756a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            cVar = Ia.c.f4105c;
            if (cVar == null) {
                Qa.b.a(9);
                throw null;
            }
        } else {
            cVar = new Ia.c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        Intrinsics.checkNotNullExpressionValue(cVar, "getPackageFqName(...)");
        String strD = bVar.d();
        Intrinsics.checkNotNullExpressionValue(strD, "getInternalName(...)");
        Ia.f fVarE = Ia.f.e(u.k0('/', strD, strD));
        Intrinsics.checkNotNullExpressionValue(fVarE, "identifier(...)");
        return new Ia.b(cVar, fVarE);
    }

    public final String toString() {
        return h.class.getSimpleName() + ": " + this.f609b;
    }
}
