package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzaos implements zzaot {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS, 307, 337, 371, 408, 449, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR, 544, 598, 658, 724, 796, 876, 963, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_INTERVAL, DataLoaderHelper.DATALOADER_KEY_ENABLE_LOADER_LOG_EXTRACT_URLS, 1282, TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SELECT_USE_OBJECT, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzady zzc;
    private final zzafb zzd;
    private final zzaow zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzen zzh;
    private final int zzi;
    private final zzz zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzaos(zzady zzadyVar, zzafb zzafbVar, zzaow zzaowVar) throws zzaz {
        this.zzc = zzadyVar;
        this.zzd = zzafbVar;
        this.zze = zzaowVar;
        int iMax = Math.max(1, zzaowVar.zzc / 10);
        this.zzi = iMax;
        zzen zzenVar = new zzen(zzaowVar.zzf);
        zzenVar.zzk();
        int iZzk = zzenVar.zzk();
        this.zzf = iZzk;
        int i7 = zzaowVar.zzb;
        int i9 = zzaowVar.zzd;
        int iA = Z1.a.A(i9 - (i7 * 4), 8, zzaowVar.zze * i7, 1);
        if (iZzk != iA) {
            throw zzaz.zza("Expected frames per block: " + iA + "; got: " + iZzk, null);
        }
        String str = zzex.zza;
        int i10 = ((iMax + iZzk) - 1) / iZzk;
        this.zzg = new byte[i9 * i10];
        this.zzh = new zzen((iZzk + iZzk) * i7 * i10);
        int i11 = ((zzaowVar.zzc * zzaowVar.zzd) * 8) / iZzk;
        zzx zzxVar = new zzx();
        zzxVar.zzah(MimeTypes.AUDIO_RAW);
        zzxVar.zzC(i11);
        zzxVar.zzac(i11);
        zzxVar.zzX((iMax + iMax) * i7);
        zzxVar.zzD(zzaowVar.zzb);
        zzxVar.zzai(zzaowVar.zzc);
        zzxVar.zzab(2);
        this.zzj = zzxVar.zzan();
    }

    private final int zzd(int i7) {
        int i9 = this.zze.zzb;
        return i7 / (i9 + i9);
    }

    private final int zze(int i7) {
        return (i7 + i7) * this.zze.zzb;
    }

    private final void zzf(int i7) {
        long jZzu = this.zzl + zzex.zzu(this.zzn, 1000000L, this.zze.zzc, RoundingMode.DOWN);
        int iZze = zze(i7);
        this.zzd.zzt(jZzu, 1, iZze, this.zzm - iZze, null);
        this.zzn += (long) i7;
        this.zzm -= iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zza(int i7, long j) {
        zzaoz zzaozVar = new zzaoz(this.zze, this.zzf, i7, j);
        this.zzc.zzP(zzaozVar);
        zzafb zzafbVar = this.zzd;
        zzafbVar.zzm(this.zzj);
        zzafbVar.zzl(zzaozVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzaot
    public final void zzb(long j) {
        this.zzk = 0;
        this.zzl = j;
        this.zzm = 0;
        this.zzn = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:4:0x0022). Please report as a decompilation issue!!! */
    @Override // com.google.android.gms.internal.ads.zzaot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzc(com.google.android.gms.internal.ads.zzadw r27, long r28) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaos.zzc(com.google.android.gms.internal.ads.zzadw, long):boolean");
    }
}
