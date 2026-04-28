package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.internal.ads.zzfob;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzek {
    private final String zza;
    private final List zzb;
    private final Set zzc;
    private final Bundle zzd;
    private final String zze;
    private final String zzf;
    private final int zzg;
    private final Set zzh;
    private final Bundle zzi;
    private final Set zzj;
    private final boolean zzk;
    private final String zzl;
    private final int zzm;
    private long zzn = 0;
    private long zzo;

    public zzek(zzej zzejVar, @Nullable zzfob zzfobVar) {
        this.zzo = 0L;
        this.zza = zzejVar.zzg;
        this.zzb = zzejVar.zzh;
        this.zzc = Collections.unmodifiableSet(zzejVar.zza);
        this.zzd = zzejVar.zzb;
        Collections.unmodifiableMap(zzejVar.zzc);
        this.zze = zzejVar.zzi;
        this.zzf = zzejVar.zzj;
        this.zzg = zzejVar.zzk;
        this.zzh = Collections.unmodifiableSet(zzejVar.zzd);
        this.zzi = zzejVar.zze;
        this.zzj = Collections.unmodifiableSet(zzejVar.zzf);
        this.zzk = zzejVar.zzl;
        this.zzl = zzejVar.zzm;
        this.zzm = zzejVar.zzn;
        this.zzo = zzejVar.zzo;
    }

    public final int zza() {
        return this.zzm;
    }

    public final int zzb() {
        return this.zzg;
    }

    public final long zzc() {
        return this.zzo;
    }

    public final long zzd() {
        return this.zzn;
    }

    @Nullable
    public final Bundle zze(Class cls) {
        Bundle bundle = this.zzd.getBundle("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter");
        if (bundle != null) {
            return bundle.getBundle(cls.getName());
        }
        return null;
    }

    public final Bundle zzf() {
        return this.zzi;
    }

    @Nullable
    public final Bundle zzg(Class cls) {
        return this.zzd.getBundle(cls.getName());
    }

    public final Bundle zzh() {
        return this.zzd;
    }

    @Nullable
    public final String zzi() {
        return this.zzl;
    }

    public final String zzj() {
        return this.zza;
    }

    public final String zzk() {
        return this.zze;
    }

    public final String zzl() {
        return this.zzf;
    }

    public final List zzm() {
        return new ArrayList(this.zzb);
    }

    public final Set zzn() {
        return this.zzj;
    }

    public final Set zzo() {
        return this.zzc;
    }

    public final void zzp(long j) {
        this.zzn = j;
    }

    @Deprecated
    public final boolean zzq() {
        return this.zzk;
    }

    public final boolean zzr(Context context) {
        RequestConfiguration requestConfigurationZzc = zzey.zzf().zzc();
        zzbb.zzb();
        Set set = this.zzh;
        String strZzD = com.google.android.gms.ads.internal.util.client.zzf.zzD(context);
        return set.contains(strZzD) || requestConfigurationZzc.getTestDeviceIds().contains(strZzD);
    }
}
