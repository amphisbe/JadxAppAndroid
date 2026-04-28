package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfmr extends BroadcastReceiver {
    final /* synthetic */ zzfms zza;

    public zzfmr(zzfms zzfmsVar) {
        Objects.requireNonNull(zzfmsVar);
        this.zza = zzfmsVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            zzfms zzfmsVar = this.zza;
            zzfmsVar.zzd(true, zzfmsVar.zzd);
            zzfmsVar.zzc = true;
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            zzfms zzfmsVar2 = this.zza;
            zzfmsVar2.zzd(false, zzfmsVar2.zzd);
            zzfmsVar2.zzc = false;
        }
    }
}
