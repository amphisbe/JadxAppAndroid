package B;

import H2.C0490c;
import Za.AbstractC0685y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import la.InterfaceC3854a;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes.dex */
public abstract class L implements Ba.n, H2.r, Ta.d, InterfaceC3854a, uc.a, y0.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f369a;

    public /* synthetic */ L(Object obj) {
        this.f369a = obj;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 1 || i7 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 2) ? 2 : 3];
        if (i7 == 1 || i7 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i7 == 1) {
            objArr[1] = "getType";
        } else if (i7 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i7 != 1 && i7 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void u0(int i7) {
        String str = i7 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 1 ? 3 : 2];
        if (i7 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i7 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i7 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i7 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public boolean A0() {
        y0.X currentTimeline = getCurrentTimeline();
        return !currentTimeline.o() && currentTimeline.m(h0(), (y0.W) this.f369a, 0L).f39017g;
    }

    public void B0(E2.h hVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f369a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(hVar);
        }
    }

    public abstract void C0(String[] strArr);

    @Override // Ba.n
    public Ba.m Z(Ia.b bVar) {
        return null;
    }

    @Override // Ba.n
    public void b0(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.f369a).add((String) obj);
        }
    }

    @Override // Ba.n
    public void c0(Na.f fVar) {
    }

    @Override // la.InterfaceC3854a
    public InterfaceC3861h getAnnotations() {
        InterfaceC3861h interfaceC3861h = (InterfaceC3861h) this.f369a;
        if (interfaceC3861h != null) {
            return interfaceC3861h;
        }
        u0(1);
        throw null;
    }

    @Override // Ta.d
    public AbstractC0685y getType() {
        AbstractC0685y abstractC0685y = (AbstractC0685y) this.f369a;
        if (abstractC0685y != null) {
            return abstractC0685y;
        }
        t0(1);
        throw null;
    }

    @Override // Ba.n
    public void i() {
        C0((String[]) ((ArrayList) this.f369a).toArray(new String[0]));
    }

    @Override // Ba.n
    public void m0(Ia.b bVar, Ia.f fVar) {
    }

    @Override // H2.r
    public H2.q q0(H2.w wVar) {
        return new C0490c((H2.z) this.f369a, 2);
    }

    public abstract void v0(Y1.h hVar);

    public abstract String w0();

    public boolean x0() {
        int iE;
        y0.X currentTimeline = getCurrentTimeline();
        if (currentTimeline.o()) {
            iE = -1;
        } else {
            int iH0 = h0();
            getRepeatMode();
            getShuffleModeEnabled();
            iE = currentTimeline.e(iH0, 0, false);
        }
        return iE != -1;
    }

    public boolean y0() {
        int iK;
        y0.X currentTimeline = getCurrentTimeline();
        if (currentTimeline.o()) {
            iK = -1;
        } else {
            int iH0 = h0();
            getRepeatMode();
            getShuffleModeEnabled();
            iK = currentTimeline.k(iH0, 0, false);
        }
        return iK != -1;
    }

    public boolean z0() {
        y0.X currentTimeline = getCurrentTimeline();
        return !currentTimeline.o() && currentTimeline.m(h0(), (y0.W) this.f369a, 0L).a();
    }

    public L(InterfaceC3861h interfaceC3861h) {
        if (interfaceC3861h != null) {
            this.f369a = interfaceC3861h;
        } else {
            u0(0);
            throw null;
        }
    }

    public L(AbstractC0685y abstractC0685y) {
        if (abstractC0685y != null) {
            this.f369a = abstractC0685y;
        } else {
            t0(0);
            throw null;
        }
    }

    public L(int i7) {
        switch (i7) {
            case 2:
                char[] cArr = X2.m.f8308a;
                this.f369a = new ArrayDeque(20);
                break;
            case 9:
                this.f369a = new y0.W();
                break;
            default:
                this.f369a = new ArrayList();
                break;
        }
    }
}
