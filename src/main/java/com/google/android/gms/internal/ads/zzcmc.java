package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmc implements zzclg {

    @Nullable
    private final CookieManager zza;

    public zzcmc(Context context) {
        this.zza = com.google.android.gms.ads.internal.zzv.zzs().zza(context);
    }

    @Override // com.google.android.gms.internal.ads.zzclg
    public final void zza(Map map) {
        CookieManager cookieManager = this.zza;
        if (cookieManager == null) {
            return;
        }
        if (((String) map.get("clear")) == null) {
            String str = (String) map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            cookieManager.setCookie((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbc), str);
            return;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzbc);
        String cookie = cookieManager.getCookie(str2);
        if (cookie != null) {
            List listZzf = zzfwe.zzb(zzfva.zzc(';')).zzf(cookie);
            for (int i7 = 0; i7 < listZzf.size(); i7++) {
                Iterator it = zzfwe.zzb(zzfva.zzc('=')).zzd((String) listZzf.get(i7)).iterator();
                it.getClass();
                if (!it.hasNext()) {
                    throw new IndexOutOfBoundsException(AbstractC4549a.e(0, "position (0) must be less than the number of elements that remained (", ")"));
                }
                cookieManager.setCookie(str2, String.valueOf((String) it.next()).concat(String.valueOf((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbde.zzaO))));
            }
        }
    }
}
