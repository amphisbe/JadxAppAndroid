package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteOrder;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaeg {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final long zzj;

    @Nullable
    public final zzaef zzk;

    @Nullable
    private final zzav zzl;

    private zzaeg(int i7, int i9, int i10, int i11, int i12, int i13, int i14, long j, @Nullable zzaef zzaefVar, @Nullable zzav zzavVar) {
        this.zza = i7;
        this.zzb = i9;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = zzi(i12);
        this.zzg = i13;
        this.zzh = i14;
        this.zzi = zzh(i14);
        this.zzj = j;
        this.zzk = zzaefVar;
        this.zzl = zzavVar;
    }

    private static int zzh(int i7) {
        if (i7 == 8) {
            return 1;
        }
        if (i7 == 12) {
            return 2;
        }
        if (i7 == 16) {
            return 4;
        }
        if (i7 == 20) {
            return 5;
        }
        if (i7 != 24) {
            return i7 != 32 ? -1 : 7;
        }
        return 6;
    }

    private static int zzi(int i7) {
        switch (i7) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long zza() {
        long j = this.zzj;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.zze);
    }

    public final long zzb(long j) {
        String str = zzex.zza;
        return Math.max(0L, Math.min((j * ((long) this.zze)) / 1000000, this.zzj - 1));
    }

    public final zzz zzc(byte[] bArr, @Nullable zzav zzavVar) {
        bArr[4] = ByteCompanionObject.MIN_VALUE;
        zzav zzavVarZzd = zzd(zzavVar);
        zzx zzxVar = new zzx();
        zzxVar.zzah(MimeTypes.AUDIO_FLAC);
        int i7 = this.zzd;
        if (i7 <= 0) {
            i7 = -1;
        }
        zzxVar.zzX(i7);
        zzxVar.zzD(this.zzg);
        zzxVar.zzai(this.zze);
        zzxVar.zzab(zzex.zzn(this.zzh, ByteOrder.LITTLE_ENDIAN));
        zzxVar.zzT(Collections.singletonList(bArr));
        zzxVar.zzaa(zzavVarZzd);
        return zzxVar.zzan();
    }

    @Nullable
    public final zzav zzd(@Nullable zzav zzavVar) {
        zzav zzavVar2 = this.zzl;
        return zzavVar2 == null ? zzavVar : zzavVar2.zzd(zzavVar);
    }

    public final zzaeg zze(List list) {
        return new zzaeg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, this.zzk, zzd(new zzav(list)));
    }

    public final zzaeg zzf(@Nullable zzaef zzaefVar) {
        return new zzaeg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, zzaefVar, this.zzl);
    }

    public final zzaeg zzg(List list) {
        return new zzaeg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzg, this.zzh, this.zzj, this.zzk, zzd(zzafh.zzb(list)));
    }

    public zzaeg(byte[] bArr, int i7) {
        zzem zzemVar = new zzem(bArr, bArr.length);
        zzemVar.zzl(i7 * 8);
        this.zza = zzemVar.zzd(16);
        this.zzb = zzemVar.zzd(16);
        this.zzc = zzemVar.zzd(24);
        this.zzd = zzemVar.zzd(24);
        int iZzd = zzemVar.zzd(20);
        this.zze = iZzd;
        this.zzf = zzi(iZzd);
        this.zzg = zzemVar.zzd(3) + 1;
        int iZzd2 = zzemVar.zzd(5) + 1;
        this.zzh = iZzd2;
        this.zzi = zzh(iZzd2);
        this.zzj = zzemVar.zze(36);
        this.zzk = null;
        this.zzl = null;
    }
}
