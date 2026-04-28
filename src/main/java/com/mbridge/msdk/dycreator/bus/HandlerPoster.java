package com.mbridge.msdk.dycreator.bus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
final class HandlerPoster extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f24921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f24923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24924d;

    public HandlerPoster(EventBus eventBus, Looper looper, int i7) {
        super(looper);
        this.f24923c = eventBus;
        this.f24922b = i7;
        this.f24921a = new PendingPostQueue();
    }

    public void a(Subscription subscription, Object obj) {
        PendingPost pendingPostA = PendingPost.a(subscription, obj);
        synchronized (this) {
            try {
                this.f24921a.a(pendingPostA);
                if (!this.f24924d) {
                    this.f24924d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost pendingPostA = this.f24921a.a();
                if (pendingPostA == null) {
                    synchronized (this) {
                        pendingPostA = this.f24921a.a();
                        if (pendingPostA == null) {
                            this.f24924d = false;
                            return;
                        }
                    }
                }
                this.f24923c.a(pendingPostA);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f24922b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f24924d = true;
        } catch (Throwable th) {
            this.f24924d = false;
            throw th;
        }
    }
}
