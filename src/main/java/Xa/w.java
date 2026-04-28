package Xa;

import Da.T;
import Ja.AbstractC0495b;
import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.B;
import Za.K;
import Za.P;
import Za.Z;
import Za.c0;
import Za.f0;
import a5.AbstractC0702b;
import java.util.List;
import ka.C3802Q;
import ka.C3821p;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;
import na.AbstractC4067e;
import na.C4066d;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends AbstractC4067e implements n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final T f8569i;
    public final Fa.f j;
    public final Fa.g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Fa.h f8570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ba.h f8571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B f8572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public B f8573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f8574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public B f8575q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Ya.o storageManager, InterfaceC3817l containingDeclaration, InterfaceC3861h annotations, Ia.f name, C3821p visibility, T proto, Fa.f nameResolver, Fa.g typeTable, Fa.h versionRequirementTable, Ba.h hVar) {
        super(storageManager, containingDeclaration, annotations, name, visibility);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        C3802Q NO_SOURCE = InterfaceC3803S.f33984a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        this.f8569i = proto;
        this.j = nameResolver;
        this.k = typeTable;
        this.f8570l = versionRequirementTable;
        this.f8571m = hVar;
    }

    public final InterfaceC3811f F0() {
        if (AbstractC0664c.k(G0())) {
            return null;
        }
        InterfaceC3814i interfaceC3814iD = G0().h0().d();
        if (interfaceC3814iD instanceof InterfaceC3811f) {
            return (InterfaceC3811f) interfaceC3814iD;
        }
        return null;
    }

    public final B G0() {
        B b8 = this.f8573o;
        if (b8 != null) {
            return b8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expandedType");
        return null;
    }

    public final B H0() {
        B b8 = this.f8572n;
        if (b8 != null) {
            return b8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("underlyingType");
        return null;
    }

    public final void I0(List declaredTypeParameters, B underlyingType, B expandedType) {
        Sa.o oVarK;
        B bX;
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        Intrinsics.checkNotNullParameter(expandedType, "expandedType");
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        this.f35102g = declaredTypeParameters;
        this.f8572n = underlyingType;
        this.f8573o = expandedType;
        this.f8574p = AbstractC0702b.j(this);
        InterfaceC3811f interfaceC3811fF0 = F0();
        if (interfaceC3811fF0 == null || (oVarK = interfaceC3811fF0.K()) == null) {
            oVarK = Sa.n.f7370b;
        }
        Sa.o oVar = oVarK;
        Aa.b bVar = new Aa.b(this, 17);
        bb.i iVar = c0.f8969a;
        if (bb.l.f(this)) {
            bX = bb.l.c(bb.k.k, toString());
        } else {
            P pL = l();
            if (pL == null) {
                c0.a(12);
                throw null;
            }
            List listD = c0.d(((C4066d) pL).getParameters());
            K.f8938b.getClass();
            bX = AbstractC0664c.x(K.f8939c, pL, listD, false, oVar, bVar);
        }
        Intrinsics.checkNotNullExpressionValue(bX, "makeUnsubstitutedType(...)");
        this.f8575q = bX;
    }

    @Override // Xa.n
    public final AbstractC0495b T() {
        return this.f8569i;
    }

    @Override // ka.InterfaceC3805U
    public final InterfaceC3818m b(Z substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.f8962a.f()) {
            return this;
        }
        InterfaceC3817l interfaceC3817lD = d();
        Intrinsics.checkNotNullExpressionValue(interfaceC3817lD, "getContainingDeclaration(...)");
        InterfaceC3861h annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        Ia.f name = getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        w wVar = new w(this.f35100e, interfaceC3817lD, annotations, name, this.f35101f, this.f8569i, this.j, this.k, this.f8570l, this.f8571m);
        List listG = g();
        B bH0 = H0();
        f0 f0Var = f0.f8984c;
        AbstractC0685y abstractC0685yH = substitutor.h(bH0, f0Var);
        Intrinsics.checkNotNullExpressionValue(abstractC0685yH, "safeSubstitute(...)");
        B b8 = AbstractC0664c.b(abstractC0685yH);
        AbstractC0685y abstractC0685yH2 = substitutor.h(G0(), f0Var);
        Intrinsics.checkNotNullExpressionValue(abstractC0685yH2, "safeSubstitute(...)");
        wVar.I0(listG, b8, AbstractC0664c.b(abstractC0685yH2));
        return wVar;
    }

    @Override // ka.InterfaceC3814i
    public final B f() {
        B b8 = this.f8575q;
        if (b8 != null) {
            return b8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultTypeImpl");
        return null;
    }

    @Override // Xa.n
    public final Fa.g u() {
        return this.k;
    }

    @Override // Xa.n
    public final Fa.f x() {
        return this.j;
    }

    @Override // Xa.n
    public final m y() {
        return this.f8571m;
    }
}
