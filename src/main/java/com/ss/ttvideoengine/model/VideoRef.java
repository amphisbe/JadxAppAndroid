package com.ss.ttvideoengine.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.model.VideoModelPb;
import com.ss.ttvideoengine.utils.TTHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoRef {
    private static final String KEY_VER1_AI_BARRAGE_URL = "effect_barrage_url";
    private static final String KEY_VER1_AUTO_DEFINITION = "auto_definition";
    private static final String KEY_VER1_BARRAGE_MASK_INFO = "barrage_mask_info";
    private static final String KEY_VER1_BARRAGE_MASK_URL = "barrage_mask_url";
    private static final String KEY_VER1_BIG_THUMBS = "big_thumbs";
    private static final String KEY_VER1_CONST_DEPTH = "const_depth";
    private static final String KEY_VER1_DECODING_MODE = "optimal_decoding_mode";
    private static final String KEY_VER1_DEPTH_ESTIMATION = "depth_estimation";
    private static final String KEY_VER1_DNS_INFO = "dns_info";
    private static final String KEY_VER1_DNS_TIME = "dns_time";
    private static final String KEY_VER1_DYNAMIC_AUDIO_LIST = "dynamic_audio_list";
    private static final String KEY_VER1_DYNAMIC_DUBBED_AUDIOS = "dynamic_dubbed_audios";
    private static final String KEY_VER1_DYNAMIC_TYPE = "dynamic_type";
    private static final String KEY_VER1_DYNAMIC_VIDEO = "dynamic_video";
    private static final String KEY_VER1_DYNAMIC_VIDEO_LIST = "dynamic_video_list";
    private static final String KEY_VER1_ENABLE_ADAPTIVE = "enable_adaptive";
    private static final String KEY_VER1_FALLBACK_API = "fallback_api";
    private static final String KEY_VER1_FULL_SCREEN_STRATEGY = "full_screen_strategy";
    private static final String KEY_VER1_HAS_EMBEDDED_SUBTITLE = "has_embedded_subtitle";
    private static final String KEY_VER1_LOUDNESS = "loudness";
    private static final String KEY_VER1_MEDIA_TYPE = "media_type";
    private static final String KEY_VER1_PALLAS_DID_LABELS = "pallas_did_labels";
    private static final String KEY_VER1_PALLAS_VID_LABELS = "pallas_vid_labels";
    private static final String KEY_VER1_PEAK = "peak";
    private static final String KEY_VER1_POPULARITY_LEVEL = "popularity_level";
    private static final String KEY_VER1_SEED = "key_seed";
    private static final String KEY_VER1_SEEK_TS = "seek_ts";
    private static final String KEY_VER1_SUBTITLE_INFO = "subtitle_infos";
    private static final String KEY_VER1_SUBTITLE_LANGS = "subtitle_langs";
    private static final String KEY_VER1_SUBTITLE_POSITION = "subtitle_position";
    private static final String KEY_VER1_SUBTITLE_POSITION_X = "x";
    private static final String KEY_VER1_SUBTITLE_POSITION_Y = "y";
    private static final String KEY_VER1_URL_EXPIRE = "url_expire";
    private static final String KEY_VER1_USER_ID = "user_id";
    private static final String KEY_VER1_VIDEOMODEL_VERSION = "version";
    private static final String KEY_VER1_VIDEO_1 = "video_1";
    private static final String KEY_VER1_VIDEO_2 = "video_2";
    private static final String KEY_VER1_VIDEO_3 = "video_3";
    private static final String KEY_VER1_VIDEO_4 = "video_4";
    private static final String KEY_VER1_VIDEO_5 = "video_5";
    private static final String KEY_VER1_VIDEO_6 = "video_6";
    private static final String KEY_VER1_VIDEO_7 = "video_7";
    private static final String KEY_VER1_VIDEO_8 = "video_8";
    private static final String KEY_VER1_VIDEO_DURATION = "video_duration";
    private static final String KEY_VER1_VIDEO_ENABLE_SSL = "enable_ssl";
    private static final String KEY_VER1_VIDEO_ID = "video_id";
    private static final String KEY_VER1_VIDEO_LIST = "video_list";
    private static final String KEY_VER1_VIDEO_NAME = "video_name";
    private static final String KEY_VER1_VIDEO_STATUS = "status";
    private static final String KEY_VER1_VIDEO_STYLE = "video_style";
    private static final String KEY_VER1_VIDEO_VALIDATE = "validate";
    private static final String KEY_VER1_VOLUME = "volume";
    private static final String KEY_VER1_VOLUME_INFO_JSON = "volume_info_json";
    private static final String KEY_VER1_VOLUME_LOUDNESS_END = "loudness_range_end";
    private static final String KEY_VER1_VOLUME_LOUDNESS_RANGE = "loudness_range";
    private static final String KEY_VER1_VOLUME_LOUDNESS_START = "loudness_range_start";
    private static final String KEY_VER1_VOLUME_MAX_MOM = "maximum_momentary_loudness";
    private static final String KEY_VER1_VOLUME_SHORTERM = "maximum_short_term_loudness";
    private static final String KEY_VER1_VOLUME_VER = "version";
    private static final String KEY_VER2_ADAPTIVE_INFO = "AdaptiveInfo";
    private static final String KEY_VER2_BIG_THUMBS = "BigThumbs";
    private static final String KEY_VER2_ENABLE_ADAPTIVE = "EnableAdaptive";
    private static final String KEY_VER2_MEDIA_TYPE = "MediaType";
    private static final String KEY_VER2_PLAY_INFO_LIST = "PlayInfoList";
    private static final String KEY_VER2_POSTER_URL = "CoverUrl";
    private static final String KEY_VER2_SEEK_TS = "Seekts";
    private static final String KEY_VER2_TOTAL_COUNT = "TotalCount";
    private static final String KEY_VER2_VIDEO_DURATION = "Duration";
    private static final String KEY_VER2_VIDEO_ENABLE_SSL = "EnableSSL";
    private static final String KEY_VER2_VIDEO_ID = "VideoID";
    private static final String KEY_VER2_VIDEO_STATUS = "Status";
    private static final String KEY_VER4_ADAPTIVE_INFO = "AdaptiveInfo";
    private static final String KEY_VER4_BARRAGE_MASK_INFO = "BarrageMaskInfo";
    private static final String KEY_VER4_BARRAGE_MASK_URL = "BarrageMaskUrl";
    private static final String KEY_VER4_ENABLE_ADAPTIVE = "EnableAdaptive";
    private static final String KEY_VER4_FILE_TYPE = "FileType";
    private static final String KEY_VER4_PLAY_INFO_LIST = "PlayInfoList";
    private static final String KEY_VER4_POSTER_URL = "PosterUrl";
    private static final String KEY_VER4_SUBTITLE_INFO = "SubtitleInfoList";
    private static final String KEY_VER4_THUMB_INFO_LIST = "ThumbInfoList";
    private static final String KEY_VER4_TOTAL_COUNT = "TotalCount";
    private static final String KEY_VER4_VIDEOMODEL_VERSION = "Version";
    private static final String KEY_VER4_VIDEO_DURATION = "Duration";
    private static final String KEY_VER4_VIDEO_ENABLE_SSL = "EnableSSL";
    private static final String KEY_VER4_VIDEO_ID = "Vid";
    private static final String KEY_VER4_VIDEO_STATUS = "Status";
    public static int TYPE_AUDIO = 1;
    public static int TYPE_VIDEO = 0;
    public static final int VALUE_VIDEO_REF_AI_BARRAGE_URL = 235;
    public static final int VALUE_VIDEO_REF_AUTO_DEFINITION = 107;
    public static final int VALUE_VIDEO_REF_BARRAGE_MASK_URL = 221;
    public static final int VALUE_VIDEO_REF_BASH_STRING = 8;
    public static final int VALUE_VIDEO_REF_BUSINESS_ID = 246;
    public static final int VALUE_VIDEO_REF_CATEGORY = 232;
    public static final int VALUE_VIDEO_REF_CODEC_HAS_H264 = 203;
    public static final int VALUE_VIDEO_REF_CODEC_HAS_h265 = 204;
    public static final int VALUE_VIDEO_REF_CODEC_HAS_h266 = 228;
    public static final int VALUE_VIDEO_REF_CONST_DEPTH = 236;
    public static final int VALUE_VIDEO_REF_DECODING_MODE = 223;
    public static final int VALUE_VIDEO_REF_DEFAULT_AUDIO_INFO_ID = 230;
    public static final int VALUE_VIDEO_REF_DNS_TIME = 216;
    public static final int VALUE_VIDEO_REF_DUBBED_AUDIO_INFO_LIST = 231;
    public static final int VALUE_VIDEO_REF_DYNAMIC_BACKUP_URL = 109;
    public static final int VALUE_VIDEO_REF_DYNAMIC_MAIN_URL = 108;
    public static final int VALUE_VIDEO_REF_DYNAMIC_TYPE = 215;
    public static final int VALUE_VIDEO_REF_DYNAMIC_URLS = 213;
    public static final int VALUE_VIDEO_REF_DYNAMIC_VIDEO_List = 210;
    public static final int VALUE_VIDEO_REF_ENABLE_ADAPTIVE = 222;
    public static final int VALUE_VIDEO_REF_FALLBACK_API = 217;
    public static final int VALUE_VIDEO_REF_FIRST_SUB_VID = 233;
    public static final int VALUE_VIDEO_REF_FORMAT = 211;
    public static final int VALUE_VIDEO_REF_FORMAT_HAS_DASH = 205;
    public static final int VALUE_VIDEO_REF_FORMAT_HAS_HLS = 208;
    public static final int VALUE_VIDEO_REF_FORMAT_HAS_MP4 = 206;
    public static final int VALUE_VIDEO_REF_FORMAT_HAS_MPD = 207;
    public static final int VALUE_VIDEO_REF_FULL_SCREEN_STRATEGY = 226;
    public static final int VALUE_VIDEO_REF_HAS_EMBEDED_SUBTITLE = 229;
    public static final int VALUE_VIDEO_REF_KEY_SEED = 218;
    public static final int VALUE_VIDEO_REF_KEY_URL_ENCRYPTED = 219;
    public static final int VALUE_VIDEO_REF_LABEL_USAGE = 245;
    public static final int VALUE_VIDEO_REF_LOUDNESS = 224;
    public static final int VALUE_VIDEO_REF_MASK_FILE_HASH = 241;
    public static final int VALUE_VIDEO_REF_MASK_FILE_SIZE = 243;
    public static final int VALUE_VIDEO_REF_MASK_HEAD_LEN = 242;
    public static final int VALUE_VIDEO_REF_MEDIA_TYPE = 7;
    public static final int VALUE_VIDEO_REF_MODEL_VERSION = 9;
    public static final int VALUE_VIDEO_REF_MULTI_BITRATE_REFACTOR = 253;
    public static final int VALUE_VIDEO_REF_ORIGINAL_AUDIO_INFO_LIST = 234;
    public static final int VALUE_VIDEO_REF_PALLAS_DID_LABELS = 244;
    public static final int VALUE_VIDEO_REF_PALLAS_VID_LABELS = 237;
    public static final int VALUE_VIDEO_REF_PEAK = 225;
    public static final int VALUE_VIDEO_REF_PLACEHOLDER = 254;
    public static final int VALUE_VIDEO_REF_POPULARITY_LEVEL = 227;
    public static final int VALUE_VIDEO_REF_POSTER_URL = 201;
    public static final int VALUE_VIDEO_REF_STATUS = 4;
    public static final int VALUE_VIDEO_REF_SUBTITLE_POSITION_X = 239;
    public static final int VALUE_VIDEO_REF_SUBTITLE_POSITION_Y = 240;
    public static final int VALUE_VIDEO_REF_THUMB_INFO_LIST = 212;
    public static final int VALUE_VIDEO_REF_TOTAL_COUNT = 209;
    public static final int VALUE_VIDEO_REF_URL_EXPIRE = 220;
    public static final int VALUE_VIDEO_REF_USER_ID = 1;
    public static final int VALUE_VIDEO_REF_VIDEO_DURATION = 3;
    public static final int VALUE_VIDEO_REF_VIDEO_ENABLE_SSL = 106;
    public static final int VALUE_VIDEO_REF_VIDEO_ID = 2;
    public static final int VALUE_VIDEO_REF_VIDEO_LIST = 5;
    public static final int VALUE_VIDEO_REF_VIDEO_NAME = 104;
    public static final int VALUE_VIDEO_REF_VIDEO_SEEK_TS = 214;
    public static final int VALUE_VIDEO_REF_VIDEO_VALIDATE = 105;
    public static final int VALUE_VIDEO_REF_VOLUME_INFO_JSON = 260;
    public static final int VALUE_VIDEO_REF_VOLUME_LU_END = 248;
    public static final int VALUE_VIDEO_REF_VOLUME_LU_RANGE = 252;
    public static final int VALUE_VIDEO_REF_VOLUME_LU_START = 247;
    public static final int VALUE_VIDEO_REF_VOLUME_MAX_MOM = 249;
    public static final int VALUE_VIDEO_REF_VOLUME_MAX_SHOTERM = 250;
    public static final int VALUE_VIDEO_REF_VOLUME_VER = 251;
    private String mAIBarrageUrl;
    private VideoAdaptiveInfo mAdaptiveInfo;
    private VideoAdaptiveInfo mAdaptiveInfoVer2;
    private String[] mAllQualityInfos;
    private Resolution[] mAllResolutions;
    public String mAutoDefinition;
    public String mBackupURL;
    private String mBarrageMaskUrl;
    private String mBid;
    private int mCategory;
    public String mDecodingMode;
    private JSONObject mDnsInfo;
    private Map<String, VideoModelPb.DNS> mDnsInfoVer3;
    private long mDnsTime;
    public List<VideoInfo> mDubbedAudioInfo;
    public List<VideoInfo> mDynamicVideoList;
    public boolean mEnableAdaptive;
    public boolean mEnableSSL;
    public String mFallbackApi;
    private String mFirstSubVid;
    public String mFullScreen;
    public String mKeyseed;
    public String mLabelUsage;
    public float mLoudness;
    private float mLuEnd;
    private float mLuRange;
    private float mLuStart;
    public String mMainURL;
    private String mMaskFileHash;
    private long mMaskFileSize;
    private int mMaskHeadLen;
    public BarrageMaskInfo mMaskInfo;
    private float mMaxMomLu;
    private float mMaxShortermLu;
    public String mMediaType;
    public int mMediaTypeInt;
    private int mMediaTypeIntVer2;
    private String mMediaTypeVer2;
    public List<VideoInfo> mOriginalAudioInfo;
    private String mPallasDidLabels;
    private String mPallasVidLabels;
    public float mPeak;
    public int mPopularityLevel;
    private String mPosterUrl;
    private String mPosterUrlVer2;
    public VideoSeekTs mSeekTs;
    private VideoSeekTs mSeekTsVer2;
    public int mStatus;
    private int mStatusVer2;
    public List<SubInfo> mSubInfoList;
    public int[] mSubLangs;
    public List<VideoThumbInfo> mThumbInfoList;
    private List<VideoThumbInfo> mThumbInfoListVer2;
    private int mTotalCount;
    private int mTotalCountVer2;
    public String[] mURLs;
    private long mUrlExpire;
    public String mUserId;
    public String mValidate;
    public int mVideoDuration;
    private int mVideoDurationVer2;
    public String mVideoId;
    private String mVideoIdVer2;
    public List<VideoInfo> mVideoList;
    private List<VideoInfo> mVideoListVer2;
    public String mVideoName;
    public VideoStyle mVideoStyle;
    private int mVolumInfoVer;
    private String mVolumeInfoJson;
    private int mVersion = 1;
    private ArrayList<Resolution> mAllResolutionsArray = new ArrayList<>();
    private ArrayList<String> mAllQualityArray = new ArrayList<>();
    private String[] mCodecArray = null;
    private String mDynamicType = "";
    private String mFormat = TTVideoEngineInterface.FORMAT_TYPE_MP4;
    private String mBashString = "";
    private boolean mCodecHash265 = false;
    private boolean mCodecHash266 = false;
    private boolean mCodecHasH264 = false;
    private boolean mFormatHasDASH = false;
    private boolean mFormatHasMPD = false;
    private boolean mFormatHasMP4 = false;
    private boolean mFormatHasHls = false;
    private boolean mHasEmbeddedSubtitle = false;
    public int[] mDefaultInfoId = {-1, -1};
    private boolean mMBRefactor = false;
    public float mConstDepth = 0.0f;
    public float mSubtitlePositionX = 0.0f;
    public float mSubtitlePositionY = 0.0f;
    private boolean mURLEncrypted = false;
    private HashMap<String, Resolution> mVideoResolutionMap = TTHelper.defaultVideoResolutionMap();
    private HashMap<String, Resolution> mAudioResolutionMap = TTHelper.defaultAudioResolutionMap();

    public VideoRef() {
        int i7 = TYPE_VIDEO;
        this.mMediaTypeInt = i7;
        this.mLoudness = 0.0f;
        this.mPeak = 0.0f;
        this.mLuRange = 0.0f;
        this.mLuStart = 0.0f;
        this.mLuEnd = 0.0f;
        this.mMaxMomLu = 0.0f;
        this.mMaxShortermLu = 0.0f;
        this.mVolumInfoVer = 0;
        this.mVolumeInfoJson = "";
        this.mFirstSubVid = null;
        this.mPallasVidLabels = "";
        this.mPallasDidLabels = "";
        this.mBid = "";
        this.mCategory = 0;
        this.mVideoListVer2 = null;
        this.mMediaTypeIntVer2 = i7;
        this.mUrlExpire = 0L;
        this.mMaskFileSize = 0L;
    }

    public static String VideoListToBashString(List<VideoInfo> list) {
        JSONObject jSONObjectVideoListToJsonObject = VideoListToJsonObject(list);
        return jSONObjectVideoListToJsonObject != null ? jSONObjectVideoListToJsonObject.toString() : "";
    }

    public static JSONObject VideoListToJsonObject(List<VideoInfo> list) {
        JSONObject bashJsonObject;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    for (VideoInfo videoInfo : list) {
                        if (videoInfo != null && (bashJsonObject = videoInfo.toBashJsonObject()) != null) {
                            if (videoInfo.getMediatype() == TYPE_VIDEO) {
                                jSONArray.put(bashJsonObject);
                            } else if (videoInfo.getMediatype() == TYPE_AUDIO) {
                                jSONArray2.put(bashJsonObject);
                            }
                        }
                    }
                    if (jSONArray.length() > 0 || jSONArray2.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(KEY_VER1_DYNAMIC_VIDEO_LIST, jSONArray);
                        jSONObject.put(KEY_VER1_DYNAMIC_AUDIO_LIST, jSONArray2);
                        return jSONObject;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c A[PHI: r1
  0x004c: PHI (r1v30 com.ss.ttvideoengine.Resolution) = 
  (r1v1 com.ss.ttvideoengine.Resolution)
  (r1v4 com.ss.ttvideoengine.Resolution)
  (r1v5 com.ss.ttvideoengine.Resolution)
  (r1v6 com.ss.ttvideoengine.Resolution)
  (r1v7 com.ss.ttvideoengine.Resolution)
  (r1v8 com.ss.ttvideoengine.Resolution)
  (r1v9 com.ss.ttvideoengine.Resolution)
  (r1v10 com.ss.ttvideoengine.Resolution)
  (r1v11 com.ss.ttvideoengine.Resolution)
  (r1v12 com.ss.ttvideoengine.Resolution)
  (r1v13 com.ss.ttvideoengine.Resolution)
  (r1v14 com.ss.ttvideoengine.Resolution)
  (r1v15 com.ss.ttvideoengine.Resolution)
  (r1v16 com.ss.ttvideoengine.Resolution)
  (r1v17 com.ss.ttvideoengine.Resolution)
  (r1v18 com.ss.ttvideoengine.Resolution)
  (r1v19 com.ss.ttvideoengine.Resolution)
  (r1v20 com.ss.ttvideoengine.Resolution)
  (r1v21 com.ss.ttvideoengine.Resolution)
  (r1v22 com.ss.ttvideoengine.Resolution)
  (r1v23 com.ss.ttvideoengine.Resolution)
  (r1v24 com.ss.ttvideoengine.Resolution)
  (r1v25 com.ss.ttvideoengine.Resolution)
  (r1v26 com.ss.ttvideoengine.Resolution)
  (r1v27 com.ss.ttvideoengine.Resolution)
  (r1v28 com.ss.ttvideoengine.Resolution)
  (r1v29 com.ss.ttvideoengine.Resolution)
 binds: [B:12:0x004a, B:18:0x0065, B:21:0x0072, B:24:0x007f, B:27:0x008c, B:30:0x0099, B:33:0x00a6, B:36:0x00b3, B:39:0x00c0, B:42:0x00cd, B:45:0x00db, B:48:0x00e9, B:51:0x00f7, B:54:0x0105, B:57:0x0113, B:60:0x0121, B:63:0x012f, B:66:0x013d, B:69:0x014b, B:72:0x0159, B:75:0x0167, B:78:0x0175, B:81:0x0183, B:84:0x0191, B:87:0x019f, B:90:0x01ad, B:93:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ss.ttvideoengine.model.VideoInfo _generateVideoInfo(org.json.JSONObject r4, int r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.model.VideoRef._generateVideoInfo(org.json.JSONObject, int, java.lang.String):com.ss.ttvideoengine.model.VideoInfo");
    }

    public String[] allVideoURLs(Resolution resolution, Map<Integer, String> map) {
        String[] strArr = this.mURLs;
        if (strArr != null && strArr.length > 0) {
            return strArr;
        }
        VideoInfo videoInfo = getVideoInfo(resolution, map);
        return videoInfo == null ? new String[0] : videoInfo.getValueStrArr(16);
    }

    /* JADX WARN: Removed duplicated region for block: B:279:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0944 A[LOOP:13: B:373:0x093e->B:375:0x0944, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x09a6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x09d1  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x09f6  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0a0e  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0a1e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void extractFields(org.json.JSONObject r25) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 2704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.model.VideoRef.extractFields(org.json.JSONObject):void");
    }

    public String[] getCodecs() {
        if (this.mCodecArray == null) {
            List<VideoInfo> videoInfoList = getVideoInfoList();
            ArrayList arrayList = new ArrayList();
            if (videoInfoList != null && videoInfoList.size() > 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null) {
                        String valueStr = videoInfo.getValueStr(8);
                        if (!TextUtils.isEmpty(valueStr) && !arrayList.contains(valueStr)) {
                            arrayList.add(valueStr);
                        }
                    }
                }
            }
            String[] strArr = new String[arrayList.size()];
            this.mCodecArray = strArr;
            arrayList.toArray(strArr);
        }
        return this.mCodecArray;
    }

    public JSONObject getDnsInfo() {
        return this.mDnsInfo;
    }

    public String getResolutionStr(VideoInfo videoInfo) {
        if (videoInfo == null) {
            return resolutionToString(Resolution.Standard);
        }
        int mediatype = videoInfo.getMediatype();
        if (mediatype == TYPE_AUDIO) {
            String valueStr = videoInfo.getValueStr(18);
            return valueStr != null ? valueStr : resolutionToString(Resolution.Standard, mediatype);
        }
        if (mediatype != TYPE_VIDEO) {
            return resolutionToString(Resolution.Standard);
        }
        String valueStr2 = videoInfo.getValueStr(7);
        return valueStr2 != null ? valueStr2 : resolutionToString(Resolution.Standard, mediatype);
    }

    public VideoSeekTs getSeekTs() {
        return this.mVersion == 2 ? this.mSeekTsVer2 : this.mSeekTs;
    }

    public List<SubInfo> getSubInfoList() {
        return this.mSubInfoList;
    }

    public String[] getSupportQualityInfos() {
        return this.mAllQualityInfos;
    }

    public Resolution[] getSupportResolutions() {
        return this.mAllResolutions;
    }

    @Deprecated
    public int[] getSupportSubtitleLangs() {
        return this.mSubLangs;
    }

    public List<VideoThumbInfo> getThumbInfoList() {
        return this.mVersion == 2 ? this.mThumbInfoListVer2 : this.mThumbInfoList;
    }

    public Boolean getValueBool(int i7) {
        if (i7 == 106) {
            return Boolean.valueOf(this.mEnableSSL);
        }
        if (i7 == 222) {
            return Boolean.valueOf(this.mEnableAdaptive);
        }
        if (i7 == 253) {
            return Boolean.valueOf(this.mMBRefactor);
        }
        if (i7 == 228) {
            return Boolean.valueOf(this.mCodecHash266);
        }
        if (i7 == 229) {
            return Boolean.valueOf(this.mHasEmbeddedSubtitle);
        }
        switch (i7) {
            case 203:
                return Boolean.valueOf(this.mCodecHasH264);
            case 204:
                return Boolean.valueOf(this.mCodecHash265);
            case 205:
                return Boolean.valueOf(this.mFormatHasDASH);
            case 206:
                return Boolean.valueOf(this.mFormatHasMP4);
            case 207:
                return Boolean.valueOf(this.mFormatHasMPD);
            case 208:
                return Boolean.valueOf(this.mFormatHasHls);
            default:
                return Boolean.FALSE;
        }
    }

    public float getValueFloat(int i7) {
        if (i7 == 224) {
            return this.mLoudness;
        }
        if (i7 == 225) {
            return this.mPeak;
        }
        if (i7 == 236) {
            return this.mConstDepth;
        }
        if (i7 == 252) {
            return this.mLuRange;
        }
        if (i7 == 239) {
            return this.mSubtitlePositionX;
        }
        if (i7 == 240) {
            return this.mSubtitlePositionY;
        }
        switch (i7) {
            case 247:
                return this.mLuStart;
            case 248:
                return this.mLuEnd;
            case 249:
                return this.mMaxMomLu;
            case 250:
                return this.mMaxShortermLu;
            default:
                return 0.0f;
        }
    }

    public int getValueInt(int i7) {
        int i9 = this.mVersion;
        if (i9 == 2) {
            if (i7 == 3) {
                return this.mVideoDurationVer2;
            }
            if (i7 == 4) {
                return this.mStatusVer2;
            }
            if (i7 == 7) {
                return this.mMediaTypeIntVer2;
            }
            if (i7 == 209) {
                return this.mTotalCountVer2;
            }
            if (i7 == 230) {
                return this.mDefaultInfoId[TYPE_AUDIO];
            }
            if (i7 == 232) {
                return this.mCategory;
            }
            if (i7 == 242) {
                return this.mMaskHeadLen;
            }
            if (i7 != 251) {
                return 0;
            }
            return this.mVolumInfoVer;
        }
        if (i7 == 3) {
            return this.mVideoDuration;
        }
        if (i7 == 4) {
            return this.mStatus;
        }
        if (i7 == 7) {
            return this.mMediaTypeInt;
        }
        if (i7 == 9) {
            return i9;
        }
        if (i7 == 209) {
            return this.mTotalCount;
        }
        if (i7 == 227) {
            return this.mPopularityLevel;
        }
        if (i7 == 230) {
            return this.mDefaultInfoId[TYPE_AUDIO];
        }
        if (i7 == 232) {
            return this.mCategory;
        }
        if (i7 == 242) {
            return this.mMaskHeadLen;
        }
        if (i7 != 251) {
            return 0;
        }
        return this.mVolumInfoVer;
    }

    public List<VideoInfo> getValueList(int i7) {
        if (this.mVersion == 2) {
            if (i7 != 5) {
                return null;
            }
            return this.mVideoListVer2;
        }
        if (i7 == 5) {
            return this.mVideoList;
        }
        if (i7 == 210) {
            return this.mDynamicVideoList;
        }
        if (i7 == 231) {
            return this.mDubbedAudioInfo;
        }
        if (i7 != 234) {
            return null;
        }
        return this.mOriginalAudioInfo;
    }

    public long getValueLong(int i7) {
        if (i7 == 216) {
            return this.mDnsTime;
        }
        if (i7 == 220) {
            return this.mUrlExpire;
        }
        if (i7 != 243) {
            return 0L;
        }
        return this.mMaskFileSize;
    }

    public String getValueStr(int i7) {
        if (i7 == 211) {
            return this.mFormat;
        }
        if (i7 == 215) {
            return this.mDynamicType;
        }
        if (i7 == 8) {
            return this.mBashString;
        }
        if (i7 == 233) {
            return this.mFirstSubVid;
        }
        if (i7 == 237) {
            return this.mPallasVidLabels;
        }
        if (i7 == 244) {
            return this.mPallasDidLabels;
        }
        if (i7 == 245) {
            return this.mLabelUsage;
        }
        if (i7 == 260) {
            return this.mVolumeInfoJson;
        }
        if (this.mVersion == 2) {
            return i7 != 2 ? i7 != 7 ? i7 != 201 ? "" : this.mPosterUrlVer2 : this.mMediaTypeVer2 : this.mVideoIdVer2;
        }
        if (i7 == 1) {
            return this.mUserId;
        }
        if (i7 == 2) {
            return this.mVideoId;
        }
        if (i7 == 7) {
            return this.mMediaType;
        }
        if (i7 == 201) {
            return this.mPosterUrl;
        }
        if (i7 == 221) {
            return this.mBarrageMaskUrl;
        }
        if (i7 == 223) {
            return this.mDecodingMode;
        }
        if (i7 == 226) {
            return this.mFullScreen;
        }
        if (i7 == 235) {
            return this.mAIBarrageUrl;
        }
        if (i7 == 241) {
            return this.mMaskFileHash;
        }
        if (i7 == 246) {
            return this.mBid;
        }
        if (i7 == 104) {
            return this.mVideoName;
        }
        if (i7 == 105) {
            return this.mValidate;
        }
        if (i7 == 217) {
            return this.mFallbackApi;
        }
        if (i7 == 218) {
            return this.mKeyseed;
        }
        switch (i7) {
            case 107:
                return this.mAutoDefinition;
            case 108:
                return this.mMainURL;
            case 109:
                return this.mBackupURL;
            default:
                return "";
        }
    }

    public int getVersion() {
        return this.mVersion;
    }

    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map) {
        return getVideoInfo(resolution, getValueInt(7), map);
    }

    public List<VideoInfo> getVideoInfoList() {
        if (this.mVersion == 2) {
            return this.mVideoListVer2;
        }
        List<VideoInfo> list = this.mVideoList;
        List<VideoInfo> list2 = (list == null || list.size() <= 0) ? null : this.mVideoList;
        List<VideoInfo> list3 = this.mDynamicVideoList;
        return (list3 == null || list3.size() <= 0) ? list2 : this.mDynamicVideoList;
    }

    @Nullable
    @Deprecated
    public VideoInfo getVideoInfoWithClarity(String str) {
        List<VideoInfo> videoInfoList;
        if (TextUtils.isEmpty(str) || (videoInfoList = getVideoInfoList()) == null || videoInfoList.size() == 0) {
            return null;
        }
        for (int i7 = 0; i7 < videoInfoList.size(); i7++) {
            if (videoInfoList.get(i7) != null && getResolutionStr(videoInfoList.get(i7)).equals(str)) {
                return videoInfoList.get(i7);
            }
        }
        return videoInfoList.get(0);
    }

    public void parseFromPb(VideoModelPb.VideoInfo videoInfo) {
    }

    public String resolutionToString(Resolution resolution) {
        return resolutionToString(resolution, getValueInt(7));
    }

    public void setUpResolution(HashMap<String, Resolution> map) {
        int valueInt = getValueInt(7);
        if (map == null || map.size() <= 0) {
            map = valueInt == TYPE_AUDIO ? this.mAudioResolutionMap : this.mVideoResolutionMap;
        } else if (valueInt == TYPE_AUDIO) {
            this.mAudioResolutionMap = map;
        } else {
            this.mVideoResolutionMap = map;
        }
        Resolution resolution = Resolution.Undefine;
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null) {
            for (int i7 = 0; i7 < videoInfoList.size(); i7++) {
                VideoInfo videoInfo = videoInfoList.get(i7);
                if (videoInfo != null && videoInfo.getMediatype() == valueInt) {
                    videoInfo.setResolutionBaseMap(map);
                    Resolution resolution2 = videoInfo.getResolution();
                    String valueStr = videoInfo.getValueStr(32);
                    if (!this.mAllQualityArray.contains(valueStr)) {
                        this.mAllQualityArray.add(valueStr);
                    }
                    if (!this.mAllResolutionsArray.contains(resolution2)) {
                        this.mAllResolutionsArray.add(resolution2);
                    }
                }
            }
        }
        Resolution[] resolutionArr = new Resolution[this.mAllResolutionsArray.size()];
        this.mAllResolutions = resolutionArr;
        this.mAllResolutionsArray.toArray(resolutionArr);
        String[] strArr = new String[this.mAllQualityArray.size()];
        this.mAllQualityInfos = strArr;
        this.mAllQualityArray.toArray(strArr);
    }

    public void setValue(int i7, String str) {
        if (i7 == 1) {
            this.mUserId = str;
            return;
        }
        if (i7 == 2) {
            this.mVideoId = str;
            this.mVideoIdVer2 = str;
            if (TextUtils.isEmpty(this.mBid)) {
                this.mBid = str;
                return;
            }
            return;
        }
        if (i7 == 7) {
            this.mMediaTypeVer2 = str;
            this.mMediaType = str;
            return;
        }
        if (i7 == 201) {
            this.mPosterUrlVer2 = str;
            return;
        }
        if (i7 == 233) {
            this.mFirstSubVid = str;
            return;
        }
        if (i7 == 104) {
            this.mVideoName = str;
            return;
        }
        if (i7 == 105) {
            this.mValidate = str;
            return;
        }
        switch (i7) {
            case 107:
                this.mAutoDefinition = str;
                break;
            case 108:
                this.mMainURL = str;
                break;
            case 109:
                this.mBackupURL = str;
                break;
        }
    }

    public void setValueStr(int i7, String str) {
        if (i7 == 218) {
            this.mKeyseed = str;
            return;
        }
        if (i7 != 245) {
            if (i7 != 246) {
                return;
            }
            this.mBid = str;
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mLabelUsage = str;
        }
    }

    public void setVersion(int i7) {
        this.mVersion = i7;
    }

    public JSONObject toBashJsonObject() {
        return VideoListToJsonObject(getVideoInfoList());
    }

    public String toBashString() {
        return VideoListToBashString(getVideoInfoList());
    }

    public String resolutionToString(Resolution resolution, int i7) {
        String key;
        Iterator<Map.Entry<String, Resolution>> it = (i7 == TYPE_AUDIO ? this.mAudioResolutionMap : this.mVideoResolutionMap).entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                key = null;
                break;
            }
            Map.Entry<String, Resolution> next = it.next();
            if (next.getValue().getIndex() == resolution.getIndex()) {
                key = next.getKey();
                break;
            }
        }
        return TextUtils.isEmpty(key) ? resolution.toString(i7) : key;
    }

    @Nullable
    public VideoInfo getVideoInfo(Map<Integer, String> map) {
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    if (map != null && map.size() != 0) {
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
        }
        return null;
    }

    @Nullable
    public VideoInfo getVideoInfo(Resolution resolution, int i7, Map<Integer, String> map) {
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && i7 == videoInfo.getMediatype()) {
                    if (map != null && map.containsKey(42)) {
                        String str = map.get(42);
                        if (!TextUtils.isEmpty(videoInfo.getValueStr(42)) && videoInfo.getValueStr(42).equals(str)) {
                            return videoInfo;
                        }
                    }
                    if (map != null && map.containsKey(32)) {
                        String str2 = map.get(32);
                        if (!TextUtils.isEmpty(videoInfo.getValueStr(32)) && videoInfo.getValueStr(32).equals(str2)) {
                            return videoInfo;
                        }
                    }
                    if (map != null && map.containsKey(18)) {
                        String str3 = map.get(18);
                        if (!TextUtils.isEmpty(videoInfo.getValueStr(18)) && videoInfo.getValueStr(18).equals(str3)) {
                            return videoInfo;
                        }
                    }
                    if (resolution == videoInfo.getResolution()) {
                        if (map != null && map.size() != 0) {
                            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                                int iIntValue = entry.getKey().intValue();
                                String value = entry.getValue();
                                if (TextUtils.isEmpty(value) || value.equals(videoInfo.getValueStr(iIntValue))) {
                                }
                            }
                        }
                        return videoInfo;
                    }
                    continue;
                }
            }
        }
        return null;
    }

    public void setValue(int i7, boolean z3) {
        if (i7 == 106) {
            this.mEnableSSL = z3;
        } else {
            if (i7 != 219) {
                return;
            }
            this.mURLEncrypted = z3;
        }
    }

    public void setValue(int i7, int i9) {
        if (i7 == 3) {
            this.mVideoDuration = i9;
            this.mVideoDurationVer2 = i9;
            return;
        }
        if (i7 == 4) {
            this.mStatus = i9;
            return;
        }
        if (i7 == 7) {
            this.mMediaTypeInt = i9;
            this.mMediaTypeIntVer2 = i9;
        } else if (i7 == 209) {
            this.mTotalCountVer2 = i9;
        } else {
            if (i7 != 232) {
                return;
            }
            this.mCategory = i9;
        }
    }

    public void setValue(int i7, String[] strArr) {
        if (i7 != 213) {
            return;
        }
        this.mURLs = strArr;
    }

    public void setValue(int i7, List list) {
        if (i7 == 5) {
            this.mVideoList = list;
            this.mVideoListVer2 = list;
        } else if (i7 == 210) {
            this.mDynamicVideoList = list;
        } else {
            if (i7 != 212) {
                return;
            }
            this.mThumbInfoListVer2 = list;
            this.mThumbInfoList = list;
        }
    }

    public void setValue(int i7, VideoSeekTs videoSeekTs) {
        if (i7 != 214) {
            return;
        }
        this.mSeekTs = videoSeekTs;
        this.mSeekTsVer2 = videoSeekTs;
    }
}
