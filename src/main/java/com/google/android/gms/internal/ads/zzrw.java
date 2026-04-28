package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrw extends zzco {
    private int zzd;
    private boolean zze;
    private int zzf;
    private long zzg;
    private byte[] zzi;
    private byte[] zzl;
    private int zzh = 0;
    private int zzj = 0;
    private int zzk = 0;

    public zzrw() {
        byte[] bArr = zzex.zzb;
        this.zzi = bArr;
        this.zzl = bArr;
    }

    private final int zzq(int i7) {
        int iZzr = ((zzr(2000000L) - this.zzh) * this.zzd) - (this.zzi.length >> 1);
        zzdd.zzf(iZzr >= 0);
        int iMin = (int) Math.min((i7 * 0.2f) + 0.5f, iZzr);
        int i9 = this.zzd;
        return (iMin / i9) * i9;
    }

    private final int zzr(long j) {
        return (int) ((j * ((long) this.zzb.zzb)) / 1000000);
    }

    private static int zzs(byte b8, byte b10) {
        return (b8 << 8) | (b10 & 255);
    }

    private final void zzt(boolean z3) {
        int i7;
        int length;
        int i9 = this.zzk;
        int length2 = this.zzi.length;
        if (i9 != length2) {
            if (!z3) {
                return;
            } else {
                z3 = true;
            }
        }
        if (this.zzh == 0) {
            if (z3) {
                zzu(i9, 3);
                length = i9;
            } else {
                zzdd.zzf(i9 >= (length2 >> 1));
                length = this.zzi.length >> 1;
                zzu(length, 0);
            }
            i7 = length;
        } else {
            int i10 = length2 >> 1;
            int i11 = i9 - i10;
            if (z3) {
                int iZzq = zzq(i11) + (this.zzi.length >> 1);
                zzu(iZzq, 2);
                int i12 = i10 + i11;
                i7 = iZzq;
                length = i12;
            } else {
                int iZzq2 = zzq(i11);
                zzu(iZzq2, 1);
                i7 = iZzq2;
                length = i11;
            }
        }
        zzdd.zzg(length % this.zzd == 0, "bytesConsumed is not aligned to frame size: %s" + length);
        zzdd.zzf(i9 >= i7);
        this.zzk -= length;
        int i13 = this.zzj + length;
        this.zzj = i13;
        this.zzj = i13 % this.zzi.length;
        int i14 = this.zzh;
        int i15 = this.zzd;
        this.zzh = (i7 / i15) + i14;
        this.zzg += (long) ((length - i7) / i15);
    }

    private final void zzu(int i7, int i9) {
        int i10;
        if (i7 == 0) {
            return;
        }
        zzdd.zzd(this.zzk >= i7);
        if (i9 == 2) {
            int i11 = this.zzj;
            int i12 = this.zzk;
            int i13 = i11 + i12;
            byte[] bArr = this.zzi;
            int length = bArr.length;
            if (i13 <= length) {
                System.arraycopy(bArr, i13 - i7, this.zzl, 0, i7);
            } else {
                int i14 = i12 - (length - i11);
                if (i14 >= i7) {
                    System.arraycopy(bArr, i14 - i7, this.zzl, 0, i7);
                } else {
                    int i15 = i7 - i14;
                    System.arraycopy(bArr, length - i15, this.zzl, 0, i15);
                    System.arraycopy(this.zzi, 0, this.zzl, i15, i14);
                }
            }
        } else {
            int i16 = this.zzj;
            int i17 = i16 + i7;
            byte[] bArr2 = this.zzi;
            int length2 = bArr2.length;
            if (i17 <= length2) {
                System.arraycopy(bArr2, i16, this.zzl, 0, i7);
            } else {
                int i18 = length2 - i16;
                System.arraycopy(bArr2, i16, this.zzl, 0, i18);
                System.arraycopy(this.zzi, 0, this.zzl, i18, i7 - i18);
            }
        }
        zzdd.zze(i7 % this.zzd == 0, "sizeToOutput is not aligned to frame size: " + i7);
        zzdd.zzf(this.zzj < this.zzi.length);
        byte[] bArr3 = this.zzl;
        zzdd.zze(i7 % this.zzd == 0, AbstractC3879d.k(i7, "byteOutput size is not aligned to frame size "));
        if (i9 != 3) {
            for (int i19 = 0; i19 < i7; i19 += 2) {
                int i20 = i19 + 1;
                int iZzs = zzs(bArr3[i20], bArr3[i19]);
                if (i9 == 0) {
                    i10 = ((((i19 * 1000) / (i7 - 1)) * (-90)) / 1000) + 100;
                } else {
                    i10 = 10;
                    if (i9 == 2) {
                        i10 = 10 + (((90000 * i19) / (i7 - 1)) / 1000);
                    }
                }
                int i21 = (iZzs * i10) / 100;
                if (i21 >= 32767) {
                    bArr3[i19] = -1;
                    bArr3[i20] = ByteCompanionObject.MAX_VALUE;
                } else if (i21 <= -32768) {
                    bArr3[i19] = 0;
                    bArr3[i20] = ByteCompanionObject.MIN_VALUE;
                } else {
                    bArr3[i19] = (byte) (i21 & 255);
                    bArr3[i20] = (byte) (i21 >> 8);
                }
            }
        }
        zzj(i7).put(bArr3, 0, i7).flip();
    }

    private static final boolean zzv(byte b8, byte b10) {
        return Math.abs(zzs(b8, b10)) > 1024;
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final void zze(ByteBuffer byteBuffer) {
        int iLimit;
        int i7;
        int iPosition;
        while (byteBuffer.hasRemaining() && !zzn()) {
            if (this.zzf != 0) {
                zzdd.zzf(this.zzj < this.zzi.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    } else {
                        if (zzv(byteBuffer.get(iPosition2), byteBuffer.get(iPosition2 - 1))) {
                            int i9 = this.zzd;
                            iLimit = (iPosition2 / i9) * i9;
                            break;
                        }
                        iPosition2 += 2;
                    }
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i10 = this.zzj;
                int i11 = this.zzk;
                int i12 = i10 + i11;
                int length = this.zzi.length;
                if (i12 < length) {
                    i7 = length - i12;
                } else {
                    i12 = i11 - (length - i10);
                    i7 = i10 - i12;
                }
                int iMin = Math.min(iPosition3, i7);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.zzi, i12, iMin);
                int i13 = this.zzk + iMin;
                this.zzk = i13;
                zzdd.zzf(i13 <= this.zzi.length);
                boolean z3 = iLimit < iLimit2 && iPosition3 < i7;
                zzt(z3);
                if (z3) {
                    this.zzf = 0;
                    this.zzh = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.zzi.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (zzv(byteBuffer.get(iLimit4), byteBuffer.get(iLimit4 - 1))) {
                            int i14 = this.zzd;
                            iPosition = ((iLimit4 / i14) * i14) + i14;
                            break;
                        }
                        iLimit4 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.zzf = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    zzj(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzco, com.google.android.gms.internal.ads.zzcn
    public final boolean zzg() {
        return super.zzg() && this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final zzcl zzi(zzcl zzclVar) throws zzcm {
        if (zzclVar.zzd == 2) {
            return zzclVar.zzb == -1 ? zzcl.zza : zzclVar;
        }
        throw new zzcm("Unhandled input format:", zzclVar);
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzk() {
        if (zzg()) {
            int i7 = this.zzb.zzc;
            this.zzd = i7 + i7;
            int iZzr = zzr(100000L) / 2;
            int i9 = this.zzd;
            int i10 = (iZzr / i9) * i9;
            int i11 = i10 + i10;
            if (this.zzi.length != i11) {
                this.zzi = new byte[i11];
                this.zzl = new byte[i11];
            }
        }
        this.zzf = 0;
        this.zzg = 0L;
        this.zzh = 0;
        this.zzj = 0;
        this.zzk = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzl() {
        if (this.zzk > 0) {
            zzt(true);
            this.zzh = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzco
    public final void zzm() {
        this.zze = false;
        byte[] bArr = zzex.zzb;
        this.zzi = bArr;
        this.zzl = bArr;
    }

    public final long zzo() {
        return this.zzg;
    }

    public final void zzp(boolean z3) {
        this.zze = z3;
    }
}
