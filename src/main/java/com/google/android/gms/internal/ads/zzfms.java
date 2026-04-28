package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.IntentFilter;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfms {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfms zza = new zzfms();
    private WeakReference zzb;
    private boolean zzc = false;
    private boolean zzd = false;

    public static zzfms zza() {
        return zza;
    }

    public final void zzc() {
        KeyguardManager keyguardManager;
        Context context = (Context) this.zzb.get();
        if (context == null || (keyguardManager = (KeyguardManager) context.getSystemService("keyguard")) == null) {
            return;
        }
        boolean zIsDeviceLocked = keyguardManager.isDeviceLocked();
        zzd(this.zzc, zIsDeviceLocked);
        this.zzd = zIsDeviceLocked;
    }

    public final void zzd(boolean z3, boolean z7) {
        if ((z7 || z3) == (this.zzd || this.zzc)) {
            return;
        }
        Iterator it = zzfmi.zza().zzc().iterator();
        while (it.hasNext()) {
            ((zzflp) it.next()).zzg().zzm(z7 || z3);
        }
    }

    public final void zze(Context context) {
        if (context == null) {
            return;
        }
        this.zzb = new WeakReference(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new zzfmr(this), intentFilter);
    }
}
