package com.kwai.network.a;

import com.kwai.network.a.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class nr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mr f22871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0.c f22872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0.b.a f22873c;

    public nr(mr mrVar, c0.c cVar, c0.b.a aVar) {
        this.f22871a = mrVar;
        this.f22872b = cVar;
        this.f22873c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0.b<T> bVar = this.f22871a.f22761b;
        if (bVar != 0) {
            bVar.a(this.f22872b, (Object) null, this.f22873c);
        }
    }
}
