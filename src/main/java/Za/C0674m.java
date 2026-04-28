package Za;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ka.C3804T;
import ka.InterfaceC3811f;
import na.AbstractC4087y;

/* JADX INFO: renamed from: Za.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0674m extends AbstractC0663b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC4087y f9002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f9003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Collection f9004e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0674m(AbstractC4087y abstractC4087y, List list, Collection collection, Ya.o oVar) {
        super(oVar);
        if (list == null) {
            n(1);
            throw null;
        }
        if (collection == null) {
            n(2);
            throw null;
        }
        if (oVar == null) {
            n(3);
            throw null;
        }
        this.f9002c = abstractC4087y;
        this.f9003d = Collections.unmodifiableList(new ArrayList(list));
        this.f9004e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void n(int i7) {
        String str = (i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 4 || i7 == 5 || i7 == 6 || i7 == 7) ? 2 : 3];
        switch (i7) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i7 == 4) {
            objArr[1] = "getParameters";
        } else if (i7 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i7 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i7 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Za.AbstractC0671j
    public final Collection b() {
        Collection collection = this.f9004e;
        if (collection != null) {
            return collection;
        }
        n(6);
        throw null;
    }

    @Override // Za.P
    public final boolean f() {
        return true;
    }

    @Override // Za.P
    public final List getParameters() {
        List list = this.f9003d;
        if (list != null) {
            return list;
        }
        n(4);
        throw null;
    }

    @Override // Za.AbstractC0671j
    public final C3804T i() {
        return C3804T.f33986c;
    }

    @Override // Za.AbstractC0663b
    /* JADX INFO: renamed from: o */
    public final InterfaceC3811f d() {
        AbstractC4087y abstractC4087y = this.f9002c;
        if (abstractC4087y != null) {
            return abstractC4087y;
        }
        n(5);
        throw null;
    }

    public final String toString() {
        String str = La.e.g(this.f9002c).f4111a;
        if (str != null) {
            return str;
        }
        Ia.e.a(4);
        throw null;
    }
}
