package F0;

/* JADX INFO: loaded from: classes.dex */
public final class U implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public U f2707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public U f2708b;

    public final void a(float[] fArr, long j) {
        U u10 = this.f2708b;
        if (u10 != null) {
            u10.a(fArr, j);
        }
    }

    public final void b() {
        U u10 = this.f2708b;
        if (u10 != null) {
            u10.b();
        }
    }

    public final void c(long j, long j9) {
        U u10 = this.f2707a;
        if (u10 != null) {
            u10.c(j, j9);
        }
    }

    @Override // F0.N
    public final void handleMessage(int i7, Object obj) {
        if (i7 == 7) {
            this.f2707a = (U) obj;
        } else if (i7 == 8) {
            this.f2708b = (U) obj;
        } else if (i7 == 10000 && obj != null) {
            throw new ClassCastException();
        }
    }
}
