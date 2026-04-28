package com.google.android.gms.internal.ads;

import com.yy.mobile.rollingtextview.CharOrder;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgbd {
    private static final zzgbd zza;

    static {
        new zzgba("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
        new zzgba("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        new zzgbc("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        new zzgbc("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        zza = new zzgaz("base16()", CharOrder.Hex);
    }

    public static zzgbd zzi() {
        return zza;
    }

    public abstract int zza(byte[] bArr, CharSequence charSequence) throws zzgbb;

    public abstract void zzc(Appendable appendable, byte[] bArr, int i7, int i9) throws IOException;

    public abstract int zzd(int i7);

    public abstract int zze(int i7);

    public abstract zzgbd zzf();

    public CharSequence zzg(CharSequence charSequence) {
        throw null;
    }

    public final String zzj(byte[] bArr, int i7, int i9) {
        zzfvp.zzk(0, i9, bArr.length);
        StringBuilder sb2 = new StringBuilder(zze(i9));
        try {
            zzc(sb2, bArr, 0, i9);
            return sb2.toString();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final byte[] zzk(CharSequence charSequence) {
        try {
            CharSequence charSequenceZzg = zzg(charSequence);
            int iZzd = zzd(charSequenceZzg.length());
            byte[] bArr = new byte[iZzd];
            int iZza = zza(bArr, charSequenceZzg);
            if (iZza == iZzd) {
                return bArr;
            }
            byte[] bArr2 = new byte[iZza];
            System.arraycopy(bArr, 0, bArr2, 0, iZza);
            return bArr2;
        } catch (zzgbb e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
