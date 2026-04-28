package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class VarintReader {
    private static final int STATE_BEGIN_READING = 0;
    private static final int STATE_READ_CONTENTS = 1;
    private static final long[] VARINT_LENGTH_MASKS = {128, 64, 32, 16, 8, 4, 2, 1};
    private int length;
    private final byte[] scratch = new byte[8];
    private int state;

    public static long assembleVarint(byte[] bArr, int i7, boolean z3) {
        long j = ((long) bArr[0]) & 255;
        if (z3) {
            j &= ~VARINT_LENGTH_MASKS[i7 - 1];
        }
        for (int i9 = 1; i9 < i7; i9++) {
            j = (j << 8) | (((long) bArr[i9]) & 255);
        }
        return j;
    }

    public static int parseUnsignedVarintLength(int i7) {
        long j;
        int i9 = 0;
        do {
            long[] jArr = VARINT_LENGTH_MASKS;
            if (i9 >= jArr.length) {
                return -1;
            }
            j = jArr[i9] & ((long) i7);
            i9++;
        } while (j == 0);
        return i9;
    }

    public int getLastLength() {
        return this.length;
    }

    public long readUnsignedVarint(ExtractorInput extractorInput, boolean z3, boolean z7, int i7) throws InterruptedException, IOException {
        if (this.state == 0) {
            if (!extractorInput.readFully(this.scratch, 0, 1, z3)) {
                return -1L;
            }
            int unsignedVarintLength = parseUnsignedVarintLength(this.scratch[0] & 255);
            this.length = unsignedVarintLength;
            if (unsignedVarintLength == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.state = 1;
        }
        int i9 = this.length;
        if (i9 > i7) {
            this.state = 0;
            return -2L;
        }
        if (i9 != 1) {
            extractorInput.readFully(this.scratch, 1, i9 - 1);
        }
        this.state = 0;
        return assembleVarint(this.scratch, this.length, z7);
    }

    public void reset() {
        this.state = 0;
        this.length = 0;
    }
}
