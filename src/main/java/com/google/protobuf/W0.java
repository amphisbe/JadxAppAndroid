package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class W0 {
    private static final U0 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final U0 LITE_SCHEMA = new V0();

    public static U0 full() {
        return FULL_SCHEMA;
    }

    public static U0 lite() {
        return LITE_SCHEMA;
    }

    private static U0 loadSchemaForFullRuntime() {
        try {
            return (U0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
