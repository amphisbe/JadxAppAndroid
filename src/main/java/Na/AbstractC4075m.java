package na;

import ka.InterfaceC3803S;
import ka.InterfaceC3817l;
import ka.InterfaceC3818m;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4075m extends AbstractC4074l implements InterfaceC3818m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3817l f35121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3803S f35122d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4075m(InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, Ia.f fVar, InterfaceC3803S interfaceC3803S) {
        super(interfaceC3861h, fVar);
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
        if (interfaceC3803S == null) {
            t0(3);
            throw null;
        }
        this.f35121c = interfaceC3817l;
        this.f35122d = interfaceC3803S;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 4 || i7 == 5 || i7 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 4 || i7 == 5 || i7 == 6) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i7 == 4) {
            objArr[1] = "getOriginal";
        } else if (i7 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i7 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i7 != 4 && i7 != 5 && i7 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 4 && i7 != 5 && i7 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // na.AbstractC4074l, ka.InterfaceC3817l
    /* JADX INFO: renamed from: E0 */
    public InterfaceC3818m a() {
        return this;
    }

    public InterfaceC3817l d() {
        InterfaceC3817l interfaceC3817l = this.f35121c;
        if (interfaceC3817l != null) {
            return interfaceC3817l;
        }
        t0(5);
        throw null;
    }

    public InterfaceC3803S getSource() {
        InterfaceC3803S interfaceC3803S = this.f35122d;
        if (interfaceC3803S != null) {
            return interfaceC3803S;
        }
        t0(6);
        throw null;
    }
}
