package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbyp {
    static zzbyp zzi;

    public static synchronized zzbyp zzb(Context context) {
        try {
            zzbyp zzbypVar = zzi;
            if (zzbypVar != null) {
                return zzbypVar;
            }
            Context applicationContext = context.getApplicationContext();
            zzbde.zza(applicationContext);
            com.google.android.gms.ads.internal.util.zzg zzgVarZzi = com.google.android.gms.ads.internal.zzv.zzp().zzi();
            zzgVarZzi.zzp(applicationContext);
            zzbyh zzbyhVar = new zzbyh(null);
            zzbyhVar.zzb(applicationContext);
            zzbyhVar.zzc(com.google.android.gms.ads.internal.zzv.zzD());
            zzbyhVar.zza(zzgVarZzi);
            zzbyhVar.zzd(com.google.android.gms.ads.internal.zzv.zzo());
            zzbyp zzbypVarZze = zzbyhVar.zze();
            zzi = zzbypVarZze;
            ((zzbyb) ((zzbyi) zzbypVarZze).zzc.zzb()).zza();
            zzbyt zzbytVar = (zzbyt) ((zzbyi) zzi).zzh.zzb();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaJ)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzr();
                Map mapZzw = com.google.android.gms.ads.internal.util.zzs.zzw((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaK));
                Iterator it = mapZzw.keySet().iterator();
                while (it.hasNext()) {
                    zzbytVar.zzc((String) it.next());
                }
                zzbytVar.zzd(new zzbyr(zzbytVar, mapZzw));
            }
            return zzi;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract zzbyf zza();
}
