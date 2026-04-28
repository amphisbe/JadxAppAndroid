package com.ss.ttvideoengine.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BareVideoInfo extends VideoInfo {
    private static final String TAG = "TTVideoEngine.BareVideoInfo";
    private List<BareGearInfo> mBareGearInfo;
    private long mBitrate;
    private Builder mBuilder;
    private String mCheckInfo;
    private String mCodecType;
    private long mDuration;
    private long mExpire;
    private String mFileHash;
    private String mFileId;
    private String mFormat;
    private String mGear;
    private int mMediaType;
    private String mQuality;
    private String mQualityDesc;
    private Resolution mResolution;
    private String mSegmentSizeInfo;
    private long mSize;
    private String mSpadea;
    private List<String> mUrlExpires;
    private List<String> mUrls;
    private int mVHeight;
    private int mVWidth;

    public static class BareGearInfo {
        public int key;
        public GearType mGearType;
        public int value;

        public BareGearInfo(GearType gearType, int i7, int i9) {
            this.mGearType = gearType;
            this.key = i7;
            this.value = i9;
        }
    }

    public static class Builder {
        private int mMediaType = 0;
        private int mVWidth = 0;
        private int mVHeight = 0;
        private long mBitrate = 0;
        private long mDuration = 0;
        private long mSize = 0;
        private long mExpire = -1;
        private String mFileHash = null;
        private String mFileId = null;
        private String mCodecType = null;
        private String mFormat = null;
        private String mCheckInfo = null;
        private Resolution mResolution = null;
        private String mQuality = null;
        private String mQualityDesc = null;
        private String mGear = null;
        private String mSpadea = null;
        private String mSegmentSizeInfo = null;
        private List<String> mUrls = null;
        private List<String> mUrlExpires = null;
        private List<BareGearInfo> mBareGearInfo = null;

        public Builder addUrl(String str) {
            if (this.mUrls == null) {
                this.mUrls = new ArrayList();
            }
            this.mUrls.add(str);
            return this;
        }

        public Builder addUrlExpire(String str) {
            if (this.mUrlExpires == null) {
                this.mUrlExpires = new ArrayList();
            }
            this.mUrlExpires.add(str);
            return this;
        }

        public Builder bitrate(long j) {
            this.mBitrate = j;
            return this;
        }

        public BareVideoInfo build() {
            BareVideoInfo bareVideoInfo = new BareVideoInfo();
            bareVideoInfo.mMediaType = this.mMediaType;
            bareVideoInfo.mVWidth = this.mVWidth;
            bareVideoInfo.mVHeight = this.mVHeight;
            bareVideoInfo.mBitrate = this.mBitrate;
            bareVideoInfo.mDuration = this.mDuration;
            bareVideoInfo.mSize = this.mSize;
            bareVideoInfo.mExpire = this.mExpire;
            bareVideoInfo.mFileHash = this.mFileHash;
            bareVideoInfo.mFileId = this.mFileId;
            bareVideoInfo.mCodecType = this.mCodecType;
            bareVideoInfo.mFormat = this.mFormat;
            bareVideoInfo.mCheckInfo = this.mCheckInfo;
            bareVideoInfo.mResolution = this.mResolution;
            bareVideoInfo.mQuality = this.mQuality;
            bareVideoInfo.mQualityDesc = this.mQualityDesc;
            bareVideoInfo.mGear = this.mGear;
            bareVideoInfo.mSpadea = this.mSpadea;
            bareVideoInfo.mUrls = this.mUrls;
            bareVideoInfo.mUrlExpires = this.mUrlExpires;
            bareVideoInfo.mBareGearInfo = this.mBareGearInfo;
            bareVideoInfo.mSegmentSizeInfo = this.mSegmentSizeInfo;
            bareVideoInfo.mBuilder = this;
            return bareVideoInfo;
        }

        public Builder checkInfo(String str) {
            this.mCheckInfo = str;
            return this;
        }

        public Builder codecType(String str) {
            this.mCodecType = str;
            return this;
        }

        public Builder duration(long j) {
            this.mDuration = j;
            return this;
        }

        public Builder expire(long j) {
            this.mExpire = j;
            return this;
        }

        public Builder fileHash(String str) {
            this.mFileHash = str;
            return this;
        }

        public Builder fileId(String str) {
            this.mFileId = str;
            return this;
        }

        public Builder format(String str) {
            this.mFormat = str;
            return this;
        }

        public Builder gear(String str) {
            this.mGear = str;
            return this;
        }

        public Builder gearInfo(GearType gearType, int i7, int i9) {
            if (this.mBareGearInfo == null) {
                this.mBareGearInfo = new ArrayList();
            }
            this.mBareGearInfo.add(new BareGearInfo(gearType, i7, i9));
            return this;
        }

        public Builder mediaType(int i7) {
            this.mMediaType = i7;
            return this;
        }

        public Builder quality(String str) {
            this.mQuality = str;
            return this;
        }

        public Builder qualityDesc(String str) {
            this.mQualityDesc = str;
            return this;
        }

        public Builder resolution(Resolution resolution) {
            this.mResolution = resolution;
            return this;
        }

        public Builder segmentSizeInfo(String str) {
            this.mSegmentSizeInfo = str;
            return this;
        }

        public Builder size(long j) {
            this.mSize = j;
            return this;
        }

        public Builder spadea(String str) {
            this.mSpadea = str;
            return this;
        }

        public Builder urlExpires(List<String> list) {
            this.mUrlExpires = list;
            return this;
        }

        public Builder urls(List<String> list) {
            this.mUrls = list;
            return this;
        }

        public Builder vHeight(int i7) {
            this.mVHeight = i7;
            return this;
        }

        public Builder vWidth(int i7) {
            this.mVWidth = i7;
            return this;
        }
    }

    public enum GearType {
        Frame(0),
        TimeInSecond(1);

        private int gearType;

        GearType(int i7) {
            this.gearType = i7;
        }

        public int getGearType() {
            return this.gearType;
        }

        public void setGearType(int i7) {
            this.gearType = i7;
        }
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public int fromMediaInfoJsonObject(JSONObject jSONObject) {
        try {
            this.mFileId = jSONObject.optString(BarrageMaskInfo.KEY_MASK_FILE_ID);
            this.mMediaType = jSONObject.optString("media_type").compareTo("audio") == 0 ? VideoRef.TYPE_AUDIO : VideoRef.TYPE_VIDEO;
            this.mSize = jSONObject.optLong(BarrageMaskInfo.KEY_MASK_FILE_SIZE);
            this.mBitrate = jSONObject.optInt("bitrate");
            this.mQuality = jSONObject.optString(GearStrategyConsts.EV_QUALITY);
            this.mDefinition = jSONObject.optString("definition");
            this.mResolution = Resolution.valueOf(jSONObject.optInt(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, 0));
            this.mVWidth = jSONObject.optInt("width");
            this.mVHeight = jSONObject.optInt("height");
            this.mCodecType = jSONObject.optString("codec");
            JSONArray jSONArray = jSONObject.getJSONArray("urls");
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                String string = jSONArray.getString(i7);
                if (!TextUtils.isEmpty(string)) {
                    if (this.mUrls == null) {
                        this.mUrls = new ArrayList();
                    }
                    this.mUrls.add(string);
                }
            }
            this.mFileHash = jSONObject.optString(BarrageMaskInfo.KEY_MASK_FILE_HASH);
            this.mSegmentSizeInfo = jSONObject.optString("segment_size_info");
            return 0;
        } catch (Exception e2) {
            TTVideoEngineLog.i(TAG, "[GearStrategy]fromMediaInfoJsonObject exception=" + e2);
            return -1;
        }
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    @Nullable
    public MediaBitrateFitterInfo getBitrateFitterInfo() {
        return null;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public int getMediatype() {
        return this.mMediaType;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public Resolution getResolution() {
        return this.mResolution;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public boolean getValueBool(int i7) {
        return false;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public int getValueInt(int i7) {
        long j;
        if (i7 == 1) {
            return this.mVWidth;
        }
        if (i7 == 2) {
            return this.mVHeight;
        }
        if (i7 == 3) {
            j = this.mBitrate;
        } else {
            if (i7 != 27) {
                return 0;
            }
            j = this.mDuration;
        }
        return (int) j;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public long getValueLong(int i7) {
        if (i7 == 12) {
            return this.mSize;
        }
        if (i7 != 30) {
            return 0L;
        }
        return this.mExpire;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    @Nullable
    public String getValueStr(int i7) {
        if (i7 == 5) {
            return this.mSpadea;
        }
        if (i7 == 6) {
            return this.mFormat;
        }
        if (i7 == 7) {
            return this.mGear;
        }
        if (i7 == 8) {
            return this.mCodecType;
        }
        if (i7 == 15) {
            return this.mFileHash;
        }
        if (i7 == 18) {
            return this.mQuality;
        }
        if (i7 == 28) {
            return this.mFileId;
        }
        if (i7 == 53) {
            return this.mSegmentSizeInfo;
        }
        if (i7 == 31) {
            return this.mCheckInfo;
        }
        if (i7 != 32) {
            return null;
        }
        return this.mQualityDesc;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    @NonNull
    public String[] getValueStrArr(int i7) {
        if (i7 == 16) {
            List<String> list = this.mUrls;
            return list != null ? (String[]) list.toArray(new String[0]) : new String[0];
        }
        if (i7 != 51) {
            return new String[0];
        }
        List<String> list2 = this.mUrlExpires;
        return list2 != null ? (String[]) list2.toArray(new String[0]) : new String[0];
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public void setValue(int i7, String[] strArr) {
        if (i7 == 16) {
            ArrayList arrayList = new ArrayList();
            this.mUrls = arrayList;
            Collections.addAll(arrayList, strArr);
        } else {
            if (i7 != 51) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            this.mUrlExpires = arrayList2;
            Collections.addAll(arrayList2, strArr);
        }
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    @Nullable
    public JSONObject toBashJsonObject() {
        return super.toBashJsonObject();
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo, com.ss.ttvideoengine.model.IVideoInfo
    public Map<String, Object> toMediaInfo() {
        HashMap map = new HashMap();
        map.put(BarrageMaskInfo.KEY_MASK_FILE_ID, getValueStr(28));
        map.put("media_type", getMediatype() == VideoRef.TYPE_VIDEO ? "video" : "audio");
        map.put(BarrageMaskInfo.KEY_MASK_FILE_SIZE, Long.valueOf(getValueLong(12)));
        map.put("bitrate", Integer.valueOf(getValueInt(3)));
        map.put(GearStrategyConsts.EV_QUALITY, getValueStr(18));
        map.put("definition", getValueStr(7));
        Resolution resolution = this.mResolution;
        map.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, Integer.valueOf(resolution != null ? resolution.getIndex() : 0));
        map.put("width", Integer.valueOf(getValueInt(1)));
        map.put("height", Integer.valueOf(getValueInt(2)));
        map.put("codec", getValueStr(8));
        map.put("urls", getValueStrArr(16));
        map.put(BarrageMaskInfo.KEY_MASK_FILE_HASH, getValueStr(15));
        map.put("segment_size_info", getValueStr(53));
        JSONObject jSONObject = this.mPreloadGear;
        if (jSONObject != null) {
            map.put("preload_gear_data", jSONObject);
        }
        if (this.mBareGearInfo != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (BareGearInfo bareGearInfo : this.mBareGearInfo) {
                    GearType gearType = bareGearInfo.mGearType;
                    if (gearType == GearType.Frame) {
                        jSONObject2.put("g_" + bareGearInfo.key, bareGearInfo.value);
                    } else if (gearType == GearType.TimeInSecond) {
                        jSONObject2.put("t_" + bareGearInfo.key, bareGearInfo.value);
                    }
                }
                map.put("preload_gear_data", jSONObject2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return map;
    }

    private BareVideoInfo() {
        super(null);
        this.mMediaType = -1;
        this.mVWidth = 0;
        this.mVHeight = 0;
        this.mBitrate = 0L;
        this.mDuration = 0L;
        this.mSize = 0L;
        this.mExpire = -1L;
        this.mFileHash = null;
        this.mFileId = null;
        this.mCodecType = null;
        this.mFormat = null;
        this.mCheckInfo = null;
        this.mResolution = null;
        this.mQuality = null;
        this.mGear = null;
        this.mSpadea = null;
        this.mQualityDesc = null;
        this.mSegmentSizeInfo = null;
        this.mUrls = null;
        this.mUrlExpires = null;
        this.mBareGearInfo = null;
    }

    @Override // com.ss.ttvideoengine.model.VideoInfo
    public BareVideoInfo copyInfo() {
        return this.mBuilder.build();
    }
}
