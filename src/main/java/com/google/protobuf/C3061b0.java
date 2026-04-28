package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3061b0 {
    private static final Y LITE_SCHEMA = new C3057a0();
    private static final Y FULL_SCHEMA = loadSchemaForFullRuntime();

    public static Y full() {
        Y y10 = FULL_SCHEMA;
        if (y10 != null) {
            return y10;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static Y lite() {
        return LITE_SCHEMA;
    }

    private static Y loadSchemaForFullRuntime() {
        try {
            return (Y) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
