package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhf {
    final zzhy zza;

    public zzhf(zznv zznvVar) {
        this.zza = zznvVar.zzk();
    }

    public final Bundle zza(String str, com.google.android.gms.internal.measurement.zzbz zzbzVar) {
        this.zza.zzl().zzt();
        if (zzbzVar == null) {
            this.zza.zzj().zzu().zza("Attempting to use Install Referrer Service while it is not initialized");
            return null;
        }
        try {
            Bundle bundleZza = zzbzVar.zza(AbstractC3879d.h(CampaignEx.JSON_KEY_PACKAGE_NAME, str));
            if (bundleZza != null) {
                return bundleZza;
            }
            this.zza.zzj().zzg().zza("Install Referrer Service returned a null response");
            return null;
        } catch (Exception e2) {
            this.zza.zzj().zzg().zza("Exception occurred while retrieving the Install Referrer", e2.getMessage());
            return null;
        }
    }

    public final boolean zza() {
        try {
            PackageManagerWrapper packageManagerWrapperPackageManager = Wrappers.packageManager(this.zza.zza());
            if (packageManagerWrapperPackageManager != null) {
                return packageManagerWrapperPackageManager.getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
            }
            this.zza.zzj().zzp().zza("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e2) {
            this.zza.zzj().zzp().zza("Failed to retrieve Play Store version for Install Referrer", e2);
            return false;
        }
    }
}
