package com.google.protobuf;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class L extends CodedOutputStream {
    private final long address;
    private final ByteBuffer buffer;
    private final long initialPosition;
    private final long limit;
    private final long oneVarintLimit;
    private final ByteBuffer originalBuffer;
    private long position;

    public L(ByteBuffer byteBuffer) {
        super();
        this.originalBuffer = byteBuffer;
        this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        long jAddressOffset = j2.addressOffset(byteBuffer);
        this.address = jAddressOffset;
        long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
        this.initialPosition = jPosition;
        long jLimit = jAddressOffset + ((long) byteBuffer.limit());
        this.limit = jLimit;
        this.oneVarintLimit = jLimit - 10;
        this.position = jPosition;
    }

    private int bufferPos(long j) {
        return (int) (j - this.address);
    }

    public static boolean isSupported() {
        return j2.hasUnsafeByteBufferOperations();
    }

    private void repositionBuffer(long j) {
        C0.position(this.buffer, bufferPos(j));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void flush() {
        C0.position(this.originalBuffer, bufferPos(this.position));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public int getTotalBytesWritten() {
        return (int) (this.position - this.initialPosition);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public int spaceLeft() {
        return (int) (this.limit - this.position);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void write(byte b8) throws IOException {
        long j = this.position;
        if (j >= this.limit) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), 1));
        }
        this.position = 1 + j;
        j2.putByte(j, b8);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeBool(int i7, boolean z3) throws IOException {
        writeTag(i7, 0);
        write(z3 ? (byte) 1 : (byte) 0);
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
        writeTag(i7, 5);
        writeFixed32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed32NoTag(int i7) throws IOException {
        this.buffer.putInt(bufferPos(this.position), i7);
        this.position += 4;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed64(int i7, long j) throws IOException {
        writeTag(i7, 1);
        writeFixed64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeFixed64NoTag(long j) throws IOException {
        this.buffer.putLong(bufferPos(this.position), j);
        this.position += 8;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeInt32(int i7, int i9) throws IOException {
        writeTag(i7, 0);
        writeInt32NoTag(i9);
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
        write(bArr, i7, i9);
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
        long j = this.position;
        try {
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                int iBufferPos = bufferPos(this.position) + iComputeUInt32SizeNoTag2;
                C0.position(this.buffer, iBufferPos);
                p2.encodeUtf8(str, this.buffer);
                int iPosition = this.buffer.position() - iBufferPos;
                writeUInt32NoTag(iPosition);
                this.position += (long) iPosition;
            } else {
                int iEncodedLength = p2.encodedLength(str);
                writeUInt32NoTag(iEncodedLength);
                repositionBuffer(this.position);
                p2.encodeUtf8(str, this.buffer);
                this.position += (long) iEncodedLength;
            }
        } catch (n2 e2) {
            this.position = j;
            repositionBuffer(j);
            inefficientWriteStringNoTag(str, e2);
        } catch (IllegalArgumentException e10) {
            throw new CodedOutputStream.OutOfSpaceException(e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new CodedOutputStream.OutOfSpaceException(e11);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeTag(int i7, int i9) throws IOException {
        writeUInt32NoTag(WireFormat.makeTag(i7, i9));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt32(int i7, int i9) throws IOException {
        writeTag(i7, 0);
        writeUInt32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt32NoTag(int i7) throws IOException {
        if (this.position <= this.oneVarintLimit) {
            while ((i7 & (-128)) != 0) {
                long j = this.position;
                this.position = j + 1;
                j2.putByte(j, (byte) ((i7 & 127) | 128));
                i7 >>>= 7;
            }
            long j9 = this.position;
            this.position = 1 + j9;
            j2.putByte(j9, (byte) i7);
            return;
        }
        while (true) {
            long j10 = this.position;
            if (j10 >= this.limit) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), 1));
            }
            if ((i7 & (-128)) == 0) {
                this.position = 1 + j10;
                j2.putByte(j10, (byte) i7);
                return;
            } else {
                this.position = j10 + 1;
                j2.putByte(j10, (byte) ((i7 & 127) | 128));
                i7 >>>= 7;
            }
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt64(int i7, long j) throws IOException {
        writeTag(i7, 0);
        writeUInt64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeUInt64NoTag(long j) throws IOException {
        if (this.position <= this.oneVarintLimit) {
            while ((j & (-128)) != 0) {
                long j9 = this.position;
                this.position = j9 + 1;
                j2.putByte(j9, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            long j10 = this.position;
            this.position = 1 + j10;
            j2.putByte(j10, (byte) j);
            return;
        }
        while (true) {
            long j11 = this.position;
            if (j11 >= this.limit) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), 1));
            }
            if ((j & (-128)) == 0) {
                this.position = 1 + j11;
                j2.putByte(j11, (byte) j);
                return;
            } else {
                this.position = j11 + 1;
                j2.putByte(j11, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void writeByteArray(int i7, byte[] bArr, int i9, int i10) throws IOException {
        writeTag(i7, 2);
        writeByteArrayNoTag(bArr, i9, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void writeLazy(ByteBuffer byteBuffer) throws IOException {
        write(byteBuffer);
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
        if (bArr != null && i7 >= 0 && i9 >= 0 && bArr.length - i9 >= i7) {
            long j = i9;
            long j9 = this.limit - j;
            long j10 = this.position;
            if (j9 >= j10) {
                j2.copyMemory(bArr, i7, j10, j);
                this.position += j;
                return;
            }
        }
        if (bArr == null) {
            throw new NullPointerException(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        }
        throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.position), Long.valueOf(this.limit), Integer.valueOf(i9)));
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public void write(ByteBuffer byteBuffer) throws IOException {
        try {
            int iRemaining = byteBuffer.remaining();
            repositionBuffer(this.position);
            this.buffer.put(byteBuffer);
            this.position += (long) iRemaining;
        } catch (BufferOverflowException e2) {
            throw new CodedOutputStream.OutOfSpaceException(e2);
        }
    }
}
