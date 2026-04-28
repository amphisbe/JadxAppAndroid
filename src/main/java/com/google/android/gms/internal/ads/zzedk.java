package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.MobileAds;
import kotlin.jvm.internal.Intrinsics;
import y1.C4665b;

/* JADX INFO: loaded from: classes2.dex */
public final class zzedk {
    private final Context zza;

    public zzedk(Context context) {
        this.zza = context;
    }

    public final j6.c zza(boolean z3) {
        try {
            Intrinsics.checkNotNullParameter(MobileAds.ERROR_DOMAIN, "adsSdkName");
            A1.a aVar = new A1.a(z3);
            C4665b c4665bA = C4665b.a(this.zza);
            return c4665bA != null ? c4665bA.b(aVar) : zzgdn.zzg(new IllegalStateException());
        } catch (Exception e2) {
            return zzgdn.zzg(e2);
        }
    }
}
