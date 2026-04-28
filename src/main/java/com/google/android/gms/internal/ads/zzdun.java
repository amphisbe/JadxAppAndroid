package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdun {
    private final Context zzf;
    private final WeakReference zzg;
    private final zzdpz zzh;
    private final Executor zzi;
    private final Executor zzj;
    private final ScheduledExecutorService zzk;
    private final zzdsu zzl;
    private final VersionInfoParcel zzm;
    private final zzddc zzo;
    private final zzfhx zzp;
    private boolean zza = false;
    private boolean zzb = false;
    private boolean zzc = false;
    private final zzcak zze = new zzcak();
    private final Map zzn = new ConcurrentHashMap();
    private boolean zzq = true;
    private final long zzd = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();

    public zzdun(Executor executor, Context context, WeakReference weakReference, Executor executor2, zzdpz zzdpzVar, ScheduledExecutorService scheduledExecutorService, zzdsu zzdsuVar, VersionInfoParcel versionInfoParcel, zzddc zzddcVar, zzfhx zzfhxVar) {
        this.zzh = zzdpzVar;
        this.zzf = context;
        this.zzg = weakReference;
        this.zzi = executor2;
        this.zzk = scheduledExecutorService;
        this.zzj = executor;
        this.zzl = zzdsuVar;
        this.zzm = versionInfoParcel;
        this.zzo = zzddcVar;
        this.zzp = zzfhxVar;
        zzv("com.google.android.gms.ads.MobileAds", false, "", 0);
    }

    public static /* synthetic */ Object zzf(zzdun zzdunVar, zzfhj zzfhjVar) {
        zzdunVar.zze.zzc(Boolean.TRUE);
        zzfhjVar.zzg(true);
        zzdunVar.zzp.zzc(zzfhjVar.zzm());
        return null;
    }

    public static /* synthetic */ void zzi(zzdun zzdunVar, Object obj, zzcak zzcakVar, String str, long j, zzfhj zzfhjVar) {
        synchronized (obj) {
            try {
                if (!zzcakVar.isDone()) {
                    zzdunVar.zzv(str, false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - j));
                    zzdunVar.zzl.zzb(str, "timeout");
                    zzdunVar.zzo.zzb(str, "timeout");
                    zzfhx zzfhxVar = zzdunVar.zzp;
                    zzfhjVar.zzc(AndroidInitializeBoldSDK.MSG_TIMEOUT);
                    zzfhjVar.zzg(false);
                    zzfhxVar.zzc(zzfhjVar.zzm());
                    zzcakVar.zzc(Boolean.FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void zzj(zzdun zzdunVar) {
        zzdunVar.zzl.zze();
        zzdunVar.zzo.zze();
        zzdunVar.zzb = true;
    }

    public static /* synthetic */ void zzl(zzdun zzdunVar) {
        synchronized (zzdunVar) {
            try {
                if (zzdunVar.zzc) {
                    return;
                }
                zzdunVar.zzv("com.google.android.gms.ads.MobileAds", false, "Timeout.", (int) (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - zzdunVar.zzd));
                zzdunVar.zzl.zzb("com.google.android.gms.ads.MobileAds", "timeout");
                zzdunVar.zzo.zzb("com.google.android.gms.ads.MobileAds", "timeout");
                zzdunVar.zze.zzd(new Exception());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void zzm(zzdun zzdunVar, String str, zzbmh zzbmhVar, zzfdu zzfduVar, List list) {
        try {
            try {
                if (Objects.equals(str, "com.google.ads.mediation.admob.AdMobAdapter")) {
                    zzbmhVar.zzf();
                    return;
                }
                Context context = (Context) zzdunVar.zzg.get();
                if (context == null) {
                    context = zzdunVar.zzf;
                }
                zzfduVar.zzi(context, zzbmhVar, list);
            } catch (RemoteException e2) {
                throw new zzfwn(e2);
            } catch (zzfdd unused) {
                zzbmhVar.zze("Failed to initialize adapter. " + str + " does not implement the initialize() method.");
            }
        } catch (RemoteException e10) {
            int i7 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("", e10);
        }
    }

    public static /* bridge */ /* synthetic */ void zzo(final zzdun zzdunVar, String str) {
        Context context = zzdunVar.zzf;
        int i7 = 5;
        final zzfhj zzfhjVarZza = zzfhi.zza(context, 5);
        zzfhjVarZza.zzi();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                final zzfhj zzfhjVarZza2 = zzfhi.zza(context, i7);
                zzfhjVarZza2.zzi();
                zzfhjVarZza2.zzd(next);
                final Object obj = new Object();
                final zzcak zzcakVar = new zzcak();
                j6.c cVarZzo = zzgdn.zzo(zzcakVar, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzca)).longValue(), TimeUnit.SECONDS, zzdunVar.zzk);
                zzdunVar.zzl.zzc(next);
                zzdunVar.zzo.zzc(next);
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
                Context context2 = context;
                JSONObject jSONObject2 = jSONObject;
                cVarZzo.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdud
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzdun.zzi(this.zza, obj, zzcakVar, next, jElapsedRealtime, zzfhjVarZza2);
                    }
                }, zzdunVar.zzi);
                arrayList.add(cVarZzo);
                final zzdum zzdumVar = new zzdum(zzdunVar, obj, next, jElapsedRealtime, zzfhjVarZza2, zzcakVar);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                final ArrayList arrayList2 = new ArrayList();
                if (jSONObjectOptJSONObject != null) {
                    try {
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                        int i9 = 0;
                        while (i9 < jSONArray.length()) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i9);
                            String strOptString = jSONObject3.optString("format", "");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                    jSONArray = jSONArray;
                                }
                            }
                            JSONArray jSONArray2 = jSONArray;
                            arrayList2.add(new zzbmn(strOptString, bundle));
                            i9++;
                            jSONArray = jSONArray2;
                        }
                    } catch (JSONException unused) {
                    }
                }
                zzdunVar.zzv(next, false, "", 0);
                try {
                    final zzfdu zzfduVarZzc = zzdunVar.zzh.zzc(next, new JSONObject());
                    zzdunVar.zzj.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdui
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzdun.zzm(this.zza, next, zzdumVar, zzfduVarZzc, arrayList2);
                        }
                    });
                } catch (zzfdd e2) {
                    try {
                        String str2 = "Failed to create Adapter.";
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzns)).booleanValue()) {
                            str2 = "Failed to create Adapter. " + e2.getMessage();
                        }
                        zzdumVar.zze(str2);
                    } catch (RemoteException e10) {
                        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzh("", e10);
                    }
                }
                jSONObject = jSONObject2;
                context = context2;
                i7 = 5;
            }
            zzgdn.zza(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdue
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    zzdun.zzf(this.zza, zzfhjVarZza);
                    return null;
                }
            }, zzdunVar.zzi);
        } catch (JSONException e11) {
            com.google.android.gms.ads.internal.util.zze.zzb("Malformed CLD response", e11);
            zzdunVar.zzo.zza("MalformedJson");
            zzdunVar.zzl.zza("MalformedJson");
            zzdunVar.zze.zzd(e11);
            com.google.android.gms.ads.internal.zzv.zzp().zzw(e11, "AdapterInitializer.updateAdapterStatus");
            zzfhx zzfhxVar = zzdunVar.zzp;
            zzfhjVarZza.zzh(e11);
            zzfhjVarZza.zzg(false);
            zzfhxVar.zzc(zzfhjVarZza.zzm());
        }
    }

    private final synchronized j6.c zzu() {
        String strZzc = com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc();
        if (!TextUtils.isEmpty(strZzc)) {
            return zzgdn.zzh(strZzc);
        }
        final zzcak zzcakVar = new zzcak();
        com.google.android.gms.ads.internal.zzv.zzp().zzi().zzo(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduf
            @Override // java.lang.Runnable
            public final void run() {
                zzdun zzdunVar = this.zza;
                zzdunVar.zzi.execute(new Runnable(zzdunVar, zzcakVar) { // from class: com.google.android.gms.internal.ads.zzduh
                    public final /* synthetic */ zzcak zza;

                    {
                        this.zza = zzcakVar;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strZzc2 = com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc();
                        boolean zIsEmpty = TextUtils.isEmpty(strZzc2);
                        zzcak zzcakVar2 = this.zza;
                        if (zIsEmpty) {
                            zzcakVar2.zzd(new Exception());
                        } else {
                            zzcakVar2.zzc(strZzc2);
                        }
                    }
                });
            }
        });
        return zzcakVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv(String str, boolean z3, String str2, int i7) {
        this.zzn.put(str, new zzbmd(str, z3, i7, str2));
    }

    public final List zzg() {
        ArrayList arrayList = new ArrayList();
        Map map = this.zzn;
        for (String str : map.keySet()) {
            zzbmd zzbmdVar = (zzbmd) map.get(str);
            arrayList.add(new zzbmd(str, zzbmdVar.zzb, zzbmdVar.zzc, zzbmdVar.zzd));
        }
        return arrayList;
    }

    public final void zzq() {
        this.zzq = false;
    }

    public final void zzr() {
        if (!((Boolean) zzbfk.zza.zze()).booleanValue()) {
            if (this.zzm.clientJarVersion >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbZ)).intValue() && this.zzq) {
                if (this.zza) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.zza) {
                            return;
                        }
                        this.zzl.zzf();
                        this.zzo.zzf();
                        zzcak zzcakVar = this.zze;
                        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzduj
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzdun.zzj(this.zza);
                            }
                        };
                        Executor executor = this.zzi;
                        zzcakVar.addListener(runnable, executor);
                        this.zza = true;
                        j6.c cVarZzu = zzu();
                        this.zzk.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduc
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzdun.zzl(this.zza);
                            }
                        }, ((Long) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzcb)).longValue(), TimeUnit.SECONDS);
                        zzgdn.zzr(cVarZzu, new zzdul(this), executor);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (this.zza) {
            return;
        }
        zzv("com.google.android.gms.ads.MobileAds", true, "", 0);
        this.zze.zzc(Boolean.FALSE);
        this.zza = true;
        this.zzb = true;
    }

    public final void zzs(final zzbmk zzbmkVar) {
        this.zze.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdug
            @Override // java.lang.Runnable
            public final void run() {
                zzdun zzdunVar = this.zza;
                try {
                    zzbmkVar.zzb(zzdunVar.zzg());
                } catch (RemoteException e2) {
                    int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzh("", e2);
                }
            }
        }, this.zzj);
    }

    public final boolean zzt() {
        return this.zzb;
    }
}
