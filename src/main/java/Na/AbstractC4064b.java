package na;

import Za.X;
import Za.Z;
import ab.C0716f;
import java.util.Collections;
import java.util.List;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import ka.InterfaceC3819n;

/* JADX INFO: renamed from: na.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4064b extends AbstractC4087y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.f f35095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ya.i f35096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ya.i f35097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ya.i f35098d;

    public AbstractC4064b(Ya.o oVar, Ia.f fVar) {
        if (oVar == null) {
            D(0);
            throw null;
        }
        if (fVar == null) {
            D(1);
            throw null;
        }
        this.f35095a = fVar;
        Ya.l lVar = (Ya.l) oVar;
        this.f35096b = new Ya.i(lVar, new C4063a(this, 0));
        this.f35097c = new Ya.i(lVar, new C4063a(this, 1));
        this.f35098d = new Ya.i(lVar, new C4063a(this, 2));
    }

    public static /* synthetic */ void D(int i7) {
        String str = (i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5 || i7 == 6 || i7 == 9 || i7 == 12 || i7 == 14 || i7 == 16 || i7 == 17 || i7 == 19 || i7 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5 || i7 == 6 || i7 == 9 || i7 == 12 || i7 == 14 || i7 == 16 || i7 == 17 || i7 == 19 || i7 == 20) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i7 == 2) {
            objArr[1] = "getName";
        } else if (i7 == 3) {
            objArr[1] = "getOriginal";
        } else if (i7 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i7 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i7 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i7 == 9 || i7 == 12 || i7 == 14 || i7 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i7 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i7 == 19) {
            objArr[1] = "substitute";
        } else if (i7 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i7) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3 && i7 != 4 && i7 != 5 && i7 != 6 && i7 != 9 && i7 != 12 && i7 != 14 && i7 != 16 && i7 != 17 && i7 != 19 && i7 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ka.InterfaceC3811f
    public Sa.o H() {
        Sa.o oVar = (Sa.o) this.f35097c.invoke();
        if (oVar != null) {
            return oVar;
        }
        D(4);
        throw null;
    }

    @Override // ka.InterfaceC3817l
    public final Object J(InterfaceC3819n interfaceC3819n, Object obj) {
        return ((A4.i) interfaceC3819n).y(this, (StringBuilder) obj);
    }

    @Override // ka.InterfaceC3811f
    public Sa.o K() {
        Pa.e.i(La.e.d(this));
        Sa.o oVarK = k(C0716f.f9138a);
        if (oVarK != null) {
            return oVarK;
        }
        D(17);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public List M() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        D(6);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final Sa.o P(X x3) {
        Pa.e.i(La.e.d(this));
        Sa.o oVarI = i(x3, C0716f.f9138a);
        if (oVarI != null) {
            return oVarI;
        }
        D(16);
        throw null;
    }

    @Override // ka.InterfaceC3805U
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public InterfaceC3811f b(Z z3) {
        if (z3 != null) {
            return z3.f8962a.f() ? this : new C4086x(this, z3);
        }
        D(18);
        throw null;
    }

    @Override // na.AbstractC4087y, ka.InterfaceC3811f, ka.InterfaceC3817l
    public final InterfaceC3814i a() {
        return this;
    }

    @Override // ka.InterfaceC3811f, ka.InterfaceC3814i
    public final Za.B f() {
        Za.B b8 = (Za.B) this.f35096b.invoke();
        if (b8 != null) {
            return b8;
        }
        D(20);
        throw null;
    }

    @Override // ka.InterfaceC3817l
    public final Ia.f getName() {
        Ia.f fVar = this.f35095a;
        if (fVar != null) {
            return fVar;
        }
        D(2);
        throw null;
    }

    @Override // na.AbstractC4087y
    public Sa.o i(X x3, C0716f c0716f) {
        if (!x3.f()) {
            return new Sa.t(k(c0716f), Z.e(x3));
        }
        Sa.o oVarK = k(c0716f);
        if (oVarK != null) {
            return oVarK;
        }
        D(12);
        throw null;
    }

    @Override // ka.InterfaceC3811f
    public final C4082t s0() {
        C4082t c4082t = (C4082t) this.f35098d.invoke();
        if (c4082t != null) {
            return c4082t;
        }
        D(5);
        throw null;
    }

    @Override // na.AbstractC4087y, ka.InterfaceC3817l
    public final InterfaceC3817l a() {
        return this;
    }

    @Override // na.AbstractC4087y, ka.InterfaceC3811f, ka.InterfaceC3817l
    public final InterfaceC3811f a() {
        return this;
    }
}
