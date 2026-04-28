package na;

import Za.C0674m;
import ab.C0716f;
import ja.C3726n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.X;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4045A extends AbstractC4071i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC3812g f35040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EnumC3786A f35041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3821p f35042i;
    public C0674m j;
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f35043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Ya.b f35044m;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4045A(C3726n c3726n, Ia.f fVar, Ya.b bVar) {
        EnumC3812g enumC3812g = EnumC3812g.f34003b;
        C3802Q c3802q = InterfaceC3803S.f33984a;
        if (fVar == null) {
            D(2);
            throw null;
        }
        if (bVar == null) {
            D(4);
            throw null;
        }
        super(bVar, c3726n, fVar, c3802q);
        this.f35043l = new ArrayList();
        this.f35044m = bVar;
        this.f35040g = enumC3812g;
    }

    public static /* synthetic */ void D(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i9 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case 16:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i7) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i7) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case 16:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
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
        ArrayList arrayList = this.k;
        if (arrayList != null) {
            return arrayList;
        }
        D(15);
        throw null;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return C3860g.f34179a;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        EnumC3812g enumC3812g = this.f35040g;
        if (enumC3812g != null) {
            return enumC3812g;
        }
        D(8);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = this.f35042i;
        if (c3821p != null) {
            return c3821p;
        }
        D(10);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786A = this.f35041h;
        if (enumC3786A != null) {
            return enumC3786A;
        }
        D(7);
        throw null;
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
        return Sa.n.f7370b;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        C0674m c0674m = this.j;
        if (c0674m != null) {
            return c0674m;
        }
        D(11);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        D(13);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Collection p() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(19);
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
        return AbstractC4074l.D0(this);
    }
}
