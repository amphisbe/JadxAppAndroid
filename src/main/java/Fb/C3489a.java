package fb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3489a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31986b;

    public C3489a(Object obj, Object obj2) {
        this.f31985a = obj;
        this.f31986b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3489a)) {
            return false;
        }
        C3489a c3489a = (C3489a) obj;
        return Intrinsics.areEqual(this.f31985a, c3489a.f31985a) && Intrinsics.areEqual(this.f31986b, c3489a.f31986b);
    }

    public final int hashCode() {
        Object obj = this.f31985a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f31986b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f31985a + ", upper=" + this.f31986b + ')';
    }
}
