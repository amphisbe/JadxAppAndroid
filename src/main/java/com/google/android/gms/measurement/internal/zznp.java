package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zznp extends zzav {
    private final /* synthetic */ zznq zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zznp(zznq zznqVar, zzjc zzjcVar) {
        super(zzjcVar);
        this.zza = zznqVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzav
    public final void zzb() {
        this.zza.zzu();
        this.zza.zzj().zzp().zza("Starting upload from DelayedRunnable");
        this.zza.zzg.zzw();
    }
}
