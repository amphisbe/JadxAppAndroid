package com.aliyun.downloader;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class AliDownloaderFactory {
    public static AliMediaDownloader create(Context context) {
        return new ApsaraDownloader(context.getApplicationContext());
    }

    public static int deleteFile(String str, String str2, String str3, int i7) {
        return AliMediaDownloader.deleteFile(str, str2, str3, i7);
    }
}
