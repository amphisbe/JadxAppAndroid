package com.mbridge.msdk.playercommon.exoplayer2.util;

/* JADX INFO: loaded from: classes3.dex */
public final class FlacStreamInfo {
    public final int bitsPerSample;
    public final int channels;
    public final int maxBlockSize;
    public final int maxFrameSize;
    public final int minBlockSize;
    public final int minFrameSize;
    public final int sampleRate;
    public final long totalSamples;

    public FlacStreamInfo(byte[] bArr, int i7) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.setPosition(i7 * 8);
        this.minBlockSize = parsableBitArray.readBits(16);
        this.maxBlockSize = parsableBitArray.readBits(16);
        this.minFrameSize = parsableBitArray.readBits(24);
        this.maxFrameSize = parsableBitArray.readBits(24);
        this.sampleRate = parsableBitArray.readBits(20);
        this.channels = parsableBitArray.readBits(3) + 1;
        this.bitsPerSample = parsableBitArray.readBits(5) + 1;
        this.totalSamples = ((((long) parsableBitArray.readBits(4)) & 15) << 32) | (((long) parsableBitArray.readBits(32)) & 4294967295L);
    }

    public int bitRate() {
        return this.bitsPerSample * this.sampleRate;
    }

    public long durationUs() {
        return (this.totalSamples * 1000000) / ((long) this.sampleRate);
    }

    public long getApproxBytesPerFrame() {
        long j;
        long j9;
        int i7 = this.maxFrameSize;
        if (i7 > 0) {
            j = (((long) i7) + ((long) this.minFrameSize)) / 2;
            j9 = 1;
        } else {
            int i9 = this.minBlockSize;
            j = ((((i9 != this.maxBlockSize || i9 <= 0) ? 4096L : i9) * ((long) this.channels)) * ((long) this.bitsPerSample)) / 8;
            j9 = 64;
        }
        return j + j9;
    }

    public long getSampleIndex(long j) {
        return Util.constrainValue((j * ((long) this.sampleRate)) / 1000000, 0L, this.totalSamples - 1);
    }

    public int maxDecodedFrameSize() {
        return (this.bitsPerSample / 8) * this.maxBlockSize * this.channels;
    }

    public FlacStreamInfo(int i7, int i9, int i10, int i11, int i12, int i13, int i14, long j) {
        this.minBlockSize = i7;
        this.maxBlockSize = i9;
        this.minFrameSize = i10;
        this.maxFrameSize = i11;
        this.sampleRate = i12;
        this.channels = i13;
        this.bitsPerSample = i14;
        this.totalSamples = j;
    }
}
