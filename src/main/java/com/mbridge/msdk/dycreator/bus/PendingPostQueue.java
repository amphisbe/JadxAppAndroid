package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes3.dex */
final class PendingPostQueue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PendingPost f24929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PendingPost f24930b;

    public synchronized void a(PendingPost pendingPost) {
        try {
            if (pendingPost == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            PendingPost pendingPost2 = this.f24930b;
            if (pendingPost2 != null) {
                pendingPost2.f24928c = pendingPost;
                this.f24930b = pendingPost;
            } else {
                if (this.f24929a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f24930b = pendingPost;
                this.f24929a = pendingPost;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized PendingPost a() {
        PendingPost pendingPost;
        pendingPost = this.f24929a;
        if (pendingPost != null) {
            PendingPost pendingPost2 = pendingPost.f24928c;
            this.f24929a = pendingPost2;
            if (pendingPost2 == null) {
                this.f24930b = null;
            }
        }
        return pendingPost;
    }

    public synchronized PendingPost a(int i7) throws InterruptedException {
        try {
            if (this.f24929a == null) {
                wait(i7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a();
    }
}
