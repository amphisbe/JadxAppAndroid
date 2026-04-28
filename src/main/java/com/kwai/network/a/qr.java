package com.kwai.network.a;

import com.kwai.network.a.c0;

/* JADX INFO: loaded from: classes3.dex */
public final class qr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ mr f23146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0.c f23147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v5 f23148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0.b.a f23149d;

    public qr(mr mrVar, c0.c cVar, v5 v5Var, c0.b.a aVar) {
        this.f23146a = mrVar;
        this.f23147b = cVar;
        this.f23148c = v5Var;
        this.f23149d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0.b<T> bVar = this.f23146a.f22761b;
        if (bVar != 0) {
            c0.c cVar = this.f23147b;
            RuntimeException runtimeException = new RuntimeException("商业化业务后台服务返回错误 message: " + this.f23148c.f23468b);
            c0.b.a aVar = this.f23149d;
            v5 v5Var = this.f23148c;
            aVar.f21849a = v5Var.f23469c;
            aVar.f21850b = v5Var.f23468b;
            bVar.a(cVar, (Exception) runtimeException, aVar);
        }
    }
}
