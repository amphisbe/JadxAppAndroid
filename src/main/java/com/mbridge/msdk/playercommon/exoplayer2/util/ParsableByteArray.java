package com.mbridge.msdk.playercommon.exoplayer2.util;

import Z1.a;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public char peekChar() {
        byte[] bArr = this.data;
        int i7 = this.position;
        return (char) ((bArr[i7 + 1] & 255) | ((bArr[i7] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.data[this.position] & 255;
    }

    public void readBytes(ParsableBitArray parsableBitArray, int i7) {
        readBytes(parsableBitArray.data, 0, i7);
        parsableBitArray.setPosition(0);
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24);
        int i10 = i7 + 3;
        int i11 = i9 | ((bArr[i7 + 2] & 255) << 8);
        this.position = i7 + 4;
        return (bArr[i10] & 255) | i11;
    }

    public int readInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 2;
        int i10 = ((bArr[i7 + 1] & 255) << 8) | (((bArr[i7] & 255) << 24) >> 8);
        this.position = i7 + 3;
        return (bArr[i9] & 255) | i10;
    }

    public String readLine() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i7 = this.position;
        while (i7 < this.limit && !Util.isLinebreak(this.data[i7])) {
            i7++;
        }
        int i9 = this.position;
        if (i7 - i9 >= 3) {
            byte[] bArr = this.data;
            if (bArr[i9] == -17 && bArr[i9 + 1] == -69 && bArr[i9 + 2] == -65) {
                this.position = i9 + 3;
            }
        }
        byte[] bArr2 = this.data;
        int i10 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr2, i10, i7 - i10);
        this.position = i7;
        int i11 = this.limit;
        if (i7 == i11) {
            return strFromUtf8Bytes;
        }
        byte[] bArr3 = this.data;
        if (bArr3[i7] == 13) {
            int i12 = i7 + 1;
            this.position = i12;
            if (i12 == i11) {
                return strFromUtf8Bytes;
            }
        }
        int i13 = this.position;
        if (bArr3[i13] == 10) {
            this.position = i13 + 1;
        }
        return strFromUtf8Bytes;
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        int i10 = i7 + 3;
        int i11 = i9 | ((bArr[i7 + 2] & 255) << 16);
        this.position = i7 + 4;
        return ((bArr[i10] & 255) << 24) | i11;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 2;
        int i10 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        this.position = i7 + 3;
        return ((bArr[i9] & 255) << 16) | i10;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 7;
        long j = (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
        this.position = i7 + 8;
        return ((((long) bArr[i9]) & 255) << 56) | j;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 1;
        int i10 = bArr[i7] & 255;
        this.position = i7 + 2;
        return (short) (((bArr[i9] & 255) << 8) | i10);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 3;
        long j = (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16);
        this.position = i7 + 4;
        return ((((long) bArr[i9]) & 255) << 24) | j;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 2;
        int i10 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        this.position = i7 + 3;
        return ((bArr[i9] & 255) << 16) | i10;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException(AbstractC3879d.k(littleEndianInt, "Top bit not zero: "));
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 1;
        int i10 = bArr[i7] & 255;
        this.position = i7 + 2;
        return ((bArr[i9] & 255) << 8) | i10;
    }

    public long readLong() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 7;
        long j = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        this.position = i7 + 8;
        return (((long) bArr[i9]) & 255) | j;
    }

    public String readNullTerminatedString(int i7) {
        if (i7 == 0) {
            return "";
        }
        int i9 = this.position;
        int i10 = (i9 + i7) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.data, i9, (i10 >= this.limit || this.data[i10] != 0) ? i7 : i7 - 1);
        this.position += i7;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 1;
        int i10 = (bArr[i7] & 255) << 8;
        this.position = i7 + 2;
        return (short) ((bArr[i9] & 255) | i10);
    }

    public String readString(int i7) {
        return readString(i7, Charset.forName("UTF-8"));
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] bArr = this.data;
        int i7 = this.position;
        this.position = i7 + 1;
        return bArr[i7] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = (bArr[i7 + 1] & 255) | ((bArr[i7] & 255) << 8);
        this.position = i7 + 4;
        return i9;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 3;
        long j = ((((long) bArr[i7]) & 255) << 24) | ((((long) bArr[i7 + 1]) & 255) << 16) | ((((long) bArr[i7 + 2]) & 255) << 8);
        this.position = i7 + 4;
        return (((long) bArr[i9]) & 255) | j;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 2;
        int i10 = ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7] & 255) << 16);
        this.position = i7 + 3;
        return (bArr[i9] & 255) | i10;
    }

    public int readUnsignedIntToInt() {
        int i7 = readInt();
        if (i7 >= 0) {
            return i7;
        }
        throw new IllegalStateException(AbstractC3879d.k(i7, "Top bit not zero: "));
    }

    public long readUnsignedLongToLong() {
        long j = readLong();
        if (j >= 0) {
            return j;
        }
        throw new IllegalStateException(a.f(j, "Top bit not zero: "));
    }

    public int readUnsignedShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i9 = i7 + 1;
        int i10 = (bArr[i7] & 255) << 8;
        this.position = i7 + 2;
        return (bArr[i9] & 255) | i10;
    }

    public long readUtf8EncodedLong() {
        int i7;
        int i9;
        long j = this.data[this.position];
        int i10 = 7;
        while (true) {
            if (i10 < 0) {
                break;
            }
            int i11 = 1 << i10;
            if ((((long) i11) & j) != 0) {
                i10--;
            } else if (i10 < 6) {
                j &= (long) (i11 - 1);
                i9 = 7 - i10;
            } else if (i10 == 7) {
                i9 = 1;
            }
        }
        i9 = 0;
        if (i9 == 0) {
            throw new NumberFormatException(a.f(j, "Invalid UTF-8 sequence first byte: "));
        }
        for (i7 = 1; i7 < i9; i7++) {
            byte b8 = this.data[this.position + i7];
            if ((b8 & 192) != 128) {
                throw new NumberFormatException(a.f(j, "Invalid UTF-8 sequence continuation byte: "));
            }
            j = (j << 6) | ((long) (b8 & 63));
        }
        this.position += i9;
        return j;
    }

    public void reset(int i7) {
        reset(capacity() < i7 ? new byte[i7] : this.data, i7);
    }

    public void setLimit(int i7) {
        Assertions.checkArgument(i7 >= 0 && i7 <= this.data.length);
        this.limit = i7;
    }

    public void setPosition(int i7) {
        Assertions.checkArgument(i7 >= 0 && i7 <= this.limit);
        this.position = i7;
    }

    public void skipBytes(int i7) {
        setPosition(this.position + i7);
    }

    public ParsableByteArray(int i7) {
        this.data = new byte[i7];
        this.limit = i7;
    }

    public String readString(int i7, Charset charset) {
        String str = new String(this.data, this.position, i7, charset);
        this.position += i7;
        return str;
    }

    public void reset(byte[] bArr, int i7) {
        this.data = bArr;
        this.limit = i7;
        this.position = 0;
    }

    public void readBytes(byte[] bArr, int i7, int i9) {
        System.arraycopy(this.data, this.position, bArr, i7, i9);
        this.position += i9;
    }

    public ParsableByteArray(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    public void readBytes(ByteBuffer byteBuffer, int i7) {
        byteBuffer.put(this.data, this.position, i7);
        this.position += i7;
    }

    public void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public String readNullTerminatedString() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i7 = this.position;
        while (i7 < this.limit && this.data[i7] != 0) {
            i7++;
        }
        byte[] bArr = this.data;
        int i9 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i9, i7 - i9);
        this.position = i7;
        if (i7 < this.limit) {
            this.position = i7 + 1;
        }
        return strFromUtf8Bytes;
    }

    public ParsableByteArray(byte[] bArr, int i7) {
        this.data = bArr;
        this.limit = i7;
    }
}
