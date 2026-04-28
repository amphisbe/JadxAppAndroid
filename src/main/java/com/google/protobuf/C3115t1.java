package com.google.protobuf;

import com.google.protobuf.ByteString;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3115t1 extends AbstractC3096n {
    ByteString.ByteIterator current = nextPiece();
    final C3121v1 pieces;
    final /* synthetic */ C3127x1 this$0;

    public C3115t1(C3127x1 c3127x1) {
        this.this$0 = c3127x1;
        this.pieces = new C3121v1(c3127x1, null);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$ByteIterator] */
    private ByteString.ByteIterator nextPiece() {
        if (this.pieces.hasNext()) {
            return this.pieces.next().iterator2();
        }
        return null;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.current != null;
    }

    @Override // com.google.protobuf.ByteString.ByteIterator
    public byte nextByte() {
        ByteString.ByteIterator byteIterator = this.current;
        if (byteIterator == null) {
            throw new NoSuchElementException();
        }
        byte bNextByte = byteIterator.nextByte();
        if (!this.current.hasNext()) {
            this.current = nextPiece();
        }
        return bNextByte;
    }
}
