package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.ss.ttm.player.C;
import g6.C3515a;
import g6.f;
import g6.g;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhi {
    private static volatile f zza = C3515a.f32327a;
    private static final Object zzb = new Object();

    private static boolean zza(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
    }

    public static boolean zza(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z3 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", authority + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            return false;
        }
        if (zza.b()) {
            return ((Boolean) zza.a()).booleanValue();
        }
        synchronized (zzb) {
            try {
                if (zza.b()) {
                    return ((Boolean) zza.a()).booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName())) {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : C.ENCODING_PCM_MU_LAW);
                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                    }
                    zza = new g(Boolean.valueOf(z3));
                    return ((Boolean) zza.a()).booleanValue();
                }
                if (zza(context)) {
                    z3 = true;
                }
                zza = new g(Boolean.valueOf(z3));
                return ((Boolean) zza.a()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
