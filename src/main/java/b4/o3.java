package b4;

/* JADX INFO: loaded from: classes2.dex */
public final class o3 extends n3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11463s;

    @Override // h0.AbstractC3574m
    public final void b() {
        synchronized (this) {
            this.f11463s = 0L;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        synchronized (this) {
            try {
                return this.f11463s != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        return true;
    }
}
