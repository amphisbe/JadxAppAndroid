package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzayg extends zzayk {
    public zzayg(zzawx zzawxVar, String str, String str2, zzast zzastVar, int i7, int i9) {
        super(zzawxVar, "1BnW1+pN8ACAA5SCwHeu4aDyUa+GdAsZQaTQjOE/fWA7hyCouT0ju5bDmhkUNXUI", "kp4jwXczzGPw0lGC8OB8RleYASbnnNEZzgNaMBT0Bfw=", zzastVar, i7, 48);
    }

    @Override // com.google.android.gms.internal.ads.zzayk
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzast zzastVar = this.zzd;
        zzastVar.zzad(3);
        boolean zBooleanValue = ((Boolean) this.zze.invoke(null, this.zza.zzb())).booleanValue();
        synchronized (zzastVar) {
            try {
                if (zBooleanValue) {
                    zzastVar.zzad(2);
                } else {
                    zzastVar.zzad(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
