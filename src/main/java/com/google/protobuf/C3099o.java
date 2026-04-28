package com.google.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3099o implements InterfaceC3105q {
    private C3099o() {
    }

    @Override // com.google.protobuf.InterfaceC3105q
    public byte[] copyFrom(byte[] bArr, int i7, int i9) {
        return Arrays.copyOfRange(bArr, i7, i9 + i7);
    }

    public /* synthetic */ C3099o(C3090l c3090l) {
        this();
    }
}
