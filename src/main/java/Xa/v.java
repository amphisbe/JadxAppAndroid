package Xa;

import Da.C0401y;
import Ja.AbstractC0495b;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.AbstractC4081s;
import na.C4054J;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends C4054J implements b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0401y f8565D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Fa.f f8566E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Fa.g f8567F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Fa.h f8568G;
    public final Ba.h H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(InterfaceC3817l containingDeclaration, C4054J c4054j, InterfaceC3861h annotations, Ia.f name, EnumC3808c kind, C0401y proto, Fa.f nameResolver, Fa.g typeTable, Fa.h versionRequirementTable, Ba.h hVar, InterfaceC3803S interfaceC3803S) {
        super(containingDeclaration, c4054j, annotations, name, kind, interfaceC3803S == null ? InterfaceC3803S.f33984a : interfaceC3803S);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f8565D = proto;
        this.f8566E = nameResolver;
        this.f8567F = typeTable;
        this.f8568G = versionRequirementTable;
        this.H = hVar;
    }

    @Override // na.C4054J, na.AbstractC4081s
    public final AbstractC4081s H0(Ia.f fVar, EnumC3808c kind, InterfaceC3817l newOwner, InterfaceC3827v interfaceC3827v, InterfaceC3803S source, InterfaceC3861h annotations) {
        Ia.f fVar2;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        C4054J c4054j = (C4054J) interfaceC3827v;
        if (fVar == null) {
            Ia.f name = getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        v vVar = new v(newOwner, c4054j, annotations, fVar2, kind, this.f8565D, this.f8566E, this.f8567F, this.f8568G, this.H, source);
        vVar.f35172v = this.f35172v;
        return vVar;
    }

    @Override // Xa.n
    public final AbstractC0495b T() {
        return this.f8565D;
    }

    @Override // Xa.n
    public final Fa.g u() {
        return this.f8567F;
    }

    @Override // Xa.n
    public final Fa.f x() {
        return this.f8566E;
    }

    @Override // Xa.n
    public final m y() {
        return this.H;
    }
}
