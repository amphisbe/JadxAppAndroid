package na;

import Za.C0674m;
import ab.C0716f;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.X;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4078p extends AbstractC4071i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0674m f35129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C4077o f35130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ya.i f35131i;
    public final InterfaceC3861h j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4078p(Ya.o oVar, InterfaceC3811f interfaceC3811f, Za.B b8, Ia.f fVar, Ya.i iVar, InterfaceC3861h interfaceC3861h, InterfaceC3803S interfaceC3803S) {
        super(oVar, interfaceC3811f, fVar, interfaceC3803S);
        if (oVar == null) {
            D(6);
            throw null;
        }
        if (interfaceC3811f == null) {
            D(7);
            throw null;
        }
        if (b8 == null) {
            D(8);
            throw null;
        }
        if (fVar == null) {
            D(9);
            throw null;
        }
        if (iVar == null) {
            D(10);
            throw null;
        }
        this.j = interfaceC3861h;
        this.f35129g = new C0674m(this, Collections.emptyList(), Collections.singleton(b8), oVar);
        this.f35130h = new C4077o(this, oVar);
        this.f35131i = iVar;
    }

    public static /* synthetic */ void D(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i9 = 2;
                break;
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i7) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i7) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static C4078p b0(Ya.o oVar, InterfaceC3811f interfaceC3811f, Ia.f fVar, Ya.i iVar, InterfaceC3861h interfaceC3861h, InterfaceC3803S interfaceC3803S) {
        if (oVar == null) {
            D(0);
            throw null;
        }
        if (interfaceC3811f == null) {
            D(1);
            throw null;
        }
        if (fVar == null) {
            D(2);
            throw null;
        }
        if (iVar != null) {
            return new C4078p(oVar, interfaceC3811f, interfaceC3811f.f(), fVar, iVar, interfaceC3861h, interfaceC3803S);
        }
        D(3);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final X I() {
        return null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean O() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean S() {
        return false;
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o X() {
        return Sa.n.f7370b;
    }

    @Override // ka.InterfaceC3811f
    public final InterfaceC3811f Y() {
        return null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(22);
        throw null;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        InterfaceC3861h interfaceC3861h = this.j;
        if (interfaceC3861h != null) {
            return interfaceC3861h;
        }
        D(21);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        return EnumC3812g.f34005d;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = AbstractC3822q.f34021e;
        if (c3821p != null) {
            return c3821p;
        }
        D(20);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        return EnumC3786A.f33962b;
    }

    @Override // ka.InterfaceC3811f
    public final boolean isInline() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean isValue() {
        return false;
    }

    @Override // na.AbstractC4087y
    public final Sa.o k(C0716f c0716f) {
        C4077o c4077o = this.f35130h;
        if (c4077o != null) {
            return c4077o;
        }
        D(14);
        throw null;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        C0674m c0674m = this.f35129g;
        if (c0674m != null) {
            return c0674m;
        }
        D(17);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(16);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Collection p() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(23);
        throw null;
    }

    @Override // ka.InterfaceC3815j
    public final boolean q() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final boolean r0() {
        return false;
    }

    @Override // ka.InterfaceC3811f
    public final C4070h t() {
        return null;
    }

    public final String toString() {
        return "enum entry " + getName();
    }
}
