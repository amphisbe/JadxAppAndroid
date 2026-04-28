package I7;

import G7.j;
import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f4081e = new b(0);

    @Override // I7.e
    public final void a(boolean z3) {
        Iterator it = Collections.unmodifiableCollection(c.f4082c.f4083a).iterator();
        while (it.hasNext()) {
            K7.a aVar = ((j) it.next()).f3300e;
            if (((E7.a) aVar.f4735e).get() != 0) {
                g.f4091a.a(aVar.g(), "setState", z3 ? "foregrounded" : "backgrounded", aVar.f4732b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I7.e
    public final boolean e() {
        Iterator it = Collections.unmodifiableCollection(c.f4082c.f4084b).iterator();
        while (it.hasNext()) {
            View view = (View) ((j) it.next()).f3299d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
