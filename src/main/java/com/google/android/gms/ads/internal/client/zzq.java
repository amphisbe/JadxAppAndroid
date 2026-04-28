package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq {
    public static final zzq zza = new zzq();

    public final zzm zza(Context context, zzek zzekVar) {
        Context context2;
        List listUnmodifiableList;
        String strZzv;
        String strZzj = zzekVar.zzj();
        Set setZzo = zzekVar.zzo();
        if (setZzo.isEmpty()) {
            context2 = context;
            listUnmodifiableList = null;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(setZzo));
            context2 = context;
        }
        boolean zZzr = zzekVar.zzr(context2);
        Bundle bundleZzg = zzekVar.zzg(AdMobAdapter.class);
        String strZzk = zzekVar.zzk();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            zzbb.zzb();
            strZzv = com.google.android.gms.ads.internal.util.client.zzf.zzv(Thread.currentThread().getStackTrace(), packageName);
        } else {
            strZzv = null;
        }
        boolean zZzq = zzekVar.zzq();
        RequestConfiguration requestConfigurationZzc = zzey.zzf().zzc();
        return new zzm(8, -1L, bundleZzg, -1, listUnmodifiableList, zZzr, Math.max(zzekVar.zzb(), requestConfigurationZzc.getTagForChildDirectedTreatment()), false, strZzk, null, null, strZzj, zzekVar.zzh(), zzekVar.zzf(), Collections.unmodifiableList(new ArrayList(zzekVar.zzn())), zzekVar.zzl(), strZzv, zZzq, null, requestConfigurationZzc.getTagForUnderAgeOfConsent(), (String) Collections.max(Arrays.asList(null, requestConfigurationZzc.getMaxAdContentRating()), new Comparator() { // from class: com.google.android.gms.ads.internal.client.zzp
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                List list = RequestConfiguration.zza;
                return list.indexOf((String) obj) - list.indexOf((String) obj2);
            }
        }), zzekVar.zzm(), zzekVar.zza(), zzekVar.zzi(), requestConfigurationZzc.getPublisherPrivacyPersonalizationState().getValue(), zzekVar.zzd(), zzekVar.zzc());
    }
}
