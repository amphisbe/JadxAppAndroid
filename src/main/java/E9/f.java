package E9;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2393c;

    public f(int i7, int i9, a aVar) {
        this.f2391a = aVar;
        this.f2392b = i7;
        this.f2393c = i9;
    }

    public abstract StringBuilder a(StringBuilder sb2);

    public String toString() {
        return a(new StringBuilder(128)).toString();
    }
}
