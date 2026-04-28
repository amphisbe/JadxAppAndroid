package Y2;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f8623a;

    public final void a() {
        if (this.f8623a) {
            throw new IllegalStateException("Already released");
        }
    }
}
