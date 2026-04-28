package com.google.android.gms.internal.auth;

import android.util.Log;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes2.dex */
final class zzcv extends zzdc {
    public zzcv(zzcz zzczVar, String str, Long l9, boolean z3) {
        super(zzczVar, str, l9, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder sbK = e.k("Invalid long value for ", this.zzc, ": ");
            sbK.append((String) obj);
            Log.e("PhenotypeFlag", sbK.toString());
            return null;
        }
    }
}
