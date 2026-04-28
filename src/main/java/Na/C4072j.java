package na;

import Za.C0674m;
import ab.C0716f;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ka.AbstractC3822q;
import ka.C3802Q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3812g;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.X;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4072j extends AbstractC4071i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC3786A f35114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EnumC3812g f35115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0674m f35116i;
    public Sa.o j;
    public Set k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C4070h f35117l;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4072j(InterfaceC3817l interfaceC3817l, Ia.f fVar, EnumC3786A enumC3786A, EnumC3812g enumC3812g, Collection collection, Ya.o oVar) {
        C3802Q c3802q = InterfaceC3803S.f33984a;
        if (interfaceC3817l == null) {
            D(0);
            throw null;
        }
        if (fVar == null) {
            D(1);
            throw null;
        }
        if (collection == null) {
            D(4);
            throw null;
        }
        if (oVar == null) {
            D(6);
            throw null;
        }
        super(oVar, interfaceC3817l, fVar, c3802q);
        this.f35114g = enumC3786A;
        this.f35115h = enumC3812g;
        this.f35116i = new C0674m(this, Collections.emptyList(), collection, oVar);
    }

    public static /* synthetic */ void D(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i9 = 2;
                break;
            case 12:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i7) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i7) {
            case 7:
            case 8:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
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

    public final void b0(Sa.o oVar, Set set, C4070h c4070h) {
        if (set == null) {
            D(8);
            throw null;
        }
        this.j = oVar;
        this.k = set;
        this.f35117l = c4070h;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3815j
    public final List g() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(18);
        throw null;
    }

    @Override // la.InterfaceC3854a
    public final InterfaceC3861h getAnnotations() {
        return C3860g.f34179a;
    }

    @Override // ka.InterfaceC3811f
    public final EnumC3812g getKind() {
        EnumC3812g enumC3812g = this.f35115h;
        if (enumC3812g != null) {
            return enumC3812g;
        }
        D(15);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z, ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = AbstractC3822q.f34021e;
        if (c3821p != null) {
            return c3821p;
        }
        D(17);
        throw null;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786A = this.f35114g;
        if (enumC3786A != null) {
            return enumC3786A;
        }
        D(16);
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
        Sa.o oVar = this.j;
        if (oVar != null) {
            return oVar;
        }
        D(13);
        throw null;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        C0674m c0674m = this.f35116i;
        if (c0674m != null) {
            return c0674m;
        }
        D(10);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Collection m() {
        Set set = this.k;
        if (set != null) {
            return set;
        }
        D(11);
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
        return this.f35117l;
    }

    public String toString() {
        return "class " + getName();
    }
}
