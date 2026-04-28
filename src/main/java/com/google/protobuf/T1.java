package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class T1 implements U1 {
    final /* synthetic */ byte[] val$input;

    public T1(byte[] bArr) {
        this.val$input = bArr;
    }

    @Override // com.google.protobuf.U1
    public byte byteAt(int i7) {
        return this.val$input[i7];
    }

    @Override // com.google.protobuf.U1
    public int size() {
        return this.val$input.length;
    }
}
