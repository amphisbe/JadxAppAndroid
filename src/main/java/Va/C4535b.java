package va;

import J9.j;
import K9.w;
import Za.AbstractC0685y;
import java.util.ArrayList;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import la.C3860g;
import la.InterfaceC3861h;
import na.AbstractC4081s;
import na.C4070h;
import y6.u0;

/* JADX INFO: renamed from: va.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4535b extends C4070h implements InterfaceC4534a {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Boolean f38346E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Boolean f38347F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4535b(InterfaceC3811f interfaceC3811f, C4535b c4535b, InterfaceC3861h interfaceC3861h, boolean z3, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        super(interfaceC3811f, c4535b, interfaceC3861h, z3, enumC3808c, interfaceC3803S);
        if (interfaceC3811f == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (enumC3808c == null) {
            t0(2);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(3);
            throw null;
        }
        this.f38346E = null;
        this.f38347F = null;
    }

    public static C4535b W0(InterfaceC3811f interfaceC3811f, InterfaceC3861h interfaceC3861h, boolean z3, pa.g gVar) {
        if (interfaceC3811f != null) {
            return new C4535b(interfaceC3811f, null, interfaceC3861h, z3, EnumC3808c.f33990a, gVar);
        }
        t0(4);
        throw null;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 11 || i7 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 11 || i7 == 18) ? 2 : 3];
        switch (i7) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i7 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i7 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 11 && i7 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // na.C4070h, na.AbstractC4081s
    public final /* bridge */ /* synthetic */ AbstractC4081s H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        return X0(interfaceC3817l, interfaceC3827v, enumC3808c, interfaceC3861h, interfaceC3803S);
    }

    @Override // na.AbstractC4081s
    public final void N0(boolean z3) {
        this.f38346E = Boolean.valueOf(z3);
    }

    @Override // na.AbstractC4081s
    public final void O0(boolean z3) {
        this.f38347F = Boolean.valueOf(z3);
    }

    @Override // na.C4070h
    /* JADX INFO: renamed from: Q0 */
    public final /* bridge */ /* synthetic */ C4070h H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        return X0(interfaceC3817l, interfaceC3827v, enumC3808c, interfaceC3861h, interfaceC3803S);
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3807b
    public final boolean U() {
        return this.f38347F.booleanValue();
    }

    public final C4535b X0(InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, EnumC3808c enumC3808c, InterfaceC3861h interfaceC3861h, InterfaceC3803S interfaceC3803S) {
        if (interfaceC3817l == null) {
            t0(7);
            throw null;
        }
        if (enumC3808c == null) {
            t0(8);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(9);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(10);
            throw null;
        }
        if (enumC3808c != EnumC3808c.f33990a && enumC3808c != EnumC3808c.f33993d) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC3817l + "\nkind: " + enumC3808c);
        }
        C4535b c4535b = new C4535b((InterfaceC3811f) interfaceC3817l, (C4535b) interfaceC3827v, interfaceC3861h, this.f35111D, enumC3808c, interfaceC3803S);
        Boolean bool = this.f38346E;
        bool.getClass();
        c4535b.f38346E = bool;
        Boolean bool2 = this.f38347F;
        bool2.getClass();
        c4535b.f38347F = bool2;
        return c4535b;
    }

    @Override // va.InterfaceC4534a
    public final InterfaceC4534a o(AbstractC0685y abstractC0685y, ArrayList arrayList, AbstractC0685y abstractC0685y2, j jVar) {
        if (abstractC0685y2 == null) {
            t0(17);
            throw null;
        }
        C4535b c4535bX0 = X0(d(), null, getKind(), getAnnotations(), getSource());
        c4535bX0.K0(abstractC0685y != null ? u0.o(c4535bX0, abstractC0685y, C3860g.f34179a) : null, this.j, w.f4882a, getTypeParameters(), com.bumptech.glide.c.f(arrayList, w(), c4535bX0), abstractC0685y2, h(), getVisibility());
        if (jVar != null) {
            c4535bX0.M0((InterfaceC3806a) jVar.f4471a, jVar.f4472b);
        }
        return c4535bX0;
    }
}
