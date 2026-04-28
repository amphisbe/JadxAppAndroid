package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F extends CodedOutputStream {
    final byte[] buffer;
    final int limit;
    int position;
    int totalBytesWritten;

    public F(int i7) {
        super();
        if (i7 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i7, 20)];
        this.buffer = bArr;
        this.limit = bArr.length;
    }

    public final void buffer(byte b8) {
        byte[] bArr = this.buffer;
        int i7 = this.position;
        this.position = i7 + 1;
        bArr[i7] = b8;
        this.totalBytesWritten++;
    }

    public final void bufferFixed32NoTag(int i7) {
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
        this.totalBytesWritten += 4;
    }

    public final void bufferFixed64NoTag(long j) {
        byte[] bArr = this.buffer;
        int i7 = this.position;
        int i9 = i7 + 1;
        this.position = i9;
        bArr[i7] = (byte) (j & 255);
        int i10 = i7 + 2;
        this.position = i10;
        bArr[i9] = (byte) ((j >> 8) & 255);
        int i11 = i7 + 3;
        this.position = i11;
        bArr[i10] = (byte) ((j >> 16) & 255);
        int i12 = i7 + 4;
        this.position = i12;
        bArr[i11] = (byte) (255 & (j >> 24));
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
        this.totalBytesWritten += 8;
    }

    public final void bufferInt32NoTag(int i7) {
        if (i7 >= 0) {
            bufferUInt32NoTag(i7);
        } else {
            bufferUInt64NoTag(i7);
        }
    }

    public final void bufferTag(int i7, int i9) {
        bufferUInt32NoTag(WireFormat.makeTag(i7, i9));
    }

    public final void bufferUInt32NoTag(int i7) {
        if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
            while ((i7 & (-128)) != 0) {
                byte[] bArr = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                bArr[i9] = (byte) ((i7 & 127) | 128);
                this.totalBytesWritten++;
                i7 >>>= 7;
            }
            byte[] bArr2 = this.buffer;
            int i10 = this.position;
            this.position = i10 + 1;
            bArr2[i10] = (byte) i7;
            this.totalBytesWritten++;
            return;
        }
        long j = this.position;
        while ((i7 & (-128)) != 0) {
            byte[] bArr3 = this.buffer;
            int i11 = this.position;
            this.position = i11 + 1;
            j2.putByte(bArr3, i11, (byte) ((i7 & 127) | 128));
            i7 >>>= 7;
        }
        byte[] bArr4 = this.buffer;
        int i12 = this.position;
        this.position = i12 + 1;
        j2.putByte(bArr4, i12, (byte) i7);
        this.totalBytesWritten += (int) (((long) this.position) - j);
    }

    public final void bufferUInt64NoTag(long j) {
        if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.buffer;
                int i7 = this.position;
                this.position = i7 + 1;
                bArr[i7] = (byte) ((((int) j) & 127) | 128);
                this.totalBytesWritten++;
                j >>>= 7;
            }
            byte[] bArr2 = this.buffer;
            int i9 = this.position;
            this.position = i9 + 1;
            bArr2[i9] = (byte) j;
            this.totalBytesWritten++;
            return;
        }
        long j9 = this.position;
        while ((j & (-128)) != 0) {
            byte[] bArr3 = this.buffer;
            int i10 = this.position;
            this.position = i10 + 1;
            j2.putByte(bArr3, i10, (byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        byte[] bArr4 = this.buffer;
        int i11 = this.position;
        this.position = i11 + 1;
        j2.putByte(bArr4, i11, (byte) j);
        this.totalBytesWritten += (int) (((long) this.position) - j9);
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int getTotalBytesWritten() {
        return this.totalBytesWritten;
    }

    @Override // com.google.protobuf.CodedOutputStream
    public final int spaceLeft() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }
}
