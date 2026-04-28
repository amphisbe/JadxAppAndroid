package na;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import Za.f0;
import java.util.ArrayList;
import java.util.List;
import ka.C3804T;
import ka.InterfaceC3817l;
import la.C3859f;
import la.C3860g;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4059O extends AbstractC4069g {
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f35086l;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4059O(InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, boolean z3, f0 f0Var, Ia.f fVar, int i7, Ya.o oVar) {
        C3804T c3804t = C3804T.f33986c;
        if (interfaceC3817l == null) {
            t0(19);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(20);
            throw null;
        }
        if (f0Var == null) {
            t0(21);
            throw null;
        }
        if (fVar == null) {
            t0(22);
            throw null;
        }
        if (oVar == null) {
            t0(25);
            throw null;
        }
        super(oVar, interfaceC3817l, interfaceC3861h, fVar, f0Var, z3, i7, c3804t);
        this.k = new ArrayList(1);
        this.f35086l = false;
    }

    public static C4059O I0(InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, boolean z3, f0 f0Var, Ia.f fVar, int i7, Ya.o oVar) {
        if (interfaceC3817l == null) {
            t0(6);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(7);
            throw null;
        }
        if (f0Var == null) {
            t0(8);
            throw null;
        }
        if (fVar == null) {
            t0(9);
            throw null;
        }
        if (oVar != null) {
            return new C4059O(interfaceC3817l, interfaceC3861h, z3, f0Var, fVar, i7, oVar);
        }
        t0(11);
        throw null;
    }

    public static C4059O J0(AbstractC4064b abstractC4064b, f0 f0Var, Ia.f fVar, int i7, Ya.o oVar) {
        C3859f c3859f = C3860g.f34179a;
        if (abstractC4064b == null) {
            t0(0);
            throw null;
        }
        if (oVar == null) {
            t0(4);
            throw null;
        }
        C4059O c4059oI0 = I0(abstractC4064b, c3859f, false, f0Var, fVar, i7, oVar);
        Za.B bM = Pa.e.e(abstractC4064b).m();
        if (c4059oI0.f35086l) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + c4059oI0.K0());
        }
        if (!AbstractC0664c.k(bM)) {
            c4059oI0.k.add(bM);
        }
        if (!c4059oI0.f35086l) {
            c4059oI0.f35086l = true;
            return c4059oI0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + c4059oI0.K0());
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 5 || i7 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 5 || i7 == 28) ? 2 : 3];
        switch (i7) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i7 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i7 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i7) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 5 && i7 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // na.AbstractC4069g
    public final void G0(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            return;
        }
        t0(27);
        throw null;
    }

    @Override // na.AbstractC4069g
    public final List H0() {
        if (!this.f35086l) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + K0());
        }
        ArrayList arrayList = this.k;
        if (arrayList != null) {
            return arrayList;
        }
        t0(28);
        throw null;
    }

    public final String K0() {
        return getName() + " declared in " + La.e.g(d());
    }
}
