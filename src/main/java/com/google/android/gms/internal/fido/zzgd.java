package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgd extends zzge {
    private zzgd(zzgb zzgbVar, Character ch) {
        super(zzgbVar, ch);
        zzbm.zzc(zzgbVar.zzf.length == 64);
    }

    @Override // com.google.android.gms.internal.fido.zzge
    public final zzgf zza(zzgb zzgbVar, Character ch) {
        return new zzgd(zzgbVar, ch);
    }

    @Override // com.google.android.gms.internal.fido.zzge, com.google.android.gms.internal.fido.zzgf
    public final void zzb(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException {
        int i10 = 0;
        zzbm.zze(0, i9, bArr.length);
        for (int i11 = i9; i11 >= 3; i11 -= 3) {
            int i12 = bArr[i10] & 255;
            int i13 = ((bArr[i10 + 1] & 255) << 8) | (i12 << 16) | (bArr[i10 + 2] & 255);
            appendable.append(this.zzb.zza(i13 >>> 18));
            appendable.append(this.zzb.zza((i13 >>> 12) & 63));
            appendable.append(this.zzb.zza((i13 >>> 6) & 63));
            appendable.append(this.zzb.zza(i13 & 63));
            i10 += 3;
        }
        if (i10 < i9) {
            zze(appendable, bArr, i10, i9 - i10);
        }
    }

    public zzgd(String str, String str2, Character ch) {
        this(new zzgb(str, str2.toCharArray()), ch);
    }
}
