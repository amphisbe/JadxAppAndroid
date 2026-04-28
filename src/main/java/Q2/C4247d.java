package q2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4247d implements InterfaceC4250g {
    @Override // q2.InterfaceC4250g
    public final Object a(f2.h hVar) {
        return C4249f.f36172c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4247d) {
            ((C4247d) obj).getClass();
            C4249f c4249f = C4249f.f36172c;
            if (Intrinsics.areEqual(c4249f, c4249f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C4249f.f36172c.hashCode();
    }
}
