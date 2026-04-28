package com.kwai.network.a;

import com.kwai.network.a.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class rr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mr f23219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f23220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.c f23221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0.b.a f23222d;

    public rr(mr mrVar, Exception exc, c0.c cVar, c0.b.a aVar) {
        this.f23219a = mrVar;
        this.f23220b = exc;
        this.f23221c = cVar;
        this.f23222d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc.a("NetworkService", this.f23220b.getMessage(), this.f23220b);
        this.f23219a.f22761b.a(this.f23221c, (Exception) new RuntimeException("Json.fromJson error", this.f23220b), this.f23222d);
    }
}
