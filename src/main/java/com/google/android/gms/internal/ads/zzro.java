package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.impl.N;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzro implements zzqo {
    private static final Object zza = new Object();

    @Nullable
    private static ScheduledExecutorService zzb;
    private static int zzc;
    private zzrf zzA;
    private zzbb zzB;
    private boolean zzC;
    private long zzD;
    private long zzE;
    private long zzF;
    private long zzG;
    private int zzH;
    private boolean zzI;
    private boolean zzJ;
    private long zzK;
    private float zzL;

    @Nullable
    private ByteBuffer zzM;
    private int zzN;

    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private int zzT;
    private zzf zzU;

    @Nullable
    private zzpp zzV;
    private long zzW;
    private boolean zzX;
    private boolean zzY;

    @Nullable
    private Looper zzZ;
    private long zzaa;
    private long zzab;
    private Handler zzac;

    @Nullable
    private Context zzad;
    private boolean zzae;
    private final zzre zzaf;
    private final zzqu zzag;

    @Nullable
    private final Context zzd;
    private final zzqt zze;
    private final zzry zzf;
    private final zzcr zzg;
    private final zzrx zzh;
    private final zzfyq zzi;
    private final zzqs zzj;
    private final ArrayDeque zzk;
    private zzrm zzl;
    private final zzri zzm;
    private final zzri zzn;
    private final int zzo;

    @Nullable
    private zzph zzp;

    @Nullable
    private zzql zzq;

    @Nullable
    private zzrd zzr;
    private zzrd zzs;
    private zzck zzt;

    @Nullable
    private AudioTrack zzu;
    private zzpj zzv;
    private zzpo zzw;

    @Nullable
    private zzrh zzx;
    private zze zzy;

    @Nullable
    private zzrf zzz;

    public /* synthetic */ zzro(zzrc zzrcVar, zzrn zzrnVar) {
        int deviceId;
        zzrn zzrnVar2 = null;
        Context applicationContext = zzrcVar.zza == null ? null : zzrcVar.zza.getApplicationContext();
        this.zzd = applicationContext;
        this.zzy = zze.zza;
        this.zzv = applicationContext != null ? null : zzrcVar.zzb;
        this.zzaf = zzrcVar.zzf;
        zzqu zzquVar = zzrcVar.zzg;
        zzquVar.getClass();
        this.zzag = zzquVar;
        this.zzj = new zzqs(new zzrj(this, zzrnVar2));
        zzqt zzqtVar = new zzqt();
        this.zze = zzqtVar;
        zzry zzryVar = new zzry();
        this.zzf = zzryVar;
        this.zzg = new zzcr();
        this.zzh = new zzrx();
        this.zzi = zzfyq.zzp(zzryVar, zzqtVar);
        this.zzL = 1.0f;
        this.zzT = 0;
        this.zzU = new zzf(0, 0.0f);
        zzbb zzbbVar = zzbb.zza;
        this.zzA = new zzrf(zzbbVar, 0L, 0L, null);
        this.zzB = zzbbVar;
        this.zzC = false;
        this.zzk = new ArrayDeque();
        this.zzm = new zzri();
        this.zzn = new zzri();
        int i7 = -1;
        if (Build.VERSION.SDK_INT >= 34 && zzrcVar.zza != null && (deviceId = zzrcVar.zza.getDeviceId()) != 0 && deviceId != -1) {
            i7 = deviceId;
        }
        this.zzo = i7;
        this.zzae = true;
    }

    public static /* synthetic */ void zzH(zzro zzroVar) {
        if (zzroVar.zzab >= 300000) {
            ((zzrs) zzroVar.zzq).zza.zzn = true;
            zzroVar.zzab = 0L;
        }
    }

    public static /* synthetic */ void zzJ(AudioTrack audioTrack, final zzql zzqlVar, Handler handler, final zzqi zzqiVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (zzqlVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqx
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((zzrs) zzqlVar).zza.zzc.zzr(zzqiVar);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i7 = zzc - 1;
                    zzc = i7;
                    if (i7 == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            if (zzqlVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqx
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((zzrs) zzqlVar).zza.zzc.zzr(zzqiVar);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i9 = zzc - 1;
                    zzc = i9;
                    if (i9 == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean zzM() {
        boolean z3;
        synchronized (zza) {
            z3 = zzc > 0;
        }
        return z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzN() {
        zzrd zzrdVar = this.zzs;
        return zzrdVar.zzc == 0 ? this.zzD / ((long) zzrdVar.zzb) : this.zzE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzO() {
        zzrd zzrdVar = this.zzs;
        if (zzrdVar.zzc != 0) {
            return this.zzG;
        }
        long j = this.zzF;
        long j9 = zzrdVar.zzd;
        String str = zzex.zza;
        return ((j + j9) - 1) / j9;
    }

    private final AudioTrack zzP(zzrd zzrdVar) throws zzqk {
        Context context;
        try {
            int i7 = this.zzT;
            int i9 = this.zzo;
            Context context2 = null;
            if (i9 != -1 && (context = this.zzd) != null && Build.VERSION.SDK_INT >= 34) {
                if (this.zzad == null) {
                    this.zzad = context.createDeviceContext(i9);
                }
                context2 = this.zzad;
                i7 = 0;
            }
            return zzae(zzrdVar.zza(), this.zzy, i7, zzrdVar.zza, context2);
        } catch (zzqk e2) {
            zzql zzqlVar = this.zzq;
            if (zzqlVar != null) {
                zzqlVar.zza(e2);
            }
            throw e2;
        }
    }

    private final void zzQ(long j) {
        zzbb zzbbVar;
        boolean z3;
        if (zzad()) {
            zzre zzreVar = this.zzaf;
            zzbbVar = this.zzB;
            zzreVar.zzc(zzbbVar);
        } else {
            zzbbVar = zzbb.zza;
        }
        zzbb zzbbVar2 = zzbbVar;
        this.zzB = zzbbVar2;
        if (zzad()) {
            zzre zzreVar2 = this.zzaf;
            z3 = this.zzC;
            zzreVar2.zzd(z3);
        } else {
            z3 = false;
        }
        this.zzC = z3;
        this.zzk.add(new zzrf(zzbbVar2, Math.max(0L, j), zzex.zzt(zzO(), this.zzs.zze), null));
        zzZ();
        zzql zzqlVar = this.zzq;
        if (zzqlVar != null) {
            ((zzrs) zzqlVar).zza.zzc.zzy(this.zzC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzR(long r8) throws java.lang.Exception {
        /*
            r7 = this;
            java.nio.ByteBuffer r8 = r7.zzO
            if (r8 != 0) goto L6
            goto Lb6
        L6:
            com.google.android.gms.internal.ads.zzri r8 = r7.zzn
            boolean r9 = r8.zzc()
            if (r9 != 0) goto Lb6
            java.nio.ByteBuffer r9 = r7.zzO
            int r9 = r9.remaining()
            android.media.AudioTrack r0 = r7.zzu
            java.nio.ByteBuffer r1 = r7.zzO
            r2 = 1
            int r0 = r0.write(r1, r9, r2)
            long r3 = android.os.SystemClock.elapsedRealtime()
            r7.zzW = r3
            r3 = 0
            r1 = 0
            if (r0 >= 0) goto L6d
            r9 = -6
            if (r0 == r9) goto L32
            r9 = -32
            if (r0 != r9) goto L30
            goto L32
        L30:
            r2 = r1
            goto L46
        L32:
            long r5 = r7.zzO()
            int r9 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r9 <= 0) goto L3b
            goto L46
        L3b:
            android.media.AudioTrack r9 = r7.zzu
            boolean r9 = zzac(r9)
            if (r9 == 0) goto L30
            r7.zzS()
        L46:
            com.google.android.gms.internal.ads.zzqn r9 = new com.google.android.gms.internal.ads.zzqn
            com.google.android.gms.internal.ads.zzrd r1 = r7.zzs
            com.google.android.gms.internal.ads.zzz r1 = r1.zza
            r9.<init>(r0, r1, r2)
            com.google.android.gms.internal.ads.zzql r0 = r7.zzq
            if (r0 == 0) goto L56
            r0.zza(r9)
        L56:
            boolean r0 = r9.zzb
            if (r0 == 0) goto L69
            android.content.Context r0 = r7.zzd
            if (r0 != 0) goto L5f
            goto L69
        L5f:
            com.google.android.gms.internal.ads.zzpj r8 = com.google.android.gms.internal.ads.zzpj.zza
            r7.zzv = r8
            com.google.android.gms.internal.ads.zzpo r0 = r7.zzw
            r0.zzg(r8)
            throw r9
        L69:
            r8.zzb(r9)
            return
        L6d:
            r8.zza()
            android.media.AudioTrack r8 = r7.zzu
            boolean r8 = zzac(r8)
            if (r8 == 0) goto L8c
            long r5 = r7.zzG
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 <= 0) goto L80
            r7.zzY = r1
        L80:
            boolean r8 = r7.zzS
            if (r8 == 0) goto L8c
            com.google.android.gms.internal.ads.zzql r8 = r7.zzq
            if (r8 == 0) goto L8c
            if (r0 >= r9) goto L8c
            com.google.android.gms.internal.ads.zzrs r8 = (com.google.android.gms.internal.ads.zzrs) r8
        L8c:
            com.google.android.gms.internal.ads.zzrd r8 = r7.zzs
            int r8 = r8.zzc
            if (r8 != 0) goto L98
            long r3 = r7.zzF
            long r5 = (long) r0
            long r3 = r3 + r5
            r7.zzF = r3
        L98:
            if (r0 != r9) goto Lb6
            if (r8 == 0) goto Lb3
            java.nio.ByteBuffer r8 = r7.zzO
            java.nio.ByteBuffer r9 = r7.zzM
            if (r8 != r9) goto La3
            goto La4
        La3:
            r2 = r1
        La4:
            com.google.android.gms.internal.ads.zzdd.zzf(r2)
            long r8 = r7.zzG
            int r0 = r7.zzH
            long r0 = (long) r0
            int r2 = r7.zzN
            long r2 = (long) r2
            long r0 = r0 * r2
            long r0 = r0 + r8
            r7.zzG = r0
        Lb3:
            r8 = 0
            r7.zzO = r8
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzR(long):void");
    }

    private final void zzS() {
        if (this.zzs.zzc == 1) {
            this.zzX = true;
        }
    }

    private final void zzT() {
        Context context;
        if (this.zzw == null && (context = this.zzd) != null) {
            this.zzZ = Looper.myLooper();
            zzpo zzpoVar = new zzpo(context, new zzqy(this), this.zzy, this.zzV);
            this.zzw = zzpoVar;
            this.zzv = zzpoVar.zzc();
        }
        this.zzv.getClass();
    }

    private final void zzU() {
        if (this.zzQ) {
            return;
        }
        this.zzQ = true;
        this.zzj.zzb(zzO());
        if (zzac(this.zzu)) {
            this.zzR = false;
        }
        this.zzu.stop();
    }

    private final void zzV(long j) throws Exception {
        zzR(j);
        if (this.zzO != null) {
            return;
        }
        if (!this.zzt.zzh()) {
            ByteBuffer byteBuffer = this.zzM;
            if (byteBuffer != null) {
                zzX(byteBuffer);
                zzR(j);
                return;
            }
            return;
        }
        while (!this.zzt.zzg()) {
            do {
                ByteBuffer byteBufferZzb = this.zzt.zzb();
                if (byteBufferZzb.hasRemaining()) {
                    zzX(byteBufferZzb);
                    zzR(j);
                } else {
                    ByteBuffer byteBuffer2 = this.zzM;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.zzt.zze(this.zzM);
                    }
                }
            } while (this.zzO == null);
            return;
        }
    }

    private final void zzW(zzbb zzbbVar) {
        long j = -9223372036854775807L;
        zzrf zzrfVar = new zzrf(zzbbVar, j, j, null);
        if (zzab()) {
            this.zzz = zzrfVar;
        } else {
            this.zzA = zzrfVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x004b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzX(java.nio.ByteBuffer r17) {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzX(java.nio.ByteBuffer):void");
    }

    private final void zzY() {
        if (zzab()) {
            this.zzu.setVolume(this.zzL);
        }
    }

    private final void zzZ() {
        zzck zzckVar = this.zzs.zzi;
        this.zzt = zzckVar;
        zzckVar.zzc();
    }

    private final boolean zzaa() throws Exception {
        if (!this.zzt.zzh()) {
            zzR(Long.MIN_VALUE);
            return this.zzO == null;
        }
        this.zzt.zzd();
        zzV(Long.MIN_VALUE);
        if (!this.zzt.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer = this.zzO;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    private final boolean zzab() {
        return this.zzu != null;
    }

    private static boolean zzac(AudioTrack audioTrack) {
        return Build.VERSION.SDK_INT >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final boolean zzad() {
        zzrd zzrdVar = this.zzs;
        if (zzrdVar.zzc != 0) {
            return false;
        }
        int i7 = zzrdVar.zza.zzI;
        return true;
    }

    private static final AudioTrack zzae(zzqi zzqiVar, zze zzeVar, int i7, zzz zzzVar, @Nullable Context context) throws zzqk {
        try {
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zzeVar.zza().zza).setAudioFormat(zzex.zzx(zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza)).setTransferMode(1).setBufferSizeInBytes(zzqiVar.zze).setSessionId(i7);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 29) {
                sessionId.setOffloadedPlayback(zzqiVar.zzd);
            }
            if (i9 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            int state = audioTrackBuild.getState();
            if (state == 1) {
                return audioTrackBuild;
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new zzqk(state, zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza, zzqiVar.zze, zzzVar, zzqiVar.zzd, null);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new zzqk(0, zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza, zzqiVar.zze, zzzVar, zzqiVar.zzd, e);
        } catch (UnsupportedOperationException e10) {
            e = e10;
            throw new zzqk(0, zzqiVar.zzb, zzqiVar.zzc, zzqiVar.zza, zzqiVar.zze, zzzVar, zzqiVar.zzd, e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzA() {
        if (zzab()) {
            return this.zzP && !zzz();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzB(zzz zzzVar) {
        return zza(zzzVar) != 0;
    }

    public final void zzK(zzpj zzpjVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zzZ;
        if (looper != looperMyLooper) {
            throw new IllegalStateException(AbstractC4549a.i("Current looper (", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null", ") is not the playback looper (", looper == null ? "null" : looper.getThread().getName(), ")"));
        }
        zzpj zzpjVar2 = this.zzv;
        if (zzpjVar2 == null || zzpjVar.equals(zzpjVar2)) {
            return;
        }
        this.zzv = zzpjVar;
        zzql zzqlVar = this.zzq;
        if (zzqlVar != null) {
            ((zzrs) zzqlVar).zza.zzC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final int zza(zzz zzzVar) {
        zzT();
        if (!MimeTypes.AUDIO_RAW.equals(zzzVar.zzo)) {
            return this.zzv.zzb(zzzVar, this.zzy) != null ? 2 : 0;
        }
        int i7 = zzzVar.zzI;
        if (zzex.zzK(i7)) {
            return i7 != 2 ? 1 : 2;
        }
        N.r(i7, "Invalid PCM encoding: ", "DefaultAudioSink");
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final long zzb() {
        if (!zzab()) {
            return -9223372036854775807L;
        }
        AudioTrack audioTrack = this.zzu;
        zzrd zzrdVar = this.zzs;
        if (zzrdVar.zzc == 0) {
            return zzex.zzt(audioTrack.getBufferSizeInFrames(), zzrdVar.zze);
        }
        long bufferSizeInFrames = audioTrack.getBufferSizeInFrames();
        int iZza = zzadz.zza(zzrdVar.zzg);
        zzdd.zzf(iZza != -2147483647);
        return zzex.zzu(bufferSizeInFrames, 1000000L, iZza, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final long zzc(boolean z3) {
        ArrayDeque arrayDeque;
        long j;
        if (!zzab() || this.zzJ) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.zzj.zza(), zzex.zzt(zzO(), this.zzs.zze));
        while (true) {
            arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || jMin < ((zzrf) arrayDeque.getFirst()).zzc) {
                break;
            }
            this.zzA = (zzrf) arrayDeque.remove();
        }
        zzrf zzrfVar = this.zzA;
        long j9 = jMin - zzrfVar.zzc;
        long jZzq = zzex.zzq(j9, zzrfVar.zza.zzb);
        if (arrayDeque.isEmpty()) {
            long jZza = this.zzaf.zza(j9);
            zzrf zzrfVar2 = this.zzA;
            j = zzrfVar2.zzb + jZza;
            zzrfVar2.zzd = jZza - jZzq;
        } else {
            zzrf zzrfVar3 = this.zzA;
            j = zzrfVar3.zzb + jZzq + zzrfVar3.zzd;
        }
        long jZzb = this.zzaf.zzb();
        long jZzt = zzex.zzt(jZzb, this.zzs.zze) + j;
        long j10 = this.zzaa;
        if (jZzb > j10) {
            long jZzt2 = zzex.zzt(jZzb - j10, this.zzs.zze);
            this.zzaa = jZzb;
            this.zzab += jZzt2;
            if (this.zzac == null) {
                this.zzac = new Handler(Looper.myLooper());
            }
            this.zzac.removeCallbacksAndMessages(null);
            this.zzac.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqw
                @Override // java.lang.Runnable
                public final void run() {
                    zzro.zzH(this.zza);
                }
            }, 100L);
        }
        return jZzt;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzbb zzd() {
        return this.zzB;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzps zze(zzz zzzVar) {
        return this.zzX ? zzps.zza : this.zzag.zza(zzzVar, this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzf(zzz zzzVar, int i7, @Nullable int[] iArr) throws zzqj {
        zzck zzckVar;
        int iZzk;
        int i9;
        int iIntValue;
        int i10;
        int i11;
        int iZzk2;
        zzT();
        if (MimeTypes.AUDIO_RAW.equals(zzzVar.zzo)) {
            int i12 = zzzVar.zzI;
            zzdd.zzd(zzex.zzK(i12));
            int i13 = zzzVar.zzG;
            iZzk2 = zzex.zzk(i12) * i13;
            zzfyn zzfynVar = new zzfyn();
            zzfynVar.zzh(this.zzi);
            zzfynVar.zzf(this.zzg);
            zzfynVar.zzg(this.zzaf.zze());
            zzck zzckVar2 = new zzck(zzfynVar.zzi());
            if (zzckVar2.equals(this.zzt)) {
                zzckVar2 = this.zzt;
            }
            this.zzf.zzq(zzzVar.zzJ, zzzVar.zzK);
            this.zze.zzo(iArr);
            try {
                zzcl zzclVarZza = zzckVar2.zza(new zzcl(zzzVar.zzH, i13, i12));
                int i14 = zzclVarZza.zzd;
                int i15 = zzclVarZza.zzb;
                int i16 = zzclVarZza.zzc;
                i10 = i14;
                i9 = i15;
                zzckVar = zzckVar2;
                iIntValue = zzex.zzi(i16);
                iZzk = zzex.zzk(i14) * i16;
                i11 = 0;
            } catch (zzcm e2) {
                throw new zzqj(e2, zzzVar);
            }
        } else {
            zzck zzckVar3 = new zzck(zzfyq.zzn());
            int i17 = zzzVar.zzH;
            zzps zzpsVar = zzps.zza;
            Pair pairZzb = this.zzv.zzb(zzzVar, this.zzy);
            if (pairZzb == null) {
                throw new zzqj("Unable to configure passthrough for: ".concat(String.valueOf(zzzVar)), zzzVar);
            }
            int iIntValue2 = ((Integer) pairZzb.first).intValue();
            zzckVar = zzckVar3;
            iZzk = -1;
            i9 = i17;
            iIntValue = ((Integer) pairZzb.second).intValue();
            i10 = iIntValue2;
            i11 = 2;
            iZzk2 = -1;
        }
        if (i10 == 0) {
            throw new zzqj(N.j(i11, "Invalid output encoding (mode=", ") for: ", String.valueOf(zzzVar)), zzzVar);
        }
        if (iIntValue == 0) {
            throw new zzqj(N.j(i11, "Invalid output channel config (mode=", ") for: ", String.valueOf(zzzVar)), zzzVar);
        }
        int i18 = zzzVar.zzj;
        if (MimeTypes.AUDIO_DTS_EXPRESS.equals(zzzVar.zzo) && i18 == -1) {
            i18 = 768000;
        }
        int i19 = i18;
        zzdd.zzf(AudioTrack.getMinBufferSize(i9, iIntValue, i10) != -2);
        int i20 = iZzk != -1 ? iZzk : 1;
        this.zzX = false;
        zzrd zzrdVar = new zzrd(zzzVar, iZzk2, i11, iZzk, i9, iIntValue, i10, (((Math.max(r11, zzrq.zzb(r11, i10, i11, i20, i9, i19)) + i20) - 1) / i20) * i20, zzckVar, false, false, false);
        if (zzab()) {
            this.zzr = zzrdVar;
        } else {
            this.zzs = zzrdVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzg() {
        if (zzab()) {
            this.zzD = 0L;
            this.zzE = 0L;
            this.zzF = 0L;
            this.zzG = 0L;
            this.zzY = false;
            this.zzH = 0;
            this.zzA = new zzrf(this.zzB, 0L, 0L, null);
            this.zzK = 0L;
            this.zzz = null;
            this.zzk.clear();
            this.zzM = null;
            this.zzN = 0;
            this.zzO = null;
            this.zzQ = false;
            this.zzP = false;
            this.zzR = false;
            this.zzf.zzp();
            zzZ();
            zzqs zzqsVar = this.zzj;
            if (zzqsVar.zzh()) {
                this.zzu.pause();
            }
            if (zzac(this.zzu)) {
                zzrm zzrmVar = this.zzl;
                zzrmVar.getClass();
                zzrmVar.zzb(this.zzu);
            }
            final zzqi zzqiVarZza = this.zzs.zza();
            zzrd zzrdVar = this.zzr;
            if (zzrdVar != null) {
                this.zzs = zzrdVar;
                this.zzr = null;
            }
            zzqsVar.zzc();
            zzrh zzrhVar = this.zzx;
            if (zzrhVar != null) {
                zzrhVar.zzb();
                this.zzx = null;
            }
            final AudioTrack audioTrack = this.zzu;
            final zzql zzqlVar = this.zzq;
            final Handler handler = new Handler(Looper.myLooper());
            synchronized (zza) {
                try {
                    if (zzb == null) {
                        String str = zzex.zza;
                        final String str2 = "ExoPlayer:AudioTrackReleaseThread";
                        zzb = Executors.newSingleThreadScheduledExecutor(new ThreadFactory(str2) { // from class: com.google.android.gms.internal.ads.zzew
                            public final /* synthetic */ String zza = "ExoPlayer:AudioTrackReleaseThread";

                            @Override // java.util.concurrent.ThreadFactory
                            public final Thread newThread(Runnable runnable) {
                                String str3 = zzex.zza;
                                return new Thread(runnable, this.zza);
                            }
                        });
                    }
                    zzc++;
                    zzb.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqv
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzro.zzJ(audioTrack, zzqlVar, handler, zzqiVarZza);
                        }
                    }, 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.zzu = null;
        }
        this.zzn.zza();
        this.zzm.zza();
        this.zzaa = 0L;
        this.zzab = 0L;
        Handler handler2 = this.zzac;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzh() {
        this.zzI = true;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzi() {
        this.zzS = false;
        if (zzab()) {
            if (this.zzj.zzk() || zzac(this.zzu)) {
                this.zzu.pause();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzj() {
        this.zzS = true;
        if (zzab()) {
            this.zzj.zzf();
            this.zzu.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzk() throws zzqn {
        if (!this.zzP && zzab() && zzaa()) {
            zzU();
            this.zzP = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzl() {
        zzpo zzpoVar = this.zzw;
        if (zzpoVar != null) {
            zzpoVar.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzm() {
        zzg();
        zzfyq zzfyqVar = this.zzi;
        int size = zzfyqVar.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((zzcn) zzfyqVar.get(i7)).zzf();
        }
        this.zzg.zzf();
        this.zzh.zzf();
        zzck zzckVar = this.zzt;
        if (zzckVar != null) {
            zzckVar.zzf();
        }
        this.zzS = false;
        this.zzX = false;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzn(zze zzeVar) {
        if (this.zzy.equals(zzeVar)) {
            return;
        }
        this.zzy = zzeVar;
        zzpo zzpoVar = this.zzw;
        if (zzpoVar != null) {
            zzpoVar.zzh(zzeVar);
        }
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzo(int i7) {
        if (this.zzT != i7) {
            this.zzT = i7;
            zzg();
            zzql zzqlVar = this.zzq;
            if (zzqlVar != null) {
                if (Build.VERSION.SDK_INT >= 35) {
                    zzru zzruVar = ((zzrs) zzqlVar).zza;
                    if (zzruVar.zze != null) {
                        zzruVar.zze.zzd(i7);
                    }
                }
                ((zzrs) zzqlVar).zza.zzc.zzo(i7);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzp(zzf zzfVar) {
        if (this.zzU.equals(zzfVar)) {
            return;
        }
        if (this.zzu != null) {
            int i7 = this.zzU.zza;
        }
        this.zzU = zzfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzq(zzdj zzdjVar) {
        this.zzj.zze(zzdjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzr(zzql zzqlVar) {
        this.zzq = zzqlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzs(int i7, int i9) {
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzac(audioTrack);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzt(zzbb zzbbVar) {
        float f5 = zzbbVar.zzb;
        String str = zzex.zza;
        this.zzB = new zzbb(Math.max(0.1f, Math.min(f5, 8.0f)), Math.max(0.1f, Math.min(zzbbVar.zzc, 8.0f)));
        zzW(zzbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzu(@Nullable zzph zzphVar) {
        this.zzp = zzphVar;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzv(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzV = audioDeviceInfo == null ? null : new zzpp(audioDeviceInfo);
        zzpo zzpoVar = this.zzw;
        if (zzpoVar != null) {
            zzpoVar.zzi(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.zzu;
        if (audioTrack != null) {
            zzqz.zza(audioTrack, this.zzV);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzw(boolean z3) {
        this.zzC = z3;
        zzW(this.zzB);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void zzx(float f5) {
        if (this.zzL != f5) {
            this.zzL = f5;
            zzY();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0257  */
    @Override // com.google.android.gms.internal.ads.zzqo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzy(java.nio.ByteBuffer r28, long r29, int r31) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzro.zzy(java.nio.ByteBuffer, long, int):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean zzz() {
        if (zzab()) {
            return !(Build.VERSION.SDK_INT >= 29 && this.zzu.isOffloadedPlayback() && this.zzR) && this.zzj.zzg(zzO());
        }
        return false;
    }
}
