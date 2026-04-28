package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.CollectionUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcgi extends com.google.android.gms.ads.internal.client.zzec {
    private final zzccb zza;
    private final boolean zzc;
    private final boolean zzd;
    private int zze;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzeg zzf;
    private boolean zzg;
    private float zzi;
    private float zzj;
    private float zzk;
    private boolean zzl;
    private boolean zzm;
    private zzbhx zzn;
    private final Object zzb = new Object();
    private boolean zzh = true;

    public zzcgi(zzccb zzccbVar, float f5, boolean z3, boolean z7) {
        this.zza = zzccbVar;
        this.zzi = f5;
        this.zzc = z3;
        this.zzd = z7;
    }

    public static /* synthetic */ void zzd(zzcgi zzcgiVar, int i7, int i9, boolean z3, boolean z7) {
        int i10;
        boolean z10;
        boolean z11;
        com.google.android.gms.ads.internal.client.zzeg zzegVar;
        com.google.android.gms.ads.internal.client.zzeg zzegVar2;
        com.google.android.gms.ads.internal.client.zzeg zzegVar3;
        synchronized (zzcgiVar.zzb) {
            try {
                boolean z12 = zzcgiVar.zzg;
                if (z12 || i9 != 1) {
                    i10 = i9;
                    z10 = false;
                } else {
                    i9 = 1;
                    i10 = 1;
                    z10 = true;
                }
                boolean z13 = i7 != i9;
                if (z13 && i10 == 1) {
                    z11 = true;
                    i10 = 1;
                } else {
                    z11 = false;
                }
                boolean z14 = z13 && i10 == 2;
                boolean z15 = z13 && i10 == 3;
                zzcgiVar.zzg = z12 || z10;
                if (z10) {
                    try {
                        com.google.android.gms.ads.internal.client.zzeg zzegVar4 = zzcgiVar.zzf;
                        if (zzegVar4 != null) {
                            zzegVar4.zzi();
                        }
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e2);
                    }
                }
                if (z11 && (zzegVar3 = zzcgiVar.zzf) != null) {
                    zzegVar3.zzh();
                }
                if (z14 && (zzegVar2 = zzcgiVar.zzf) != null) {
                    zzegVar2.zzg();
                }
                if (z15) {
                    com.google.android.gms.ads.internal.client.zzeg zzegVar5 = zzcgiVar.zzf;
                    if (zzegVar5 != null) {
                        zzegVar5.zze();
                    }
                    zzcgiVar.zza.zzw();
                }
                if (z3 != z7 && (zzegVar = zzcgiVar.zzf) != null) {
                    zzegVar.zzf(z7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzw(final int i7, final int i9, final boolean z3, final boolean z7) {
        zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgh
            @Override // java.lang.Runnable
            public final void run() {
                zzcgi.zzd(this.zza, i7, i9, z3, z7);
            }
        });
    }

    private final void zzx(String str, @Nullable Map map) {
        final HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put(TextureRenderKeys.KEY_IS_ACTION, str);
        zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgg
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza.zzd("pubVideoCmd", map2);
            }
        });
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final float zze() {
        float f5;
        synchronized (this.zzb) {
            f5 = this.zzk;
        }
        return f5;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final float zzf() {
        float f5;
        synchronized (this.zzb) {
            f5 = this.zzj;
        }
        return f5;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final float zzg() {
        float f5;
        synchronized (this.zzb) {
            f5 = this.zzi;
        }
        return f5;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final int zzh() {
        int i7;
        synchronized (this.zzb) {
            i7 = this.zze;
        }
        return i7;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzeg zzi() throws RemoteException {
        com.google.android.gms.ads.internal.client.zzeg zzegVar;
        synchronized (this.zzb) {
            zzegVar = this.zzf;
        }
        return zzegVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final void zzj(boolean z3) {
        zzx(true != z3 ? CampaignEx.JSON_NATIVE_VIDEO_UNMUTE : "mute", null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final void zzk() {
        zzx(CampaignEx.JSON_NATIVE_VIDEO_PAUSE, null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final void zzl() {
        zzx("play", null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final void zzm(@Nullable com.google.android.gms.ads.internal.client.zzeg zzegVar) {
        synchronized (this.zzb) {
            this.zzf = zzegVar;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final void zzn() {
        zzx("stop", null);
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final boolean zzo() {
        boolean z3;
        Object obj = this.zzb;
        boolean zZzp = zzp();
        synchronized (obj) {
            z3 = false;
            if (!zZzp) {
                try {
                    if (this.zzm && this.zzd) {
                        z3 = true;
                    }
                } finally {
                }
            }
        }
        return z3;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final boolean zzp() {
        boolean z3;
        synchronized (this.zzb) {
            try {
                z3 = false;
                if (this.zzc && this.zzl) {
                    z3 = true;
                }
            } finally {
            }
        }
        return z3;
    }

    @Override // com.google.android.gms.ads.internal.client.zzed
    public final boolean zzq() {
        boolean z3;
        synchronized (this.zzb) {
            z3 = this.zzh;
        }
        return z3;
    }

    public final void zzr(float f5, float f10, int i7, boolean z3, float f11) {
        boolean z7;
        boolean z10;
        int i9;
        synchronized (this.zzb) {
            try {
                z7 = true;
                if (f10 == this.zzi && f11 == this.zzk) {
                    z7 = false;
                }
                this.zzi = f10;
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzni)).booleanValue()) {
                    this.zzj = f5;
                }
                z10 = this.zzh;
                this.zzh = z3;
                i9 = this.zze;
                this.zze = i7;
                float f12 = this.zzk;
                this.zzk = f11;
                if (Math.abs(f11 - f12) > 1.0E-4f) {
                    this.zza.zzF().invalidate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            try {
                zzbhx zzbhxVar = this.zzn;
                if (zzbhxVar != null) {
                    zzbhxVar.zze();
                }
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e2);
            }
        }
        zzw(i9, i7, z10, z3);
    }

    public final void zzs(com.google.android.gms.ads.internal.client.zzgc zzgcVar) {
        Object obj = this.zzb;
        boolean z3 = zzgcVar.zzb;
        boolean z7 = zzgcVar.zzc;
        synchronized (obj) {
            this.zzl = z3;
            this.zzm = z7;
        }
        boolean z10 = zzgcVar.zza;
        zzx("initialState", CollectionUtils.mapOf("muteStart", true != z10 ? "0" : "1", "customControlsRequested", true != z3 ? "0" : "1", "clickToExpandRequested", true != z7 ? "0" : "1"));
    }

    public final void zzt(float f5) {
        synchronized (this.zzb) {
            this.zzj = f5;
        }
    }

    public final void zzu() {
        boolean z3;
        int i7;
        synchronized (this.zzb) {
            z3 = this.zzh;
            i7 = this.zze;
            this.zze = 3;
        }
        zzw(i7, 3, z3, z3);
    }

    public final void zzv(zzbhx zzbhxVar) {
        synchronized (this.zzb) {
            this.zzn = zzbhxVar;
        }
    }
}
