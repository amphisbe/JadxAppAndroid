package com.ss.ttvideoengine.download;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface IDownloadVidTaskListener {
    String apiString(Map<String, String> map, String str, int i7);

    @Nullable
    String authString(String str, int i7);
}
