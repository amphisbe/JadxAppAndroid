package com.google.android.gms.internal.ads;

import com.ss.mediakit.medialoader.AVMDLDataLoader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaaf {
    private static final Comparator zza = new Comparator() { // from class: com.google.android.gms.internal.ads.zzaab
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((zzaad) obj).zza - ((zzaad) obj2).zza;
        }
    };
    private static final Comparator zzb = new Comparator() { // from class: com.google.android.gms.internal.ads.zzaac
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((zzaad) obj).zzc, ((zzaad) obj2).zzc);
        }
    };
    private int zzf;
    private int zzg;
    private int zzh;
    private final zzaad[] zzd = new zzaad[5];
    private final ArrayList zzc = new ArrayList();
    private int zze = -1;

    public zzaaf(int i7) {
    }

    public final float zza(float f5) {
        int i7 = 0;
        if (this.zze != 0) {
            Collections.sort(this.zzc, zzb);
            this.zze = 0;
        }
        float f10 = this.zzg;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.zzc;
            if (i7 >= arrayList.size()) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                return ((zzaad) arrayList.get(arrayList.size() - 1)).zzc;
            }
            float f11 = 0.5f * f10;
            zzaad zzaadVar = (zzaad) arrayList.get(i7);
            i9 += zzaadVar.zzb;
            if (i9 >= f11) {
                return zzaadVar.zzc;
            }
            i7++;
        }
    }

    public final void zzb(int i7, float f5) {
        zzaad zzaadVar;
        if (this.zze != 1) {
            Collections.sort(this.zzc, zza);
            this.zze = 1;
        }
        int i9 = this.zzh;
        if (i9 > 0) {
            zzaad[] zzaadVarArr = this.zzd;
            int i10 = i9 - 1;
            this.zzh = i10;
            zzaadVar = zzaadVarArr[i10];
        } else {
            zzaadVar = new zzaad(null);
        }
        int i11 = this.zzf;
        this.zzf = i11 + 1;
        zzaadVar.zza = i11;
        zzaadVar.zzb = i7;
        zzaadVar.zzc = f5;
        ArrayList arrayList = this.zzc;
        arrayList.add(zzaadVar);
        this.zzg += i7;
        while (true) {
            int i12 = this.zzg;
            if (i12 <= 2000) {
                return;
            }
            int i13 = i12 + AVMDLDataLoader.AVMDLErrorIsInvalidContentLenth;
            zzaad zzaadVar2 = (zzaad) arrayList.get(0);
            int i14 = zzaadVar2.zzb;
            if (i14 <= i13) {
                this.zzg -= i14;
                arrayList.remove(0);
                int i15 = this.zzh;
                if (i15 < 5) {
                    zzaad[] zzaadVarArr2 = this.zzd;
                    this.zzh = i15 + 1;
                    zzaadVarArr2[i15] = zzaadVar2;
                }
            } else {
                zzaadVar2.zzb = i14 - i13;
                this.zzg -= i13;
            }
        }
    }

    public final void zzc() {
        this.zzc.clear();
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
    }
}
