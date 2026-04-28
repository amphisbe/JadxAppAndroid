package Xa;

import Da.C0389l;
import Ja.AbstractC0495b;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3816k;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.AbstractC4081s;
import na.C4070h;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends C4070h implements b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C0389l f8495E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Fa.f f8496F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Fa.g f8497G;
    public final Fa.h H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Ba.h f8498I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC3811f containingDeclaration, InterfaceC3816k interfaceC3816k, InterfaceC3861h annotations, boolean z3, EnumC3808c kind, C0389l proto, Fa.f nameResolver, Fa.g typeTable, Fa.h versionRequirementTable, Ba.h hVar, InterfaceC3803S interfaceC3803S) {
        super(containingDeclaration, interfaceC3816k, annotations, z3, kind, interfaceC3803S == null ? InterfaceC3803S.f33984a : interfaceC3803S);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f8495E = proto;
        this.f8496F = nameResolver;
        this.f8497G = typeTable;
        this.H = versionRequirementTable;
        this.f8498I = hVar;
    }

    @Override // na.C4070h, na.AbstractC4081s
    public final /* bridge */ /* synthetic */ AbstractC4081s H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        return W0(interfaceC3817l, interfaceC3827v, enumC3808c, interfaceC3861h, interfaceC3803S);
    }

    @Override // na.C4070h
    /* JADX INFO: renamed from: Q0 */
    public final /* bridge */ /* synthetic */ C4070h H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        return W0(interfaceC3817l, interfaceC3827v, enumC3808c, interfaceC3861h, interfaceC3803S);
    }

    @Override // Xa.n
    public final AbstractC0495b T() {
        return this.f8495E;
    }

    public final c W0(InterfaceC3817l newOwner, InterfaceC3827v interfaceC3827v, EnumC3808c kind, InterfaceC3861h annotations, InterfaceC3803S source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        c cVar = new c((InterfaceC3811f) newOwner, (InterfaceC3816k) interfaceC3827v, annotations, this.f35111D, kind, this.f8495E, this.f8496F, this.f8497G, this.H, this.f8498I, source);
        cVar.f35172v = this.f35172v;
        return cVar;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3831z
    public final boolean isExternal() {
        return false;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public final boolean isInline() {
        return false;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public final boolean isSuspend() {
        return false;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public final boolean s() {
        return false;
    }

    @Override // Xa.n
    public final Fa.g u() {
        return this.f8497G;
    }

    @Override // Xa.n
    public final Fa.f x() {
        return this.f8496F;
    }

    @Override // Xa.n
    public final m y() {
        return this.f8498I;
    }
}
