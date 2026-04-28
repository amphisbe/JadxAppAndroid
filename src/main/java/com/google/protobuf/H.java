package com.google.protobuf;

import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class H extends F {
    private final ByteOutput out;

    public H(ByteOutput byteOutput, int i7) {
        super(i7);
        if (byteOutput == null) {
            throw new NullPointerException("out");
        }
        this.out = byteOutput;
    }

    private void doFlush() throws IOException {
        this.out.write(this.buffer, 0, this.position);
        this.position = 0;
    }

    private void flushIfNotAvailable(int i7) throws IOException {
        if (this.limit - this.position < i7) {
            doFlush();
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void flush() throws IOException {
        if (this.position > 0) {
            doFlush();
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void write(byte b8) throws IOException {
        if (this.position == this.limit) {
            doFlush();
        }
        buffer(b8);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeBool(int i7, boolean z3) throws IOException {
        flushIfNotAvailable(11);
        bufferTag(i7, 0);
        buffer(z3 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeByteArray(int i7, byte[] bArr) throws IOException {
        writeByteArray(i7, bArr, 0, bArr.length);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeByteArrayNoTag(byte[] bArr, int i7, int i9) throws IOException {
        writeUInt32NoTag(i9);
        write(bArr, i7, i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
        writeTag(i7, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeBytes(int i7, ByteString byteString) throws IOException {
        writeTag(i7, 2);
        writeBytesNoTag(byteString);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeBytesNoTag(ByteString byteString) throws IOException {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed32(int i7, int i9) throws IOException {
        flushIfNotAvailable(14);
        bufferTag(i7, 5);
        bufferFixed32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed32NoTag(int i7) throws IOException {
        flushIfNotAvailable(4);
        bufferFixed32NoTag(i7);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed64(int i7, long j) throws IOException {
        flushIfNotAvailable(18);
        bufferTag(i7, 1);
        bufferFixed64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed64NoTag(long j) throws IOException {
        flushIfNotAvailable(8);
        bufferFixed64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeInt32(int i7, int i9) throws IOException {
        flushIfNotAvailable(20);
        bufferTag(i7, 0);
        bufferInt32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeInt32NoTag(int i7) throws IOException {
        if (i7 >= 0) {
            writeUInt32NoTag(i7);
        } else {
            writeUInt64NoTag(i7);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(byte[] bArr, int i7, int i9) throws IOException {
        flush();
        this.out.writeLazy(bArr, i7, i9);
        this.totalBytesWritten += i9;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeMessage(int i7, MessageLite messageLite) throws IOException {
        writeTag(i7, 2);
        writeMessageNoTag(messageLite);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeMessageNoTag(MessageLite messageLite) throws IOException {
        writeUInt32NoTag(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i7);
        writeMessage(3, messageLite);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        C0.clear(byteBufferDuplicate);
        write(byteBufferDuplicate);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i7);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeString(int i7, String str) throws IOException {
        writeTag(i7, 2);
        writeStringNoTag(str);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeStringNoTag(String str) throws IOException {
        int length = str.length() * 3;
        int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
        int i7 = iComputeUInt32SizeNoTag + length;
        int i9 = this.limit;
        if (i7 > i9) {
            byte[] bArr = new byte[length];
            int iEncode = p2.encode(str, bArr, 0, length);
            writeUInt32NoTag(iEncode);
            writeLazy(bArr, 0, iEncode);
            return;
        }
        if (i7 > i9 - this.position) {
            doFlush();
        }
        int i10 = this.position;
        try {
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                int i11 = i10 + iComputeUInt32SizeNoTag2;
                this.position = i11;
                int iEncode2 = p2.encode(str, this.buffer, i11, this.limit - i11);
                this.position = i10;
                int i12 = (iEncode2 - i10) - iComputeUInt32SizeNoTag2;
                bufferUInt32NoTag(i12);
                this.position = iEncode2;
                this.totalBytesWritten += i12;
            } else {
                int iEncodedLength = p2.encodedLength(str);
                bufferUInt32NoTag(iEncodedLength);
                this.position = p2.encode(str, this.buffer, this.position, iEncodedLength);
                this.totalBytesWritten += iEncodedLength;
            }
        } catch (n2 e2) {
            this.totalBytesWritten -= this.position - i10;
            this.position = i10;
            inefficientWriteStringNoTag(str, e2);
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(e10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeTag(int i7, int i9) throws IOException {
        writeUInt32NoTag(WireFormat.makeTag(i7, i9));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt32(int i7, int i9) throws IOException {
        flushIfNotAvailable(20);
        bufferTag(i7, 0);
        bufferUInt32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt32NoTag(int i7) throws IOException {
        flushIfNotAvailable(5);
        bufferUInt32NoTag(i7);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt64(int i7, long j) throws IOException {
        flushIfNotAvailable(20);
        bufferTag(i7, 0);
        bufferUInt64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt64NoTag(long j) throws IOException {
        flushIfNotAvailable(10);
        bufferUInt64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeByteArray(int i7, byte[] bArr, int i9, int i10) throws IOException {
        writeTag(i7, 2);
        writeByteArrayNoTag(bArr, i9, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeMessage(int i7, MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        writeTag(i7, 2);
        writeMessageNoTag(messageLite, interfaceC3130y1);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeMessageNoTag(MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(interfaceC3130y1));
        interfaceC3130y1.writeTo(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void write(byte[] bArr, int i7, int i9) throws IOException {
        flush();
        this.out.write(bArr, i7, i9);
        this.totalBytesWritten += i9;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(ByteBuffer byteBuffer) throws IOException {
        flush();
        int iRemaining = byteBuffer.remaining();
        this.out.writeLazy(byteBuffer);
        this.totalBytesWritten += iRemaining;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void write(ByteBuffer byteBuffer) throws IOException {
        flush();
        int iRemaining = byteBuffer.remaining();
        this.out.write(byteBuffer);
        this.totalBytesWritten += iRemaining;
    }
}
