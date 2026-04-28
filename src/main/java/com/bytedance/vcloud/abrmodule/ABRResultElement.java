package com.bytedance.vcloud.abrmodule;

/* JADX INFO: loaded from: classes2.dex */
public class ABRResultElement {
    public static final int FULL_SCREEN_NO_SR_ONCE_RESULT = 3;
    public static final int FULL_SCREEN_ONCE_RESULT = 2;
    public static final int NORMAL_ONCE_RESULT = 0;
    public static final int NO_SR_ONCE_RESULT = 1;
    private long bitrate;
    private int cacheTime;
    private int mediaType;
    private int onceSelectType;
    private int seconds;
    private int useSR;

    public ABRResultElement(long j, int i7, int i9, int i10) {
        this.bitrate = j;
        this.seconds = i7;
        this.mediaType = i9;
        this.cacheTime = i10;
        this.useSR = 0;
        this.onceSelectType = 0;
    }

    public long getBitrate() {
        return this.bitrate;
    }

    public int getCacheTime() {
        return this.cacheTime;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public int getOnceSelectType() {
        return this.onceSelectType;
    }

    public int getSeconds() {
        return this.seconds;
    }

    public int getUseSR() {
        return this.useSR;
    }

    public ABRResultElement(long j, int i7, int i9, int i10, int i11) {
        this.bitrate = j;
        this.seconds = i7;
        this.mediaType = i9;
        this.cacheTime = i10;
        this.useSR = i11;
        this.onceSelectType = 0;
    }

    public ABRResultElement(long j, int i7, int i9, int i10, int i11, int i12) {
        this.bitrate = j;
        this.seconds = i7;
        this.mediaType = i9;
        this.cacheTime = i10;
        this.useSR = i11;
        this.onceSelectType = i12;
    }
}
