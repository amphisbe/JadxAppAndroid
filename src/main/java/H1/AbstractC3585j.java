package h1;

import A0.u;
import L0.K;
import R0.E;

/* JADX INFO: renamed from: h1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3585j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f32567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public K f32568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC3583h f32569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f32571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f32572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32574i;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f32575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32576m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3581f f32566a = new C3581f();
    public androidx.viewpager.widget.b j = new androidx.viewpager.widget.b(6);

    public void a(long j) {
        this.f32572g = j;
    }

    public abstract long b(u uVar);

    public abstract boolean c(u uVar, long j, androidx.viewpager.widget.b bVar);

    public void d(boolean z3) {
        if (z3) {
            this.j = new androidx.viewpager.widget.b(6);
            this.f32571f = 0L;
            this.f32573h = 0;
        } else {
            this.f32573h = 1;
        }
        this.f32570e = -1L;
        this.f32572g = 0L;
    }
}
