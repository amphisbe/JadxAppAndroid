package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3116u implements InterfaceC3105q {
    private C3116u() {
    }

    @Override // com.google.protobuf.InterfaceC3105q
    public byte[] copyFrom(byte[] bArr, int i7, int i9) {
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        return bArr2;
    }

    public /* synthetic */ C3116u(C3090l c3090l) {
        this();
    }
}
