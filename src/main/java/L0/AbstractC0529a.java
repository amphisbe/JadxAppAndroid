package L0;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import y0.C4663z;

/* JADX INFO: renamed from: L0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0529a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5142a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f5143b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0.d f5144c = new I0.d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I0.d f5145d = new I0.d(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Looper f5146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y0.X f5147f;

    public abstract InterfaceC0548u a(C0549v c0549v, O0.c cVar, long j);

    public final void b(InterfaceC0550w interfaceC0550w) {
        HashSet hashSet = this.f5143b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC0550w);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        c();
    }

    public void c() {
    }

    public final void d(InterfaceC0550w interfaceC0550w) {
        this.f5146e.getClass();
        HashSet hashSet = this.f5143b;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(interfaceC0550w);
        if (zIsEmpty) {
            e();
        }
    }

    public void e() {
    }

    public abstract C4663z f();

    public abstract void g();

    public final void h(InterfaceC0550w interfaceC0550w, O0.e eVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f5146e;
        A0.b.e(looper == null || looper == looperMyLooper);
        y0.X x3 = this.f5147f;
        this.f5142a.add(interfaceC0550w);
        if (this.f5146e == null) {
            this.f5146e = looperMyLooper;
            this.f5143b.add(interfaceC0550w);
            i(eVar);
        } else if (x3 != null) {
            d(interfaceC0550w);
            interfaceC0550w.a(this, x3);
        }
    }

    public abstract void i(O0.e eVar);

    public final void j(y0.X x3) {
        this.f5147f = x3;
        Iterator it = this.f5142a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0550w) it.next()).a(this, x3);
        }
    }

    public abstract void k(InterfaceC0548u interfaceC0548u);

    public final void l(InterfaceC0550w interfaceC0550w) {
        ArrayList arrayList = this.f5142a;
        arrayList.remove(interfaceC0550w);
        if (!arrayList.isEmpty()) {
            b(interfaceC0550w);
            return;
        }
        this.f5146e = null;
        this.f5147f = null;
        this.f5143b.clear();
        m();
    }

    public abstract void m();

    public final void n(I0.e eVar) {
        CopyOnWriteArrayList<I0.c> copyOnWriteArrayList = this.f5145d.f3885c;
        for (I0.c cVar : copyOnWriteArrayList) {
            if (cVar.f3882a == eVar) {
                copyOnWriteArrayList.remove(cVar);
            }
        }
    }

    public final void o(A a3) {
        CopyOnWriteArrayList<z> copyOnWriteArrayList = this.f5144c.f3885c;
        for (z zVar : copyOnWriteArrayList) {
            if (zVar.f5231b == a3) {
                copyOnWriteArrayList.remove(zVar);
            }
        }
    }
}
