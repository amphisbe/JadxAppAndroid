package u2;

import J9.A;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import n7.C4040b;
import o2.InterfaceC4102e;

/* JADX INFO: loaded from: classes.dex */
public final class l implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f37778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC4102e f37779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f37780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f37781e;

    public l(f2.k kVar, Context context, boolean z3) {
        InterfaceC4102e c4040b;
        this.f37777a = context;
        this.f37778b = new WeakReference(kVar);
        if (z3) {
            kVar.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) C.h.getSystemService(context, ConnectivityManager.class);
            if (connectivityManager == null || C.h.checkSelfPermission(context, com.kuaishou.weapon.p0.g.f21391b) != 0) {
                c4040b = new C4040b();
            } else {
                try {
                    c4040b = new a2.f(connectivityManager, this);
                } catch (Exception unused) {
                    c4040b = new C4040b();
                }
            }
        } else {
            c4040b = new C4040b();
        }
        this.f37779c = c4040b;
        this.f37780d = c4040b.c();
        this.f37781e = new AtomicBoolean(false);
    }

    public final void a() {
        if (this.f37781e.getAndSet(true)) {
            return;
        }
        this.f37777a.unregisterComponentCallbacks(this);
        this.f37779c.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (((f2.k) this.f37778b.get()) == null) {
            a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
        A a3;
        f2.k kVar = (f2.k) this.f37778b.get();
        if (kVar != null) {
            n2.d dVar = (n2.d) kVar.f31768c.getValue();
            if (dVar != null) {
                dVar.f34881a.a(i7);
                dVar.f34882b.a(i7);
            }
            a3 = A.f4453a;
        } else {
            a3 = null;
        }
        if (a3 == null) {
            a();
        }
    }
}
