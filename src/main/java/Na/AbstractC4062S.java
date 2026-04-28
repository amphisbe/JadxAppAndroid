package na;

import Za.AbstractC0685y;
import java.util.Collections;
import java.util.List;
import ka.InterfaceC3803S;
import ka.InterfaceC3817l;
import ka.Z;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.S, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4062S extends AbstractC4075m implements Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC0685y f35092e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4062S(InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, Ia.f fVar, AbstractC0685y abstractC0685y, InterfaceC3803S interfaceC3803S) {
        super(interfaceC3817l, interfaceC3861h, fVar, interfaceC3803S);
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
        this.f35092e = abstractC0685y;
    }

    public static /* synthetic */ void t0(int i7) {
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
                i9 = 2;
                break;
            default:
                i9 = 3;
                break;
        }
        Object[] objArr = new Object[i9];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i7) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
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
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public C4082t C() {
        return null;
    }

    @Override // ka.InterfaceC3807b
    public boolean U() {
        return false;
    }

    public AbstractC0685y getReturnType() {
        AbstractC0685y type = getType();
        if (type != null) {
            return type;
        }
        t0(10);
        throw null;
    }

    @Override // B.L, Ta.d
    public final AbstractC0685y getType() {
        AbstractC0685y abstractC0685y = this.f35092e;
        if (abstractC0685y != null) {
            return abstractC0685y;
        }
        t0(4);
        throw null;
    }

    public List getTypeParameters() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        t0(8);
        throw null;
    }

    @Override // ka.InterfaceC3807b
    public final List w() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        t0(6);
        throw null;
    }

    public C4082t z() {
        return null;
    }
}
