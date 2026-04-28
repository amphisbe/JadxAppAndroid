package S7;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f7325d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f7326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7328c;

    static {
        h hVar = new h();
        hVar.f7327b = false;
        hVar.f7328c = false;
        f7325d = hVar;
    }

    public final void a(boolean z3, boolean z7) {
        if ((z7 || z3) == (this.f7328c || this.f7327b)) {
            return;
        }
        Iterator it = Collections.unmodifiableCollection(c.f7318c.f7319a).iterator();
        while (it.hasNext()) {
            K7.a aVar = ((Q7.h) it.next()).f6745e;
            boolean z10 = z7 || z3;
            if (((E7.a) aVar.f4735e).get() != 0) {
                g.f7324a.a(aVar.g(), "setDeviceLockState", z10 ? "locked" : "unlocked");
            }
        }
    }
}
