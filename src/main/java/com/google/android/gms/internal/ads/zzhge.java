package com.google.android.gms.internal.ads;

import android.util.Log;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhge extends zzhgj {
    final String zza;

    public zzhge(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzhgj
    public final void zza(String str) {
        String str2 = this.zza;
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(AbstractC3879d.g(1, str2), str));
        sb2.append(str2);
        sb2.append(":");
        sb2.append(str);
        Log.d("isoparser", sb2.toString());
    }
}
