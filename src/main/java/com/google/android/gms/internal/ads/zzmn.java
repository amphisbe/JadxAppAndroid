package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
final class zzmn {
    private boolean zza;

    public zzmn(Context context, Looper looper, zzdj zzdjVar) {
        context.getApplicationContext();
        zzdjVar.zzd(looper, null);
    }

    public final void zza(boolean z3) {
        if (this.zza == z3) {
            return;
        }
        this.zza = z3;
    }
}
