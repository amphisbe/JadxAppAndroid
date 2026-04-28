package com.ss.ttvideoengine;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEnginePlayItem {
    public long expire;
    public String playURL;
    public Resolution resolution;
    public String vid;

    public boolean isExpired() {
        return System.currentTimeMillis() / 1000 > this.expire;
    }
}
