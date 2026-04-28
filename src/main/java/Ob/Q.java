package ob;

/* JADX INFO: loaded from: classes4.dex */
public final class Q extends T {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4155k f35591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f35592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(V v10, long j, C4155k c4155k) {
        super(j);
        this.f35592d = v10;
        this.f35591c = c4155k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35591c.B(this.f35592d);
    }

    @Override // ob.T
    public final String toString() {
        return super.toString() + this.f35591c;
    }
}
