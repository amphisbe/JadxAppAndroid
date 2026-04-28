package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcdn implements Releasable {
    protected final Context zza;
    protected final String zzb;
    protected final WeakReference zzc;

    public zzcdn(zzccb zzccbVar) {
        Context context = zzccbVar.getContext();
        this.zza = context;
        this.zzb = com.google.android.gms.ads.internal.zzv.zzr().zzc(context, zzccbVar.zzm().afmaVersion);
        this.zzc = new WeakReference(zzccbVar);
    }

    public static /* bridge */ /* synthetic */ void zze(zzcdn zzcdnVar, String str, Map map) {
        zzccb zzccbVar = (zzccb) zzcdnVar.zzc.get();
        if (zzccbVar != null) {
            zzccbVar.zzd("onPrecacheEvent", map);
        }
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void release() {
    }

    public abstract void zzf();

    public final void zzg(String str, @Nullable String str2, String str3, @Nullable String str4) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdm(this, str, str2, str3, str4));
    }

    public final void zzh(String str, String str2, int i7) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdk(this, str, str2, i7));
    }

    public final void zzj(String str, String str2, long j) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdl(this, str, str2, j));
    }

    public final void zzn(String str, String str2, int i7, int i9, long j, long j9, boolean z3, int i10, int i11) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdj(this, str, str2, i7, i9, j, j9, z3, i10, i11));
    }

    public final void zzo(String str, String str2, long j, long j9, boolean z3, long j10, long j11, long j12, int i7, int i9) {
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzcdi(this, str, str2, j, j9, j10, j11, j12, z3, i7, i9));
    }

    public void zzp(int i7) {
    }

    public void zzq(int i7) {
    }

    public void zzr(int i7) {
    }

    public void zzs(int i7) {
    }

    public abstract boolean zzt(String str);

    public boolean zzu(String str, String[] strArr) {
        return zzt(str);
    }

    public boolean zzw(String str, String[] strArr, zzcdf zzcdfVar) {
        return zzt(str);
    }
}
