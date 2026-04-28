package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.applovin.impl.C1120t;
import com.applovin.impl.f6;
import com.applovin.impl.g1;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f15622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f15623c = Collections.synchronizedList(new ArrayList());

    public interface a {
        void a(com.applovin.impl.sdk.ad.b bVar);
    }

    public d(k kVar) {
        this.f15621a = kVar;
        this.f15622b = new c(kVar);
    }

    private void e() {
        String str = (String) this.f15621a.p0().a(n4.f15091C);
        if (str == null) {
            return;
        }
        JSONArray jsonArray = JsonUtils.toJsonArray(str, new JSONArray());
        for (int length = jsonArray.length() - 1; length >= 0; length--) {
            c.a aVarA = c.a.a(JsonUtils.getJSONObject(jsonArray, length, new JSONObject()), this.f15621a);
            if (aVarA != null) {
                if (a(aVarA)) {
                    long jC = aVarA.c() - SystemClock.elapsedRealtime();
                    this.f15621a.g().d(y1.f16301K, CollectionUtils.map("details", "ttl = " + jC + "ms"));
                } else {
                    this.f15623c.add(0, aVarA);
                }
            }
        }
    }

    private void f() {
        this.f15621a.q0().a((w4) new f6(this.f15621a, "loadPersistedAdFilesQueueAndCleanupAsync", new v(this, 0)), r5.b.OTHER);
    }

    private void h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f15623c) {
            try {
                Iterator it = this.f15623c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((c.a) it.next()).a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f15621a.p0().b(n4.f15091C, new JSONArray((Collection) arrayList).toString());
    }

    public void g() {
        this.f15621a.q0().a((w4) new f6(this.f15621a, "resetManagerState", new v(this, 1)), r5.b.OTHER);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(c.a aVar) {
        if (aVar == null) {
            this.f15621a.O();
            if (o.a()) {
                this.f15621a.O().a("AdPersistenceManager", "Ad failed to persist");
                return;
            }
            return;
        }
        this.f15623c.add(aVar);
        if (((Boolean) this.f15621a.a(l4.f14400U0)).booleanValue()) {
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f15621a.p0().b(n4.f15091C);
        this.f15622b.a();
    }

    public void a(C1120t c1120t, a aVar) {
        if (aVar == null) {
            this.f15621a.O();
            if (o.a()) {
                this.f15621a.O().b("AdPersistenceManager", "Persisted ad could not be retrieved: listener is null");
            }
            g1.a("Persisted ad could not be retrieved: listener is null", new Object[0]);
            return;
        }
        if (c1120t == null) {
            a(aVar, null, null, "Persisted ad could not be retrieved: adZone is null");
            return;
        }
        this.f15621a.g().a(y1.H, c1120t, (AppLovinError) null);
        c.a aVarA = a(c1120t.g());
        this.f15622b.a(aVarA, new Y.b(this, aVar, aVarA, c1120t));
    }

    public void b() {
        f();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    private void d(c.a aVar) {
        if (aVar != null && this.f15623c.remove(aVar)) {
            this.f15622b.b(aVar);
        }
    }

    public void b(com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null) {
            return;
        }
        this.f15621a.g().a(y1.f16294E, bVar);
        this.f15622b.b(bVar, new F0.r(this, 19));
    }

    private boolean b(c.a aVar) {
        long jB = aVar.b();
        return (jB == 0 || jB == k.n()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        e();
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, c.a aVar2, C1120t c1120t, com.applovin.impl.sdk.ad.b bVar, String str) {
        if (bVar != null && !StringUtils.isValidString(str)) {
            a(aVar, bVar, aVar2);
        } else {
            a(aVar, aVar2, c1120t, str);
        }
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null) {
            return;
        }
        d(c.a.a(bVar));
    }

    private c.a a(AppLovinAdType appLovinAdType) {
        c.a aVar;
        synchronized (this.f15623c) {
            try {
                Iterator it = this.f15623c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    aVar = (c.a) it.next();
                    if (aVar.f().equals(appLovinAdType) && !a(aVar) && b(aVar)) {
                        break;
                    }
                }
                this.f15623c.remove(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private void a(a aVar, c.a aVar2, C1120t c1120t, String str) {
        if (aVar == null) {
            return;
        }
        this.f15621a.O();
        if (o.a()) {
            this.f15621a.O().a("AdPersistenceManager", str);
        }
        aVar.a(null);
        this.f15622b.b(aVar2);
        this.f15621a.g().a(y1.f16300J, c1120t, new AppLovinError(-1, str));
    }

    private void a(a aVar, com.applovin.impl.sdk.ad.b bVar, c.a aVar2) {
        if (aVar == null) {
            return;
        }
        this.f15621a.O();
        if (o.a()) {
            this.f15621a.O().a("AdPersistenceManager", "Loading persisted ad");
        }
        aVar.a(bVar);
        this.f15622b.b(aVar2);
        this.f15621a.g().a(y1.f16299I, bVar);
    }

    private boolean a(c.a aVar) {
        return ((Long) this.f15621a.a(l4.f14414W0)).longValue() + SystemClock.elapsedRealtime() >= aVar.c();
    }

    private void a() {
        synchronized (this.f15623c) {
            this.f15622b.a(new ArrayList(this.f15623c));
        }
    }
}
