package na;

import ka.InterfaceC3803S;
import ka.InterfaceC3817l;

/* JADX INFO: renamed from: na.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4071i extends AbstractC4064b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC3817l f35112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3803S f35113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4071i(Ya.o oVar, InterfaceC3817l interfaceC3817l, Ia.f fVar, InterfaceC3803S interfaceC3803S) {
        super(oVar, fVar);
        if (oVar == null) {
            D(0);
            throw null;
        }
        if (interfaceC3817l == null) {
            D(1);
            throw null;
        }
        if (fVar == null) {
            D(2);
            throw null;
        }
        this.f35112e = interfaceC3817l;
        this.f35113f = interfaceC3803S;
    }

    public static /* synthetic */ void D(int i7) {
        String str = (i7 == 4 || i7 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 4 || i7 == 5) ? 2 : 3];
        if (i7 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i7 == 2) {
            objArr[0] = "name";
        } else if (i7 == 3) {
            objArr[0] = "source";
        } else if (i7 == 4 || i7 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i7 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i7 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i7 != 4 && i7 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 4 && i7 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ka.InterfaceC3817l
    public final InterfaceC3817l d() {
        InterfaceC3817l interfaceC3817l = this.f35112e;
        if (interfaceC3817l != null) {
            return interfaceC3817l;
        }
        D(4);
        throw null;
    }

    @Override // ka.InterfaceC3818m
    public final InterfaceC3803S getSource() {
        InterfaceC3803S interfaceC3803S = this.f35113f;
        if (interfaceC3803S != null) {
            return interfaceC3803S;
        }
        D(5);
        throw null;
    }

    public boolean isExternal() {
        return false;
    }
}
