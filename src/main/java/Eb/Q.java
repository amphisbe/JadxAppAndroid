package Eb;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class Q implements Map.Entry, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2458b;

    public Q(Object obj, Object obj2) {
        this.f2457a = obj;
        this.f2458b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q10 = (Q) obj;
        return Intrinsics.areEqual(this.f2457a, q10.f2457a) && Intrinsics.areEqual(this.f2458b, q10.f2458b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2457a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f2458b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f2457a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f2458b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f2457a + ", value=" + this.f2458b + ')';
    }
}
