package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzru extends zztp implements zzlb {
    private final Context zzb;
    private final zzqg zzc;
    private final zzqo zzd;

    @Nullable
    private final zztb zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    @Nullable
    private zzz zzi;

    @Nullable
    private zzz zzj;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;
    private boolean zzp;
    private long zzq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzru(Context context, zztd zztdVar, zztr zztrVar, boolean z3, @Nullable Handler handler, @Nullable zzqh zzqhVar, zzqo zzqoVar) {
        super(1, zztdVar, zztrVar, false, 44100.0f);
        zzrt zzrtVar = null;
        zztb zztbVar = Build.VERSION.SDK_INT >= 35 ? new zztb(zzta.zza) : null;
        this.zzb = context.getApplicationContext();
        this.zzd = zzqoVar;
        this.zze = zztbVar;
        this.zzo = -1000;
        this.zzc = new zzqg(handler, zzqhVar);
        this.zzq = -9223372036854775807L;
        zzqoVar.zzr(new zzrs(this, zzrtVar));
    }

    private final int zzba(zzti zztiVar, zzz zzzVar) {
        "OMX.google.raw.decoder".equals(zztiVar.zza);
        return zzzVar.zzp;
    }

    private static List zzbb(zztr zztrVar, zzz zzzVar, boolean z3, zzqo zzqoVar) throws zztw {
        zzti zztiVarZza;
        return zzzVar.zzo == null ? zzfyq.zzn() : (!zzqoVar.zzB(zzzVar) || (zztiVarZza = zzuc.zza()) == null) ? zzuc.zze(zztrVar, zzzVar, false, false) : zzfyq.zzo(zztiVarZza);
    }

    private final void zzbc() {
        long jZzc = this.zzd.zzc(zzX());
        if (jZzc != Long.MIN_VALUE) {
            if (!this.zzl) {
                jZzc = Math.max(this.zzk, jZzc);
            }
            this.zzk = jZzc;
            this.zzl = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzA(long j, boolean z3) throws zzin {
        super.zzA(j, z3);
        this.zzd.zzg();
        this.zzk = j;
        this.zzq = -9223372036854775807L;
        this.zzn = false;
        this.zzl = true;
    }

    @Override // com.google.android.gms.internal.ads.zzic
    public final void zzB() {
        zztb zztbVar;
        this.zzd.zzl();
        if (Build.VERSION.SDK_INT < 35 || (zztbVar = this.zze) == null) {
            return;
        }
        zztbVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzD() {
        this.zzn = false;
        this.zzq = -9223372036854775807L;
        try {
            super.zzD();
            if (this.zzm) {
                this.zzm = false;
                this.zzd.zzm();
            }
        } catch (Throwable th) {
            if (this.zzm) {
                this.zzm = false;
                this.zzd.zzm();
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzic
    public final void zzE() {
        this.zzd.zzj();
        this.zzp = true;
    }

    @Override // com.google.android.gms.internal.ads.zzic
    public final void zzF() {
        zzbc();
        this.zzp = false;
        this.zzd.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzma, com.google.android.gms.internal.ads.zzmd
    public final String zzV() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzma
    public final boolean zzX() {
        return super.zzX() && this.zzd.zzA();
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzma
    public final boolean zzY() {
        return this.zzd.zzz() || super.zzY();
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final long zza() {
        if (zzcU() == 2) {
            zzbc();
        }
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final float zzaa(float f5, zzz zzzVar, zzz[] zzzVarArr) {
        int iMax = -1;
        for (zzz zzzVar2 : zzzVarArr) {
            int i7 = zzzVar2.zzH;
            if (i7 != -1) {
                iMax = Math.max(iMax, i7);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f5;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final int zzab(zztr zztrVar, zzz zzzVar) throws zztw {
        int i7;
        boolean z3;
        String str = zzzVar.zzo;
        if (!zzay.zzh(str)) {
            return 128;
        }
        int i9 = zzzVar.zzN;
        boolean zZzaY = zztp.zzaY(zzzVar);
        int i10 = 1;
        if (!zZzaY || (i9 != 0 && zzuc.zza() == null)) {
            i7 = 0;
        } else {
            zzqo zzqoVar = this.zzd;
            zzps zzpsVarZze = zzqoVar.zze(zzzVar);
            if (zzpsVarZze.zzb) {
                i7 = true != zzpsVarZze.zzc ? 512 : 1536;
                if (zzpsVarZze.zzd) {
                    i7 |= 2048;
                }
            } else {
                i7 = 0;
            }
            if (zzqoVar.zzB(zzzVar)) {
                return i7 | 172;
            }
        }
        if (!MimeTypes.AUDIO_RAW.equals(str) || this.zzd.zzB(zzzVar)) {
            zzqo zzqoVar2 = this.zzd;
            if (zzqoVar2.zzB(zzex.zzA(2, zzzVar.zzG, zzzVar.zzH))) {
                List listZzbb = zzbb(zztrVar, zzzVar, false, zzqoVar2);
                if (!listZzbb.isEmpty()) {
                    if (zZzaY) {
                        zzti zztiVar = (zzti) listZzbb.get(0);
                        boolean zZzf = zztiVar.zzf(zzzVar);
                        if (zZzf) {
                            z3 = true;
                        } else {
                            for (int i11 = 1; i11 < listZzbb.size(); i11++) {
                                zzti zztiVar2 = (zzti) listZzbb.get(i11);
                                if (zztiVar2.zzf(zzzVar)) {
                                    z3 = false;
                                    zZzf = true;
                                    zztiVar = zztiVar2;
                                    break;
                                }
                            }
                            z3 = true;
                        }
                        int i12 = true != zZzf ? 3 : 4;
                        int i13 = 8;
                        if (zZzf && zztiVar.zzg(zzzVar)) {
                            i13 = 16;
                        }
                        return i12 | i13 | 32 | (true != zztiVar.zzg ? 0 : 64) | (true != z3 ? 0 : 128) | i7;
                    }
                    i10 = 2;
                }
            }
        }
        return i10 | 128;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final long zzac(long j, long j9, boolean z3) {
        if (this.zzq != -9223372036854775807L) {
            if (this.zzd.zzb() != -9223372036854775807L) {
                long jMin = (long) ((Math.min(r4, this.zzq - j) / (zzc() != null ? zzc().zzb : 1.0f)) / 2.0f);
                if (this.zzp) {
                    jMin -= zzex.zzs(zzcX().zzb()) - j9;
                }
                return Math.max(10000L, jMin);
            }
        }
        return 10000L;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final zzie zzad(zzti zztiVar, zzz zzzVar, zzz zzzVar2) {
        int i7;
        int i9;
        zzie zzieVarZzc = zztiVar.zzc(zzzVar, zzzVar2);
        int i10 = zzieVarZzc.zze;
        if (zzaS(zzzVar2)) {
            i10 |= 32768;
        }
        if (zzba(zztiVar, zzzVar2) > this.zzf) {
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
        zzz zzzVar = zzkvVar.zza;
        zzzVar.getClass();
        this.zzi = zzzVar;
        zzie zzieVarZzae = super.zzae(zzkvVar);
        this.zzc.zzw(zzzVar, zzieVarZzae);
        return zzieVarZzae;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final zztc zzaj(zzti zztiVar, zzz zzzVar, @Nullable MediaCrypto mediaCrypto, float f5) {
        zzz[] zzzVarArrZzU = zzU();
        int length = zzzVarArrZzU.length;
        int iZzba = zzba(zztiVar, zzzVar);
        if (length != 1) {
            for (zzz zzzVar2 : zzzVarArrZzU) {
                if (zztiVar.zzc(zzzVar, zzzVar2).zzd != 0) {
                    iZzba = Math.max(iZzba, zzba(zztiVar, zzzVar2));
                }
            }
        }
        this.zzf = iZzba;
        String str = zztiVar.zza;
        int i7 = Build.VERSION.SDK_INT;
        this.zzg = false;
        this.zzh = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = zztiVar.zzc;
        int i9 = this.zzf;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i10 = zzzVar.zzG;
        mediaFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, i10);
        int i11 = zzzVar.zzH;
        mediaFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE, i11);
        zzed.zzb(mediaFormat, zzzVar.zzr);
        zzed.zza(mediaFormat, "max-input-size", i9);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f5 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f5);
        }
        String str3 = zzzVar.zzo;
        if ("audio/ac4".equals(str3)) {
            Pair pairZza = zzdk.zza(zzzVar);
            if (pairZza != null) {
                zzed.zza(mediaFormat, Scopes.PROFILE, ((Integer) pairZza.first).intValue());
                zzed.zza(mediaFormat, AppLovinEventTypes.USER_COMPLETED_LEVEL, ((Integer) pairZza.second).intValue());
            }
            if (i7 <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        if (this.zzd.zza(zzex.zzA(4, i10, i11)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i7 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i7 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzo));
        }
        this.zzj = (!MimeTypes.AUDIO_RAW.equals(zztiVar.zzb) || MimeTypes.AUDIO_RAW.equals(str3)) ? null : zzzVar;
        return zztc.zza(zztiVar, mediaFormat, zzzVar, null, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final List zzak(zztr zztrVar, zzz zzzVar, boolean z3) throws zztw {
        return zzuc.zzf(zzbb(zztrVar, zzzVar, false, this.zzd), zzzVar);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzan(zzhs zzhsVar) {
        zzz zzzVar;
        if (Build.VERSION.SDK_INT < 29 || (zzzVar = zzhsVar.zza) == null || !Objects.equals(zzzVar.zzo, MimeTypes.AUDIO_OPUS) || !zzaR()) {
            return;
        }
        ByteBuffer byteBuffer = zzhsVar.zzf;
        byteBuffer.getClass();
        zzz zzzVar2 = zzhsVar.zza;
        zzzVar2.getClass();
        int i7 = zzzVar2.zzJ;
        if (byteBuffer.remaining() == 8) {
            this.zzd.zzs(i7, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzao(Exception exc) {
        zzea.zzd("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zzn(exc);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzap(String str, zztc zztcVar, long j, long j9) {
        this.zzc.zzs(str, j, j9);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzaq(String str) {
        this.zzc.zzt(str);
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzar(zzz zzzVar, @Nullable MediaFormat mediaFormat) throws zzin {
        int i7;
        zzz zzzVar2 = this.zzj;
        int[] iArr = null;
        boolean z3 = true;
        if (zzzVar2 != null) {
            zzzVar = zzzVar2;
        } else if (zzaF() != null) {
            mediaFormat.getClass();
            int integer = MimeTypes.AUDIO_RAW.equals(zzzVar.zzo) ? zzzVar.zzI : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? zzex.zzn(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            zzx zzxVar = new zzx();
            zzxVar.zzah(MimeTypes.AUDIO_RAW);
            zzxVar.zzab(integer);
            zzxVar.zzM(zzzVar.zzJ);
            zzxVar.zzN(zzzVar.zzK);
            zzxVar.zzaa(zzzVar.zzl);
            zzxVar.zzS(zzzVar.zza);
            zzxVar.zzU(zzzVar.zzb);
            zzxVar.zzV(zzzVar.zzc);
            zzxVar.zzW(zzzVar.zzd);
            zzxVar.zzaj(zzzVar.zze);
            zzxVar.zzaf(zzzVar.zzf);
            zzxVar.zzD(mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT));
            zzxVar.zzai(mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE));
            zzz zzzVarZzan = zzxVar.zzan();
            if (this.zzg && zzzVarZzan.zzG == 6 && (i7 = zzzVar.zzG) < 6) {
                iArr = new int[i7];
                for (int i9 = 0; i9 < i7; i9++) {
                    iArr[i9] = i9;
                }
            } else if (this.zzh) {
                int i10 = zzzVarZzan.zzG;
                if (i10 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i10 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i10 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i10 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i10 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            zzzVar = zzzVarZzan;
        }
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                if (zzaR()) {
                    zzo();
                }
                if (i11 < 29) {
                    z3 = false;
                }
                zzdd.zzf(z3);
            }
            this.zzd.zzf(zzzVar, 0, iArr);
        } catch (zzqj e2) {
            throw zzk(e2, e2.zza, false, 5001);
        }
    }

    public final void zzas() {
        this.zzl = true;
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzat() {
        this.zzd.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final void zzau() throws zzin {
        try {
            this.zzd.zzk();
            if (zzaz() != -9223372036854775807L) {
                this.zzq = zzaz();
            }
        } catch (zzqn e2) {
            throw zzk(e2, e2.zzc, e2.zzb, true != zzaR() ? 5002 : 5003);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzav(long j, long j9, @Nullable zztf zztfVar, @Nullable ByteBuffer byteBuffer, int i7, int i9, int i10, long j10, boolean z3, boolean z7, zzz zzzVar) throws zzin {
        byteBuffer.getClass();
        this.zzq = -9223372036854775807L;
        if (this.zzj != null && (i9 & 2) != 0) {
            zztfVar.getClass();
            zztfVar.zzo(i7, false);
            return true;
        }
        if (z3) {
            if (zztfVar != null) {
                zztfVar.zzo(i7, false);
            }
            ((zztp) this).zza.zzf += i10;
            this.zzd.zzh();
            return true;
        }
        try {
            if (!this.zzd.zzy(byteBuffer, j10, i10)) {
                this.zzq = j10;
                return false;
            }
            if (zztfVar != null) {
                zztfVar.zzo(i7, false);
            }
            ((zztp) this).zza.zze += i10;
            return true;
        } catch (zzqk e2) {
            zzz zzzVar2 = this.zzi;
            if (zzaR()) {
                zzo();
            }
            throw zzk(e2, zzzVar2, e2.zzb, 5001);
        } catch (zzqn e10) {
            if (zzaR()) {
                zzo();
            }
            throw zzk(e10, zzzVar, e10.zzb, 5002);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp
    public final boolean zzaw(zzz zzzVar) {
        zzo();
        return this.zzd.zzB(zzzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final zzbb zzc() {
        return this.zzd.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final void zzg(zzbb zzbbVar) {
        this.zzd.zzt(zzbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzlb
    public final boolean zzj() {
        boolean z3 = this.zzn;
        this.zzn = false;
        return z3;
    }

    @Override // com.google.android.gms.internal.ads.zzic, com.google.android.gms.internal.ads.zzma
    @Nullable
    public final zzlb zzm() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic, com.google.android.gms.internal.ads.zzlv
    public final void zzv(int i7, @Nullable Object obj) throws zzin {
        zztb zztbVar;
        if (i7 == 2) {
            zzqo zzqoVar = this.zzd;
            obj.getClass();
            zzqoVar.zzx(((Float) obj).floatValue());
            return;
        }
        if (i7 == 3) {
            zze zzeVar = (zze) obj;
            zzqo zzqoVar2 = this.zzd;
            zzeVar.getClass();
            zzqoVar2.zzn(zzeVar);
            return;
        }
        if (i7 == 6) {
            zzf zzfVar = (zzf) obj;
            zzqo zzqoVar3 = this.zzd;
            zzfVar.getClass();
            zzqoVar3.zzp(zzfVar);
            return;
        }
        if (i7 == 12) {
            this.zzd.zzv((AudioDeviceInfo) obj);
            return;
        }
        if (i7 == 16) {
            obj.getClass();
            this.zzo = ((Integer) obj).intValue();
            zztf zztfVarZzaF = zzaF();
            if (zztfVarZzaF == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.zzo));
            zztfVarZzaF.zzq(bundle);
            return;
        }
        if (i7 == 9) {
            zzqo zzqoVar4 = this.zzd;
            obj.getClass();
            zzqoVar4.zzw(((Boolean) obj).booleanValue());
        } else {
            if (i7 != 10) {
                super.zzv(i7, obj);
                return;
            }
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            this.zzd.zzo(iIntValue);
            if (Build.VERSION.SDK_INT < 35 || (zztbVar = this.zze) == null) {
                return;
            }
            zztbVar.zzd(iIntValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzy() {
        this.zzm = true;
        this.zzi = null;
        this.zzq = -9223372036854775807L;
        try {
            this.zzd.zzg();
            super.zzy();
        } catch (Throwable th) {
            super.zzy();
            throw th;
        } finally {
            this.zzc.zzu(((zztp) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztp, com.google.android.gms.internal.ads.zzic
    public final void zzz(boolean z3, boolean z7) throws zzin {
        super.zzz(z3, z7);
        this.zzc.zzv(((zztp) this).zza);
        zzo();
        zzqo zzqoVar = this.zzd;
        zzqoVar.zzu(zzp());
        zzqoVar.zzq(zzcX());
    }
}
