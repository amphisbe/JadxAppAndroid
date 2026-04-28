package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgo {
    public static final /* synthetic */ int zzh = 0;
    public final Uri zza;
    public final int zzb;

    @Nullable
    public final byte[] zzc;
    public final Map zzd;
    public final long zze;
    public final long zzf;
    public final int zzg;

    static {
        zzaq.zzb("media3.datasource");
    }

    public final String toString() {
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("DataSpec[GET ", this.zza.toString(), ", ");
        sbK.append(this.zze);
        sbK.append(", ");
        sbK.append(this.zzf);
        sbK.append(", null, ");
        return AbstractC3879d.p(sbK, this.zzg, "]");
    }

    public final zzgm zza() {
        return new zzgm(this, null);
    }

    public final boolean zzb(int i7) {
        return (this.zzg & i7) == i7;
    }

    private zzgo(Uri uri, long j, int i7, @Nullable byte[] bArr, Map map, long j9, long j10, @Nullable String str, int i9, @Nullable Object obj) {
        boolean z3 = false;
        boolean z7 = j9 >= 0;
        zzdd.zzd(z7);
        zzdd.zzd(z7);
        if (j10 > 0) {
            z3 = true;
        } else if (j10 == -1) {
            j10 = -1;
            z3 = true;
        }
        zzdd.zzd(z3);
        uri.getClass();
        this.zza = uri;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(map));
        this.zze = j9;
        this.zzf = j10;
        this.zzg = i9;
    }

    @Deprecated
    public zzgo(Uri uri, long j, long j9, @Nullable String str) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j9, null, 0, null);
    }
}
