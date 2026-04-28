package com.google.android.gms.internal.ads;

import C0.AbstractC0352d;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzauo implements PackageManager$OnChecksumsReadyListener {
    final zzgeh zza = zzgeh.zze();

    public final void onChecksumsReady(List list) {
        int size;
        int i7;
        if (list == null) {
            this.zza.zzc("");
            return;
        }
        try {
            size = list.size();
        } catch (Throwable unused) {
        }
        for (i7 = 0; i7 < size; i7++) {
            ApkChecksum apkChecksumG = AbstractC0352d.g(list.get(i7));
            if (apkChecksumG.getType() == 8) {
                zzgeh zzgehVar = this.zza;
                zzgbd zzgbdVarZzf = zzgbd.zzi().zzf();
                byte[] value = apkChecksumG.getValue();
                zzgehVar.zzc(zzgbdVarZzf.zzj(value, 0, value.length));
                return;
            }
            this.zza.zzc("");
        }
        this.zza.zzc("");
    }
}
