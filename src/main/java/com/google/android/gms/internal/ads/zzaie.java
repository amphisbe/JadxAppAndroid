package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaie implements zzadv {
    private final zzen zza;
    private final zzaen zzb;
    private final zzaej zzc;
    private final zzael zzd;
    private final zzafb zze;
    private zzady zzf;
    private zzafb zzg;
    private zzafb zzh;
    private int zzi;

    @Nullable
    private zzav zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private zzaig zzp;
    private boolean zzq;

    public zzaie() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzg(com.google.android.gms.internal.ads.zzadw r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaie.zzg(com.google.android.gms.internal.ads.zzadw):int");
    }

    private final long zzh(long j) {
        zzaen zzaenVar = this.zzb;
        return ((j * 1000000) / ((long) zzaenVar.zzd)) + this.zzk;
    }

    private final void zzj() {
        zzaig zzaigVar = this.zzp;
        if ((zzaigVar instanceof zzaib) && zzaigVar.zzh()) {
            long j = this.zzn;
            if (j == -1 || j == this.zzp.zzd()) {
                return;
            }
            this.zzp = ((zzaib) this.zzp).zzf(this.zzn);
            zzady zzadyVar = this.zzf;
            zzadyVar.getClass();
            zzadyVar.zzP(this.zzp);
            this.zzg.getClass();
            this.zzp.zza();
        }
    }

    private static boolean zzk(int i7, long j) {
        return ((long) (i7 & (-128000))) == (j & (-128000));
    }

    private final boolean zzl(zzadw zzadwVar) throws IOException {
        zzaig zzaigVar = this.zzp;
        if (zzaigVar != null) {
            long jZzd = zzaigVar.zzd();
            if (jZzd != -1 && zzadwVar.zze() > jZzd - 4) {
                return true;
            }
        }
        try {
            return !zzadwVar.zzm(this.zza.zzN(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final boolean zzm(zzadw zzadwVar, boolean z3) throws Throwable {
        int iZze;
        int i7;
        int iZzb;
        zzadwVar.zzj();
        if (zzadwVar.zzf() == 0) {
            zzav zzavVarZza = this.zzd.zza(zzadwVar, null);
            this.zzj = zzavVarZza;
            if (zzavVarZza != null) {
                this.zzc.zzb(zzavVarZza);
            }
            iZze = (int) zzadwVar.zze();
            if (!z3) {
                zzadwVar.zzk(iZze);
            }
            i7 = 0;
        } else {
            iZze = 0;
            i7 = 0;
        }
        int i9 = i7;
        int i10 = i9;
        while (true) {
            if (!zzl(zzadwVar)) {
                zzen zzenVar = this.zza;
                zzenVar.zzL(0);
                int iZzg = zzenVar.zzg();
                if ((i7 == 0 || zzk(iZzg, i7)) && (iZzb = zzaeo.zzb(iZzg)) != -1) {
                    i9++;
                    if (i9 != 1) {
                        if (i9 == 4) {
                            break;
                        }
                    } else {
                        this.zzb.zza(iZzg);
                        i7 = iZzg;
                    }
                    zzadwVar.zzg(iZzb - 4);
                } else {
                    int i11 = i10 + 1;
                    if (i10 == (true != z3 ? 131072 : 32768)) {
                        if (z3) {
                            return false;
                        }
                        zzj();
                        throw new EOFException();
                    }
                    if (z3) {
                        zzadwVar.zzj();
                        zzadwVar.zzg(iZze + i11);
                    } else {
                        zzadwVar.zzk(1);
                    }
                    i7 = 0;
                    i10 = i11;
                    i9 = 0;
                }
            } else if (i9 <= 0) {
                zzj();
                throw new EOFException();
            }
        }
        if (z3) {
            zzadwVar.zzk(iZze + i10);
        } else {
            zzadwVar.zzj();
        }
        this.zzi = i7;
        return true;
    }

    public final void zza() {
        this.zzq = true;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final int zzb(zzadw zzadwVar, zzaer zzaerVar) throws Throwable {
        zzdd.zzb(this.zzg);
        String str = zzex.zza;
        int iZzg = zzg(zzadwVar);
        if (iZzg == -1 && (this.zzp instanceof zzaic)) {
            if (this.zzp.zza() != zzh(this.zzl)) {
                throw null;
            }
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ zzadv zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final /* synthetic */ List zzd() {
        return zzfyq.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zze(zzady zzadyVar) {
        this.zzf = zzadyVar;
        zzafb zzafbVarZzw = zzadyVar.zzw(0, 1);
        this.zzg = zzafbVarZzw;
        this.zzh = zzafbVarZzw;
        this.zzf.zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final void zzf(long j, long j9) {
        this.zzi = 0;
        this.zzk = -9223372036854775807L;
        this.zzl = 0L;
        this.zzo = 0;
        if (this.zzp instanceof zzaic) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadv
    public final boolean zzi(zzadw zzadwVar) throws IOException {
        return zzm(zzadwVar, true);
    }

    public zzaie(int i7) {
        this.zza = new zzen(10);
        this.zzb = new zzaen();
        this.zzc = new zzaej();
        this.zzk = -9223372036854775807L;
        this.zzd = new zzael();
        zzadr zzadrVar = new zzadr();
        this.zze = zzadrVar;
        this.zzh = zzadrVar;
        this.zzn = -1L;
    }
}
