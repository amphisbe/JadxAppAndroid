package com.ss.ttvideoengine;

import com.ss.ttvideoengine.model.VideoInfo;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface PreloaderVidItemListener {
    String apiString(Map<String, String> map, String str, int i7);

    String authString(String str, int i7);

    void onUsingUrlInfos(List<VideoInfo> list);
}
