package com.bytedance.vcloud.abrmodule;

/* JADX INFO: loaded from: classes2.dex */
public class ABRAudioStream implements IAudioStream {
    public int mBandWidth;
    private String mCodec;
    private int mRealBitrate;
    private int mSampleRate;
    private int mSegmentDuration;
    private String mStreamId = "";

    @Override // com.bytedance.vcloud.abrmodule.IStream
    public int getBandwidth() {
        return this.mBandWidth;
    }

    @Override // com.bytedance.vcloud.abrmodule.IStream
    public String getCodec() {
        return this.mCodec;
    }

    @Override // com.bytedance.vcloud.abrmodule.IStream
    public int getRealBitrate() {
        return this.mRealBitrate;
    }

    @Override // com.bytedance.vcloud.abrmodule.IAudioStream
    public int getSampleRate() {
        return this.mSampleRate;
    }

    @Override // com.bytedance.vcloud.abrmodule.IStream
    public int getSegmentDuration() {
        return this.mSegmentDuration;
    }

    @Override // com.bytedance.vcloud.abrmodule.IStream
    public String getStreamId() {
        return this.mStreamId;
    }

    public void setBandWidth(int i7) {
        this.mBandWidth = i7;
    }

    public void setCodec(String str) {
        this.mCodec = str;
    }

    public void setRealBitrate(int i7) {
        this.mRealBitrate = i7;
    }

    public void setSampleRate(int i7) {
        this.mSampleRate = i7;
    }

    public void setSegmentDuration(int i7) {
        this.mSegmentDuration = i7;
    }

    public void setStreamId(String str) {
        this.mStreamId = str;
    }
}
