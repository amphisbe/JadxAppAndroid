package com.bumptech.glide;

import C1.p;
import F0.C0455b;
import Q2.m;
import Za.J;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ComponentCallbacks2, Q2.g {
    public static final T2.e k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f16602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f16603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q2.f f16604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0455b f16605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q2.k f16606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f16607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f16608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Q2.b f16609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f16610i;
    public final T2.e j;

    static {
        T2.e eVar = (T2.e) new T2.e().c(Bitmap.class);
        eVar.f7449n = true;
        k = eVar;
        ((T2.e) new T2.e().c(O2.b.class)).f7449n = true;
    }

    public k(b bVar, Q2.f fVar, Q2.k kVar, Context context) {
        T2.e eVar;
        C0455b c0455b = new C0455b(3);
        B8.c cVar = bVar.f16569g;
        this.f16607f = new m();
        p pVar = new p(this, 13);
        this.f16608g = pVar;
        this.f16602a = bVar;
        this.f16604c = fVar;
        this.f16606e = kVar;
        this.f16605d = c0455b;
        this.f16603b = context;
        Context applicationContext = context.getApplicationContext();
        J j = new J(3, this, c0455b);
        cVar.getClass();
        boolean z3 = C.h.checkSelfPermission(applicationContext, com.kuaishou.weapon.p0.g.f21391b) == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z3 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        Q2.b cVar2 = z3 ? new Q2.c(applicationContext, j) : new Q2.h();
        this.f16609h = cVar2;
        char[] cArr = X2.m.f8308a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            fVar.i(this);
        } else {
            X2.m.e().post(pVar);
        }
        fVar.i(cVar2);
        this.f16610i = new CopyOnWriteArrayList(bVar.f16565c.f16578e);
        f fVar2 = bVar.f16565c;
        synchronized (fVar2) {
            try {
                if (fVar2.j == null) {
                    fVar2.f16577d.getClass();
                    T2.e eVar2 = new T2.e();
                    eVar2.f7449n = true;
                    fVar2.j = eVar2;
                }
                eVar = fVar2.j;
            } finally {
            }
        }
        synchronized (this) {
            T2.e eVar3 = (T2.e) eVar.clone();
            if (eVar3.f7449n && !eVar3.f7450o) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            eVar3.f7450o = true;
            eVar3.f7449n = true;
            this.j = eVar3;
        }
        synchronized (bVar.f16570h) {
            try {
                if (bVar.f16570h.contains(this)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                bVar.f16570h.add(this);
            } finally {
            }
        }
    }

    public final void i(U2.c cVar) {
        if (cVar == null) {
            return;
        }
        boolean zL = l(cVar);
        T2.c cVarC = cVar.c();
        if (zL) {
            return;
        }
        b bVar = this.f16602a;
        synchronized (bVar.f16570h) {
            try {
                Iterator it = bVar.f16570h.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((k) it.next()).l(cVar)) {
                        }
                    } else if (cVarC != null) {
                        cVar.e(null);
                        cVarC.clear();
                    }
                }
            } finally {
            }
        }
    }

    public final synchronized void j() {
        C0455b c0455b = this.f16605d;
        c0455b.f2749b = true;
        for (T2.c cVar : X2.m.d((Set) c0455b.f2750c)) {
            if (cVar.isRunning()) {
                cVar.pause();
                ((ArrayList) c0455b.f2751d).add(cVar);
            }
        }
    }

    public final synchronized void k() {
        C0455b c0455b = this.f16605d;
        c0455b.f2749b = false;
        for (T2.c cVar : X2.m.d((Set) c0455b.f2750c)) {
            if (!cVar.g() && !cVar.isRunning()) {
                cVar.j();
            }
        }
        ((ArrayList) c0455b.f2751d).clear();
    }

    public final synchronized boolean l(U2.c cVar) {
        T2.c cVarC = cVar.c();
        if (cVarC == null) {
            return true;
        }
        if (!this.f16605d.e(cVarC)) {
            return false;
        }
        this.f16607f.f6682a.remove(cVar);
        cVar.e(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // Q2.g
    public final synchronized void onDestroy() {
        try {
            this.f16607f.onDestroy();
            Iterator it = X2.m.d(this.f16607f.f6682a).iterator();
            while (it.hasNext()) {
                i((U2.c) it.next());
            }
            this.f16607f.f6682a.clear();
            C0455b c0455b = this.f16605d;
            Iterator it2 = X2.m.d((Set) c0455b.f2750c).iterator();
            while (it2.hasNext()) {
                c0455b.e((T2.c) it2.next());
            }
            ((ArrayList) c0455b.f2751d).clear();
            this.f16604c.g(this);
            this.f16604c.g(this.f16609h);
            X2.m.e().removeCallbacks(this.f16608g);
            b bVar = this.f16602a;
            synchronized (bVar.f16570h) {
                if (!bVar.f16570h.contains(this)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                bVar.f16570h.remove(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // Q2.g
    public final synchronized void onStart() {
        k();
        this.f16607f.onStart();
    }

    @Override // Q2.g
    public final synchronized void onStop() {
        j();
        this.f16607f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i7) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f16605d + ", treeNode=" + this.f16606e + "}";
    }
}
