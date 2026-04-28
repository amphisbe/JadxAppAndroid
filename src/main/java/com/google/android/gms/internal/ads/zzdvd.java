package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdvd {
    private final zzdun zza;
    private final zzdpw zzb;
    private final Object zzc = new Object();
    private final List zzd = new ArrayList();
    private boolean zze;

    public zzdvd(zzdun zzdunVar, zzdpw zzdpwVar) {
        this.zza = zzdunVar;
        this.zzb = zzdpwVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(List list) {
        zzdpv zzdpvVarZza;
        zzdpv zzdpvVarZza2;
        zzbse zzbseVar;
        synchronized (this.zzc) {
            try {
                if (this.zze) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbmd zzbmdVar = (zzbmd) it.next();
                    String string = (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjL)).booleanValue() || (zzdpvVarZza2 = this.zzb.zza(zzbmdVar.zza)) == null || (zzbseVar = zzdpvVarZza2.zzc) == null) ? "" : zzbseVar.toString();
                    String str = string;
                    boolean z3 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzjM)).booleanValue() && (zzdpvVarZza = this.zzb.zza(zzbmdVar.zza)) != null && zzdpvVarZza.zzd;
                    List list2 = this.zzd;
                    String str2 = zzbmdVar.zza;
                    list2.add(new zzdvc(str2, str, this.zzb.zzb(str2), zzbmdVar.zzb ? 1 : 0, zzbmdVar.zzd, zzbmdVar.zzc, z3));
                }
                this.zze = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[Catch: all -> 0x001c, LOOP:0: B:15:0x0029->B:17:0x002f, LOOP_END, TryCatch #0 {all -> 0x001c, blocks: (B:4:0x0008, B:6:0x000c, B:8:0x0014, B:11:0x001e, B:12:0x0021, B:14:0x0023, B:15:0x0029, B:17:0x002f, B:18:0x003d), top: B:22:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.json.JSONArray zza() throws org.json.JSONException {
        /*
            r4 = this;
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.lang.Object r1 = r4.zzc
            monitor-enter(r1)
            boolean r2 = r4.zze     // Catch: java.lang.Throwable -> L1c
            if (r2 != 0) goto L23
            com.google.android.gms.internal.ads.zzdun r2 = r4.zza     // Catch: java.lang.Throwable -> L1c
            boolean r3 = r2.zzt()     // Catch: java.lang.Throwable -> L1c
            if (r3 == 0) goto L1e
            java.util.List r2 = r2.zzg()     // Catch: java.lang.Throwable -> L1c
            r4.zzd(r2)     // Catch: java.lang.Throwable -> L1c
            goto L23
        L1c:
            r0 = move-exception
            goto L3f
        L1e:
            r4.zzc()     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            goto L3e
        L23:
            java.util.List r2 = r4.zzd     // Catch: java.lang.Throwable -> L1c
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L1c
        L29:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L1c
            if (r3 == 0) goto L3d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L1c
            com.google.android.gms.internal.ads.zzdvc r3 = (com.google.android.gms.internal.ads.zzdvc) r3     // Catch: java.lang.Throwable -> L1c
            org.json.JSONObject r3 = r3.zza()     // Catch: java.lang.Throwable -> L1c
            r0.put(r3)     // Catch: java.lang.Throwable -> L1c
            goto L29
        L3d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
        L3e:
            return r0
        L3f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdvd.zza():org.json.JSONArray");
    }

    public final void zzc() {
        this.zza.zzs(new zzdvb(this));
    }
}
