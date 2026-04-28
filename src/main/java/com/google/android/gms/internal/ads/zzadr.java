package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzadr implements zzafb {
    private final byte[] zza = new byte[4096];

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ int zzf(zzl zzlVar, int i7, boolean z3) {
        return zzaez.zza(this, zzlVar, i7, z3);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final int zzg(zzl zzlVar, int i7, boolean z3, int i9) throws IOException {
        int iZza = zzlVar.zza(this.zza, 0, Math.min(4096, i7));
        if (iZza != -1) {
            return iZza;
        }
        if (z3) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ void zzl(long j) {
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzm(zzz zzzVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final /* synthetic */ void zzr(zzen zzenVar, int i7) {
        zzaez.zzb(this, zzenVar, i7);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzs(zzen zzenVar, int i7, int i9) {
        zzenVar.zzM(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzafb
    public final void zzt(long j, int i7, int i9, int i10, @Nullable zzafa zzafaVar) {
    }
}
