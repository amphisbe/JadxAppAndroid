package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzabw {
    private final zzaat zza = new zzaat();

    @Nullable
    private final zzabu zzb;

    @Nullable
    private final zzabv zzc;
    private boolean zzd;

    @Nullable
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzabw(@Nullable Context context) {
        DisplayManager displayManager;
        zzabu zzabuVar = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new zzabu(this, displayManager);
        this.zzb = zzabuVar;
        this.zzc = zzabuVar != null ? zzabv.zza() : null;
        this.zzk = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
    }

    public static /* bridge */ /* synthetic */ void zzb(zzabw zzabwVar, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            zzabwVar.zzk = refreshRate;
            zzabwVar.zzl = (refreshRate * 80) / 100;
        } else {
            zzea.zzf("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            zzabwVar.zzk = -9223372036854775807L;
            zzabwVar.zzl = -9223372036854775807L;
        }
    }

    private final void zzk() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || this.zzh == 0.0f) {
            return;
        }
        this.zzh = 0.0f;
        zzabt.zza(surface, 0.0f);
    }

    private final void zzl() {
        this.zzm = 0L;
        this.zzp = -1L;
        this.zzn = -1L;
    }

    private final void zzm() {
        if (Build.VERSION.SDK_INT < 30 || this.zze == null) {
            return;
        }
        zzaat zzaatVar = this.zza;
        float fZza = zzaatVar.zzg() ? zzaatVar.zza() : this.zzf;
        float f5 = this.zzg;
        if (fZza != f5) {
            if (fZza != -1.0f && f5 != -1.0f) {
                float f10 = 1.0f;
                if (zzaatVar.zzg() && zzaatVar.zzd() >= 5000000000L) {
                    f10 = 0.02f;
                }
                if (Math.abs(fZza - this.zzg) < f10) {
                    return;
                }
            } else if (fZza == -1.0f && zzaatVar.zzb() < 30) {
                return;
            }
            this.zzg = fZza;
            zzn(false);
        }
    }

    private final void zzn(boolean z3) {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE) {
            return;
        }
        float f5 = 0.0f;
        if (this.zzd) {
            float f10 = this.zzg;
            if (f10 != -1.0f) {
                f5 = this.zzi * f10;
            }
        }
        if (z3 || this.zzh != f5) {
            this.zzh = f5;
            zzabt.zza(surface, f5);
        }
    }

    public final long zza(long j) {
        long j9;
        if (this.zzp != -1) {
            zzaat zzaatVar = this.zza;
            if (zzaatVar.zzg()) {
                long jZzc = zzaatVar.zzc();
                long j10 = this.zzq + ((long) (((this.zzm - this.zzp) * jZzc) / this.zzi));
                if (Math.abs(j - j10) > 20000000) {
                    zzl();
                } else {
                    j = j10;
                }
            }
        }
        this.zzn = this.zzm;
        this.zzo = j;
        zzabv zzabvVar = this.zzc;
        if (zzabvVar != null && this.zzk != -9223372036854775807L) {
            long j11 = zzabvVar.zza;
            if (j11 != -9223372036854775807L) {
                long j12 = this.zzk;
                long j13 = (((j - j11) / j12) * j12) + j11;
                if (j <= j13) {
                    j9 = j13 - j12;
                } else {
                    j9 = j13;
                    j13 = j12 + j13;
                }
                long j14 = this.zzl;
                if (j13 - j >= j - j9) {
                    j13 = j9;
                }
                return j13 - j14;
            }
        }
        return j;
    }

    public final void zzc(float f5) {
        this.zzf = f5;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long j) {
        long j9 = this.zzn;
        if (j9 != -1) {
            this.zzp = j9;
            this.zzq = this.zzo;
        }
        this.zzm++;
        this.zza.zze(j * 1000);
        zzm();
    }

    public final void zze(float f5) {
        this.zzi = f5;
        zzl();
        zzn(false);
    }

    public final void zzf() {
        zzl();
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        zzabu zzabuVar = this.zzb;
        if (zzabuVar != null) {
            zzabv zzabvVar = this.zzc;
            zzabvVar.getClass();
            zzabvVar.zzb();
            zzabuVar.zza();
        }
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzabu zzabuVar = this.zzb;
        if (zzabuVar != null) {
            zzabuVar.zzb();
            zzabv zzabvVar = this.zzc;
            zzabvVar.getClass();
            zzabvVar.zzc();
        }
        zzk();
    }

    public final void zzi(@Nullable Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzk();
        this.zze = surface;
        zzn(true);
    }

    public final void zzj(int i7) {
        if (this.zzj == i7) {
            return;
        }
        this.zzj = i7;
        zzn(true);
    }
}
