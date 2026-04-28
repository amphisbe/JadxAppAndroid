package X1;

import a2.j;
import androidx.work.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8281a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y1.d f8283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W1.c f8284d;

    public b(Y1.d dVar) {
        this.f8283c = dVar;
    }

    public abstract boolean a(j jVar);

    public abstract boolean b(Object obj);

    public final void c(Collection collection) {
        this.f8281a.clear();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (a(jVar)) {
                this.f8281a.add(jVar.f9084a);
            }
        }
        if (this.f8281a.isEmpty()) {
            this.f8283c.b(this);
        } else {
            Y1.d dVar = this.f8283c;
            synchronized (dVar.f8606c) {
                try {
                    if (dVar.f8607d.add(this)) {
                        if (dVar.f8607d.size() == 1) {
                            dVar.f8608e = dVar.a();
                            r.c().a(Y1.d.f8603f, String.format("%s: initial state = %s", dVar.getClass().getSimpleName(), dVar.f8608e), new Throwable[0]);
                            dVar.d();
                        }
                        Object obj = dVar.f8608e;
                        this.f8282b = obj;
                        d(this.f8284d, obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(this.f8284d, this.f8282b);
    }

    public final void d(W1.c cVar, Object obj) {
        if (this.f8281a.isEmpty() || cVar == null) {
            return;
        }
        if (obj == null || b(obj)) {
            ArrayList arrayList = this.f8281a;
            synchronized (cVar.f8084c) {
                W1.b bVar = cVar.f8082a;
                if (bVar != null) {
                    bVar.b(arrayList);
                }
            }
            return;
        }
        ArrayList<String> arrayList2 = this.f8281a;
        synchronized (cVar.f8084c) {
            try {
                ArrayList arrayList3 = new ArrayList();
                for (String str : arrayList2) {
                    if (cVar.a(str)) {
                        r.c().a(W1.c.f8081d, "Constraints met for " + str, new Throwable[0]);
                        arrayList3.add(str);
                    }
                }
                W1.b bVar2 = cVar.f8082a;
                if (bVar2 != null) {
                    bVar2.f(arrayList3);
                }
            } finally {
            }
        }
    }
}
