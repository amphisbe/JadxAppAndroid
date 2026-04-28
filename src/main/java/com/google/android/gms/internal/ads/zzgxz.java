package com.google.android.gms.internal.ads;

import com.applovin.impl.N;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgxz implements Iterable<Byte>, Serializable {
    public static final zzgxz zzb = new zzgxw(zzgzu.zzb);
    private int zza = 0;

    static {
        int i7 = zzgxm.zza;
    }

    private static zzgxz zzc(Iterator it, int i7) {
        if (i7 <= 0) {
            throw new IllegalArgumentException(AbstractC4549a.e(i7, "length (", ") must be >= 1"));
        }
        if (i7 == 1) {
            return (zzgxz) it.next();
        }
        int i9 = i7 >>> 1;
        zzgxz zzgxzVarZzc = zzc(it, i9);
        zzgxz zzgxzVarZzc2 = zzc(it, i7 - i9);
        if (Integer.MAX_VALUE - zzgxzVarZzc.zzd() >= zzgxzVarZzc2.zzd()) {
            return zzhbk.zzC(zzgxzVarZzc, zzgxzVarZzc2);
        }
        throw new IllegalArgumentException(Z1.a.e(zzgxzVarZzc.zzd(), zzgxzVarZzc2.zzd(), "ByteString would be too long: ", "+"));
    }

    public static int zzq(int i7, int i9, int i10) {
        int i11 = i9 - i7;
        if ((i7 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4549a.e(i7, "Beginning index: ", " < 0"));
        }
        if (i9 < i7) {
            throw new IndexOutOfBoundsException(Z1.a.e(i7, i9, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(Z1.a.e(i9, i10, "End index: ", " >= "));
    }

    public static zzgxx zzt() {
        return new zzgxx(128);
    }

    public static zzgxz zzu(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zzb : zzc(iterable.iterator(), size);
    }

    public static zzgxz zzv(byte[] bArr, int i7, int i9) {
        zzq(i7, i7 + i9, bArr.length);
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return new zzgxw(bArr2);
    }

    public static zzgxz zzw(String str) {
        return new zzgxw(str.getBytes(zzgzu.zza));
    }

    public static void zzy(int i7, int i9) {
        if (((i9 - (i7 + 1)) | i7) < 0) {
            if (i7 >= 0) {
                throw new ArrayIndexOutOfBoundsException(Z1.a.e(i7, i9, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC3879d.k(i7, "Index < 0: "));
        }
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zza;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zza = iZzi;
        }
        return iZzi;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return com.mbridge.msdk.video.bt.component.e.i(N.o(zzd(), "<ByteString@", hexString, " size=", " contents=\""), zzd() <= 50 ? zzhbv.zza(this) : zzhbv.zza(zzk(0, 47)).concat("..."), "\">");
    }

    public final byte[] zzA() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzgzu.zzb;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }

    public abstract byte zza(int i7);

    public abstract byte zzb(int i7);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i7, int i9, int i10);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i7, int i9, int i10);

    public abstract int zzj(int i7, int i9, int i10);

    public abstract zzgxz zzk(int i7, int i9);

    public abstract zzgyf zzl();

    public abstract String zzm(Charset charset);

    public abstract ByteBuffer zzn();

    public abstract void zzo(zzgxq zzgxqVar) throws IOException;

    public abstract boolean zzp();

    public final int zzr() {
        return this.zza;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
    public zzgxu iterator() {
        return new zzgxr(this);
    }

    public final String zzx() {
        return zzd() == 0 ? "" : zzm(zzgzu.zza);
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i7, int i9, int i10) {
        zzq(0, i10, zzd());
        zzq(i9, i9 + i10, bArr.length);
        if (i10 > 0) {
            zze(bArr, 0, i9, i10);
        }
    }
}
