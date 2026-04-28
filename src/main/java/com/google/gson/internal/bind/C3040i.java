package com.google.gson.internal.bind;

import g7.C3517a;
import g7.C3519c;
import g7.EnumC3518b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: renamed from: com.google.gson.internal.bind.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3040i extends com.google.gson.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3049s f20594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3049s f20595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c7.m f20596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MapTypeAdapterFactory f20597d;

    public C3040i(MapTypeAdapterFactory mapTypeAdapterFactory, com.google.gson.o oVar, Type type, com.google.gson.H h9, Type type2, com.google.gson.H h10, c7.m mVar) {
        this.f20597d = mapTypeAdapterFactory;
        this.f20594a = new C3049s(oVar, h9, type);
        this.f20595b = new C3049s(oVar, h10, type2);
        this.f20596c = mVar;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) {
        EnumC3518b enumC3518bZ = c3517a.Z();
        if (enumC3518bZ == EnumC3518b.f32370i) {
            c3517a.U();
            return null;
        }
        Map map = (Map) this.f20596c.construct();
        if (enumC3518bZ == EnumC3518b.f32362a) {
            c3517a.d();
            while (c3517a.u()) {
                c3517a.d();
                Object obj = ((com.google.gson.H) this.f20594a.f20629c).read(c3517a);
                if (map.put(obj, ((com.google.gson.H) this.f20595b.f20629c).read(c3517a)) != null) {
                    throw new com.google.gson.y(com.mbridge.msdk.video.bt.component.e.g(obj, "duplicate key: "));
                }
                c3517a.m();
            }
            c3517a.m();
        } else {
            c3517a.h();
            while (c3517a.u()) {
                Rb.c.f7083b.getClass();
                Rb.c.P(c3517a);
                Object obj2 = ((com.google.gson.H) this.f20594a.f20629c).read(c3517a);
                if (map.put(obj2, ((com.google.gson.H) this.f20595b.f20629c).read(c3517a)) != null) {
                    throw new com.google.gson.y(com.mbridge.msdk.video.bt.component.e.g(obj2, "duplicate key: "));
                }
            }
            c3517a.n();
        }
        return map;
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            c3519c.q();
            return;
        }
        this.f20597d.getClass();
        C3049s c3049s = this.f20595b;
        c3519c.k();
        for (Map.Entry entry : map.entrySet()) {
            c3519c.o(String.valueOf(entry.getKey()));
            c3049s.write(c3519c, entry.getValue());
        }
        c3519c.n();
    }
}
