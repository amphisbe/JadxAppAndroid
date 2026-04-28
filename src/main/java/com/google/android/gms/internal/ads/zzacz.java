package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacz {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final float zzk;

    @Nullable
    public final String zzl;

    private zzacz(List list, int i7, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f5, @Nullable String str) {
        this.zza = list;
        this.zzb = i7;
        this.zzc = i9;
        this.zzd = i10;
        this.zze = i11;
        this.zzf = i12;
        this.zzg = i13;
        this.zzh = i14;
        this.zzi = i15;
        this.zzj = i16;
        this.zzk = f5;
        this.zzl = str;
    }

    public static zzacz zza(zzen zzenVar) throws zzaz {
        int i7;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String strZzc;
        float f5;
        try {
            zzenVar.zzM(4);
            int iZzm = (zzenVar.zzm() & 3) + 1;
            if (iZzm == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzm2 = zzenVar.zzm() & 31;
            for (int i16 = 0; i16 < iZzm2; i16++) {
                arrayList.add(zzb(zzenVar));
            }
            int iZzm3 = zzenVar.zzm();
            for (int i17 = 0; i17 < iZzm3; i17++) {
                arrayList.add(zzb(zzenVar));
            }
            if (iZzm2 > 0) {
                zzfu zzfuVarZzg = zzfv.zzg((byte[]) arrayList.get(0), 5, ((byte[]) arrayList.get(0)).length);
                int i18 = zzfuVarZzg.zze;
                int i19 = zzfuVarZzg.zzf;
                int i20 = zzfuVarZzg.zzh + 8;
                int i21 = zzfuVarZzg.zzi + 8;
                int i22 = zzfuVarZzg.zzj;
                int i23 = zzfuVarZzg.zzk;
                int i24 = zzfuVarZzg.zzl;
                int i25 = zzfuVarZzg.zzm;
                float f10 = zzfuVarZzg.zzg;
                strZzc = zzdk.zzc(zzfuVarZzg.zza, zzfuVarZzg.zzb, zzfuVarZzg.zzc);
                i14 = i24;
                i15 = i25;
                f5 = f10;
                i11 = i21;
                i12 = i22;
                i13 = i23;
                i7 = i18;
                i9 = i19;
                i10 = i20;
            } else {
                i7 = -1;
                i9 = -1;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i15 = 16;
                strZzc = null;
                f5 = 1.0f;
            }
            return new zzacz(arrayList, iZzm, i7, i9, i10, i11, i12, i13, i14, i15, f5, strZzc);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw zzaz.zza("Error parsing AVC config", e2);
        }
    }

    private static byte[] zzb(zzen zzenVar) {
        int iZzq = zzenVar.zzq();
        int iZzc = zzenVar.zzc();
        zzenVar.zzM(iZzq);
        return zzdk.zze(zzenVar.zzN(), iZzc, iZzq);
    }
}
