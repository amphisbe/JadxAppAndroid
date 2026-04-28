package va;

import Aa.x;
import J9.j;
import K9.w;
import Za.AbstractC0685y;
import Za.c0;
import ab.C0723m;
import ha.i;
import ha.o;
import ha.t;
import java.util.ArrayList;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.C3862i;
import la.InterfaceC3861h;
import na.C4051G;
import na.C4052H;
import na.C4053I;
import na.C4061Q;
import ta.y;
import wa.C4570c;
import y6.u0;

/* JADX INFO: renamed from: va.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4539f extends C4051G implements InterfaceC4534a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f38352A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final j f38353B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4539f(InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, EnumC3786A enumC3786A, C3821p c3821p, boolean z3, Ia.f fVar, InterfaceC3803S interfaceC3803S, InterfaceC3800O interfaceC3800O, EnumC3808c enumC3808c, boolean z7, j jVar) {
        super(interfaceC3817l, interfaceC3800O, interfaceC3861h, enumC3786A, c3821p, z3, fVar, enumC3808c, interfaceC3803S, false, false, false, false, false);
        if (interfaceC3817l == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (enumC3786A == null) {
            t0(2);
            throw null;
        }
        if (c3821p == null) {
            t0(3);
            throw null;
        }
        if (fVar == null) {
            t0(4);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(5);
            throw null;
        }
        if (enumC3808c == null) {
            t0(6);
            throw null;
        }
        this.f38352A = z7;
        this.f38353B = jVar;
    }

    public static C4539f N0(InterfaceC3817l interfaceC3817l, C4570c c4570c, C3821p c3821p, boolean z3, Ia.f fVar, pa.g gVar, boolean z7) {
        EnumC3786A enumC3786A = EnumC3786A.f33962b;
        if (interfaceC3817l == null) {
            t0(7);
            throw null;
        }
        if (fVar != null) {
            return new C4539f(interfaceC3817l, c4570c, enumC3786A, c3821p, z3, fVar, gVar, null, EnumC3808c.f33990a, z7, null);
        }
        t0(11);
        throw null;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = i7 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 21 ? 3 : 2];
        switch (i7) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i7 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // na.C4051G
    public final C4051G H0(InterfaceC3817l interfaceC3817l, EnumC3786A enumC3786A, C3821p c3821p, InterfaceC3800O interfaceC3800O, EnumC3808c enumC3808c, Ia.f fVar) {
        C3802Q c3802q = InterfaceC3803S.f33984a;
        if (interfaceC3817l == null) {
            t0(13);
            throw null;
        }
        if (enumC3786A == null) {
            t0(14);
            throw null;
        }
        if (c3821p == null) {
            t0(15);
            throw null;
        }
        if (enumC3808c == null) {
            t0(16);
            throw null;
        }
        if (fVar == null) {
            t0(17);
            throw null;
        }
        return new C4539f(interfaceC3817l, getAnnotations(), enumC3786A, c3821p, this.f35057f, fVar, c3802q, interfaceC3800O, enumC3808c, this.f38352A, this.f38353B);
    }

    @Override // na.C4051G
    public final void L0(AbstractC0685y abstractC0685y) {
    }

    @Override // na.AbstractC4062S, ka.InterfaceC3807b
    public final boolean U() {
        return false;
    }

    @Override // na.C4051G, ka.InterfaceC3807b
    public final Object V(InterfaceC3806a interfaceC3806a) {
        j jVar = this.f38353B;
        if (jVar == null || !((InterfaceC3806a) jVar.f4471a).equals(interfaceC3806a)) {
            return null;
        }
        return jVar.f4472b;
    }

    @Override // na.C4051G, ka.Z
    public final boolean isConst() {
        AbstractC0685y type = getType();
        if (this.f38352A) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(type, "<this>");
            if (((i.F(type) || t.a(type)) && !c0.e(type)) || i.D(type, o.f32896f)) {
                C3862i c3862i = x.f321a;
                Intrinsics.checkNotNullParameter(type, "<this>");
                Intrinsics.checkNotNullParameter(C0723m.f9156a, "<this>");
                Intrinsics.checkNotNullParameter(type, "type");
                Ia.c ENHANCED_NULLABILITY_ANNOTATION = y.f37624p;
                Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                if (!com.bumptech.glide.d.J(type, ENHANCED_NULLABILITY_ANNOTATION) || i.D(type, o.f32896f)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // va.InterfaceC4534a
    public final InterfaceC4534a o(AbstractC0685y abstractC0685y, ArrayList arrayList, AbstractC0685y abstractC0685y2, j jVar) {
        C4052H c4052h;
        C4053I c4053i;
        if (abstractC0685y2 == null) {
            t0(20);
            throw null;
        }
        InterfaceC3800O interfaceC3800OA = a() == this ? null : a();
        C4539f c4539f = new C4539f(d(), getAnnotations(), h(), getVisibility(), this.f35057f, getName(), getSource(), interfaceC3800OA, getKind(), this.f38352A, jVar);
        C4052H c4052h2 = this.f35072w;
        if (c4052h2 != null) {
            c4052h = c4052h;
            C4052H c4052h3 = new C4052H(c4539f, c4052h2.getAnnotations(), c4052h2.h(), c4052h2.getVisibility(), c4052h2.f35051e, c4052h2.f35052f, c4052h2.f35055i, getKind(), interfaceC3800OA == null ? null : interfaceC3800OA.getGetter(), c4052h2.getSource());
            c4052h.f35056l = c4052h2.f35056l;
            c4052h.f35076m = abstractC0685y2;
        } else {
            c4052h = null;
        }
        C4053I c4053i2 = this.f35073x;
        if (c4053i2 != null) {
            C4053I c4053i3 = new C4053I(c4539f, c4053i2.getAnnotations(), c4053i2.h(), c4053i2.getVisibility(), c4053i2.f35051e, c4053i2.f35052f, c4053i2.f35055i, getKind(), interfaceC3800OA == null ? null : interfaceC3800OA.getSetter(), c4053i2.getSource());
            c4053i3.f35056l = c4053i3.f35056l;
            C4061Q c4061q = (C4061Q) c4053i2.w().get(0);
            if (c4061q == null) {
                C4053I.t0(6);
                throw null;
            }
            c4053i3.f35078m = c4061q;
            c4053i = c4053i3;
        } else {
            c4053i = null;
        }
        c4539f.J0(c4052h, c4053i, this.f35074y, this.f35075z);
        W9.a aVar = this.f35059h;
        if (aVar != null) {
            c4539f.K0(this.f35058g, aVar);
        }
        c4539f.l0(e());
        c4539f.M0(abstractC0685y2, getTypeParameters(), this.f35069t, abstractC0685y == null ? null : u0.o(this, abstractC0685y, C3860g.f34179a), w.f4882a);
        return c4539f;
    }
}
