package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class k<T> extends r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<T> f16701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.h<T> f16702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.d f16703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.a.c.a<T> f16704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f16705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r<T> f16706f;

    public final class a {
        private a(byte b8) {
        }

        public /* synthetic */ a() {
            this((byte) 0);
        }
    }

    public k(o<T> oVar, com.bykv.vk.openvk.preload.a.h<T> hVar, com.bykv.vk.openvk.preload.a.d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar, s sVar) {
        new a();
        this.f16701a = oVar;
        this.f16702b = hVar;
        this.f16703c = dVar;
        this.f16704d = aVar;
        this.f16705e = sVar;
    }

    private r<T> b() {
        r<T> rVar = this.f16706f;
        if (rVar != null) {
            return rVar;
        }
        r<T> rVarA = this.f16703c.a(this.f16705e, this.f16704d);
        this.f16706f = rVarA;
        return rVarA;
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
        if (this.f16702b == null) {
            return b().a(aVar);
        }
        if (com.bykv.vk.openvk.preload.geckox.h.a.a(aVar) instanceof com.bykv.vk.openvk.preload.a.k) {
            return null;
        }
        com.bykv.vk.openvk.preload.a.h<T> hVar = this.f16702b;
        this.f16704d.b();
        return hVar.a();
    }

    @Override // com.bykv.vk.openvk.preload.a.r
    public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t10) throws IOException {
        o<T> oVar = this.f16701a;
        if (oVar == null) {
            b().a(cVar, t10);
        } else if (t10 == null) {
            cVar.h();
        } else {
            this.f16704d.b();
            com.bykv.vk.openvk.preload.geckox.h.a.a(oVar.a(), cVar);
        }
    }
}
