package o0;

import U5.j;
import U5.k;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.transition.C0816u;
import androidx.transition.x;
import h0.ChoreographerFrameCallbackC3570i;
import java.util.ArrayList;

/* JADX INFO: renamed from: o0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4095f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C4091b f35276p = new C4091b(1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C4091b f35277q = new C4091b(2);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C4091b f35278r = new C4091b(3);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C4091b f35279s = new C4091b(4);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C4091b f35280t = new C4091b(5);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C4091b f35281u = new C4091b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f35282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f35283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f35285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U8.b f35286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f35288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f35289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f35290i;
    public float j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f35291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C4096g f35292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f35293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35294o;

    public C4095f(C4094e c4094e) {
        this.f35282a = 0.0f;
        this.f35283b = Float.MAX_VALUE;
        this.f35284c = false;
        this.f35287f = false;
        this.f35288g = Float.MAX_VALUE;
        this.f35289h = -3.4028235E38f;
        this.f35290i = 0L;
        this.k = new ArrayList();
        this.f35291l = new ArrayList();
        this.f35285d = null;
        this.f35286e = new C4092c(c4094e);
        this.j = 1.0f;
        this.f35292m = null;
        this.f35293n = Float.MAX_VALUE;
        this.f35294o = false;
    }

    public final void a(float f5) {
        if (this.f35287f) {
            this.f35293n = f5;
            return;
        }
        if (this.f35292m == null) {
            this.f35292m = new C4096g(f5);
        }
        C4096g c4096g = this.f35292m;
        double d9 = f5;
        c4096g.f35303i = d9;
        double d10 = (float) d9;
        if (d10 > this.f35288g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d10 < this.f35289h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.j * 0.75f);
        c4096g.f35298d = dAbs;
        c4096g.f35299e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z3 = this.f35287f;
        if (z3 || z3) {
            return;
        }
        this.f35287f = true;
        if (!this.f35284c) {
            this.f35283b = this.f35286e.u(this.f35285d);
        }
        float f10 = this.f35283b;
        if (f10 > this.f35288g || f10 < this.f35289h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = C4090a.f35265f;
        if (threadLocal.get() == null) {
            threadLocal.set(new C4090a());
        }
        C4090a c4090a = (C4090a) threadLocal.get();
        ArrayList arrayList = c4090a.f35267b;
        if (arrayList.size() == 0) {
            if (c4090a.f35269d == null) {
                c4090a.f35269d = new a2.f(c4090a.f35268c);
            }
            a2.f fVar = c4090a.f35269d;
            ((Choreographer) fVar.f9077c).postFrameCallback((ChoreographerFrameCallbackC3570i) fVar.f9078d);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void b(float f5) {
        ArrayList arrayList;
        this.f35286e.J(this.f35285d, f5);
        int i7 = 0;
        while (true) {
            arrayList = this.f35291l;
            if (i7 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i7) != null) {
                C0816u c0816u = (C0816u) arrayList.get(i7);
                float f10 = this.f35283b;
                x xVar = c0816u.f10318g;
                long jMax = Math.max(-1L, Math.min(xVar.getTotalDurationMillis() + 1, Math.round(f10)));
                xVar.setCurrentPlayTimeMillis(jMax, c0816u.f10312a);
                c0816u.f10312a = jMax;
            }
            i7++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void c() {
        if (this.f35292m.f35296b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f35287f) {
            this.f35294o = true;
        }
    }

    public C4095f(k kVar) {
        j jVar = k.f7815q;
        this.f35282a = 0.0f;
        this.f35283b = Float.MAX_VALUE;
        this.f35284c = false;
        this.f35287f = false;
        this.f35288g = Float.MAX_VALUE;
        this.f35289h = -3.4028235E38f;
        this.f35290i = 0L;
        this.k = new ArrayList();
        this.f35291l = new ArrayList();
        this.f35285d = kVar;
        this.f35286e = jVar;
        if (jVar != f35278r && jVar != f35279s && jVar != f35280t) {
            if (jVar != f35281u && jVar != f35276p && jVar != f35277q) {
                this.j = 1.0f;
            } else {
                this.j = 0.00390625f;
            }
        } else {
            this.j = 0.1f;
        }
        this.f35292m = null;
        this.f35293n = Float.MAX_VALUE;
        this.f35294o = false;
    }
}
