package com.google.android.gms.internal.measurement;

import java.io.IOException;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
final class zziz extends zziw {
    private final byte[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    private final void zzaa() {
        int i7 = this.zze + this.zzf;
        this.zze = i7;
        int i9 = i7 - this.zzh;
        int i10 = this.zzj;
        if (i9 <= i10) {
            this.zzf = 0;
            return;
        }
        int i11 = i9 - i10;
        this.zzf = i11;
        this.zze = i7 - i11;
    }

    private final byte zzv() throws IOException {
        int i7 = this.zzg;
        if (i7 == this.zze) {
            throw zzkb.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i7 + 1;
        return bArr[i7];
    }

    private final int zzw() throws IOException {
        int i7 = this.zzg;
        if (this.zze - i7 < 4) {
            throw zzkb.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i7 + 4;
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    private final int zzx() throws IOException {
        int i7;
        int i9 = this.zzg;
        int i10 = this.zze;
        if (i10 != i9) {
            byte[] bArr = this.zzd;
            int i11 = i9 + 1;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.zzg = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                if (i13 < 0) {
                    i7 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        i7 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i7 = (-2080896) ^ i17;
                        } else {
                            i14 = i9 + 5;
                            byte b10 = bArr[i16];
                            int i18 = (i17 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i7 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i18;
                            }
                            i7 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.zzg = i12;
                return i7;
            }
        }
        return (int) zzm();
    }

    private final long zzy() throws IOException {
        int i7 = this.zzg;
        if (this.zze - i7 < 8) {
            throw zzkb.zzi();
        }
        byte[] bArr = this.zzd;
        this.zzg = i7 + 8;
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    private final long zzz() throws IOException {
        long j;
        long j9;
        long j10;
        int i7 = this.zzg;
        int i9 = this.zze;
        if (i9 != i7) {
            byte[] bArr = this.zzd;
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 >= 0) {
                this.zzg = i10;
                return b8;
            }
            if (i9 - i10 >= 9) {
                int i11 = i7 + 2;
                int i12 = (bArr[i10] << 7) ^ b8;
                if (i12 < 0) {
                    j = i12 ^ (-128);
                } else {
                    int i13 = i7 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        j = i14 ^ 16256;
                        i11 = i13;
                    } else {
                        int i15 = i7 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            long j11 = (-2080896) ^ i16;
                            i11 = i15;
                            j = j11;
                        } else {
                            long j12 = i16;
                            i11 = i7 + 5;
                            long j13 = j12 ^ (((long) bArr[i15]) << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                int i17 = i7 + 6;
                                long j14 = j13 ^ (((long) bArr[i11]) << 35);
                                if (j14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    i11 = i7 + 7;
                                    j13 = j14 ^ (((long) bArr[i17]) << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i17 = i7 + 8;
                                        j14 = j13 ^ (((long) bArr[i11]) << 49);
                                        if (j14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i11 = i7 + 9;
                                            long j15 = (j14 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                int i18 = i7 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i11 = i18;
                                                }
                                            }
                                            j = j15;
                                        }
                                    }
                                }
                                j = j14 ^ j9;
                                i11 = i17;
                            }
                            j = j13 ^ j10;
                        }
                    }
                }
                this.zzg = i11;
                return j;
            }
        }
        return zzm();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzw());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzc() {
        return this.zzg - this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzd() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zze() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzf() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzg() throws IOException {
        return zzw();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzh() throws IOException {
        return zziw.zza(zzx());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzi() throws IOException {
        if (zzt()) {
            this.zzi = 0;
            return 0;
        }
        int iZzx = zzx();
        this.zzi = iZzx;
        if ((iZzx >>> 3) != 0) {
            return iZzx;
        }
        throw zzkb.zzc();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzk() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzl() throws IOException {
        return zzz();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzm() throws IOException {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte bZzv = zzv();
            j |= ((long) (bZzv & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((bZzv & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw zzkb.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzn() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzo() throws IOException {
        return zziw.zza(zzz());
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final long zzp() throws IOException {
        return zzz();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // com.google.android.gms.internal.measurement.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.zzik zzq() throws java.io.IOException {
        /*
            r3 = this;
            int r0 = r3.zzx()
            if (r0 <= 0) goto L19
            int r1 = r3.zze
            int r2 = r3.zzg
            int r1 = r1 - r2
            if (r0 > r1) goto L19
            byte[] r1 = r3.zzd
            com.google.android.gms.internal.measurement.zzik r1 = com.google.android.gms.internal.measurement.zzik.zza(r1, r2, r0)
            int r2 = r3.zzg
            int r2 = r2 + r0
            r3.zzg = r2
            return r1
        L19:
            if (r0 != 0) goto L1e
            com.google.android.gms.internal.measurement.zzik r0 = com.google.android.gms.internal.measurement.zzik.zza
            return r0
        L1e:
            if (r0 <= 0) goto L31
            int r1 = r3.zze
            int r2 = r3.zzg
            int r1 = r1 - r2
            if (r0 > r1) goto L31
            int r0 = r0 + r2
            r3.zzg = r0
            byte[] r1 = r3.zzd
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r0)
            goto L37
        L31:
            if (r0 > 0) goto L41
            if (r0 != 0) goto L3c
            byte[] r0 = com.google.android.gms.internal.measurement.zzjv.zzb
        L37:
            com.google.android.gms.internal.measurement.zzik r0 = com.google.android.gms.internal.measurement.zzik.zzb(r0)
            return r0
        L3c:
            com.google.android.gms.internal.measurement.zzkb r0 = com.google.android.gms.internal.measurement.zzkb.zzf()
            throw r0
        L41:
            com.google.android.gms.internal.measurement.zzkb r0 = com.google.android.gms.internal.measurement.zzkb.zzi()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zziz.zzq():com.google.android.gms.internal.measurement.zzik");
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final String zzr() throws IOException {
        int iZzx = zzx();
        if (iZzx > 0) {
            int i7 = this.zze;
            int i9 = this.zzg;
            if (iZzx <= i7 - i9) {
                String str = new String(this.zzd, i9, iZzx, zzjv.zza);
                this.zzg += iZzx;
                return str;
            }
        }
        if (iZzx == 0) {
            return "";
        }
        if (iZzx < 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final String zzs() throws IOException {
        int iZzx = zzx();
        if (iZzx > 0) {
            int i7 = this.zze;
            int i9 = this.zzg;
            if (iZzx <= i7 - i9) {
                String strZzb = zzmp.zzb(this.zzd, i9, iZzx);
                this.zzg += iZzx;
                return strZzb;
            }
        }
        if (iZzx == 0) {
            return "";
        }
        if (iZzx <= 0) {
            throw zzkb.zzf();
        }
        throw zzkb.zzi();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zzt() throws IOException {
        return this.zzg == this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zzu() throws IOException {
        return zzz() != 0;
    }

    private zziz(byte[] bArr, int i7, int i9, boolean z3) {
        super();
        this.zzj = Integer.MAX_VALUE;
        this.zzd = bArr;
        this.zze = i9 + i7;
        this.zzg = i7;
        this.zzh = i7;
    }

    private final void zzf(int i7) throws IOException {
        if (i7 >= 0) {
            int i9 = this.zze;
            int i10 = this.zzg;
            if (i7 <= i9 - i10) {
                this.zzg = i10 + i7;
                return;
            }
        }
        if (i7 >= 0) {
            throw zzkb.zzi();
        }
        throw zzkb.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final int zzb(int i7) throws zzkb {
        if (i7 < 0) {
            throw zzkb.zzf();
        }
        int iZzc = i7 + zzc();
        if (iZzc < 0) {
            throw zzkb.zzg();
        }
        int i9 = this.zzj;
        if (iZzc > i9) {
            throw zzkb.zzi();
        }
        this.zzj = iZzc;
        zzaa();
        return i9;
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final void zzc(int i7) throws zzkb {
        if (this.zzi != i7) {
            throw zzkb.zzb();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final void zzd(int i7) {
        this.zzj = i7;
        zzaa();
    }

    @Override // com.google.android.gms.internal.measurement.zziw
    public final boolean zze(int i7) throws IOException {
        boolean zZze;
        int i9 = i7 & 7;
        int i10 = 0;
        if (i9 == 0) {
            if (this.zze - this.zzg < 10) {
                while (i10 < 10) {
                    if (zzv() < 0) {
                        i10++;
                    }
                }
                throw zzkb.zze();
            }
            while (i10 < 10) {
                byte[] bArr = this.zzd;
                int i11 = this.zzg;
                this.zzg = i11 + 1;
                if (bArr[i11] < 0) {
                    i10++;
                }
            }
            throw zzkb.zze();
            return true;
        }
        if (i9 == 1) {
            zzf(8);
            return true;
        }
        if (i9 == 2) {
            zzf(zzx());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw zzkb.zza();
            }
            zzf(4);
            return true;
        }
        do {
            int iZzi = zzi();
            if (iZzi == 0) {
                break;
            }
            int i12 = this.zza;
            if (i12 >= this.zzb) {
                throw zzkb.zzh();
            }
            this.zza = i12 + 1;
            zZze = zze(iZzi);
            this.zza--;
        } while (zZze);
        zzc(((i7 >>> 3) << 3) | 4);
        return true;
    }
}
