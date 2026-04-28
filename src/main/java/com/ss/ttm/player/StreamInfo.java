package com.ss.ttm.player;

import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public class StreamInfo {
    private int mBitrate;
    private int mChannels;
    private String mCodecName;
    private long mDuration;
    private int mFrameRate;
    private int mHeight;
    private int mRotation;
    private int mSampleRate;
    private int mStreamIndex;
    private int mStreamType;
    private int mWidth;

    @CalledByNative
    public StreamInfo(int i7, int i9, String str, int i10, int i11, int i12, int i13, int i14, int i15, long j, int i16) {
        this.mStreamType = i7;
        this.mStreamIndex = i9;
        this.mCodecName = str;
        this.mFrameRate = i10;
        this.mBitrate = i11;
        this.mWidth = i12;
        this.mHeight = i13;
        this.mSampleRate = i14;
        this.mChannels = i15;
        this.mDuration = j;
        this.mRotation = i16;
    }

    public MediaPlayer.TrackInfo convertToTrackInfo() {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setInteger(MediaFormat.KEY_TRACK_ID, this.mStreamIndex);
        mediaFormat.setInteger(MediaFormat.KEY_FRAME_RATE, this.mFrameRate);
        mediaFormat.setInteger("bitrate", this.mBitrate);
        mediaFormat.setInteger("width", this.mWidth);
        mediaFormat.setInteger("height", this.mHeight);
        mediaFormat.setInteger(MediaFormat.KEY_SAMPLE_RATE, this.mSampleRate);
        mediaFormat.setInteger(MediaFormat.KEY_CHANNEL_COUNT, this.mChannels);
        mediaFormat.setLong("duration", this.mDuration);
        mediaFormat.setLong(MediaFormat.KEY_ROTATION, this.mRotation);
        mediaFormat.setString(MediaFormat.KEY_CODEC_NAME, this.mCodecName);
        return new MediaPlayer.TrackInfo(this.mStreamType, mediaFormat);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StreamInfo{mStreamType=");
        sb2.append(this.mStreamType);
        sb2.append(", mStreamIndex=");
        sb2.append(this.mStreamIndex);
        sb2.append(", mCodecName='");
        sb2.append(this.mCodecName);
        sb2.append("', mFrameRate=");
        sb2.append(this.mFrameRate);
        sb2.append(", mBitrate=");
        sb2.append(this.mBitrate);
        sb2.append(", mWidth=");
        sb2.append(this.mWidth);
        sb2.append(", mHeight=");
        sb2.append(this.mHeight);
        sb2.append(", mSampleRate=");
        sb2.append(this.mSampleRate);
        sb2.append(", mChannels=");
        sb2.append(this.mChannels);
        sb2.append(", mDuration=");
        sb2.append(this.mDuration);
        sb2.append(", mRotation=");
        return e.h(sb2, this.mRotation, '}');
    }
}
