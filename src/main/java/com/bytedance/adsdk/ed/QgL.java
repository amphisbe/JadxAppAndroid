package com.bytedance.adsdk.ed;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class QgL<V> {
    private final V ZAy;
    private final Throwable ed;

    public QgL(V v10) {
        this.ZAy = v10;
        this.ed = null;
    }

    public V ZAy() {
        return this.ZAy;
    }

    public Throwable ed() {
        return this.ed;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QgL)) {
            return false;
        }
        QgL qgL = (QgL) obj;
        if (ZAy() != null && ZAy().equals(qgL.ZAy())) {
            return true;
        }
        if (ed() == null || qgL.ed() == null) {
            return false;
        }
        return ed().toString().equals(ed().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{ZAy(), ed()});
    }

    public QgL(Throwable th) {
        this.ed = th;
        this.ZAy = null;
    }
}
