package T1;

import R0.G;
import S1.c;
import S1.l;
import a2.f;
import a2.j;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.r;
import b2.AbstractC0843h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c, W1.b, S1.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7429i = r.e("GreedyScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f7431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W1.c f7432c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7435f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f7437h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f7433d = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7436g = new Object();

    public b(Context context, androidx.work.b bVar, f fVar, l lVar) {
        this.f7430a = context;
        this.f7431b = lVar;
        this.f7432c = new W1.c(context, fVar, this);
        this.f7434e = new a(this, bVar.f10361e);
    }

    @Override // S1.c
    public final void a(String str) {
        Runnable runnable;
        Boolean bool = this.f7437h;
        l lVar = this.f7431b;
        if (bool == null) {
            this.f7437h = Boolean.valueOf(AbstractC0843h.a(this.f7430a, lVar.f7214b));
        }
        boolean zBooleanValue = this.f7437h.booleanValue();
        String str2 = f7429i;
        if (!zBooleanValue) {
            r.c().d(str2, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        if (!this.f7435f) {
            lVar.f7218f.a(this);
            this.f7435f = true;
        }
        r.c().a(str2, Z1.a.l("Cancelling work ID ", str), new Throwable[0]);
        a aVar = this.f7434e;
        if (aVar != null && (runnable = (Runnable) aVar.f7428c.remove(str)) != null) {
            ((Handler) aVar.f7427b.f6803b).removeCallbacks(runnable);
        }
        lVar.g(str);
    }

    @Override // W1.b
    public final void b(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            r.c().a(f7429i, Z1.a.l("Constraints not met: Cancelling work ID ", str), new Throwable[0]);
            this.f7431b.g(str);
        }
    }

    @Override // S1.c
    public final void c(j... jVarArr) {
        if (this.f7437h == null) {
            this.f7437h = Boolean.valueOf(AbstractC0843h.a(this.f7430a, this.f7431b.f7214b));
        }
        if (!this.f7437h.booleanValue()) {
            r.c().d(f7429i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        if (!this.f7435f) {
            this.f7431b.f7218f.a(this);
            this.f7435f = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (j jVar : jVarArr) {
            long jA = jVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jVar.f9085b == 1) {
                if (jCurrentTimeMillis < jA) {
                    a aVar = this.f7434e;
                    if (aVar != null) {
                        HashMap map = aVar.f7428c;
                        Runnable runnable = (Runnable) map.remove(jVar.f9084a);
                        G g10 = aVar.f7427b;
                        if (runnable != null) {
                            ((Handler) g10.f6803b).removeCallbacks(runnable);
                        }
                        j6.b bVar = new j6.b(6, aVar, jVar, false);
                        map.put(jVar.f9084a, bVar);
                        ((Handler) g10.f6803b).postDelayed(bVar, jVar.a() - System.currentTimeMillis());
                    }
                } else if (jVar.b()) {
                    androidx.work.c cVar = jVar.j;
                    if (cVar.f10368c) {
                        r.c().a(f7429i, "Ignoring WorkSpec " + jVar + ", Requires device idle.", new Throwable[0]);
                    } else if (cVar.f10373h.f10376a.size() > 0) {
                        r.c().a(f7429i, "Ignoring WorkSpec " + jVar + ", Requires ContentUri triggers.", new Throwable[0]);
                    } else {
                        hashSet.add(jVar);
                        hashSet2.add(jVar.f9084a);
                    }
                } else {
                    r.c().a(f7429i, Z1.a.l("Starting work for ", jVar.f9084a), new Throwable[0]);
                    this.f7431b.f(jVar.f9084a, null);
                }
            }
        }
        synchronized (this.f7436g) {
            try {
                if (!hashSet.isEmpty()) {
                    r.c().a(f7429i, "Starting tracking for [" + TextUtils.join(",", hashSet2) + "]", new Throwable[0]);
                    this.f7433d.addAll(hashSet);
                    this.f7432c.b(this.f7433d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // S1.c
    public final boolean d() {
        return false;
    }

    @Override // S1.a
    public final void e(String str, boolean z3) {
        synchronized (this.f7436g) {
            try {
                Iterator it = this.f7433d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    j jVar = (j) it.next();
                    if (jVar.f9084a.equals(str)) {
                        r.c().a(f7429i, "Stopping tracking for " + str, new Throwable[0]);
                        this.f7433d.remove(jVar);
                        this.f7432c.b(this.f7433d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // W1.b
    public final void f(List list) {
        for (String str : (ArrayList) list) {
            r.c().a(f7429i, Z1.a.l("Constraints met: Scheduling work ID ", str), new Throwable[0]);
            this.f7431b.f(str, null);
        }
    }
}
