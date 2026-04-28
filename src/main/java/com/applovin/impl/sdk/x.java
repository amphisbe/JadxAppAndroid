package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f15962b;

    public /* synthetic */ x(int i7, k kVar) {
        this.f15961a = i7;
        this.f15962b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15961a) {
            case 0:
                this.f15962b.I0();
                break;
            case 1:
                this.f15962b.J0();
                break;
            case 2:
                this.f15962b.K0();
                break;
            default:
                this.f15962b.L0();
                break;
        }
    }
}
