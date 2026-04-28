package com.bykv.vk.openvk.preload.b;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AtomicLong f16892d = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f16893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IN f16894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    OUT f16895c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.b.b.a f16896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f16897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16898g;

    public abstract Object a(b<OUT> bVar, IN in) throws Throwable;

    public void a(Object... objArr) {
    }

    public final long b() {
        return this.f16898g;
    }

    public final void c() {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f16896e;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f16897f, this);
    }

    public final void d() {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f16896e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f16897f, this);
    }

    public final void e() {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f16896e;
        if (aVar == null) {
            return;
        }
        aVar.b(this.f16897f, this);
    }

    public final OUT f() {
        return this.f16895c;
    }

    public final void a(b bVar, d dVar, IN in, com.bykv.vk.openvk.preload.b.b.a aVar, Object[] objArr) {
        this.f16897f = new m(bVar);
        this.f16893a = dVar;
        this.f16894b = in;
        this.f16896e = aVar;
        if (dVar != null) {
            this.f16898g = dVar.f16898g;
        } else {
            long andIncrement = f16892d.getAndIncrement();
            this.f16898g = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        a(objArr);
    }

    public final void b(Throwable th) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f16896e;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f16897f, this, th);
    }

    public final void c(Throwable th) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f16896e;
        if (aVar == null) {
            return;
        }
        aVar.b(this.f16897f, this, th);
    }

    public final void d(Throwable th) {
        com.bykv.vk.openvk.preload.b.b.a aVar = this.f16896e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f16897f, this, th);
    }
}
