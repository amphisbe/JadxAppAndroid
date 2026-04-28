package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxt extends zzgxw {
    private final int zzc;
    private final int zzd;

    public zzgxt(byte[] bArr, int i7, int i9) {
        super(bArr);
        zzgxz.zzq(i7, i7 + i9, bArr.length);
        this.zzc = i7;
        this.zzd = i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgxw, com.google.android.gms.internal.ads.zzgxz
    public final byte zza(int i7) {
        zzgxz.zzy(i7, this.zzd);
        return ((zzgxw) this).zza[this.zzc + i7];
    }

    @Override // com.google.android.gms.internal.ads.zzgxw, com.google.android.gms.internal.ads.zzgxz
    public final byte zzb(int i7) {
        return ((zzgxw) this).zza[this.zzc + i7];
    }

    @Override // com.google.android.gms.internal.ads.zzgxw
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgxw, com.google.android.gms.internal.ads.zzgxz
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgxw, com.google.android.gms.internal.ads.zzgxz
    public final void zze(byte[] bArr, int i7, int i9, int i10) {
        System.arraycopy(((zzgxw) this).zza, this.zzc + i7, bArr, i9, i10);
    }
}
