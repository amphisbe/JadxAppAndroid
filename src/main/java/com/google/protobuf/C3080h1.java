package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3080h1 {
    private static final InterfaceC3074f1 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final InterfaceC3074f1 LITE_SCHEMA = new C3077g1();

    public static InterfaceC3074f1 full() {
        return FULL_SCHEMA;
    }

    public static InterfaceC3074f1 lite() {
        return LITE_SCHEMA;
    }

    private static InterfaceC3074f1 loadSchemaForFullRuntime() {
        try {
            return (InterfaceC3074f1) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
