package na;

import ka.InterfaceC3797L;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.C3860g;

/* JADX INFO: renamed from: na.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4084v extends AbstractC4074l implements InterfaceC3797L {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ba.z[] f35182h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4084v.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C4084v.class), "empty", "getEmpty()Z"))};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f35183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ia.c f35184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ya.i f35185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ya.i f35186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Sa.k f35187g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4084v(z module, Ia.c fqName, Ya.l storageManager) {
        super(C3860g.f34179a, fqName.g());
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.f35183c = module;
        this.f35184d = fqName;
        C4083u c4083u = new C4083u(this, 0);
        storageManager.getClass();
        this.f35185e = new Ya.i(storageManager, c4083u);
        this.f35186f = new Ya.i(storageManager, new C4083u(this, 1));
        this.f35187g = new Sa.k(storageManager, new C4083u(this, 2));
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Ka.i iVar = (Ka.i) ((A4.i) visitor).f153b;
        iVar.getClass();
        iVar.T(this.f35184d, "package", builder);
        if (iVar.f4917d.n()) {
            builder.append(" in context of ");
            iVar.P(this.f35183c, builder, false);
        }
        return J9.A.f4453a;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        Ia.c cVar = this.f35184d;
        if (cVar.d()) {
            return null;
        }
        Ia.c cVarE = cVar.e();
        Intrinsics.checkNotNullExpressionValue(cVarE, "parent(...)");
        return this.f35183c.d0(cVarE);
    }

    public final boolean equals(Object obj) {
        InterfaceC3797L interfaceC3797L = obj instanceof InterfaceC3797L ? (InterfaceC3797L) obj : null;
        if (interfaceC3797L == null) {
            return false;
        }
        C4084v c4084v = (C4084v) interfaceC3797L;
        return Intrinsics.areEqual(this.f35184d, c4084v.f35184d) && Intrinsics.areEqual(this.f35183c, c4084v.f35183c);
    }

    public final int hashCode() {
        return this.f35184d.hashCode() + (this.f35183c.hashCode() * 31);
    }
}
