package com.kwai.network.a;

import com.kwai.network.a.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class or implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mr f22960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0.c f22961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.b.a f22962c;

    public or(mr mrVar, c0.c cVar, c0.b.a aVar) {
        this.f22960a = mrVar;
        this.f22961b = cVar;
        this.f22962c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0.b<T> bVar = this.f22960a.f22761b;
        if (bVar != 0) {
            bVar.a(this.f22961b, (Exception) new RuntimeException("response is null"), this.f22962c);
        }
    }
}
