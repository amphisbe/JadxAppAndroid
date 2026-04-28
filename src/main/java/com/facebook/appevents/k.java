package com.facebook.appevents;

import D2.y;
import android.content.Context;
import android.os.Bundle;
import com.facebook.C1135a;
import com.facebook.H;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.E;
import com.facebook.internal.L;
import com.facebook.v;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f19522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f19523d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f19524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f19525f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f19527b;

    public k(String activityName, String str) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        AbstractC3003j.l();
        this.f19526a = activityName;
        Date date = C1135a.f19453l;
        C1135a accessToken = android.support.v4.media.session.a.u();
        if (accessToken == null || new Date().after(accessToken.f19456a) || !(str == null || Intrinsics.areEqual(str, accessToken.f19463h))) {
            if (str == null) {
                AbstractC3003j.j(v.a(), "context");
                str = v.b();
            }
            this.f19527b = new b(null, str);
        } else {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            this.f19527b = new b(accessToken.f19460e, v.b());
        }
        Rb.c.G();
    }

    public static final /* synthetic */ String a() {
        if (Y4.a.b(k.class)) {
            return null;
        }
        try {
            return f19524e;
        } catch (Throwable th) {
            Y4.a.a(k.class, th);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor b() {
        if (Y4.a.b(k.class)) {
            return null;
        }
        try {
            return f19522c;
        } catch (Throwable th) {
            Y4.a.a(k.class, th);
            return null;
        }
    }

    public static final /* synthetic */ Object c() {
        if (Y4.a.b(k.class)) {
            return null;
        }
        try {
            return f19523d;
        } catch (Throwable th) {
            Y4.a.a(k.class, th);
            return null;
        }
    }

    public final void d(Bundle bundle, String str) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            e(str, null, bundle, false, O4.d.b());
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void e(String eventName, Double d9, Bundle bundle, boolean z3, UUID uuid) {
        boolean zContains;
        if (Y4.a.b(this) || eventName == null) {
            return;
        }
        try {
            if (eventName.length() == 0) {
                return;
            }
            AtomicBoolean atomicBoolean = com.facebook.internal.v.f19744a;
            boolean zB = com.facebook.internal.v.b("app_events_killswitch", v.b(), false);
            H h9 = H.f19426d;
            if (zB) {
                B8.c cVar = E.f19623c;
                B8.c.p(h9, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", eventName);
                return;
            }
            N4.a aVar = N4.a.f5923a;
            if (Y4.a.b(N4.a.class)) {
                zContains = false;
            } else {
                try {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    if (N4.a.f5924b) {
                        zContains = N4.a.f5925c.contains(eventName);
                    }
                } catch (Throwable th) {
                    Y4.a.a(N4.a.class, th);
                }
                zContains = false;
            }
            if (zContains) {
                return;
            }
            try {
                N4.c.e(bundle, eventName);
                N4.e.b(bundle);
                Rb.c.s(new e(this.f19526a, eventName, d9, bundle, z3, O4.d.j == 0, uuid), this.f19527b);
            } catch (com.facebook.p e2) {
                B8.c cVar2 = E.f19623c;
                B8.c.p(h9, "AppEvents", "Invalid app event: %s", e2.toString());
            } catch (JSONException e10) {
                B8.c cVar3 = E.f19623c;
                B8.c.p(h9, "AppEvents", "JSON encoding for app event failed: '%s'", e10.toString());
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
        }
    }

    public final void f(Bundle bundle, String str) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            e(str, null, bundle, true, O4.d.b());
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final void g(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (Y4.a.b(this)) {
            return;
        }
        H h9 = H.f19427e;
        try {
            if (bigDecimal == null) {
                B8.c cVar = E.f19623c;
                B8.c.o(h9, "AppEvents", "purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                B8.c cVar2 = E.f19623c;
                B8.c.o(h9, "AppEvents", "currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            bundle2.putString("fb_currency", currency.getCurrencyCode());
            e("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, true, O4.d.b());
            if (Rb.c.D() != j.f19520b) {
                y yVar = h.f19512a;
                h.c(o.f19537d);
            }
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public k(Context context, String str) {
        this(L.m(context), str);
    }
}
