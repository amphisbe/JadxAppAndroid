package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.AbstractC1085b;
import com.applovin.impl.a7;
import com.applovin.impl.l4;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k f15540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15541b = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f15542c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f15543d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f15544e = new AtomicInteger();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicLong f15545f = new AtomicLong();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicLong f15546g = new AtomicLong();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Date f15547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Date f15548i;

    public class a extends AbstractC1085b {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            SessionTracker.this.b();
        }
    }

    public class b implements ComponentCallbacks2 {
        public b() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i7) {
            SessionTracker.this.f15544e.set(i7);
            if (i7 == 20) {
                SessionTracker.this.a();
            }
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (a7.g()) {
                    SessionTracker.this.b();
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                SessionTracker.this.a();
            }
        }
    }

    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15552a;

        static {
            int[] iArr = new int[e.values().length];
            f15552a = iArr;
            try {
                iArr[e.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15552a[e.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15552a[e.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum e {
        STARTED("started"),
        PAUSED("paused"),
        RESUMED("resumed");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f15557a;

        e(String str) {
            this.f15557a = str;
        }

        public String b() {
            return this.f15557a;
        }
    }

    public SessionTracker(k kVar) {
        this.f15540a = kVar;
        Application application = (Application) k.o();
        application.registerActivityLifecycleCallbacks(new a());
        application.registerComponentCallbacks(new b());
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new c(), intentFilter);
    }

    private void d() {
        this.f15540a.O();
        if (o.a()) {
            this.f15540a.O().a("SessionTracker", "Application Resumed");
        }
        this.f15546g.set(System.currentTimeMillis());
        boolean zBooleanValue = ((Boolean) this.f15540a.a(l4.f14516k3)).booleanValue();
        long jLongValue = ((Long) this.f15540a.a(l4.f14523l3)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_RESUMED), null);
        if (this.f15542c.getAndSet(false)) {
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(jLongValue);
        if (this.f15548i == null || System.currentTimeMillis() - this.f15548i.getTime() >= millis) {
            this.f15540a.G().trackEvent("resumed");
            if (zBooleanValue) {
                this.f15548i = new Date();
            }
        }
        if (zBooleanValue) {
            return;
        }
        this.f15548i = new Date();
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.f15545f.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.f15546g.get();
    }

    public e getCurrentApplicationState() {
        return this.f15543d.get() ? e.PAUSED : this.f15545f.get() != 0 ? e.RESUMED : e.STARTED;
    }

    public long getCurrentApplicationStateDurationMillis() {
        long jN;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i7 = d.f15552a[getCurrentApplicationState().ordinal()];
        if (i7 == 1) {
            jN = k.n();
        } else if (i7 == 2) {
            jN = this.f15545f.get();
        } else {
            if (i7 != 3) {
                return -1L;
            }
            jN = this.f15546g.get();
        }
        return jCurrentTimeMillis - jN;
    }

    public int getLastTrimMemoryLevel() {
        return this.f15544e.get();
    }

    public String getSessionId() {
        return this.f15541b;
    }

    public boolean isApplicationPaused() {
        return this.f15543d.get();
    }

    public void pauseForClick() {
        this.f15542c.set(true);
    }

    public void resumeForClick() {
        this.f15542c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f15543d.compareAndSet(false, true)) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f15543d.compareAndSet(true, false)) {
            d();
        }
    }

    private void c() {
        this.f15540a.O();
        if (o.a()) {
            this.f15540a.O().a("SessionTracker", "Application Paused");
        }
        this.f15545f.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_PAUSED), null);
        if (this.f15542c.get()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.f15540a.a(l4.f14516k3)).booleanValue();
        long millis = TimeUnit.MINUTES.toMillis(((Long) this.f15540a.a(l4.m3)).longValue());
        if (this.f15547h == null || System.currentTimeMillis() - this.f15547h.getTime() >= millis) {
            this.f15540a.G().trackEvent("paused");
            if (zBooleanValue) {
                this.f15547h = new Date();
            }
        }
        if (zBooleanValue) {
            return;
        }
        this.f15547h = new Date();
    }
}
