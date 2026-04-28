package S7;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends I7.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f7317e = new b(1);

    @Override // I7.e
    public final void a(boolean z3) {
        Iterator it = Collections.unmodifiableCollection(c.f7318c.f7319a).iterator();
        while (it.hasNext()) {
            K7.a aVar = ((Q7.h) it.next()).f6745e;
            if (((E7.a) aVar.f4735e).get() != 0) {
                g.f7324a.a(aVar.g(), "setState", z3 ? "foregrounded" : "backgrounded", aVar.f4732b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I7.e
    public final boolean e() {
        Iterator it = Collections.unmodifiableCollection(c.f7318c.f7320b).iterator();
        while (it.hasNext()) {
            View view = (View) ((Q7.h) it.next()).f6744d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
