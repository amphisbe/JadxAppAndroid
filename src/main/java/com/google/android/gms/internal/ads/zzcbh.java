package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.TextureView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcbh extends TextureView implements zzcce {
    protected final zzcbv zza;
    protected final zzccf zzb;

    public zzcbh(Context context) {
        super(context);
        this.zza = new zzcbv();
        this.zzb = new zzccf(context, this);
    }

    public void zzA(int i7) {
    }

    public void zzB(int i7) {
    }

    public void zzC(@Nullable String str, @Nullable String[] strArr, @Nullable Integer num) {
        zzs(str);
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract int zzc();

    public abstract int zzd();

    public abstract int zze();

    public abstract long zzf();

    public abstract long zzg();

    public abstract long zzh();

    public abstract String zzj();

    public abstract void zzn();

    public abstract void zzo();

    public abstract void zzp();

    public abstract void zzq(int i7);

    public abstract void zzr(zzcbg zzcbgVar);

    public abstract void zzs(@Nullable String str);

    public abstract void zzt();

    public abstract void zzu(float f5, float f10);

    @Nullable
    public Integer zzw() {
        return null;
    }

    public void zzx(int i7) {
    }

    public void zzy(int i7) {
    }

    public void zzz(int i7) {
    }
}
