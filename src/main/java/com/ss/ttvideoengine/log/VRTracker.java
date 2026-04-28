package com.ss.ttvideoengine.log;

/* JADX INFO: loaded from: classes4.dex */
public class VRTracker {
    private int mVideoStyle = Integer.MIN_VALUE;
    private int mDimension = Integer.MIN_VALUE;
    private int mProjectStyle = Integer.MIN_VALUE;
    private int mViewSize = Integer.MIN_VALUE;

    public int getDimension() {
        return this.mDimension;
    }

    public int getProjectStyle() {
        return this.mProjectStyle;
    }

    public int getVideoStyle() {
        return this.mVideoStyle;
    }

    public int getViewSize() {
        return this.mViewSize;
    }

    public void setDimension(int i7) {
        this.mDimension = i7;
    }

    public void setProjectStyle(int i7) {
        this.mProjectStyle = i7;
    }

    public void setVideoStyle(int i7) {
        this.mVideoStyle = i7;
    }

    public void setViewSize(int i7) {
        this.mViewSize = i7;
    }
}
