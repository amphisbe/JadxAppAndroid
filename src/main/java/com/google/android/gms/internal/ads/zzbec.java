package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.Objects;
import o.AbstractC4089a;

/* JADX INFO: loaded from: classes2.dex */
final class zzbec extends AbstractC4089a {
    final /* synthetic */ zzbed zza;

    public zzbec(zzbed zzbedVar) {
        Objects.requireNonNull(zzbedVar);
        this.zza = zzbedVar;
    }

    @Override // o.AbstractC4089a
    public final void onNavigationEvent(int i7, @Nullable Bundle bundle) {
        this.zza.zze(i7);
    }
}
