package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f15959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppLovinSdk.SdkInitializationListener f15960c;

    public /* synthetic */ w(k kVar, AppLovinSdk.SdkInitializationListener sdkInitializationListener, int i7) {
        this.f15958a = i7;
        this.f15959b = kVar;
        this.f15960c = sdkInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15958a) {
            case 0:
                this.f15959b.a(this.f15960c);
                break;
            default:
                this.f15959b.b(this.f15960c);
                break;
        }
    }
}
