package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzpi {
    public static final zzpi zza;
    public final int zzb;
    public final int zzc;

    @Nullable
    private final zzfyv zzd;

    static {
        zzpi zzpiVar;
        if (Build.VERSION.SDK_INT >= 33) {
            zzfyu zzfyuVar = new zzfyu();
            for (int i7 = 1; i7 <= 10; i7++) {
                zzfyuVar.zzf(Integer.valueOf(zzex.zzi(i7)));
            }
            zzpiVar = new zzpi(2, zzfyuVar.zzi());
        } else {
            zzpiVar = new zzpi(2, 10);
        }
        zza = zzpiVar;
    }

    public zzpi(int i7, int i9) {
        this.zzb = i7;
        this.zzc = i9;
        this.zzd = null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzpi)) {
            return false;
        }
        zzpi zzpiVar = (zzpi) obj;
        return this.zzb == zzpiVar.zzb && this.zzc == zzpiVar.zzc && Objects.equals(this.zzd, zzpiVar.zzd);
    }

    public final int hashCode() {
        zzfyv zzfyvVar = this.zzd;
        return (((this.zzb * 31) + this.zzc) * 31) + (zzfyvVar == null ? 0 : zzfyvVar.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.zzb + ", maxChannelCount=" + this.zzc + ", channelMasks=" + String.valueOf(this.zzd) + "]";
    }

    public final int zza(int i7, zze zzeVar) {
        if (this.zzd != null) {
            return this.zzc;
        }
        if (Build.VERSION.SDK_INT < 29) {
            Integer num = (Integer) zzpj.zzb.getOrDefault(Integer.valueOf(this.zzb), 0);
            num.getClass();
            return num.intValue();
        }
        int i9 = this.zzb;
        for (int i10 = 10; i10 > 0; i10--) {
            int iZzi = zzex.zzi(i10);
            if (iZzi != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i9).setSampleRate(i7).setChannelMask(iZzi).build(), zzeVar.zza().zza)) {
                return i10;
            }
        }
        return 0;
    }

    public final boolean zzb(int i7) {
        zzfyv zzfyvVar = this.zzd;
        if (zzfyvVar == null) {
            return i7 <= this.zzc;
        }
        int iZzi = zzex.zzi(i7);
        if (iZzi == 0) {
            return false;
        }
        return zzfyvVar.contains(Integer.valueOf(iZzi));
    }

    public zzpi(int i7, Set set) {
        this.zzb = i7;
        zzfyv zzfyvVarZzl = zzfyv.zzl(set);
        this.zzd = zzfyvVarZzl;
        zzgaw it = zzfyvVarZzl.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.zzc = iMax;
    }
}
