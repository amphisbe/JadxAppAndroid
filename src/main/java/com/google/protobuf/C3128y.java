package com.google.protobuf;

import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.google.protobuf.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3128y extends CodedInputStream {
    private int bufferSizeAfterCurrentLimit;
    private long currentAddress;
    private ByteBuffer currentByteBuffer;
    private long currentByteBufferLimit;
    private long currentByteBufferPos;
    private long currentByteBufferStartPos;
    private int currentLimit;
    private boolean enableAliasing;
    private final boolean immutable;
    private final Iterable<ByteBuffer> input;
    private final Iterator<ByteBuffer> iterator;
    private int lastTag;
    private int startOffset;
    private int totalBufferSize;
    private int totalBytesRead;

    private long currentRemaining() {
        return this.currentByteBufferLimit - this.currentByteBufferPos;
    }

    private void getNextByteBuffer() throws InvalidProtocolBufferException {
        if (!this.iterator.hasNext()) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        tryGetNextByteBuffer();
    }

    private void readRawBytesTo(byte[] bArr, int i7, int i9) throws IOException {
        if (i9 < 0 || i9 > remaining()) {
            if (i9 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i9 != 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            return;
        }
        int i10 = i9;
        while (i10 > 0) {
            if (currentRemaining() == 0) {
                getNextByteBuffer();
            }
            int iMin = Math.min(i10, (int) currentRemaining());
            long j = iMin;
            j2.copyMemory(this.currentByteBufferPos, bArr, (i9 - i10) + i7, j);
            i10 -= iMin;
            this.currentByteBufferPos += j;
        }
    }

    private void recomputeBufferSizeAfterLimit() {
        int i7 = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
        this.totalBufferSize = i7;
        int i9 = i7 - this.startOffset;
        int i10 = this.currentLimit;
        if (i9 <= i10) {
            this.bufferSizeAfterCurrentLimit = 0;
            return;
        }
        int i11 = i9 - i10;
        this.bufferSizeAfterCurrentLimit = i11;
        this.totalBufferSize = i7 - i11;
    }

    private int remaining() {
        return (int) ((((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
    }

    private void skipRawVarint() throws IOException {
        for (int i7 = 0; i7 < 10; i7++) {
            if (readRawByte() >= 0) {
                return;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    private ByteBuffer slice(int i7, int i9) throws IOException {
        int iPosition = this.currentByteBuffer.position();
        int iLimit = this.currentByteBuffer.limit();
        ByteBuffer byteBuffer = this.currentByteBuffer;
        try {
            try {
                byteBuffer.position(i7);
                byteBuffer.limit(i9);
                return this.currentByteBuffer.slice();
            } catch (IllegalArgumentException unused) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
        } finally {
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
        }
    }

    private void tryGetNextByteBuffer() {
        ByteBuffer next = this.iterator.next();
        this.currentByteBuffer = next;
        this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
        long jPosition = next.position();
        this.currentByteBufferPos = jPosition;
        this.currentByteBufferStartPos = jPosition;
        this.currentByteBufferLimit = this.currentByteBuffer.limit();
        long jAddressOffset = j2.addressOffset(this.currentByteBuffer);
        this.currentAddress = jAddressOffset;
        this.currentByteBufferPos += jAddressOffset;
        this.currentByteBufferStartPos += jAddressOffset;
        this.currentByteBufferLimit += jAddressOffset;
    }

    @Override // com.google.protobuf.CodedInputStream
    public void checkLastTagWas(int i7) throws InvalidProtocolBufferException {
        if (this.lastTag != i7) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public void enableAliasing(boolean z3) {
        this.enableAliasing = z3;
    }

    @Override // com.google.protobuf.CodedInputStream
    public int getBytesUntilLimit() {
        int i7 = this.currentLimit;
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7 - getTotalBytesRead();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int getLastTag() {
        return this.lastTag;
    }

    @Override // com.google.protobuf.CodedInputStream
    public int getTotalBytesRead() {
        return (int) ((((long) (this.totalBytesRead - this.startOffset)) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
    }

    @Override // com.google.protobuf.CodedInputStream
    public boolean isAtEnd() throws IOException {
        return (((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos == ((long) this.totalBufferSize);
    }

    @Override // com.google.protobuf.CodedInputStream
    public void popLimit(int i7) {
        this.currentLimit = i7;
        recomputeBufferSizeAfterLimit();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int pushLimit(int i7) throws InvalidProtocolBufferException {
        if (i7 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int totalBytesRead = getTotalBytesRead() + i7;
        int i9 = this.currentLimit;
        if (totalBytesRead > i9) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.currentLimit = totalBytesRead;
        recomputeBufferSizeAfterLimit();
        return i9;
    }

    @Override // com.google.protobuf.CodedInputStream
    public boolean readBool() throws IOException {
        return readRawVarint64() != 0;
    }

    @Override // com.google.protobuf.CodedInputStream
    public byte[] readByteArray() throws IOException {
        return readRawBytes(readRawVarint32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public ByteBuffer readByteBuffer() throws IOException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            if (j <= currentRemaining()) {
                if (this.immutable || !this.enableAliasing) {
                    byte[] bArr = new byte[rawVarint32];
                    j2.copyMemory(this.currentByteBufferPos, bArr, 0L, j);
                    this.currentByteBufferPos += j;
                    return ByteBuffer.wrap(bArr);
                }
                long j9 = this.currentByteBufferPos + j;
                this.currentByteBufferPos = j9;
                long j10 = this.currentAddress;
                return slice((int) ((j9 - j10) - j), (int) (j9 - j10));
            }
        }
        if (rawVarint32 > 0 && rawVarint32 <= remaining()) {
            byte[] bArr2 = new byte[rawVarint32];
            readRawBytesTo(bArr2, 0, rawVarint32);
            return ByteBuffer.wrap(bArr2);
        }
        if (rawVarint32 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public ByteString readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            long j9 = this.currentByteBufferLimit;
            long j10 = this.currentByteBufferPos;
            if (j <= j9 - j10) {
                if (this.immutable && this.enableAliasing) {
                    int i7 = (int) (j10 - this.currentAddress);
                    ByteString byteStringWrap = ByteString.wrap(slice(i7, rawVarint32 + i7));
                    this.currentByteBufferPos += j;
                    return byteStringWrap;
                }
                byte[] bArr = new byte[rawVarint32];
                j2.copyMemory(j10, bArr, 0L, j);
                this.currentByteBufferPos += j;
                return ByteString.wrap(bArr);
            }
        }
        if (rawVarint32 <= 0 || rawVarint32 > remaining()) {
            if (rawVarint32 == 0) {
                return ByteString.EMPTY;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (!this.immutable || !this.enableAliasing) {
            byte[] bArr2 = new byte[rawVarint32];
            readRawBytesTo(bArr2, 0, rawVarint32);
            return ByteString.wrap(bArr2);
        }
        ArrayList arrayList = new ArrayList();
        while (rawVarint32 > 0) {
            if (currentRemaining() == 0) {
                getNextByteBuffer();
            }
            int iMin = Math.min(rawVarint32, (int) currentRemaining());
            int i9 = (int) (this.currentByteBufferPos - this.currentAddress);
            arrayList.add(ByteString.wrap(slice(i9, i9 + iMin)));
            rawVarint32 -= iMin;
            this.currentByteBufferPos += (long) iMin;
        }
        return ByteString.copyFrom(arrayList);
    }

    @Override // com.google.protobuf.CodedInputStream
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public void readGroup(int i7, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        checkRecursionLimit();
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i7, 4));
        this.recursionDepth--;
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int rawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() != 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        popLimit(iPushLimit);
    }

    @Override // com.google.protobuf.CodedInputStream
    public byte readRawByte() throws IOException {
        if (currentRemaining() == 0) {
            getNextByteBuffer();
        }
        long j = this.currentByteBufferPos;
        this.currentByteBufferPos = 1 + j;
        return j2.getByte(j);
    }

    @Override // com.google.protobuf.CodedInputStream
    public byte[] readRawBytes(int i7) throws IOException {
        if (i7 >= 0) {
            long j = i7;
            if (j <= currentRemaining()) {
                byte[] bArr = new byte[i7];
                j2.copyMemory(this.currentByteBufferPos, bArr, 0L, j);
                this.currentByteBufferPos += j;
                return bArr;
            }
        }
        if (i7 >= 0 && i7 <= remaining()) {
            byte[] bArr2 = new byte[i7];
            readRawBytesTo(bArr2, 0, i7);
            return bArr2;
        }
        if (i7 > 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i7 == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readRawLittleEndian32() throws IOException {
        if (currentRemaining() < 4) {
            return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
        }
        long j = this.currentByteBufferPos;
        this.currentByteBufferPos = 4 + j;
        return ((j2.getByte(j + 3) & 255) << 24) | (j2.getByte(j) & 255) | ((j2.getByte(1 + j) & 255) << 8) | ((j2.getByte(2 + j) & 255) << 16);
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readRawLittleEndian64() throws IOException {
        long rawByte;
        byte rawByte2;
        if (currentRemaining() >= 8) {
            long j = this.currentByteBufferPos;
            this.currentByteBufferPos = 8 + j;
            rawByte = (((long) j2.getByte(j)) & 255) | ((((long) j2.getByte(1 + j)) & 255) << 8) | ((((long) j2.getByte(2 + j)) & 255) << 16) | ((((long) j2.getByte(3 + j)) & 255) << 24) | ((((long) j2.getByte(4 + j)) & 255) << 32) | ((((long) j2.getByte(5 + j)) & 255) << 40) | ((((long) j2.getByte(6 + j)) & 255) << 48);
            rawByte2 = j2.getByte(j + 7);
        } else {
            rawByte = (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48);
            rawByte2 = readRawByte();
        }
        return ((((long) rawByte2) & 255) << 56) | rawByte;
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readRawVarint32() throws IOException {
        int i7;
        long j = this.currentByteBufferPos;
        if (this.currentByteBufferLimit != j) {
            long j9 = j + 1;
            byte b8 = j2.getByte(j);
            if (b8 >= 0) {
                this.currentByteBufferPos++;
                return b8;
            }
            if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                long j10 = 2 + j;
                int i9 = (j2.getByte(j9) << 7) ^ b8;
                if (i9 < 0) {
                    i7 = i9 ^ (-128);
                } else {
                    long j11 = 3 + j;
                    int i10 = (j2.getByte(j10) << 14) ^ i9;
                    if (i10 >= 0) {
                        i7 = i10 ^ 16256;
                    } else {
                        long j12 = 4 + j;
                        int i11 = i10 ^ (j2.getByte(j11) << 21);
                        if (i11 < 0) {
                            i7 = (-2080896) ^ i11;
                        } else {
                            j11 = 5 + j;
                            byte b10 = j2.getByte(j12);
                            int i12 = (i11 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                j12 = 6 + j;
                                if (j2.getByte(j11) < 0) {
                                    j11 = 7 + j;
                                    if (j2.getByte(j12) < 0) {
                                        j12 = 8 + j;
                                        if (j2.getByte(j11) < 0) {
                                            j11 = 9 + j;
                                            if (j2.getByte(j12) < 0) {
                                                long j13 = j + 10;
                                                if (j2.getByte(j11) >= 0) {
                                                    i7 = i12;
                                                    j10 = j13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i12;
                            }
                            i7 = i12;
                        }
                        j10 = j12;
                    }
                    j10 = j11;
                }
                this.currentByteBufferPos = j10;
                return i7;
            }
        }
        return (int) readRawVarint64SlowPath();
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readRawVarint64() throws IOException {
        long j;
        long j9;
        long j10;
        long j11 = this.currentByteBufferPos;
        if (this.currentByteBufferLimit != j11) {
            long j12 = j11 + 1;
            byte b8 = j2.getByte(j11);
            if (b8 >= 0) {
                this.currentByteBufferPos++;
                return b8;
            }
            if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                long j13 = 2 + j11;
                int i7 = (j2.getByte(j12) << 7) ^ b8;
                if (i7 < 0) {
                    j = i7 ^ (-128);
                } else {
                    long j14 = 3 + j11;
                    int i9 = (j2.getByte(j13) << 14) ^ i7;
                    if (i9 >= 0) {
                        j = i9 ^ 16256;
                        j13 = j14;
                    } else {
                        long j15 = 4 + j11;
                        int i10 = i9 ^ (j2.getByte(j14) << 21);
                        if (i10 < 0) {
                            j = (-2080896) ^ i10;
                            j13 = j15;
                        } else {
                            long j16 = 5 + j11;
                            long j17 = (((long) j2.getByte(j15)) << 28) ^ ((long) i10);
                            if (j17 >= 0) {
                                j10 = 266354560;
                            } else {
                                long j18 = 6 + j11;
                                long j19 = j17 ^ (((long) j2.getByte(j16)) << 35);
                                if (j19 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    j16 = 7 + j11;
                                    j17 = j19 ^ (((long) j2.getByte(j18)) << 42);
                                    if (j17 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        j18 = 8 + j11;
                                        j19 = j17 ^ (((long) j2.getByte(j16)) << 49);
                                        if (j19 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            j16 = 9 + j11;
                                            long j20 = (j19 ^ (((long) j2.getByte(j18)) << 56)) ^ 71499008037633920L;
                                            if (j20 < 0) {
                                                long j21 = j11 + 10;
                                                if (j2.getByte(j16) >= 0) {
                                                    j = j20;
                                                    j13 = j21;
                                                }
                                            } else {
                                                j = j20;
                                                j13 = j16;
                                            }
                                        }
                                    }
                                }
                                j = j9 ^ j19;
                                j13 = j18;
                            }
                            j = j10 ^ j17;
                            j13 = j16;
                        }
                    }
                }
                this.currentByteBufferPos = j13;
                return j;
            }
        }
        return readRawVarint64SlowPath();
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readRawVarint64SlowPath() throws IOException {
        long j = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte rawByte = readRawByte();
            j |= ((long) (rawByte & ByteCompanionObject.MAX_VALUE)) << i7;
            if ((rawByte & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readSInt32() throws IOException {
        return CodedInputStream.decodeZigZag32(readRawVarint32());
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readSInt64() throws IOException {
        return CodedInputStream.decodeZigZag64(readRawVarint64());
    }

    @Override // com.google.protobuf.CodedInputStream
    public String readString() throws IOException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            long j9 = this.currentByteBufferLimit;
            long j10 = this.currentByteBufferPos;
            if (j <= j9 - j10) {
                byte[] bArr = new byte[rawVarint32];
                j2.copyMemory(j10, bArr, 0L, j);
                String str = new String(bArr, Internal.UTF_8);
                this.currentByteBufferPos += j;
                return str;
            }
        }
        if (rawVarint32 > 0 && rawVarint32 <= remaining()) {
            byte[] bArr2 = new byte[rawVarint32];
            readRawBytesTo(bArr2, 0, rawVarint32);
            return new String(bArr2, Internal.UTF_8);
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public String readStringRequireUtf8() throws IOException {
        int rawVarint32 = readRawVarint32();
        if (rawVarint32 > 0) {
            long j = rawVarint32;
            long j9 = this.currentByteBufferLimit;
            long j10 = this.currentByteBufferPos;
            if (j <= j9 - j10) {
                String strDecodeUtf8 = p2.decodeUtf8(this.currentByteBuffer, (int) (j10 - this.currentByteBufferStartPos), rawVarint32);
                this.currentByteBufferPos += j;
                return strDecodeUtf8;
            }
        }
        if (rawVarint32 >= 0 && rawVarint32 <= remaining()) {
            byte[] bArr = new byte[rawVarint32];
            readRawBytesTo(bArr, 0, rawVarint32);
            return p2.decodeUtf8(bArr, 0, rawVarint32);
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 <= 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.lastTag = rawVarint32;
        if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
            return this.lastTag;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    @Override // com.google.protobuf.CodedInputStream
    @Deprecated
    public void readUnknownGroup(int i7, MessageLite.Builder builder) throws IOException {
        readGroup(i7, builder, ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.protobuf.CodedInputStream
    public void resetSizeCounter() {
        this.startOffset = (int) ((((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
    }

    @Override // com.google.protobuf.CodedInputStream
    public boolean skipField(int i7) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i7);
        if (tagWireType == 0) {
            skipRawVarint();
            return true;
        }
        if (tagWireType == 1) {
            skipRawBytes(8);
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i7), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        skipRawBytes(4);
        return true;
    }

    @Override // com.google.protobuf.CodedInputStream
    public void skipRawBytes(int i7) throws IOException {
        if (i7 < 0 || i7 > (((long) (this.totalBufferSize - this.totalBytesRead)) - this.currentByteBufferPos) + this.currentByteBufferStartPos) {
            if (i7 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        while (i7 > 0) {
            if (currentRemaining() == 0) {
                getNextByteBuffer();
            }
            int iMin = Math.min(i7, (int) currentRemaining());
            i7 -= iMin;
            this.currentByteBufferPos += (long) iMin;
        }
    }

    private C3128y(Iterable<ByteBuffer> iterable, int i7, boolean z3) {
        super();
        this.currentLimit = Integer.MAX_VALUE;
        this.totalBufferSize = i7;
        this.input = iterable;
        this.iterator = iterable.iterator();
        this.immutable = z3;
        this.totalBytesRead = 0;
        this.startOffset = 0;
        if (i7 != 0) {
            tryGetNextByteBuffer();
            return;
        }
        this.currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
        this.currentByteBufferPos = 0L;
        this.currentByteBufferStartPos = 0L;
        this.currentByteBufferLimit = 0L;
        this.currentAddress = 0L;
    }

    @Override // com.google.protobuf.CodedInputStream
    public <T extends MessageLite> T readGroup(int i7, Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        checkRecursionLimit();
        this.recursionDepth++;
        T partialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i7, 4));
        this.recursionDepth--;
        return partialFrom;
    }

    @Override // com.google.protobuf.CodedInputStream
    public boolean skipField(int i7, CodedOutputStream codedOutputStream) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i7);
        if (tagWireType == 0) {
            long int64 = readInt64();
            codedOutputStream.writeUInt32NoTag(i7);
            codedOutputStream.writeUInt64NoTag(int64);
            return true;
        }
        if (tagWireType == 1) {
            long rawLittleEndian64 = readRawLittleEndian64();
            codedOutputStream.writeUInt32NoTag(i7);
            codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
            return true;
        }
        if (tagWireType == 2) {
            ByteString bytes = readBytes();
            codedOutputStream.writeUInt32NoTag(i7);
            codedOutputStream.writeBytesNoTag(bytes);
            return true;
        }
        if (tagWireType == 3) {
            codedOutputStream.writeUInt32NoTag(i7);
            skipMessage(codedOutputStream);
            int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i7), 4);
            checkLastTagWas(iMakeTag);
            codedOutputStream.writeUInt32NoTag(iMakeTag);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType == 5) {
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeUInt32NoTag(i7);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    @Override // com.google.protobuf.CodedInputStream
    public <T extends MessageLite> T readMessage(Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int rawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        T partialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        if (getBytesUntilLimit() == 0) {
            popLimit(iPushLimit);
            return partialFrom;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}
