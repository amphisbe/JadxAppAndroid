package na;

import ka.C3802Q;
import ka.InterfaceC3787B;
import ka.InterfaceC3792G;
import ka.InterfaceC3803S;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;

/* JADX INFO: renamed from: na.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4046B extends AbstractC4075m implements InterfaceC3792G {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ia.c f35045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35046f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4046B(InterfaceC3787B module, Ia.c fqName) {
        super(module, C3860g.f34179a, fqName.g(), InterfaceC3803S.f33984a);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f35045e = fqName;
        this.f35046f = "package " + fqName + " of " + module;
    }

    @Override // na.AbstractC4075m, ka.InterfaceC3817l
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3787B d() {
        InterfaceC3817l interfaceC3817lD = super.d();
        Intrinsics.checkNotNull(interfaceC3817lD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC3787B) interfaceC3817lD;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n visitor, Object obj) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Ka.i iVar = (Ka.i) ((A4.i) visitor).f153b;
        iVar.getClass();
        iVar.T(this.f35045e, "package-fragment", builder);
        if (iVar.f4917d.n()) {
            builder.append(" in ");
            iVar.P(d(), builder, false);
        }
        return J9.A.f4453a;
    }

    @Override // na.AbstractC4075m, ka.InterfaceC3818m
    public InterfaceC3803S getSource() {
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // na.AbstractC4074l
    public String toString() {
        return this.f35046f;
    }
}
