package qb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f36510b = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36511a;

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return Intrinsics.areEqual(this.f36511a, ((q) obj).f36511a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f36511a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f36511a;
        if (obj instanceof o) {
            return ((o) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
