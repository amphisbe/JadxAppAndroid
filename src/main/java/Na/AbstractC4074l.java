package na;

import ka.InterfaceC3817l;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4074l extends B.L implements InterfaceC3817l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ia.f f35120b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4074l(InterfaceC3861h interfaceC3861h, Ia.f fVar) {
        super(interfaceC3861h);
        if (interfaceC3861h == null) {
            t0(0);
            throw null;
        }
        if (fVar == null) {
            t0(1);
            throw null;
        }
        this.f35120b = fVar;
    }

    public static String D0(InterfaceC3817l interfaceC3817l) {
        try {
            String str = Ka.f.f4911c.w(interfaceC3817l) + "[" + interfaceC3817l.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(interfaceC3817l)) + "]";
            if (str != null) {
                return str;
            }
            t0(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC3817l.getClass().getSimpleName() + " " + interfaceC3817l.getName();
            if (str2 != null) {
                return str2;
            }
            t0(6);
            throw null;
        }
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 2 || i7 == 3 || i7 == 5 || i7 == 6) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i7 == 2) {
            objArr[1] = "getName";
        } else if (i7 == 3) {
            objArr[1] = "getOriginal";
        } else if (i7 == 5 || i7 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i7 != 2 && i7 != 3) {
            if (i7 == 4) {
                objArr[2] = "toString";
            } else if (i7 != 5 && i7 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i7 != 2 && i7 != 3 && i7 != 5 && i7 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public InterfaceC3817l a() {
        return this;
    }

    @Override // ka.InterfaceC3817l
    public final Ia.f getName() {
        Ia.f fVar = this.f35120b;
        if (fVar != null) {
            return fVar;
        }
        t0(2);
        throw null;
    }

    public String toString() {
        return D0(this);
    }
}
