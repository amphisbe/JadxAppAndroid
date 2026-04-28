package com.google.android.gms.internal.measurement;

import Z1.a;
import com.applovin.impl.N;
import com.mbridge.msdk.video.bt.component.e;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzik implements Serializable, Iterable<Byte> {
    public static final zzik zza = new zziv(zzjv.zzb);
    private static final zzir zzb = new zziu();
    private int zzc = 0;

    static {
        new zzim();
    }

    public static /* synthetic */ int zza(byte b8) {
        return b8 & 255;
    }

    public static zzik zzb(byte[] bArr) {
        return new zziv(bArr);
    }

    public static zzit zzc(int i7) {
        return new zzit(i7);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzc;
        if (iZzb == 0) {
            int iZzb2 = zzb();
            iZzb = zzb(iZzb2, 0, iZzb2);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzc = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzin(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return e.i(N.o(zzb(), "<ByteString@", hexString, " size=", " contents=\""), zzb() <= 50 ? zzmg.zza(this) : AbstractC3879d.m(zzmg.zza(zza(0, 47)), "..."), "\">");
    }

    public abstract byte zza(int i7);

    public abstract zzik zza(int i7, int i9);

    public abstract void zza(zzil zzilVar) throws IOException;

    public abstract byte zzb(int i7);

    public abstract int zzb();

    public abstract int zzb(int i7, int i9, int i10);

    public static int zza(int i7, int i9, int i10) {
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

    public final int zza() {
        return this.zzc;
    }

    public static zzik zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static zzik zza(byte[] bArr, int i7, int i9) {
        zza(i7, i7 + i9, bArr.length);
        return new zziv(zzb.zza(bArr, i7, i9));
    }

    public static zzik zza(String str) {
        return new zziv(str.getBytes(zzjv.zza));
    }
}
