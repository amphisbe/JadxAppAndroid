package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.google.protobuf.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3124w1 extends InputStream {
    private AbstractC3110s currentPiece;
    private int currentPieceIndex;
    private int currentPieceOffsetInRope;
    private int currentPieceSize;
    private int mark;
    private C3121v1 pieceIterator;
    final /* synthetic */ C3127x1 this$0;

    public C3124w1(C3127x1 c3127x1) {
        this.this$0 = c3127x1;
        initialize();
    }

    private void advanceIfCurrentPieceFullyRead() {
        if (this.currentPiece != null) {
            int i7 = this.currentPieceIndex;
            int i9 = this.currentPieceSize;
            if (i7 == i9) {
                this.currentPieceOffsetInRope += i9;
                this.currentPieceIndex = 0;
                if (!this.pieceIterator.hasNext()) {
                    this.currentPiece = null;
                    this.currentPieceSize = 0;
                } else {
                    AbstractC3110s next = this.pieceIterator.next();
                    this.currentPiece = next;
                    this.currentPieceSize = next.size();
                }
            }
        }
    }

    private int availableInternal() {
        return this.this$0.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
    }

    private void initialize() {
        C3121v1 c3121v1 = new C3121v1(this.this$0, null);
        this.pieceIterator = c3121v1;
        AbstractC3110s next = c3121v1.next();
        this.currentPiece = next;
        this.currentPieceSize = next.size();
        this.currentPieceIndex = 0;
        this.currentPieceOffsetInRope = 0;
    }

    private int readSkipInternal(byte[] bArr, int i7, int i9) {
        int i10 = i9;
        while (i10 > 0) {
            advanceIfCurrentPieceFullyRead();
            if (this.currentPiece == null) {
                break;
            }
            int iMin = Math.min(this.currentPieceSize - this.currentPieceIndex, i10);
            if (bArr != null) {
                this.currentPiece.copyTo(bArr, this.currentPieceIndex, i7, iMin);
                i7 += iMin;
            }
            this.currentPieceIndex += iMin;
            i10 -= iMin;
        }
        return i9 - i10;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return availableInternal();
    }

    @Override // java.io.InputStream
    public void mark(int i7) {
        this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i9) {
        bArr.getClass();
        if (i7 < 0 || i9 < 0 || i9 > bArr.length - i7) {
            throw new IndexOutOfBoundsException();
        }
        int skipInternal = readSkipInternal(bArr, i7, i9);
        if (skipInternal != 0) {
            return skipInternal;
        }
        if (i9 > 0 || availableInternal() == 0) {
            return -1;
        }
        return skipInternal;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        initialize();
        readSkipInternal(null, 0, this.mark);
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (j < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (j > 2147483647L) {
            j = 2147483647L;
        }
        return readSkipInternal(null, 0, (int) j);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        advanceIfCurrentPieceFullyRead();
        AbstractC3110s abstractC3110s = this.currentPiece;
        if (abstractC3110s == null) {
            return -1;
        }
        int i7 = this.currentPieceIndex;
        this.currentPieceIndex = i7 + 1;
        return abstractC3110s.byteAt(i7) & 255;
    }
}
