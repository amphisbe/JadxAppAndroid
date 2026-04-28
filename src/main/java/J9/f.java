package J9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f4462e = new f(2, 1, 10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4466d;

    public f(int i7, int i9, int i10) {
        this.f4463a = i7;
        this.f4464b = i9;
        this.f4465c = i10;
        if (i7 >= 0 && i7 < 256 && i9 >= 0 && i9 < 256 && i10 >= 0 && i10 < 256) {
            this.f4466d = (i7 << 16) + (i9 << 8) + i10;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i7 + '.' + i9 + '.' + i10).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        f other = (f) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f4466d - other.f4466d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        f fVar = obj instanceof f ? (f) obj : null;
        return fVar != null && this.f4466d == fVar.f4466d;
    }

    public final int hashCode() {
        return this.f4466d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4463a);
        sb2.append('.');
        sb2.append(this.f4464b);
        sb2.append('.');
        sb2.append(this.f4465c);
        return sb2.toString();
    }
}
