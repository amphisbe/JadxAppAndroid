package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesp implements zzeuc {
    private final ApplicationInfo zza;

    @Nullable
    private final PackageInfo zzb;
    private final Context zzc;

    public zzesp(ApplicationInfo applicationInfo, @Nullable PackageInfo packageInfo, Context context) {
        this.zza = applicationInfo;
        this.zzb = packageInfo;
        this.zzc = context;
    }

    @Override // com.google.android.gms.internal.ads.zzeuc
    public final int zza() {
        return 29;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    @Override // com.google.android.gms.internal.ads.zzeuc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j6.c zzb() {
        /*
            r10 = this;
            android.content.pm.ApplicationInfo r0 = r10.zza
            java.lang.String r2 = r0.packageName
            android.content.pm.PackageInfo r0 = r10.zzb
            r1 = 0
            if (r0 != 0) goto Lb
            r3 = r1
            goto L11
        Lb:
            int r3 = r0.versionCode
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L11:
            if (r0 != 0) goto L15
            r4 = r1
            goto L18
        L15:
            java.lang.String r0 = r0.versionName
            r4 = r0
        L18:
            android.content.Context r0 = r10.zzc     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            com.google.android.gms.internal.ads.zzfrw r5 = com.google.android.gms.ads.internal.util.zzs.zza     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            com.google.android.gms.common.wrappers.PackageManagerWrapper r0 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            java.lang.CharSequence r0 = r0.getApplicationLabel(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            r5 = r0
            goto L2b
        L2a:
            r5 = r1
        L2b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r6 = 30
            if (r0 < r6) goto L7b
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zznh
            com.google.android.gms.internal.ads.zzbdc r6 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r0 = r6.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7b
            android.content.Context r0 = r10.zzc     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            android.content.pm.InstallSourceInfo r0 = M.N0.e(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            if (r0 == 0) goto L7b
            java.lang.String r6 = M.N0.l(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L74
            if (r7 == 0) goto L5f
            java.lang.String r7 = "No installing package name found"
            com.google.android.gms.ads.internal.util.zze.zza(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L74
            r6 = r1
        L5f:
            java.lang.String r0 = M.N0.x(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L74
            boolean r7 = android.text.TextUtils.isEmpty(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            if (r7 == 0) goto L72
            java.lang.String r7 = "No initiating package name found"
            com.google.android.gms.ads.internal.util.zze.zza(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L70
            r7 = r1
            goto L8b
        L70:
            r1 = move-exception
            goto L81
        L72:
            r7 = r0
            goto L8b
        L74:
            r0 = move-exception
            r9 = r1
            r1 = r0
            r0 = r9
            goto L81
        L79:
            r0 = move-exception
            goto L7e
        L7b:
            r6 = r1
            r7 = r6
            goto L8b
        L7e:
            r6 = r1
            r1 = r0
            r0 = r6
        L81:
            java.lang.String r7 = "PackageInfoSignalSource.getInstallSourceInfo"
            com.google.android.gms.internal.ads.zzbzs r8 = com.google.android.gms.ads.internal.zzv.zzp()
            r8.zzw(r1, r7)
            goto L72
        L8b:
            com.google.android.gms.internal.ads.zzesq r0 = new com.google.android.gms.internal.ads.zzesq
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            j6.c r0 = com.google.android.gms.internal.ads.zzgdn.zzh(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzesp.zzb():j6.c");
    }
}
