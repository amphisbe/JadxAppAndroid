package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes3.dex */
public interface WebLoadListener {
    void onFailed(String str, int i7, int i9, int i10, String str2, String str3);

    void onProgress(String str, int i7, int i9, int i10, String str2, String str3);

    void onSucess(String str, int i7, int i9, int i10, String str2, String str3);
}
