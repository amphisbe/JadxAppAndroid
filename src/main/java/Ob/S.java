package ob;

/* JADX INFO: loaded from: classes4.dex */
public final class S extends T {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f35593c;

    public S(Runnable runnable, long j) {
        super(j);
        this.f35593c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35593c.run();
    }

    @Override // ob.T
    public final String toString() {
        return super.toString() + this.f35593c;
    }
}
