package nb;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f35217b = new g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35218a;

    public /* synthetic */ g(int i7) {
        this.f35218a = i7;
    }

    @Override // nb.h
    public f a() {
        return new f(d.b());
    }

    public String toString() {
        switch (this.f35218a) {
            case 0:
                int i7 = d.f35215b;
                return "TimeSource(System.nanoTime())";
            default:
                return super.toString();
        }
    }
}
