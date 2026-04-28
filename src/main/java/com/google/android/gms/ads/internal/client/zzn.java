package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn {
    private Bundle zza = new Bundle();
    private List zzb = new ArrayList();
    private boolean zzc = false;
    private int zzd = -1;
    private final Bundle zze = new Bundle();
    private final Bundle zzf = new Bundle();
    private final List zzg = new ArrayList();
    private int zzh = -1;
    private String zzi = null;
    private final List zzj = new ArrayList();
    private int zzk = 60000;
    private final int zzl = RequestConfiguration.PublisherPrivacyPersonalizationState.DEFAULT.getValue();
    private long zzm = 0;

    public final zzm zza() {
        Bundle bundle = this.zza;
        Bundle bundle2 = this.zze;
        List list = this.zzb;
        boolean z3 = this.zzc;
        int i7 = this.zzd;
        int i9 = this.zzh;
        String str = this.zzi;
        List list2 = this.zzj;
        int i10 = this.zzl;
        return new zzm(8, -1L, bundle, -1, list, z3, i7, false, null, null, null, null, bundle2, this.zzf, this.zzg, null, null, false, null, i9, str, list2, this.zzk, null, i10, this.zzm, 0L);
    }

    public final zzn zzb(Bundle bundle) {
        this.zza = bundle;
        return this;
    }

    public final zzn zzc(int i7) {
        this.zzk = i7;
        return this;
    }

    public final zzn zzd(boolean z3) {
        this.zzc = z3;
        return this;
    }

    public final zzn zze(List list) {
        this.zzb = list;
        return this;
    }

    public final zzn zzf(String str) {
        this.zzi = str;
        return this;
    }

    public final zzn zzg(long j) {
        this.zzm = j;
        return this;
    }

    public final zzn zzh(int i7) {
        this.zzd = i7;
        return this;
    }

    public final zzn zzi(int i7) {
        this.zzh = i7;
        return this;
    }
}
