package W1;

import X1.d;
import Y1.f;
import Y1.g;
import Y1.h;
import android.content.Context;
import androidx.work.r;
import d2.InterfaceC3299a;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f8081d = r.e("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b[] f8083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8084c;

    public c(Context context, InterfaceC3299a interfaceC3299a, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f8082a = bVar;
        this.f8083b = new X1.b[]{new X1.a((Y1.a) h.w(applicationContext, interfaceC3299a).f8618b, 0), new X1.a((Y1.b) h.w(applicationContext, interfaceC3299a).f8619c, 1), new X1.a((g) h.w(applicationContext, interfaceC3299a).f8621e, 4), new X1.a((f) h.w(applicationContext, interfaceC3299a).f8620d, 2), new X1.a((f) h.w(applicationContext, interfaceC3299a).f8620d, 3), new d((f) h.w(applicationContext, interfaceC3299a).f8620d), new X1.c((f) h.w(applicationContext, interfaceC3299a).f8620d)};
        this.f8084c = new Object();
    }

    public final boolean a(String str) {
        synchronized (this.f8084c) {
            try {
                for (X1.b bVar : this.f8083b) {
                    Object obj = bVar.f8282b;
                    if (obj != null && bVar.b(obj) && bVar.f8281a.contains(str)) {
                        r.c().a(f8081d, "Work " + str + " constrained by " + bVar.getClass().getSimpleName(), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Collection collection) {
        synchronized (this.f8084c) {
            try {
                for (X1.b bVar : this.f8083b) {
                    if (bVar.f8284d != null) {
                        bVar.f8284d = null;
                        bVar.d(null, bVar.f8282b);
                    }
                }
                for (X1.b bVar2 : this.f8083b) {
                    bVar2.c(collection);
                }
                for (X1.b bVar3 : this.f8083b) {
                    if (bVar3.f8284d != this) {
                        bVar3.f8284d = this;
                        bVar3.d(this, bVar3.f8282b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f8084c) {
            try {
                for (X1.b bVar : this.f8083b) {
                    ArrayList arrayList = bVar.f8281a;
                    if (!arrayList.isEmpty()) {
                        arrayList.clear();
                        bVar.f8283c.b(bVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
