package com.android.billingclient.api;

/* JADX INFO: loaded from: classes.dex */
public final class PendingPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12641a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12643b;

        public PendingPurchasesParams build() {
            if (this.f12642a) {
                return new PendingPurchasesParams(this.f12643b);
            }
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        }

        public Builder enableOneTimeProducts() {
            this.f12642a = true;
            return this;
        }

        public Builder enablePrepaidPlans() {
            this.f12643b = true;
            return this;
        }
    }

    public PendingPurchasesParams(boolean z3) {
        this.f12641a = z3;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
