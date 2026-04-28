package na;

import Za.AbstractC0685y;
import Za.f0;
import java.util.List;
import ka.C3802Q;
import ka.C3804T;
import ka.InterfaceC3803S;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import ka.InterfaceC3819n;
import ka.W;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4069g extends AbstractC4075m implements W {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f35106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ya.i f35109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ya.i f35110i;
    public final Ya.l j;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC4069g(Ya.o oVar, InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, Ia.f fVar, f0 f0Var, boolean z3, int i7, C3804T c3804t) {
        C3802Q c3802q = InterfaceC3803S.f33984a;
        if (oVar == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3817l == null) {
            t0(1);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(2);
            throw null;
        }
        if (fVar == null) {
            t0(3);
            throw null;
        }
        if (f0Var == null) {
            t0(4);
            throw null;
        }
        if (c3804t == null) {
            t0(6);
            throw null;
        }
        super(interfaceC3817l, interfaceC3861h, fVar, c3802q);
        this.f35106e = f0Var;
        this.f35107f = z3;
        this.f35108g = i7;
        Xa.q qVar = new Xa.q(this, oVar, c3804t);
        Ya.l lVar = (Ya.l) oVar;
        this.f35109h = new Ya.i(lVar, qVar);
        this.f35110i = new Ya.i(lVar, new Va.A(this, fVar, 11));
        this.j = lVar;
    }

    public static /* synthetic */ void t0(int i7) {
        String str;
        int i9;
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i7) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i7) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // ka.W
    public final Ya.o A() {
        Ya.l lVar = this.j;
        if (lVar != null) {
            return lVar;
        }
        t0(14);
        throw null;
    }

    @Override // na.AbstractC4075m
    /* JADX INFO: renamed from: E0 */
    public final InterfaceC3818m a() {
        return this;
    }

    @Override // ka.W
    public final boolean F() {
        return false;
    }

    public List F0(List list) {
        if (list == null) {
            t0(12);
            throw null;
        }
        if (list != null) {
            return list;
        }
        t0(13);
        throw null;
    }

    public abstract void G0(AbstractC0685y abstractC0685y);

    public abstract List H0();

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        StringBuilder builder = (StringBuilder) obj;
        Intrinsics.checkNotNullParameter(this, "descriptor");
        Intrinsics.checkNotNullParameter(builder, "builder");
        ((Ka.i) ((A4.i) interfaceC3819n).f153b).b0(this, builder, true);
        return J9.A.f4453a;
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3814i a() {
        return this;
    }

    @Override // ka.InterfaceC3814i
    public final Za.B f() {
        Za.B b8 = (Za.B) this.f35110i.invoke();
        if (b8 != null) {
            return b8;
        }
        t0(10);
        throw null;
    }

    @Override // ka.W
    public final int getIndex() {
        return this.f35108g;
    }

    @Override // ka.W
    public final List getUpperBounds() {
        List listE = ((C4068f) l()).e();
        if (listE != null) {
            return listE;
        }
        t0(8);
        throw null;
    }

    @Override // ka.W
    public final f0 getVariance() {
        f0 f0Var = this.f35106e;
        if (f0Var != null) {
            return f0Var;
        }
        t0(7);
        throw null;
    }

    @Override // ka.InterfaceC3814i
    public final Za.P l() {
        Za.P p7 = (Za.P) this.f35109h.invoke();
        if (p7 != null) {
            return p7;
        }
        t0(9);
        throw null;
    }

    @Override // ka.W
    public final boolean n() {
        return this.f35107f;
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public final InterfaceC3817l a() {
        return this;
    }

    @Override // na.AbstractC4075m, na.AbstractC4074l, ka.InterfaceC3817l
    public final W a() {
        return this;
    }
}
