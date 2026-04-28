package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbmc implements zzapw {
    private volatile zzblp zza;
    private final Context zzb;

    public zzbmc(Context context) {
        this.zzb = context;
    }

    public static /* bridge */ /* synthetic */ void zzc(zzbmc zzbmcVar) {
        if (zzbmcVar.zza == null) {
            return;
        }
        zzbmcVar.zza.disconnect();
        Binder.flushPendingCommands();
    }

    @Override // com.google.android.gms.internal.ads.zzapw
    @Nullable
    public final zzapz zza(zzaqd zzaqdVar) throws zzaqm {
        Parcelable.Creator<zzblq> creator = zzblq.CREATOR;
        Map mapZzl = zzaqdVar.zzl();
        int size = mapZzl.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i7 = 0;
        for (Map.Entry entry : mapZzl.entrySet()) {
            strArr[i7] = (String) entry.getKey();
            strArr2[i7] = (String) entry.getValue();
            i7++;
        }
        zzblq zzblqVar = new zzblq(zzaqdVar.zzk(), strArr, strArr2);
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
        try {
            zzcak zzcakVar = new zzcak();
            this.zza = new zzblp(this.zzb, com.google.android.gms.ads.internal.zzv.zzv().zzb(), new zzbma(this, zzcakVar), new zzbmb(this, zzcakVar));
            this.zza.checkAvailabilityAndConnect();
            zzbly zzblyVar = new zzbly(this, zzblqVar);
            zzgdy zzgdyVar = zzcaf.zza;
            j6.c cVarZzo = zzgdn.zzo(zzgdn.zzn(zzcakVar, zzblyVar, zzgdyVar), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzeL)).intValue(), TimeUnit.MILLISECONDS, zzcaf.zzd);
            cVarZzo.addListener(new zzblz(this), zzgdyVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) cVarZzo.get();
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime) + "ms");
            zzbls zzblsVar = (zzbls) new zzbvo(parcelFileDescriptor).zza(zzbls.CREATOR);
            if (zzblsVar == null) {
                return null;
            }
            if (zzblsVar.zza) {
                throw new zzaqm(zzblsVar.zzb);
            }
            String[] strArr3 = zzblsVar.zze;
            String[] strArr4 = zzblsVar.zzf;
            if (strArr3.length != strArr4.length) {
                return null;
            }
            HashMap map = new HashMap();
            for (int i9 = 0; i9 < strArr3.length; i9++) {
                map.put(strArr3[i9], strArr4[i9]);
            }
            return new zzapz(zzblsVar.zzc, zzblsVar.zzd, map, zzblsVar.zzg, zzblsVar.zzh);
        } catch (InterruptedException | ExecutionException unused) {
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime) + "ms");
            return null;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - jElapsedRealtime) + "ms");
            throw th;
        }
    }
}
