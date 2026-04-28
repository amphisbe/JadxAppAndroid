package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbef;
import com.google.android.gms.internal.ads.zzhhh;
import java.util.Objects;
import o.l;
import o.m;

/* JADX INFO: loaded from: classes2.dex */
final class zzo implements zzbee {
    final /* synthetic */ zzbef zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ Uri zzc;

    public zzo(zzs zzsVar, zzbef zzbefVar, Context context, Uri uri) {
        this.zza = zzbefVar;
        this.zzb = context;
        this.zzc = uri;
        Objects.requireNonNull(zzsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() {
        zzbef zzbefVar = this.zza;
        m mVarA = new l(zzbefVar.zza()).a();
        Context context = this.zzb;
        mVarA.f35253a.setPackage(zzhhh.zza(context));
        mVarA.a(context, this.zzc);
        zzbefVar.zzf((Activity) context);
    }
}
