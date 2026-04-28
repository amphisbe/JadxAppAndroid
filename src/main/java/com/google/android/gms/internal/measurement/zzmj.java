package com.google.android.gms.internal.measurement;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmj {
    private static final zzmj zza = new zzmj(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzmj() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzmj zzc() {
        return zza;
    }

    public static zzmj zzd() {
        return new zzmj();
    }

    private final void zzf() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmj)) {
            return false;
        }
        zzmj zzmjVar = (zzmj) obj;
        int i7 = this.zzb;
        if (i7 == zzmjVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzmjVar.zzc;
            int i9 = 0;
            while (true) {
                if (i9 >= i7) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzmjVar.zzd;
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
        int i9 = (i7 + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i10 = 17;
        for (int i11 = 0; i11 < i7; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        int i12 = (i9 + i10) * 31;
        Object[] objArr = this.zzd;
        int i13 = this.zzb;
        for (int i14 = 0; i14 < i13; i14++) {
            iHashCode = (iHashCode * 31) + objArr[i14].hashCode();
        }
        return i12 + iHashCode;
    }

    public final int zza() {
        int iZzg;
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iZza = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            int i10 = this.zzc[i9];
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                iZzg = zzjc.zzg(i11, ((Long) this.zzd[i9]).longValue());
            } else if (i12 == 1) {
                iZzg = zzjc.zzc(i11, ((Long) this.zzd[i9]).longValue());
            } else if (i12 == 2) {
                iZzg = zzjc.zzc(i11, (zzik) this.zzd[i9]);
            } else if (i12 == 3) {
                iZza = ((zzmj) this.zzd[i9]).zza() + (zzjc.zzi(i11) << 1) + iZza;
            } else {
                if (i12 != 5) {
                    throw new IllegalStateException(zzkb.zza());
                }
                iZzg = zzjc.zzf(i11, ((Integer) this.zzd[i9]).intValue());
            }
            iZza = iZzg + iZza;
        }
        this.zze = iZza;
        return iZza;
    }

    public final int zzb() {
        int i7 = this.zze;
        if (i7 != -1) {
            return i7;
        }
        int iZzd = 0;
        for (int i9 = 0; i9 < this.zzb; i9++) {
            iZzd += zzjc.zzd(this.zzc[i9] >>> 3, (zzik) this.zzd[i9]);
        }
        this.zze = iZzd;
        return iZzd;
    }

    public final void zze() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    private zzmj(int i7, int[] iArr, Object[] objArr, boolean z3) {
        this.zze = -1;
        this.zzb = i7;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z3;
    }

    public final void zzb(zznb zznbVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zznbVar.zza() == 1) {
            for (int i7 = 0; i7 < this.zzb; i7++) {
                zza(this.zzc[i7], this.zzd[i7], zznbVar);
            }
            return;
        }
        for (int i9 = this.zzb - 1; i9 >= 0; i9--) {
            zza(this.zzc[i9], this.zzd[i9], zznbVar);
        }
    }

    public final zzmj zza(zzmj zzmjVar) {
        if (zzmjVar.equals(zza)) {
            return this;
        }
        zzf();
        int i7 = this.zzb + zzmjVar.zzb;
        zza(i7);
        System.arraycopy(zzmjVar.zzc, 0, this.zzc, this.zzb, zzmjVar.zzb);
        System.arraycopy(zzmjVar.zzd, 0, this.zzd, this.zzb, zzmjVar.zzb);
        this.zzb = i7;
        return this;
    }

    public static zzmj zza(zzmj zzmjVar, zzmj zzmjVar2) {
        int i7 = zzmjVar.zzb + zzmjVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzmjVar.zzc, i7);
        System.arraycopy(zzmjVar2.zzc, 0, iArrCopyOf, zzmjVar.zzb, zzmjVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzmjVar.zzd, i7);
        System.arraycopy(zzmjVar2.zzd, 0, objArrCopyOf, zzmjVar.zzb, zzmjVar2.zzb);
        return new zzmj(i7, iArrCopyOf, objArrCopyOf, true);
    }

    private final void zza(int i7) {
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

    public final void zza(StringBuilder sb2, int i7) {
        for (int i9 = 0; i9 < this.zzb; i9++) {
            zzld.zza(sb2, i7, String.valueOf(this.zzc[i9] >>> 3), this.zzd[i9]);
        }
    }

    public final void zza(int i7, Object obj) {
        zzf();
        zza(this.zzb + 1);
        int[] iArr = this.zzc;
        int i9 = this.zzb;
        iArr[i9] = i7;
        this.zzd[i9] = obj;
        this.zzb = i9 + 1;
    }

    public final void zza(zznb zznbVar) throws IOException {
        if (zznbVar.zza() == 2) {
            for (int i7 = this.zzb - 1; i7 >= 0; i7--) {
                zznbVar.zza(this.zzc[i7] >>> 3, this.zzd[i7]);
            }
            return;
        }
        for (int i9 = 0; i9 < this.zzb; i9++) {
            zznbVar.zza(this.zzc[i9] >>> 3, this.zzd[i9]);
        }
    }

    private static void zza(int i7, Object obj, zznb zznbVar) throws IOException {
        int i9 = i7 >>> 3;
        int i10 = i7 & 7;
        if (i10 == 0) {
            zznbVar.zzb(i9, ((Long) obj).longValue());
            return;
        }
        if (i10 == 1) {
            zznbVar.zza(i9, ((Long) obj).longValue());
            return;
        }
        if (i10 == 2) {
            zznbVar.zza(i9, (zzik) obj);
            return;
        }
        if (i10 != 3) {
            if (i10 == 5) {
                zznbVar.zzb(i9, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzkb.zza());
        }
        if (zznbVar.zza() == 1) {
            zznbVar.zzb(i9);
            ((zzmj) obj).zzb(zznbVar);
            zznbVar.zza(i9);
        } else {
            zznbVar.zza(i9);
            ((zzmj) obj).zzb(zznbVar);
            zznbVar.zzb(i9);
        }
    }
}
