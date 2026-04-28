package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzhcb extends zzhcd {
    public zzhcb(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final byte zza(long j) {
        return Memory.peekByte((int) j);
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final double zzb(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final float zzc(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final void zzd(long j, byte[] bArr, long j9, long j10) {
        Memory.peekByteArray((int) j, bArr, (int) j9, (int) j10);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzhce.zzk(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.ads.zzhce.zzl(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.ads.zzhce.zzl(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 boolean)' in method call: com.google.android.gms.internal.ads.zzhce.zzk(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.ads.zzhcd
    public final void zze(Object obj, long j, boolean z3) {
        if (zzhce.zzb) {
            zzhce.zzk(obj, j, z3);
        } else {
            zzhce.zzl(obj, j, z3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final void zzf(Object obj, long j, byte b8) {
        if (zzhce.zzb) {
            zzhce.zzG(obj, j, b8);
        } else {
            zzhce.zzH(obj, j, b8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final void zzg(Object obj, long j, double d9) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d9));
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final void zzh(Object obj, long j, float f5) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f5));
    }

    @Override // com.google.android.gms.internal.ads.zzhcd
    public final boolean zzi(Object obj, long j) {
        return zzhce.zzb ? zzhce.zzw(obj, j) : zzhce.zzx(obj, j);
    }
}
