package com.applovin.communicator;

import android.content.Context;
import com.applovin.impl.communicator.MessagingServiceImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.t4;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinCommunicator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AppLovinCommunicator f13359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f13360f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f13361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f13362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t4 f13363c = new t4();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MessagingServiceImpl f13364d = new MessagingServiceImpl();

    public static AppLovinCommunicator getInstance() {
        return getInstance(k.o());
    }

    public void a(k kVar) {
        this.f13361a = kVar;
        this.f13362b = kVar.O();
        a("Attached SDK instance: " + kVar + "...");
    }

    public AppLovinCommunicatorMessagingService getMessagingService() {
        return this.f13364d;
    }

    public boolean hasSubscriber(String str) {
        return this.f13363c.a(str);
    }

    public boolean respondsToTopic(String str) {
        return this.f13361a.u().a(str);
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        subscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    public String toString() {
        return "AppLovinCommunicator{sdk=" + this.f13361a + '}';
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String str) {
        unsubscribe(appLovinCommunicatorSubscriber, Collections.singletonList(str));
    }

    @Deprecated
    public static AppLovinCommunicator getInstance(Context context) {
        synchronized (f13360f) {
            try {
                if (f13359e == null) {
                    f13359e = new AppLovinCommunicator();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13359e;
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            if (this.f13363c.a(appLovinCommunicatorSubscriber, str)) {
                this.f13364d.maybeSendStickyMessages(str);
            } else {
                a("Unable to subscribe " + appLovinCommunicatorSubscriber + " to topic: " + str);
            }
        }
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String str : list) {
            a("Unsubscribing " + appLovinCommunicatorSubscriber + " from topic: " + str);
            this.f13363c.b(appLovinCommunicatorSubscriber, str);
        }
    }

    private void a(String str) {
        if (this.f13362b == null || !o.a()) {
            return;
        }
        this.f13362b.a("AppLovinCommunicator", str);
    }
}
