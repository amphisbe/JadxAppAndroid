package Za;

import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: Za.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0672k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3861h f8999a;

    public C0672k(InterfaceC3861h annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.f8999a = annotations;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0672k) {
            return Intrinsics.areEqual(((C0672k) obj).f8999a, this.f8999a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8999a.hashCode();
    }
}
