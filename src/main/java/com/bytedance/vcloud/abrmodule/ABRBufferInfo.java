package com.bytedance.vcloud.abrmodule;

/* JADX INFO: loaded from: classes2.dex */
public class ABRBufferInfo implements IBufferInfo {
    private String mStreamId = "";
    private float mPlayerAvailDuration = -1.0f;
    private long mFileAvailSize = -1;
    private long mHeadSize = -1;

    @Override // com.bytedance.vcloud.abrmodule.IBufferInfo
    public long getFileAvailSize() {
        return this.mFileAvailSize;
    }

    @Override // com.bytedance.vcloud.abrmodule.IBufferInfo
    public long getHeadSize() {
        return this.mHeadSize;
    }

    @Override // com.bytedance.vcloud.abrmodule.IBufferInfo
    public float getPlayerAvailDuration() {
        return this.mPlayerAvailDuration;
    }

    @Override // com.bytedance.vcloud.abrmodule.IBufferInfo
    public String getStreamId() {
        return this.mStreamId;
    }

    public void setFileAvailSize(long j) {
        this.mFileAvailSize = j;
    }

    public void setHeadSize(long j) {
        this.mHeadSize = j;
    }

    public void setPlayerAvailDuration(float f5) {
        this.mPlayerAvailDuration = f5;
    }

    public void setStreamId(String str) {
        this.mStreamId = str;
    }
}
