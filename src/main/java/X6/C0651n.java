package X6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0651n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8454a;

    public C0651n(String str) {
        this.f8454a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0651n) && Intrinsics.areEqual(this.f8454a, ((C0651n) obj).f8454a);
    }

    public final int hashCode() {
        String str = this.f8454a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return com.applovin.impl.N.n(new StringBuilder("FirebaseSessionsData(sessionId="), this.f8454a, ')');
    }
}
