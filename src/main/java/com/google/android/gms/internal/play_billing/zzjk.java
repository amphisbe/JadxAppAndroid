package com.google.android.gms.internal.play_billing;

import com.applovin.impl.N;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjk {
    private static final zzjk zza = new zzjk(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzjk(int i7, int[] iArr, Object[] objArr, boolean z3) {
        this.zze = -1;
        this.zzb = i7;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z3;
    }

    public static zzjk zzc() {
        return zza;
    }

    public static zzjk zze(zzjk zzjkVar, zzjk zzjkVar2) {
        int i7 = zzjkVar.zzb + zzjkVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzjkVar.zzc, i7);
        System.arraycopy(zzjkVar2.zzc, 0, iArrCopyOf, zzjkVar.zzb, zzjkVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzjkVar.zzd, i7);
        System.arraycopy(zzjkVar2.zzd, 0, objArrCopyOf, zzjkVar.zzb, zzjkVar2.zzb);
        return new zzjk(i7, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzjk zzf() {
        return new zzjk(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i7) {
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
        if (obj == null || !(obj instanceof zzjk)) {
            return false;
        }
        zzjk zzjkVar = (zzjk) obj;
        int i7 = this.zzb;
        if (i7 == zzjkVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzjkVar.zzc;
            int i9 = 0;
            while (true) {
                if (i9 >= i7) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzjkVar.zzd;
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
        int iZzz;
        int iZzA;
        int iZzz2;
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iZzz3 = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            int i10 = this.zzc[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 != 0) {
                if (i12 == 1) {
                    ((Long) this.zzd[i9]).getClass();
                    iZzz2 = zzgr.zzz(i11 << 3) + 8;
                } else if (i12 == 2) {
                    int i13 = i11 << 3;
                    zzgk zzgkVar = (zzgk) this.zzd[i9];
                    int iZzz4 = zzgr.zzz(i13);
                    int iZzd = zzgkVar.zzd();
                    iZzz3 = zzgr.zzz(iZzd) + iZzd + iZzz4 + iZzz3;
                } else if (i12 == 3) {
                    int iZzz5 = zzgr.zzz(i11 << 3);
                    iZzz = iZzz5 + iZzz5;
                    iZzA = ((zzjk) this.zzd[i9]).zza();
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException(new zzhq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.zzd[i9]).getClass();
                    iZzz2 = zzgr.zzz(i11 << 3) + 4;
                }
                iZzz3 = iZzz2 + iZzz3;
            } else {
                int i14 = i11 << 3;
                long jLongValue = ((Long) this.zzd[i9]).longValue();
                iZzz = zzgr.zzz(i14);
                iZzA = zzgr.zzA(jLongValue);
            }
            iZzz3 = iZzA + iZzz + iZzz3;
        }
        this.zze = iZzz3;
        return iZzz3;
    }

    public final int zzb() {
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iA = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            int i10 = this.zzc[i9] >>> 3;
            zzgk zzgkVar = (zzgk) this.zzd[i9];
            int iZzz = zzgr.zzz(8);
            int iZzz2 = zzgr.zzz(i10) + zzgr.zzz(16);
            int iZzz3 = zzgr.zzz(24);
            int iZzd = zzgkVar.zzd();
            iA += iZzz + iZzz + iZzz2 + N.A(iZzd, iZzd, iZzz3);
        }
        this.zze = iA;
        return iA;
    }

    public final zzjk zzd(zzjk zzjkVar) {
        if (zzjkVar.equals(zza)) {
            return this;
        }
        zzg();
        int i7 = this.zzb + zzjkVar.zzb;
        zzm(i7);
        System.arraycopy(zzjkVar.zzc, 0, this.zzc, this.zzb, zzjkVar.zzb);
        System.arraycopy(zzjkVar.zzd, 0, this.zzd, this.zzb, zzjkVar.zzb);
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
            zzio.zzb(sb2, i7, String.valueOf(this.zzc[i9] >>> 3), this.zzd[i9]);
        }
    }

    public final void zzj(int i7, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i9 = this.zzb;
        iArr[i9] = i7;
        this.zzd[i9] = obj;
        this.zzb = i9 + 1;
    }

    public final void zzk(zzjw zzjwVar) throws IOException {
        for (int i7 = 0; i7 < this.zzb; i7++) {
            zzjwVar.zzw(this.zzc[i7] >>> 3, this.zzd[i7]);
        }
    }

    public final void zzl(zzjw zzjwVar) throws IOException {
        if (this.zzb != 0) {
            for (int i7 = 0; i7 < this.zzb; i7++) {
                int i9 = this.zzc[i7];
                Object obj = this.zzd[i7];
                int i10 = i9 & 7;
                int i11 = i9 >>> 3;
                if (i10 == 0) {
                    zzjwVar.zzt(i11, ((Long) obj).longValue());
                } else if (i10 == 1) {
                    zzjwVar.zzm(i11, ((Long) obj).longValue());
                } else if (i10 == 2) {
                    zzjwVar.zzd(i11, (zzgk) obj);
                } else if (i10 == 3) {
                    zzjwVar.zzF(i11);
                    ((zzjk) obj).zzl(zzjwVar);
                    zzjwVar.zzh(i11);
                } else {
                    if (i10 != 5) {
                        throw new RuntimeException(new zzhq("Protocol message tag had invalid wire type."));
                    }
                    zzjwVar.zzk(i11, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzjk() {
        this(0, new int[8], new Object[8], true);
    }
}
