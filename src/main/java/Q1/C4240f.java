package q1;

/* JADX INFO: renamed from: q1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4240f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4236b f36151b;

    public C4240f(int i7, C4236b c4236b) {
        this.f36150a = i7;
        this.f36151b = c4236b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f36150a, ((C4240f) obj).f36150a);
    }
}
