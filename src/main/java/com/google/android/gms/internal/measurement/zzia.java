package com.google.android.gms.internal.measurement;

import B8.d;
import Yb.l;
import g6.i;
import h6.C3624v;
import h6.C3626x;
import h6.D;
import h6.W;
import h6.Y;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzia {
    public static final i zza = l.Y(new i() { // from class: com.google.android.gms.internal.measurement.zzhz
        @Override // g6.i
        public final Object get() {
            return zzia.zza();
        }
    });

    public static Y zza() {
        Collection collectionEntrySet = C3626x.a().entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            return D.f32658f;
        }
        C3624v<Map.Entry> c3624v = (C3624v) collectionEntrySet;
        d dVar = new d(c3624v.f32773b.size());
        int size = 0;
        for (Map.Entry entry : c3624v) {
            Object key = entry.getKey();
            W wN = W.n((Collection) entry.getValue());
            if (!wN.isEmpty()) {
                dVar.k(key, wN);
                size = wN.size() + size;
            }
        }
        return new Y(dVar.c(), size);
    }
}
