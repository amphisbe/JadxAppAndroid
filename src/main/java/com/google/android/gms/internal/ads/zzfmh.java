package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfmh extends zzfmk {

    @SuppressLint({"StaticFieldLeak"})
    private static final zzfmh zzb = new zzfmh();

    private zzfmh() {
    }

    public static zzfmh zza() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    public final void zzb(boolean z3) {
        Iterator it = zzfmi.zza().zzc().iterator();
        while (it.hasNext()) {
            ((zzflp) it.next()).zzg().zzk(z3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmk
    public final boolean zzc() {
        Iterator it = zzfmi.zza().zzb().iterator();
        while (it.hasNext()) {
            View viewZzf = ((zzflp) it.next()).zzf();
            if (viewZzf != null && viewZzf.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
