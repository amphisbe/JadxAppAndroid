package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: renamed from: com.google.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3102p extends C3113t {
    private static final long serialVersionUID = 1;
    private final int bytesLength;
    private final int bytesOffset;

    public C3102p(byte[] bArr, int i7, int i9) {
        super(bArr);
        ByteString.checkRange(i7, i7 + i9, bArr.length);
        this.bytesOffset = i7;
        this.bytesLength = i9;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.C3113t, com.google.protobuf.ByteString
    public byte byteAt(int i7) {
        ByteString.checkIndex(i7, size());
        return this.bytes[this.bytesOffset + i7];
    }

    @Override // com.google.protobuf.C3113t, com.google.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i7, int i9, int i10) {
        System.arraycopy(this.bytes, getOffsetIntoBytes() + i7, bArr, i9, i10);
    }

    @Override // com.google.protobuf.C3113t
    public int getOffsetIntoBytes() {
        return this.bytesOffset;
    }

    @Override // com.google.protobuf.C3113t, com.google.protobuf.ByteString
    public byte internalByteAt(int i7) {
        return this.bytes[this.bytesOffset + i7];
    }

    @Override // com.google.protobuf.C3113t, com.google.protobuf.ByteString
    public int size() {
        return this.bytesLength;
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }
}
