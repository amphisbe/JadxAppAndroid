package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
class zzgxw extends zzgxv {
    protected final byte[] zza;

    public zzgxw(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzgxz) || zzd() != ((zzgxz) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzgxw)) {
            return obj.equals(this);
        }
        zzgxw zzgxwVar = (zzgxw) obj;
        int iZzr = zzr();
        int iZzr2 = zzgxwVar.zzr();
        if (iZzr == 0 || iZzr2 == 0 || iZzr == iZzr2) {
            return zzg(zzgxwVar, 0, zzd());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public byte zza(int i7) {
        return this.zza[i7];
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public byte zzb(int i7) {
        return this.zza[i7];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public void zze(byte[] bArr, int i7, int i9, int i10) {
        System.arraycopy(this.zza, i7, bArr, i9, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzg(zzgxz zzgxzVar, int i7, int i9) {
        if (i9 > zzgxzVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i9 + zzd());
        }
        int i10 = i7 + i9;
        if (i10 > zzgxzVar.zzd()) {
            int iZzd = zzgxzVar.zzd();
            StringBuilder sbS = AbstractC3879d.s("Ran off end of other: ", i7, ", ", i9, ", ");
            sbS.append(iZzd);
            throw new IllegalArgumentException(sbS.toString());
        }
        if (!(zzgxzVar instanceof zzgxw)) {
            return zzgxzVar.zzk(i7, i10).equals(zzk(0, i9));
        }
        zzgxw zzgxwVar = (zzgxw) zzgxzVar;
        byte[] bArr = this.zza;
        byte[] bArr2 = zzgxwVar.zza;
        int iZzc = zzc() + i9;
        int iZzc2 = zzc();
        int iZzc3 = zzgxwVar.zzc() + i7;
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final int zzi(int i7, int i9, int i10) {
        return zzgzu.zzb(i7, this.zza, zzc() + i9, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final int zzj(int i7, int i9, int i10) {
        int iZzc = zzc() + i9;
        return zzhcj.zzf(i7, this.zza, iZzc, i10 + iZzc);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final zzgxz zzk(int i7, int i9) {
        int iZzq = zzgxz.zzq(i7, i9, zzd());
        return iZzq == 0 ? zzgxz.zzb : new zzgxt(this.zza, zzc() + i7, iZzq);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final zzgyf zzl() {
        return zzgyf.zzH(this.zza, zzc(), zzd(), true);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final String zzm(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final ByteBuffer zzn() {
        return ByteBuffer.wrap(this.zza, zzc(), zzd()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final void zzo(zzgxq zzgxqVar) throws IOException {
        zzgxqVar.zza(this.zza, zzc(), zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzgxz
    public final boolean zzp() {
        int iZzc = zzc();
        return zzhcj.zzi(this.zza, iZzc, zzd() + iZzc);
    }
}
