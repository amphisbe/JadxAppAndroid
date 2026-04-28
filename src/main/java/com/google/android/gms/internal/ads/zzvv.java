package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzvv implements zzvf, zzve {
    private final zzvf[] zza;
    private final boolean[] zzb;

    @Nullable
    private zzve zzf;

    @Nullable
    private zzxk zzg;
    private final ArrayList zzd = new ArrayList();
    private final HashMap zze = new HashMap();
    private zzxb zzi = new zzur(zzfyq.zzn(), zzfyq.zzn());
    private final IdentityHashMap zzc = new IdentityHashMap();
    private zzvf[] zzh = new zzvf[0];

    public zzvv(zzus zzusVar, long[] jArr, zzvf... zzvfVarArr) {
        this.zza = zzvfVarArr;
        this.zzb = new boolean[zzvfVarArr.length];
        for (int i7 = 0; i7 < zzvfVarArr.length; i7++) {
            long j = jArr[i7];
            if (j != 0) {
                this.zzb[i7] = true;
                this.zza[i7] = new zzxh(zzvfVarArr[i7], j);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zza(long j, zzmi zzmiVar) {
        zzvf[] zzvfVarArr = this.zzh;
        return (zzvfVarArr.length > 0 ? zzvfVarArr[0] : this.zza[0]).zza(j, zzmiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final long zzb() {
        return this.zzi.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final long zzc() {
        return this.zzi.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zzd() {
        long j = -9223372036854775807L;
        for (zzvf zzvfVar : this.zzh) {
            long jZzd = zzvfVar.zzd();
            if (jZzd == -9223372036854775807L) {
                if (j != -9223372036854775807L && zzvfVar.zze(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (zzvf zzvfVar2 : this.zzh) {
                    if (zzvfVar2 == zzvfVar) {
                        break;
                    }
                    if (zzvfVar2.zze(jZzd) != jZzd) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jZzd;
            } else if (jZzd != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zze(long j) {
        long jZze = this.zzh[0].zze(j);
        int i7 = 1;
        while (true) {
            zzvf[] zzvfVarArr = this.zzh;
            if (i7 >= zzvfVarArr.length) {
                return jZze;
            }
            if (zzvfVarArr[i7].zze(jZze) != jZze) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final long zzf(zzyw[] zzywVarArr, boolean[] zArr, zzwz[] zzwzVarArr, boolean[] zArr2, long j) {
        int length;
        ArrayList arrayList;
        int length2 = zzywVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i7 = 0;
        int i9 = 0;
        while (true) {
            length = zzywVarArr.length;
            if (i9 >= length) {
                break;
            }
            zzwz zzwzVar = zzwzVarArr[i9];
            Integer num = zzwzVar == null ? null : (Integer) this.zzc.get(zzwzVar);
            iArr[i9] = num == null ? -1 : num.intValue();
            zzyw zzywVar = zzywVarArr[i9];
            if (zzywVar != null) {
                String str = zzywVar.zzc().zzb;
                iArr2[i9] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i9] = -1;
            }
            i9++;
        }
        IdentityHashMap identityHashMap = this.zzc;
        identityHashMap.clear();
        zzvf[] zzvfVarArr = this.zza;
        zzwz[] zzwzVarArr2 = new zzwz[length];
        zzwz[] zzwzVarArr3 = new zzwz[length];
        zzyw[] zzywVarArr2 = new zzyw[length];
        ArrayList arrayList2 = new ArrayList(zzvfVarArr.length);
        long j9 = j;
        int i10 = 0;
        while (i10 < zzvfVarArr.length) {
            int i11 = i7;
            while (i11 < zzywVarArr.length) {
                zzwzVarArr3[i11] = iArr[i11] == i10 ? zzwzVarArr[i11] : null;
                if (iArr2[i11] == i10) {
                    zzyw zzywVar2 = zzywVarArr[i11];
                    zzywVar2.getClass();
                    arrayList = arrayList2;
                    zzbm zzbmVar = (zzbm) this.zze.get(zzywVar2.zzc());
                    zzbmVar.getClass();
                    zzywVarArr2[i11] = new zzvu(zzywVar2, zzbmVar);
                } else {
                    arrayList = arrayList2;
                    zzywVarArr2[i11] = null;
                }
                i11++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            int i12 = i10;
            zzyw[] zzywVarArr3 = zzywVarArr2;
            zzwz[] zzwzVarArr4 = zzwzVarArr3;
            long jZzf = zzvfVarArr[i10].zzf(zzywVarArr2, zArr, zzwzVarArr3, zArr2, j9);
            if (i12 == 0) {
                j9 = jZzf;
            } else if (jZzf != j9) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z3 = false;
            for (int i13 = 0; i13 < zzywVarArr.length; i13++) {
                if (iArr2[i13] == i12) {
                    zzwz zzwzVar2 = zzwzVarArr4[i13];
                    zzwzVar2.getClass();
                    zzwzVarArr2[i13] = zzwzVar2;
                    identityHashMap.put(zzwzVar2, Integer.valueOf(i12));
                    z3 = true;
                } else if (iArr[i13] == i12) {
                    zzdd.zzf(zzwzVarArr4[i13] == null);
                }
            }
            if (z3) {
                arrayList3.add(zzvfVarArr[i12]);
            }
            i10 = i12 + 1;
            arrayList2 = arrayList3;
            zzywVarArr2 = zzywVarArr3;
            zzwzVarArr3 = zzwzVarArr4;
            i7 = 0;
        }
        int i14 = i7;
        ArrayList arrayList4 = arrayList2;
        System.arraycopy(zzwzVarArr2, i14, zzwzVarArr, i14, length);
        this.zzh = (zzvf[]) arrayList4.toArray(new zzvf[i14]);
        this.zzi = new zzur(arrayList4, zzfzg.zzc(arrayList4, new zzfve() { // from class: com.google.android.gms.internal.ads.zzvt
            @Override // com.google.android.gms.internal.ads.zzfve
            public final Object apply(Object obj) {
                return ((zzvf) obj).zzg().zzc();
            }
        }));
        return j9;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final zzxk zzg() {
        zzxk zzxkVar = this.zzg;
        zzxkVar.getClass();
        return zzxkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzh(long j, boolean z3) {
        for (zzvf zzvfVar : this.zzh) {
            zzvfVar.zzh(j, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzi() throws IOException {
        int i7 = 0;
        while (true) {
            zzvf[] zzvfVarArr = this.zza;
            if (i7 >= zzvfVarArr.length) {
                return;
            }
            zzvfVarArr[i7].zzi();
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxa
    public final /* bridge */ /* synthetic */ void zzj(zzxb zzxbVar) {
        zzve zzveVar = this.zzf;
        zzveVar.getClass();
        zzveVar.zzj(this);
    }

    @Override // com.google.android.gms.internal.ads.zzvf
    public final void zzk(zzve zzveVar, long j) {
        this.zzf = zzveVar;
        ArrayList arrayList = this.zzd;
        zzvf[] zzvfVarArr = this.zza;
        Collections.addAll(arrayList, zzvfVarArr);
        for (zzvf zzvfVar : zzvfVarArr) {
            zzvfVar.zzk(this, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzve
    public final void zzl(zzvf zzvfVar) {
        ArrayList arrayList = this.zzd;
        arrayList.remove(zzvfVar);
        if (arrayList.isEmpty()) {
            zzvf[] zzvfVarArr = this.zza;
            int i7 = 0;
            for (zzvf zzvfVar2 : zzvfVarArr) {
                i7 += zzvfVar2.zzg().zzb;
            }
            zzbm[] zzbmVarArr = new zzbm[i7];
            int i9 = 0;
            for (int i10 = 0; i10 < zzvfVarArr.length; i10++) {
                zzxk zzxkVarZzg = zzvfVarArr[i10].zzg();
                int i11 = zzxkVarZzg.zzb;
                int i12 = 0;
                while (i12 < i11) {
                    zzbm zzbmVarZzb = zzxkVarZzg.zzb(i12);
                    int i13 = zzbmVarZzb.zza;
                    zzz[] zzzVarArr = new zzz[i13];
                    for (int i14 = 0; i14 < i13; i14++) {
                        zzz zzzVarZzb = zzbmVarZzb.zzb(i14);
                        zzx zzxVarZzb = zzzVarZzb.zzb();
                        String str = zzzVarZzb.zza;
                        if (str == null) {
                            str = "";
                        }
                        zzxVarZzb.zzS(i10 + ":" + str);
                        zzzVarArr[i14] = zzxVarZzb.zzan();
                    }
                    zzbm zzbmVar = new zzbm(i10 + ":" + zzbmVarZzb.zzb, zzzVarArr);
                    this.zze.put(zzbmVar, zzbmVarZzb);
                    zzbmVarArr[i9] = zzbmVar;
                    i12++;
                    i9++;
                }
            }
            this.zzg = new zzxk(zzbmVarArr);
            zzve zzveVar = this.zzf;
            zzveVar.getClass();
            zzveVar.zzl(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final void zzm(long j) {
        this.zzi.zzm(j);
    }

    public final zzvf zzn(int i7) {
        return this.zzb[i7] ? ((zzxh) this.zza[i7]).zzn() : this.zza[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final boolean zzo(zzla zzlaVar) {
        ArrayList arrayList = this.zzd;
        if (arrayList.isEmpty()) {
            return this.zzi.zzo(zzlaVar);
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((zzvf) arrayList.get(i7)).zzo(zzlaVar);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzvf, com.google.android.gms.internal.ads.zzxb
    public final boolean zzp() {
        return this.zzi.zzp();
    }
}
