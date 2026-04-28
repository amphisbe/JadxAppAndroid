package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes3.dex */
final class Subscription {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f24937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final SubscriberMethod f24938b;

    public Subscription(Object obj, SubscriberMethod subscriberMethod) {
        this.f24937a = obj;
        this.f24938b = subscriberMethod;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.f24937a == subscription.f24937a && this.f24938b.equals(subscription.f24938b);
    }

    public int hashCode() {
        return this.f24938b.f24934d.hashCode() + this.f24937a.hashCode();
    }
}
