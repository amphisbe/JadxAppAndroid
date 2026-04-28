package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class Sniffer {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    private long readUint(ExtractorInput extractorInput) throws InterruptedException, IOException {
        int i7 = 0;
        extractorInput.peekFully(this.scratch.data, 0, 1);
        int i9 = this.scratch.data[0] & 255;
        if (i9 == 0) {
            return Long.MIN_VALUE;
        }
        int i10 = 128;
        int i11 = 0;
        while ((i9 & i10) == 0) {
            i10 >>= 1;
            i11++;
        }
        int i12 = i9 & (~i10);
        extractorInput.peekFully(this.scratch.data, 1, i11);
        while (i7 < i11) {
            i7++;
            i12 = (this.scratch.data[i7] & 255) + (i12 << 8);
        }
        this.peekLength = i11 + 1 + this.peekLength;
        return i12;
    }

    public boolean sniff(ExtractorInput extractorInput) throws InterruptedException, IOException {
        long length = extractorInput.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i7 = (int) j;
        extractorInput.peekFully(this.scratch.data, 0, 4);
        long unsignedInt = this.scratch.readUnsignedInt();
        this.peekLength = 4;
        while (unsignedInt != 440786851) {
            int i9 = this.peekLength + 1;
            this.peekLength = i9;
            if (i9 == i7) {
                return false;
            }
            extractorInput.peekFully(this.scratch.data, 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.scratch.data[0] & 255));
        }
        long uint = readUint(extractorInput);
        long j9 = this.peekLength;
        if (uint == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j9 + uint >= length) {
            return false;
        }
        while (true) {
            long j10 = this.peekLength;
            long j11 = j9 + uint;
            if (j10 >= j11) {
                return j10 == j11;
            }
            if (readUint(extractorInput) == Long.MIN_VALUE) {
                return false;
            }
            long uint2 = readUint(extractorInput);
            if (uint2 < 0 || uint2 > 2147483647L) {
                break;
            }
            if (uint2 != 0) {
                int i10 = (int) uint2;
                extractorInput.advancePeekPosition(i10);
                this.peekLength += i10;
            }
        }
        return false;
    }
}
