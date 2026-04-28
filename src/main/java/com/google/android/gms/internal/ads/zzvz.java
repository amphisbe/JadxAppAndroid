package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzvz extends zzup {
    private static final zzap zza;
    private final zzvj[] zzb;
    private final List zzc;
    private final zzbl[] zzd;
    private final ArrayList zze;
    private int zzf = -1;
    private long[][] zzg;

    @Nullable
    private zzvw zzh;
    private final zzus zzi;

    static {
        zzad zzadVar = new zzad();
        zzadVar.zza("MergingMediaSource");
        zza = zzadVar.zzc();
    }

    public zzvz(boolean z3, boolean z7, zzus zzusVar, zzvj... zzvjVarArr) {
        this.zzb = zzvjVarArr;
        this.zzi = zzusVar;
        this.zze = new ArrayList(Arrays.asList(zzvjVarArr));
        this.zzc = new ArrayList(zzvjVarArr.length);
        int i7 = 0;
        while (true) {
            int length = zzvjVarArr.length;
            if (i7 >= length) {
                this.zzd = new zzbl[length];
                this.zzg = new long[0][];
                new HashMap();
                zzfzw.zzb(8).zzb(2).zza();
                return;
            }
            this.zzc.add(new ArrayList());
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final /* bridge */ /* synthetic */ void zzA(Object obj, zzvj zzvjVar, zzbl zzblVar) {
        int iZzb;
        Integer num = (Integer) obj;
        if (this.zzh != null) {
            return;
        }
        if (this.zzf == -1) {
            iZzb = zzblVar.zzb();
            this.zzf = iZzb;
        } else {
            int iZzb2 = zzblVar.zzb();
            int i7 = this.zzf;
            if (iZzb2 != i7) {
                this.zzh = new zzvw(0);
                return;
            }
            iZzb = i7;
        }
        if (this.zzg.length == 0) {
            this.zzg = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iZzb, this.zzd.length);
        }
        ArrayList arrayList = this.zze;
        arrayList.remove(zzvjVar);
        zzbl[] zzblVarArr = this.zzd;
        zzblVarArr[num.intValue()] = zzblVar;
        if (arrayList.isEmpty()) {
            zzo(zzblVarArr[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzG(zzvf zzvfVar) {
        zzvv zzvvVar = (zzvv) zzvfVar;
        int i7 = 0;
        while (true) {
            zzvj[] zzvjVarArr = this.zzb;
            if (i7 >= zzvjVarArr.length) {
                return;
            }
            List list = (List) this.zzc.get(i7);
            zzvf zzvfVarZzn = zzvvVar.zzn(i7);
            int i9 = 0;
            while (true) {
                if (i9 >= list.size()) {
                    break;
                }
                if (((zzvx) list.get(i9)).zzb.equals(zzvfVarZzn)) {
                    list.remove(i9);
                    break;
                }
                i9++;
            }
            zzvjVarArr[i7].zzG(zzvvVar.zzn(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final zzvf zzI(zzvh zzvhVar, zzzm zzzmVar, long j) {
        zzbl[] zzblVarArr = this.zzd;
        zzvj[] zzvjVarArr = this.zzb;
        int length = zzvjVarArr.length;
        zzvf[] zzvfVarArr = new zzvf[length];
        int iZza = zzblVarArr[0].zza(zzvhVar.zza);
        for (int i7 = 0; i7 < length; i7++) {
            zzvh zzvhVarZza = zzvhVar.zza(zzblVarArr[i7].zzf(iZza));
            zzvfVarArr[i7] = zzvjVarArr[i7].zzI(zzvhVarZza, zzzmVar, j - this.zzg[iZza][i7]);
            ((List) this.zzc.get(i7)).add(new zzvx(zzvhVarZza, zzvfVarArr[i7], null));
        }
        return new zzvv(this.zzi, this.zzg[iZza], zzvfVarArr);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final zzap zzJ() {
        zzvj[] zzvjVarArr = this.zzb;
        return zzvjVarArr.length > 0 ? zzvjVarArr[0].zzJ() : zza;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzug
    public final void zzn(@Nullable zzhj zzhjVar) {
        super.zzn(zzhjVar);
        int i7 = 0;
        while (true) {
            zzvj[] zzvjVarArr = this.zzb;
            if (i7 >= zzvjVarArr.length) {
                return;
            }
            zzB(Integer.valueOf(i7), zzvjVarArr[i7]);
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzug
    public final void zzq() {
        super.zzq();
        Arrays.fill(this.zzd, (Object) null);
        this.zzf = -1;
        this.zzh = null;
        ArrayList arrayList = this.zze;
        arrayList.clear();
        Collections.addAll(arrayList, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzug, com.google.android.gms.internal.ads.zzvj
    public final void zzt(zzap zzapVar) {
        this.zzb[0].zzt(zzapVar);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    @Nullable
    public final /* bridge */ /* synthetic */ zzvh zzy(Object obj, zzvh zzvhVar) {
        int iIntValue = ((Integer) obj).intValue();
        List list = this.zzc;
        List list2 = (List) list.get(iIntValue);
        for (int i7 = 0; i7 < list2.size(); i7++) {
            if (((zzvx) list2.get(i7)).zza.equals(zzvhVar)) {
                return ((zzvx) ((List) list.get(0)).get(i7)).zza;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzvj
    public final void zzz() throws IOException {
        zzvw zzvwVar = this.zzh;
        if (zzvwVar != null) {
            throw zzvwVar;
        }
        super.zzz();
    }
}
