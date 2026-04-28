package androidx.work.impl;

import C1.C0359e;
import C1.q;
import C1.y;
import D6.e;
import G1.b;
import G1.d;
import S1.k;
import Y1.h;
import Za.J;
import a2.f;
import android.content.Context;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import qc.c;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f10389v = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile e f10390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile c f10391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile J f10392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile f f10393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile c f10394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile h f10395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile J f10396u;

    @Override // C1.v
    public final q d() {
        return new q(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // C1.v
    public final d e(C0359e c0359e) {
        y callback = new y(c0359e, new k(this), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        Context context = c0359e.f755a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return c0359e.f757c.j(new b(context, c0359e.f756b, callback, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final c p() {
        c cVar;
        if (this.f10391p != null) {
            return this.f10391p;
        }
        synchronized (this) {
            try {
                if (this.f10391p == null) {
                    this.f10391p = new c(this, 28);
                }
                cVar = this.f10391p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final J q() {
        J j;
        if (this.f10396u != null) {
            return this.f10396u;
        }
        synchronized (this) {
            try {
                if (this.f10396u == null) {
                    this.f10396u = new J(this, 1);
                }
                j = this.f10396u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final f r() {
        f fVar;
        if (this.f10393r != null) {
            return this.f10393r;
        }
        synchronized (this) {
            try {
                if (this.f10393r == null) {
                    this.f10393r = new f(this);
                }
                fVar = this.f10393r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final c s() {
        c cVar;
        if (this.f10394s != null) {
            return this.f10394s;
        }
        synchronized (this) {
            try {
                if (this.f10394s == null) {
                    this.f10394s = new c(this, 29);
                }
                cVar = this.f10394s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final h t() {
        h hVar;
        if (this.f10395t != null) {
            return this.f10395t;
        }
        synchronized (this) {
            try {
                if (this.f10395t == null) {
                    this.f10395t = new h(this);
                }
                hVar = this.f10395t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final e u() {
        e eVar;
        if (this.f10390o != null) {
            return this.f10390o;
        }
        synchronized (this) {
            try {
                if (this.f10390o == null) {
                    this.f10390o = new e(this);
                }
                eVar = this.f10390o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final J v() {
        J j;
        if (this.f10392q != null) {
            return this.f10392q;
        }
        synchronized (this) {
            try {
                if (this.f10392q == null) {
                    this.f10392q = new J(this, 2);
                }
                j = this.f10392q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j;
    }
}
