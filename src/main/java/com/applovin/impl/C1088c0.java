package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1088c0 implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f13729c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t6 f13730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f13731b;

    private C1088c0(long j, boolean z3, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        this.f13730a = t6.a(j, z3, kVar, new I(this, z3, runnable));
        this.f13731b = kVar;
        f13729c.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    public long b() {
        return this.f13730a.c();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f13730a.d();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f13730a.e();
        }
    }

    public static C1088c0 a(long j, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return a(j, false, kVar, runnable);
    }

    public static C1088c0 a(long j, boolean z3, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return new C1088c0(j, z3, kVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z3, Runnable runnable) {
        if (!z3) {
            a();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a() {
        this.f13730a.a();
        AppLovinBroadcastManager.unregisterReceiver(this);
        f13729c.remove(this);
    }
}
