package com.kwai.network.a;

import com.kwai.network.a.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class sr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mr f23272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f23273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.c f23274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0.b.a f23275d;

    public sr(mr mrVar, Exception exc, c0.c cVar, c0.b.a aVar) {
        this.f23272a = mrVar;
        this.f23273b = exc;
        this.f23274c = cVar;
        this.f23275d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc.a("NetworkService", this.f23273b.getMessage(), this.f23273b);
        this.f23272a.f22761b.a(this.f23274c, (Exception) new RuntimeException("Json.fromJson error", this.f23273b), this.f23275d);
    }
}
