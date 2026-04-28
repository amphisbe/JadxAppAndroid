package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcl {
    public static final zzcl zza = new zzcl(-1, -1, -1);
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    public zzcl(int i7, int i9, int i10) {
        this.zzb = i7;
        this.zzc = i9;
        this.zzd = i10;
        this.zze = zzex.zzK(i10) ? zzex.zzk(i10) * i9 : -1;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcl)) {
            return false;
        }
        zzcl zzclVar = (zzcl) obj;
        return this.zzb == zzclVar.zzb && this.zzc == zzclVar.zzc && this.zzd == zzclVar.zzd;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
        sb2.append(this.zzb);
        sb2.append(", channelCount=");
        sb2.append(this.zzc);
        sb2.append(", encoding=");
        return AbstractC3879d.p(sb2, this.zzd, "]");
    }
}
