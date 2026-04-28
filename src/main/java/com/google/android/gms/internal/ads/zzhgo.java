package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgo {
    public static HashSet zza(int i7) {
        return new HashSet(zzd(i7));
    }

    public static LinkedHashMap zzb(int i7) {
        return new LinkedHashMap(zzd(i7));
    }

    public static List zzc(int i7) {
        return i7 == 0 ? Collections.emptyList() : new ArrayList(i7);
    }

    private static int zzd(int i7) {
        if (i7 < 3) {
            return i7 + 1;
        }
        if (i7 < 1073741824) {
            return (int) ((i7 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
