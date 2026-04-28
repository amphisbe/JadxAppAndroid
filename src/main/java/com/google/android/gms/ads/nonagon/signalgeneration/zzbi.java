package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.google.android.gms.internal.ads.zzbvq;
import com.google.android.gms.internal.ads.zzdxo;
import com.google.android.gms.internal.ads.zzdyy;
import com.google.android.gms.internal.ads.zzgcu;
import com.google.android.gms.internal.ads.zzgdn;
import j6.c;
import java.io.InputStreamReader;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbi implements zzgcu {
    private final Executor zza;
    private final zzdxo zzb;

    public zzbi(Executor executor, zzdxo zzdxoVar) {
        this.zza = executor;
        this.zzb = zzdxoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* bridge */ /* synthetic */ c zza(Object obj) throws Exception {
        final zzbvq zzbvqVar = (zzbvq) obj;
        return zzgdn.zzn(this.zzb.zzc(zzbvqVar), new zzgcu() { // from class: com.google.android.gms.ads.nonagon.signalgeneration.zzbh
            @Override // com.google.android.gms.internal.ads.zzgcu
            public final c zza(Object obj2) {
                zzdyy zzdyyVar = (zzdyy) obj2;
                zzbk zzbkVar = new zzbk(new JsonReader(new InputStreamReader(zzdyyVar.zzb())), zzdyyVar.zza());
                zzbvq zzbvqVar2 = zzbvqVar;
                try {
                    zzbkVar.zzb = com.google.android.gms.ads.internal.client.zzbb.zzb().zzn(zzbvqVar2.zza).toString();
                } catch (JSONException unused) {
                    zzbkVar.zzb = JsonUtils.EMPTY_JSON;
                }
                Bundle bundle = zzbvqVar2.zzn;
                if (!bundle.isEmpty()) {
                    try {
                        zzbkVar.zzc = com.google.android.gms.ads.internal.client.zzbb.zzb().zzn(bundle).toString();
                    } catch (JSONException unused2) {
                    }
                }
                return zzgdn.zzh(zzbkVar);
            }
        }, this.zza);
    }
}
