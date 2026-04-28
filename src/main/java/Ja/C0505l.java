package Ja;

/* JADX INFO: renamed from: Ja.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0505l implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f4557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4558c;

    public C0505l(int i7, O o9, boolean z3) {
        this.f4556a = i7;
        this.f4557b = o9;
        this.f4558c = z3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f4556a - ((C0505l) obj).f4556a;
    }
}
