package com.google.android.gms.internal.ads;

import com.yy.mobile.rollingtextview.CharOrder;
import java.io.IOException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
final class zzgaz extends zzgbc {
    final char[] zza;

    private zzgaz(zzgay zzgayVar) {
        super(zzgayVar, null);
        this.zza = new char[512];
        zzfvp.zze(zzgayVar.zzf.length == 16);
        for (int i7 = 0; i7 < 256; i7++) {
            this.zza[i7] = zzgayVar.zza(i7 >>> 4);
            this.zza[i7 | 256] = zzgayVar.zza(i7 & 15);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbc, com.google.android.gms.internal.ads.zzgbd
    public final int zza(byte[] bArr, CharSequence charSequence) throws zzgbb {
        if (charSequence.length() % 2 == 1) {
            throw new zzgbb(AbstractC3879d.k(charSequence.length(), "Invalid input length "));
        }
        int i7 = 0;
        int i9 = 0;
        while (i7 < charSequence.length()) {
            zzgay zzgayVar = this.zzb;
            bArr[i9] = (byte) (zzgayVar.zzb(charSequence.charAt(i7 + 1)) | (zzgayVar.zzb(charSequence.charAt(i7)) << 4));
            i7 += 2;
            i9++;
        }
        return i9;
    }

    @Override // com.google.android.gms.internal.ads.zzgbc
    public final zzgbd zzb(zzgay zzgayVar, Character ch) {
        return new zzgaz(zzgayVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgbc, com.google.android.gms.internal.ads.zzgbd
    public final void zzc(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException {
        zzfvp.zzk(0, i9, bArr.length);
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = bArr[i10] & 255;
            char[] cArr = this.zza;
            appendable.append(cArr[i11]);
            appendable.append(cArr[i11 | 256]);
        }
    }

    public zzgaz(String str, String str2) {
        this(new zzgay("base16()", CharOrder.Hex.toCharArray()));
    }
}
