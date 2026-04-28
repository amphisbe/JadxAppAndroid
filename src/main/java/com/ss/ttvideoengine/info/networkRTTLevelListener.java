package com.ss.ttvideoengine.info;

/* JADX INFO: loaded from: classes4.dex */
public interface networkRTTLevelListener {
    default int getNetworkRTTMs() {
        return -1;
    }

    default int onNetworkLog() {
        return -1;
    }
}
