package na;

import Za.AbstractC0671j;
import Za.AbstractC0685y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.C3804T;
import ka.InterfaceC3814i;
import ka.W;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: na.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4068f extends AbstractC0671j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3804T f35104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC4069g f35105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4068f(AbstractC4069g abstractC4069g, Ya.o oVar, C3804T c3804t) {
        super(oVar);
        if (oVar == null) {
            n(0);
            throw null;
        }
        this.f35105d = abstractC4069g;
        this.f35104c = c3804t;
    }

    public static /* synthetic */ void n(int i7) {
        String str = (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5 || i7 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5 || i7 == 8) ? 2 : 3];
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i7 == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i7 == 2) {
            objArr[1] = "getParameters";
        } else if (i7 == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i7 == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i7 == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i7 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2 && i7 != 3 && i7 != 4 && i7 != 5 && i7 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Za.AbstractC0671j
    public final Collection b() {
        List listH0 = this.f35105d.H0();
        if (listH0 != null) {
            return listH0;
        }
        n(1);
        throw null;
    }

    @Override // Za.P
    public final ha.i c() {
        ha.i iVarE = Pa.e.e(this.f35105d);
        if (iVarE != null) {
            return iVarE;
        }
        n(4);
        throw null;
    }

    @Override // Za.P
    public final InterfaceC3814i d() {
        AbstractC4069g abstractC4069g = this.f35105d;
        if (abstractC4069g != null) {
            return abstractC4069g;
        }
        n(3);
        throw null;
    }

    @Override // Za.P
    public final boolean f() {
        return true;
    }

    @Override // Za.AbstractC0671j
    public final AbstractC0685y g() {
        return bb.l.c(bb.k.f11888g, new String[0]);
    }

    @Override // Za.P
    public final List getParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        n(2);
        throw null;
    }

    @Override // Za.AbstractC0671j
    public final C3804T i() {
        C3804T c3804t = this.f35104c;
        if (c3804t != null) {
            return c3804t;
        }
        n(5);
        throw null;
    }

    @Override // Za.AbstractC0671j
    public final boolean k(InterfaceC3814i interfaceC3814i) {
        if (interfaceC3814i instanceof W) {
            La.c cVar = La.c.f5409a;
            W b8 = (W) interfaceC3814i;
            AbstractC4069g a3 = this.f35105d;
            Intrinsics.checkNotNullParameter(a3, "a");
            Intrinsics.checkNotNullParameter(b8, "b");
            if (cVar.d(a3, b8, true, La.a.f5404b)) {
                return true;
            }
        }
        return false;
    }

    @Override // Za.AbstractC0671j
    public final List l(List list) {
        if (list == null) {
            n(7);
            throw null;
        }
        List listF0 = this.f35105d.F0(list);
        if (listF0 != null) {
            return listF0;
        }
        n(8);
        throw null;
    }

    @Override // Za.AbstractC0671j
    public final void m(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            this.f35105d.G0(abstractC0685y);
        } else {
            n(6);
            throw null;
        }
    }

    public final String toString() {
        return this.f35105d.getName().f4115a;
    }
}
