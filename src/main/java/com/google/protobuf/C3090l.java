package com.google.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3090l extends AbstractC3096n {
    private final int limit;
    private int position = 0;
    final /* synthetic */ ByteString this$0;

    public C3090l(ByteString byteString) {
        this.this$0 = byteString;
        this.limit = byteString.size();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.position < this.limit;
    }

    @Override // com.google.protobuf.ByteString.ByteIterator
    public byte nextByte() {
        int i7 = this.position;
        if (i7 >= this.limit) {
            throw new NoSuchElementException();
        }
        this.position = i7 + 1;
        return this.this$0.internalByteAt(i7);
    }
}
