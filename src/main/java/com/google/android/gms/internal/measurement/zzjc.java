package com.google.android.gms.internal.measurement;

import Z1.a;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzjc extends zzil {
    private static final Logger zzb = Logger.getLogger(zzjc.class.getName());
    private static final boolean zzc = zzml.zzc();
    zzjf zza;

    public static class zza extends zzjc {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        public zza(byte[] bArr, int i7, int i9) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i9) | i9) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i9)));
            }
            this.zzb = bArr;
            this.zzd = 0;
            this.zzc = i9;
        }

        private final void zzc(byte[] bArr, int i7, int i9) throws IOException {
            try {
                System.arraycopy(bArr, i7, this.zzb, this.zzd, i9);
                this.zzd += i9;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), Integer.valueOf(i9)), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzb(byte[] bArr, int i7, int i9) throws IOException {
            zzc(i9);
            zzc(bArr, 0, i9);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzd(int i7, int i9) throws IOException {
            zzc(i7, 0);
            zzc(i9);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(byte b8) throws IOException {
            int i7;
            int i9 = this.zzd;
            try {
                i7 = i9 + 1;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
            }
            try {
                this.zzb[i9] = b8;
                this.zzd = i7;
            } catch (IndexOutOfBoundsException e10) {
                e = e10;
                i9 = i7;
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(i9), Integer.valueOf(this.zzc), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzb(int i7, int i9) throws IOException {
            zzc(i7, 0);
            zzb(i9);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzb(int i7) throws IOException {
            if (i7 >= 0) {
                zzc(i7);
            } else {
                zzb(i7);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzc(int i7, int i9) throws IOException {
            zzc((i7 << 3) | i9);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzc(int i7) throws IOException {
            while ((i7 & (-128)) != 0) {
                try {
                    byte[] bArr = this.zzb;
                    int i9 = this.zzd;
                    this.zzd = i9 + 1;
                    bArr[i9] = (byte) (i7 | 128);
                    i7 >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
                }
            }
            byte[] bArr2 = this.zzb;
            int i10 = this.zzd;
            this.zzd = i10 + 1;
            bArr2[i10] = (byte) i7;
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, boolean z3) throws IOException {
            zzc(i7, 0);
            zza(z3 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzb(int i7, zzik zzikVar) throws IOException {
            zzc(1, 3);
            zzd(2, i7);
            zza(3, zzikVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, zzik zzikVar) throws IOException {
            zzc(i7, 2);
            zza(zzikVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(zzik zzikVar) throws IOException {
            zzc(zzikVar.zzb());
            zzikVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzb(int i7, long j) throws IOException {
            zzc(i7, 0);
            zzb(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, int i9) throws IOException {
            zzc(i7, 5);
            zza(i9);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zzb(long j) throws IOException {
            if (zzjc.zzc && zza() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i7 = this.zzd;
                    this.zzd = i7 + 1;
                    zzml.zza(bArr, i7, (byte) (((int) j) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i9 = this.zzd;
                this.zzd = i9 + 1;
                zzml.zza(bArr2, i9, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.zzb;
                    int i10 = this.zzd;
                    this.zzd = i10 + 1;
                    bArr3[i10] = (byte) (((int) j) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
                }
            }
            byte[] bArr4 = this.zzb;
            int i11 = this.zzd;
            this.zzd = i11 + 1;
            bArr4[i11] = (byte) j;
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i9 = this.zzd;
                int i10 = i9 + 1;
                this.zzd = i10;
                bArr[i9] = (byte) i7;
                int i11 = i9 + 2;
                this.zzd = i11;
                bArr[i10] = (byte) (i7 >> 8);
                int i12 = i9 + 3;
                this.zzd = i12;
                bArr[i11] = (byte) (i7 >> 16);
                this.zzd = i9 + 4;
                bArr[i12] = (byte) (i7 >>> 24);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, long j) throws IOException {
            zzc(i7, 1);
            zza(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(long j) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i7 = this.zzd;
                int i9 = i7 + 1;
                this.zzd = i9;
                bArr[i7] = (byte) j;
                int i10 = i7 + 2;
                this.zzd = i10;
                bArr[i9] = (byte) (j >> 8);
                int i11 = i7 + 3;
                this.zzd = i11;
                bArr[i10] = (byte) (j >> 16);
                int i12 = i7 + 4;
                this.zzd = i12;
                bArr[i11] = (byte) (j >> 24);
                int i13 = i7 + 5;
                this.zzd = i13;
                bArr[i12] = (byte) (j >> 32);
                int i14 = i7 + 6;
                this.zzd = i14;
                bArr[i13] = (byte) (j >> 40);
                int i15 = i7 + 7;
                this.zzd = i15;
                bArr[i14] = (byte) (j >> 48);
                this.zzd = i7 + 8;
                bArr[i15] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zzd), Integer.valueOf(this.zzc), 1), e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzil
        public final void zza(byte[] bArr, int i7, int i9) throws IOException {
            zzc(bArr, i7, i9);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, zzlc zzlcVar, zzlu zzluVar) throws IOException {
            zzc(i7, 2);
            zzc(((zzib) zzlcVar).zza(zzluVar));
            zzluVar.zza(zzlcVar, this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(zzlc zzlcVar) throws IOException {
            zzc(zzlcVar.zzcb());
            zzlcVar.zza(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, zzlc zzlcVar) throws IOException {
            zzc(1, 3);
            zzd(2, i7);
            zzc(3, 2);
            zza(zzlcVar);
            zzc(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(int i7, String str) throws IOException {
            zzc(i7, 2);
            zza(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzjc
        public final void zza(String str) throws IOException {
            int i7 = this.zzd;
            try {
                int iZzj = zzjc.zzj(str.length() * 3);
                int iZzj2 = zzjc.zzj(str.length());
                if (iZzj2 == iZzj) {
                    int i9 = i7 + iZzj2;
                    this.zzd = i9;
                    int iZza = zzmp.zza(str, this.zzb, i9, zza());
                    this.zzd = i7;
                    zzc((iZza - i7) - iZzj2);
                    this.zzd = iZza;
                    return;
                }
                zzc(zzmp.zza(str));
                this.zzd = zzmp.zza(str, this.zzb, this.zzd, zza());
            } catch (zzmt e2) {
                this.zzd = i7;
                zza(str, e2);
            } catch (IndexOutOfBoundsException e10) {
                throw new zzb(e10);
            }
        }
    }

    public static class zzb extends IOException {
        public zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public zzb(String str, Throwable th) {
            super(a.l("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }
    }

    public static int zza(double d9) {
        return 8;
    }

    public static int zzb(int i7, boolean z3) {
        return zzj(i7 << 3) + 1;
    }

    public static int zzc(long j) {
        return 8;
    }

    public static int zzd(int i7) {
        return zzg(i7);
    }

    public static int zze(int i7) {
        return 4;
    }

    public static int zzf(int i7, int i9) {
        return zzj(i7 << 3) + 4;
    }

    public static int zzg(int i7) {
        return 4;
    }

    public static int zzh(int i7, int i9) {
        return zzj(i7 << 3) + 4;
    }

    private static long zzi(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzj(int i7, int i9) {
        return zzj(i9) + zzj(i7 << 3);
    }

    private static int zzl(int i7) {
        return (i7 >> 31) ^ (i7 << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b8) throws IOException;

    public abstract void zza(int i7) throws IOException;

    public abstract void zza(int i7, int i9) throws IOException;

    public abstract void zza(int i7, long j) throws IOException;

    public abstract void zza(int i7, zzik zzikVar) throws IOException;

    public abstract void zza(int i7, zzlc zzlcVar) throws IOException;

    public abstract void zza(int i7, zzlc zzlcVar, zzlu zzluVar) throws IOException;

    public abstract void zza(int i7, String str) throws IOException;

    public abstract void zza(int i7, boolean z3) throws IOException;

    public abstract void zza(long j) throws IOException;

    public abstract void zza(zzik zzikVar) throws IOException;

    public abstract void zza(zzlc zzlcVar) throws IOException;

    public abstract void zza(String str) throws IOException;

    public abstract void zzb(int i7) throws IOException;

    public abstract void zzb(int i7, int i9) throws IOException;

    public abstract void zzb(int i7, long j) throws IOException;

    public abstract void zzb(int i7, zzik zzikVar) throws IOException;

    public abstract void zzb(long j) throws IOException;

    public abstract void zzb(byte[] bArr, int i7, int i9) throws IOException;

    public abstract void zzc(int i7) throws IOException;

    public abstract void zzc(int i7, int i9) throws IOException;

    public abstract void zzd(int i7, int i9) throws IOException;

    public final void zzk(int i7, int i9) throws IOException {
        zzd(i7, zzl(i9));
    }

    private zzjc() {
    }

    public static int zza(float f5) {
        return 4;
    }

    public static int zzb(zzik zzikVar) {
        int iZzb = zzikVar.zzb();
        return zzj(iZzb) + iZzb;
    }

    public static int zzd(int i7, long j) {
        return zzg(j) + zzj(i7 << 3);
    }

    public static int zze(long j) {
        return 8;
    }

    public static int zzf(int i7) {
        return zzg(i7);
    }

    public static int zzg(int i7, int i9) {
        return zzg(i9) + zzj(i7 << 3);
    }

    public static int zzh(int i7) {
        return zzj(zzl(i7));
    }

    public static int zzi(int i7, int i9) {
        return zzj(zzl(i9)) + zzj(i7 << 3);
    }

    public final void zzk(int i7) throws IOException {
        zzc(zzl(i7));
    }

    public static int zza(boolean z3) {
        return 1;
    }

    public static int zzc(int i7, zzik zzikVar) {
        int iZzj = zzj(i7 << 3);
        int iZzb = zzikVar.zzb();
        return zzj(iZzb) + iZzb + iZzj;
    }

    public static int zze(int i7, int i9) {
        return zzg(i9) + zzj(i7 << 3);
    }

    public static int zzf(int i7, long j) {
        return zzg(zzi(j)) + zzj(i7 << 3);
    }

    public static int zzj(int i7) {
        return (352 - (Integer.numberOfLeadingZeros(i7) * 9)) >>> 6;
    }

    public final void zzh(int i7, long j) throws IOException {
        zzb(i7, zzi(j));
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzj(length) + length;
    }

    @Deprecated
    public static int zzb(int i7, zzlc zzlcVar, zzlu zzluVar) {
        return ((zzib) zzlcVar).zza(zzluVar) + (zzj(i7 << 3) << 1);
    }

    public static int zzd(long j) {
        return zzg(j);
    }

    public static int zzg(int i7, long j) {
        return zzg(j) + zzj(i7 << 3);
    }

    public static int zzi(int i7) {
        return zzj(i7 << 3);
    }

    public final void zzh(long j) throws IOException {
        zzb(zzi(j));
    }

    public static int zzd(int i7, zzik zzikVar) {
        return zzc(3, zzikVar) + zzj(2, i7) + (zzj(8) << 1);
    }

    public static int zze(int i7, long j) {
        return zzj(i7 << 3) + 8;
    }

    public static int zzf(long j) {
        return zzg(zzi(j));
    }

    public static int zza(int i7, double d9) {
        return zzj(i7 << 3) + 8;
    }

    @Deprecated
    public static int zzb(zzlc zzlcVar) {
        return zzlcVar.zzcb();
    }

    public static int zzc(int i7, long j) {
        return zzj(i7 << 3) + 8;
    }

    public static int zzg(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int zza(int i7, float f5) {
        return zzj(i7 << 3) + 4;
    }

    public static int zzb(int i7, zzkk zzkkVar) {
        int iZzj = zzj(i7 << 3);
        int iZza = zzkkVar.zza();
        return zzj(iZza) + iZza + iZzj;
    }

    public static int zzc(int i7, zzlc zzlcVar, zzlu zzluVar) {
        return zza(zzlcVar, zzluVar) + zzj(i7 << 3);
    }

    public static int zza(int i7, zzkk zzkkVar) {
        return zzb(3, zzkkVar) + zzj(2, i7) + (zzj(8) << 1);
    }

    public static int zzc(zzlc zzlcVar) {
        int iZzcb = zzlcVar.zzcb();
        return zzj(iZzcb) + iZzcb;
    }

    public static int zzb(int i7, zzlc zzlcVar) {
        return zzc(zzlcVar) + zzj(24) + zzj(2, i7) + (zzj(8) << 1);
    }

    public static int zza(zzkk zzkkVar) {
        int iZza = zzkkVar.zza();
        return zzj(iZza) + iZza;
    }

    public static int zza(zzlc zzlcVar, zzlu zzluVar) {
        int iZza = ((zzib) zzlcVar).zza(zzluVar);
        return zzj(iZza) + iZza;
    }

    public static int zzb(int i7, String str) {
        return zzb(str) + zzj(i7 << 3);
    }

    public final void zza(String str, zzmt zzmtVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzmtVar);
        byte[] bytes = str.getBytes(zzjv.zza);
        try {
            zzc(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzb(e2);
        }
    }

    public static int zzb(String str) {
        int length;
        try {
            length = zzmp.zza(str);
        } catch (zzmt unused) {
            length = str.getBytes(zzjv.zza).length;
        }
        return zzj(length) + length;
    }

    public static zzjc zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzb(boolean z3) throws IOException {
        zza(z3 ? (byte) 1 : (byte) 0);
    }

    public final void zzb(int i7, double d9) throws IOException {
        zza(i7, Double.doubleToRawLongBits(d9));
    }

    public final void zzb(double d9) throws IOException {
        zza(Double.doubleToRawLongBits(d9));
    }

    public final void zzb(int i7, float f5) throws IOException {
        zza(i7, Float.floatToRawIntBits(f5));
    }

    public final void zzb(float f5) throws IOException {
        zza(Float.floatToRawIntBits(f5));
    }
}
