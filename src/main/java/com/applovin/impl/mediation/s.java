package com.applovin.impl.mediation;

import android.os.Bundle;
import com.applovin.impl.mediation.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h.b f15060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f15061c;

    public /* synthetic */ s(h.b bVar, Bundle bundle, int i7) {
        this.f15059a = i7;
        this.f15060b = bVar;
        this.f15061c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15059a) {
            case 0:
                this.f15060b.j(this.f15061c);
                break;
            case 1:
                this.f15060b.e(this.f15061c);
                break;
            case 2:
                this.f15060b.i(this.f15061c);
                break;
            case 3:
                this.f15060b.a(this.f15061c);
                break;
            case 4:
                this.f15060b.f(this.f15061c);
                break;
            case 5:
                this.f15060b.g(this.f15061c);
                break;
            case 6:
                this.f15060b.h(this.f15061c);
                break;
            case 7:
                this.f15060b.d(this.f15061c);
                break;
            case 8:
                this.f15060b.c(this.f15061c);
                break;
            default:
                this.f15060b.b(this.f15061c);
                break;
        }
    }
}
