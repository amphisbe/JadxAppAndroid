package X6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0655s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8468d;

    public C0655s(int i7, int i9, String processName, boolean z3) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.f8465a = processName;
        this.f8466b = i7;
        this.f8467c = i9;
        this.f8468d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0655s)) {
            return false;
        }
        C0655s c0655s = (C0655s) obj;
        return Intrinsics.areEqual(this.f8465a, c0655s.f8465a) && this.f8466b == c0655s.f8466b && this.f8467c == c0655s.f8467c && this.f8468d == c0655s.f8468d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iA = com.mbridge.msdk.video.bt.component.e.a(this.f8467c, com.mbridge.msdk.video.bt.component.e.a(this.f8466b, this.f8465a.hashCode() * 31, 31), 31);
        boolean z3 = this.f8468d;
        ?? r12 = z3;
        if (z3) {
            r12 = 1;
        }
        return iA + r12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f8465a);
        sb2.append(", pid=");
        sb2.append(this.f8466b);
        sb2.append(", importance=");
        sb2.append(this.f8467c);
        sb2.append(", isDefaultProcess=");
        return Z1.a.o(sb2, this.f8468d, ')');
    }
}
