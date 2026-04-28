package com.ss.ttm.player;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public abstract class MediaTransport extends NativeObject {
    public static final int FILTER_AUDIO = 2;
    public static final int FILTER_VIDEO = 1;

    @Keep
    public static class MediaPacket {
        public static final int CODEC_ID_AAC = 2;
        public static final int CODEC_ID_BYTE_VC1 = 1;
        public static final int CODEC_ID_H264 = 0;
        public static final int FLAG_CONFIG_FRAME = 1;
        public static final int FLAG_IS_DECODED_ONLY = 3;
        public static final int FLAG_KEY_FRAME = 2;
        public ByteBuffer mBuffer;
        public int mCodecId;
        public int mFlags;
        public boolean mIsAccessUnit;
        public boolean mIsVideo;
        public int mOffset;
        public long mPresentationTimeMs;
        public int mSize;

        @CalledByNative("MediaPacket")
        public MediaPacket() {
        }

        @CalledByNative("MediaPacket")
        public void set(ByteBuffer byteBuffer, boolean z3, boolean z7, int i7, int i9, long j, int i10, int i11) {
            this.mBuffer = byteBuffer;
            this.mOffset = i7;
            this.mSize = i9;
            this.mPresentationTimeMs = j;
            this.mFlags = i10;
            this.mIsVideo = z3;
            this.mCodecId = i11;
            this.mIsAccessUnit = z7;
        }
    }

    private native void nativeSetFilterType(int i7);

    @CalledByNative
    public abstract void sendPacket(MediaPacket mediaPacket);

    public void setFilterType(int i7) {
        nativeSetFilterType(i7);
    }
}
