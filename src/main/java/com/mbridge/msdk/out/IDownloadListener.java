package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes3.dex */
public interface IDownloadListener {
    void onEnd(int i7, int i9, String str);

    void onProgressUpdate(int i7);

    void onStart();

    void onStatus(int i7);
}
