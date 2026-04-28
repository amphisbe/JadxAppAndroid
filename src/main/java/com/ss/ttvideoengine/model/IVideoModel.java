package com.ss.ttvideoengine.model;

import androidx.annotation.NonNull;
import com.ss.ttvideoengine.Resolution;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface IVideoModel {

    public enum Format {
        NONE,
        MP4,
        DASH,
        HLS,
        MP3
    }

    public enum Source {
        None,
        LIVE,
        VOD,
        BARE
    }

    String[] allVideoURLs(Resolution resolution);

    String[] allVideoURLs(Resolution resolution, Map<Integer, String> map);

    int fromMediaInfoJsonObject(JSONObject jSONObject);

    int fromMediaInfoJsonString(String str);

    String[] getCodecs();

    JSONObject getDnsInfo();

    String getDynamicType();

    @NonNull
    Set<Format> getFormats();

    JSONObject getMediaInfo();

    List<Integer> getOriginalAudioInfo();

    Source getSource();

    String getSpadea();

    List<SubInfo> getSubInfoList();

    List<Integer> getSupportInfoId(int i7);

    String[] getSupportQualityInfos();

    Resolution[] getSupportResolutions();

    @Deprecated
    int[] getSupportSubtitleLangs();

    List<Integer> getSupportedTTSAudioInfo();

    String getVType();

    VideoInfo getVideoInfo(Resolution resolution);

    VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map);

    VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map, boolean z3);

    VideoInfo getVideoInfo(Resolution resolution, int i7, boolean z3);

    VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map);

    VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map, boolean z3);

    VideoInfo getVideoInfo(Resolution resolution, boolean z3);

    VideoInfo getVideoInfo(Map<Integer, String> map);

    VideoInfo getVideoInfoByInfoId(int i7);

    List<VideoInfo> getVideoInfoList();

    boolean getVideoRefBool(int i7);

    float getVideoRefFloat(int i7);

    int getVideoRefInt(int i7);

    long getVideoRefLong(int i7);

    String getVideoRefStr(int i7);

    VideoStyle getVideoStyle();

    boolean hasData();

    boolean hasFormat(Format format);

    boolean isSupportBash();

    boolean isSupportHLSSeamlessSwitch();

    String resolutionToString(Resolution resolution);

    void setUpResolution(HashMap<String, Resolution> map);

    String toMediaInfoJsonString();
}
