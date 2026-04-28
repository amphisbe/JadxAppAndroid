package com.ss.ttvideoengine.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoModel implements IVideoModel {
    public static final int IS_LIVE_SOURCE = 0;
    public static final int IS_VOD_SOURCE = 1;
    public static final int VIDEO_MODEL_VER1 = 1;
    public static final int VIDEO_MODEL_VER2 = 2;
    public static final int VIDEO_MODEL_VER3 = 3;
    public static final int VIDEO_MODEL_VER4 = 4;

    @Deprecated
    public VideoRef videoRef = null;
    public List<VideoAdRef> videoAdRefList = null;
    public LiveVideoRef liveVideoRef = null;
    private VideoRef vodVideoRef = null;
    private int mSourceType = 1;
    private int mVersion = 1;
    private HashMap<String, Resolution> mResolutionMap = null;
    private JSONObject mJsonInfo = null;
    private boolean mURLEncrypted = false;
    private String mKeyseed = null;

    /* JADX INFO: renamed from: com.ss.ttvideoengine.model.VideoModel$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$ttvideoengine$model$IVideoModel$Format;

        static {
            int[] iArr = new int[IVideoModel.Format.values().length];
            $SwitchMap$com$ss$ttvideoengine$model$IVideoModel$Format = iArr;
            try {
                iArr[IVideoModel.Format.HLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$model$IVideoModel$Format[IVideoModel.Format.MP4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$model$IVideoModel$Format[IVideoModel.Format.DASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$model$IVideoModel$Format[IVideoModel.Format.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Deprecated
    public String[] allVideoURLs(Resolution resolution) {
        return allVideoURLs(resolution, null);
    }

    public void extractFields(JSONObject jSONObject) throws Throwable {
        if (jSONObject == null) {
            return;
        }
        try {
            this.mJsonInfo = new JSONObject(jSONObject.toString());
        } catch (Throwable unused) {
            TTVideoEngineLog.e("VideoModel", "generate mJsonInfo error");
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video_info");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            this.mVersion = 1;
            VideoRef videoRef = new VideoRef();
            videoRef.setVersion(this.mVersion);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data");
            videoRef.setValue(219, this.mURLEncrypted);
            videoRef.setValueStr(218, this.mKeyseed);
            videoRef.extractFields(jSONObjectOptJSONObject2);
            this.videoRef = videoRef;
            this.vodVideoRef = videoRef;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("video_ad_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.videoAdRefList = new ArrayList();
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                try {
                    VideoAdRef videoAdRef = new VideoAdRef();
                    videoAdRef.extractFields(jSONArrayOptJSONArray.getJSONObject(i7));
                    this.videoAdRefList.add(videoAdRef);
                } catch (Exception unused2) {
                }
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("live_info");
        if (jSONObjectOptJSONObject3 != null) {
            this.mSourceType = 0;
            this.liveVideoRef = new LiveVideoRef();
            this.liveVideoRef.extractFields(jSONObjectOptJSONObject3.optJSONObject("data"));
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("PlayInfoList");
        if ((jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) || !TextUtils.isEmpty(jSONObject.optString("VideoID")) || !TextUtils.isEmpty(jSONObject.optString("Vid"))) {
            if (jSONObject.optInt("Version") == 4) {
                this.mVersion = 4;
            } else {
                this.mVersion = 2;
            }
            VideoRef videoRef2 = new VideoRef();
            this.vodVideoRef = videoRef2;
            videoRef2.setVersion(this.mVersion);
            this.vodVideoRef.extractFields(jSONObject);
        }
        setUpResolution(this.mResolutionMap);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int fromMediaInfoJsonObject(JSONObject jSONObject) {
        return -1;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int fromMediaInfoJsonString(String str) {
        return -1;
    }

    @Deprecated
    public String getCodec() {
        VideoInfo videoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            if (this.mVersion == 2) {
                boolean z3 = false;
                for (String str : videoRef.getCodecs()) {
                    if (str.equals("h266")) {
                        return "h266";
                    }
                    if (str.equals("h265")) {
                        z3 = true;
                    }
                }
                return z3 ? "h265" : "h264";
            }
            List<VideoInfo> videoInfoList = videoRef.getVideoInfoList();
            if (videoInfoList != null && videoInfoList.size() != 0 && (videoInfo = videoInfoList.get(0)) != null) {
                String str2 = videoInfo.mCodecType;
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        return "h264";
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] getCodecs() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null ? videoRef.getCodecs() : new String[0];
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public JSONObject getDnsInfo() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getDnsInfo();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getDynamicType() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null ? videoRef.getValueStr(215) : "";
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @NonNull
    public Set<IVideoModel.Format> getFormats() {
        HashSet hashSet = new HashSet();
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            if (videoRef.getValueBool(206).booleanValue()) {
                hashSet.add(IVideoModel.Format.MP4);
            } else if (this.vodVideoRef.getValueBool(208).booleanValue()) {
                hashSet.add(IVideoModel.Format.HLS);
            } else if (this.vodVideoRef.getValueBool(205).booleanValue() || this.vodVideoRef.getValueBool(207).booleanValue()) {
                hashSet.add(IVideoModel.Format.DASH);
            }
        }
        return hashSet;
    }

    @Nullable
    public JSONObject getJsonInfo() {
        return this.mJsonInfo;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public JSONObject getMediaInfo() {
        BarrageMaskInfo barrageMaskInfo;
        String videoRefStr = getVideoRefStr(211);
        String videoRefStr2 = getVideoRefStr(2);
        int videoRefInt = getVideoRefInt(3);
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toMediaInfo());
            }
            VideoRef videoRef = this.vodVideoRef;
            if (videoRef != null && (barrageMaskInfo = videoRef.mMaskInfo) != null) {
                arrayList.add(barrageMaskInfo.getMediaInfo());
            }
            map.put("format", videoRefStr);
            map.put("vid", videoRefStr2);
            map.put(BidResponsed.KEY_BID_ID, getVideoRefStr(246));
            map.put("category", Integer.valueOf(getVideoRefInt(VideoRef.VALUE_VIDEO_REF_CATEGORY)));
            map.put("duration", Integer.valueOf(videoRefInt));
            map.put("infos", arrayList);
            VideoRef videoRef2 = this.vodVideoRef;
            if (videoRef2 != null) {
                map.put("pallas_vid_labels", videoRef2.getValueStr(VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS));
            }
            return new JSONObject(map);
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<Integer> getOriginalAudioInfo() {
        VideoRef videoRef = this.vodVideoRef;
        ArrayList arrayList = null;
        if (videoRef == null) {
            return null;
        }
        List<VideoInfo> valueList = videoRef.getValueList(VideoRef.VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST);
        if (valueList != null && valueList.size() != 0) {
            arrayList = new ArrayList();
            Iterator<VideoInfo> it = valueList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValueInt(42)));
            }
        }
        return arrayList;
    }

    @Deprecated
    public int getPreloadInterval(Resolution resolution) {
        VideoInfo videoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef == null || (videoInfo = videoRef.getVideoInfo(resolution, null)) == null) {
            return 0;
        }
        return videoInfo.getValueInt(13);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public IVideoModel.Source getSource() {
        IVideoModel.Source source = IVideoModel.Source.None;
        int i7 = this.mSourceType;
        return i7 != 0 ? i7 != 1 ? source : IVideoModel.Source.VOD : IVideoModel.Source.LIVE;
    }

    public int getSourceType() {
        return this.mSourceType;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public String getSpadea() {
        List<VideoInfo> videoInfoList;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef == null || (videoInfoList = videoRef.getVideoInfoList()) == null || videoInfoList.size() == 0) {
            return null;
        }
        Iterator<VideoInfo> it = videoInfoList.iterator();
        while (it.hasNext()) {
            String valueStr = it.next().getValueStr(5);
            if (!TextUtils.isEmpty(valueStr)) {
                return valueStr;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public List<SubInfo> getSubInfoList() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mSubInfoList;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<Integer> getSupportInfoId(int i7) {
        VideoRef videoRef = this.vodVideoRef;
        ArrayList arrayList = null;
        if (videoRef == null) {
            return null;
        }
        List<VideoInfo> videoInfoList = videoRef.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            arrayList = new ArrayList();
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo.getMediatype() == i7) {
                    arrayList.add(Integer.valueOf(videoInfo.mInfoId));
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public String[] getSupportQualityInfos() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getSupportQualityInfos();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public Resolution[] getSupportResolutions() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null ? videoRef.getSupportResolutions() : new Resolution[0];
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public int[] getSupportSubtitleLangs() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getSupportSubtitleLangs();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<Integer> getSupportedTTSAudioInfo() {
        VideoRef videoRef = this.vodVideoRef;
        ArrayList arrayList = null;
        if (videoRef == null) {
            return null;
        }
        List<VideoInfo> valueList = videoRef.getValueList(231);
        if (valueList != null && valueList.size() != 0) {
            arrayList = new ArrayList();
            Iterator<VideoInfo> it = valueList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValueInt(42)));
            }
        }
        return arrayList;
    }

    @Nullable
    public List<VideoThumbInfo> getThumbInfoList() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mThumbInfoList;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getVType() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null ? videoRef.getValueStr(211) : TTVideoEngineInterface.FORMAT_TYPE_MP4;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    @Deprecated
    public VideoInfo getVideoInfo(Resolution resolution) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(resolution, null);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfoByInfoId(int i7) {
        VideoRef videoRef;
        List<VideoInfo> videoInfoList;
        if (i7 >= 0 && (videoRef = this.vodVideoRef) != null && (videoInfoList = videoRef.getVideoInfoList()) != null && videoInfoList.size() != 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo.mInfoId == i7) {
                    return videoInfo;
                }
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<VideoInfo> getVideoInfoList() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef == null ? Collections.emptyList() : videoRef.getVideoInfoList();
    }

    @Deprecated
    public VideoRef getVideoRef() {
        return this.vodVideoRef;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean getVideoRefBool(int i7) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueBool(i7).booleanValue();
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public float getVideoRefFloat(int i7) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueFloat(i7);
        }
        return 0.0f;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int getVideoRefInt(int i7) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueInt(i7);
        }
        return -1;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public long getVideoRefLong(int i7) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueLong(i7);
        }
        return 0L;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getVideoRefStr(int i7) {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null ? videoRef.getValueStr(i7) : "";
    }

    @Nullable
    public VideoSeekTs getVideoSeekTS() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mSeekTs;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoStyle getVideoStyle() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mVideoStyle;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean hasData() {
        return (this.vodVideoRef == null && this.liveVideoRef == null) ? false : true;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean hasFormat(IVideoModel.Format format) {
        if (this.vodVideoRef == null) {
            return false;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$ss$ttvideoengine$model$IVideoModel$Format[format.ordinal()];
        if (i7 == 1) {
            return this.vodVideoRef.getValueBool(208).booleanValue();
        }
        if (i7 == 2) {
            return this.vodVideoRef.getValueBool(206).booleanValue();
        }
        if (i7 != 3) {
            return false;
        }
        return this.vodVideoRef.getValueBool(205).booleanValue();
    }

    public void initWithJson(JSONObject jSONObject) throws Throwable {
        if (jSONObject == null) {
            return;
        }
        jSONObject.put(IVideoEventLogger.FEATURE_KEY_MULTI_BITRATE_REFACTOR, true);
        extractFields(new JSONObject().put("video_info", new JSONObject().put("data", jSONObject)));
    }

    public boolean isDashSource() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null && videoRef.getValueBool(205).booleanValue();
    }

    public boolean isHlsSource() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null && videoRef.getValueBool(208).booleanValue();
    }

    public boolean isLiveSource() {
        return getSource() == IVideoModel.Source.LIVE;
    }

    public boolean isMp4Source() {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null && videoRef.getValueBool(206).booleanValue();
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean isSupportBash() {
        if (TextUtils.isEmpty(getVideoRefStr(8))) {
            return false;
        }
        if (hasFormat(IVideoModel.Format.DASH)) {
            String dynamicType = getDynamicType();
            if (!TextUtils.isEmpty(dynamicType) && dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE)) {
                return true;
            }
        } else if (hasFormat(IVideoModel.Format.MP4) && getVideoRefBool(222) && TextUtils.isEmpty(getSpadea())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean isSupportHLSSeamlessSwitch() {
        return !TextUtils.isEmpty(getVideoRefStr(8)) && hasFormat(IVideoModel.Format.HLS) && getVideoRefBool(222);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String resolutionToString(Resolution resolution) {
        VideoRef videoRef = this.vodVideoRef;
        return videoRef != null ? videoRef.resolutionToString(resolution) : resolution.toString(VideoRef.TYPE_VIDEO);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public void setUpResolution(HashMap<String, Resolution> map) {
        this.mResolutionMap = map;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            videoRef.setUpResolution(map);
        }
    }

    public void setVideoRef(VideoRef videoRef) {
        this.vodVideoRef = videoRef;
        setUpResolution(this.mResolutionMap);
    }

    public void setVideoRefBool(int i7, boolean z3) {
        if (i7 == 219) {
            this.mURLEncrypted = z3;
        }
    }

    public void setVideoRefStr(int i7, String str) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            videoRef.setValueStr(i7, str);
        }
        if (i7 == 218) {
            this.mKeyseed = str;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String toMediaInfoJsonString() {
        JSONObject mediaInfo = getMediaInfo();
        if (mediaInfo != null) {
            return mediaInfo.toString();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] allVideoURLs(Resolution resolution, Map<Integer, String> map) {
        LiveVideoInfo liveVideoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.allVideoURLs(resolution, map);
        }
        LiveVideoRef liveVideoRef = this.liveVideoRef;
        return (liveVideoRef == null || (liveVideoInfo = liveVideoRef.getLiveVideoInfo()) == null) ? new String[0] : liveVideoInfo.mURLs;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Map<Integer, String> map) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(map);
        }
        return null;
    }

    public int getPreloadInterval(Resolution resolution, Map<Integer, String> map) {
        VideoInfo videoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef == null || (videoInfo = videoRef.getVideoInfo(resolution, map)) == null) {
            return 0;
        }
        videoInfo.getValueInt(13);
        return 0;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(resolution, map);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(resolution, i7, map);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, boolean z3) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return getVideoInfo(resolution, videoRef.getValueInt(7), null, z3);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map, boolean z3) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return getVideoInfo(resolution, videoRef.getValueInt(7), map, z3);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, int i7, boolean z3) {
        if (this.vodVideoRef != null) {
            return getVideoInfo(resolution, i7, null, z3);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map, boolean z3) {
        String str;
        VideoInfo videoInfo = getVideoInfo(resolution, i7, map);
        if (!z3) {
            return videoInfo;
        }
        String[] allQualityInfos = TTVideoEngine.getAllQualityInfos();
        int i9 = 0;
        if (allQualityInfos.length > 0 && map != null && map.containsKey(32)) {
            int length = allQualityInfos.length - 1;
            if (videoInfo == null && (str = map.get(32)) != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= allQualityInfos.length) {
                        break;
                    }
                    if (allQualityInfos[i10].equals(str)) {
                        length = i10;
                        break;
                    }
                    i10++;
                }
                int length2 = length;
                while (videoInfo == null) {
                    map.put(32, allQualityInfos[length2]);
                    videoInfo = getVideoInfo(resolution, i7, map);
                    if (videoInfo != null) {
                        return videoInfo;
                    }
                    length2 = ((length2 + allQualityInfos.length) - 1) % allQualityInfos.length;
                    if (length2 == length) {
                        break;
                    }
                }
            }
        }
        Resolution[] allResolutions = Resolution.getAllResolutions();
        if (allResolutions.length <= 0) {
            return videoInfo;
        }
        int length3 = allResolutions.length - 1;
        if (resolution != null) {
            while (true) {
                if (i9 >= allResolutions.length) {
                    break;
                }
                if (allResolutions[i9].getIndex() == resolution.getIndex()) {
                    length3 = i9;
                    break;
                }
                i9++;
            }
        }
        int length4 = length3;
        while (videoInfo == null) {
            videoInfo = getVideoInfo(allResolutions[length4], i7, (Map<Integer, String>) null);
            if (videoInfo != null || (length4 = ((length4 + allResolutions.length) - 1) % allResolutions.length) == length3) {
                break;
            }
        }
        return videoInfo;
    }
}
