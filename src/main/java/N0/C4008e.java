package n0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4008e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34863a;

    public C4008e(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f34863a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4008e)) {
            return false;
        }
        return Intrinsics.areEqual(this.f34863a, ((C4008e) obj).f34863a);
    }

    public final int hashCode() {
        return this.f34863a.hashCode();
    }

    public final String toString() {
        return this.f34863a;
    }
}
