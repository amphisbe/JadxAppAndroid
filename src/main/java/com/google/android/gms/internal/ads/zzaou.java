package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzaou implements zzaot {
    private final zzady zza;
    private final zzafb zzb;
    private final zzaow zzc;
    private final zzz zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzaou(zzady zzadyVar, zzafb zzafbVar, zzaow zzaowVar, String str, int i7) throws zzaz {
        this.zza = zzadyVar;
        this.zzb = zzafbVar;
        this.zzc = zzaowVar;
        int i9 = zzaowVar.zzb * zzaowVar.zze;
        int i10 = zzaowVar.zzd;
        int i11 = i9 / 8;
        if (i10 != i11) {
            throw zzaz.zza("Expected block size: " + i11 + "; got: " + i10, null);
        }
        int i12 = zzaowVar.zzc * i11;
        int i13 = i12 * 8;
        int iMax = Math.max(i11, i12 / 10);
        this.zze = iMax;
        zzx zzxVar = new zzx();
        zzxVar.zzG("audio/wav");
        zzxVar.zzah(str);
        zzxVar.zzC(i13);
        zzxVar.zzac(i13);
        zzxVar.zzX(iMax);
        zzxVar.zzD(zzaowVar.zzb);
        zzxVar.zzai(zzaowVar.zzc);
        zzxVar.zzab(i7);
        this.zzd = zzxVar.zzan();
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zza(int i7, long j) {
        zzaoz zzaozVar = new zzaoz(this.zzc, 1, i7, j);
        this.zza.zzP(zzaozVar);
        zzafb zzafbVar = this.zzb;
        zzafbVar.zzm(this.zzd);
        zzafbVar.zzl(zzaozVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzb(long j) {
        this.zzf = j;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final boolean zzc(zzadw zzadwVar, long j) throws IOException {
        int i7;
        int i9;
        long j9 = j;
        while (j9 > 0 && (i7 = this.zzg) < (i9 = this.zze)) {
            int iZzf = this.zzb.zzf(zzadwVar, (int) Math.min(i9 - i7, j9), true);
            if (iZzf == -1) {
                j9 = 0;
            } else {
                this.zzg += iZzf;
                j9 -= (long) iZzf;
            }
        }
        zzaow zzaowVar = this.zzc;
        int i10 = this.zzg;
        int i11 = zzaowVar.zzd;
        int i12 = i10 / i11;
        if (i12 > 0) {
            long jZzu = this.zzf + zzex.zzu(this.zzh, 1000000L, zzaowVar.zzc, RoundingMode.DOWN);
            int i13 = i12 * i11;
            int i14 = this.zzg - i13;
            this.zzb.zzt(jZzu, 1, i13, i14, null);
            this.zzh += (long) i12;
            this.zzg = i14;
        }
        return j9 <= 0;
    }
}
