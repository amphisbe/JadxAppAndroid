package com.bytedance.adsdk.ed.JXf;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public class qQ<T> {
    T ZAy;
    T ed;

    private static boolean ed(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void ZAy(T t10, T t11) {
        this.ZAy = t10;
        this.ed = t11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ed(pair.first, this.ZAy) && ed(pair.second, this.ed);
    }

    public int hashCode() {
        T t10 = this.ZAy;
        int iHashCode = t10 == null ? 0 : t10.hashCode();
        T t11 = this.ed;
        return iHashCode ^ (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.ZAy + " " + this.ed + "}";
    }
}
