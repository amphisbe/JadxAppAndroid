package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
final class BackgroundPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f24900a = new PendingPostQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f24901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f24902c;

    public BackgroundPoster(EventBus eventBus) {
        this.f24902c = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            try {
                this.f24900a.a(pendingPostA);
                if (!this.f24901b) {
                    this.f24901b = true;
                    EventBus.f24903n.execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA;
        while (true) {
            try {
                try {
                    pendingPostA = this.f24900a.a(1000);
                } catch (InterruptedException e2) {
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e2);
                    this.f24901b = false;
                    return;
                }
            } catch (Throwable th) {
                this.f24901b = false;
                throw th;
            }
            if (pendingPostA == null) {
                synchronized (this) {
                    pendingPostA = this.f24900a.a();
                    if (pendingPostA == null) {
                        this.f24901b = false;
                        this.f24901b = false;
                        return;
                    }
                    this.f24901b = false;
                    throw th;
                }
            }
            this.f24902c.a(pendingPostA);
        }
    }
}
