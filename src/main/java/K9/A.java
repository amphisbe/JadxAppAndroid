package K9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4855b;

    public A(int i7, Object obj) {
        this.f4854a = i7;
        this.f4855b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        return this.f4854a == a3.f4854a && Intrinsics.areEqual(this.f4855b, a3.f4855b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f4854a) * 31;
        Object obj = this.f4855b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f4854a + ", value=" + this.f4855b + ')';
    }
}
