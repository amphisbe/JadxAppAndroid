package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class Q0 implements Y0 {
    private Y0[] factories;

    public Q0(Y0... y0Arr) {
        this.factories = y0Arr;
    }

    @Override // com.google.protobuf.Y0
    public boolean isSupported(Class<?> cls) {
        for (Y0 y02 : this.factories) {
            if (y02.isSupported(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.Y0
    public X0 messageInfoFor(Class<?> cls) {
        for (Y0 y02 : this.factories) {
            if (y02.isSupported(cls)) {
                return y02.messageInfoFor(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
