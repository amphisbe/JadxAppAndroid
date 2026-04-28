package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataSource dataSource;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[65536];
    private final byte[] scratchSpace = new byte[4096];

    public DefaultExtractorInput(DataSource dataSource, long j, long j9) {
        this.dataSource = dataSource;
        this.position = j;
        this.streamLength = j9;
    }

    private void commitBytesRead(int i7) {
        if (i7 != -1) {
            this.position += (long) i7;
        }
    }

    private void ensureSpaceForPeek(int i7) {
        int i9 = this.peekBufferPosition + i7;
        byte[] bArr = this.peekBuffer;
        if (i9 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, Util.constrainValue(bArr.length * 2, 65536 + i9, i9 + PEEK_MAX_FREE_SPACE));
        }
    }

    private int readFromDataSource(byte[] bArr, int i7, int i9, int i10, boolean z3) throws InterruptedException, IOException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int i11 = this.dataSource.read(bArr, i7 + i10, i9 - i10);
        if (i11 != -1) {
            return i10 + i11;
        }
        if (i10 == 0 && z3) {
            return -1;
        }
        throw new EOFException();
    }

    private int readFromPeekBuffer(byte[] bArr, int i7, int i9) {
        int i10 = this.peekBufferLength;
        if (i10 == 0) {
            return 0;
        }
        int iMin = Math.min(i10, i9);
        System.arraycopy(this.peekBuffer, 0, bArr, i7, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int skipFromPeekBuffer(int i7) {
        int iMin = Math.min(this.peekBufferLength, i7);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i7) {
        int i9 = this.peekBufferLength - i7;
        this.peekBufferLength = i9;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i9 < bArr.length - PEEK_MAX_FREE_SPACE ? new byte[65536 + i9] : bArr;
        System.arraycopy(bArr, i7, bArr2, 0, i9);
        this.peekBuffer = bArr2;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean advancePeekPosition(int i7, boolean z3) throws InterruptedException, IOException {
        ensureSpaceForPeek(i7);
        int iMin = Math.min(this.peekBufferLength - this.peekBufferPosition, i7);
        while (iMin < i7) {
            iMin = readFromDataSource(this.peekBuffer, this.peekBufferPosition, i7, iMin, z3);
            if (iMin == -1) {
                return false;
            }
        }
        int i9 = this.peekBufferPosition + i7;
        this.peekBufferPosition = i9;
        this.peekBufferLength = Math.max(this.peekBufferLength, i9);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.streamLength;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.position;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i7, int i9, boolean z3) throws InterruptedException, IOException {
        if (!advancePeekPosition(i9, z3)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i9, bArr, i7, i9);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public int read(byte[] bArr, int i7, int i9) throws InterruptedException, IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i7, i9);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromDataSource(bArr, i7, i9, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i7, int i9, boolean z3) throws InterruptedException, IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i7, i9);
        while (fromPeekBuffer < i9 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromDataSource(bArr, i7, i9, fromPeekBuffer, z3);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long j, E e2) throws Throwable {
        Assertions.checkArgument(j >= 0);
        this.position = j;
        throw e2;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public int skip(int i7) throws InterruptedException, IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i7);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            iSkipFromPeekBuffer = readFromDataSource(bArr, 0, Math.min(i7, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public boolean skipFully(int i7, boolean z3) throws InterruptedException, IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i7);
        while (iSkipFromPeekBuffer < i7 && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromDataSource(this.scratchSpace, -iSkipFromPeekBuffer, Math.min(i7, this.scratchSpace.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z3);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i7, int i9) throws InterruptedException, IOException {
        peekFully(bArr, i7, i9, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i7, int i9) throws InterruptedException, IOException {
        readFully(bArr, i7, i9, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void advancePeekPosition(int i7) throws InterruptedException, IOException {
        advancePeekPosition(i7, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public void skipFully(int i7) throws InterruptedException, IOException {
        skipFully(i7, false);
    }
}
