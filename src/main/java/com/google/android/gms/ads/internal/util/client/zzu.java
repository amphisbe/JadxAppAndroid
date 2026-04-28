package com.google.android.gms.ads.internal.util.client;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbun;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public final class zzu implements zze {
    private final Context zza;

    @Nullable
    private final String zzb;

    @Nullable
    private String zzc;

    public zzu(Context context, @Nullable String str) {
        this.zza = context;
        this.zzb = str;
    }

    private final URL zzc(String str) throws MalformedURLException {
        URL urlZzd = null;
        try {
            urlZzd = new URI(str).toURL();
        } catch (IllegalArgumentException e2) {
            e = e2;
            zze(str, e);
        } catch (MalformedURLException e10) {
            e = e10;
            zze(str, e);
        } catch (URISyntaxException e11) {
            zze(str, e11);
            if (((Boolean) zzbd.zzc().zzb(zzbde.zze)).booleanValue()) {
                urlZzd = zzd(str);
            }
        }
        if (urlZzd != null) {
            return urlZzd;
        }
        zzo.zze("Falling back to direct new URL(\"" + str + "\") constructor.");
        return new URL(str);
    }

    @Nullable
    private final URL zzd(String str) {
        URL url;
        URI uri;
        try {
            zzo.zze("Attempting to parse components, encode, and reconstruct URI.");
            URL url2 = new URL(str);
            uri = new URI(url2.getProtocol(), url2.getUserInfo(), url2.getHost(), url2.getPort(), url2.getPath(), url2.getQuery(), url2.getRef());
            url = uri.toURL();
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException e2) {
            e = e2;
            url = null;
        }
        try {
            zzo.zze("Successfully constructed URL after component encoding via new URI(parts).toURL() for original: \"" + str + "\" -> encoded URI: " + uri.toString());
        } catch (IllegalArgumentException e10) {
            e = e10;
            zze(str, e);
        } catch (MalformedURLException e11) {
            e = e11;
            zze(str, e);
        } catch (URISyntaxException e12) {
            e = e12;
            zze(str, e);
        }
        return url;
    }

    private final void zze(String str, Throwable th) {
        zzo.zzj("Error while parsing ping URL: " + str + ". " + th.getMessage());
        zzbun.zza(this.zza).zzi(th, "HttpUrlPinger.pingUrl", ((float) ((Integer) zzbd.zzc().zzb(zzbde.zznf)).intValue()) / 100.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8 A[PHI: r3
  0x00e8: PHI (r3v2 com.google.android.gms.ads.internal.util.client.zzt) = 
  (r3v0 com.google.android.gms.ads.internal.util.client.zzt)
  (r3v1 com.google.android.gms.ads.internal.util.client.zzt)
  (r3v5 com.google.android.gms.ads.internal.util.client.zzt)
 binds: [B:46:0x00e6, B:42:0x00dc, B:32:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.ads.internal.util.client.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.ads.internal.util.client.zzt zza(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.util.client.zzu.zza(java.lang.String):com.google.android.gms.ads.internal.util.client.zzt");
    }

    @Nullable
    public final String zzb() {
        return this.zzc;
    }
}
