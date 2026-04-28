package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* JADX INFO: loaded from: classes3.dex */
public class c7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f21859a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f21860b = false;

    public static /* synthetic */ void a() {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(ServiceManager.getContext());
            if (advertisingIdInfo != null) {
                f21859a = advertisingIdInfo.getId();
            }
        } catch (Throwable unused) {
        }
        a(f21859a);
        f21860b = false;
    }

    public static void b() {
        if (!TextUtils.isEmpty(f21859a) || f21860b) {
            return;
        }
        f21860b = true;
        C3139f.a(new H4.a(18));
    }

    public static void a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        o7.a("ADVERTISE_ID_FILE", "advertise_id", str, false);
    }
}
