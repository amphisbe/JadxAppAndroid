package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedOutputStream extends ByteOutput {
    public static final int DEFAULT_BUFFER_SIZE = 4096;

    @Deprecated
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    private boolean serializationDeterministic;
    N wrapper;
    private static final Logger logger = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = j2.hasUnsafeArrayOperations();

    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException() {
            super(MESSAGE);
        }

        public OutOfSpaceException(String str) {
            super(Z1.a.l("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str));
        }

        public OutOfSpaceException(Throwable th) {
            super(MESSAGE, th);
        }

        public OutOfSpaceException(String str, Throwable th) {
            super(Z1.a.l("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }
    }

    public static int computeBoolSize(int i7, boolean z3) {
        return computeBoolSizeNoTag(z3) + computeTagSize(i7);
    }

    public static int computeBoolSizeNoTag(boolean z3) {
        return 1;
    }

    public static int computeByteArraySize(int i7, byte[] bArr) {
        return computeByteArraySizeNoTag(bArr) + computeTagSize(i7);
    }

    public static int computeByteArraySizeNoTag(byte[] bArr) {
        return computeLengthDelimitedFieldSize(bArr.length);
    }

    public static int computeByteBufferSize(int i7, ByteBuffer byteBuffer) {
        return computeByteBufferSizeNoTag(byteBuffer) + computeTagSize(i7);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer) {
        return computeLengthDelimitedFieldSize(byteBuffer.capacity());
    }

    public static int computeBytesSize(int i7, ByteString byteString) {
        return computeBytesSizeNoTag(byteString) + computeTagSize(i7);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return computeLengthDelimitedFieldSize(byteString.size());
    }

    public static int computeDoubleSize(int i7, double d9) {
        return computeDoubleSizeNoTag(d9) + computeTagSize(i7);
    }

    public static int computeDoubleSizeNoTag(double d9) {
        return 8;
    }

    public static int computeEnumSize(int i7, int i9) {
        return computeEnumSizeNoTag(i9) + computeTagSize(i7);
    }

    public static int computeEnumSizeNoTag(int i7) {
        return computeInt32SizeNoTag(i7);
    }

    public static int computeFixed32Size(int i7, int i9) {
        return computeFixed32SizeNoTag(i9) + computeTagSize(i7);
    }

    public static int computeFixed32SizeNoTag(int i7) {
        return 4;
    }

    public static int computeFixed64Size(int i7, long j) {
        return computeFixed64SizeNoTag(j) + computeTagSize(i7);
    }

    public static int computeFixed64SizeNoTag(long j) {
        return 8;
    }

    public static int computeFloatSize(int i7, float f5) {
        return computeFloatSizeNoTag(f5) + computeTagSize(i7);
    }

    public static int computeFloatSizeNoTag(float f5) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(int i7, MessageLite messageLite) {
        return messageLite.getSerializedSize() + (computeTagSize(i7) * 2);
    }

    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    public static int computeInt32Size(int i7, int i9) {
        return computeInt32SizeNoTag(i9) + computeTagSize(i7);
    }

    public static int computeInt32SizeNoTag(int i7) {
        if (i7 >= 0) {
            return computeUInt32SizeNoTag(i7);
        }
        return 10;
    }

    public static int computeInt64Size(int i7, long j) {
        return computeInt64SizeNoTag(j) + computeTagSize(i7);
    }

    public static int computeInt64SizeNoTag(long j) {
        return computeUInt64SizeNoTag(j);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int i7, LazyFieldLite lazyFieldLite) {
        return computeLazyFieldSize(3, lazyFieldLite) + computeUInt32Size(2, i7) + (computeTagSize(1) * 2);
    }

    public static int computeLazyFieldSize(int i7, LazyFieldLite lazyFieldLite) {
        return computeLazyFieldSizeNoTag(lazyFieldLite) + computeTagSize(i7);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite lazyFieldLite) {
        return computeLengthDelimitedFieldSize(lazyFieldLite.getSerializedSize());
    }

    public static int computeLengthDelimitedFieldSize(int i7) {
        return computeUInt32SizeNoTag(i7) + i7;
    }

    public static int computeMessageSetExtensionSize(int i7, MessageLite messageLite) {
        return computeMessageSize(3, messageLite) + computeUInt32Size(2, i7) + (computeTagSize(1) * 2);
    }

    public static int computeMessageSize(int i7, MessageLite messageLite) {
        return computeMessageSizeNoTag(messageLite) + computeTagSize(i7);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite) {
        return computeLengthDelimitedFieldSize(messageLite.getSerializedSize());
    }

    public static int computePreferredBufferSize(int i7) {
        if (i7 > 4096) {
            return 4096;
        }
        return i7;
    }

    public static int computeRawMessageSetExtensionSize(int i7, ByteString byteString) {
        return computeBytesSize(3, byteString) + computeUInt32Size(2, i7) + (computeTagSize(1) * 2);
    }

    @Deprecated
    public static int computeRawVarint32Size(int i7) {
        return computeUInt32SizeNoTag(i7);
    }

    @Deprecated
    public static int computeRawVarint64Size(long j) {
        return computeUInt64SizeNoTag(j);
    }

    public static int computeSFixed32Size(int i7, int i9) {
        return computeSFixed32SizeNoTag(i9) + computeTagSize(i7);
    }

    public static int computeSFixed32SizeNoTag(int i7) {
        return 4;
    }

    public static int computeSFixed64Size(int i7, long j) {
        return computeSFixed64SizeNoTag(j) + computeTagSize(i7);
    }

    public static int computeSFixed64SizeNoTag(long j) {
        return 8;
    }

    public static int computeSInt32Size(int i7, int i9) {
        return computeSInt32SizeNoTag(i9) + computeTagSize(i7);
    }

    public static int computeSInt32SizeNoTag(int i7) {
        return computeUInt32SizeNoTag(encodeZigZag32(i7));
    }

    public static int computeSInt64Size(int i7, long j) {
        return computeSInt64SizeNoTag(j) + computeTagSize(i7);
    }

    public static int computeSInt64SizeNoTag(long j) {
        return computeUInt64SizeNoTag(encodeZigZag64(j));
    }

    public static int computeStringSize(int i7, String str) {
        return computeStringSizeNoTag(str) + computeTagSize(i7);
    }

    public static int computeStringSizeNoTag(String str) {
        int length;
        try {
            length = p2.encodedLength(str);
        } catch (n2 unused) {
            length = str.getBytes(Internal.UTF_8).length;
        }
        return computeLengthDelimitedFieldSize(length);
    }

    public static int computeTagSize(int i7) {
        return computeUInt32SizeNoTag(WireFormat.makeTag(i7, 0));
    }

    public static int computeUInt32Size(int i7, int i9) {
        return computeUInt32SizeNoTag(i9) + computeTagSize(i7);
    }

    public static int computeUInt32SizeNoTag(int i7) {
        if ((i7 & (-128)) == 0) {
            return 1;
        }
        if ((i7 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i7) == 0) {
            return 3;
        }
        return (i7 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeUInt64Size(int i7, long j) {
        return computeUInt64SizeNoTag(j) + computeTagSize(i7);
    }

    public static int computeUInt64SizeNoTag(long j) {
        int i7;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i7 = 6;
        } else {
            i7 = 2;
        }
        if (((-2097152) & j) != 0) {
            i7 += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i7 + 1 : i7;
    }

    public static int encodeZigZag32(int i7) {
        return (i7 >> 31) ^ (i7 << 1);
    }

    public static long encodeZigZag64(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, 4096);
    }

    public static CodedOutputStream newSafeInstance(ByteBuffer byteBuffer) {
        return new K(byteBuffer);
    }

    public static CodedOutputStream newUnsafeInstance(ByteBuffer byteBuffer) {
        return new L(byteBuffer);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    public final void inefficientWriteStringNoTag(String str, n2 n2Var) throws IOException {
        logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) n2Var);
        byte[] bytes = str.getBytes(Internal.UTF_8);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e2) {
            throw new OutOfSpaceException(e2);
        }
    }

    public boolean isSerializationDeterministic() {
        return this.serializationDeterministic;
    }

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.serializationDeterministic = true;
    }

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(byte b8) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(ByteBuffer byteBuffer) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(byte[] bArr, int i7, int i9) throws IOException;

    public abstract void writeBool(int i7, boolean z3) throws IOException;

    public final void writeBoolNoTag(boolean z3) throws IOException {
        write(z3 ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int i7, byte[] bArr) throws IOException;

    public abstract void writeByteArray(int i7, byte[] bArr, int i9, int i10) throws IOException;

    public final void writeByteArrayNoTag(byte[] bArr) throws IOException {
        writeByteArrayNoTag(bArr, 0, bArr.length);
    }

    public abstract void writeByteArrayNoTag(byte[] bArr, int i7, int i9) throws IOException;

    public abstract void writeByteBuffer(int i7, ByteBuffer byteBuffer) throws IOException;

    public abstract void writeBytes(int i7, ByteString byteString) throws IOException;

    public abstract void writeBytesNoTag(ByteString byteString) throws IOException;

    public final void writeDouble(int i7, double d9) throws IOException {
        writeFixed64(i7, Double.doubleToRawLongBits(d9));
    }

    public final void writeDoubleNoTag(double d9) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(d9));
    }

    public final void writeEnum(int i7, int i9) throws IOException {
        writeInt32(i7, i9);
    }

    public final void writeEnumNoTag(int i7) throws IOException {
        writeInt32NoTag(i7);
    }

    public abstract void writeFixed32(int i7, int i9) throws IOException;

    public abstract void writeFixed32NoTag(int i7) throws IOException;

    public abstract void writeFixed64(int i7, long j) throws IOException;

    public abstract void writeFixed64NoTag(long j) throws IOException;

    public final void writeFloat(int i7, float f5) throws IOException {
        writeFixed32(i7, Float.floatToRawIntBits(f5));
    }

    public final void writeFloatNoTag(float f5) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(f5));
    }

    @Deprecated
    public final void writeGroup(int i7, MessageLite messageLite) throws IOException {
        writeTag(i7, 3);
        writeGroupNoTag(messageLite);
        writeTag(i7, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite) throws IOException {
        messageLite.writeTo(this);
    }

    public abstract void writeInt32(int i7, int i9) throws IOException;

    public abstract void writeInt32NoTag(int i7) throws IOException;

    public final void writeInt64(int i7, long j) throws IOException {
        writeUInt64(i7, j);
    }

    public final void writeInt64NoTag(long j) throws IOException {
        writeUInt64NoTag(j);
    }

    @Override // com.google.protobuf.ByteOutput
    public abstract void writeLazy(ByteBuffer byteBuffer) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void writeLazy(byte[] bArr, int i7, int i9) throws IOException;

    public abstract void writeMessage(int i7, MessageLite messageLite) throws IOException;

    public abstract void writeMessage(int i7, MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException;

    public abstract void writeMessageSetExtension(int i7, MessageLite messageLite) throws IOException;

    public final void writeRawByte(byte b8) throws IOException {
        write(b8);
    }

    public abstract void writeRawBytes(ByteBuffer byteBuffer) throws IOException;

    public final void writeRawBytes(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Deprecated
    public final void writeRawLittleEndian32(int i7) throws IOException {
        writeFixed32NoTag(i7);
    }

    @Deprecated
    public final void writeRawLittleEndian64(long j) throws IOException {
        writeFixed64NoTag(j);
    }

    public abstract void writeRawMessageSetExtension(int i7, ByteString byteString) throws IOException;

    @Deprecated
    public final void writeRawVarint32(int i7) throws IOException {
        writeUInt32NoTag(i7);
    }

    @Deprecated
    public final void writeRawVarint64(long j) throws IOException {
        writeUInt64NoTag(j);
    }

    public final void writeSFixed32(int i7, int i9) throws IOException {
        writeFixed32(i7, i9);
    }

    public final void writeSFixed32NoTag(int i7) throws IOException {
        writeFixed32NoTag(i7);
    }

    public final void writeSFixed64(int i7, long j) throws IOException {
        writeFixed64(i7, j);
    }

    public final void writeSFixed64NoTag(long j) throws IOException {
        writeFixed64NoTag(j);
    }

    public final void writeSInt32(int i7, int i9) throws IOException {
        writeUInt32(i7, encodeZigZag32(i9));
    }

    public final void writeSInt32NoTag(int i7) throws IOException {
        writeUInt32NoTag(encodeZigZag32(i7));
    }

    public final void writeSInt64(int i7, long j) throws IOException {
        writeUInt64(i7, encodeZigZag64(j));
    }

    public final void writeSInt64NoTag(long j) throws IOException {
        writeUInt64NoTag(encodeZigZag64(j));
    }

    public abstract void writeString(int i7, String str) throws IOException;

    public abstract void writeStringNoTag(String str) throws IOException;

    public abstract void writeTag(int i7, int i9) throws IOException;

    public abstract void writeUInt32(int i7, int i9) throws IOException;

    public abstract void writeUInt32NoTag(int i7) throws IOException;

    public abstract void writeUInt64(int i7, long j) throws IOException;

    public abstract void writeUInt64NoTag(long j) throws IOException;

    private CodedOutputStream() {
    }

    @Deprecated
    public static int computeGroupSize(int i7, MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) {
        return computeGroupSizeNoTag(messageLite, interfaceC3130y1) + (computeTagSize(i7) * 2);
    }

    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) {
        return ((AbstractMessageLite) messageLite).getSerializedSize(interfaceC3130y1);
    }

    public static int computeMessageSize(int i7, MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) {
        return computeMessageSizeNoTag(messageLite, interfaceC3130y1) + computeTagSize(i7);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) {
        return computeLengthDelimitedFieldSize(((AbstractMessageLite) messageLite).getSerializedSize(interfaceC3130y1));
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i7) {
        return new J(outputStream, i7);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        interfaceC3130y1.writeTo(messageLite, this.wrapper);
    }

    public final void writeRawByte(int i7) throws IOException {
        write((byte) i7);
    }

    public final void writeRawBytes(byte[] bArr, int i7, int i9) throws IOException {
        write(bArr, i7, i9);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public final void writeRawBytes(ByteString byteString) throws IOException {
        byteString.writeTo(this);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i7, int i9) {
        return new G(bArr, i7, i9);
    }

    @Deprecated
    public final void writeGroup(int i7, MessageLite messageLite, InterfaceC3130y1 interfaceC3130y1) throws IOException {
        writeTag(i7, 3);
        writeGroupNoTag(messageLite, interfaceC3130y1);
        writeTag(i7, 4);
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new I(byteBuffer);
        }
        if (byteBuffer.isDirect() && !byteBuffer.isReadOnly()) {
            if (L.isSupported()) {
                return newUnsafeInstance(byteBuffer);
            }
            return newSafeInstance(byteBuffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    @Deprecated
    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int i7) {
        return newInstance(byteBuffer);
    }

    public static CodedOutputStream newInstance(ByteOutput byteOutput, int i7) {
        if (i7 >= 0) {
            return new H(byteOutput, i7);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }
}
