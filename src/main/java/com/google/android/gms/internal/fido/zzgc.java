package com.google.android.gms.internal.fido;

import com.yy.mobile.rollingtextview.CharOrder;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgc extends zzge {
    final char[] zza;

    private zzgc(zzgb zzgbVar) {
        super(zzgbVar, null);
        this.zza = new char[512];
        zzbm.zzc(zzgbVar.zzf.length == 16);
        for (int i7 = 0; i7 < 256; i7++) {
            this.zza[i7] = zzgbVar.zza(i7 >>> 4);
            this.zza[i7 | 256] = zzgbVar.zza(i7 & 15);
        }
    }

    @Override // com.google.android.gms.internal.fido.zzge
    public final zzgf zza(zzgb zzgbVar, Character ch) {
        return new zzgc(zzgbVar);
    }

    @Override // com.google.android.gms.internal.fido.zzge, com.google.android.gms.internal.fido.zzgf
    public final void zzb(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException {
        zzbm.zze(0, i9, bArr.length);
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = bArr[i10] & 255;
            appendable.append(this.zza[i11]);
            appendable.append(this.zza[i11 | 256]);
        }
    }

    public zzgc(String str, String str2) {
        this(new zzgb("base16()", CharOrder.Hex.toCharArray()));
    }
}
