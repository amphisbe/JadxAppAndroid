package M;

import android.view.MenuItem;
import androidx.fragment.app.C0750a0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: M.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0584q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f5549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f5550b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5551c = new HashMap();

    public C0584q(Runnable runnable) {
        this.f5549a = runnable;
    }

    public final boolean a(MenuItem menuItem) {
        Iterator it = this.f5550b.iterator();
        while (it.hasNext()) {
            if (((C0750a0) ((InterfaceC0585s) it.next())).f9990a.p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void b(InterfaceC0585s interfaceC0585s) {
        this.f5550b.remove(interfaceC0585s);
        C0582p c0582p = (C0582p) this.f5551c.remove(interfaceC0585s);
        if (c0582p != null) {
            c0582p.f5547a.removeObserver(c0582p.f5548b);
            c0582p.f5548b = null;
        }
        this.f5549a.run();
    }
}
