package E1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2081d;

    public d(int i7, int i9, String from, String to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.f2078a = i7;
        this.f2079b = i9;
        this.f2080c = from;
        this.f2081d = to;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d other = (d) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        int i7 = this.f2078a - other.f2078a;
        return i7 == 0 ? this.f2079b - other.f2079b : i7;
    }
}
