package T2;

import D2.o;
import D2.s;
import D2.u;
import D2.w;
import X2.h;
import X2.m;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import t.AbstractC4428f;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c, U2.b {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final boolean f7459C = Log.isLoggable("Request", 2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RuntimeException f7460A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f7461B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y2.e f7463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f7465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f7466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.f f7467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f7469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f7470i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.bumptech.glide.g f7471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final U2.c f7472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f7473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final V2.a f7474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final X2.f f7475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u f7476q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.facebook.applinks.a f7477r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7478s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile o f7479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f7480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f7481v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f7482w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f7483x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7484y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7485z;

    public f(Context context, com.bumptech.glide.f fVar, Object obj, Object obj2, Class cls, a aVar, int i7, int i9, com.bumptech.glide.g gVar, U2.c cVar, ArrayList arrayList, d dVar, o oVar, V2.a aVar2) {
        X2.f fVar2 = X2.g.f8295a;
        this.f7462a = f7459C ? String.valueOf(hashCode()) : null;
        this.f7463b = new Y2.e();
        this.f7464c = obj;
        this.f7466e = context;
        this.f7467f = fVar;
        this.f7468g = obj2;
        this.f7469h = cls;
        this.f7470i = aVar;
        this.j = i7;
        this.k = i9;
        this.f7471l = gVar;
        this.f7472m = cVar;
        this.f7473n = arrayList;
        this.f7465d = dVar;
        this.f7479t = oVar;
        this.f7474o = aVar2;
        this.f7475p = fVar2;
        this.f7461B = 1;
        if (this.f7460A == null && ((Map) fVar.f16581h.f8862b).containsKey(com.bumptech.glide.d.class)) {
            this.f7460A = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // T2.c
    public final boolean a() {
        boolean z3;
        synchronized (this.f7464c) {
            z3 = this.f7461B == 4;
        }
        return z3;
    }

    public final void b() {
        if (this.f7485z) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f7463b.a();
        this.f7472m.h(this);
        com.facebook.applinks.a aVar = this.f7477r;
        if (aVar != null) {
            synchronized (((o) aVar.f19559d)) {
                ((s) aVar.f19557b).h((f) aVar.f19558c);
            }
            this.f7477r = null;
        }
    }

    public final Drawable c() {
        if (this.f7481v == null) {
            this.f7481v = this.f7470i.f7441d;
        }
        return this.f7481v;
    }

    @Override // T2.c
    public final void clear() {
        synchronized (this.f7464c) {
            try {
                if (this.f7485z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f7463b.a();
                if (this.f7461B == 6) {
                    return;
                }
                b();
                u uVar = this.f7476q;
                if (uVar != null) {
                    this.f7476q = null;
                } else {
                    uVar = null;
                }
                d dVar = this.f7465d;
                if (dVar == null || dVar.h(this)) {
                    this.f7472m.d(c());
                }
                this.f7461B = 6;
                if (uVar != null) {
                    this.f7479t.getClass();
                    o.f(uVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // T2.c
    public final boolean d() {
        boolean z3;
        synchronized (this.f7464c) {
            z3 = this.f7461B == 6;
        }
        return z3;
    }

    public final void e(String str) {
        StringBuilder sbC = AbstractC4428f.c(str, " this: ");
        sbC.append(this.f7462a);
        Log.v("Request", sbC.toString());
    }

    @Override // T2.c
    public final boolean f(c cVar) {
        int i7;
        int i9;
        Object obj;
        Class cls;
        a aVar;
        com.bumptech.glide.g gVar;
        int size;
        int i10;
        int i11;
        Object obj2;
        Class cls2;
        a aVar2;
        com.bumptech.glide.g gVar2;
        int size2;
        if (!(cVar instanceof f)) {
            return false;
        }
        synchronized (this.f7464c) {
            try {
                i7 = this.j;
                i9 = this.k;
                obj = this.f7468g;
                cls = this.f7469h;
                aVar = this.f7470i;
                gVar = this.f7471l;
                ArrayList arrayList = this.f7473n;
                size = arrayList != null ? arrayList.size() : 0;
            } finally {
            }
        }
        f fVar = (f) cVar;
        synchronized (fVar.f7464c) {
            try {
                i10 = fVar.j;
                i11 = fVar.k;
                obj2 = fVar.f7468g;
                cls2 = fVar.f7469h;
                aVar2 = fVar.f7470i;
                gVar2 = fVar.f7471l;
                ArrayList arrayList2 = fVar.f7473n;
                size2 = arrayList2 != null ? arrayList2.size() : 0;
            } finally {
            }
        }
        if (i7 == i10 && i9 == i11) {
            char[] cArr = m.f8308a;
            if ((obj == null ? obj2 == null : obj.equals(obj2)) && cls.equals(cls2) && aVar.equals(aVar2) && gVar == gVar2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    @Override // T2.c
    public final boolean g() {
        boolean z3;
        synchronized (this.f7464c) {
            z3 = this.f7461B == 4;
        }
        return z3;
    }

    /* JADX WARN: Finally extract failed */
    public final void h(w wVar, int i7) {
        Drawable drawableC;
        this.f7463b.a();
        synchronized (this.f7464c) {
            try {
                wVar.getClass();
                int i9 = this.f7467f.f16582i;
                if (i9 <= i7) {
                    Log.w("Glide", "Load failed for " + this.f7468g + " with size [" + this.f7483x + TextureRenderKeys.KEY_IS_X + this.f7484y + "]", wVar);
                    if (i9 <= 4) {
                        wVar.d();
                    }
                }
                this.f7477r = null;
                this.f7461B = 5;
                boolean z3 = true;
                this.f7485z = true;
                try {
                    ArrayList arrayList = this.f7473n;
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            d dVar = this.f7465d;
                            if (dVar == null) {
                                throw null;
                            }
                            dVar.getRoot().a();
                            throw null;
                        }
                    }
                    d dVar2 = this.f7465d;
                    if (dVar2 != null && !dVar2.e(this)) {
                        z3 = false;
                    }
                    if (z3) {
                        if (this.f7468g == null) {
                            if (this.f7482w == null) {
                                this.f7482w = this.f7470i.j;
                            }
                            drawableC = this.f7482w;
                        } else {
                            drawableC = null;
                        }
                        if (drawableC == null) {
                            if (this.f7480u == null) {
                                this.f7470i.getClass();
                                this.f7480u = null;
                            }
                            drawableC = this.f7480u;
                        }
                        if (drawableC == null) {
                            drawableC = c();
                        }
                        this.f7472m.g(drawableC);
                    }
                    this.f7485z = false;
                    d dVar3 = this.f7465d;
                    if (dVar3 != null) {
                        dVar3.c(this);
                    }
                } catch (Throwable th) {
                    this.f7485z = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(u uVar, int i7, boolean z3) {
        this.f7463b.a();
        u uVar2 = null;
        try {
            synchronized (this.f7464c) {
                try {
                    this.f7477r = null;
                    if (uVar == null) {
                        h(new w("Expected to receive a Resource<R> with an object of " + this.f7469h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = uVar.f1383c.get();
                    try {
                        if (obj != null && this.f7469h.isAssignableFrom(obj.getClass())) {
                            d dVar = this.f7465d;
                            if (dVar == null || dVar.i(this)) {
                                k(uVar, obj, i7);
                                return;
                            }
                            this.f7476q = null;
                            this.f7461B = 4;
                            this.f7479t.getClass();
                            o.f(uVar);
                            return;
                        }
                        this.f7476q = null;
                        StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                        sb2.append(this.f7469h);
                        sb2.append(" but instead got ");
                        sb2.append(obj != null ? obj.getClass() : "");
                        sb2.append("{");
                        sb2.append(obj);
                        sb2.append("} inside Resource{");
                        sb2.append(uVar);
                        sb2.append("}.");
                        sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        h(new w(sb2.toString()), 5);
                        this.f7479t.getClass();
                        o.f(uVar);
                    } catch (Throwable th) {
                        uVar2 = uVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (uVar2 != null) {
                this.f7479t.getClass();
                o.f(uVar2);
            }
            throw th3;
        }
    }

    @Override // T2.c
    public final boolean isRunning() {
        boolean z3;
        synchronized (this.f7464c) {
            int i7 = this.f7461B;
            z3 = i7 == 2 || i7 == 3;
        }
        return z3;
    }

    @Override // T2.c
    public final void j() {
        synchronized (this.f7464c) {
            try {
                if (this.f7485z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f7463b.a();
                int i7 = h.f8298b;
                this.f7478s = SystemClock.elapsedRealtimeNanos();
                if (this.f7468g == null) {
                    if (m.h(this.j, this.k)) {
                        this.f7483x = this.j;
                        this.f7484y = this.k;
                    }
                    if (this.f7482w == null) {
                        this.f7482w = this.f7470i.j;
                    }
                    h(new w("Received null model"), this.f7482w == null ? 5 : 3);
                    return;
                }
                int i9 = this.f7461B;
                if (i9 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i9 == 4) {
                    i(this.f7476q, 5, false);
                    return;
                }
                this.f7461B = 3;
                if (m.h(this.j, this.k)) {
                    l(this.j, this.k);
                } else {
                    this.f7472m.f(this);
                }
                int i10 = this.f7461B;
                if (i10 == 2 || i10 == 3) {
                    d dVar = this.f7465d;
                    if (dVar == null || dVar.e(this)) {
                        this.f7472m.b(c());
                    }
                }
                if (f7459C) {
                    e("finished run method in " + h.a(this.f7478s));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(u uVar, Object obj, int i7) {
        d dVar = this.f7465d;
        if (dVar != null) {
            dVar.getRoot().a();
        }
        this.f7461B = 4;
        this.f7476q = uVar;
        if (this.f7467f.f16582i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + AbstractC4549a.t(i7) + " for " + this.f7468g + " with size [" + this.f7483x + TextureRenderKeys.KEY_IS_X + this.f7484y + "] in " + h.a(this.f7478s) + " ms");
        }
        this.f7485z = true;
        try {
            ArrayList arrayList = this.f7473n;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            this.f7474o.getClass();
            this.f7472m.a(obj);
            this.f7485z = false;
            if (dVar != null) {
                dVar.b(this);
            }
        } catch (Throwable th) {
            this.f7485z = false;
            throw th;
        }
    }

    public final void l(int i7, int i9) throws Throwable {
        Object obj;
        int iRound = i7;
        this.f7463b.a();
        Object obj2 = this.f7464c;
        synchronized (obj2) {
            try {
                try {
                    boolean z3 = f7459C;
                    if (z3) {
                        e("Got onSizeReady in " + h.a(this.f7478s));
                    }
                    if (this.f7461B == 3) {
                        this.f7461B = 2;
                        this.f7470i.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        this.f7483x = iRound;
                        this.f7484y = i9 == Integer.MIN_VALUE ? i9 : Math.round(1.0f * i9);
                        if (z3) {
                            e("finished setup for calling load in " + h.a(this.f7478s));
                        }
                        o oVar = this.f7479t;
                        com.bumptech.glide.f fVar = this.f7467f;
                        Object obj3 = this.f7468g;
                        a aVar = this.f7470i;
                        try {
                            obj = obj2;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                        }
                        try {
                            this.f7477r = oVar.a(fVar, obj3, aVar.f7445h, this.f7483x, this.f7484y, aVar.f7448m, this.f7469h, this.f7471l, aVar.f7439b, aVar.f7447l, aVar.f7446i, aVar.f7451p, aVar.k, aVar.f7442e, aVar.f7452q, this, this.f7475p);
                            if (this.f7461B != 2) {
                                this.f7477r = null;
                            }
                            if (z3) {
                                e("finished onSizeReady in " + h.a(this.f7478s));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // T2.c
    public final void pause() {
        synchronized (this.f7464c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
