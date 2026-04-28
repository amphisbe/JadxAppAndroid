package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.protobuf.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3104p1 {
    private static final C3104p1 INSTANCE = new C3104p1();
    private final ConcurrentMap<Class<?>, InterfaceC3130y1> schemaCache = new ConcurrentHashMap();
    private final InterfaceC3133z1 schemaFactory = new R0();

    private C3104p1() {
    }

    public static C3104p1 getInstance() {
        return INSTANCE;
    }

    public int getTotalSchemaSize() {
        int schemaSize = 0;
        for (InterfaceC3130y1 interfaceC3130y1 : this.schemaCache.values()) {
            if (interfaceC3130y1 instanceof C3062b1) {
                schemaSize = ((C3062b1) interfaceC3130y1).getSchemaSize() + schemaSize;
            }
        }
        return schemaSize;
    }

    public <T> boolean isInitialized(T t10) {
        return schemaFor(t10).isInitialized(t10);
    }

    public <T> void makeImmutable(T t10) {
        schemaFor(t10).makeImmutable(t10);
    }

    public <T> void mergeFrom(T t10, InterfaceC3112s1 interfaceC3112s1) throws IOException {
        mergeFrom(t10, interfaceC3112s1, ExtensionRegistryLite.getEmptyRegistry());
    }

    public InterfaceC3130y1 registerSchema(Class<?> cls, InterfaceC3130y1 interfaceC3130y1) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(interfaceC3130y1, "schema");
        return this.schemaCache.putIfAbsent(cls, interfaceC3130y1);
    }

    public InterfaceC3130y1 registerSchemaOverride(Class<?> cls, InterfaceC3130y1 interfaceC3130y1) {
        Internal.checkNotNull(cls, "messageType");
        Internal.checkNotNull(interfaceC3130y1, "schema");
        return this.schemaCache.put(cls, interfaceC3130y1);
    }

    public <T> InterfaceC3130y1 schemaFor(Class<T> cls) {
        Internal.checkNotNull(cls, "messageType");
        InterfaceC3130y1 interfaceC3130y1 = this.schemaCache.get(cls);
        if (interfaceC3130y1 != null) {
            return interfaceC3130y1;
        }
        InterfaceC3130y1 interfaceC3130y1CreateSchema = ((R0) this.schemaFactory).createSchema(cls);
        InterfaceC3130y1 interfaceC3130y1RegisterSchema = registerSchema(cls, interfaceC3130y1CreateSchema);
        return interfaceC3130y1RegisterSchema != null ? interfaceC3130y1RegisterSchema : interfaceC3130y1CreateSchema;
    }

    public <T> void writeTo(T t10, A2 a22) throws IOException {
        schemaFor(t10).writeTo(t10, a22);
    }

    public <T> void mergeFrom(T t10, InterfaceC3112s1 interfaceC3112s1, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        schemaFor(t10).mergeFrom(t10, interfaceC3112s1, extensionRegistryLite);
    }

    public <T> InterfaceC3130y1 schemaFor(T t10) {
        return schemaFor((Class) t10.getClass());
    }
}
