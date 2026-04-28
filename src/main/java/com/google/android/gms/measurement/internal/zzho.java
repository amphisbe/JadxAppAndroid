package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import r.j;

/* JADX INFO: loaded from: classes3.dex */
final class zzho extends j {
    private final /* synthetic */ zzhl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzho(zzhl zzhlVar, int i7) {
        super(20);
        this.zza = zzhlVar;
    }

    @Override // r.j
    public final /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        Preconditions.checkNotEmpty(str);
        return zzhl.zza(this.zza, str);
    }
}
