package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzur implements zzxb {
    private final zzfyq zza;
    private long zzb;

    public zzur(List list, List list2) {
        int i7 = zzfyq.zzd;
        zzfyn zzfynVar = new zzfyn();
        zzdd.zzd(list.size() == list2.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            zzfynVar.zzf(new zzuq((zzxb) list.get(i9), (List) list2.get(i9)));
        }
        this.zza = zzfynVar.zzi();
        this.zzb = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzxb
    public final long zzb() {
        int i7 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                break;
            }
            zzuq zzuqVar = (zzuq) zzfyqVar.get(i7);
            long jZzb = zzuqVar.zzb();
            if ((zzuqVar.zza().contains(1) || zzuqVar.zza().contains(2) || zzuqVar.zza().contains(4)) && jZzb != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzb);
            }
            if (jZzb != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jZzb);
            }
            i7++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.zzb = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.zzb;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // com.google.android.gms.internal.ads.zzxb
    public final long zzc() {
        int i7 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                break;
            }
            long jZzc = ((zzuq) zzfyqVar.get(i7)).zzc();
            if (jZzc != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzc);
            }
            i7++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.zzxb
    public final void zzm(long j) {
        int i7 = 0;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                return;
            }
            ((zzuq) zzfyqVar.get(i7)).zzm(j);
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxb
    public final boolean zzo(zzla zzlaVar) {
        boolean zZzo;
        boolean z3 = false;
        do {
            long jZzc = zzc();
            if (jZzc == Long.MIN_VALUE) {
                break;
            }
            int i7 = 0;
            zZzo = false;
            while (true) {
                zzfyq zzfyqVar = this.zza;
                if (i7 >= zzfyqVar.size()) {
                    break;
                }
                long jZzc2 = ((zzuq) zzfyqVar.get(i7)).zzc();
                boolean z7 = jZzc2 != Long.MIN_VALUE && jZzc2 <= zzlaVar.zza;
                if (jZzc2 == jZzc || z7) {
                    zZzo |= ((zzuq) zzfyqVar.get(i7)).zzo(zzlaVar);
                }
                i7++;
            }
            z3 |= zZzo;
        } while (zZzo);
        return z3;
    }

    @Override // com.google.android.gms.internal.ads.zzxb
    public final boolean zzp() {
        int i7 = 0;
        while (true) {
            zzfyq zzfyqVar = this.zza;
            if (i7 >= zzfyqVar.size()) {
                return false;
            }
            if (((zzuq) zzfyqVar.get(i7)).zzp()) {
                return true;
            }
            i7++;
        }
    }
}
