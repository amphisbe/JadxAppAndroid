package com.applovin.impl.sdk.ad;

import com.applovin.impl.v4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements L.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15600b;

    public /* synthetic */ d(Object obj, int i7) {
        this.f15599a = i7;
        this.f15600b = obj;
    }

    @Override // L.a
    public final void accept(Object obj) {
        switch (this.f15599a) {
            case 0:
                ((a) this.f15600b).t((v4) obj);
                break;
            default:
                b.a((String) this.f15600b, (v4) obj);
                break;
        }
    }
}
