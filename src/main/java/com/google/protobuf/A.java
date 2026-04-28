package com.google.protobuf;

import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class A extends CodedInputStream {
    private final byte[] buffer;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int currentLimit;
    private final InputStream input;
    private int lastTag;
    private int pos;
    private InterfaceC3131z refillCallback;
    private int totalBytesRetired;

    private static int available(InputStream inputStream) throws IOException {
        try {
            return inputStream.available();
        } catch (InvalidProtocolBufferException e2) {
            e2.setThrownFromInputStream();
            throw e2;
        }
    }

    private static int read(InputStream inputStream, byte[] bArr, int i7, int i9) throws IOException {
        try {
            return inputStream.read(bArr, i7, i9);
        } catch (InvalidProtocolBufferException e2) {
            e2.setThrownFromInputStream();
            throw e2;
        }
    }

    private ByteString readBytesSlowPath(int i7) throws IOException {
        byte[] rawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(i7);
        if (rawBytesSlowPathOneChunk != null) {
            return ByteString.copyFrom(rawBytesSlowPathOneChunk);
        }
        int i9 = this.pos;
        int i10 = this.bufferSize;
        int length = i10 - i9;
        this.totalBytesRetired += i10;
        this.pos = 0;
        this.bufferSize = 0;
        List<byte[]> rawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(i7 - length);
        byte[] bArr = new byte[i7];
        System.arraycopy(this.buffer, i9, bArr, 0, length);
        for (byte[] bArr2 : rawBytesSlowPathRemainingChunks) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return ByteString.wrap(bArr);
    }

    private byte[] readRawBytesSlowPath(int i7, boolean z3) throws IOException {
        byte[] rawBytesSlowPathOneChunk = readRawBytesSlowPathOneChunk(i7);
        if (rawBytesSlowPathOneChunk != null) {
            return z3 ? (byte[]) rawBytesSlowPathOneChunk.clone() : rawBytesSlowPathOneChunk;
        }
        int i9 = this.pos;
        int i10 = this.bufferSize;
        int length = i10 - i9;
        this.totalBytesRetired += i10;
        this.pos = 0;
        this.bufferSize = 0;
        List<byte[]> rawBytesSlowPathRemainingChunks = readRawBytesSlowPathRemainingChunks(i7 - length);
        byte[] bArr = new byte[i7];
        System.arraycopy(this.buffer, i9, bArr, 0, length);
        for (byte[] bArr2 : rawBytesSlowPathRemainingChunks) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    private byte[] readRawBytesSlowPathOneChunk(int i7) throws IOException {
        if (i7 == 0) {
            return Internal.EMPTY_BYTE_ARRAY;
        }
        if (i7 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i9 = this.totalBytesRetired;
        int i10 = this.pos;
        int i11 = i9 + i10 + i7;
        if (i11 - this.sizeLimit > 0) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        int i12 = this.currentLimit;
        if (i11 > i12) {
            skipRawBytes((i12 - i9) - i10);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i13 = this.bufferSize - i10;
        int i14 = i7 - i13;
        if (i14 >= 4096 && i14 > available(this.input)) {
            return null;
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.buffer, this.pos, bArr, 0, i13);
        this.totalBytesRetired += this.bufferSize;
        this.pos = 0;
        this.bufferSize = 0;
        while (i13 < i7) {
            int i15 = read(this.input, bArr, i13, i7 - i13);
            if (i15 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.totalBytesRetired += i15;
            i13 += i15;
        }
        return bArr;
    }

    private List<byte[]> readRawBytesSlowPathRemainingChunks(int i7) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i7 > 0) {
            int iMin = Math.min(i7, 4096);
            byte[] bArr = new byte[iMin];
            int i9 = 0;
            while (i9 < iMin) {
                int i10 = this.input.read(bArr, i9, iMin - i9);
                if (i10 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.totalBytesRetired += i10;
                i9 += i10;
            }
            i7 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private void recomputeBufferSizeAfterLimit() {
        int i7 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i7;
        int i9 = this.totalBytesRetired + i7;
        int i10 = this.currentLimit;
        if (i9 <= i10) {
            this.bufferSizeAfterLimit = 0;
            return;
        }
        int i11 = i9 - i10;
        this.bufferSizeAfterLimit = i11;
        this.bufferSize = i7 - i11;
    }

    private void refillBuffer(int i7) throws IOException {
        if (tryRefillBuffer(i7)) {
            return;
        }
        if (i7 <= (this.sizeLimit - this.totalBytesRetired) - this.pos) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        throw InvalidProtocolBufferException.sizeLimitExceeded();
    }

    private static long skip(InputStream inputStream, long j) throws IOException {
        try {
            return inputStream.skip(j);
        } catch (InvalidProtocolBufferException e2) {
            e2.setThrownFromInputStream();
            throw e2;
        }
    }

    private void skipRawBytesSlowPath(int i7) throws IOException {
        if (i7 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i9 = this.totalBytesRetired;
        int i10 = this.pos;
        int i11 = i9 + i10 + i7;
        int i12 = this.currentLimit;
        if (i11 > i12) {
            skipRawBytes((i12 - i9) - i10);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.totalBytesRetired = i9 + i10;
        int i13 = this.bufferSize - i10;
        this.bufferSize = 0;
        this.pos = 0;
        while (i13 < i7) {
            try {
                long j = i7 - i13;
                long jSkip = skip(this.input, j);
                if (jSkip < 0 || jSkip > j) {
                    throw new IllegalStateException(this.input.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                }
                if (jSkip == 0) {
                    break;
                } else {
                    i13 += (int) jSkip;
                }
            } finally {
                this.totalBytesRetired += i13;
                recomputeBufferSizeAfterLimit();
            }
        }
        if (i13 >= i7) {
            return;
        }
        int i14 = this.bufferSize;
        int i15 = i14 - this.pos;
        this.pos = i14;
        refillBuffer(1);
        while (true) {
            int i16 = i7 - i15;
            int i17 = this.bufferSize;
            if (i16 <= i17) {
                this.pos = i16;
                return;
            } else {
                i15 += i17;
                this.pos = i17;
                refillBuffer(1);
            }
        }
    }

    private void skipRawVarint() throws IOException {
        if (this.bufferSize - this.pos >= 10) {
            skipRawVarintFastPath();
        } else {
            skipRawVarintSlowPath();
        }
    }

    private void skipRawVarintFastPath() throws IOException {
        for (int i7 = 0; i7 < 10; i7++) {
            byte[] bArr = this.buffer;
            int i9 = this.pos;
            this.pos = i9 + 1;
            if (bArr[i9] >= 0) {
                return;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    private void skipRawVarintSlowPath() throws IOException {
        for (int i7 = 0; i7 < 10; i7++) {
            if (readRawByte() >= 0) {
                return;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    private boolean tryRefillBuffer(int i7) throws IOException {
        int i9 = this.pos;
        int i10 = i9 + i7;
        int i11 = this.bufferSize;
        if (i10 <= i11) {
            throw new IllegalStateException(AbstractC4549a.e(i7, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i12 = this.sizeLimit;
        int i13 = this.totalBytesRetired;
        if (i7 > (i12 - i13) - i9 || i13 + i9 + i7 > this.currentLimit) {
            return false;
        }
        if (i9 > 0) {
            if (i11 > i9) {
                byte[] bArr = this.buffer;
                System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
            }
            this.totalBytesRetired += i9;
            this.bufferSize -= i9;
            this.pos = 0;
        }
        InputStream inputStream = this.input;
        byte[] bArr2 = this.buffer;
        int i14 = this.bufferSize;
        int i15 = read(inputStream, bArr2, i14, Math.min(bArr2.length - i14, (this.sizeLimit - this.totalBytesRetired) - i14));
        if (i15 == 0 || i15 < -1 || i15 > this.buffer.length) {
            throw new IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + i15 + "\nThe InputStream implementation is buggy.");
        }
        if (i15 <= 0) {
            return false;
        }
        this.bufferSize += i15;
        recomputeBufferSizeAfterLimit();
        if (this.bufferSize >= i7) {
            return true;
        }
        return tryRefillBuffer(i7);
    }

    @Override // com.google.protobuf.CodedInputStream
    public void checkLastTagWas(int i7) throws InvalidProtocolBufferException {
        if (this.lastTag != i7) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    @Override // com.google.protobuf.CodedInputStream
    public void enableAliasing(boolean z3) {
    }

    @Override // com.google.protobuf.CodedInputStream
    public int getBytesUntilLimit() {
        int i7 = this.currentLimit;
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7 - (this.totalBytesRetired + this.pos);
    }

    @Override // com.google.protobuf.CodedInputStream
    public int getLastTag() {
        return this.lastTag;
    }

    @Override // com.google.protobuf.CodedInputStream
    public int getTotalBytesRead() {
        return this.totalBytesRetired + this.pos;
    }

    @Override // com.google.protobuf.CodedInputStream
    public boolean isAtEnd() throws IOException {
        return this.pos == this.bufferSize && !tryRefillBuffer(1);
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
        int i9 = this.totalBytesRetired + this.pos + i7;
        int i10 = this.currentLimit;
        if (i9 > i10) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.currentLimit = i9;
        recomputeBufferSizeAfterLimit();
        return i10;
    }

    @Override // com.google.protobuf.CodedInputStream
    public boolean readBool() throws IOException {
        return readRawVarint64() != 0;
    }

    @Override // com.google.protobuf.CodedInputStream
    public byte[] readByteArray() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i9 = this.pos;
        if (rawVarint32 > i7 - i9 || rawVarint32 <= 0) {
            if (rawVarint32 >= 0) {
                return readRawBytesSlowPath(rawVarint32, false);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.buffer, i9, i9 + rawVarint32);
        this.pos += rawVarint32;
        return bArrCopyOfRange;
    }

    @Override // com.google.protobuf.CodedInputStream
    public ByteBuffer readByteBuffer() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i9 = this.pos;
        if (rawVarint32 <= i7 - i9 && rawVarint32 > 0) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, i9, i9 + rawVarint32));
            this.pos += rawVarint32;
            return byteBufferWrap;
        }
        if (rawVarint32 == 0) {
            return Internal.EMPTY_BYTE_BUFFER;
        }
        if (rawVarint32 >= 0) {
            return ByteBuffer.wrap(readRawBytesSlowPath(rawVarint32, true));
        }
        throw InvalidProtocolBufferException.negativeSize();
    }

    @Override // com.google.protobuf.CodedInputStream
    public ByteString readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i9 = this.pos;
        if (rawVarint32 <= i7 - i9 && rawVarint32 > 0) {
            ByteString byteStringCopyFrom = ByteString.copyFrom(this.buffer, i9, rawVarint32);
            this.pos += rawVarint32;
            return byteStringCopyFrom;
        }
        if (rawVarint32 == 0) {
            return ByteString.EMPTY;
        }
        if (rawVarint32 >= 0) {
            return readBytesSlowPath(rawVarint32);
        }
        throw InvalidProtocolBufferException.negativeSize();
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
        if (this.pos == this.bufferSize) {
            refillBuffer(1);
        }
        byte[] bArr = this.buffer;
        int i7 = this.pos;
        this.pos = i7 + 1;
        return bArr[i7];
    }

    @Override // com.google.protobuf.CodedInputStream
    public byte[] readRawBytes(int i7) throws IOException {
        int i9 = this.pos;
        if (i7 > this.bufferSize - i9 || i7 <= 0) {
            return readRawBytesSlowPath(i7, false);
        }
        int i10 = i7 + i9;
        this.pos = i10;
        return Arrays.copyOfRange(this.buffer, i9, i10);
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readRawLittleEndian32() throws IOException {
        int i7 = this.pos;
        if (this.bufferSize - i7 < 4) {
            refillBuffer(4);
            i7 = this.pos;
        }
        byte[] bArr = this.buffer;
        this.pos = i7 + 4;
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    @Override // com.google.protobuf.CodedInputStream
    public long readRawLittleEndian64() throws IOException {
        int i7 = this.pos;
        if (this.bufferSize - i7 < 8) {
            refillBuffer(8);
            i7 = this.pos;
        }
        byte[] bArr = this.buffer;
        this.pos = i7 + 8;
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    @Override // com.google.protobuf.CodedInputStream
    public int readRawVarint32() throws IOException {
        int i7;
        int i9 = this.pos;
        int i10 = this.bufferSize;
        if (i10 != i9) {
            byte[] bArr = this.buffer;
            int i11 = i9 + 1;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.pos = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                if (i13 < 0) {
                    i7 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        i7 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i7 = (-2080896) ^ i17;
                        } else {
                            i14 = i9 + 5;
                            byte b10 = bArr[i16];
                            int i18 = (i17 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i7 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i18;
                            }
                            i7 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.pos = i12;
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
        int i7 = this.pos;
        int i9 = this.bufferSize;
        if (i9 != i7) {
            byte[] bArr = this.buffer;
            int i10 = i7 + 1;
            byte b8 = bArr[i7];
            if (b8 >= 0) {
                this.pos = i10;
                return b8;
            }
            if (i9 - i10 >= 9) {
                int i11 = i7 + 2;
                int i12 = (bArr[i10] << 7) ^ b8;
                if (i12 < 0) {
                    j = i12 ^ (-128);
                } else {
                    int i13 = i7 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        j = i14 ^ 16256;
                        i11 = i13;
                    } else {
                        int i15 = i7 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            long j11 = (-2080896) ^ i16;
                            i11 = i15;
                            j = j11;
                        } else {
                            long j12 = i16;
                            i11 = i7 + 5;
                            long j13 = j12 ^ (((long) bArr[i15]) << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                int i17 = i7 + 6;
                                long j14 = j13 ^ (((long) bArr[i11]) << 35);
                                if (j14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    i11 = i7 + 7;
                                    j13 = j14 ^ (((long) bArr[i17]) << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i17 = i7 + 8;
                                        j14 = j13 ^ (((long) bArr[i11]) << 49);
                                        if (j14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i11 = i7 + 9;
                                            long j15 = (j14 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                int i18 = i7 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i11 = i18;
                                                }
                                            }
                                            j = j15;
                                        }
                                    }
                                }
                                j = j14 ^ j9;
                                i11 = i17;
                            }
                            j = j13 ^ j10;
                        }
                    }
                }
                this.pos = i11;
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
            int i7 = this.bufferSize;
            int i9 = this.pos;
            if (rawVarint32 <= i7 - i9) {
                String str = new String(this.buffer, i9, rawVarint32, Internal.UTF_8);
                this.pos += rawVarint32;
                return str;
            }
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (rawVarint32 > this.bufferSize) {
            return new String(readRawBytesSlowPath(rawVarint32, false), Internal.UTF_8);
        }
        refillBuffer(rawVarint32);
        String str2 = new String(this.buffer, this.pos, rawVarint32, Internal.UTF_8);
        this.pos += rawVarint32;
        return str2;
    }

    @Override // com.google.protobuf.CodedInputStream
    public String readStringRequireUtf8() throws IOException {
        byte[] rawBytesSlowPath;
        int rawVarint32 = readRawVarint32();
        int i7 = this.pos;
        int i9 = this.bufferSize;
        if (rawVarint32 <= i9 - i7 && rawVarint32 > 0) {
            rawBytesSlowPath = this.buffer;
            this.pos = i7 + rawVarint32;
        } else {
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            i7 = 0;
            if (rawVarint32 <= i9) {
                refillBuffer(rawVarint32);
                rawBytesSlowPath = this.buffer;
                this.pos = rawVarint32;
            } else {
                rawBytesSlowPath = readRawBytesSlowPath(rawVarint32, false);
            }
        }
        return p2.decodeUtf8(rawBytesSlowPath, i7, rawVarint32);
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
        this.totalBytesRetired = -this.pos;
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
        int i9 = this.bufferSize;
        int i10 = this.pos;
        if (i7 > i9 - i10 || i7 < 0) {
            skipRawBytesSlowPath(i7);
        } else {
            this.pos = i10 + i7;
        }
    }

    private A(InputStream inputStream, int i7) {
        super();
        this.currentLimit = Integer.MAX_VALUE;
        Internal.checkNotNull(inputStream, "input");
        this.input = inputStream;
        this.buffer = new byte[i7];
        this.bufferSize = 0;
        this.pos = 0;
        this.totalBytesRetired = 0;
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
