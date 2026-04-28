package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes2.dex */
public interface zzccb extends zzcgs, zzcgv, zzbna {
    Context getContext();

    void setBackgroundColor(int i7);

    void zzA(int i7);

    void zzB(int i7);

    void zzC(zzcgi zzcgiVar);

    void zzdi();

    int zzf();

    int zzg();

    int zzh();

    @Nullable
    Activity zzi();

    @Nullable
    com.google.android.gms.ads.internal.zza zzj();

    @Nullable
    zzbdq zzk();

    zzbdr zzl();

    VersionInfoParcel zzm();

    @Nullable
    zzcbq zzn();

    @Nullable
    zzcdn zzo(String str);

    @Nullable
    zzcgi zzq();

    @Nullable
    String zzr();

    String zzs();

    void zzt(String str, zzcdn zzcdnVar);

    void zzv(boolean z3, long j);

    void zzw();

    void zzx(int i7);

    void zzy(int i7);

    void zzz(boolean z3);
}
