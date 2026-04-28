package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.facebook.internal.AbstractC3003j;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONException;
import r6.C4350b;
import x0.C4584b;

/* JADX INFO: renamed from: com.facebook.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2990f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Rb.c f19573f = new Rb.c(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C2990f f19574g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4584b f19575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2986b f19576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1135a f19577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f19578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Date f19579e;

    public C2990f(C4584b localBroadcastManager, C2986b accessTokenCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(accessTokenCache, "accessTokenCache");
        this.f19575a = localBroadcastManager;
        this.f19576b = accessTokenCache;
        this.f19578d = new AtomicBoolean(false);
        this.f19579e = new Date(0L);
    }

    public final void a() {
        C1135a c1135a = this.f19577c;
        if (c1135a != null && this.f19578d.compareAndSet(false, true)) {
            this.f19579e = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            I5.n nVar = new I5.n();
            C2987c c2987c = new C2987c(0, atomicBoolean, hashSet, hashSet2, hashSet3);
            G g10 = G.f19420a;
            Bundle bundleH = AbstractC3879d.h("fields", "permission,status");
            String str = C.j;
            C cK = Rb.c.K(c1135a, "me/permissions", c2987c);
            Intrinsics.checkNotNullParameter(bundleH, "<set-?>");
            cK.f19389d = bundleH;
            cK.f19393h = g10;
            V4.a aVar = new V4.a(nVar, 2);
            String str2 = c1135a.k;
            if (str2 == null) {
                str2 = "facebook";
            }
            InterfaceC2989e c4350b = Intrinsics.areEqual(str2, "instagram") ? new C4350b() : new Z5.e(20);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", c4350b.d());
            bundle.putString("client_id", c1135a.f19463h);
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            C cK2 = Rb.c.K(c1135a, c4350b.p(), aVar);
            Intrinsics.checkNotNullParameter(bundle, "<set-?>");
            cK2.f19389d = bundle;
            cK2.f19393h = g10;
            E requests = new E(cK, cK2);
            C2988d callback = new C2988d(nVar, c1135a, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            Intrinsics.checkNotNullParameter(callback, "callback");
            ArrayList arrayList = requests.f19413d;
            if (!arrayList.contains(callback)) {
                arrayList.add(callback);
            }
            Intrinsics.checkNotNullParameter(requests, "requests");
            AbstractC3003j.i(requests);
            new D(requests).executeOnExecutor(v.c(), new Void[0]);
        }
    }

    public final void b(C1135a c1135a, C1135a c1135a2) {
        Intent intent = new Intent(v.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", c1135a);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", c1135a2);
        this.f19575a.c(intent);
    }

    public final void c(C1135a accessToken, boolean z3) {
        C1135a c1135a = this.f19577c;
        this.f19577c = accessToken;
        this.f19578d.set(false);
        this.f19579e = new Date(0L);
        if (z3) {
            SharedPreferences sharedPreferences = this.f19576b.f19560a;
            if (accessToken != null) {
                Intrinsics.checkNotNullParameter(accessToken, "accessToken");
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.b().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                com.facebook.internal.L.d(v.a());
            }
        }
        if (com.facebook.internal.L.a(c1135a, accessToken)) {
            return;
        }
        b(c1135a, accessToken);
        Context contextA = v.a();
        Date date = C1135a.f19453l;
        C1135a c1135aU = android.support.v4.media.session.a.u();
        AlarmManager alarmManager = (AlarmManager) contextA.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (android.support.v4.media.session.a.D()) {
            if ((c1135aU == null ? null : c1135aU.f19456a) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(contextA, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, c1135aU.f19456a.getTime(), PendingIntent.getBroadcast(contextA, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }
}
