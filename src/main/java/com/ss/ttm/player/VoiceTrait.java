package com.ss.ttm.player;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public abstract class VoiceTrait extends TraitObject {
    public static final int AV_PCM_FMT_DBL = 4;
    public static final int AV_PCM_FMT_DBLP = 9;
    public static final int AV_PCM_FMT_FLT = 3;
    public static final int AV_PCM_FMT_FLTP = 8;
    public static final int AV_PCM_FMT_NONE = -1;
    public static final int AV_PCM_FMT_S16 = 1;
    public static final int AV_PCM_FMT_S16P = 6;
    public static final int AV_PCM_FMT_S32 = 2;
    public static final int AV_PCM_FMT_S32P = 7;
    public static final int AV_PCM_FMT_U8 = 0;
    public static final int AV_PCM_FMT_U8P = 5;
    public static final int Version0 = 0;

    public static class AudioFrameInfo {
        public ByteBuffer[] mBuffers;
        public int mSamples;
        public long mTimestamp;
    }

    public static class AudioMediaInfo {
        public int mBytePerSample;
        public int mChannels;
        public int mDuration;
        public int mFormat;
        public int mFrameSampleNB;
        public int mIsPacked;
        public int mSampleRate;

        @CalledByNative
        public AudioMediaInfo(int i7, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.mSampleRate = i7;
            this.mFrameSampleNB = i9;
            this.mBytePerSample = i10;
            this.mChannels = i11;
            this.mFormat = i12;
            this.mIsPacked = i13;
            this.mDuration = i14;
        }
    }

    public VoiceTrait(int i7, long j) {
        super(i7, j);
    }

    @CalledByNative
    public abstract void audioClose();

    @CalledByNative
    public abstract void audioFlush();

    @CalledByNative
    public abstract int audioOpen(AudioMediaInfo audioMediaInfo);

    @CalledByNative
    public abstract void audioPause();

    @CalledByNative
    public abstract void audioResume();

    @CalledByNative
    public abstract int audioWrite(AudioFrameInfo audioFrameInfo);

    @CalledByNative
    public abstract int getLatency();

    public VoiceTrait(int i7, int i9, long j) {
        super(i7, i9, j);
    }
}
