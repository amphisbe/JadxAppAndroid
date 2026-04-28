package na;

import Za.f0;
import ka.C3804T;
import ka.InterfaceC3817l;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: na.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4065c extends AbstractC4069g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4065c(Ya.o oVar, InterfaceC3817l interfaceC3817l, InterfaceC3861h interfaceC3861h, Ia.f fVar, f0 f0Var, boolean z3, int i7, C3804T c3804t) {
        super(oVar, interfaceC3817l, interfaceC3861h, fVar, f0Var, z3, i7, c3804t);
        if (oVar == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3817l == null) {
            t0(1);
            throw null;
        }
        if (c3804t != null) {
        } else {
            t0(6);
            throw null;
        }
    }

    public static /* synthetic */ void t0(int i7) {
        Object[] objArr = new Object[3];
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
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // na.AbstractC4074l
    public final String toString() {
        String str = "";
        String str2 = this.f35107f ? "reified " : "";
        if (getVariance() != f0.f8984c) {
            str = getVariance() + " ";
        }
        return str2 + str + getName();
    }
}
