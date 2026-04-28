package com.applovin.impl;

import com.applovin.impl.b2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13386c;

    public /* synthetic */ D(int i7, int i9, Object obj) {
        this.f13384a = i9;
        this.f13386c = obj;
        this.f13385b = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13384a) {
            case 0:
                ((b2.b) this.f13386c).a(this.f13385b);
                break;
            default:
                ((h2) this.f13386c).a(this.f13385b);
                break;
        }
    }
}
