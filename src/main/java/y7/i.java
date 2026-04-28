package y7;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f39787d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f39788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39790c;

    static {
        i iVar = new i();
        iVar.f39789b = false;
        iVar.f39790c = false;
        f39787d = iVar;
    }

    public final void a(boolean z3, boolean z7) {
        if ((z7 || z3) == (this.f39790c || this.f39789b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(c.f39776c.f39777a).iterator();
        while (it.hasNext()) {
            A7.a aVar = ((v7.i) it.next()).f38338e;
            boolean z10 = z7 || z3;
            if (aVar.f239b.get() != 0) {
                h.f39786a.a(aVar.f(), "setDeviceLockState", z10 ? "locked" : "unlocked");
            }
        }
    }
}
