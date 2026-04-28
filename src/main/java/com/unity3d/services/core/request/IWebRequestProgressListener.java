package com.unity3d.services.core.request;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface IWebRequestProgressListener {
    void onRequestProgress(String str, long j, long j9);

    void onRequestStart(String str, long j, int i7, Map<String, List<String>> map);
}
