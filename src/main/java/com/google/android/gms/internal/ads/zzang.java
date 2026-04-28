package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzang implements zzamz {
    private final zzaod zza;
    private long zzf;
    private String zzh;
    private zzafb zzi;
    private zzanf zzj;
    private boolean zzk;
    private boolean zzm;
    private final String zzb = "video/mp2t";
    private final boolean[] zzg = new boolean[3];
    private final zzanr zzc = new zzanr(7, 128);
    private final zzanr zzd = new zzanr(8, 128);
    private final zzanr zze = new zzanr(6, 128);
    private long zzl = -9223372036854775807L;
    private final zzen zzn = new zzen();

    public zzang(zzaod zzaodVar, boolean z3, boolean z7, String str) {
        this.zza = zzaodVar;
    }

    private final void zzf(long j, int i7, int i9, long j9) {
        if (!this.zzk) {
            zzanr zzanrVar = this.zzc;
            zzanrVar.zzd(i9);
            zzanr zzanrVar2 = this.zzd;
            zzanrVar2.zzd(i9);
            if (this.zzk) {
                if (zzanrVar.zze()) {
                    zzfu zzfuVarZzg = zzfv.zzg(zzanrVar.zza, 4, zzanrVar.zzb);
                    this.zza.zzf(zzfuVarZzg.zzm);
                    this.zzj.zzb(zzfuVarZzg);
                    zzanrVar.zzb();
                } else if (zzanrVar2.zze()) {
                    this.zzj.zza(zzfv.zzf(zzanrVar2.zza, 4, zzanrVar2.zzb));
                    zzanrVar2.zzb();
                }
            } else if (zzanrVar.zze() && zzanrVar2.zze()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(zzanrVar.zza, zzanrVar.zzb));
                arrayList.add(Arrays.copyOf(zzanrVar2.zza, zzanrVar2.zzb));
                zzfu zzfuVarZzg2 = zzfv.zzg(zzanrVar.zza, 4, zzanrVar.zzb);
                zzft zzftVarZzf = zzfv.zzf(zzanrVar2.zza, 4, zzanrVar2.zzb);
                String strZzc = zzdk.zzc(zzfuVarZzg2.zza, zzfuVarZzg2.zzb, zzfuVarZzg2.zzc);
                zzafb zzafbVar = this.zzi;
                zzx zzxVar = new zzx();
                zzxVar.zzS(this.zzh);
                zzxVar.zzG(this.zzb);
                zzxVar.zzah("video/avc");
                zzxVar.zzE(strZzc);
                zzxVar.zzam(zzfuVarZzg2.zze);
                zzxVar.zzQ(zzfuVarZzg2.zzf);
                zzi zziVar = new zzi();
                zziVar.zzc(zzfuVarZzg2.zzj);
                zziVar.zzb(zzfuVarZzg2.zzk);
                zziVar.zzd(zzfuVarZzg2.zzl);
                zziVar.zzf(zzfuVarZzg2.zzh + 8);
                zziVar.zza(zzfuVarZzg2.zzi + 8);
                zzxVar.zzF(zziVar.zzg());
                zzxVar.zzad(zzfuVarZzg2.zzg);
                zzxVar.zzT(arrayList);
                int i10 = zzfuVarZzg2.zzm;
                zzxVar.zzY(i10);
                zzafbVar.zzm(zzxVar.zzan());
                this.zzk = true;
                this.zza.zzf(i10);
                this.zzj.zzb(zzfuVarZzg2);
                this.zzj.zza(zzftVarZzf);
                zzanrVar.zzb();
                zzanrVar2.zzb();
            }
        }
        zzanr zzanrVar3 = this.zze;
        if (zzanrVar3.zzd(i9)) {
            int iZzc = zzfv.zzc(zzanrVar3.zza, zzanrVar3.zzb);
            zzen zzenVar = this.zzn;
            zzenVar.zzJ(zzanrVar3.zza, iZzc);
            zzenVar.zzL(4);
            this.zza.zzc(j9, zzenVar);
        }
        if (this.zzj.zze(j, i7, this.zzk)) {
            this.zzm = false;
        }
    }

    private final void zzg(byte[] bArr, int i7, int i9) {
        if (!this.zzk) {
            this.zzc.zza(bArr, i7, i9);
            this.zzd.zza(bArr, i7, i9);
        }
        this.zze.zza(bArr, i7, i9);
    }

    private final void zzh(long j, int i7, long j9) {
        if (!this.zzk) {
            this.zzc.zzc(i7);
            this.zzd.zzc(i7);
        }
        this.zze.zzc(i7);
        this.zzj.zzd(j, i7, j9, this.zzm);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    @Override // com.google.android.gms.internal.ads.zzamz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(com.google.android.gms.internal.ads.zzen r17) {
        /*
            r16 = this;
            r7 = r16
            r8 = 3
            com.google.android.gms.internal.ads.zzafb r0 = r7.zzi
            com.google.android.gms.internal.ads.zzdd.zzb(r0)
            java.lang.String r0 = com.google.android.gms.internal.ads.zzex.zza
            int r0 = r17.zzc()
            int r9 = r17.zzd()
            byte[] r10 = r17.zzN()
            long r1 = r7.zzf
            int r3 = r17.zza()
            long r3 = (long) r3
            long r1 = r1 + r3
            r7.zzf = r1
            com.google.android.gms.internal.ads.zzafb r1 = r7.zzi
            int r2 = r17.zza()
            r3 = r17
            r1.zzr(r3, r2)
        L2b:
            boolean[] r1 = r7.zzg
            int r1 = com.google.android.gms.internal.ads.zzfv.zza(r10, r0, r9, r1)
            if (r1 == r9) goto L6d
            int r2 = r1 + 3
            r2 = r10[r2]
            r11 = r2 & 31
            if (r1 <= 0) goto L45
            int r2 = r1 + (-1)
            r3 = r10[r2]
            if (r3 != 0) goto L45
            r1 = 4
            r13 = r1
            r12 = r2
            goto L47
        L45:
            r12 = r1
            r13 = r8
        L47:
            int r1 = r12 - r0
            if (r1 <= 0) goto L4e
            r7.zzg(r10, r0, r12)
        L4e:
            int r3 = r9 - r12
            long r4 = r7.zzf
            long r14 = (long) r3
            long r14 = r4 - r14
            if (r1 >= 0) goto L5a
            int r0 = -r1
        L58:
            r4 = r0
            goto L5c
        L5a:
            r0 = 0
            goto L58
        L5c:
            long r5 = r7.zzl
            r0 = r16
            r1 = r14
            r0.zzf(r1, r3, r4, r5)
            long r4 = r7.zzl
            r3 = r11
            r0.zzh(r1, r3, r4)
            int r0 = r12 + r13
            goto L2b
        L6d:
            r7.zzg(r10, r0, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzang.zza(com.google.android.gms.internal.ads.zzen):void");
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zzb(zzady zzadyVar, zzaon zzaonVar) {
        zzaonVar.zzc();
        this.zzh = zzaonVar.zzb();
        zzafb zzafbVarZzw = zzadyVar.zzw(zzaonVar.zza(), 2);
        this.zzi = zzafbVarZzw;
        this.zzj = new zzanf(zzafbVarZzw, false, false);
        this.zza.zzd(zzadyVar, zzaonVar);
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zzc(boolean z3) {
        zzdd.zzb(this.zzi);
        String str = zzex.zza;
        if (z3) {
            this.zza.zze();
            zzf(this.zzf, 0, 0, this.zzl);
            zzh(this.zzf, 9, this.zzl);
            zzf(this.zzf, 0, 0, this.zzl);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zzd(long j, int i7) {
        this.zzl = j;
        int i9 = i7 & 2;
        this.zzm = (i9 != 0) | this.zzm;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zze() {
        this.zzf = 0L;
        this.zzm = false;
        this.zzl = -9223372036854775807L;
        zzfv.zzi(this.zzg);
        this.zzc.zzb();
        this.zzd.zzb();
        this.zze.zzb();
        this.zza.zzb();
        zzanf zzanfVar = this.zzj;
        if (zzanfVar != null) {
            zzanfVar.zzc();
        }
    }
}
