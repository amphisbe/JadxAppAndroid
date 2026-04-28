package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaob implements zzaoo {
    private final zzaoa zza;
    private final zzen zzb = new zzen(32);
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    public zzaob(zzaoa zzaoaVar) {
        this.zza = zzaoaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zza(zzen zzenVar, int i7) {
        int i9 = i7 & 1;
        int iZzc = i9 != 0 ? zzenVar.zzc() + zzenVar.zzm() : -1;
        if (this.zzf) {
            if (i9 == 0) {
                return;
            }
            this.zzf = false;
            zzenVar.zzL(iZzc);
            this.zzd = 0;
        }
        while (zzenVar.zza() > 0) {
            int i10 = this.zzd;
            if (i10 < 3) {
                if (i10 == 0) {
                    int iZzm = zzenVar.zzm();
                    zzenVar.zzL(zzenVar.zzc() - 1);
                    if (iZzm == 255) {
                        this.zzf = true;
                        return;
                    }
                }
                int iMin = Math.min(zzenVar.zza(), 3 - this.zzd);
                zzen zzenVar2 = this.zzb;
                zzenVar.zzH(zzenVar2.zzN(), this.zzd, iMin);
                int i11 = this.zzd + iMin;
                this.zzd = i11;
                if (i11 == 3) {
                    zzenVar2.zzL(0);
                    zzenVar2.zzK(3);
                    zzenVar2.zzM(1);
                    int iZzm2 = zzenVar2.zzm();
                    boolean z3 = (iZzm2 & 128) != 0;
                    int iZzm3 = zzenVar2.zzm();
                    this.zze = z3;
                    this.zzc = (((iZzm2 & 15) << 8) | iZzm3) + 3;
                    int iZzb = zzenVar2.zzb();
                    int i12 = this.zzc;
                    if (iZzb < i12) {
                        int iZzb2 = zzenVar2.zzb();
                        zzenVar2.zzF(Math.min(4098, Math.max(i12, iZzb2 + iZzb2)));
                    }
                }
            } else {
                int iMin2 = Math.min(zzenVar.zza(), this.zzc - this.zzd);
                zzen zzenVar3 = this.zzb;
                zzenVar.zzH(zzenVar3.zzN(), this.zzd, iMin2);
                int i13 = this.zzd + iMin2;
                this.zzd = i13;
                int i14 = this.zzc;
                if (i13 != i14) {
                    continue;
                } else {
                    if (!this.zze) {
                        zzenVar3.zzK(i14);
                    } else {
                        if (zzex.zzf(zzenVar3.zzN(), 0, i14, -1) != 0) {
                            this.zzf = true;
                            return;
                        }
                        zzenVar3.zzK(this.zzc - 4);
                    }
                    zzenVar3.zzL(0);
                    this.zza.zza(zzenVar3);
                    this.zzd = 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zzb(zzeu zzeuVar, zzady zzadyVar, zzaon zzaonVar) {
        this.zza.zzb(zzeuVar, zzadyVar, zzaonVar);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zzc() {
        this.zzf = true;
    }
}
