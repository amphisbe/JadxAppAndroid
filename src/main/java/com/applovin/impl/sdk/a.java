package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.o1;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f15558e = TimeUnit.SECONDS.toMillis(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f15560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f15561c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f15562d = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0029a {
        void onAdExpired(o1 o1Var);
    }

    public a(k kVar) {
        this.f15559a = kVar;
        this.f15560b = kVar.O();
    }

    private b b(o1 o1Var) {
        synchronized (this.f15562d) {
            try {
                if (o1Var == null) {
                    return null;
                }
                for (b bVar : this.f15561c) {
                    if (o1Var == bVar.b()) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(o1 o1Var, InterfaceC0029a interfaceC0029a) {
        synchronized (this.f15562d) {
            try {
                if (b(o1Var) != null) {
                    if (o.a()) {
                        this.f15560b.a("AdExpirationManager", "Ad expiration already scheduled for ad: " + o1Var);
                    }
                    return true;
                }
                if (o1Var.getTimeToLiveMillis() <= f15558e) {
                    if (o.a()) {
                        this.f15560b.a("AdExpirationManager", "Ad has already expired: " + o1Var);
                    }
                    o1Var.setExpired();
                    return false;
                }
                if (o.a()) {
                    this.f15560b.a("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(o1Var.getTimeToLiveMillis()) + " seconds from now for " + o1Var + "...");
                }
                if (this.f15561c.isEmpty()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                }
                this.f15561c.add(b.a(o1Var, interfaceC0029a, this.f15559a));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            a();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            b();
        }
    }

    private void b() {
        HashSet<b> hashSet = new HashSet();
        synchronized (this.f15562d) {
            try {
                for (b bVar : this.f15561c) {
                    o1 o1VarB = bVar.b();
                    if (o1VarB == null) {
                        hashSet.add(bVar);
                    } else {
                        long timeToLiveMillis = o1VarB.getTimeToLiveMillis();
                        if (timeToLiveMillis <= 0) {
                            if (o.a()) {
                                this.f15560b.a("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + o1VarB);
                            }
                            hashSet.add(bVar);
                        } else {
                            if (o.a()) {
                                this.f15560b.a("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + o1VarB);
                            }
                            bVar.a(timeToLiveMillis);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (b bVar2 : hashSet) {
            a(bVar2);
            bVar2.d();
        }
    }

    public void a(o1 o1Var) {
        synchronized (this.f15562d) {
            try {
                b bVarB = b(o1Var);
                if (bVarB != null) {
                    if (o.a()) {
                        this.f15560b.a("AdExpirationManager", "Cancelling expiration timer for ad: " + o1Var);
                    }
                    bVarB.a();
                    a(bVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(b bVar) {
        synchronized (this.f15562d) {
            try {
                this.f15561c.remove(bVar);
                if (this.f15561c.isEmpty()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a() {
        synchronized (this.f15562d) {
            try {
                Iterator it = this.f15561c.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
