package com.google.android.gms.internal.play_billing;

import Z1.a;
import com.applovin.impl.N;
import com.mbridge.msdk.video.bt.component.e;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgk implements Iterable, Serializable {
    public static final zzgk zzb = new zzgi(zzhp.zzb);
    private int zza = 0;

    static {
        int i7 = zzfy.zza;
    }

    public static int zzh(int i7, int i9, int i10) {
        int i11 = i9 - i7;
        if ((i7 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4549a.e(i7, "Beginning index: ", " < 0"));
        }
        if (i9 < i7) {
            throw new IndexOutOfBoundsException(a.e(i7, i9, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(a.e(i9, i10, "End index: ", " >= "));
    }

    public static zzgk zzj(byte[] bArr, int i7, int i9) {
        zzh(i7, i7 + i9, bArr.length);
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return new zzgi(bArr2);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZze = this.zza;
        if (iZze == 0) {
            int iZzd = zzd();
            iZze = zze(iZzd, 0, iZzd);
            if (iZze == 0) {
                iZze = 1;
            }
            this.zza = iZze;
        }
        return iZze;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzgd(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return e.i(N.o(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? zzjh.zza(this) : zzjh.zza(zzf(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i7);

    public abstract byte zzb(int i7);

    public abstract int zzd();

    public abstract int zze(int i7, int i9, int i10);

    public abstract zzgk zzf(int i7, int i9);

    public abstract void zzg(zzgc zzgcVar) throws IOException;

    public final int zzi() {
        return this.zza;
    }
}
