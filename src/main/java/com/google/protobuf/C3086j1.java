package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3086j1 extends AbstractC3110s {
    private final ByteBuffer buffer;

    public C3086j1(ByteBuffer byteBuffer) {
        Internal.checkNotNull(byteBuffer, "buffer");
        this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private ByteBuffer slice(int i7, int i9) {
        if (i7 < this.buffer.position() || i9 > this.buffer.limit() || i7 > i9) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        ByteBuffer byteBufferSlice = this.buffer.slice();
        C0.position(byteBufferSlice, i7 - this.buffer.position());
        C0.limit(byteBufferSlice, i9 - this.buffer.position());
        return byteBufferSlice;
    }

    private Object writeReplace() {
        return ByteString.copyFrom(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i7) {
        try {
            return this.buffer.get(i7);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e10) {
            throw new ArrayIndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i7, int i9, int i10) {
        ByteBuffer byteBufferSlice = this.buffer.slice();
        C0.position(byteBufferSlice, i7);
        byteBufferSlice.get(bArr, i9, i10);
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        if (size() != byteString.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        return obj instanceof C3086j1 ? this.buffer.equals(((C3086j1) obj).buffer) : obj instanceof C3127x1 ? obj.equals(this) : this.buffer.equals(byteString.asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.AbstractC3110s
    public boolean equalsRange(ByteString byteString, int i7, int i9) {
        return substring(0, i9).equals(byteString.substring(i7, i9 + i7));
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i7) {
        return byteAt(i7);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        return p2.isValidUtf8(this.buffer);
    }

    @Override // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
        return CodedInputStream.newInstance(this.buffer, true);
    }

    @Override // com.google.protobuf.ByteString
    public InputStream newInput() {
        return new C3083i1(this);
    }

    @Override // com.google.protobuf.ByteString
    public int partialHash(int i7, int i9, int i10) {
        for (int i11 = i9; i11 < i9 + i10; i11++) {
            i7 = (i7 * 31) + this.buffer.get(i11);
        }
        return i7;
    }

    @Override // com.google.protobuf.ByteString
    public int partialIsValidUtf8(int i7, int i9, int i10) {
        return p2.partialIsValidUtf8(i7, this.buffer, i9, i10 + i9);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.protobuf.ByteString
    public ByteString substring(int i7, int i9) {
        try {
            return new C3086j1(slice(i7, i9));
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw e2;
        } catch (IndexOutOfBoundsException e10) {
            throw new ArrayIndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        byte[] byteArray;
        int length;
        int iPosition;
        if (this.buffer.hasArray()) {
            byteArray = this.buffer.array();
            iPosition = this.buffer.position() + this.buffer.arrayOffset();
            length = this.buffer.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            iPosition = 0;
        }
        return new String(byteArray, iPosition, length, charset);
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i7, int i9) throws IOException {
        if (!this.buffer.hasArray()) {
            C3087k.write(slice(i7, i9 + i7), outputStream);
            return;
        }
        outputStream.write(this.buffer.array(), this.buffer.position() + this.buffer.arrayOffset() + i7, i9);
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(ByteOutput byteOutput) throws IOException {
        byteOutput.writeLazy(this.buffer.slice());
    }
}
