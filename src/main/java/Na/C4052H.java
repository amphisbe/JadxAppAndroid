package na;

import Za.AbstractC0685y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3799N;
import ka.InterfaceC3800O;
import ka.InterfaceC3803S;
import ka.InterfaceC3819n;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4052H extends AbstractC4050F implements InterfaceC3799N {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AbstractC0685y f35076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C4052H f35077n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4052H(InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h, EnumC3786A enumC3786A, C3821p c3821p, boolean z3, boolean z7, boolean z10, EnumC3808c enumC3808c, C4052H c4052h, InterfaceC3803S interfaceC3803S) {
        C4052H c4052h2;
        C4052H c4052h3;
        super(enumC3786A, c3821p, interfaceC3800O, interfaceC3861h, Ia.f.g("<get-" + interfaceC3800O.getName() + ">"), z3, z7, z10, enumC3808c, interfaceC3803S);
        if (interfaceC3800O == null) {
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
        if (enumC3808c == null) {
            t0(4);
            throw null;
        }
        if (interfaceC3803S == null) {
            t0(5);
            throw null;
        }
        if (c4052h != null) {
            c4052h3 = this;
            c4052h2 = c4052h;
        } else {
            c4052h2 = this;
            c4052h3 = c4052h2;
        }
        c4052h3.f35077n = c4052h2;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 6 || i7 == 7 || i7 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 6 || i7 == 7 || i7 == 8) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i7 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i7 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i7 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i7 != 6 && i7 != 7 && i7 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 6 && i7 != 7 && i7 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public final C4052H a() {
        C4052H c4052h = this.f35077n;
        if (c4052h != null) {
            return c4052h;
        }
        t0(8);
        throw null;
    }

    public final void I0(AbstractC0685y abstractC0685y) {
        if (abstractC0685y == null) {
            abstractC0685y = F0().getType();
        }
        this.f35076m = abstractC0685y;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return interfaceC3819n.g(this, obj);
    }

    @Override // ka.InterfaceC3809d, ka.InterfaceC3807b
    public final Collection e() {
        return G0(true);
    }

    @Override // ka.InterfaceC3807b
    public final AbstractC0685y getReturnType() {
        return this.f35076m;
    }

    @Override // ka.InterfaceC3807b
    public final List w() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        t0(7);
        throw null;
    }
}
