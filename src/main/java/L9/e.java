package L9;

import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Map.Entry, KMutableMap.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5379c;

    public e(g map, int i7) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f5377a = map;
        this.f5378b = i7;
        this.f5379c = map.f5392h;
    }

    public final void a() {
        if (this.f5377a.f5392h != this.f5379c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f5377a.f5385a[this.f5378b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f5377a.f5386b;
        Intrinsics.checkNotNull(objArr);
        return objArr[this.f5378b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        g gVar = this.f5377a;
        gVar.e();
        Object[] objArr = gVar.f5386b;
        if (objArr == null) {
            int length = gVar.f5385a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            gVar.f5386b = objArr;
        }
        int i7 = this.f5378b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
