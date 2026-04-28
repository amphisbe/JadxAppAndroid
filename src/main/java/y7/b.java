package y7;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends I7.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f39775e = new b(2);

    @Override // I7.e
    public final void a(boolean z3) {
        Iterator it = Collections.unmodifiableCollection(c.f39776c.f39777a).iterator();
        while (it.hasNext()) {
            A7.a aVar = ((v7.i) it.next()).f38338e;
            if (aVar.f239b.get() != 0) {
                h.f39786a.a(aVar.f(), "setState", z3 ? "foregrounded" : "backgrounded", aVar.f238a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I7.e
    public final boolean e() {
        Iterator it = Collections.unmodifiableCollection(c.f39776c.f39778b).iterator();
        while (it.hasNext()) {
            View view = (View) ((v7.i) it.next()).f38337d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
