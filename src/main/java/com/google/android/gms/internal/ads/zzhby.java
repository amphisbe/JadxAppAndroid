package com.google.android.gms.internal.ads;

import com.applovin.impl.N;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhby {
    private static final zzhby zza = new zzhby(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzhby(int i7, int[] iArr, Object[] objArr, boolean z3) {
        this.zze = -1;
        this.zzb = i7;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z3;
    }

    public static zzhby zzc() {
        return zza;
    }

    public static zzhby zze(zzhby zzhbyVar, zzhby zzhbyVar2) {
        int i7 = zzhbyVar.zzb + zzhbyVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzhbyVar.zzc, i7);
        System.arraycopy(zzhbyVar2.zzc, 0, iArrCopyOf, zzhbyVar.zzb, zzhbyVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzhbyVar.zzd, i7);
        System.arraycopy(zzhbyVar2.zzd, 0, objArrCopyOf, zzhbyVar.zzb, zzhbyVar2.zzb);
        return new zzhby(i7, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzhby zzf() {
        return new zzhby();
    }

    private final void zzn(int i7) {
        int[] iArr = this.zzc;
        if (i7 > iArr.length) {
            int i9 = this.zzb;
            int i10 = (i9 / 2) + i9;
            if (i10 >= i7) {
                i7 = i10;
            }
            if (i7 < 8) {
                i7 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i7);
            this.zzd = Arrays.copyOf(this.zzd, i7);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzhby)) {
            return false;
        }
        zzhby zzhbyVar = (zzhby) obj;
        int i7 = this.zzb;
        if (i7 == zzhbyVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzhbyVar.zzc;
            int i9 = 0;
            while (true) {
                if (i9 >= i7) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzhbyVar.zzd;
                    int i10 = this.zzb;
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (objArr[i11].equals(objArr2[i11])) {
                        }
                    }
                    return true;
                }
                if (iArr[i9] != iArr2[i9]) {
                    break;
                }
                i9++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.zzb;
        int i9 = i7 + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i10 = 17;
        for (int i11 = 0; i11 < i7; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        int i12 = ((i9 * 31) + i10) * 31;
        Object[] objArr = this.zzd;
        int i13 = this.zzb;
        for (int i14 = 0; i14 < i13; i14++) {
            iHashCode = (iHashCode * 31) + objArr[i14].hashCode();
        }
        return i12 + iHashCode;
    }

    public final int zza() {
        int iZzD;
        int iZzE;
        int iZzD2;
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iZzD3 = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            int i10 = this.zzc[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 == 1) {
                    ((Long) this.zzd[i9]).getClass();
                    iZzD2 = zzgym.zzD(i11 << 3) + 8;
                } else if (i12 == 2) {
                    int i13 = i11 << 3;
                    zzgxz zzgxzVar = (zzgxz) this.zzd[i9];
                    int iZzD4 = zzgym.zzD(i13);
                    int iZzd = zzgxzVar.zzd();
                    iZzD3 = zzgym.zzD(iZzd) + iZzd + iZzD4 + iZzD3;
                } else if (i12 == 3) {
                    int iZzD5 = zzgym.zzD(i11 << 3);
                    iZzD = iZzD5 + iZzD5;
                    iZzE = ((zzhby) this.zzd[i9]).zza();
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException(new zzgzv("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i9]).getClass();
                    iZzD2 = zzgym.zzD(i11 << 3) + 4;
                }
                iZzD3 = iZzD2 + iZzD3;
            } else {
                int i14 = i11 << 3;
                long jLongValue = ((Long) this.zzd[i9]).longValue();
                iZzD = zzgym.zzD(i14);
                iZzE = zzgym.zzE(jLongValue);
            }
            iZzD3 = iZzE + iZzD + iZzD3;
        }
        this.zze = iZzD3;
        return iZzD3;
    }

    public final int zzb() {
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iB = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            int i10 = this.zzc[i9] >>> 3;
            zzgxz zzgxzVar = (zzgxz) this.zzd[i9];
            int iZzD = zzgym.zzD(8);
            int iZzD2 = zzgym.zzD(i10) + zzgym.zzD(16);
            int iZzD3 = zzgym.zzD(24);
            int iZzd = zzgxzVar.zzd();
            iB += iZzD + iZzD + iZzD2 + N.b(iZzd, iZzd, iZzD3);
        }
        this.zze = iB;
        return iB;
    }

    public final zzhby zzd(zzhby zzhbyVar) {
        if (zzhbyVar.equals(zza)) {
            return this;
        }
        zzg();
        int i7 = this.zzb + zzhbyVar.zzb;
        zzn(i7);
        System.arraycopy(zzhbyVar.zzc, 0, this.zzc, this.zzb, zzhbyVar.zzb);
        System.arraycopy(zzhbyVar.zzd, 0, this.zzd, this.zzb, zzhbyVar.zzb);
        this.zzb = i7;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb2, int i7) {
        for (int i9 = 0; i9 < this.zzb; i9++) {
            zzhau.zzb(sb2, i7, String.valueOf(this.zzc[i9] >>> 3), this.zzd[i9]);
        }
    }

    public final void zzj(int i7, Object obj) {
        zzg();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i9 = this.zzb;
        iArr[i9] = i7;
        this.zzd[i9] = obj;
        this.zzb = i9 + 1;
    }

    public final void zzk(zzhcm zzhcmVar) throws IOException {
        for (int i7 = 0; i7 < this.zzb; i7++) {
            zzhcmVar.zzw(this.zzc[i7] >>> 3, this.zzd[i7]);
        }
    }

    public final void zzl(zzhcm zzhcmVar) throws IOException {
        if (this.zzb != 0) {
            for (int i7 = 0; i7 < this.zzb; i7++) {
                int i9 = this.zzc[i7];
                Object obj = this.zzd[i7];
                int i10 = i9 & 7;
                int i11 = i9 >>> 3;
                if (i10 == 0) {
                    zzhcmVar.zzt(i11, ((Long) obj).longValue());
                } else if (i10 == 1) {
                    zzhcmVar.zzm(i11, ((Long) obj).longValue());
                } else if (i10 == 2) {
                    zzhcmVar.zzd(i11, (zzgxz) obj);
                } else if (i10 == 3) {
                    zzhcmVar.zzF(i11);
                    ((zzhby) obj).zzl(zzhcmVar);
                    zzhcmVar.zzh(i11);
                } else {
                    if (i10 != 5) {
                        throw new RuntimeException(new zzgzv("Protocol message tag had invalid wire type."));
                    }
                    zzhcmVar.zzk(i11, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean zzm(int i7, zzgyf zzgyfVar) throws IOException {
        int iZzl;
        zzg();
        int i9 = i7 & 7;
        if (i9 == 0) {
            zzj(i7, Long.valueOf(zzgyfVar.zzo()));
            return true;
        }
        if (i9 == 1) {
            zzj(i7, Long.valueOf(zzgyfVar.zzn()));
            return true;
        }
        if (i9 == 2) {
            zzj(i7, zzgyfVar.zzv());
            return true;
        }
        if (i9 != 3) {
            if (i9 == 4) {
                zzgyfVar.zzy(0);
                return false;
            }
            if (i9 != 5) {
                throw new zzgzv("Protocol message tag had invalid wire type.");
            }
            zzj(i7, Integer.valueOf(zzgyfVar.zzf()));
            return true;
        }
        zzhby zzhbyVar = new zzhby();
        do {
            iZzl = zzgyfVar.zzl();
            if (iZzl == 0) {
                break;
            }
        } while (zzhbyVar.zzm(iZzl, zzgyfVar));
        zzgyfVar.zzy(4 | ((i7 >>> 3) << 3));
        zzj(i7, zzhbyVar);
        return true;
    }

    private zzhby() {
        this(0, new int[8], new Object[8], true);
    }
}
