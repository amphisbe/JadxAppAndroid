package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbpi implements zzgcu {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final j6.c zzb;

    public zzbpi(j6.c cVar, String str, zzbop zzbopVar, zzboo zzbooVar) {
        this.zzb = cVar;
    }

    public static /* synthetic */ j6.c zzb(zzbpi zzbpiVar, Object obj, zzboj zzbojVar) throws JSONException {
        zzcak zzcakVar = new zzcak();
        com.google.android.gms.ads.internal.zzv.zzr();
        String string = UUID.randomUUID().toString();
        zzbke.zzo.zzc(string, new zzbph(zzbpiVar, zzcakVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj);
        zzbojVar.zzp(zzbpiVar.zza, jSONObject);
        return zzcakVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final j6.c zza(Object obj) throws Exception {
        return zzc(obj);
    }

    public final j6.c zzc(final Object obj) {
        return zzgdn.zzn(this.zzb, new zzgcu() { // from class: com.google.android.gms.internal.ads.zzbpg
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final j6.c zza(Object obj2) {
                return zzbpi.zzb(this.zza, obj, (zzboj) obj2);
            }
        }, zzcaf.zzg);
    }
}
