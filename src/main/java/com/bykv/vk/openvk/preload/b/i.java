package com.bykv.vk.openvk.preload.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f16911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<h> f16913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f16914d;

    public static final class a extends Exception {
        public a(Throwable th) {
            super(th);
        }
    }

    public i(List<h> list, int i7, e eVar, d dVar) {
        this.f16913c = list;
        this.f16912b = i7;
        this.f16911a = eVar;
        this.f16914d = dVar;
    }

    private d c(Class cls) {
        d dVar = this.f16914d;
        while (dVar != null && dVar.getClass() != cls) {
            dVar = dVar.f16893a;
        }
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Object obj) throws Exception {
        d dVar = this.f16914d;
        if (dVar != null) {
            dVar.f16895c = obj;
            dVar.e();
        }
        if (this.f16912b >= this.f16913c.size()) {
            return obj;
        }
        h hVar = this.f16913c.get(this.f16912b);
        Class<? extends d> cls = hVar.f16905a;
        d dVar2 = (d) this.f16911a.a(cls);
        if (dVar2 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
        }
        com.bykv.vk.openvk.preload.b.b.a aVarA = hVar.a();
        i iVar = new i(this.f16913c, this.f16912b + 1, this.f16911a, dVar2);
        dVar2.a(iVar, this.f16914d, obj, aVarA, hVar.b());
        dVar2.c();
        try {
            Object objA = dVar2.a(iVar, obj);
            dVar2.d();
            return objA;
        } catch (a e2) {
            dVar2.c(e2.getCause());
            throw e2;
        } catch (Throwable th) {
            dVar2.b(th);
            throw new a(th);
        }
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object b(Class cls) {
        d dVarC = c(cls);
        if (dVarC != null) {
            return dVarC.f16895c;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Class cls) {
        d dVarC = c(cls);
        if (dVarC != null) {
            return dVarC.f16894b;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }
}
