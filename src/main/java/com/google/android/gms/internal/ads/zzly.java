package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzly extends zzht {
    public static final /* synthetic */ int zzb = 0;
    private final int zzc;
    private final int zzd;
    private final int[] zze;
    private final int[] zzf;
    private final zzbl[] zzg;
    private final Object[] zzh;
    private final HashMap zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzly(Collection collection, zzxc zzxcVar) {
        zzbl[] zzblVarArr = new zzbl[collection.size()];
        Iterator it = collection.iterator();
        int i7 = 0;
        int i9 = 0;
        while (it.hasNext()) {
            zzblVarArr[i9] = ((zzlg) it.next()).zza();
            i9++;
        }
        Object[] objArr = new Object[collection.size()];
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            objArr[i7] = ((zzlg) it2.next()).zzb();
            i7++;
        }
        this(zzblVarArr, objArr, zzxcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final int zzp(Object obj) {
        Integer num = (Integer) this.zzi.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final int zzq(int i7) {
        return zzex.zzc(this.zze, i7 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final int zzr(int i7) {
        return zzex.zzc(this.zzf, i7 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final int zzs(int i7) {
        return this.zze[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final int zzt(int i7) {
        return this.zzf[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final zzbl zzu(int i7) {
        return this.zzg[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzht
    public final Object zzv(int i7) {
        return this.zzh[i7];
    }

    public final List zzw() {
        return Arrays.asList(this.zzg);
    }

    public final zzly zzx(zzxc zzxcVar) {
        zzbl[] zzblVarArr = this.zzg;
        zzbl[] zzblVarArr2 = new zzbl[zzblVarArr.length];
        for (int i7 = 0; i7 < zzblVarArr.length; i7++) {
            zzblVarArr2[i7] = new zzlx(this, zzblVarArr[i7]);
        }
        return new zzly(zzblVarArr2, this.zzh, zzxcVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzly(zzbl[] zzblVarArr, Object[] objArr, zzxc zzxcVar) {
        super(false, zzxcVar);
        int i7 = 0;
        this.zzg = zzblVarArr;
        int length = zzblVarArr.length;
        this.zze = new int[length];
        this.zzf = new int[length];
        this.zzh = objArr;
        this.zzi = new HashMap();
        int iZzc = 0;
        int iZzb = 0;
        int i9 = 0;
        while (i7 < zzblVarArr.length) {
            zzbl zzblVar = zzblVarArr[i7];
            this.zzg[i9] = zzblVar;
            this.zzf[i9] = iZzc;
            this.zze[i9] = iZzb;
            iZzc += zzblVar.zzc();
            iZzb += this.zzg[i9].zzb();
            this.zzi.put(objArr[i9], Integer.valueOf(i9));
            i7++;
            i9++;
        }
        this.zzc = iZzc;
        this.zzd = iZzb;
    }
}
