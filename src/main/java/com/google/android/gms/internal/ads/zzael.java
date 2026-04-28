package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzael {
    private final zzen zza = new zzen(10);

    @Nullable
    public final zzav zza(zzadw zzadwVar, @Nullable zzahc zzahcVar) throws Throwable {
        zzav zzavVarZza = null;
        int i7 = 0;
        while (true) {
            try {
                zzen zzenVar = this.zza;
                zzadwVar.zzh(zzenVar.zzN(), 0, 10);
                zzenVar.zzL(0);
                if (zzenVar.zzo() != 4801587) {
                    break;
                }
                zzenVar.zzM(3);
                int iZzl = zzenVar.zzl();
                int i9 = iZzl + 10;
                if (zzavVarZza == null) {
                    byte[] bArr = new byte[i9];
                    System.arraycopy(zzenVar.zzN(), 0, bArr, 0, 10);
                    zzadwVar.zzh(bArr, 10, iZzl);
                    zzavVarZza = zzahe.zza(bArr, i9, zzahcVar, new zzagq());
                } else {
                    zzadwVar.zzg(iZzl);
                }
                i7 += i9;
            } catch (EOFException unused) {
            }
        }
        zzadwVar.zzj();
        zzadwVar.zzg(i7);
        return zzavVarZza;
    }
}
