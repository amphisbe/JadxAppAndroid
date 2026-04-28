package com.applovin.impl.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f15964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.applovin.impl.sdk.ad.b f15965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f15966d;

    public /* synthetic */ y(m mVar, com.applovin.impl.sdk.ad.b bVar, Context context, int i7) {
        this.f15963a = i7;
        this.f15964b = mVar;
        this.f15965c = bVar;
        this.f15966d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15963a) {
            case 0:
                this.f15964b.a(this.f15965c, this.f15966d);
                break;
            default:
                this.f15964b.b(this.f15965c, this.f15966d);
                break;
        }
    }
}
