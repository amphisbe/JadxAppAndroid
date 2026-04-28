package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzak {
    public final Uri zza;

    @Nullable
    public final String zzb;

    @Nullable
    public final zzah zzc;

    @Nullable
    public final zzac zzd;
    public final List zze;

    @Nullable
    public final String zzf;
    public final zzfyq zzg;

    @Nullable
    public final Object zzh;
    public final long zzi;

    static {
        String str = zzex.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
    }

    public /* synthetic */ zzak(Uri uri, String str, zzah zzahVar, zzac zzacVar, List list, String str2, zzfyq zzfyqVar, Object obj, long j, zzao zzaoVar) {
        this.zza = uri;
        int i7 = zzay.zza;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = list;
        this.zzf = null;
        this.zzg = zzfyqVar;
        int i9 = zzfyq.zzd;
        zzfyn zzfynVar = new zzfyn();
        if (zzfyqVar.size() > 0) {
            throw null;
        }
        zzfynVar.zzi();
        this.zzh = null;
        this.zzi = -9223372036854775807L;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzak)) {
            return false;
        }
        zzak zzakVar = (zzak) obj;
        return this.zza.equals(zzakVar.zza) && this.zze.equals(zzakVar.zze) && this.zzg.equals(zzakVar.zzg);
    }

    public final int hashCode() {
        return (int) ((((long) ((this.zzg.hashCode() + AbstractC4549a.d(this.zze, this.zza.hashCode() * 923521, 961)) * 31)) * 31) - Long.MAX_VALUE);
    }
}
