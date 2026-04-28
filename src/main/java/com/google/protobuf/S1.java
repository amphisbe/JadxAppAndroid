package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class S1 implements U1 {
    final /* synthetic */ ByteString val$input;

    public S1(ByteString byteString) {
        this.val$input = byteString;
    }

    @Override // com.google.protobuf.U1
    public byte byteAt(int i7) {
        return this.val$input.byteAt(i7);
    }

    @Override // com.google.protobuf.U1
    public int size() {
        return this.val$input.size();
    }
}
