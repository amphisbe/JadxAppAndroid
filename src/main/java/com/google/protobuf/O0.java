package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class O0 implements Y0 {
    @Override // com.google.protobuf.Y0
    public boolean isSupported(Class<?> cls) {
        return false;
    }

    @Override // com.google.protobuf.Y0
    public X0 messageInfoFor(Class<?> cls) {
        throw new IllegalStateException("This should never be called.");
    }
}
