package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzamv implements zzamz {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;

    @Nullable
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzafb zzi;
    private zzafb zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzr;
    private boolean zzs;
    private int zzu;
    private zzafb zzw;
    private long zzx;
    private final zzem zzc = new zzem(new byte[7], 7);
    private final zzen zzd = new zzen(Arrays.copyOf(zza, 10));
    private int zzp = -1;
    private int zzq = -1;
    private long zzt = -9223372036854775807L;
    private long zzv = -9223372036854775807L;

    public zzamv(boolean z3, @Nullable String str, int i7, String str2) {
        this.zzb = z3;
        this.zze = str;
        this.zzf = i7;
        this.zzg = str2;
        zzh();
    }

    public static boolean zzf(int i7) {
        return (i7 & 65526) == 65520;
    }

    private final void zzg() {
        this.zzo = false;
        zzh();
    }

    private final void zzh() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 256;
    }

    private final void zzi() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private final void zzj(zzafb zzafbVar, long j, int i7, int i9) {
        this.zzk = 4;
        this.zzl = i7;
        this.zzw = zzafbVar;
        this.zzx = j;
        this.zzu = i9;
    }

    private final boolean zzk(zzen zzenVar, byte[] bArr, int i7) {
        int iMin = Math.min(zzenVar.zza(), i7 - this.zzl);
        zzenVar.zzH(bArr, this.zzl, iMin);
        int i9 = this.zzl + iMin;
        this.zzl = i9;
        return i9 == i7;
    }

    private static final boolean zzl(byte b8, byte b10) {
        return zzf((b10 & 255) | 65280);
    }

    private static final boolean zzm(zzen zzenVar, byte[] bArr, int i7) {
        if (zzenVar.zza() < i7) {
            return false;
        }
        zzenVar.zzH(bArr, 0, i7);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0250, code lost:
    
        r20.zzn = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0254, code lost:
    
        if (r20.zzo != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0256, code lost:
    
        r20.zzk = 1;
        r20.zzl = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x025c, code lost:
    
        zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x025f, code lost:
    
        r21.zzL(r13);
        r8 = 0;
        r10 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0242, code lost:
    
        r20.zzr = (r14 & 8) >> 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x024b, code lost:
    
        if (1 == ((r14 & 1) ^ 1)) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x024d, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x024f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0242 A[EDGE_INSN: B:145:0x0242->B:96:0x0242 BREAK  A[LOOP:1: B:50:0x019e->B:171:0x019e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fb  */
    @Override // com.google.android.gms.internal.ads.zzamz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(com.google.android.gms.internal.ads.zzen r21) throws com.google.android.gms.internal.ads.zzaz {
        /*
            Method dump skipped, instruction units count: 711
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamv.zza(com.google.android.gms.internal.ads.zzen):void");
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zzb(zzady zzadyVar, zzaon zzaonVar) {
        zzaonVar.zzc();
        this.zzh = zzaonVar.zzb();
        zzafb zzafbVarZzw = zzadyVar.zzw(zzaonVar.zza(), 1);
        this.zzi = zzafbVarZzw;
        this.zzw = zzafbVarZzw;
        if (!this.zzb) {
            this.zzj = new zzadr();
            return;
        }
        zzaonVar.zzc();
        zzafb zzafbVarZzw2 = zzadyVar.zzw(zzaonVar.zza(), 5);
        this.zzj = zzafbVarZzw2;
        zzx zzxVar = new zzx();
        zzxVar.zzS(zzaonVar.zzb());
        zzxVar.zzG(this.zzg);
        zzxVar.zzah(MimeTypes.APPLICATION_ID3);
        zzafbVarZzw2.zzm(zzxVar.zzan());
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zzc(boolean z3) {
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zzd(long j, int i7) {
        this.zzv = j;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    public final void zze() {
        this.zzv = -9223372036854775807L;
        zzg();
    }
}
