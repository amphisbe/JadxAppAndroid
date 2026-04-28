package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbh {
    private final String[] zza;
    private final double[] zzb;
    private final double[] zzc;
    private final int[] zzd;
    private int zze;

    public /* synthetic */ zzbh(zzbf zzbfVar, zzbg zzbgVar) {
        int size = zzbfVar.zzb.size();
        this.zza = (String[]) zzbfVar.zza.toArray(new String[size]);
        this.zzb = zzc(zzbfVar.zzb);
        this.zzc = zzc(zzbfVar.zzc);
        this.zzd = new int[size];
        this.zze = 0;
    }

    private static final double[] zzc(List list) {
        int size = list.size();
        double[] dArr = new double[size];
        for (int i7 = 0; i7 < size; i7++) {
            dArr[i7] = ((Double) list.get(i7)).doubleValue();
        }
        return dArr;
    }

    public final List zza() {
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (int i7 = 0; i7 < strArr.length; i7++) {
            String str = strArr[i7];
            double[] dArr = this.zzc;
            double[] dArr2 = this.zzb;
            int[] iArr = this.zzd;
            double d9 = dArr[i7];
            double d10 = dArr2[i7];
            int i9 = iArr[i7];
            arrayList.add(new zzbe(str, d9, d10, ((double) i9) / ((double) this.zze), i9));
        }
        return arrayList;
    }

    public final void zzb(double d9) {
        this.zze++;
        int i7 = 0;
        while (true) {
            double[] dArr = this.zzc;
            if (i7 >= dArr.length) {
                return;
            }
            double d10 = dArr[i7];
            if (d10 <= d9 && d9 < this.zzb[i7]) {
                int[] iArr = this.zzd;
                iArr[i7] = iArr[i7] + 1;
            }
            if (d9 < d10) {
                return;
            } else {
                i7++;
            }
        }
    }
}
