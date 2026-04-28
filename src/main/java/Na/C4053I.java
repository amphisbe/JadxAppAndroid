package na;

import Za.AbstractC0685y;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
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

/* JADX INFO: renamed from: na.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4053I extends AbstractC4050F implements InterfaceC3799N {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C4061Q f35078m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C4053I f35079n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4053I(InterfaceC3800O interfaceC3800O, InterfaceC3861h interfaceC3861h, EnumC3786A enumC3786A, C3821p c3821p, boolean z3, boolean z7, boolean z10, EnumC3808c enumC3808c, C4053I c4053i, InterfaceC3803S interfaceC3803S) {
        C4053I c4053i2;
        C4053I c4053i3;
        super(enumC3786A, c3821p, interfaceC3800O, interfaceC3861h, Ia.f.g("<set-" + interfaceC3800O.getName() + ">"), z3, z7, z10, enumC3808c, interfaceC3803S);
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
        if (c4053i != null) {
            c4053i3 = this;
            c4053i2 = c4053i;
        } else {
            c4053i2 = this;
            c4053i3 = c4053i2;
        }
        c4053i3.f35079n = c4053i2;
    }

    public static C4061Q H0(C4053I c4053i, AbstractC0685y abstractC0685y, InterfaceC3861h interfaceC3861h) {
        if (abstractC0685y == null) {
            t0(8);
            throw null;
        }
        if (interfaceC3861h != null) {
            return new C4061Q(c4053i, null, 0, interfaceC3861h, Ia.h.f4125g, abstractC0685y, false, false, false, null, InterfaceC3803S.f33984a);
        }
        t0(9);
        throw null;
    }

    public static /* synthetic */ void t0(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 10:
            case 11:
            case 12:
            case 13:
                i9 = 2;
                break;
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 1:
            case 9:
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
                objArr[0] = MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD;
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i7) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i7) {
            case 6:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final C4053I a() {
        C4053I c4053i = this.f35079n;
        if (c4053i != null) {
            return c4053i;
        }
        t0(13);
        throw null;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return interfaceC3819n.n(this, obj);
    }

    @Override // ka.InterfaceC3809d, ka.InterfaceC3807b
    public final Collection e() {
        return G0(false);
    }

    @Override // ka.InterfaceC3807b
    public final AbstractC0685y getReturnType() {
        return Pa.e.e(this).w();
    }

    @Override // ka.InterfaceC3807b
    public final List w() {
        C4061Q c4061q = this.f35078m;
        if (c4061q == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(c4061q);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        t0(11);
        throw null;
    }
}
