package com.applovin.impl.mediation;

import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.d;
import com.applovin.impl.mediation.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f15041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.InterfaceC0025a f15042d;

    public /* synthetic */ m(a.InterfaceC0025a interfaceC0025a, int i7, String str, int i9) {
        this.f15039a = i9;
        this.f15042d = interfaceC0025a;
        this.f15040b = i7;
        this.f15041c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15039a) {
            case 0:
                ((d.b) this.f15042d).a(this.f15040b, this.f15041c);
                break;
            default:
                ((e.b) this.f15042d).a(this.f15040b, this.f15041c);
                break;
        }
    }
}
