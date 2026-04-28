package com.ss.ttvideoengine.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoModelPb;
import com.ss.ttvideoengine.utils.TTHelper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoInfo implements IVideoInfo {
    public static final String KEY_LOGO_TYPE = "logo_type";
    private static final String KEY_VER1_AI_BARRAGE_URL = "effect_barrage_url";
    private static final String KEY_VER1_ATYPE = "atype";
    private static final String KEY_VER1_AVG_BITRATE = "avg_bitrate";
    private static final String KEY_VER1_BACKUP_URL = "backup_url";
    private static final String KEY_VER1_BACKUP_URL_1 = "backup_url_1";
    private static final String KEY_VER1_BACKUP_URL_2 = "backup_url_2";
    private static final String KEY_VER1_BACKUP_URL_3 = "backup_url_3";
    private static final String KEY_VER1_BARRAGE_MASK_OFFSET = "barrage_mask_offset";
    private static final String KEY_VER1_BARRAGE_MASK_URL = "barrage_mask_url";
    private static final String KEY_VER1_BITRATE = "bitrate";
    private static final String KEY_VER1_CHECK_INFO = "check_info";
    private static final String KEY_VER1_CODEC_TYPE = "codec_type";
    private static final String KEY_VER1_DEFINITION = "definition";
    private static final String KEY_VER1_DUB_VERSION = "dub_version";
    private static final String KEY_VER1_ENCRYPT = "encrypt";
    private static final String KEY_VER1_FILEID = "file_id";
    private static final String KEY_VER1_FILE_HASH = "file_hash";
    private static final String KEY_VER1_FIRST_MOOF_RANGE = "first_moof_range";
    private static final String KEY_VER1_FITTER_INFO = "fitter_info";
    private static final String KEY_VER1_GBR = "gbr";
    private static final String KEY_VER1_INDEX_RANGE = "index_range";
    private static final String KEY_VER1_INIT_RANGE = "init_range";
    private static final String KEY_VER1_KID = "kid";
    private static final String KEY_VER1_LANGUAGE_CODE = "language_code";
    private static final String KEY_VER1_LANGUAGE_ID = "language_id";
    private static final String KEY_VER1_LOUDNESS = "loudness";
    private static final String KEY_VER1_MAIN_URL = "main_url";
    private static final String KEY_VER1_P2PVERIFYURL = "p2p_verify_url";
    private static final String KEY_VER1_PACKET_OFFSET = "pkt_offset";
    private static final String KEY_VER1_PALLAS_FID_LABELS = "pallas_fid_labels";
    private static final String KEY_VER1_PEAK = "peak";
    private static final String KEY_VER1_PLAY_LOAD_MAX_STEP = "play_load_max_step";
    private static final String KEY_VER1_PLAY_LOAD_MIN_STEP = "play_load_min_step";
    private static final String KEY_VER1_PRELOAD_INTERVAL = "preload_interval";
    private static final String KEY_VER1_PRELOAD_SIZE = "preload_size";
    private static final String KEY_VER1_QUALITY = "quality";
    private static final String KEY_VER1_QUALITY_DESC = "quality_desc";
    private static final String KEY_VER1_QUALITY_TYPE = "quality_type";
    private static final String KEY_VER1_REAL_BITRATE = "real_bitrate";
    private static final String KEY_VER1_SEGMENT_SIZE_INFO = "segment_size_info";
    private static final String KEY_VER1_SIZE = "size";
    private static final String KEY_VER1_SOCKET_BUFFER = "socket_buffer";
    private static final String KEY_VER1_SPADEA = "spade_a";
    private static final String KEY_VER1_STOREPATH = "storePath";
    private static final String KEY_VER1_URL_EXPIRED = "url_expire";
    private static final String KEY_VER1_USE_VIDEO_PROXY = "use_video_proxy";
    private static final String KEY_VER1_VHEIGHT = "vheight";
    private static final String KEY_VER1_VOLUME = "volume";
    private static final String KEY_VER1_VTYPE = "vtype";
    private static final String KEY_VER1_VWIDTH = "vwidth";
    private static final String KEY_VER2_AVG_BITRATE = "AvgBitrate";
    private static final String KEY_VER2_BACKUP_URL = "BackupPlayUrl";
    private static final String KEY_VER2_BITRATE = "Bitrate";
    private static final String KEY_VER2_CHECK_INFO = "CheckInfo";
    private static final String KEY_VER2_CODEC_TYPE = "Codec";
    private static final String KEY_VER2_DEFINITION = "Definition";
    private static final String KEY_VER2_DUB_VERSION = "DubVersion";
    private static final String KEY_VER2_FILEID = "FileID";
    private static final String KEY_VER2_FILE_HASH = "FileHash";
    private static final String KEY_VER2_FIRST_MOOF_RANGE = "FirstMoofRange";
    private static final String KEY_VER2_INDEX_RANGE = "IndexRange";
    private static final String KEY_VER2_INIT_RANGE = "InitRange";
    private static final String KEY_VER2_KID = "PlayAuthID";
    private static final String KEY_VER2_LANGUAGE_CODE = "LanguageCode";
    private static final String KEY_VER2_LANGUAGE_ID = "LanguageId";
    private static final String KEY_VER2_LOGO_TYPE = "Logo";
    private static final String KEY_VER2_MAIN_URL = "MainPlayUrl";
    private static final String KEY_VER2_MEDIA_TYPE = "MediaType";
    private static final String KEY_VER2_P2PVERIFYURL = "P2pVerifyURL";
    private static final String KEY_VER2_PLAY_LOAD_MAX_STEP = "PreloadMaxStep";
    private static final String KEY_VER2_PLAY_LOAD_MIN_STEP = "PreloadMinStep";
    private static final String KEY_VER2_PRELOAD_INTERVAL = "PreloadInterval";
    private static final String KEY_VER2_PRELOAD_SIZE = "PreloadSize";
    private static final String KEY_VER2_QUALITY = "Quality";
    private static final String KEY_VER2_QUALITY_TYPE = "QualityType";
    private static final String KEY_VER2_REAL_BITRATE = "RealBitrate";
    private static final String KEY_VER2_SEGMENT_SIZE_INFO = "SegmentSizeInfo";
    private static final String KEY_VER2_SIZE = "Size";
    private static final String KEY_VER2_SPADEA = "PlayAuth";
    private static final String KEY_VER2_VHEIGHT = "Height";
    private static final String KEY_VER2_VTYPE = "Format";
    private static final String KEY_VER2_VWIDTH = "Width";
    private static final String KEY_VER4_AVG_BITRATE = "AvgBitrate";
    private static final String KEY_VER4_BACKUP_URL = "BackupPlayUrl";
    private static final String KEY_VER4_BACKUP_URL_EXPIRE = "BackupUrlExpire";
    private static final String KEY_VER4_BITRATE = "Bitrate";
    private static final String KEY_VER4_CHECK_INFO = "CheckInfo";
    private static final String KEY_VER4_CODEC_TYPE = "Codec";
    private static final String KEY_VER4_DEFINITION = "Definition";
    private static final String KEY_VER4_FILEID = "FileId";
    private static final String KEY_VER4_FILE_TYPE = "FileType";
    private static final String KEY_VER4_FIRST_MOOF_RANGE = "FirstMoofRange";
    private static final String KEY_VER4_INDEX_RANGE = "IndexRange";
    private static final String KEY_VER4_INIT_RANGE = "InitRange";
    private static final String KEY_VER4_LOGO_TYPE = "LogoType";
    private static final String KEY_VER4_LOUDNESS = "Loudness";
    private static final String KEY_VER4_MAIN_URL = "MainPlayUrl";
    private static final String KEY_VER4_MAIN_URL_EXPIRE = "MainUrlExpire";
    private static final String KEY_VER4_MD5 = "Md5";
    private static final String KEY_VER4_PEAK = "Peak";
    private static final String KEY_VER4_PLAYAUTH = "PlayAuth";
    private static final String KEY_VER4_PLAYAUTHID = "PlayAuthId";
    private static final String KEY_VER4_QUALITY = "Quality";
    private static final String KEY_VER4_QUALITY_TYPE = "QualityType";
    private static final String KEY_VER4_REAL_BITRATE = "RealBitrate";
    private static final String KEY_VER4_SEGMENT_SIZE_INFO = "SegmentSizeInfo";
    private static final String KEY_VER4_SIZE = "Size";
    private static final String KEY_VER4_VHEIGHT = "Height";
    private static final String KEY_VER4_VOLUME = "Volume";
    private static final String KEY_VER4_VTYPE = "Format";
    private static final String KEY_VER4_VWIDTH = "Width";
    public static final int VALUE_VIDEO_HEAD_SIZE = 38;
    public static final int VALUE_VIDEO_INFO_AI_BARRAGE_URL = 43;
    public static final int VALUE_VIDEO_INFO_AVG_BITRATE = 52;
    public static final int VALUE_VIDEO_INFO_BACKUP_URL_1 = 17;
    public static final int VALUE_VIDEO_INFO_BACKUP_URL_2 = 23;
    public static final int VALUE_VIDEO_INFO_BACKUP_URL_3 = 24;
    public static final int VALUE_VIDEO_INFO_BACKUP_URL_EXPIRE = 50;
    public static final int VALUE_VIDEO_INFO_BARRAGE_OFFSET = 33;
    public static final int VALUE_VIDEO_INFO_BARRAGE_URL = 37;
    public static final int VALUE_VIDEO_INFO_BITRATE = 3;
    public static final int VALUE_VIDEO_INFO_CHECK_INFO = 31;
    public static final int VALUE_VIDEO_INFO_CODEC_TYPE = 8;
    public static final int VALUE_VIDEO_INFO_DEFINITION = 7;
    public static final int VALUE_VIDEO_INFO_DURATION = 27;
    public static final int VALUE_VIDEO_INFO_ENCRYPT = 4;
    public static final int VALUE_VIDEO_INFO_FILEID = 28;
    public static final int VALUE_VIDEO_INFO_FILE_HASH = 15;
    public static final int VALUE_VIDEO_INFO_FIRST_MOOF_RANGE = 47;
    public static final int VALUE_VIDEO_INFO_FORMAT_TYPE = 6;
    public static final int VALUE_VIDEO_INFO_GBR = 20;
    public static final int VALUE_VIDEO_INFO_INDEX_RANGE = 35;
    public static final int VALUE_VIDEO_INFO_INFO_ID = 42;
    public static final int VALUE_VIDEO_INFO_INIT_RANGE = 34;
    public static final int VALUE_VIDEO_INFO_KID = 36;
    public static final int VALUE_VIDEO_INFO_LOGO_TYPE = 19;
    public static final int VALUE_VIDEO_INFO_LOUDNESS = 39;
    public static final int VALUE_VIDEO_INFO_MAIN_URL = 0;
    public static final int VALUE_VIDEO_INFO_MAIN_URL_EXPIRE = 49;
    public static final int VALUE_VIDEO_INFO_P2PVERIFYURL = 29;
    public static final int VALUE_VIDEO_INFO_PEAK = 40;
    public static final int VALUE_VIDEO_INFO_PLAY_AUTH = 5;
    public static final int VALUE_VIDEO_INFO_PRELOAD_INTERVAL = 13;
    public static final int VALUE_VIDEO_INFO_PRELOAD_MAX_STEP = 11;
    public static final int VALUE_VIDEO_INFO_PRELOAD_MIN_STEP = 10;
    public static final int VALUE_VIDEO_INFO_PRELOAD_SIZE = 9;
    public static final int VALUE_VIDEO_INFO_QUALITY = 18;
    public static final int VALUE_VIDEO_INFO_QUALITY_DESC = 32;
    public static final int VALUE_VIDEO_INFO_QUALITY_TYPE = 41;
    public static final int VALUE_VIDEO_INFO_REAL_BITRATE = 44;
    public static final int VALUE_VIDEO_INFO_RESOLUTION = 48;
    public static final int VALUE_VIDEO_INFO_RESOLUTION_FILEID = 46;
    public static final int VALUE_VIDEO_INFO_RESOLUTION_STR = 26;
    public static final int VALUE_VIDEO_INFO_SEGMENT_SIZE_INFO = 53;
    public static final int VALUE_VIDEO_INFO_SIZE = 12;
    public static final int VALUE_VIDEO_INFO_SOCKET_BUFFER = 22;
    public static final int VALUE_VIDEO_INFO_STORE_PATH = 25;
    public static final int VALUE_VIDEO_INFO_URLEXPIRED = 30;
    public static final int VALUE_VIDEO_INFO_URLS = 16;
    public static final int VALUE_VIDEO_INFO_URL_EXPIRES = 51;
    public static final int VALUE_VIDEO_INFO_USE_VIDEO_PROXY = 21;
    public static final int VALUE_VIDEO_INFO_VHEIGHT = 2;
    public static final int VALUE_VIDEO_INFO_VWIDTH = 1;
    public static final int VALUE_VIDEO_VIEWPORT = 45;
    public boolean isAutoDefinition;
    private String mAIBarrageUrl;
    private int mAvgBitrate;
    public String mBackupUrl1;
    private String mBackupUrl1Ver2;
    public String mBackupUrl2;
    public String mBackupUrl3;
    public String mBackupUrlExpire;
    private String mBarrageMaskOffset;
    private String mBarrageMaskUrl;
    public int mBitrate;
    private MediaBitrateFitterInfo mBitrateFitterInfo;
    private int mBitrateVer2;
    private String mCheckInfo;
    public String mCodecType;
    private String mCodecTypeVer2;
    public String mDefinition;
    private String mDefinitionVer2;
    public String mDubVersion;
    public boolean mEncrypt;
    public String mFileHash;
    private String mFileHashVer2;
    private String mFileId;
    private String mFirstMoofRange;
    public int mGbr;
    private String mIndexRange;
    public int mInfoId;
    private String mInitRange;
    private String mKeyseed;
    private String mKid;
    public String mLanguageCode;
    public int mLanguageId;
    private String mLogoType;
    private String mLogoTypeVer2;
    public float mLoudness;
    public String mMainUrl;
    public String mMainUrlExpire;
    private String mMainUrlVer2;
    private int mMediaType;
    private String mP2pVerifyUrl;
    public HashMap<Double, Long> mPacketOffset;
    public float mPeak;
    protected JSONObject mPreloadGear;
    public String mQuality;
    private String mQualityDesc;
    private int mQualityType;
    private String mQualityVer2;
    public int mRealBitrate;
    private Resolution mResolution;
    private String mResolutionStr;
    private String mSegmentSizeInfo;
    public long mSize;
    private long mSizeVer2;
    private int mSocketBuffer;
    public String mSpadea;
    private String mSpadeaVer2;
    public String mStorePath;
    public String[] mURLExpires;
    public String[] mURLs;
    private String[] mURLsVer2;
    private long mUrlExpiredT;
    public int mVHeight;
    private int mVHeightVer2;
    public String mVType;
    private String mVTypeVer2;
    public int mVWidth;
    private int mVWidthVer2;
    private int mVersion = 1;
    public int mVideoDuration;
    public int playLoadMaxStep;
    public int playLoadMinStep;
    private int preLoadIntervalVer2;
    private int preLoadMaxStepVer2;
    private int preLoadMinStepVer2;
    private int preLoadSizeVer2;
    public int preloadInterval;
    public int preloadSize;
    public int useVideoProxy;

    @Deprecated
    public VideoInfo(String str) {
        Resolution resolution = Resolution.Standard;
        this.mResolution = resolution;
        this.mResolutionStr = resolution.toString(VideoRef.TYPE_VIDEO);
        this.mFileId = null;
        this.mP2pVerifyUrl = null;
        this.mUrlExpiredT = 0L;
        this.mEncrypt = false;
        this.mSpadea = null;
        this.mSize = 0L;
        this.mVideoDuration = 0;
        this.preloadInterval = 0;
        this.useVideoProxy = 1;
        this.mSocketBuffer = 0;
        this.isAutoDefinition = false;
        this.mMediaType = 0;
        this.mPreloadGear = null;
        this.mLoudness = 0.0f;
        this.mPeak = 0.0f;
        this.mQualityType = 0;
        this.mInfoId = -1;
        this.mLanguageId = -1;
        this.mLanguageCode = "";
        this.mDubVersion = "";
        this.mURLsVer2 = null;
        this.mSpadeaVer2 = null;
        this.mCodecTypeVer2 = null;
        this.preLoadIntervalVer2 = 0;
        this.mSizeVer2 = 0L;
        this.mLogoTypeVer2 = null;
        this.mQualityVer2 = null;
        this.mBackupUrl1Ver2 = null;
        this.mQualityDesc = null;
        this.mBarrageMaskOffset = null;
        this.mBitrateFitterInfo = null;
        this.mMainUrlExpire = "";
        this.mBackupUrlExpire = "";
        this.mURLExpires = null;
        this.mKeyseed = str;
    }

    private void externalizablePallasLabels(String str) {
        String strOptString;
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("preloadsize") || (strOptString = jSONObject.optString("preloadsize")) == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.mPreloadGear = new JSONObject(strOptString);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public VideoInfo copyInfo() {
        VideoInfo videoInfo = new VideoInfo(this.mKeyseed);
        videoInfo.mVersion = this.mVersion;
        videoInfo.mURLs = this.mURLs;
        videoInfo.mURLExpires = this.mURLExpires;
        videoInfo.mMainUrlExpire = this.mMainUrlExpire;
        videoInfo.mBackupUrlExpire = this.mBackupUrlExpire;
        videoInfo.mMainUrl = this.mMainUrl;
        videoInfo.mBackupUrl1 = this.mBackupUrl1;
        videoInfo.mBackupUrl2 = this.mBackupUrl2;
        videoInfo.mBackupUrl3 = this.mBackupUrl3;
        videoInfo.mVWidth = this.mVWidth;
        videoInfo.mVHeight = this.mVHeight;
        videoInfo.mEncrypt = this.mEncrypt;
        videoInfo.mSpadea = this.mSpadea;
        videoInfo.mGbr = this.mGbr;
        videoInfo.mStorePath = this.mStorePath;
        videoInfo.mVType = this.mVType;
        videoInfo.mCodecType = this.mCodecType;
        videoInfo.mFileHash = this.mFileHash;
        videoInfo.mDefinition = this.mDefinition;
        videoInfo.preloadSize = this.preloadSize;
        videoInfo.playLoadMinStep = this.playLoadMinStep;
        videoInfo.playLoadMaxStep = this.playLoadMaxStep;
        videoInfo.mSize = this.mSize;
        videoInfo.mVideoDuration = this.mVideoDuration;
        videoInfo.preloadInterval = this.preloadInterval;
        videoInfo.useVideoProxy = this.useVideoProxy;
        videoInfo.mSocketBuffer = this.mSocketBuffer;
        videoInfo.isAutoDefinition = this.isAutoDefinition;
        videoInfo.mQuality = this.mQuality;
        videoInfo.mLogoType = this.mLogoType;
        videoInfo.mFileHash = this.mFileHash;
        videoInfo.mCheckInfo = this.mCheckInfo;
        videoInfo.mInitRange = this.mInitRange;
        videoInfo.mIndexRange = this.mIndexRange;
        videoInfo.mFirstMoofRange = this.mFirstMoofRange;
        videoInfo.mSegmentSizeInfo = this.mSegmentSizeInfo;
        videoInfo.mKid = this.mKid;
        videoInfo.mQualityType = this.mQualityType;
        videoInfo.mBitrateFitterInfo = this.mBitrateFitterInfo;
        videoInfo.mURLsVer2 = this.mURLsVer2;
        videoInfo.mMainUrlVer2 = this.mMainUrlVer2;
        videoInfo.mVWidthVer2 = this.mVWidthVer2;
        videoInfo.mVHeightVer2 = this.mVHeightVer2;
        videoInfo.mSpadeaVer2 = this.mSpadeaVer2;
        videoInfo.mVTypeVer2 = this.mVTypeVer2;
        videoInfo.mCodecTypeVer2 = this.mCodecTypeVer2;
        videoInfo.mDefinitionVer2 = this.mDefinitionVer2;
        videoInfo.preLoadSizeVer2 = this.preLoadSizeVer2;
        videoInfo.preLoadMinStepVer2 = this.preLoadMinStepVer2;
        videoInfo.preLoadMaxStepVer2 = this.preLoadMaxStepVer2;
        videoInfo.mSizeVer2 = this.mSizeVer2;
        videoInfo.preLoadIntervalVer2 = this.preLoadIntervalVer2;
        videoInfo.mLogoTypeVer2 = this.mLogoTypeVer2;
        videoInfo.mFileId = this.mFileId;
        videoInfo.mP2pVerifyUrl = this.mP2pVerifyUrl;
        videoInfo.mMediaType = this.mMediaType;
        videoInfo.mFileHashVer2 = this.mFileHashVer2;
        videoInfo.mRealBitrate = this.mRealBitrate;
        videoInfo.mInfoId = this.mInfoId;
        videoInfo.mBitrate = this.mBitrate;
        videoInfo.mQualityVer2 = this.mQualityVer2;
        videoInfo.mBackupUrl1Ver2 = this.mBackupUrl1Ver2;
        videoInfo.mBitrateVer2 = this.mBitrateVer2;
        videoInfo.mAvgBitrate = this.mAvgBitrate;
        return videoInfo;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:276:0x07bb
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:132)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void extractFields(org.json.JSONObject r24) {
        /*
            Method dump skipped, instruction units count: 2740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.model.VideoInfo.extractFields(org.json.JSONObject):void");
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public int fromMediaInfoJsonObject(JSONObject jSONObject) {
        return -1;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    @Nullable
    public MediaBitrateFitterInfo getBitrateFitterInfo() {
        return this.mBitrateFitterInfo;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public int getMediatype() {
        return this.mMediaType;
    }

    public int getPreloadInterval() {
        int i7 = this.mVersion;
        return (i7 == 2 || i7 == 4) ? this.preLoadIntervalVer2 : this.preloadInterval;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public Resolution getResolution() {
        return this.mResolution;
    }

    public int getSocketBuffer() {
        int i7 = this.mVersion;
        if (i7 == 2 || i7 == 4) {
            return 0;
        }
        return this.mSocketBuffer;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public boolean getValueBool(int i7) {
        if (this.mVersion == 1 && i7 == 4) {
            return this.mEncrypt;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public float getValueFloat(int i7) {
        if (i7 == 39) {
            return this.mLoudness;
        }
        if (i7 != 40) {
            return 0.0f;
        }
        return this.mPeak;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public int getValueInt(int i7) {
        if (i7 == 38) {
            MediaBitrateFitterInfo mediaBitrateFitterInfo = this.mBitrateFitterInfo;
            if (mediaBitrateFitterInfo != null) {
                return mediaBitrateFitterInfo.getHeaderSize();
            }
            return 0;
        }
        if (this.mVersion == 2) {
            if (i7 == 1) {
                return this.mVWidthVer2;
            }
            if (i7 == 2) {
                return this.mVHeightVer2;
            }
            if (i7 == 3) {
                return this.mBitrateVer2;
            }
            if (i7 == 13) {
                return this.preLoadIntervalVer2;
            }
            if (i7 == 44) {
                return this.mRealBitrate;
            }
            if (i7 == 52) {
                return this.mAvgBitrate;
            }
            if (i7 == 41) {
                return this.mQualityType;
            }
            if (i7 == 42) {
                return this.mInfoId;
            }
            switch (i7) {
                case 9:
                    return this.preLoadSizeVer2;
                case 10:
                    return this.preLoadMinStepVer2;
                case 11:
                    return this.preLoadMaxStepVer2;
                default:
                    return -1;
            }
        }
        if (i7 == 1) {
            return this.mVWidth;
        }
        if (i7 == 2) {
            return this.mVHeight;
        }
        if (i7 == 3) {
            return this.mBitrate;
        }
        if (i7 == 13) {
            return this.preloadInterval;
        }
        if (i7 == 27) {
            return this.mVideoDuration;
        }
        if (i7 == 44) {
            return this.mRealBitrate;
        }
        if (i7 == 52) {
            return this.mAvgBitrate;
        }
        if (i7 == 41) {
            return this.mQualityType;
        }
        if (i7 == 42) {
            return this.mInfoId;
        }
        switch (i7) {
            case 9:
                return this.preloadSize;
            case 10:
                return this.playLoadMinStep;
            case 11:
                return this.playLoadMaxStep;
            default:
                switch (i7) {
                    case 20:
                        return this.mGbr;
                    case 21:
                        return this.useVideoProxy;
                    case 22:
                        return this.mSocketBuffer;
                    default:
                        return -1;
                }
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public long getValueLong(int i7) {
        if (this.mVersion == 2) {
            if (i7 != 12) {
                return -1L;
            }
            return this.mSizeVer2;
        }
        if (i7 == 12) {
            return this.mSize;
        }
        if (i7 != 30) {
            return -1L;
        }
        return this.mUrlExpiredT;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public String getValueStr(int i7) {
        if (i7 == 26) {
            return this.mResolutionStr;
        }
        if (i7 == 31) {
            return this.mCheckInfo;
        }
        if (i7 == 42) {
            return "" + this.mInfoId;
        }
        if (i7 == 53) {
            return this.mSegmentSizeInfo;
        }
        if (i7 == 28) {
            return this.mFileId;
        }
        if (i7 == 29) {
            return this.mP2pVerifyUrl;
        }
        if (i7 == 47) {
            return this.mFirstMoofRange;
        }
        if (i7 == 48) {
            return this.mResolution.toString(VideoRef.TYPE_VIDEO);
        }
        switch (i7) {
            case 34:
                return this.mInitRange;
            case 35:
                return this.mIndexRange;
            case 36:
                return this.mKid;
            default:
                if (this.mVersion == 2) {
                    if (i7 == 0) {
                        return this.mMainUrlVer2;
                    }
                    if (i7 == 15) {
                        return this.mFileHashVer2;
                    }
                    if (i7 == 5) {
                        return this.mSpadeaVer2;
                    }
                    if (i7 == 6) {
                        return this.mVTypeVer2;
                    }
                    if (i7 == 7) {
                        return this.mDefinitionVer2;
                    }
                    if (i7 == 8) {
                        return this.mCodecTypeVer2;
                    }
                    switch (i7) {
                        case 17:
                            return this.mBackupUrl1Ver2;
                        case 18:
                            return this.mQualityVer2;
                        case 19:
                            return this.mLogoTypeVer2;
                        default:
                            return "";
                    }
                }
                if (i7 == 0) {
                    return this.mMainUrl;
                }
                if (i7 == 15) {
                    return this.mFileHash;
                }
                if (i7 == 37) {
                    return this.mBarrageMaskUrl;
                }
                if (i7 == 43) {
                    return this.mAIBarrageUrl;
                }
                if (i7 == 5) {
                    return this.mSpadea;
                }
                if (i7 == 6) {
                    return this.mVType;
                }
                if (i7 == 7) {
                    return this.mDefinition;
                }
                if (i7 == 8) {
                    return this.mCodecType;
                }
                if (i7 == 32) {
                    return this.mQualityDesc;
                }
                if (i7 == 33) {
                    return this.mBarrageMaskOffset;
                }
                if (i7 == 49) {
                    return this.mMainUrlExpire;
                }
                if (i7 == 50) {
                    return this.mBackupUrlExpire;
                }
                switch (i7) {
                    case 17:
                        return this.mBackupUrl1;
                    case 18:
                        return this.mQuality;
                    case 19:
                        return this.mLogoType;
                    default:
                        switch (i7) {
                            case 23:
                                return this.mBackupUrl2;
                            case 24:
                                return this.mBackupUrl3;
                            case 25:
                                return this.mStorePath;
                            default:
                                return "";
                        }
                }
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public String[] getValueStrArr(int i7) {
        return this.mVersion == 2 ? i7 != 16 ? new String[0] : this.mURLsVer2 : i7 != 16 ? i7 != 51 ? new String[0] : this.mURLExpires : this.mURLs;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean isUseVideoProxy() {
        int i7 = this.mVersion;
        return (i7 == 2 || i7 == 4 || this.useVideoProxy != 1) ? false : true;
    }

    public void parseFromPb(VideoModelPb.Audio audio) {
    }

    public void setMediaType(int i7) {
        this.mMediaType = i7;
    }

    public void setResolution(Resolution resolution) {
        this.mResolution = resolution;
    }

    public void setResolutionBaseMap(HashMap<String, Resolution> map) {
        String valueStr;
        if (map == null || map.size() <= 0) {
            return;
        }
        int i7 = this.mMediaType;
        if (i7 == VideoRef.TYPE_AUDIO) {
            valueStr = getValueStr(18);
            if (TextUtils.isEmpty(valueStr)) {
                valueStr = Resolution.Standard.toString(this.mMediaType);
            }
        } else if (i7 == VideoRef.TYPE_VIDEO) {
            valueStr = getValueStr(7);
            if (TextUtils.isEmpty(valueStr)) {
                valueStr = Resolution.Standard.toString(this.mMediaType);
            }
        } else {
            valueStr = null;
        }
        Resolution resolution = map.get(valueStr);
        this.mResolution = resolution;
        if (resolution == null) {
            this.mResolution = Resolution.Standard;
        }
    }

    public void setValue(int i7, String[] strArr) {
        if (i7 != 16) {
            return;
        }
        this.mURLs = strArr;
        this.mURLsVer2 = strArr;
    }

    public void setVersion(int i7) {
        this.mVersion = i7;
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    @Nullable
    public JSONObject toBashJsonObject() {
        int valueInt;
        try {
            JSONObject jSONObject = new JSONObject();
            String[] valueStrArr = getValueStrArr(16);
            if (valueStrArr != null && valueStrArr.length > 0) {
                String valueStr = getValueStr(34);
                String valueStr2 = getValueStr(6);
                if (!TextUtils.isEmpty(valueStr2) && valueStr2.equals(TTVideoEngineInterface.FORMAT_TYPE_MP4) && (valueInt = getValueInt(38)) > 0) {
                    valueStr = "0-" + (valueInt - 1);
                }
                jSONObject.put(KEY_VER1_MAIN_URL, valueStrArr[0]);
                jSONObject.put(KEY_VER1_BACKUP_URL_1, valueStrArr.length > 1 ? valueStrArr[1] : "");
                jSONObject.put("bitrate", getValueInt(3));
                jSONObject.put(KEY_VER1_VWIDTH, getValueInt(1));
                jSONObject.put(KEY_VER1_VHEIGHT, getValueInt(2));
                jSONObject.put(KEY_VER1_INIT_RANGE, valueStr);
                jSONObject.put(KEY_VER1_INDEX_RANGE, getValueStr(35));
                jSONObject.put(KEY_VER1_FIRST_MOOF_RANGE, getValueStr(47));
                jSONObject.put(KEY_VER1_SEGMENT_SIZE_INFO, getValueStr(53));
                jSONObject.put(KEY_VER1_CHECK_INFO, getValueStr(31));
                jSONObject.put(KEY_VER1_KID, getValueStr(36));
                jSONObject.put("file_hash", TTHelper.encodeUrl(getValueStr(15)));
                jSONObject.put(KEY_VER1_LOUDNESS, getValueFloat(39));
                jSONObject.put(KEY_VER1_PEAK, getValueFloat(40));
                jSONObject.put("info_id", getValueInt(42));
                return jSONObject;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoInfo
    public Map<String, Object> toMediaInfo() {
        HashMap map = new HashMap();
        map.put("file_id", getValueStr(28));
        map.put("media_type", getMediatype() == VideoRef.TYPE_VIDEO ? "video" : "audio");
        map.put(BarrageMaskInfo.KEY_MASK_FILE_SIZE, Long.valueOf(getValueLong(12)));
        if (1 != EngineGlobalConfig.getInstance().getEnableUseRealBitrate() || getValueInt(44) <= 0) {
            map.put("bitrate", Integer.valueOf(getValueInt(3)));
        } else {
            map.put("bitrate", Integer.valueOf(getValueInt(44)));
        }
        map.put(KEY_VER1_REAL_BITRATE, Integer.valueOf(getValueInt(44)));
        map.put(KEY_VER1_AVG_BITRATE, Integer.valueOf(getValueInt(52)));
        map.put("quality", getValueStr(18));
        map.put(KEY_VER1_DEFINITION, getValueStr(7));
        map.put("video_resolution", getValueStr(48));
        Resolution resolution = this.mResolution;
        map.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, Integer.valueOf(resolution != null ? resolution.getIndex() : 0));
        map.put("width", Integer.valueOf(getValueInt(1)));
        map.put("height", Integer.valueOf(getValueInt(2)));
        map.put("codec", getValueStr(8));
        map.put("urls", getValueStrArr(16));
        map.put("file_hash", getValueStr(15));
        map.put(MediaBitrateFitterInfo.KEY_FITTER_HEADER_SIZE, Integer.valueOf(getValueInt(38)));
        map.put("quality_desc", getValueStr(32));
        map.put(KEY_VER1_FIRST_MOOF_RANGE, getValueStr(47));
        map.put(KEY_VER1_SEGMENT_SIZE_INFO, getValueStr(53));
        JSONObject jSONObject = this.mPreloadGear;
        if (jSONObject != null) {
            map.put("preload_gear_data", jSONObject);
        }
        String valueStr = getValueStr(29);
        if (valueStr == null) {
            valueStr = "";
        }
        map.put("p2p_crc", TTHelper.encodeUrl(valueStr));
        return map;
    }

    public void parseFromPb(VideoModelPb.Video video) {
    }

    public void setValue(int i7, float f5) {
        if (i7 == 39) {
            this.mLoudness = f5;
        } else {
            if (i7 != 40) {
                return;
            }
            this.mPeak = f5;
        }
    }

    public void setValue(int i7, boolean z3) {
        if (i7 != 4) {
            return;
        }
        this.mEncrypt = z3;
    }

    public void setValue(int i7, long j) {
        if (i7 != 12) {
            return;
        }
        this.mSize = j;
        this.mSizeVer2 = j;
    }

    public void setValue(int i7, String str) {
        if (i7 == 0) {
            this.mMainUrlVer2 = str;
            this.mMainUrl = str;
            return;
        }
        if (i7 == 15) {
            this.mFileHashVer2 = str;
            this.mFileHash = str;
            return;
        }
        if (i7 == 5) {
            this.mSpadeaVer2 = str;
            this.mSpadea = str;
            return;
        }
        if (i7 == 6) {
            this.mVTypeVer2 = str;
            this.mVType = str;
            return;
        }
        if (i7 == 7) {
            this.mDefinitionVer2 = str;
            this.mDefinition = str;
            return;
        }
        if (i7 == 8) {
            this.mCodecTypeVer2 = str;
            this.mCodecType = str;
            return;
        }
        if (i7 == 49) {
            this.mMainUrlExpire = str;
            return;
        }
        if (i7 != 50) {
            switch (i7) {
                case 17:
                    this.mBackupUrl1Ver2 = str;
                    this.mBackupUrl1 = str;
                    break;
                case 18:
                    this.mQualityVer2 = str;
                    this.mQuality = str;
                    break;
                case 19:
                    this.mLogoTypeVer2 = str;
                    this.mLogoType = str;
                    break;
                default:
                    switch (i7) {
                        case 23:
                            this.mBackupUrl2 = str;
                            break;
                        case 24:
                            this.mBackupUrl3 = str;
                            break;
                        case 25:
                            this.mStorePath = str;
                            break;
                        case 26:
                            this.mResolutionStr = str;
                            break;
                    }
                    break;
            }
            return;
        }
        this.mBackupUrlExpire = str;
    }

    public void setValue(int i7, int i9) {
        if (i7 == 1) {
            this.mVWidth = i9;
            this.mVWidthVer2 = i9;
            return;
        }
        if (i7 == 2) {
            this.mVHeight = i9;
            this.mVHeightVer2 = i9;
            return;
        }
        if (i7 == 3) {
            this.mBitrate = i9;
            this.mBitrateVer2 = i9;
            return;
        }
        if (i7 == 13) {
            this.preloadInterval = i9;
            this.preLoadIntervalVer2 = i9;
            return;
        }
        if (i7 != 27) {
            switch (i7) {
                case 9:
                    this.preloadSize = i9;
                    this.preLoadSizeVer2 = i9;
                    break;
                case 10:
                    this.playLoadMinStep = i9;
                    break;
                case 11:
                    this.playLoadMaxStep = i9;
                    break;
                default:
                    switch (i7) {
                        case 20:
                            this.mGbr = i9;
                            break;
                        case 21:
                            this.useVideoProxy = i9;
                            break;
                        case 22:
                            this.mSocketBuffer = i9;
                            break;
                    }
                    break;
            }
            return;
        }
        this.mVideoDuration = i9;
    }
}
