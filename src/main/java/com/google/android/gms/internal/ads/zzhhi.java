package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import java.lang.ref.WeakReference;
import o.h;
import o.o;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhhi extends o {
    private final WeakReference zza;

    public zzhhi(zzbef zzbefVar) {
        this.zza = new WeakReference(zzbefVar);
    }

    @Override // o.o
    public final void onCustomTabsServiceConnected(ComponentName componentName, h hVar) {
        zzbef zzbefVar = (zzbef) this.zza.get();
        if (zzbefVar != null) {
            zzbefVar.zzc(hVar);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzbef zzbefVar = (zzbef) this.zza.get();
        if (zzbefVar != null) {
            zzbefVar.zzd();
        }
    }
}
