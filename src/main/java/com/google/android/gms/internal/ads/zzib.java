package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzib {
    private final zzfwh zza;
    private final Handler zzb;

    @Nullable
    private zzia zzc;

    @Nullable
    private zze zzd;
    private int zzf;
    private zzch zzh;
    private float zzg = 1.0f;
    private int zze = 0;

    public zzib(final Context context, Looper looper, zzia zziaVar) {
        this.zza = zzfwl.zza(new zzfwh() { // from class: com.google.android.gms.internal.ads.zzhz
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object zza() {
                return zzcj.zzc(context);
            }
        });
        this.zzc = zziaVar;
        this.zzb = new Handler(looper);
    }

    public static /* synthetic */ void zzc(zzib zzibVar, int i7) {
        if (i7 == -3 || i7 == -2) {
            if (i7 != -2) {
                zzibVar.zzh(4);
                return;
            } else {
                zzibVar.zzg(0);
                zzibVar.zzh(3);
                return;
            }
        }
        if (i7 == -1) {
            zzibVar.zzg(-1);
            zzibVar.zzf();
            zzibVar.zzh(1);
        } else if (i7 != 1) {
            N.r(i7, "Unknown focus change type: ", "AudioFocusManager");
        } else {
            zzibVar.zzh(2);
            zzibVar.zzg(1);
        }
    }

    private final void zzf() {
        int i7 = this.zze;
        if (i7 == 1 || i7 == 0 || this.zzh == null) {
            return;
        }
        zzcj.zza((AudioManager) this.zza.zza(), this.zzh);
    }

    private final void zzg(int i7) {
        zzia zziaVar = this.zzc;
        if (zziaVar != null) {
            zziaVar.zza(i7);
        }
    }

    private final void zzh(int i7) {
        if (this.zze == i7) {
            return;
        }
        this.zze = i7;
        float f5 = i7 == 4 ? 0.2f : 1.0f;
        if (this.zzg != f5) {
            this.zzg = f5;
            zzia zziaVar = this.zzc;
            if (zziaVar != null) {
                zziaVar.zzb(f5);
            }
        }
    }

    public final float zza() {
        return this.zzg;
    }

    public final int zzb(boolean z3, int i7) {
        if (i7 == 1 || this.zzf != 1) {
            zzf();
            zzh(0);
            return 1;
        }
        if (!z3) {
            int i9 = this.zze;
            if (i9 != 1) {
                return i9 != 3 ? 1 : 0;
            }
            return -1;
        }
        if (this.zze == 2) {
            return 1;
        }
        if (this.zzh == null) {
            zzce zzceVar = new zzce(1);
            zze zzeVar = this.zzd;
            zzeVar.getClass();
            zzceVar.zza(zzeVar);
            zzceVar.zzb(new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.gms.internal.ads.zzhy
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i10) {
                    zzib.zzc(this.zza, i10);
                }
            }, this.zzb);
            this.zzh = zzceVar.zzc();
        }
        if (zzcj.zzb((AudioManager) this.zza.zza(), this.zzh) == 1) {
            zzh(2);
            return 1;
        }
        zzh(1);
        return -1;
    }

    public final void zzd() {
        this.zzc = null;
        zzf();
        zzh(0);
    }

    public final void zze(@Nullable zze zzeVar) {
        if (Objects.equals(this.zzd, zzeVar)) {
            return;
        }
        this.zzd = zzeVar;
        this.zzf = zzeVar == null ? 0 : 1;
    }
}
