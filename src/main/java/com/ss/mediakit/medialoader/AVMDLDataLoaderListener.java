package com.ss.mediakit.medialoader;

/* JADX INFO: loaded from: classes3.dex */
public interface AVMDLDataLoaderListener {
    String getCheckSumInfo(String str);

    long getInt64Value(int i7, long j);

    String getStringValue(int i7, long j, String str);

    void onNotify(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo);
}
