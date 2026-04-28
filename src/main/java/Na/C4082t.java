package na;

import Za.AbstractC0685y;
import Za.Z;
import Za.f0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.InterfaceC3798M;
import ka.InterfaceC3803S;
import ka.InterfaceC3807b;
import ka.InterfaceC3811f;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4082t extends AbstractC4074l implements InterfaceC3798M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f35177c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3817l f35178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ta.d f35179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4082t(InterfaceC3811f interfaceC3811f) {
        super(C3860g.f34179a, Ia.h.f4122d);
        if (interfaceC3811f == null) {
            t0(0);
            throw null;
        }
        this.f35178d = interfaceC3811f;
        this.f35179e = new Ta.c(interfaceC3811f);
    }

    public static /* synthetic */ void E0(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i9 = 2;
                break;
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
        switch (i7) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i7) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i7) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 1 || i7 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 2) ? 2 : 3];
        if (i7 == 1 || i7 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i7 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i7 == 1) {
            objArr[1] = "getValue";
        } else if (i7 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i7 != 1 && i7 != 2) {
            if (i7 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void u0(int i7) {
        String str = (i7 == 7 || i7 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 7 || i7 == 8) ? 2 : 3];
        switch (i7) {
            case 1:
            case 4:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.VALUE;
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i7 == 7) {
            objArr[1] = "getValue";
        } else if (i7 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i7) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 7 && i7 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ka.InterfaceC3807b
    public final C4082t C() {
        return null;
    }

    public final Ta.d F0() {
        switch (this.f35177c) {
            case 0:
                Ta.c cVar = (Ta.c) this.f35179e;
                if (cVar != null) {
                    return cVar;
                }
                t0(1);
                throw null;
            default:
                B.L l9 = (B.L) this.f35179e;
                if (l9 != null) {
                    return l9;
                }
                u0(7);
                throw null;
        }
    }

    @Override // ka.InterfaceC3805U
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public final C4082t b(Z z3) {
        if (z3 == null) {
            E0(3);
            throw null;
        }
        if (z3.f8962a.f()) {
            return this;
        }
        AbstractC0685y abstractC0685yJ = d() instanceof InterfaceC3811f ? z3.j(getType(), f0.f8986e) : z3.j(getType(), f0.f8984c);
        if (abstractC0685yJ == null) {
            return null;
        }
        return abstractC0685yJ == getType() ? this : new C4082t(d(), new Ta.e(abstractC0685yJ), getAnnotations());
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append(getName());
        return J9.A.f4453a;
    }

    @Override // ka.InterfaceC3807b
    public final boolean U() {
        return false;
    }

    @Override // na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3807b a() {
        return this;
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        switch (this.f35177c) {
            case 0:
                InterfaceC3811f interfaceC3811f = (InterfaceC3811f) this.f35178d;
                if (interfaceC3811f != null) {
                    return interfaceC3811f;
                }
                t0(2);
                throw null;
            default:
                InterfaceC3817l interfaceC3817l = this.f35178d;
                if (interfaceC3817l != null) {
                    return interfaceC3817l;
                }
                u0(8);
                throw null;
        }
    }

    @Override // ka.InterfaceC3807b
    public final Collection e() {
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet != null) {
            return setEmptySet;
        }
        E0(8);
        throw null;
    }

    @Override // ka.InterfaceC3807b
    public final AbstractC0685y getReturnType() {
        return getType();
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        return InterfaceC3803S.f33984a;
    }

    @Override // B.L, Ta.d
    public final AbstractC0685y getType() {
        AbstractC0685y type = F0().getType();
        if (type != null) {
            return type;
        }
        E0(6);
        throw null;
    }

    @Override // ka.InterfaceC3807b
    public final List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        E0(5);
        throw null;
    }

    @Override // ka.InterfaceC3820o
    public final C3821p getVisibility() {
        C3821p c3821p = AbstractC3822q.f34022f;
        if (c3821p != null) {
            return c3821p;
        }
        E0(9);
        throw null;
    }

    @Override // na.AbstractC4074l
    public String toString() {
        switch (this.f35177c) {
            case 0:
                return "class " + ((InterfaceC3811f) this.f35178d).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // ka.InterfaceC3807b
    public final List w() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        E0(7);
        throw null;
    }

    @Override // ka.InterfaceC3807b
    public final C4082t z() {
        return null;
    }

    @Override // na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3817l a() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4082t(InterfaceC3817l interfaceC3817l, B.L l9, InterfaceC3861h interfaceC3861h) {
        this(interfaceC3817l, l9, interfaceC3861h, Ia.h.f4122d);
        if (interfaceC3817l == null) {
            u0(0);
            throw null;
        }
        if (interfaceC3861h != null) {
        } else {
            u0(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4082t(InterfaceC3817l interfaceC3817l, B.L l9, InterfaceC3861h interfaceC3861h, Ia.f fVar) {
        super(interfaceC3861h, fVar);
        if (interfaceC3817l == null) {
            u0(3);
            throw null;
        }
        if (interfaceC3861h == null) {
            u0(5);
            throw null;
        }
        if (fVar != null) {
            this.f35178d = interfaceC3817l;
            this.f35179e = l9;
            return;
        }
        u0(6);
        throw null;
    }
}
