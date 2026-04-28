package com.kwai.network.a;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class pe<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public T f23027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public T f23028b;

    public boolean equals(Object obj) {
        if (!(obj instanceof L.b)) {
            return false;
        }
        L.b bVar = (L.b) obj;
        Object obj2 = bVar.f4999a;
        T t10 = this.f23027a;
        if (obj2 != t10 && (obj2 == null || !obj2.equals(t10))) {
            return false;
        }
        T t11 = this.f23028b;
        Object obj3 = bVar.f5000b;
        return obj3 == t11 || (obj3 != null && obj3.equals(t11));
    }

    public int hashCode() {
        T t10 = this.f23027a;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.f23028b;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f23027a) + " " + String.valueOf(this.f23028b) + "}";
    }
}
