package F2;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import n6.C4034b;
import n7.C4039a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements I7.d, S7.d, y7.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static f f2911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static f f2912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static f f2913h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2918e;

    public /* synthetic */ f(int i7, Object obj, Object obj2) {
        this.f2914a = i7;
        this.f2915b = 0.0f;
        this.f2916c = obj2;
    }

    public static f b() {
        if (f2911f == null) {
            int i7 = 1;
            f2911f = new f(i7, new Rb.c(7), new N6.e(7));
        }
        return f2911f;
    }

    public static f c() {
        if (f2912g == null) {
            int i7 = 2;
            f2912g = new f(i7, new N6.e(14), new B8.c(14));
        }
        return f2912g;
    }

    public static f d() {
        if (f2913h == null) {
            int i7 = 3;
            f2913h = new f(i7, new C4039a(), new C4034b());
        }
        return f2913h;
    }

    @Override // I7.d, S7.d, y7.d
    public void a(boolean z3) {
        switch (this.f2914a) {
            case 1:
                if (!z3) {
                    M7.a.f5759g.getClass();
                    Handler handler = M7.a.f5761i;
                    if (handler != null) {
                        handler.removeCallbacks(M7.a.k);
                        M7.a.f5761i = null;
                    }
                } else {
                    M7.a.f5759g.getClass();
                    M7.a.b();
                }
                break;
            case 2:
                if (!z3) {
                    W7.a.f8121g.getClass();
                    Handler handler2 = W7.a.f8123i;
                    if (handler2 != null) {
                        handler2.removeCallbacks(W7.a.k);
                        W7.a.f8123i = null;
                    }
                } else {
                    W7.a.f8121g.getClass();
                    W7.a.b();
                }
                break;
            default:
                if (!z3) {
                    C7.b.f973g.getClass();
                    Handler handler3 = C7.b.f975i;
                    if (handler3 != null) {
                        handler3.removeCallbacks(C7.b.k);
                        C7.b.f975i = null;
                    }
                } else {
                    C7.b.f973g.getClass();
                    C7.b.b();
                }
                break;
        }
    }

    public f(Context context) {
        this.f2914a = 0;
        this.f2915b = 1;
        this.f2916c = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f2917d = activityManager;
        this.f2918e = new V6.c(context.getResources().getDisplayMetrics(), 8);
        if (activityManager.isLowRamDevice()) {
            this.f2915b = 0.0f;
        }
    }
}
