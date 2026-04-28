package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzfwc extends zzfuu {
    final CharSequence zzb;
    int zzc = 0;
    int zzd = Integer.MAX_VALUE;

    public zzfwc(zzfwe zzfweVar, CharSequence charSequence) {
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzfuu
    public final /* bridge */ /* synthetic */ Object zza() {
        int iZzc;
        int i7 = this.zzc;
        while (true) {
            int i9 = this.zzc;
            if (i9 == -1) {
                zzb();
                return null;
            }
            int iZzd = zzd(i9);
            if (iZzd == -1) {
                iZzd = this.zzb.length();
                this.zzc = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zzc = iZzc;
            }
            if (iZzc != i7) {
                if (i7 < iZzd) {
                    this.zzb.charAt(i7);
                }
                if (i7 < iZzd) {
                    this.zzb.charAt(iZzd - 1);
                }
                int i10 = this.zzd;
                if (i10 == 1) {
                    CharSequence charSequence = this.zzb;
                    int length = charSequence.length();
                    this.zzc = -1;
                    if (length > i7) {
                        charSequence.charAt(length - 1);
                    }
                    iZzd = length;
                } else {
                    this.zzd = i10 - 1;
                }
                return this.zzb.subSequence(i7, iZzd).toString();
            }
            int i11 = iZzc + 1;
            this.zzc = i11;
            if (i11 > this.zzb.length()) {
                this.zzc = -1;
            }
        }
    }

    public abstract int zzc(int i7);

    public abstract int zzd(int i7);
}
