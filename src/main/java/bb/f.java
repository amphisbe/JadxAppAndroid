package bb;

import K9.w;
import Za.AbstractC0685y;
import Za.Z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.C4051G;
import na.C4052H;
import na.C4053I;
import na.C4079q;
import na.C4082t;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements InterfaceC3800O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4051G f11859a;

    public f() {
        l lVar = l.f11908a;
        a aVar = l.f11910c;
        EnumC3786A enumC3786A = EnumC3786A.f33964d;
        C3821p c3821p = AbstractC3822q.f34021e;
        b[] bVarArr = b.f11853a;
        C4051G c4051gG0 = C4051G.G0(aVar, enumC3786A, c3821p, true, Ia.f.g("<Error property>"), EnumC3808c.f33990a, InterfaceC3803S.f33984a);
        i iVar = l.f11912e;
        w wVar = w.f4882a;
        c4051gG0.M0(iVar, wVar, null, null, wVar);
        this.f11859a = c4051gG0;
    }

    @Override // ka.Z
    public final boolean B() {
        return this.f11859a.f35057f;
    }

    @Override // ka.InterfaceC3807b
    public final C4082t C() {
        return this.f11859a.f35070u;
    }

    @Override // ka.InterfaceC3800O
    public final C4079q E() {
        return this.f11859a.f35075z;
    }

    @Override // ka.InterfaceC3809d
    public final InterfaceC3809d G(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        C4051G c4051gG = this.f11859a.G(interfaceC3811f, enumC3786A, c3821p);
        Intrinsics.checkNotNullExpressionValue(c4051gG, "copy(...)");
        return c4051gG;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        C4051G c4051g = this.f11859a;
        c4051g.getClass();
        return interfaceC3819n.o(c4051g, obj);
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        this.f11859a.getClass();
        return false;
    }

    @Override // ka.InterfaceC3807b
    public final boolean U() {
        this.f11859a.getClass();
        return false;
    }

    @Override // ka.InterfaceC3807b
    public final Object V(InterfaceC3806a interfaceC3806a) {
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return this.f11859a.f35065p;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3800O a() {
        InterfaceC3800O interfaceC3800OA = this.f11859a.a();
        Intrinsics.checkNotNullExpressionValue(interfaceC3800OA, "getOriginal(...)");
        return interfaceC3800OA;
    }

    @Override // ka.Z
    public final Na.g a0() {
        return this.f11859a.a0();
    }

    @Override // ka.InterfaceC3805U
    public final InterfaceC3800O b(Z substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this.f11859a.b(substitutor);
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        InterfaceC3817l interfaceC3817lD = this.f11859a.d();
        Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
        return interfaceC3817lD;
    }

    @Override // ka.InterfaceC3809d, ka.InterfaceC3807b
    public final Collection e() {
        Collection collectionE = this.f11859a.e();
        Intrinsics.checkNotNullExpressionValue(collectionE, "getOverriddenDescriptors(...)");
        return collectionE;
    }

    @Override // ka.InterfaceC3800O
    public final C4079q f0() {
        return this.f11859a.f35074y;
    }

    @Override // ka.InterfaceC3807b
    public final List g0() {
        List listG0 = this.f11859a.g0();
        Intrinsics.checkNotNullExpressionValue(listG0, "getContextReceiverParameters(...)");
        return listG0;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        InterfaceC3861h annotations = this.f11859a.getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // ka.InterfaceC3800O
    public final C4052H getGetter() {
        return this.f11859a.f35072w;
    }

    @Override // ka.InterfaceC3809d
    public final EnumC3808c getKind() {
        EnumC3808c kind = this.f11859a.getKind();
        Intrinsics.checkNotNullExpressionValue(kind, "getKind(...)");
        return kind;
    }

    @Override // ka.InterfaceC3817l
    public final Ia.f getName() {
        Ia.f name = this.f11859a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // ka.InterfaceC3807b
    public final AbstractC0685y getReturnType() {
        return this.f11859a.getReturnType();
    }

    @Override // ka.InterfaceC3800O
    public final C4053I getSetter() {
        return this.f11859a.f35073x;
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        InterfaceC3803S source = this.f11859a.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        return source;
    }

    @Override // ka.Y
    public final AbstractC0685y getType() {
        AbstractC0685y type = this.f11859a.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    @Override // ka.InterfaceC3807b
    public final List getTypeParameters() {
        List typeParameters = this.f11859a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        return typeParameters;
    }

    @Override // ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p visibility = this.f11859a.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786AH = this.f11859a.h();
        Intrinsics.checkNotNullExpressionValue(enumC3786AH, "getModality(...)");
        return enumC3786AH;
    }

    @Override // ka.Z
    public final boolean i0() {
        return this.f11859a.f35063n;
    }

    @Override // ka.Z
    public final boolean isConst() {
        return this.f11859a.isConst();
    }

    @Override // ka.InterfaceC3831z
    public final boolean isExternal() {
        return this.f11859a.isExternal();
    }

    @Override // ka.InterfaceC3800O
    public final ArrayList j() {
        ArrayList arrayListJ = this.f11859a.j();
        Intrinsics.checkNotNullExpressionValue(arrayListJ, "getAccessors(...)");
        return arrayListJ;
    }

    @Override // ka.InterfaceC3809d
    public final void l0(Collection overriddenDescriptors) {
        Intrinsics.checkNotNullParameter(overriddenDescriptors, "overriddenDescriptors");
        this.f11859a.k = overriddenDescriptors;
    }

    @Override // ka.InterfaceC3800O
    public final boolean r() {
        return this.f11859a.f35067r;
    }

    @Override // ka.InterfaceC3807b
    public final List w() {
        List listW = this.f11859a.w();
        Intrinsics.checkNotNullExpressionValue(listW, "getValueParameters(...)");
        return listW;
    }

    @Override // ka.InterfaceC3807b
    public final C4082t z() {
        return this.f11859a.f35069t;
    }
}
