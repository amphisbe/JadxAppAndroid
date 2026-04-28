package n;

import android.view.View;
import m.InterfaceC3886k;
import m.MenuC3888m;

/* JADX INFO: renamed from: n.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3964g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3960e f34715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3968i f34716b;

    public RunnableC3964g(C3968i c3968i, C3960e c3960e) {
        this.f34716b = c3968i;
        this.f34715a = c3960e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3886k interfaceC3886k;
        C3968i c3968i = this.f34716b;
        MenuC3888m menuC3888m = c3968i.f34722c;
        if (menuC3888m != null && (interfaceC3886k = menuC3888m.f34371e) != null) {
            interfaceC3886k.e(menuC3888m);
        }
        View view = (View) c3968i.f34727h;
        if (view != null && view.getWindowToken() != null) {
            C3960e c3960e = this.f34715a;
            if (c3960e.b()) {
                c3968i.f34736s = c3960e;
            } else if (c3960e.f34436e != null) {
                c3960e.d(0, 0, false, false);
                c3968i.f34736s = c3960e;
            }
        }
        c3968i.f34738u = null;
    }
}
