package com.google.android.gms.internal.auth;

import android.util.Log;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes2.dex */
final class zzcx extends zzdc {
    public zzcx(zzcz zzczVar, String str, Double d9, boolean z3) {
        super(zzczVar, str, d9, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder sbK = e.k("Invalid double value for ", this.zzc, ": ");
            sbK.append((String) obj);
            Log.e("PhenotypeFlag", sbK.toString());
            return null;
        }
    }
}
