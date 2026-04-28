package com.google.protobuf;

import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class G extends CodedOutputStream {
    private final byte[] buffer;
    private final int limit;
    private final int offset;
    private int position;

    public G(byte[] bArr, int i7, int i9) {
        super();
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i10 = i7 + i9;
        if ((i7 | i9 | (bArr.length - i10)) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i9)));
        }
        this.buffer = bArr;
        this.offset = i7;
        this.position = i7;
        this.limit = i10;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public void flush() {
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int getTotalBytesWritten() {
        return this.position - this.offset;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int spaceLeft() {
        return this.limit - this.position;
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte b8) throws IOException {
        try {
            byte[] bArr = this.buffer;
            int i7 = this.position;
            this.position = i7 + 1;
            bArr[i7] = b8;
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBool(int i7, boolean z3) throws IOException {
        writeTag(i7, 0);
        write(z3 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i7, byte[] bArr) throws IOException {
        writeByteArray(i7, bArr, 0, bArr.length);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArrayNoTag(byte[] bArr, int i7, int i9) throws IOException {
        writeUInt32NoTag(i9);
        write(bArr, i7, i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException {
        writeTag(i7, 2);
        writeUInt32NoTag(byteBuffer.capacity());
        writeRawBytes(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytes(int i7, ByteString byteString) throws IOException {
        writeTag(i7, 2);
        writeBytesNoTag(byteString);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeBytesNoTag(ByteString byteString) throws IOException {
        writeUInt32NoTag(byteString.size());
        byteString.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32(int i7, int i9) throws IOException {
        writeTag(i7, 5);
        writeFixed32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed32NoTag(int i7) throws IOException {
        try {
            byte[] bArr = this.buffer;
            int i9 = this.position;
            int i10 = i9 + 1;
            this.position = i10;
            bArr[i9] = (byte) (i7 & 255);
            int i11 = i9 + 2;
            this.position = i11;
            bArr[i10] = (byte) ((i7 >> 8) & 255);
            int i12 = i9 + 3;
            this.position = i12;
            bArr[i11] = (byte) ((i7 >> 16) & 255);
            this.position = i9 + 4;
            bArr[i12] = (byte) ((i7 >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64(int i7, long j) throws IOException {
        writeTag(i7, 1);
        writeFixed64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeFixed64NoTag(long j) throws IOException {
        try {
            byte[] bArr = this.buffer;
            int i7 = this.position;
            int i9 = i7 + 1;
            this.position = i9;
            bArr[i7] = (byte) (((int) j) & 255);
            int i10 = i7 + 2;
            this.position = i10;
            bArr[i9] = (byte) (((int) (j >> 8)) & 255);
            int i11 = i7 + 3;
            this.position = i11;
            bArr[i10] = (byte) (((int) (j >> 16)) & 255);
            int i12 = i7 + 4;
            this.position = i12;
            bArr[i11] = (byte) (((int) (j >> 24)) & 255);
            int i13 = i7 + 5;
            this.position = i13;
            bArr[i12] = (byte) (((int) (j >> 32)) & 255);
            int i14 = i7 + 6;
            this.position = i14;
            bArr[i13] = (byte) (((int) (j >> 40)) & 255);
            int i15 = i7 + 7;
            this.position = i15;
            bArr[i14] = (byte) (((int) (j >> 48)) & 255);
            this.position = i7 + 8;
            bArr[i15] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32(int i7, int i9) throws IOException {
        writeTag(i7, 0);
        writeInt32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeInt32NoTag(int i7) throws IOException {
        if (i7 >= 0) {
            writeUInt32NoTag(i7);
        } else {
            writeUInt64NoTag(i7);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void writeLazy(byte[] bArr, int i7, int i9) throws IOException {
        write(bArr, i7, i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i7, MessageLite messageLite) throws IOException {
        writeTag(i7, 2);
        writeMessageNoTag(messageLite);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
        writeUInt32NoTag(messageLite.getSerializedSize());
        messageLite.writeTo(this);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i7);
        writeMessage(3, messageLite);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.hasArray()) {
            write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        C0.clear(byteBufferDuplicate);
        write(byteBufferDuplicate);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException {
        writeTag(1, 3);
        writeUInt32(2, i7);
        writeBytes(3, byteString);
        writeTag(1, 4);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeString(int i7, String str) throws IOException {
        writeTag(i7, 2);
        writeStringNoTag(str);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeStringNoTag(String str) throws IOException {
        int i7 = this.position;
        try {
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
            int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
            if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                int i9 = i7 + iComputeUInt32SizeNoTag2;
                this.position = i9;
                int iEncode = p2.encode(str, this.buffer, i9, spaceLeft());
                this.position = i7;
                writeUInt32NoTag((iEncode - i7) - iComputeUInt32SizeNoTag2);
                this.position = iEncode;
            } else {
                writeUInt32NoTag(p2.encodedLength(str));
                this.position = p2.encode(str, this.buffer, this.position, spaceLeft());
            }
        } catch (n2 e2) {
            this.position = i7;
            inefficientWriteStringNoTag(str, e2);
        } catch (IndexOutOfBoundsException e10) {
            throw new CodedOutputStream.OutOfSpaceException(e10);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeTag(int i7, int i9) throws IOException {
        writeUInt32NoTag(WireFormat.makeTag(i7, i9));
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32(int i7, int i9) throws IOException {
        writeTag(i7, 0);
        writeUInt32NoTag(i9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt32NoTag(int i7) throws IOException {
        while ((i7 & (-128)) != 0) {
            try {
                byte[] bArr = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                bArr[i9] = (byte) ((i7 & 127) | 128);
                i7 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
            }
        }
        byte[] bArr2 = this.buffer;
        int i10 = this.position;
        this.position = i10 + 1;
        bArr2[i10] = (byte) i7;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64(int i7, long j) throws IOException {
        writeTag(i7, 0);
        writeUInt64NoTag(j);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeUInt64NoTag(long j) throws IOException {
        if (CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS && spaceLeft() >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.buffer;
                int i7 = this.position;
                this.position = i7 + 1;
                j2.putByte(bArr, i7, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.buffer;
            int i9 = this.position;
            this.position = i9 + 1;
            j2.putByte(bArr2, i9, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                byte[] bArr3 = this.buffer;
                int i10 = this.position;
                this.position = i10 + 1;
                bArr3[i10] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e2);
            }
        }
        byte[] bArr4 = this.buffer;
        int i11 = this.position;
        this.position = i11 + 1;
        bArr4[i11] = (byte) j;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeByteArray(int i7, byte[] bArr, int i9, int i10) throws IOException {
        writeTag(i7, 2);
        writeByteArrayNoTag(bArr, i9, i10);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void writeLazy(ByteBuffer byteBuffer) throws IOException {
        write(byteBuffer);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessage(int i7, MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        writeTag(i7, 2);
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(interfaceC3130y1));
        interfaceC3130y1.writeTo(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final void writeMessageNoTag(MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(interfaceC3130y1));
        interfaceC3130y1.writeTo(messageLite, this.wrapper);
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(byte[] bArr, int i7, int i9) throws IOException {
        try {
            System.arraycopy(bArr, i7, this.buffer, this.position, i9);
            this.position += i9;
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i9)), e2);
        }
    }

    @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
    public final void write(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        try {
            byteBuffer.get(this.buffer, this.position, iRemaining);
            this.position += iRemaining;
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream.OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(iRemaining)), e2);
        }
    }
}
