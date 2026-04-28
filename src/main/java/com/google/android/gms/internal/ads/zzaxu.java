package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaxu extends zzayk {
    private final zzawp zzh;

    public zzaxu(zzawx zzawxVar, String str, String str2, zzast zzastVar, int i7, int i9, zzawp zzawpVar) {
        super(zzawxVar, "LLos9e8Ql/sv7oIXEM/FCVf2w4qxksYVSJjnFOiKAZfJ/fOB+3TAGyZw1OkiJRsU", "lmzfMnrRinUoapvwdylnImZxEAh1S0BzbHZ4/bdyts0=", zzastVar, i7, 94);
        this.zzh = zzawpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayk
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        int iIntValue = ((Integer) this.zze.invoke(null, this.zzh.zza())).intValue();
        zzast zzastVar = this.zzd;
        synchronized (zzastVar) {
            zzastVar.zzab(zzatf.zza(iIntValue));
        }
    }
}
