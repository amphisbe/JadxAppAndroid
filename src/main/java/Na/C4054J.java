package na;

import Za.AbstractC0685y;
import Za.Z;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.util.List;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3826u;
import ka.InterfaceC3827v;
import la.C3859f;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C4054J extends AbstractC4081s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4054J(InterfaceC3817l interfaceC3817l, C4054J c4054j, InterfaceC3861h interfaceC3861h, Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        super(fVar, enumC3808c, interfaceC3817l, c4054j, interfaceC3803S, interfaceC3861h);
        if (interfaceC3817l == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (fVar == null) {
            t0(2);
            throw null;
        }
        if (enumC3808c == null) {
            t0(3);
            throw null;
        }
        if (interfaceC3803S != null) {
        } else {
            t0(4);
            throw null;
        }
    }

    public static C4054J Q0(InterfaceC3811f interfaceC3811f, Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S) {
        C3859f c3859f = C3860g.f34179a;
        if (interfaceC3811f == null) {
            t0(5);
            throw null;
        }
        if (fVar == null) {
            t0(7);
            throw null;
        }
        if (interfaceC3803S != null) {
            return new C4054J(fVar, enumC3808c, interfaceC3811f, (InterfaceC3827v) null, interfaceC3803S, c3859f);
        }
        t0(9);
        throw null;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 13 || i7 == 18 || i7 == 23 || i7 == 24 || i7 == 29 || i7 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 13 || i7 == 18 || i7 == 23 || i7 == 24 || i7 == 29 || i7 == 30) ? 2 : 3];
        switch (i7) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i7 == 13 || i7 == 18 || i7 == 23) {
            objArr[1] = MobileAdsBridgeBase.initializeMethodName;
        } else if (i7 == 24) {
            objArr[1] = "getOriginal";
        } else if (i7 == 29) {
            objArr[1] = "copy";
        } else if (i7 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i7) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 13 && i7 != 18 && i7 != 23 && i7 != 24 && i7 != 29 && i7 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // na.AbstractC4081s
    public AbstractC4081s H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        if (interfaceC3817l == null) {
            t0(25);
            throw null;
        }
        if (enumC3808c == null) {
            t0(26);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(27);
            throw null;
        }
        C4054J c4054j = (C4054J) interfaceC3827v;
        if (fVar == null) {
            fVar = getName();
        }
        return new C4054J(interfaceC3817l, c4054j, interfaceC3861h, fVar, enumC3808c, interfaceC3803S);
    }

    @Override // na.AbstractC4081s, na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public final C4054J a() {
        C4054J c4054j = (C4054J) super.a();
        if (c4054j != null) {
            return c4054j;
        }
        t0(24);
        throw null;
    }

    @Override // na.AbstractC4081s
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public final C4054J K0(C4082t c4082t, C4082t c4082t2, List list, List list2, List list3, AbstractC0685y abstractC0685y, EnumC3786A enumC3786A, C3821p c3821p) {
        if (list == null) {
            t0(14);
            throw null;
        }
        if (list2 == null) {
            t0(15);
            throw null;
        }
        if (list3 == null) {
            t0(16);
            throw null;
        }
        if (c3821p != null) {
            return T0(c4082t, c4082t2, list, list2, list3, abstractC0685y, enumC3786A, c3821p, null);
        }
        t0(17);
        throw null;
    }

    public C4054J T0(C4082t c4082t, C4082t c4082t2, List list, List list2, List list3, AbstractC0685y abstractC0685y, EnumC3786A enumC3786A, C3821p c3821p, K9.x xVar) {
        if (list == null) {
            t0(19);
            throw null;
        }
        if (list2 == null) {
            t0(20);
            throw null;
        }
        if (list3 == null) {
            t0(21);
            throw null;
        }
        if (c3821p != null) {
            super.K0(c4082t, c4082t2, list, list2, list3, abstractC0685y, enumC3786A, c3821p);
            return this;
        }
        t0(22);
        throw null;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3827v
    public InterfaceC3826u p0() {
        return L0(Z.f8961b);
    }
}
