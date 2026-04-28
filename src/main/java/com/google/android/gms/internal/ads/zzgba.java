package com.google.android.gms.internal.ads;

import java.io.IOException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzgba extends zzgbc {
    private zzgba(zzgay zzgayVar, Character ch) {
        super(zzgayVar, ch);
        zzfvp.zze(zzgayVar.zzf.length == 64);
    }

    @Override // com.google.android.gms.internal.ads.zzgbc, com.google.android.gms.internal.ads.zzgbd
    public final int zza(byte[] bArr, CharSequence charSequence) throws zzgbb {
        CharSequence charSequenceZzg = zzg(charSequence);
        int length = charSequenceZzg.length();
        zzgay zzgayVar = this.zzb;
        if (!zzgayVar.zzd(length)) {
            throw new zzgbb(AbstractC3879d.k(charSequenceZzg.length(), "Invalid input length "));
        }
        int i7 = 0;
        int i9 = 0;
        while (i7 < charSequenceZzg.length()) {
            int i10 = i9 + 1;
            int iZzb = (zzgayVar.zzb(charSequenceZzg.charAt(i7 + 1)) << 12) | (zzgayVar.zzb(charSequenceZzg.charAt(i7)) << 18);
            bArr[i9] = (byte) (iZzb >>> 16);
            int i11 = i7 + 2;
            if (i11 < charSequenceZzg.length()) {
                int i12 = i7 + 3;
                int iZzb2 = iZzb | (zzgayVar.zzb(charSequenceZzg.charAt(i11)) << 6);
                int i13 = i9 + 2;
                bArr[i10] = (byte) ((iZzb2 >>> 8) & 255);
                if (i12 < charSequenceZzg.length()) {
                    i7 += 4;
                    i9 += 3;
                    bArr[i13] = (byte) ((iZzb2 | zzgayVar.zzb(charSequenceZzg.charAt(i12))) & 255);
                } else {
                    i9 = i13;
                    i7 = i12;
                }
            } else {
                i7 = i11;
                i9 = i10;
            }
        }
        return i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgbc
    public final zzgbd zzb(zzgay zzgayVar, Character ch) {
        return new zzgba(zzgayVar, ch);
    }

    @Override // com.google.android.gms.internal.ads.zzgbc, com.google.android.gms.internal.ads.zzgbd
    public final void zzc(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException {
        int i10 = 0;
        zzfvp.zzk(0, i9, bArr.length);
        for (int i11 = i9; i11 >= 3; i11 -= 3) {
            int i12 = bArr[i10] & 255;
            int i13 = bArr[i10 + 1] & 255;
            int i14 = bArr[i10 + 2] & 255;
            zzgay zzgayVar = this.zzb;
            int i15 = (i13 << 8) | (i12 << 16) | i14;
            appendable.append(zzgayVar.zza(i15 >>> 18));
            appendable.append(zzgayVar.zza((i15 >>> 12) & 63));
            appendable.append(zzgayVar.zza((i15 >>> 6) & 63));
            appendable.append(zzgayVar.zza(i15 & 63));
            i10 += 3;
        }
        if (i10 < i9) {
            zzh(appendable, bArr, i10, i9 - i10);
        }
    }

    public zzgba(String str, String str2, Character ch) {
        this(new zzgay(str, str2.toCharArray()), ch);
    }
}
