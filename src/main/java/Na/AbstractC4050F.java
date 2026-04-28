package na;

import Za.Z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3809d;
import ka.InterfaceC3811f;
import ka.InterfaceC3818m;
import ka.InterfaceC3827v;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4050F extends AbstractC4075m implements InterfaceC3799N {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC3786A f35053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC3800O f35054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35055i;
    public final EnumC3808c j;
    public C3821p k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC3827v f35056l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4050F(EnumC3786A enumC3786A, C3821p c3821p, InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h, Ia.f fVar, boolean z3, boolean z7, boolean z10, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        super(interfaceC3800O.d(), interfaceC3861h, fVar, interfaceC3803S);
        if (enumC3786A == null) {
            t0(0);
            throw null;
        }
        if (c3821p == null) {
            t0(1);
            throw null;
        }
        if (interfaceC3800O == null) {
            t0(2);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(3);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(5);
            throw null;
        }
        this.f35056l = null;
        this.f35053g = enumC3786A;
        this.k = c3821p;
        this.f35054h = interfaceC3800O;
        this.f35051e = z3;
        this.f35052f = z7;
        this.f35055i = z10;
        this.j = enumC3808c;
    }

    public static /* synthetic */ void t0(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i9 = 2;
                break;
            case 7:
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i7) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i7) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ka.InterfaceC3807b
    public final C4082t C() {
        return F0().C();
    }

    public final InterfaceC3800O F0() {
        InterfaceC3800O interfaceC3800O = this.f35054h;
        if (interfaceC3800O != null) {
            return interfaceC3800O;
        }
        t0(13);
        throw null;
    }

    @Override // ka.InterfaceC3809d
    public final InterfaceC3809d G(InterfaceC3811f interfaceC3811f, EnumC3786A enumC3786A, C3821p c3821p) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    public final ArrayList G0(boolean z3) {
        ArrayList arrayList = new ArrayList(0);
        for (InterfaceC3800O interfaceC3800O : F0().e()) {
            Ba.n getter = z3 ? interfaceC3800O.getGetter() : interfaceC3800O.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // ka.InterfaceC3831z
    public final boolean L() {
        return false;
    }

    @Override // ka.InterfaceC3807b
    public final boolean U() {
        return false;
    }

    @Override // ka.InterfaceC3807b
    public final Object V(InterfaceC3806a interfaceC3806a) {
        return null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean W() {
        return false;
    }

    @Override // ka.InterfaceC3827v, ka.InterfaceC3805U
    public final InterfaceC3827v b(Z z3) {
        if (z3 != null) {
            return this;
        }
        t0(7);
        throw null;
    }

    @Override // ka.InterfaceC3827v
    public final InterfaceC3827v e0() {
        return this.f35056l;
    }

    @Override // ka.InterfaceC3807b
    public final List g0() {
        List listG0 = F0().g0();
        if (listG0 != null) {
            return listG0;
        }
        t0(14);
        throw null;
    }

    @Override // ka.InterfaceC3809d
    public final EnumC3808c getKind() {
        EnumC3808c enumC3808c = this.j;
        if (enumC3808c != null) {
            return enumC3808c;
        }
        t0(6);
        throw null;
    }

    @Override // ka.InterfaceC3807b
    public final List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        t0(9);
        throw null;
    }

    @Override // ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = this.k;
        if (c3821p != null) {
            return c3821p;
        }
        t0(11);
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final EnumC3786A h() {
        EnumC3786A enumC3786A = this.f35053g;
        if (enumC3786A != null) {
            return enumC3786A;
        }
        t0(10);
        throw null;
    }

    @Override // ka.InterfaceC3831z
    public final boolean isExternal() {
        return this.f35052f;
    }

    @Override // ka.InterfaceC3827v
    public final boolean isInfix() {
        return false;
    }

    @Override // ka.InterfaceC3827v
    public final boolean isInline() {
        return this.f35055i;
    }

    @Override // ka.InterfaceC3827v
    public final boolean isOperator() {
        return false;
    }

    @Override // ka.InterfaceC3827v
    public final boolean isSuspend() {
        return false;
    }

    @Override // ka.InterfaceC3827v
    public final boolean k0() {
        return false;
    }

    @Override // ka.InterfaceC3809d
    public final void l0(Collection collection) {
        if (collection != null) {
            return;
        }
        t0(16);
        throw null;
    }

    @Override // ka.InterfaceC3827v
    public final boolean o0() {
        return false;
    }

    @Override // ka.InterfaceC3827v
    public final boolean s() {
        return false;
    }

    @Override // ka.InterfaceC3807b
    public final C4082t z() {
        return F0().z();
    }

    @Override // ka.InterfaceC3805U
    public final /* bridge */ /* synthetic */ InterfaceC3818m b(Z z3) {
        b(z3);
        return this;
    }
}
