package H2;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayDeque f3764b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3765a;

    static {
        char[] cArr = X2.m.f8308a;
        f3764b = new ArrayDeque(0);
    }

    public static o a(Object obj) {
        o oVar;
        ArrayDeque arrayDeque = f3764b;
        synchronized (arrayDeque) {
            oVar = (o) arrayDeque.poll();
        }
        if (oVar == null) {
            oVar = new o();
        }
        oVar.f3765a = obj;
        return oVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        oVar.getClass();
        return this.f3765a.equals(oVar.f3765a);
    }

    public final int hashCode() {
        return this.f3765a.hashCode();
    }
}
