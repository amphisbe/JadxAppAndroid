package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
final class SampleMetadataQueue {
    private static final int SAMPLE_CAPACITY_INCREMENT = 1000;
    private int absoluteFirstIndex;
    private int length;
    private int readPosition;
    private int relativeFirstIndex;
    private Format upstreamFormat;
    private int upstreamSourceId;
    private int capacity = 1000;
    private int[] sourceIds = new int[1000];
    private long[] offsets = new long[1000];
    private long[] timesUs = new long[1000];
    private int[] flags = new int[1000];
    private int[] sizes = new int[1000];
    private TrackOutput.CryptoData[] cryptoDatas = new TrackOutput.CryptoData[1000];
    private Format[] formats = new Format[1000];
    private long largestDiscardedTimestampUs = Long.MIN_VALUE;
    private long largestQueuedTimestampUs = Long.MIN_VALUE;
    private boolean upstreamFormatRequired = true;
    private boolean upstreamKeyframeRequired = true;

    public static final class SampleExtrasHolder {
        public TrackOutput.CryptoData cryptoData;
        public long offset;
        public int size;
    }

    private long discardSamples(int i7) {
        this.largestDiscardedTimestampUs = Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(i7));
        int i9 = this.length - i7;
        this.length = i9;
        this.absoluteFirstIndex += i7;
        int i10 = this.relativeFirstIndex + i7;
        this.relativeFirstIndex = i10;
        int i11 = this.capacity;
        if (i10 >= i11) {
            this.relativeFirstIndex = i10 - i11;
        }
        int i12 = this.readPosition - i7;
        this.readPosition = i12;
        if (i12 < 0) {
            this.readPosition = 0;
        }
        if (i9 != 0) {
            return this.offsets[this.relativeFirstIndex];
        }
        int i13 = this.relativeFirstIndex;
        if (i13 != 0) {
            i11 = i13;
        }
        int i14 = i11 - 1;
        return this.offsets[i14] + ((long) this.sizes[i14]);
    }

    private int findSampleBefore(int i7, int i9, long j, boolean z3) {
        int i10 = -1;
        for (int i11 = 0; i11 < i9 && this.timesUs[i7] <= j; i11++) {
            if (!z3 || (this.flags[i7] & 1) != 0) {
                i10 = i11;
            }
            i7++;
            if (i7 == this.capacity) {
                i7 = 0;
            }
        }
        return i10;
    }

    private long getLargestTimestamp(int i7) {
        long jMax = Long.MIN_VALUE;
        if (i7 == 0) {
            return Long.MIN_VALUE;
        }
        int relativeIndex = getRelativeIndex(i7 - 1);
        for (int i9 = 0; i9 < i7; i9++) {
            jMax = Math.max(jMax, this.timesUs[relativeIndex]);
            if ((this.flags[relativeIndex] & 1) != 0) {
                break;
            }
            relativeIndex--;
            if (relativeIndex == -1) {
                relativeIndex = this.capacity - 1;
            }
        }
        return jMax;
    }

    private int getRelativeIndex(int i7) {
        int i9 = this.relativeFirstIndex + i7;
        int i10 = this.capacity;
        return i9 < i10 ? i9 : i9 - i10;
    }

    public synchronized int advanceTo(long j, boolean z3, boolean z7) {
        int relativeIndex = getRelativeIndex(this.readPosition);
        if (hasNextSample() && j >= this.timesUs[relativeIndex] && (j <= this.largestQueuedTimestampUs || z7)) {
            int iFindSampleBefore = findSampleBefore(relativeIndex, this.length - this.readPosition, j, z3);
            if (iFindSampleBefore == -1) {
                return -1;
            }
            this.readPosition += iFindSampleBefore;
            return iFindSampleBefore;
        }
        return -1;
    }

    public synchronized int advanceToEnd() {
        int i7;
        int i9 = this.length;
        i7 = i9 - this.readPosition;
        this.readPosition = i9;
        return i7;
    }

    public synchronized boolean attemptSplice(long j) {
        if (this.length == 0) {
            return j > this.largestDiscardedTimestampUs;
        }
        if (Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(this.readPosition)) >= j) {
            return false;
        }
        int i7 = this.length;
        int relativeIndex = getRelativeIndex(i7 - 1);
        while (i7 > this.readPosition && this.timesUs[relativeIndex] >= j) {
            i7--;
            relativeIndex--;
            if (relativeIndex == -1) {
                relativeIndex = this.capacity - 1;
            }
        }
        discardUpstreamSamples(this.absoluteFirstIndex + i7);
        return true;
    }

    public synchronized void commitSample(long j, int i7, long j9, int i9, TrackOutput.CryptoData cryptoData) {
        try {
            if (this.upstreamKeyframeRequired) {
                if ((i7 & 1) == 0) {
                    return;
                } else {
                    this.upstreamKeyframeRequired = false;
                }
            }
            Assertions.checkState(!this.upstreamFormatRequired);
            commitSampleTimestamp(j);
            int relativeIndex = getRelativeIndex(this.length);
            this.timesUs[relativeIndex] = j;
            long[] jArr = this.offsets;
            jArr[relativeIndex] = j9;
            this.sizes[relativeIndex] = i9;
            this.flags[relativeIndex] = i7;
            this.cryptoDatas[relativeIndex] = cryptoData;
            this.formats[relativeIndex] = this.upstreamFormat;
            this.sourceIds[relativeIndex] = this.upstreamSourceId;
            int i10 = this.length + 1;
            this.length = i10;
            int i11 = this.capacity;
            if (i10 == i11) {
                int i12 = i11 + 1000;
                int[] iArr = new int[i12];
                long[] jArr2 = new long[i12];
                long[] jArr3 = new long[i12];
                int[] iArr2 = new int[i12];
                int[] iArr3 = new int[i12];
                TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i12];
                Format[] formatArr = new Format[i12];
                int i13 = this.relativeFirstIndex;
                int i14 = i11 - i13;
                System.arraycopy(jArr, i13, jArr2, 0, i14);
                System.arraycopy(this.timesUs, this.relativeFirstIndex, jArr3, 0, i14);
                System.arraycopy(this.flags, this.relativeFirstIndex, iArr2, 0, i14);
                System.arraycopy(this.sizes, this.relativeFirstIndex, iArr3, 0, i14);
                System.arraycopy(this.cryptoDatas, this.relativeFirstIndex, cryptoDataArr, 0, i14);
                System.arraycopy(this.formats, this.relativeFirstIndex, formatArr, 0, i14);
                System.arraycopy(this.sourceIds, this.relativeFirstIndex, iArr, 0, i14);
                int i15 = this.relativeFirstIndex;
                System.arraycopy(this.offsets, 0, jArr2, i14, i15);
                System.arraycopy(this.timesUs, 0, jArr3, i14, i15);
                System.arraycopy(this.flags, 0, iArr2, i14, i15);
                System.arraycopy(this.sizes, 0, iArr3, i14, i15);
                System.arraycopy(this.cryptoDatas, 0, cryptoDataArr, i14, i15);
                System.arraycopy(this.formats, 0, formatArr, i14, i15);
                System.arraycopy(this.sourceIds, 0, iArr, i14, i15);
                this.offsets = jArr2;
                this.timesUs = jArr3;
                this.flags = iArr2;
                this.sizes = iArr3;
                this.cryptoDatas = cryptoDataArr;
                this.formats = formatArr;
                this.sourceIds = iArr;
                this.relativeFirstIndex = 0;
                this.length = this.capacity;
                this.capacity = i12;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void commitSampleTimestamp(long j) {
        this.largestQueuedTimestampUs = Math.max(this.largestQueuedTimestampUs, j);
    }

    public synchronized long discardTo(long j, boolean z3, boolean z7) {
        int i7;
        try {
            int i9 = this.length;
            if (i9 != 0) {
                long[] jArr = this.timesUs;
                int i10 = this.relativeFirstIndex;
                if (j >= jArr[i10]) {
                    if (z7 && (i7 = this.readPosition) != i9) {
                        i9 = i7 + 1;
                    }
                    int iFindSampleBefore = findSampleBefore(i10, i9, j, z3);
                    if (iFindSampleBefore == -1) {
                        return -1L;
                    }
                    return discardSamples(iFindSampleBefore);
                }
            }
            return -1L;
        } finally {
        }
    }

    public synchronized long discardToEnd() {
        int i7 = this.length;
        if (i7 == 0) {
            return -1L;
        }
        return discardSamples(i7);
    }

    public synchronized long discardToRead() {
        int i7 = this.readPosition;
        if (i7 == 0) {
            return -1L;
        }
        return discardSamples(i7);
    }

    public long discardUpstreamSamples(int i7) {
        int writeIndex = getWriteIndex() - i7;
        Assertions.checkArgument(writeIndex >= 0 && writeIndex <= this.length - this.readPosition);
        int i9 = this.length - writeIndex;
        this.length = i9;
        this.largestQueuedTimestampUs = Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(i9));
        int i10 = this.length;
        if (i10 == 0) {
            return 0L;
        }
        int relativeIndex = getRelativeIndex(i10 - 1);
        return this.offsets[relativeIndex] + ((long) this.sizes[relativeIndex]);
    }

    public synchronized boolean format(Format format) {
        if (format == null) {
            this.upstreamFormatRequired = true;
            return false;
        }
        this.upstreamFormatRequired = false;
        if (Util.areEqual(format, this.upstreamFormat)) {
            return false;
        }
        this.upstreamFormat = format;
        return true;
    }

    public int getFirstIndex() {
        return this.absoluteFirstIndex;
    }

    public synchronized long getFirstTimestampUs() {
        return this.length == 0 ? Long.MIN_VALUE : this.timesUs[this.relativeFirstIndex];
    }

    public synchronized long getLargestQueuedTimestampUs() {
        return this.largestQueuedTimestampUs;
    }

    public int getReadIndex() {
        return this.absoluteFirstIndex + this.readPosition;
    }

    public synchronized Format getUpstreamFormat() {
        return this.upstreamFormatRequired ? null : this.upstreamFormat;
    }

    public int getWriteIndex() {
        return this.absoluteFirstIndex + this.length;
    }

    public synchronized boolean hasNextSample() {
        return this.readPosition != this.length;
    }

    public int peekSourceId() {
        return hasNextSample() ? this.sourceIds[getRelativeIndex(this.readPosition)] : this.upstreamSourceId;
    }

    public synchronized int read(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z3, boolean z7, Format format, SampleExtrasHolder sampleExtrasHolder) {
        if (!hasNextSample()) {
            if (z7) {
                decoderInputBuffer.setFlags(4);
                return -4;
            }
            Format format2 = this.upstreamFormat;
            if (format2 == null || (!z3 && format2 == format)) {
                return -3;
            }
            formatHolder.format = format2;
            return -5;
        }
        int relativeIndex = getRelativeIndex(this.readPosition);
        if (!z3 && this.formats[relativeIndex] == format) {
            if (decoderInputBuffer.isFlagsOnly()) {
                return -3;
            }
            decoderInputBuffer.timeUs = this.timesUs[relativeIndex];
            decoderInputBuffer.setFlags(this.flags[relativeIndex]);
            sampleExtrasHolder.size = this.sizes[relativeIndex];
            sampleExtrasHolder.offset = this.offsets[relativeIndex];
            sampleExtrasHolder.cryptoData = this.cryptoDatas[relativeIndex];
            this.readPosition++;
            return -4;
        }
        formatHolder.format = this.formats[relativeIndex];
        return -5;
    }

    public void reset(boolean z3) {
        this.length = 0;
        this.absoluteFirstIndex = 0;
        this.relativeFirstIndex = 0;
        this.readPosition = 0;
        this.upstreamKeyframeRequired = true;
        this.largestDiscardedTimestampUs = Long.MIN_VALUE;
        this.largestQueuedTimestampUs = Long.MIN_VALUE;
        if (z3) {
            this.upstreamFormat = null;
            this.upstreamFormatRequired = true;
        }
    }

    public synchronized void rewind() {
        this.readPosition = 0;
    }

    public synchronized boolean setReadPosition(int i7) {
        int i9 = this.absoluteFirstIndex;
        if (i9 > i7 || i7 > this.length + i9) {
            return false;
        }
        this.readPosition = i7 - i9;
        return true;
    }

    public void sourceId(int i7) {
        this.upstreamSourceId = i7;
    }
}
