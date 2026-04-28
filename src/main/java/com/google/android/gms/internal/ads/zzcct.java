package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcct extends zzcbh implements TextureView.SurfaceTextureListener, zzcbr {
    private final zzccb zzc;
    private final zzccc zzd;
    private final zzcca zze;

    @Nullable
    private final zzdsj zzf;
    private zzcbg zzg;
    private Surface zzh;
    private zzcbs zzi;
    private String zzj;
    private String[] zzk;
    private boolean zzl;
    private int zzm;
    private zzcbz zzn;
    private final boolean zzo;
    private boolean zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private float zzt;

    public zzcct(Context context, zzccc zzcccVar, zzccb zzccbVar, boolean z3, boolean z7, zzcca zzccaVar, @Nullable zzdsj zzdsjVar) {
        super(context);
        this.zzm = 1;
        this.zzc = zzccbVar;
        this.zzd = zzcccVar;
        this.zzo = z3;
        this.zze = zzccaVar;
        zzcccVar.zza(this);
        this.zzf = zzdsjVar;
    }

    public static /* synthetic */ void zzG(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzi();
        }
    }

    public static /* synthetic */ void zzH(zzcct zzcctVar, int i7) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.onWindowVisibilityChanged(i7);
        }
    }

    public static /* synthetic */ void zzI(zzcct zzcctVar, String str) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzb("ExoPlayerAdapter error", str);
        }
    }

    public static /* synthetic */ void zzJ(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zze();
        }
    }

    public static /* synthetic */ void zzK(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zza();
        }
    }

    public static /* synthetic */ void zzL(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzh();
        }
    }

    public static /* synthetic */ void zzM(zzcct zzcctVar) {
        float fZza = zzcctVar.zzb.zza();
        zzcbs zzcbsVar = zzcctVar.zzi;
        if (zzcbsVar == null) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Trying to set volume before player is initialized.");
            return;
        }
        try {
            zzcbsVar.zzT(fZza, false);
        } catch (IOException e2) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("", e2);
        }
    }

    public static /* synthetic */ void zzN(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzd();
        }
    }

    public static /* synthetic */ void zzO(zzcct zzcctVar, int i7, int i9) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzj(i7, i9);
        }
    }

    public static /* synthetic */ void zzP(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzf();
        }
    }

    public static /* synthetic */ void zzQ(zzcct zzcctVar, String str) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzc("ExoPlayerAdapter exception", str);
        }
    }

    public static /* synthetic */ void zzS(zzcct zzcctVar) {
        zzcbg zzcbgVar = zzcctVar.zzg;
        if (zzcbgVar != null) {
            zzcbgVar.zzg();
        }
    }

    private static String zzT(String str, Exception exc) {
        return str + "/" + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }

    private final void zzU() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzQ(true);
        }
    }

    private final void zzV() {
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccs
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzP(this.zza);
            }
        });
        zzn();
        this.zzd.zzb();
        if (this.zzq) {
            zzp();
        }
    }

    private final void zzW(boolean z3, @Nullable Integer num) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null && !z3) {
            zzcbsVar.zzP(num);
            return;
        }
        if (this.zzj == null || this.zzh == null) {
            return;
        }
        if (z3) {
            if (!zzad()) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("No valid ExoPlayerAdapter exists when switch source.");
                return;
            } else {
                zzcbsVar.zzU();
                zzY();
            }
        }
        if (this.zzj.startsWith("cache:")) {
            zzcdn zzcdnVarZzo = this.zzc.zzo(this.zzj);
            if (zzcdnVarZzo instanceof zzcdw) {
                zzcbs zzcbsVarZza = ((zzcdw) zzcdnVarZzo).zza();
                this.zzi = zzcbsVarZza;
                zzcbsVarZza.zzP(num);
                if (!this.zzi.zzV()) {
                    int i9 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Precached video player has been released.");
                    return;
                }
            } else {
                if (!(zzcdnVarZzo instanceof zzcdt)) {
                    String strValueOf = String.valueOf(this.zzj);
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache miss: ".concat(strValueOf));
                    return;
                }
                zzcdt zzcdtVar = (zzcdt) zzcdnVarZzo;
                String strZzF = zzF();
                ByteBuffer byteBufferZzl = zzcdtVar.zzl();
                boolean zZzm = zzcdtVar.zzm();
                String strZzk = zzcdtVar.zzk();
                if (strZzk == null) {
                    int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Stream cache URL is null.");
                    return;
                } else {
                    zzcbs zzcbsVarZzE = zzE(num);
                    this.zzi = zzcbsVarZzE;
                    zzcbsVarZzE.zzG(new Uri[]{Uri.parse(strZzk)}, strZzF, byteBufferZzl, zZzm);
                }
            }
        } else {
            this.zzi = zzE(num);
            String strZzF2 = zzF();
            Uri[] uriArr = new Uri[this.zzk.length];
            int i12 = 0;
            while (true) {
                String[] strArr = this.zzk;
                if (i12 >= strArr.length) {
                    break;
                }
                uriArr[i12] = Uri.parse(strArr[i12]);
                i12++;
            }
            this.zzi.zzF(uriArr, strZzF2);
        }
        this.zzi.zzL(this);
        zzZ(this.zzh, false);
        if (this.zzi.zzV()) {
            int iZzt = this.zzi.zzt();
            this.zzm = iZzt;
            if (iZzt == 3) {
                zzV();
            }
        }
    }

    private final void zzX() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzQ(false);
        }
    }

    private final void zzY() {
        if (this.zzi != null) {
            zzZ(null, true);
            zzcbs zzcbsVar = this.zzi;
            if (zzcbsVar != null) {
                zzcbsVar.zzL(null);
                this.zzi.zzH();
                this.zzi = null;
            }
            this.zzm = 1;
            this.zzl = false;
            this.zzp = false;
            this.zzq = false;
        }
    }

    private final void zzZ(Surface surface, boolean z3) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar == null) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Trying to set surface before player is initialized.");
            return;
        }
        try {
            zzcbsVar.zzS(surface, z3);
        } catch (IOException e2) {
            int i9 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("", e2);
        }
    }

    private final void zzaa() {
        zzab(this.zzr, this.zzs);
    }

    private final void zzab(int i7, int i9) {
        float f5 = i9 > 0 ? i7 / i9 : 1.0f;
        if (this.zzt != f5) {
            this.zzt = f5;
            requestLayout();
        }
    }

    private final boolean zzac() {
        return zzad() && this.zzm != 1;
    }

    private final boolean zzad() {
        zzcbs zzcbsVar = this.zzi;
        return (zzcbsVar == null || !zzcbsVar.zzV() || this.zzl) ? false : true;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i9) {
        super.onMeasure(i7, i9);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f5 = this.zzt;
        if (f5 != 0.0f && this.zzn == null) {
            float f10 = measuredWidth;
            float f11 = f10 / measuredHeight;
            if (f5 > f11) {
                measuredHeight = (int) (f10 / f5);
            }
            if (f5 < f11) {
                measuredWidth = (int) (measuredHeight * f5);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzcbz zzcbzVar = this.zzn;
        if (zzcbzVar != null) {
            zzcbzVar.zzc(measuredWidth, measuredHeight);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i9) {
        zzdsj zzdsjVar;
        if (this.zzo) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zznF)).booleanValue() && (zzdsjVar = this.zzf) != null) {
                zzdsi zzdsiVarZza = zzdsjVar.zza();
                zzdsiVarZza.zzb(TextureRenderKeys.KEY_IS_ACTION, "svp_aepv");
                zzdsiVarZza.zzj();
            }
            zzcbz zzcbzVar = new zzcbz(getContext());
            this.zzn = zzcbzVar;
            zzcbzVar.zzd(surfaceTexture, i7, i9);
            zzcbz zzcbzVar2 = this.zzn;
            zzcbzVar2.start();
            SurfaceTexture surfaceTextureZzb = zzcbzVar2.zzb();
            if (surfaceTextureZzb != null) {
                surfaceTexture = surfaceTextureZzb;
            } else {
                this.zzn.zze();
                this.zzn = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.zzh = surface;
        if (this.zzi == null) {
            zzW(false, null);
        } else {
            zzZ(surface, true);
            if (!this.zze.zza) {
                zzU();
            }
        }
        if (this.zzr == 0 || this.zzs == 0) {
            zzab(i7, i9);
        } else {
            zzaa();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccp
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzL(this.zza);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzo();
        zzcbz zzcbzVar = this.zzn;
        if (zzcbzVar != null) {
            zzcbzVar.zze();
            this.zzn = null;
        }
        if (this.zzi != null) {
            zzX();
            Surface surface = this.zzh;
            if (surface != null) {
                surface.release();
            }
            this.zzh = null;
            zzZ(null, true);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccl
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzG(this.zza);
            }
        });
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i7, final int i9) {
        zzcbz zzcbzVar = this.zzn;
        if (zzcbzVar != null) {
            zzcbzVar.zzc(i7, i9);
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcck
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzO(this.zza, i7, i9);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzd.zzf(this);
        this.zza.zza(surfaceTexture, this.zzg);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i7) {
        com.google.android.gms.ads.internal.util.zze.zza("AdExoPlayerView3 window visibility changed to " + i7);
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccj
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzH(this.zza, i7);
            }
        });
        super.onWindowVisibilityChanged(i7);
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzA(int i7) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzN(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzB(int i7) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzR(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzC(@Nullable String str, @Nullable String[] strArr, @Nullable Integer num) {
        if (str == null) {
            return;
        }
        if (strArr == null) {
            this.zzk = new String[]{str};
        } else {
            this.zzk = (String[]) Arrays.copyOf(strArr, strArr.length);
        }
        String str2 = this.zzj;
        boolean z3 = false;
        if (this.zze.zzk && str2 != null && !str.equals(str2) && this.zzm == 4) {
            z3 = true;
        }
        this.zzj = str;
        zzW(z3, num);
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzD(int i7, int i9) {
        this.zzr = i7;
        this.zzs = i9;
        zzaa();
    }

    public final zzcbs zzE(@Nullable Integer num) {
        zzcca zzccaVar = this.zze;
        zzccb zzccbVar = this.zzc;
        zzceo zzceoVar = new zzceo(zzccbVar.getContext(), zzccaVar, zzccbVar, num);
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("ExoPlayerAdapter initialized.");
        return zzceoVar;
    }

    public final String zzF() {
        zzccb zzccbVar = this.zzc;
        return com.google.android.gms.ads.internal.zzv.zzr().zzc(zzccbVar.getContext(), zzccbVar.zzm().afmaVersion);
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final int zza() {
        if (zzac()) {
            return (int) this.zzi.zzy();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final int zzb() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            return zzcbsVar.zzr();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final int zzc() {
        if (zzac()) {
            return (int) this.zzi.zzz();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final int zzd() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final int zze() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final long zzf() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            return zzcbsVar.zzx();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final long zzg() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            return zzcbsVar.zzA();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final long zzh() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            return zzcbsVar.zzB();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzi(final boolean z3, final long j) {
        if (this.zzc != null) {
            zzcaf.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccm
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc.zzv(z3, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final String zzj() {
        return "ExoPlayer/2".concat(true != this.zzo ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzk(String str, Exception exc) {
        final String strZzT = zzT(str, exc);
        String strConcat = "ExoPlayerAdapter error: ".concat(strZzT);
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
        this.zzl = true;
        if (this.zze.zza) {
            zzX();
        }
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccq
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzI(this.zza, strZzT);
            }
        });
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "AdExoPlayerView.onError");
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzl(String str, Exception exc) {
        final String strZzT = zzT("onLoadException", exc);
        String strConcat = "ExoPlayerAdapter exception: ".concat(strZzT);
        int i7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "AdExoPlayerView.onException");
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccn
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzQ(this.zza, strZzT);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzm(int i7) {
        if (this.zzm != i7) {
            this.zzm = i7;
            if (i7 == 3) {
                zzV();
                return;
            }
            if (i7 != 4) {
                return;
            }
            if (this.zze.zza) {
                zzX();
            }
            this.zzd.zze();
            this.zzb.zzc();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccr
                @Override // java.lang.Runnable
                public final void run() {
                    zzcct.zzK(this.zza);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh, com.google.android.gms.internal.ads.zzcce
    public final void zzn() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcci
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzM(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzo() {
        if (zzac()) {
            if (this.zze.zza) {
                zzX();
            }
            this.zzi.zzO(false);
            this.zzd.zze();
            this.zzb.zzc();
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcco
                @Override // java.lang.Runnable
                public final void run() {
                    zzcct.zzN(this.zza);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzp() {
        if (!zzac()) {
            this.zzq = true;
            return;
        }
        if (this.zze.zza) {
            zzU();
        }
        this.zzi.zzO(true);
        this.zzd.zzc();
        this.zzb.zzb();
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcch
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzJ(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzq(int i7) {
        if (zzac()) {
            this.zzi.zzI(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzr(zzcbg zzcbgVar) {
        this.zzg = zzcbgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzs(@Nullable String str) {
        if (str != null) {
            zzC(str, null, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzt() {
        if (zzad()) {
            this.zzi.zzU();
            zzY();
        }
        zzccc zzcccVar = this.zzd;
        zzcccVar.zze();
        this.zzb.zzc();
        zzcccVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzu(float f5, float f10) {
        zzcbz zzcbzVar = this.zzn;
        if (zzcbzVar != null) {
            zzcbzVar.zzf(f5, f10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbr
    public final void zzv() {
        com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzccg
            @Override // java.lang.Runnable
            public final void run() {
                zzcct.zzS(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    @Nullable
    public final Integer zzw() {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            return zzcbsVar.zzC();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzx(int i7) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzJ(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzy(int i7) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzK(i7);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcbh
    public final void zzz(int i7) {
        zzcbs zzcbsVar = this.zzi;
        if (zzcbsVar != null) {
            zzcbsVar.zzM(i7);
        }
    }
}
