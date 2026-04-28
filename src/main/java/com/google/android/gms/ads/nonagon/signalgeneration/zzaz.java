package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbze;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaz {
    private final String zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final zzbze zzc;

    public /* synthetic */ zzaz(zzax zzaxVar, zzay zzayVar) {
        this.zza = zzaxVar.zza;
        this.zzb = zzaxVar.zzb;
        this.zzc = zzaxVar.zzc;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzbcj.zza.EnumC0170zza zza() {
        /*
            r5 = this;
            java.lang.String r0 = r5.zza
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            r4 = 3
            switch(r1) {
                case -1999289321: goto L2b;
                case -1372958932: goto L21;
                case 543046670: goto L17;
                case 1951953708: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L35
        Ld:
            java.lang.String r1 = "BANNER"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L35
            r0 = 0
            goto L36
        L17:
            java.lang.String r1 = "REWARDED"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L35
            r0 = r4
            goto L36
        L21:
            java.lang.String r1 = "INTERSTITIAL"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L35
            r0 = r3
            goto L36
        L2b:
            java.lang.String r1 = "NATIVE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L35
            r0 = r2
            goto L36
        L35:
            r0 = -1
        L36:
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L47
            if (r0 == r2) goto L44
            if (r0 == r4) goto L41
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.EnumC0170zza.AD_INITIATER_UNSPECIFIED
            goto L4c
        L41:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.EnumC0170zza.REWARD_BASED_VIDEO_AD
            goto L4c
        L44:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.EnumC0170zza.AD_LOADER
            goto L4c
        L47:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.EnumC0170zza.INTERSTITIAL
            goto L4c
        L4a:
            com.google.android.gms.internal.ads.zzbcj$zza$zza r0 = com.google.android.gms.internal.ads.zzbcj.zza.EnumC0170zza.BANNER
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.zzaz.zza():com.google.android.gms.internal.ads.zzbcj$zza$zza");
    }

    @Nullable
    public final zzbze zzb() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zza.toLowerCase(Locale.ROOT);
    }

    @Nullable
    public final String zzd() {
        return this.zzb;
    }

    public final Set zze() {
        HashSet hashSet = new HashSet();
        hashSet.add(this.zza.toLowerCase(Locale.ROOT));
        return hashSet;
    }
}
