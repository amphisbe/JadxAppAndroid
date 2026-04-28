package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes3.dex */
class AsyncPoster implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PendingPostQueue f24898a = new PendingPostQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventBus f24899b;

    public AsyncPoster(EventBus eventBus) {
        this.f24899b = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        this.f24898a.a(PendingPost.a(subscription, obj));
        EventBus.f24903n.execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostA = this.f24898a.a();
        if (pendingPostA == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f24899b.a(pendingPostA);
    }
}
