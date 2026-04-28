package com.google.android.gms.internal.auth;

import android.util.Log;
import com.mbridge.msdk.video.bt.component.e;

/* JADX INFO: loaded from: classes2.dex */
final class zzcw extends zzdc {
    public zzcw(zzcz zzczVar, String str, Boolean bool, boolean z3) {
        super(zzczVar, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        if (zzcb.zzc.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (zzcb.zzd.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        StringBuilder sbK = e.k("Invalid boolean value for ", this.zzc, ": ");
        sbK.append((String) obj);
        Log.e("PhenotypeFlag", sbK.toString());
        return null;
    }
}
