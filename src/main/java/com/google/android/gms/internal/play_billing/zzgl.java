package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzgl extends zzgn {
    private int zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzgl(byte[] bArr, int i7, int i9, boolean z3, zzgm zzgmVar) {
        super(null);
        this.zzd = Integer.MAX_VALUE;
        this.zzb = 0;
    }

    public final int zza(int i7) throws zzhr {
        int i9 = this.zzd;
        this.zzd = 0;
        int i10 = this.zzb + this.zzc;
        this.zzb = i10;
        if (i10 > 0) {
            this.zzc = i10;
            this.zzb = 0;
        } else {
            this.zzc = 0;
        }
        return i9;
    }
}
