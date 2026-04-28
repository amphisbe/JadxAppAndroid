package Xa;

import Da.G;
import Ja.AbstractC0495b;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.C4051G;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends C4051G implements b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final G f8560A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Fa.f f8561B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Fa.g f8562C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Fa.h f8563D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Ba.h f8564E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(InterfaceC3817l containingDeclaration, InterfaceC3800O interfaceC3800O, InterfaceC3861h annotations, EnumC3786A modality, C3821p visibility, boolean z3, Ia.f name, EnumC3808c kind, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, G proto, Fa.f nameResolver, Fa.g typeTable, Fa.h versionRequirementTable, Ba.h hVar) {
        super(containingDeclaration, interfaceC3800O, annotations, modality, visibility, z3, name, kind, InterfaceC3803S.f33984a, z7, z10, z13, z11, z12);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f8560A = proto;
        this.f8561B = nameResolver;
        this.f8562C = typeTable;
        this.f8563D = versionRequirementTable;
        this.f8564E = hVar;
    }

    @Override // na.C4051G
    public final C4051G H0(InterfaceC3817l newOwner, EnumC3786A newModality, C3821p newVisibility, InterfaceC3800O interfaceC3800O, EnumC3808c kind, Ia.f newName) {
        C3802Q source = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newModality, "newModality");
        Intrinsics.checkNotNullParameter(newVisibility, "newVisibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(source, "source");
        return new u(newOwner, interfaceC3800O, getAnnotations(), newModality, newVisibility, this.f35057f, newName, kind, this.f35063n, this.f35064o, isExternal(), this.f35067r, this.f35065p, this.f8560A, this.f8561B, this.f8562C, this.f8563D, this.f8564E);
    }

    @Override // Xa.n
    public final AbstractC0495b T() {
        return this.f8560A;
    }

    @Override // na.C4051G, ka.InterfaceC3831z
    public final boolean isExternal() {
        return AbstractC4549a.r(Fa.e.f3041E, this.f8560A.f1597d, "get(...)");
    }

    @Override // Xa.n
    public final Fa.g u() {
        return this.f8562C;
    }

    @Override // Xa.n
    public final Fa.f x() {
        return this.f8561B;
    }

    @Override // Xa.n
    public final m y() {
        return this.f8564E;
    }
}
