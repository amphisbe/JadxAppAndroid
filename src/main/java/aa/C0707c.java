package aa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0707c extends AbstractC0705a {
    static {
        new C0707c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0707c) {
            char c5 = this.f9119a;
            char c8 = this.f9120b;
            if (Intrinsics.compare((int) c5, (int) c8) > 0) {
                C0707c c0707c = (C0707c) obj;
                if (Intrinsics.compare((int) c0707c.f9119a, (int) c0707c.f9120b) <= 0) {
                }
                return true;
            }
            C0707c c0707c2 = (C0707c) obj;
            if (c5 == c0707c2.f9119a && c8 == c0707c2.f9120b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        char c5 = this.f9119a;
        char c8 = this.f9120b;
        if (Intrinsics.compare((int) c5, (int) c8) > 0) {
            return -1;
        }
        return (c5 * 31) + c8;
    }

    public final String toString() {
        return this.f9119a + ".." + this.f9120b;
    }
}
