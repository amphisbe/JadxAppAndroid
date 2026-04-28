package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbf {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();

    public final zzbf zza(String str, double d9, double d10) {
        List list;
        int i7 = 0;
        while (true) {
            list = this.zza;
            if (i7 >= list.size()) {
                break;
            }
            double dDoubleValue = ((Double) this.zzc.get(i7)).doubleValue();
            double dDoubleValue2 = ((Double) this.zzb.get(i7)).doubleValue();
            if (d9 < dDoubleValue || (dDoubleValue == d9 && d10 < dDoubleValue2)) {
                break;
            }
            i7++;
        }
        list.add(i7, str);
        this.zzc.add(i7, Double.valueOf(d9));
        this.zzb.add(i7, Double.valueOf(d10));
        return this;
    }

    public final zzbh zzb() {
        return new zzbh(this, null);
    }
}
