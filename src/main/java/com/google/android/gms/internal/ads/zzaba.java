package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaba extends zztp implements zzabr {
    private static final int[] zzb = {1920, 1600, 1440, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 960, 854, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private int zzA;
    private int zzB;

    @Nullable
    private zzmh zzC;
    private boolean zzD;
    private long zzE;
    private int zzF;
    private long zzG;
    private zzcd zzH;

    @Nullable
    private zzcd zzI;
    private int zzJ;
    private int zzK;

    @Nullable
    private zzabp zzL;
    private long zzM;
    private long zzN;
    private boolean zzO;
    private final Context zze;
    private final boolean zzf;
    private final zzaci zzg;
    private final boolean zzh;
    private final zzabs zzi;
    private final zzabq zzj;
    private final PriorityQueue zzk;
    private zzaaz zzl;
    private boolean zzm;
    private boolean zzn;
    private zzaco zzo;
    private boolean zzp;
    private int zzq;
    private List zzr;

    @Nullable
    private Surface zzs;

    @Nullable
    private zzabd zzt;
    private zzeo zzu;
    private boolean zzv;
    private int zzw;
    private int zzx;
    private long zzy;
    private int zzz;

    public zzaba(zzaay zzaayVar) {
        super(2, zzaayVar.zzd, zzaayVar.zzc, false, 30.0f);
        Context applicationContext = zzaayVar.zza.getApplicationContext();
        this.zze = applicationContext;
        this.zzo = null;
        this.zzg = new zzaci(zzaayVar.zze, zzaayVar.zzf);
        this.zzf = this.zzo == null;
        this.zzi = new zzabs(applicationContext, this, 0L);
        this.zzj = new zzabq();
        this.zzh = "NVIDIA".equals(Build.MANUFACTURER);
        this.zzu = zzeo.zza;
        this.zzw = 1;
        this.zzx = 0;
        this.zzH = zzcd.zza;
        this.zzK = 0;
        this.zzI = null;
        this.zzJ = -1000;
        this.zzM = -9223372036854775807L;
        this.zzN = -9223372036854775807L;
        this.zzk = new PriorityQueue();
        this.zzC = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int zzaf(com.google.android.gms.internal.ads.zzti r11, com.google.android.gms.internal.ads.zzz r12) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaba.zzaf(com.google.android.gms.internal.ads.zzti, com.google.android.gms.internal.ads.zzz):int");
    }

    public static int zzag(zzti zztiVar, zzz zzzVar) {
        int i7 = zzzVar.zzp;
        if (i7 == -1) {
            return zzaf(zztiVar, zzzVar);
        }
        List list = zzzVar.zzr;
        int size = list.size();
        int length = 0;
        for (int i9 = 0; i9 < size; i9++) {
            length += ((byte[]) list.get(i9)).length;
        }
        return i7 + length;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean zzbe(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 2924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaba.zzbe(java.lang.String):boolean");
    }

    public static final boolean zzbf(zzti zztiVar) {
        return Build.VERSION.SDK_INT >= 35 && zztiVar.zzh;
    }

    @Nullable
    private final Surface zzbg(zzti zztiVar) {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            return zzacoVar.zzb();
        }
        Surface surface = this.zzs;
        if (surface != null) {
            return surface;
        }
        if (zzbf(zztiVar)) {
            return null;
        }
        zzdd.zzf(zzbd(zztiVar));
        zzabd zzabdVar = this.zzt;
        if (zzabdVar != null) {
            if (zzabdVar.zza != zztiVar.zzf) {
                zzbl();
            }
        }
        if (this.zzt == null) {
            this.zzt = zzabd.zza(this.zze, zztiVar.zzf);
        }
        return this.zzt;
    }

    private static List zzbh(Context context, zztr zztrVar, zzz zzzVar, boolean z3, boolean z7) throws zztw {
        String str = zzzVar.zzo;
        if (str == null) {
            return zzfyq.zzn();
        }
        if ("video/dolby-vision".equals(str) && !zzaax.zza(context)) {
            List listZzc = zzuc.zzc(zztrVar, zzzVar, z3, z7);
            if (!listZzc.isEmpty()) {
                return listZzc;
            }
        }
        return zzuc.zze(zztrVar, zzzVar, z3, z7);
    }

    private final void zzbi() {
        zzcd zzcdVar = this.zzI;
        if (zzcdVar != null) {
            this.zzg.zzt(zzcdVar);
        }
    }

    private final void zzbj(long j, long j9, zzz zzzVar) {
        zzabp zzabpVar = this.zzL;
        if (zzabpVar != null) {
            zzabpVar.zzcT(j, j9, zzzVar, zzaC());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzbk() {
        this.zzg.zzq(this.zzs);
        this.zzv = true;
    }

    private final void zzbl() {
        zzabd zzabdVar = this.zzt;
        if (zzabdVar != null) {
            zzabdVar.release();
            this.zzt = null;
        }
    }

    private final void zzbm(@Nullable Object obj) throws zzin {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.zzs == surface) {
            if (surface != null) {
                zzbi();
                Surface surface2 = this.zzs;
                if (surface2 == null || !this.zzv) {
                    return;
                }
                this.zzg.zzq(surface2);
                return;
            }
            return;
        }
        this.zzs = surface;
        if (this.zzo == null) {
            this.zzi.zzk(surface);
        }
        this.zzv = false;
        int iZzcU = zzcU();
        zztf zztfVarZzaF = zzaF();
        if (zztfVarZzaF != null && this.zzo == null) {
            zzti zztiVarZzaH = zzaH();
            zztiVarZzaH.getClass();
            if (!zzbn(zztiVarZzaH) || this.zzm) {
                zzaM();
                zzaJ();
            } else {
                Surface surfaceZzbg = zzbg(zztiVarZzaH);
                if (surfaceZzbg != null) {
                    zztfVarZzaF.zzp(surfaceZzbg);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    zztfVarZzaF.zzi();
                }
            }
        }
        if (surface != null) {
            zzbi();
        } else {
            this.zzI = null;
            zzaco zzacoVar = this.zzo;
            if (zzacoVar != null) {
                zzacoVar.zzi();
            }
        }
        if (iZzcU == 2) {
            zzaco zzacoVar2 = this.zzo;
            if (zzacoVar2 != null) {
                zzacoVar2.zzk(true);
            } else {
                this.zzi.zzc(true);
            }
        }
    }

    private final boolean zzbn(zzti zztiVar) {
        if (this.zzo != null) {
            return true;
        }
        Surface surface = this.zzs;
        return (surface != null && surface.isValid()) || zzbf(zztiVar) || zzbd(zztiVar);
    }

    private final boolean zzbo(zzhs zzhsVar) {
        return zzhsVar.zze < zzcW();
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzA(long j, boolean z3) throws zzin {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null && !z3) {
            zzacoVar.zzj(true);
        }
        super.zzA(j, z3);
        if (this.zzo == null) {
            this.zzi.zzg();
        }
        if (z3) {
            zzaco zzacoVar2 = this.zzo;
            if (zzacoVar2 != null) {
                zzacoVar2.zzk(false);
            } else {
                this.zzi.zzc(false);
            }
        }
        this.zzA = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzic
    public final void zzB() {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar == null || !this.zzf) {
            return;
        }
        zzacoVar.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzD() {
        try {
            super.zzD();
        } finally {
            this.zzp = false;
            this.zzM = -9223372036854775807L;
            zzbl();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzic
    public final void zzE() {
        this.zzz = 0;
        this.zzy = zzcX().zzb();
        this.zzE = 0L;
        this.zzF = 0;
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            zzacoVar.zzx();
        } else {
            this.zzi.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzic
    public final void zzF() {
        if (this.zzz > 0) {
            long jZzb = zzcX().zzb();
            this.zzg.zzn(this.zzz, jZzb - this.zzy);
            this.zzz = 0;
            this.zzy = jZzb;
        }
        int i7 = this.zzF;
        if (i7 != 0) {
            this.zzg.zzr(this.zzE, i7);
            this.zzE = 0L;
            this.zzF = 0;
        }
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            zzacoVar.zzy();
        } else {
            this.zzi.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzG(zzz[] zzzVarArr, long j, long j9, zzvh zzvhVar) throws zzin {
        super.zzG(zzzVarArr, j, j9, zzvhVar);
        zzbl zzblVarZzi = zzi();
        if (zzblVarZzi.zzo()) {
            this.zzN = -9223372036854775807L;
        } else {
            this.zzN = zzblVarZzi.zzn(zzvhVar.zza, new zzbj()).zzd;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic, com.google.android.gms.internal.ads.zzma
    public final void zzN(float f5, float f10) throws zzin {
        super.zzN(f5, f10);
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            zzacoVar.zzt(f5);
        } else {
            this.zzi.zzl(f5);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzma, com.google.android.gms.internal.ads.zzmd
    public final String zzV() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzma
    public final void zzW(long j, long j9) throws Throwable {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            try {
                zzacoVar.zzo(j, j9);
            } catch (zzacn e2) {
                throw zzk(e2, e2.zza, false, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE);
            }
        }
        super.zzW(j, j9);
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzma
    public final boolean zzX() {
        if (!super.zzX()) {
            return false;
        }
        zzaco zzacoVar = this.zzo;
        return zzacoVar == null || zzacoVar.zzB();
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzma
    public final boolean zzY() {
        boolean zZzY = super.zzY();
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            return zzacoVar.zzD(zZzY);
        }
        if (zZzY && zzaF() == null) {
            return true;
        }
        return this.zzi.zzm(zZzY);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final zzth zzaG(Throwable th, @Nullable zzti zztiVar) {
        return new zzaau(th, zztiVar, this.zzs);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzaK(long j) {
        super.zzaK(j);
        this.zzB--;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzaL(zzhs zzhsVar) throws zzin {
        int iZzay = zzay(zzhsVar);
        if (Build.VERSION.SDK_INT < 34 || (iZzay & 32) == 0) {
            this.zzB++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzaN() {
        super.zzaN();
        this.zzk.clear();
        this.zzB = 0;
        this.zzD = false;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzaT(zzz zzzVar) throws zzin {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar == null || zzacoVar.zzC()) {
            return true;
        }
        try {
            zzacoVar.zzA(zzzVar);
            return true;
        } catch (zzacn e2) {
            throw zzk(e2, zzzVar, false, 7000);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzaU(zzhs zzhsVar) {
        boolean z3 = false;
        if (!zzR() && !zzhsVar.zzh() && this.zzN != -9223372036854775807L) {
            if (this.zzN - (zzhsVar.zze - zzaA()) > 100000 && zzbo(zzhsVar)) {
                if (zzhsVar.zze()) {
                    return false;
                }
                if (zzhsVar.zzi()) {
                    zzhsVar.zzb();
                    z3 = true;
                }
                if (z3) {
                    ((zztp) this).zza.zzd++;
                }
            }
        }
        return z3;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzaV() {
        return this.zzC == null || this.zzD || zzaQ() || zzaz() != -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzaW(zzti zztiVar) {
        return zzbn(zztiVar);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzaX() {
        zzti zztiVarZzaH = zzaH();
        if (this.zzo != null && zztiVarZzaH != null) {
            String str = zztiVarZzaH.zza;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.zzaX();
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final float zzaa(float f5, zzz zzzVar, zzz[] zzzVarArr) {
        zzti zztiVarZzaH;
        float fMax = -1.0f;
        for (zzz zzzVar2 : zzzVarArr) {
            float f10 = zzzVar2.zzz;
            if (f10 != -1.0f) {
                fMax = Math.max(fMax, f10);
            }
        }
        float f11 = fMax == -1.0f ? -1.0f : fMax * f5;
        if (this.zzC == null || (zztiVarZzaH = zzaH()) == null) {
            return f11;
        }
        float fZza = zztiVarZzaH.zza(zzzVar.zzv, zzzVar.zzw);
        return f11 != -1.0f ? Math.max(f11, fZza) : fZza;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final int zzab(zztr zztrVar, zzz zzzVar) throws zztw {
        boolean z3;
        String str = zzzVar.zzo;
        if (!zzay.zzj(str)) {
            return 128;
        }
        Context context = this.zze;
        int i7 = 0;
        boolean z7 = zzzVar.zzs != null;
        List listZzbh = zzbh(context, zztrVar, zzzVar, z7, false);
        if (z7 && listZzbh.isEmpty()) {
            listZzbh = zzbh(context, zztrVar, zzzVar, false, false);
        }
        if (listZzbh.isEmpty()) {
            return 129;
        }
        if (!zztp.zzaY(zzzVar)) {
            return 130;
        }
        zzti zztiVar = (zzti) listZzbh.get(0);
        boolean zZzf = zztiVar.zzf(zzzVar);
        if (zZzf) {
            z3 = true;
        } else {
            for (int i9 = 1; i9 < listZzbh.size(); i9++) {
                zzti zztiVar2 = (zzti) listZzbh.get(i9);
                if (zztiVar2.zzf(zzzVar)) {
                    zZzf = true;
                    z3 = false;
                    zztiVar = zztiVar2;
                    break;
                }
            }
            z3 = true;
        }
        int i10 = true != zZzf ? 3 : 4;
        int i11 = true != zztiVar.zzg(zzzVar) ? 8 : 16;
        int i12 = true != zztiVar.zzg ? 0 : 64;
        int i13 = true != z3 ? 0 : 128;
        if ("video/dolby-vision".equals(str) && !zzaax.zza(context)) {
            i13 = 256;
        }
        if (zZzf) {
            List listZzbh2 = zzbh(context, zztrVar, zzzVar, z7, true);
            if (!listZzbh2.isEmpty()) {
                zzti zztiVar3 = (zzti) zzuc.zzf(listZzbh2, zzzVar).get(0);
                if (zztiVar3.zzf(zzzVar) && zztiVar3.zzg(zzzVar)) {
                    i7 = 32;
                }
            }
        }
        return i13 | i10 | i11 | i7 | i12;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final zzie zzad(zzti zztiVar, zzz zzzVar, zzz zzzVar2) {
        int i7;
        int i9;
        zzie zzieVarZzc = zztiVar.zzc(zzzVar, zzzVar2);
        int i10 = zzieVarZzc.zze;
        zzaaz zzaazVar = this.zzl;
        zzaazVar.getClass();
        if (zzzVar2.zzv > zzaazVar.zza || zzzVar2.zzw > zzaazVar.zzb) {
            i10 |= 256;
        }
        if (zzag(zztiVar, zzzVar2) > zzaazVar.zzc) {
            i10 |= 64;
        }
        String str = zztiVar.zza;
        if (i10 != 0) {
            i9 = i10;
            i7 = 0;
        } else {
            i7 = zzieVarZzc.zzd;
            i9 = 0;
        }
        return new zzie(str, zzzVar, zzzVar2, i7, i9);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    @Nullable
    public final zzie zzae(zzkv zzkvVar) throws zzin {
        zzie zzieVarZzae = super.zzae(zzkvVar);
        zzz zzzVar = zzkvVar.zza;
        zzzVar.getClass();
        this.zzg.zzp(zzzVar, zzieVarZzae);
        return zzieVarZzae;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
    
        r3 = null;
     */
    @Override // com.google.android.gms.internal.ads.zztp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zztc zzaj(com.google.android.gms.internal.ads.zzti r21, com.google.android.gms.internal.ads.zzz r22, @androidx.annotation.Nullable android.media.MediaCrypto r23, float r24) {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaba.zzaj(com.google.android.gms.internal.ads.zzti, com.google.android.gms.internal.ads.zzz, android.media.MediaCrypto, float):com.google.android.gms.internal.ads.zztc");
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final List zzak(zztr zztrVar, zzz zzzVar, boolean z3) throws zztw {
        return zzuc.zzf(zzbh(this.zze, zztrVar, zzzVar, false, false), zzzVar);
    }

    public final void zzam(zztf zztfVar, int i7, long j, long j9) {
        Trace.beginSection("releaseOutputBuffer");
        zztfVar.zzn(i7, j9);
        Trace.endSection();
        ((zztp) this).zza.zze++;
        this.zzA = 0;
        if (this.zzo == null) {
            zzcd zzcdVar = this.zzH;
            if (!zzcdVar.equals(zzcd.zza) && !zzcdVar.equals(this.zzI)) {
                this.zzI = zzcdVar;
                this.zzg.zzt(zzcdVar);
            }
            if (!this.zzi.zzn() || this.zzs == null) {
                return;
            }
            zzbk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    @TargetApi(29)
    public final void zzan(zzhs zzhsVar) throws zzin {
        if (this.zzn) {
            ByteBuffer byteBuffer = zzhsVar.zzf;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b8 = byteBuffer.get();
                short s3 = byteBuffer.getShort();
                short s5 = byteBuffer.getShort();
                byte b10 = byteBuffer.get();
                byte b11 = byteBuffer.get();
                byteBuffer.position(0);
                if (b8 == -75 && s3 == 60 && s5 == 1 && b10 == 4) {
                    if (b11 == 0 || b11 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zztf zztfVarZzaF = zzaF();
                        zztfVarZzaF.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        zztfVarZzaF.zzq(bundle);
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzao(Exception exc) {
        zzea.zzd("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzap(String str, zztc zztcVar, long j, long j9) {
        this.zzg.zzk(str, j, j9);
        this.zzm = zzbe(str);
        zzti zztiVarZzaH = zzaH();
        zztiVarZzaH.getClass();
        boolean z3 = false;
        if (Build.VERSION.SDK_INT >= 29 && MimeTypes.VIDEO_VP9.equals(zztiVarZzaH.zzb)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzi = zztiVarZzaH.zzi();
            int length = codecProfileLevelArrZzi.length;
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    break;
                }
                if (codecProfileLevelArrZzi[i7].profile == 16384) {
                    z3 = true;
                    break;
                }
                i7++;
            }
        }
        this.zzn = z3;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzaq(String str) {
        this.zzg.zzl(str);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzar(zzz zzzVar, @Nullable MediaFormat mediaFormat) {
        zztf zztfVarZzaF = zzaF();
        if (zztfVarZzaF != null) {
            zztfVarZzaF.zzr(this.zzw);
        }
        mediaFormat.getClass();
        boolean z3 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z3 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z3 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f5 = zzzVar.zzB;
        int i7 = zzzVar.zzA;
        if (i7 == 90 || i7 == 270) {
            f5 = 1.0f / f5;
            int i9 = integer2;
            integer2 = integer;
            integer = i9;
        }
        this.zzH = new zzcd(integer, integer2, f5);
        zzaco zzacoVar = this.zzo;
        if (zzacoVar == null || !this.zzO) {
            this.zzi.zzj(zzzVar.zzz);
        } else {
            zzx zzxVarZzb = zzzVar.zzb();
            zzxVarZzb.zzam(integer);
            zzxVarZzb.zzQ(integer2);
            zzxVarZzb.zzad(f5);
            zzz zzzVarZzan = zzxVarZzb.zzan();
            int i10 = this.zzq;
            List listZzn = this.zzr;
            if (listZzn == null) {
                listZzn = zzfyq.zzn();
            }
            zzacoVar.zzl(1, zzzVarZzan, zzaB(), i10, listZzn);
            this.zzq = 2;
        }
        this.zzO = false;
    }

    public final void zzas(zztf zztfVar, int i7, long j) {
        Trace.beginSection("skipVideoBuffer");
        zztfVar.zzo(i7, false);
        Trace.endSection();
        ((zztp) this).zza.zzf++;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzat() {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            zzacoVar.zzw();
            long jZzaB = this.zzM;
            if (jZzaB == -9223372036854775807L) {
                jZzaB = zzaB();
                this.zzM = jZzaB;
            }
            this.zzo.zzp(-jZzaB);
        } else {
            this.zzi.zzf(2);
        }
        this.zzO = true;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzau() {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            zzacoVar.zzw();
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzav(long j, long j9, @Nullable zztf zztfVar, @Nullable ByteBuffer byteBuffer, int i7, int i9, int i10, long j10, boolean z3, boolean z7, zzz zzzVar) throws zzin {
        zztfVar.getClass();
        long jZzaA = j10 - zzaA();
        int i11 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.zzk;
            Long l9 = (Long) priorityQueue.peek();
            if (l9 == null || l9.longValue() >= j10) {
                break;
            }
            priorityQueue.poll();
            i11++;
        }
        zzba(i11, 0);
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            if (!z3 || z7) {
                return zzacoVar.zzz(j10, new zzaaw(this, zztfVar, i7, jZzaA));
            }
            zzas(zztfVar, i7, jZzaA);
            return true;
        }
        zzabs zzabsVar = this.zzi;
        long jZzaB = zzaB();
        zzabq zzabqVar = this.zzj;
        int iZza = zzabsVar.zza(j10, j, j9, jZzaB, z3, z7, zzabqVar);
        if (iZza == 0) {
            long jZzc = zzcX().zzc();
            zzbj(jZzaA, jZzc, zzzVar);
            zzam(zztfVar, i7, jZzaA, jZzc);
            zzbb(zzabqVar.zzc());
            return true;
        }
        if (iZza == 1) {
            long jZzd = zzabqVar.zzd();
            long jZzc2 = zzabqVar.zzc();
            if (jZzd == this.zzG) {
                zzas(zztfVar, i7, jZzaA);
            } else {
                zzbj(jZzaA, jZzd, zzzVar);
                zzam(zztfVar, i7, jZzaA, jZzd);
            }
            zzbb(jZzc2);
            this.zzG = jZzd;
            return true;
        }
        if (iZza != 2) {
            if (iZza != 3) {
                return false;
            }
            zzas(zztfVar, i7, jZzaA);
            zzbb(zzabqVar.zzc());
            return true;
        }
        Trace.beginSection("dropVideoBuffer");
        zztfVar.zzo(i7, false);
        Trace.endSection();
        zzba(0, 1);
        zzbb(zzabqVar.zzc());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final int zzay(zzhs zzhsVar) {
        return (Build.VERSION.SDK_INT < 34 || this.zzC == null || !zzbo(zzhsVar)) ? 0 : 32;
    }

    public final void zzba(int i7, int i9) {
        zzid zzidVar = ((zztp) this).zza;
        zzidVar.zzh += i7;
        int i10 = i7 + i9;
        zzidVar.zzg += i10;
        this.zzz += i10;
        int i11 = this.zzA + i10;
        this.zzA = i11;
        zzidVar.zzi = Math.max(i11, zzidVar.zzi);
    }

    public final void zzbb(long j) {
        zzid zzidVar = ((zztp) this).zza;
        zzidVar.zzk += j;
        zzidVar.zzl++;
        this.zzE += j;
        this.zzF++;
    }

    @Override // com.google.android.gms.internal.ads.zzabr
    public final boolean zzbc(long j, long j9, long j10, boolean z3, boolean z7) throws zzin {
        int iZzd;
        if (this.zzo != null && this.zzf) {
            j9 -= -this.zzM;
        }
        if (j >= -500000 || z3 || (iZzd = zzd(j9)) == 0) {
            return false;
        }
        if (z7) {
            zzid zzidVar = ((zztp) this).zza;
            int i7 = zzidVar.zzd + iZzd;
            zzidVar.zzd = i7;
            zzidVar.zzf += this.zzB;
            zzidVar.zzd = this.zzk.size() + i7;
        } else {
            ((zztp) this).zza.zzj++;
            zzba(this.zzk.size() + iZzd, this.zzB);
        }
        zzaP();
        zzaco zzacoVar = this.zzo;
        if (zzacoVar != null) {
            zzacoVar.zzj(false);
        }
        return true;
    }

    public final boolean zzbd(zzti zztiVar) {
        if (zzbe(zztiVar.zza)) {
            return false;
        }
        return !zztiVar.zzf || zzabd.zzb(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzic, com.google.android.gms.internal.ads.zzma
    public final void zzu() {
        zzaco zzacoVar = this.zzo;
        if (zzacoVar == null) {
            this.zzi.zzb();
            return;
        }
        int i7 = this.zzq;
        if (i7 == 0 || i7 == 1) {
            this.zzq = 0;
        } else {
            zzacoVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic, com.google.android.gms.internal.ads.zzlv
    public final void zzv(int i7, @Nullable Object obj) throws zzin {
        if (i7 == 1) {
            zzbm(obj);
            return;
        }
        if (i7 == 7) {
            obj.getClass();
            zzabp zzabpVar = (zzabp) obj;
            this.zzL = zzabpVar;
            zzaco zzacoVar = this.zzo;
            if (zzacoVar != null) {
                zzacoVar.zzv(zzabpVar);
                return;
            }
            return;
        }
        if (i7 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.zzK != iIntValue) {
                this.zzK = iIntValue;
                return;
            }
            return;
        }
        if (i7 == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.zzw = iIntValue2;
            zztf zztfVarZzaF = zzaF();
            if (zztfVarZzaF != null) {
                zztfVarZzaF.zzr(iIntValue2);
                return;
            }
            return;
        }
        if (i7 == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.zzx = iIntValue3;
            zzaco zzacoVar2 = this.zzo;
            if (zzacoVar2 != null) {
                zzacoVar2.zzq(iIntValue3);
                return;
            } else {
                this.zzi.zzh(iIntValue3);
                return;
            }
        }
        if (i7 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbz.zza)) {
                zzaco zzacoVar3 = this.zzo;
                if (zzacoVar3 == null || !zzacoVar3.zzC()) {
                    return;
                }
                zzacoVar3.zzm();
                return;
            }
            this.zzr = list;
            zzaco zzacoVar4 = this.zzo;
            if (zzacoVar4 != null) {
                zzacoVar4.zzu(list);
                return;
            }
            return;
        }
        if (i7 == 14) {
            obj.getClass();
            zzeo zzeoVar = (zzeo) obj;
            if (zzeoVar.zzb() == 0 || zzeoVar.zza() == 0) {
                return;
            }
            this.zzu = zzeoVar;
            zzaco zzacoVar5 = this.zzo;
            if (zzacoVar5 != null) {
                Surface surface = this.zzs;
                zzdd.zzb(surface);
                zzacoVar5.zzs(surface, zzeoVar);
                return;
            }
            return;
        }
        switch (i7) {
            case 16:
                obj.getClass();
                this.zzJ = ((Integer) obj).intValue();
                zztf zztfVarZzaF2 = zzaF();
                if (zztfVarZzaF2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.zzJ));
                    zztfVarZzaF2.zzq(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.zzs;
                zzbm(null);
                obj.getClass();
                ((zzaba) obj).zzv(1, surface2);
                break;
            case 18:
                boolean z3 = this.zzC != null;
                zzmh zzmhVar = (zzmh) obj;
                this.zzC = zzmhVar;
                if (z3 != (zzmhVar != null)) {
                    zzaZ();
                }
                break;
            default:
                super.zzv(i7, obj);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzy() {
        this.zzI = null;
        this.zzN = -9223372036854775807L;
        this.zzv = false;
        this.zzD = true;
        try {
            super.zzy();
        } finally {
            zzaci zzaciVar = this.zzg;
            zzaciVar.zzm(((zztp) this).zza);
            zzaciVar.zzt(zzcd.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzz(boolean z3, boolean z7) throws zzin {
        super.zzz(z3, z7);
        zzo();
        this.zzg.zzo(((zztp) this).zza);
        if (!this.zzp) {
            if (this.zzr != null && this.zzo == null) {
                zzabh zzabhVar = new zzabh(this.zze, this.zzi);
                zzabhVar.zze(true);
                zzabhVar.zzd(zzcX());
                zzabo zzaboVarZzf = zzabhVar.zzf();
                zzaboVarZzf.zzt(1);
                this.zzo = zzaboVarZzf.zze(0);
            }
            this.zzp = true;
        }
        int i7 = !z7 ? 1 : 0;
        zzaco zzacoVar = this.zzo;
        if (zzacoVar == null) {
            zzabs zzabsVar = this.zzi;
            zzabsVar.zzi(zzcX());
            zzabsVar.zzf(i7);
            return;
        }
        zzacoVar.zzr(new zzaav(this), zzgef.zzc());
        zzabp zzabpVar = this.zzL;
        if (zzabpVar != null) {
            this.zzo.zzv(zzabpVar);
        }
        if (this.zzs != null && !this.zzu.equals(zzeo.zza)) {
            this.zzo.zzs(this.zzs, this.zzu);
        }
        this.zzo.zzq(this.zzx);
        this.zzo.zzt(zzax());
        List list = this.zzr;
        if (list != null) {
            this.zzo.zzu(list);
        }
        this.zzq = i7;
        zzaI();
    }
}
