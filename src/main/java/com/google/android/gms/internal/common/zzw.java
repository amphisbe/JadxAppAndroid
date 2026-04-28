package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzw extends zzj {
    final CharSequence zzb;
    final zzo zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    public zzw(zzx zzxVar, CharSequence charSequence) {
        this.zzc = zzxVar.zza;
        this.zzd = zzxVar.zzb;
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.common.zzj
    public final /* bridge */ /* synthetic */ Object zza() {
        int iZzd;
        int iZzc;
        int i7 = this.zze;
        while (true) {
            int i9 = this.zze;
            if (i9 == -1) {
                zzb();
                return null;
            }
            iZzd = zzd(i9);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zze = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zze = iZzc;
            }
            if (iZzc == i7) {
                int i10 = iZzc + 1;
                this.zze = i10;
                if (i10 > this.zzb.length()) {
                    this.zze = -1;
                }
            } else {
                if (i7 < iZzd) {
                    this.zzb.charAt(i7);
                }
                if (i7 < iZzd) {
                    this.zzb.charAt(iZzd - 1);
                }
                if (!this.zzd || i7 != iZzd) {
                    break;
                }
                i7 = this.zze;
            }
        }
        int i11 = this.zzf;
        if (i11 == 1) {
            iZzd = this.zzb.length();
            this.zze = -1;
            if (iZzd > i7) {
                this.zzb.charAt(iZzd - 1);
            }
        } else {
            this.zzf = i11 - 1;
        }
        return this.zzb.subSequence(i7, iZzd).toString();
    }

    public abstract int zzc(int i7);

    public abstract int zzd(int i7);
}
