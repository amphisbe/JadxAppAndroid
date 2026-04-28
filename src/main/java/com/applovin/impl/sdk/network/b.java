package com.applovin.impl.sdk.network;

import B.RunnableC0324a;
import F0.F;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.w4;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f15879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f15881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f15882e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f15883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f15884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f15885h;

    public class a implements AppLovinPostbackListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f15886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppLovinPostbackListener f15887b;

        public a(d dVar, AppLovinPostbackListener appLovinPostbackListener) {
            this.f15886a = dVar;
            this.f15887b = appLovinPostbackListener;
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i7) {
            o unused = b.this.f15879b;
            if (o.a()) {
                b.this.f15879b.d("PersistentPostbackManager", "Failed to submit postback: " + this.f15886a + " with error code: " + i7 + "; will retry later...");
            }
            b.this.d(this.f15886a);
            l2.a(this.f15887b, str, i7);
            if (this.f15886a.c() == 1) {
                b.this.f15878a.E().a("dispatchPostback", str, i7, (String) null);
            }
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            b.this.a(this.f15886a);
            o unused = b.this.f15879b;
            if (o.a()) {
                b.this.f15879b.a("PersistentPostbackManager", "Successfully submit postback: " + this.f15886a);
            }
            b.this.c();
            l2.a(this.f15887b, str);
        }
    }

    public b(k kVar) {
        ArrayList arrayList = new ArrayList();
        this.f15883f = arrayList;
        this.f15884g = new HashSet();
        this.f15885h = new ArrayList();
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f15878a = kVar;
        this.f15879b = kVar.O();
        int iIntValue = ((Integer) kVar.a(l4.f14287D2)).intValue();
        this.f15880c = iIntValue;
        if (!((Boolean) kVar.a(l4.f14311G2)).booleanValue()) {
            this.f15881d = null;
            return;
        }
        c cVar = new c(this, kVar);
        this.f15881d = cVar;
        arrayList.addAll(cVar.a(iIntValue));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        this.f15878a.q0().a((w4) this.f15881d, r5.b.OTHER);
    }

    private void c(d dVar) {
        synchronized (this.f15882e) {
            while (this.f15883f.size() > this.f15880c) {
                try {
                    this.f15883f.remove(0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f15883f.add(dVar);
        }
        if (o.a()) {
            this.f15879b.a("PersistentPostbackManager", "Enqueued postback: " + dVar);
        }
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f15882e) {
            try {
                if (((Boolean) this.f15878a.a(l4.f14303F2)).booleanValue()) {
                    arrayList.ensureCapacity(this.f15885h.size());
                    arrayList.addAll(this.f15885h);
                } else {
                    arrayList.ensureCapacity(this.f15883f.size());
                    arrayList.addAll(this.f15883f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public void e(d dVar) {
        a(dVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar, AppLovinPostbackListener appLovinPostbackListener) {
        synchronized (this.f15882e) {
            c(dVar);
            a(dVar, appLovinPostbackListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        synchronized (this.f15882e) {
            try {
                Iterator it = new ArrayList(this.f15883f).iterator();
                while (it.hasNext()) {
                    b((d) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(d dVar, boolean z3) {
        a(dVar, z3, (AppLovinPostbackListener) null);
    }

    public void a(d dVar, boolean z3, AppLovinPostbackListener appLovinPostbackListener) {
        if (TextUtils.isEmpty(dVar.k())) {
            if (o.a()) {
                this.f15879b.b("PersistentPostbackManager", "Requested a postback dispatch for empty URL; nothing to do...");
            }
        } else {
            if (z3) {
                dVar.a();
            }
            a(new F(19, this, dVar, appLovinPostbackListener), a7.h(), dVar.m());
        }
    }

    public void b() {
        a((Runnable) new RunnableC0324a(this, 20), true, false);
    }

    private void b(d dVar) {
        a(dVar, (AppLovinPostbackListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        synchronized (this.f15882e) {
            try {
                Iterator it = this.f15885h.iterator();
                while (it.hasNext()) {
                    b((d) it.next());
                }
                this.f15885h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        synchronized (this.f15882e) {
            this.f15883f.clear();
            this.f15885h.clear();
        }
        this.f15878a.q0().a((w4) this.f15881d, r5.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(d dVar) {
        synchronized (this.f15882e) {
            this.f15884g.remove(dVar);
            this.f15885h.add(dVar);
        }
    }

    private void a(d dVar, AppLovinPostbackListener appLovinPostbackListener) {
        if (o.a()) {
            this.f15879b.a("PersistentPostbackManager", "Preparing to submit postback: " + dVar);
        }
        if (this.f15878a.E0() && !dVar.m()) {
            if (o.a()) {
                this.f15879b.a("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(dVar.k())) {
            if (o.a()) {
                this.f15879b.b("PersistentPostbackManager", "Skipping empty postback dispatch...");
                return;
            }
            return;
        }
        synchronized (this.f15882e) {
            try {
                if (this.f15884g.contains(dVar)) {
                    if (o.a()) {
                        this.f15879b.a("PersistentPostbackManager", "Skipping in progress postback: " + dVar.k());
                    }
                    return;
                }
                dVar.l();
                Integer num = (Integer) this.f15878a.a(l4.f14279C2);
                if (dVar.c() > num.intValue()) {
                    if (o.a()) {
                        this.f15879b.k("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + num + ". Dequeuing postback: " + dVar);
                    }
                    a(dVar);
                    return;
                }
                synchronized (this.f15882e) {
                    this.f15884g.add(dVar);
                }
                e eVarB = e.b(this.f15878a).b(dVar.k()).a(dVar.d()).b(dVar.i()).c(dVar.h()).a(dVar.g()).a(dVar.j() != null ? new JSONObject(dVar.j()) : null).b(dVar.o()).a(dVar.n()).a(dVar.f()).h(dVar.p()).e(dVar.e()).a();
                if (o.a()) {
                    this.f15879b.a("PersistentPostbackManager", "Submitting postback: " + dVar);
                }
                this.f15878a.f0().dispatchPostbackRequest(eVarB, new a(dVar, appLovinPostbackListener));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar) {
        synchronized (this.f15882e) {
            this.f15884g.remove(dVar);
            this.f15883f.remove(dVar);
        }
        if (o.a()) {
            this.f15879b.a("PersistentPostbackManager", "Dequeued postback: " + dVar);
        }
    }

    private void a(Runnable runnable, boolean z3, boolean z7) {
        if (z3) {
            this.f15878a.q0().a((w4) new f6(this.f15878a, z7, "runPostbackTask", runnable), r5.b.OTHER);
        } else {
            runnable.run();
        }
    }
}
