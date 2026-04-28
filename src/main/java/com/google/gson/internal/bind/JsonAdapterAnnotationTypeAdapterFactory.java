package com.google.gson.internal.bind;

import F0.C0455b;
import b7.InterfaceC0980a;
import c7.AbstractC1079d;
import f7.C3471a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements com.google.gson.I {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.I f20520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.gson.I f20521d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0455b f20522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f20523b = new ConcurrentHashMap();

    public static class DummyTypeAdapterFactory implements com.google.gson.I {
        private DummyTypeAdapterFactory() {
        }

        @Override // com.google.gson.I
        public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
            throw new AssertionError("Factory should not be used");
        }

        public /* synthetic */ DummyTypeAdapterFactory(int i7) {
            this();
        }
    }

    static {
        int i7 = 0;
        f20520c = new DummyTypeAdapterFactory(i7);
        f20521d = new DummyTypeAdapterFactory(i7);
    }

    public JsonAdapterAnnotationTypeAdapterFactory(C0455b c0455b) {
        this.f20522a = c0455b;
    }

    public final com.google.gson.H a(C0455b c0455b, com.google.gson.o oVar, C3471a c3471a, InterfaceC0980a interfaceC0980a, boolean z3) {
        com.google.gson.H rVar;
        Object objConstruct = c0455b.f(new C3471a(interfaceC0980a.value())).construct();
        boolean zNullSafe = interfaceC0980a.nullSafe();
        if (objConstruct instanceof com.google.gson.H) {
            rVar = (com.google.gson.H) objConstruct;
        } else if (objConstruct instanceof com.google.gson.I) {
            com.google.gson.I i7 = (com.google.gson.I) objConstruct;
            if (z3) {
                com.google.gson.I i9 = (com.google.gson.I) this.f20523b.putIfAbsent(c3471a.f31913a, i7);
                if (i9 != null) {
                    i7 = i9;
                }
            }
            rVar = i7.create(oVar, c3471a);
        } else {
            if (!(objConstruct instanceof wc.b)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objConstruct.getClass().getName() + " as a @JsonAdapter for " + AbstractC1079d.m(c3471a.f31914b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            rVar = new r(objConstruct instanceof wc.b ? (wc.b) objConstruct : null, oVar, c3471a, z3 ? f20520c : f20521d, zNullSafe);
            zNullSafe = false;
        }
        return (rVar == null || !zNullSafe) ? rVar : rVar.nullSafe();
    }

    @Override // com.google.gson.I
    public final com.google.gson.H create(com.google.gson.o oVar, C3471a c3471a) {
        InterfaceC0980a interfaceC0980a = (InterfaceC0980a) c3471a.f31913a.getAnnotation(InterfaceC0980a.class);
        if (interfaceC0980a == null) {
            return null;
        }
        return a(this.f20522a, oVar, c3471a, interfaceC0980a, true);
    }
}
