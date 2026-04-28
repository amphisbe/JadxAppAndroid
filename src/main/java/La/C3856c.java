package la;

import Za.AbstractC0685y;
import Za.B;
import java.util.Map;
import ka.InterfaceC3803S;
import ka.InterfaceC3811f;

/* JADX INFO: renamed from: la.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3856c implements InterfaceC3855b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f34162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f34163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3803S f34164c;

    public C3856c(B b8, Map map, InterfaceC3803S interfaceC3803S) {
        if (b8 == null) {
            c(0);
            throw null;
        }
        if (map == null) {
            c(1);
            throw null;
        }
        this.f34162a = b8;
        this.f34163b = map;
        this.f34164c = interfaceC3803S;
    }

    public static /* synthetic */ void c(int i7) {
        String str = (i7 == 3 || i7 == 4 || i7 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 3 || i7 == 4 || i7 == 5) ? 2 : 3];
        if (i7 == 1) {
            objArr[0] = "valueArguments";
        } else if (i7 == 2) {
            objArr[0] = "source";
        } else if (i7 == 3 || i7 == 4 || i7 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i7 == 3) {
            objArr[1] = "getType";
        } else if (i7 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i7 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i7 != 3 && i7 != 4 && i7 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 3 && i7 != 4 && i7 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // la.InterfaceC3855b
    public final Map a() {
        Map map = this.f34163b;
        if (map != null) {
            return map;
        }
        c(4);
        throw null;
    }

    @Override // la.InterfaceC3855b
    public final Ia.c b() {
        InterfaceC3811f interfaceC3811fD = Pa.e.d(this);
        if (interfaceC3811fD == null) {
            return null;
        }
        if (bb.l.f(interfaceC3811fD)) {
            interfaceC3811fD = null;
        }
        if (interfaceC3811fD != null) {
            return Pa.e.c(interfaceC3811fD);
        }
        return null;
    }

    @Override // la.InterfaceC3855b
    public final InterfaceC3803S getSource() {
        InterfaceC3803S interfaceC3803S = this.f34164c;
        if (interfaceC3803S != null) {
            return interfaceC3803S;
        }
        c(5);
        throw null;
    }

    @Override // la.InterfaceC3855b
    public final AbstractC0685y getType() {
        B b8 = this.f34162a;
        if (b8 != null) {
            return b8;
        }
        c(3);
        throw null;
    }

    public final String toString() {
        return Ka.f.f4909a.x(this, null);
    }
}
