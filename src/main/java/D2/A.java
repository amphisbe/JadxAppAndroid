package D2;

/* JADX INFO: loaded from: classes.dex */
public final class A implements B, Y2.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.facebook.applinks.a f1230e = Y2.d.a(20, new B8.c(4));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y2.e f1231a = new Y2.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f1232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1234d;

    @Override // Y2.b
    public final Y2.e a() {
        return this.f1231a;
    }

    @Override // D2.B
    public final Class b() {
        return this.f1232b.b();
    }

    public final synchronized void c() {
        this.f1231a.a();
        if (!this.f1233c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f1233c = false;
        if (this.f1234d) {
            recycle();
        }
    }

    @Override // D2.B
    public final Object get() {
        return this.f1232b.get();
    }

    @Override // D2.B
    public final int getSize() {
        return this.f1232b.getSize();
    }

    @Override // D2.B
    public final synchronized void recycle() {
        this.f1231a.a();
        this.f1234d = true;
        if (!this.f1233c) {
            this.f1232b.recycle();
            this.f1232b = null;
            f1230e.a(this);
        }
    }
}
