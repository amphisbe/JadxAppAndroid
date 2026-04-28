package com.ss.ttvideoengine.selector.gracie;

import com.bytedance.vcloud.abrmodule.IDeviceInfo;

/* JADX INFO: loaded from: classes4.dex */
class GracieDeviceInfo implements IDeviceInfo {
    private int mHeight;
    private int mWidth;

    private GracieDeviceInfo(int i7, int i9) {
        this.mWidth = i7;
        this.mHeight = i9;
    }

    @Override // com.bytedance.vcloud.abrmodule.IDeviceInfo
    public int getHDRInfo() {
        return -1;
    }

    @Override // com.bytedance.vcloud.abrmodule.IDeviceInfo
    public int getHWDecodeMaxLength() {
        return -1;
    }

    @Override // com.bytedance.vcloud.abrmodule.IDeviceInfo
    public int getScreenFps() {
        return -1;
    }

    @Override // com.bytedance.vcloud.abrmodule.IDeviceInfo
    public int getScreenHeight() {
        return this.mHeight;
    }

    @Override // com.bytedance.vcloud.abrmodule.IDeviceInfo
    public int getScreenWidth() {
        return this.mWidth;
    }
}
