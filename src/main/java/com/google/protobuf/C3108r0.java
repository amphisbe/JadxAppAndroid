package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3108r0 implements Y0 {
    private static final C3108r0 instance = new C3108r0();

    private C3108r0() {
    }

    public static C3108r0 getInstance() {
        return instance;
    }

    @Override // com.google.protobuf.Y0
    public boolean isSupported(Class<?> cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }

    @Override // com.google.protobuf.Y0
    public X0 messageInfoFor(Class<?> cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (X0) GeneratedMessageLite.getDefaultInstance(cls.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
        }
    }
}
