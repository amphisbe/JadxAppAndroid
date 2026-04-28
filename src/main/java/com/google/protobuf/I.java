package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class I extends G {
    private final ByteBuffer byteBuffer;
    private int initialPosition;

    public I(ByteBuffer byteBuffer) {
        super(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
        this.byteBuffer = byteBuffer;
        this.initialPosition = byteBuffer.position();
    }

    @Override // com.google.protobuf.G, com.google.protobuf.CodedOutputStream
    public void flush() {
        C0.position(this.byteBuffer, getTotalBytesWritten() + this.initialPosition);
    }
}
