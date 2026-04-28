package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzwg implements zzzv, zzuw {
    final /* synthetic */ zzwl zza;
    private final long zzb;
    private final Uri zzc;
    private final zzhi zzd;
    private final zzwa zze;
    private final zzady zzf;
    private final zzdm zzg;
    private final zzaer zzh;
    private volatile boolean zzi;
    private boolean zzj;
    private long zzk;
    private zzgo zzl;

    @Nullable
    private zzafb zzm;
    private boolean zzn;

    public zzwg(zzwl zzwlVar, Uri uri, zzgj zzgjVar, zzwa zzwaVar, zzady zzadyVar, zzdm zzdmVar) {
        Objects.requireNonNull(zzwlVar);
        this.zza = zzwlVar;
        this.zzc = uri;
        this.zzd = new zzhi(zzgjVar);
        this.zze = zzwaVar;
        this.zzf = zzadyVar;
        this.zzg = zzdmVar;
        this.zzh = new zzaer();
        this.zzj = true;
        this.zzb = zzuy.zza();
        this.zzl = zzi(0L);
    }

    public static /* bridge */ /* synthetic */ void zzf(zzwg zzwgVar, long j, long j9) {
        zzwgVar.zzh.zza = j;
        zzwgVar.zzk = j9;
        zzwgVar.zzj = true;
        zzwgVar.zzn = false;
    }

    private final zzgo zzi(long j) {
        zzgm zzgmVar = new zzgm();
        zzgmVar.zzd(this.zzc);
        zzgmVar.zzc(j);
        zzgmVar.zza(6);
        zzgmVar.zzb(zzwl.zzb);
        return zzgmVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zza(zzen zzenVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(zzwl.zzr(this.zza, true), this.zzk);
        int iZza = zzenVar.zza();
        zzafb zzafbVar = this.zzm;
        zzafbVar.getClass();
        zzafbVar.zzr(zzenVar, iZza);
        zzafbVar.zzt(jMax, 1, iZza, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzzv
    public final void zzg() {
        this.zzi = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[LOOP:0: B:3:0x0004->B:136:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d9 A[EDGE_INSN: B:137:0x01d9->B:95:0x01d9 BREAK  A[LOOP:1: B:82:0x01a0->B:140:0x01a0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e2 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0147 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:6:0x000b, B:16:0x003c, B:20:0x0047, B:23:0x005a, B:24:0x0060, B:32:0x0095, B:34:0x00a0, B:36:0x00ac, B:38:0x00b6, B:40:0x00c2, B:42:0x00cc, B:44:0x00d8, B:46:0x00e2, B:48:0x00f4, B:50:0x00fe, B:51:0x0104, B:59:0x0133, B:60:0x013a, B:62:0x0147, B:64:0x014f, B:66:0x016a, B:54:0x010e, B:57:0x0124, B:28:0x006c, B:31:0x0085), top: B:117:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0185 A[Catch: all -> 0x0189, TryCatch #6 {all -> 0x0189, blocks: (B:68:0x017c, B:70:0x0185, B:73:0x018d, B:75:0x0191), top: B:127:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0191 A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #6 {all -> 0x0189, blocks: (B:68:0x017c, B:70:0x0185, B:73:0x018d, B:75:0x0191), top: B:127:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01de  */
    @Override // com.google.android.gms.internal.ads.zzzv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzh() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwg.zzh():void");
    }
}
