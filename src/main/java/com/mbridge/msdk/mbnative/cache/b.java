package com.mbridge.msdk.mbnative.cache;

import com.applovin.impl.N;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b<K, V> {
    public long a() {
        g gVarH = N.h(h.b());
        if (gVarH == null) {
            gVarH = h.b().a();
        }
        return gVarH.Z() * 1000;
    }

    public abstract V a(K k, int i7);

    public abstract void a(K k, V v10);

    public abstract void a(K k, V v10, String str);

    public abstract void a(String str, Campaign campaign, String str2);

    public V b(K k, int i7) {
        return null;
    }

    public long b() {
        g gVarH = N.h(h.b());
        if (gVarH == null) {
            gVarH = h.b().a();
        }
        return gVarH.a0() * 1000;
    }
}
