package com.mbridge.msdk.dycreator.bus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class PendingPost {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<PendingPost> f24925d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f24926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Subscription f24927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    PendingPost f24928c;

    private PendingPost(Object obj, Subscription subscription) {
        this.f24926a = obj;
        this.f24927b = subscription;
    }

    public static PendingPost a(Subscription subscription, Object obj) {
        List<PendingPost> list = f24925d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new PendingPost(obj, subscription);
                }
                PendingPost pendingPostRemove = list.remove(size - 1);
                pendingPostRemove.f24926a = obj;
                pendingPostRemove.f24927b = subscription;
                pendingPostRemove.f24928c = null;
                return pendingPostRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(PendingPost pendingPost) {
        pendingPost.f24926a = null;
        pendingPost.f24927b = null;
        pendingPost.f24928c = null;
        List<PendingPost> list = f24925d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(pendingPost);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
