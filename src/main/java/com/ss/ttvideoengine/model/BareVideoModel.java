package com.ss.ttvideoengine.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.BareVideoInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BareVideoModel implements IVideoModel {
    private static final String TAG = "TTVideoEngine.BareVideoModel";
    private boolean mAdaptive;
    private String mBashString;
    private String mBid;
    private int mCategory;
    private long mDuration;
    private String mDynamicType;
    private List<VideoInfo> mInfos;
    private float mLoudness;
    private float mPeak;
    private int mPlaceHolder;
    private String mVid;

    public static class Builder {
        private String mVid = null;
        private long mDuration = 0;
        private boolean mAdaptive = false;
        private String mDynamicType = null;
        private float mLoudness = 0.0f;
        private float mPeak = 0.0f;
        private int mCategory = 0;
        private String mFirstSubVid = null;
        private int mSubListIndex = -1;
        private List<VideoInfo> mInfos = null;
        private String mBid = "";
        private int mPlaceHolder = 0;

        public Builder adaptive(boolean z3) {
            this.mAdaptive = z3;
            return this;
        }

        public Builder addVideoInfo(VideoInfo videoInfo) {
            if (this.mInfos == null) {
                this.mInfos = new ArrayList();
            }
            this.mInfos.add(videoInfo);
            return this;
        }

        public Builder bid(String str) {
            this.mBid = str;
            return this;
        }

        public BareVideoModel build() {
            BareVideoModel bareVideoModel = new BareVideoModel();
            bareVideoModel.mVid = this.mVid;
            bareVideoModel.mBid = this.mBid;
            bareVideoModel.mDuration = this.mDuration;
            bareVideoModel.mAdaptive = this.mAdaptive;
            bareVideoModel.mDynamicType = this.mDynamicType;
            bareVideoModel.mLoudness = this.mLoudness;
            bareVideoModel.mPeak = this.mPeak;
            bareVideoModel.mCategory = this.mCategory;
            if (this.mInfos == null) {
                this.mInfos = new ArrayList();
            }
            bareVideoModel.mInfos = this.mInfos;
            bareVideoModel.mPlaceHolder = this.mPlaceHolder;
            bareVideoModel.mBashString = bareVideoModel.toBashString();
            return bareVideoModel;
        }

        public Builder category(int i7) {
            this.mCategory = i7;
            return this;
        }

        public Builder duration(long j) {
            this.mDuration = j;
            return this;
        }

        public Builder dynamicType(String str) {
            this.mDynamicType = str;
            return this;
        }

        public Builder firstSubVideoId(String str) {
            this.mFirstSubVid = str;
            return this;
        }

        public Builder loudness(float f5) {
            this.mLoudness = f5;
            return this;
        }

        public Builder peak(float f5) {
            this.mPeak = f5;
            return this;
        }

        public Builder placeHolder(int i7) {
            this.mPlaceHolder = i7;
            return this;
        }

        public Builder setVideoInfos(List<? extends VideoInfo> list) {
            if (this.mInfos == null) {
                this.mInfos = new ArrayList();
            }
            this.mInfos.clear();
            this.mInfos.addAll(list);
            return this;
        }

        public Builder vid(String str) {
            this.mVid = str;
            if (TextUtils.isEmpty(this.mBid)) {
                this.mBid = str;
            }
            return this;
        }

        public Builder firstSubVideoId(String str, int i7) {
            this.mFirstSubVid = str;
            this.mSubListIndex = i7;
            return this;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] allVideoURLs(Resolution resolution) {
        return allVideoURLs(resolution, null);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int fromMediaInfoJsonObject(JSONObject jSONObject) {
        try {
            this.mVid = jSONObject.optString("vid");
            String strOptString = jSONObject.optString(BidResponsed.KEY_BID_ID);
            this.mBid = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.mBid = this.mVid;
            }
            this.mCategory = jSONObject.optInt("category");
            this.mDuration = jSONObject.optLong("duration");
            JSONArray jSONArray = jSONObject.getJSONArray("infos");
            if (jSONArray != null) {
                for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                    BareVideoInfo bareVideoInfoBuild = new BareVideoInfo.Builder().build();
                    bareVideoInfoBuild.fromMediaInfoJsonObject(jSONArray.getJSONObject(i7));
                    if (this.mInfos == null) {
                        this.mInfos = new ArrayList();
                    }
                    this.mInfos.add(bareVideoInfoBuild);
                }
            }
            return 0;
        } catch (Exception e2) {
            TTVideoEngineLog.i(TAG, "[GearStrategy]fromMediaInfoJsonObject exception=" + e2);
            return -1;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int fromMediaInfoJsonString(String str) {
        try {
            return fromMediaInfoJsonObject(new JSONObject(str));
        } catch (Exception e2) {
            TTVideoEngineLog.i(TAG, "[GearStrategy]fromMediaInfoJsonString exception=" + e2);
            return -1;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] getCodecs() {
        HashSet hashSet = new HashSet();
        List<VideoInfo> list = this.mInfos;
        if (list != null) {
            Iterator<VideoInfo> it = list.iterator();
            while (it.hasNext()) {
                String valueStr = it.next().getValueStr(8);
                if (!TextUtils.isEmpty(valueStr)) {
                    hashSet.add(valueStr);
                }
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public JSONObject getDnsInfo() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getDynamicType() {
        return this.mDynamicType;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @NonNull
    public Set<IVideoModel.Format> getFormats() {
        String valueStr;
        HashSet hashSet = new HashSet();
        List<VideoInfo> list = this.mInfos;
        if (list != null) {
            for (VideoInfo videoInfo : list) {
                if (videoInfo != null && (valueStr = videoInfo.getValueStr(6)) != null) {
                    if (valueStr.equals(TTVideoEngineInterface.FORMAT_TYPE_MP3)) {
                        hashSet.add(IVideoModel.Format.MP3);
                    } else if (valueStr.equals("dash")) {
                        hashSet.add(IVideoModel.Format.DASH);
                    } else if (valueStr.equals(TTVideoEngineInterface.FORMAT_TYPE_HLS)) {
                        hashSet.add(IVideoModel.Format.HLS);
                    } else if (valueStr.equals(TTVideoEngineInterface.FORMAT_TYPE_MP4)) {
                        hashSet.add(IVideoModel.Format.MP4);
                    } else {
                        hashSet.add(IVideoModel.Format.MP4);
                    }
                }
            }
        }
        return hashSet;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public JSONObject getMediaInfo() {
        String str = hasFormat(IVideoModel.Format.MP3) ? TTVideoEngineInterface.FORMAT_TYPE_MP3 : hasFormat(IVideoModel.Format.DASH) ? "dash" : hasFormat(IVideoModel.Format.HLS) ? TTVideoEngineInterface.FORMAT_TYPE_HLS : hasFormat(IVideoModel.Format.MP4) ? TTVideoEngineInterface.FORMAT_TYPE_MP4 : "";
        String videoRefStr = getVideoRefStr(2);
        long j = this.mDuration;
        List<VideoInfo> videoInfoList = getVideoInfoList();
        try {
            HashMap map = new HashMap();
            if (videoInfoList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<VideoInfo> it = videoInfoList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toMediaInfo());
                }
                map.put("infos", arrayList);
            }
            map.put("format", str);
            map.put("vid", videoRefStr);
            map.put(BidResponsed.KEY_BID_ID, this.mBid);
            map.put("category", Integer.valueOf(getVideoRefInt(VideoRef.VALUE_VIDEO_REF_CATEGORY)));
            map.put("placeholder", Integer.valueOf(getVideoRefInt(254)));
            map.put("duration", Long.valueOf(j));
            return new JSONObject(map);
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<Integer> getOriginalAudioInfo() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public IVideoModel.Source getSource() {
        return IVideoModel.Source.BARE;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getSpadea() {
        Iterator<VideoInfo> it = this.mInfos.iterator();
        while (it.hasNext()) {
            String valueStr = it.next().getValueStr(5);
            if (!TextUtils.isEmpty(valueStr)) {
                return valueStr;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<SubInfo> getSubInfoList() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<Integer> getSupportInfoId(int i7) {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] getSupportQualityInfos() {
        HashSet hashSet = new HashSet();
        Iterator<VideoInfo> it = this.mInfos.iterator();
        while (it.hasNext()) {
            String valueStr = it.next().getValueStr(32);
            if (!TextUtils.isEmpty(valueStr)) {
                hashSet.add(valueStr);
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public Resolution[] getSupportResolutions() {
        HashSet hashSet = new HashSet();
        List<VideoInfo> list = this.mInfos;
        if (list != null) {
            Iterator<VideoInfo> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getResolution());
            }
        }
        return (Resolution[]) hashSet.toArray(new Resolution[0]);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int[] getSupportSubtitleLangs() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<Integer> getSupportedTTSAudioInfo() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getVType() {
        return TTVideoEngineInterface.FORMAT_TYPE_MP4;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution) {
        return getVideoInfo(resolution, (Map<Integer, String>) null);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfoByInfoId(int i7) {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<VideoInfo> getVideoInfoList() {
        return this.mInfos;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean getVideoRefBool(int i7) {
        if (i7 != 208) {
            if (i7 != 222) {
                return false;
            }
            return this.mAdaptive;
        }
        List<VideoInfo> list = this.mInfos;
        if (list == null) {
            return false;
        }
        Iterator<VideoInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getValueStr(6).equals(TTVideoEngineInterface.FORMAT_TYPE_HLS)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public float getVideoRefFloat(int i7) {
        if (i7 == 224) {
            return this.mLoudness;
        }
        if (i7 != 225) {
            return 0.0f;
        }
        return this.mPeak;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int getVideoRefInt(int i7) {
        if (i7 == 3) {
            return (int) this.mDuration;
        }
        if (i7 == 7) {
            return VideoRef.TYPE_VIDEO;
        }
        if (i7 == 232) {
            return this.mCategory;
        }
        if (i7 != 254) {
            return 0;
        }
        return this.mPlaceHolder;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public long getVideoRefLong(int i7) {
        return 0L;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getVideoRefStr(int i7) {
        if (i7 == 2) {
            return this.mVid;
        }
        if (i7 == 8) {
            return this.mBashString;
        }
        if (i7 != 246) {
            return null;
        }
        return this.mBid;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoStyle getVideoStyle() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean hasData() {
        List<VideoInfo> list = this.mInfos;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean hasFormat(IVideoModel.Format format) {
        return getFormats().contains(format);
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
        return resolution.toString(VideoRef.TYPE_VIDEO);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public void setUpResolution(HashMap<String, Resolution> map) {
    }

    @Nullable
    public JSONObject toBashJsonObject() {
        List<VideoInfo> videoInfoList;
        JSONObject bashJsonObject;
        try {
            videoInfoList = getVideoInfoList();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (videoInfoList != null && videoInfoList.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && (bashJsonObject = videoInfo.toBashJsonObject()) != null) {
                    if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        jSONArray.put(bashJsonObject);
                    } else if (videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                        jSONArray2.put(bashJsonObject);
                    }
                }
            }
            if (jSONArray.length() > 0 || jSONArray2.length() > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dynamic_video_list", jSONArray);
                jSONObject.put("dynamic_audio_list", jSONArray2);
                return jSONObject;
            }
            return null;
        }
        return null;
    }

    public String toBashString() {
        JSONObject bashJsonObject = toBashJsonObject();
        return bashJsonObject != null ? bashJsonObject.toString() : "";
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String toMediaInfoJsonString() {
        JSONObject mediaInfo = getMediaInfo();
        if (mediaInfo != null) {
            return mediaInfo.toString();
        }
        return null;
    }

    private BareVideoModel() {
        this.mCategory = 0;
        this.mBid = "";
        this.mBashString = "";
        this.mPlaceHolder = 0;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] allVideoURLs(Resolution resolution, Map<Integer, String> map) {
        VideoInfo videoInfo = getVideoInfo(resolution, map);
        return videoInfo == null ? new String[0] : videoInfo.getValueStrArr(16);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Map<Integer, String> map) {
        Iterator<VideoInfo> it = this.mInfos.iterator();
        while (it.hasNext()) {
            VideoInfo next = it.next();
            if (next != null) {
                if (map == null || map.isEmpty()) {
                    return next;
                }
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    String value = entry.getValue();
                    if (TextUtils.isEmpty(value) || value.equals(next.getValueStr(iIntValue))) {
                    }
                }
                return next;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map) {
        return getVideoInfo(resolution, getVideoRefInt(7), map);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map) {
        List<VideoInfo> list = this.mInfos;
        if (list == null) {
            return null;
        }
        for (VideoInfo videoInfo : list) {
            if (videoInfo != null && resolution == videoInfo.getResolution() && i7 == videoInfo.getMediatype()) {
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<Integer, String> entry : map.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        String value = entry.getValue();
                        if (TextUtils.isEmpty(value) || value.equals(videoInfo.getValueStr(iIntValue))) {
                        }
                    }
                }
                return videoInfo;
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, boolean z3) {
        return getVideoInfo(resolution, getVideoRefInt(7), null, z3);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map, boolean z3) {
        return getVideoInfo(resolution, getVideoRefInt(7), map, z3);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, int i7, boolean z3) {
        return getVideoInfo(resolution, i7, null, z3);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map, boolean z3) {
        VideoInfo videoInfo = getVideoInfo(resolution, i7, map);
        if (!z3) {
            return videoInfo;
        }
        String[] allQualityInfos = TTVideoEngine.getAllQualityInfos();
        int i9 = 0;
        if (allQualityInfos.length > 0 && map != null && map.containsKey(32)) {
            int length = allQualityInfos.length - 1;
            while (videoInfo == null) {
                String str = map.get(32);
                if (str != null) {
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
                    length = length2;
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
