package com.ss.ttvideoengine.log;

import android.text.TextUtils;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.playermetrcis.PlayerMetrics;
import com.ss.ttvideoengine.portrait.LabelUsage;
import com.ss.ttvideoengine.portrait.PortraitEngine;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventOnePlay {
    public static final int EXIT_CODE_AFTER_AVOUTSYNC = -2006;
    public static final int EXIT_CODE_AFTER_CROSS_TALKING = -2009;
    public static final int EXIT_CODE_AFTER_DECODE = -2004;
    public static final int EXIT_CODE_AFTER_LOADING_NET = -2003;
    public static final int EXIT_CODE_AFTER_LOADING_SEEK = -2002;
    public static final int EXIT_CODE_AFTER_NO_AUDIO_RENDER = -2008;
    public static final int EXIT_CODE_AFTER_NO_VIDEO_RENDER = -2007;
    public static final int EXIT_CODE_AFTER_PLAYING = -2001;
    public static final int EXIT_CODE_AFTER_SWITCH = -2005;
    public static final int EXIT_CODE_BEFORE_AD = -1001;
    public static final int EXIT_CODE_BEFORE_AUDIO_DECODER_OPENING = -1015;
    public static final int EXIT_CODE_BEFORE_AUDIO_DECODE_FIRST_FRAME = -1021;
    public static final int EXIT_CODE_BEFORE_AUDIO_DEVICE_OPENING = -1017;
    public static final int EXIT_CODE_BEFORE_AUDIO_FIRST_PACKET = -1019;
    public static final int EXIT_CODE_BEFORE_AUDIO_RENDER_FIRST_FRAME = -1023;
    public static final int EXIT_CODE_BEFORE_AVFORMAT_FIND_STREAM = -1011;
    public static final int EXIT_CODE_BEFORE_AVFORMAT_OPENING = -1010;
    public static final int EXIT_CODE_BEFORE_DEC_CREATING = -1012;
    public static final int EXIT_CODE_BEFORE_DEMUXER_CREATING = -1007;
    public static final int EXIT_CODE_BEFORE_DNS_NOT_PARSED = -1004;
    public static final int EXIT_CODE_BEFORE_DNS_PARSED = -1005;
    public static final int EXIT_CODE_BEFORE_FIRST_FRAME_MSG_NOT_REPORT = -1024;
    public static final int EXIT_CODE_BEFORE_FORMATER_CREATING = -1006;
    public static final int EXIT_CODE_BEFORE_LOADING_FETCHED = -1003;
    public static final int EXIT_CODE_BEFORE_LOADING_NOT_FETCH = -1002;
    public static final int EXIT_CODE_BEFORE_OUTLET_CREATING = -1013;
    public static final int EXIT_CODE_BEFORE_SURFACE_NOT_SET = -1025;
    public static final int EXIT_CODE_BEFORE_TCP_CONNECTING = -1008;
    public static final int EXIT_CODE_BEFORE_TCP_FIRST_PACKET = -1009;
    public static final int EXIT_CODE_BEFORE_VIDEO_DECODER_OPENING = -1014;
    public static final int EXIT_CODE_BEFORE_VIDEO_DECODE_FIRST_FRAME = -1020;
    public static final int EXIT_CODE_BEFORE_VIDEO_DEVICE_OPENING = -1016;
    public static final int EXIT_CODE_BEFORE_VIDEO_FIRST_PACKET = -1018;
    public static final int EXIT_CODE_BEFORE_VIDEO_RENDER_FIRST_FRAME = -1022;
    public static final int KMAXFEEDCOUNT = 30;
    public static final int KMAXVIDEOFEEDDATA = 150000;
    private static final String TAG = "VideoEventOnePlay";
    public static final int encrypt_version = 1;
    private static final String logType = "video_playq";
    public static final String monitorName = "videoplayer_oneplay";
    public int ae_type;
    public String apiString;
    public int apiver;
    public int apiverFinal;
    public int asyncCodecId;
    public int asyncInit;
    public long audioBitrate;
    public int audioBufferLength;
    public long audioDeviceOpenedTime;
    public long audioDeviceStartTime;
    public String auth;
    public long bitrate;
    public long bufferAccuT;
    public int checkHijack;
    public String chipBoardName;
    public String chipHardwareName;
    public String chipHardwareNameNew;
    public long clockDiff;
    public int codecPool;
    public int color_trc;
    public float containerFps;
    public int core_volume;
    public int curAudioDecodeError;
    public int curVideoDecodeError;
    public int curVideoDecoderFps;
    public float curVideoOutputFps;
    public int curVideoRenderError;
    public int customP2PCDNType;
    public long d_apls;
    public long d_vpls;
    public long decoderBufferAccuT;
    public int disableAccurateStart;
    public int dnsModule;
    public long dns_end_t;
    public String dns_server_ip;
    public long dns_start_t;
    public int dropCount;
    public int enableBash;
    public int enableMDL;
    public int enableMDLOnFirstPlay;
    public int enableMask;
    public int enableMaskThread;
    public int enableSharp;
    public int enableSub;
    public int enableSubThread;
    public String encryptKey;
    public int engineState;
    public int feedInBeforeDecoded;
    public int fetchedAndLeaveByUser;
    public int finish;
    public double firstFrameSpeed;
    public int firstHijackCode;
    public long firstRangeSize;
    public int hijackRetry;
    public int hwCodecException;
    public String hwCodecName;
    public String internalIP;
    public int isColdStart;
    public int isDisableShortSeek;
    public int isPreferNearestSample;
    public int isReplay;
    public long lastBufferEndT;
    public long lastBufferStartT;
    public int lastHijackCode;
    public long lastResolutionEndT;
    public long lastResolutionStartT;
    public long lastSeekEndT;
    public int lastSeekPosition;
    public long lastSeekStartT;
    public int leave_block_t;
    public int leave_method;
    public int leave_reason;
    public String loaderType;
    public String log_id;
    public int loopcount;
    public ArrayList<String> mAVBadInterlacedList;
    public int mAVOutsyncCount;
    public ArrayList<String> mAVOutsyncList;
    public int mAudioCodecProfile;
    public String mAudioFileHash;
    public boolean mAudioStreamDisabled;
    public long mAudioStreamDuration;
    public float mAvgCurrent;
    public LinkedHashMap<String, Integer> mBitrateList;
    public ArrayList<String> mBrightList;
    public int mBufferTimeout;
    public int mCastinfoIsCastLive;
    public String mCastinfoProtocal;
    public int mCastinfoSceneId;
    public int mCastinfoSourceAppId;
    public ArrayList<Integer> mCatowerRttList;
    public ArrayList<Integer> mCatowerRttMsList;
    public ArrayList<Integer> mChargingList;
    public String mCompanyID;
    public int mCorePoolSizeUpperLimit;
    public int mCorepoolSizeBeforeGetEngine;
    public int mCountOfEngineInUse;
    public double mCpuRateBegin;
    public double mCpuRateEnd;
    public double mCpuSpeedBegin;
    public double mCpuSpeedEnd;
    public int mCrosstalkCount;
    public ArrayList mCrosstalkInfoList;
    public ArrayList<Float> mCurrentList;
    public long mCustomClickT;
    public long mCustomGetVideoModelT;
    public long mCustomInitEngineT;
    public long mCustomPlayEngineT;
    public String mCustomPlaySessionId;
    public long mCustomPlayT;
    public int mDimension;
    public int mEnableNNSR;
    public int mEngineHash;
    public ArrayList<String> mErrorList;
    public int mExpirePlayCode;
    public Map mFeatures;
    public ArrayList mForebackSwitchList;
    public int mFramesSetDropNum;
    public String mFromEnginePool;
    public Map mGearStrategyInfo;
    public int mHardwareConfType;
    public int mHasNoSurfaceWhenAudioRenderStart;
    public ArrayList<String> mHeadsetStateList;
    public int mHostAbiBits;
    public int mInBackgroundWhenPlay;
    public int mInBackgroundWhenStop;
    public boolean mIsEngineReuse;
    public int mIsViewHidden;
    public LabelUsage mLabelUsage;
    public String mLastSessionID;
    public ArrayList<String> mLoopList;
    public String mMDLGroupId;
    public ArrayList<String> mMDLRetryList;
    public Map<String, Object> mMapAppLog;
    public long mMaskDownloadSize;
    public String mMaskURL;
    public int mMaxFramesInMediaCodec;
    public String mMdlInitializeError;
    public int mMdlInitializeState;
    public int mMdlInvalidCode;
    public ArrayList<Float> mMdlMultiSpeedList;
    public int mNetQualityIndex;
    public int mNetQualityInterval;
    public int mNetworkConnectCount;
    public double mNetworkQualityBitrate;
    public int mNetworkScore;
    public LinkedHashMap<String, String> mNetworkTypeList;
    public ArrayList<String> mNoAudioRenderList;
    public ArrayList<String> mNoVideoRenderList;
    public int mOttPluginVersion;
    public ArrayList<String> mPauseList;

    @Deprecated
    public int mPixelDensity;
    public ArrayList<String> mPlayList;
    public ArrayList<String> mPlaySpeedList;
    public ArrayList<Integer> mPowerList;
    public int mPowerSaveModeBegin;
    public int mPowerSaveModeEnd;
    public int mPreRangeOff;
    public String mPreloadGear;
    public int mProjectionModel;
    public LinkedHashMap<String, String> mQualityList;
    public int mRadioMode;
    public ArrayList<String> mRadiomodeList;
    public int mReadCacheMode;
    public ArrayList<String> mRebufList;
    public String mRenderStageError;
    public ArrayList<String> mResolutionList;
    public Map mSRPreloadInfo;
    public Map mSRStrategyInfo;
    public int mScreenHeight;
    public int mScreenWidth;
    public ArrayList<String> mSeekList;
    public int mSensitiveMode;
    public String mSessionID;
    public ArrayList<String> mSetSurfaceTimeList;
    public LinkedHashMap<String, String> mSignalStrengthList;
    public JSONObject mSourceRefreshLog;
    public int mSrAlgorithm;
    public int mSrEnableBmf;
    public float mSrHeightFactor;
    public float mSrProccessSuccessRate;
    public float mSrProcessorCostTime;
    public float mSrWidthFactor;
    public float mStSpeed;
    public String mSubError;
    public String mSubReqURL;
    public long mSubtitleDownloadSize;
    public Float mTrEffectChainAverageTime;
    public String mTrEffectErrorCode;
    public ArrayList<String> mTrEffectList;
    public Float mTrFPS;
    public String mTrPerEffectAverageTime;
    public String mTrVersion;
    public boolean mVModelHasFallbackApi;
    public int mVideoAbnormalCode;
    public int mVideoAbnormalInterval;
    public int mVideoAbnormalStrategy;
    public int mVideoCodecProfile;
    public String mVideoFileHash;
    public ArrayList<String> mVideoFilterList;
    public int mVideoHWErrReason;
    public int mVideoRenderStallCount;
    public String mVideoRenderStallList;
    public boolean mVideoStreamDisabled;
    public long mVideoStreamDuration;
    public int mVideoStyle;
    public int mViewSize;
    public ArrayList<String> mViewSizeList;
    public ArrayList<String> mVrDistanceList;
    public float mVrFrameRate;
    public long mVrHeadMovementDelay;
    public int mVrScreenRefreshRate;
    public int maskErrc;
    public Map maskEvents;
    public long mask_open_t;
    public long mask_opened_t;
    public long mdatPos;
    public int mediaCodecRender;
    public long minAudioFrameSize;
    public long minVideoFrameSize;
    public int miss_reason;
    public int miss_reason_da;
    public int miss_reason_dv;
    public long modelVersion;
    public long moovPos;
    public int mute;
    public String netClient;
    public long netSpeedLevel;
    public int netWorkTryCount;
    public int netblockBufferthreshold;
    public int networkTimeout;
    public int p2pStragetyMinPlayNum;
    public int p2pStragetyMinSpeed;
    public int p2pStragetyPlayNum;
    public int p2pStragetyProbeSpeed;
    public String p2pUrl;
    public double playEndSpeed;
    public long playPreparedT;
    public long playStartedT;
    public long playbackBufferEndT;
    public long playbackBufferStartT;
    public Map playbackparams;
    public long playerFirstFrameT;
    public String playerSurfaceCode;
    public long player_created_t;
    public String render_type;
    public int seekCount;
    public int seek_accu_t;
    public long server_local_diff;
    public int startTime;
    public Map subEvents;
    public int subIdsCount;
    public int subLanSwichCount;
    public long sub_load_finish_t;
    public long sub_req_finish_t;
    public String surfaceCode;
    public long surfaceSetTime;
    public int switchResolutionCount;
    public int textureRender;
    public int textureRenderErrorCode;
    public String textureRenderErrorMsg;
    public String traceID;
    public int useVideoModelCache;
    public long videoAudioGap;
    public int videoBufferLength;
    public long videoDeviceOpenedTime;
    public long videoDeviceStartTime;
    public int volume;
    public long vpls;
    public int watchduration;
    public float xdpi;
    public float ydpi;
    public long prepare_before_play_t = -2147483648L;
    public long setds_t = -2147483648L;
    public long ps_t = -2147483648L;
    public long pt_new = -2147483648L;
    public long a_dns_start_t = -2147483648L;
    public long formater_create_t = -2147483648L;
    public long avformat_open_t = -2147483648L;
    public long demuxer_create_t = -2147483648L;
    public long demuxer_begin_t = -2147483648L;
    public long dec_create_t = -2147483648L;
    public long outlet_create_t = -2147483648L;
    public long v_render_f_t = -2147483648L;
    public long a_render_f_t = -2147483648L;
    public long a_dec_start_t = -2147483648L;
    public long v_dec_start_t = -2147483648L;
    public long a_dec_opened_t = -2147483648L;
    public long v_dec_opened_t = -2147483648L;
    public long v_http_open_t = -2147483648L;
    public long a_http_open_t = -2147483648L;
    public long v_tran_open_t = -2147483648L;
    public long a_tran_open_t = -2147483648L;
    public long v_sock_create_t = -2147483648L;
    public long a_sock_create_t = -2147483648L;
    public long pt = -2147483648L;
    public long at = -2147483648L;
    public long prepare_start_time = -2147483648L;
    public long prepare_end_time = -2147483648L;
    public long player_prepared_time = -2147483648L;
    public long vt = -2147483648L;
    public long v_first_sync_t = -2147483648L;
    public long et = -2147483648L;
    public long lt = -2147483648L;
    public long bft = -2147483648L;
    public int bc = Integer.MIN_VALUE;
    public int br = Integer.MIN_VALUE;
    public ArrayList vu = new ArrayList();
    public long vps = -2147483648L;
    public long vds = -2147483648L;
    public long accu_vds = -2147483648L;
    public int width = Integer.MIN_VALUE;
    public int height = Integer.MIN_VALUE;
    public int video_preload_size = Integer.MIN_VALUE;
    public String df = "";
    public String lf = "";
    public int errt = Integer.MIN_VALUE;
    public int errc = Integer.MIN_VALUE;
    public int first_errt = Integer.MIN_VALUE;
    public int first_errc = Integer.MIN_VALUE;
    public int first_errc_internal = Integer.MIN_VALUE;
    public int vsc = Integer.MIN_VALUE;
    public String vscMessage = "";
    public String mCustomStr = "";
    public String mInitialURL = "";
    public String mAudioInitUrl = "";
    public String mInitialHost = "";
    public String mInitialIP = "";
    public String mInitialResolution = "";
    public String mInitialQuality = "";
    public int mInitialQualityType = Integer.MIN_VALUE;
    public int hijack = Integer.MIN_VALUE;
    public int pluginException = Integer.MIN_VALUE;
    public String ownPlayerCreateException = "";
    public int isStartPlayAutomatically = Integer.MIN_VALUE;
    public int bufferSeconds = Integer.MIN_VALUE;
    public Map ex = null;
    public long dnsT = -2147483648L;
    public long tranConnectT = -2147483648L;
    public long httpResponseT = -2147483648L;
    public long tranFirstPacketT = -2147483648L;
    public long audioDnsT = -2147483648L;
    public long audioTranConnectT = -2147483648L;
    public long audioTranFirstPacketT = -2147483648L;
    public long receiveFirstVideoFrameT = -2147483648L;
    public long receiveFirstAudioFrameT = -2147483648L;
    public long decodeFirstVideoFrameT = -2147483648L;
    public long decodeFirstAudioFrameT = -2147483648L;
    public long firstBufferStartT = -2147483648L;
    public long firstBufferEndT = -2147483648L;
    public long curPlayBackTime = -2147483648L;

    public VideoEventOnePlay() {
        Float fValueOf = Float.valueOf(Float.MIN_VALUE);
        this.curVideoOutputFps = Float.MIN_VALUE;
        this.containerFps = Float.MIN_VALUE;
        this.clockDiff = -2147483648L;
        this.dropCount = Integer.MIN_VALUE;
        this.videoDeviceStartTime = -2147483648L;
        this.videoDeviceOpenedTime = -2147483648L;
        this.audioDeviceStartTime = -2147483648L;
        this.audioDeviceOpenedTime = -2147483648L;
        this.surfaceSetTime = -2147483648L;
        this.surfaceCode = "";
        this.playerSurfaceCode = "";
        this.mFramesSetDropNum = Integer.MIN_VALUE;
        this.engineState = Integer.MIN_VALUE;
        this.finish = Integer.MIN_VALUE;
        this.internalIP = "";
        this.loaderType = "";
        this.apiver = Integer.MIN_VALUE;
        this.apiverFinal = Integer.MIN_VALUE;
        this.auth = "";
        this.playbackparams = null;
        this.loopcount = Integer.MIN_VALUE;
        this.switchResolutionCount = Integer.MIN_VALUE;
        this.watchduration = Integer.MIN_VALUE;
        this.useVideoModelCache = Integer.MIN_VALUE;
        this.startTime = Integer.MIN_VALUE;
        this.disableAccurateStart = Integer.MIN_VALUE;
        this.customP2PCDNType = Integer.MIN_VALUE;
        this.asyncInit = Integer.MIN_VALUE;
        this.p2pUrl = "";
        this.bufferAccuT = -2147483648L;
        this.decoderBufferAccuT = -2147483648L;
        this.videoBufferLength = Integer.MIN_VALUE;
        this.audioBufferLength = Integer.MIN_VALUE;
        this.netblockBufferthreshold = Integer.MIN_VALUE;
        this.seekCount = Integer.MIN_VALUE;
        this.render_type = "";
        this.apiString = "";
        this.netClient = "";
        this.fetchedAndLeaveByUser = Integer.MIN_VALUE;
        this.volume = Integer.MIN_VALUE;
        this.core_volume = Integer.MIN_VALUE;
        this.mute = Integer.MIN_VALUE;
        this.enableBash = Integer.MIN_VALUE;
        this.enableMDL = Integer.MIN_VALUE;
        this.asyncCodecId = Integer.MIN_VALUE;
        this.enableSharp = Integer.MIN_VALUE;
        this.ae_type = Integer.MIN_VALUE;
        this.curVideoDecoderFps = Integer.MIN_VALUE;
        this.hwCodecName = "";
        this.hwCodecException = Integer.MIN_VALUE;
        this.netWorkTryCount = Integer.MIN_VALUE;
        this.chipBoardName = "";
        this.chipHardwareName = "";
        this.chipHardwareNameNew = "";
        this.mBufferTimeout = Integer.MIN_VALUE;
        this.networkTimeout = Integer.MIN_VALUE;
        this.isPreferNearestSample = Integer.MIN_VALUE;
        this.isDisableShortSeek = Integer.MIN_VALUE;
        this.dns_start_t = -2147483648L;
        this.dns_end_t = -2147483648L;
        this.player_created_t = -2147483648L;
        this.leave_reason = -1002;
        this.leave_block_t = Integer.MIN_VALUE;
        this.leave_method = Integer.MIN_VALUE;
        this.seek_accu_t = Integer.MIN_VALUE;
        this.lastSeekStartT = -2147483648L;
        this.lastSeekEndT = -2147483648L;
        this.lastBufferStartT = -2147483648L;
        this.lastBufferEndT = -2147483648L;
        this.lastResolutionStartT = -2147483648L;
        this.lastResolutionEndT = -2147483648L;
        this.lastSeekPosition = Integer.MIN_VALUE;
        this.server_local_diff = -2147483648L;
        this.traceID = null;
        this.checkHijack = Integer.MIN_VALUE;
        this.hijackRetry = Integer.MIN_VALUE;
        this.firstHijackCode = Integer.MIN_VALUE;
        this.lastHijackCode = Integer.MIN_VALUE;
        this.playPreparedT = -2147483648L;
        this.playStartedT = -2147483648L;
        this.curVideoDecodeError = Integer.MIN_VALUE;
        this.curAudioDecodeError = Integer.MIN_VALUE;
        this.curVideoRenderError = Integer.MIN_VALUE;
        this.dnsModule = Integer.MIN_VALUE;
        this.vpls = -2147483648L;
        this.d_vpls = -2147483648L;
        this.d_apls = -2147483648L;
        this.miss_reason = 0;
        this.miss_reason_da = 0;
        this.miss_reason_dv = 0;
        this.firstFrameSpeed = 1.401298464324817E-45d;
        this.playEndSpeed = 1.401298464324817E-45d;
        this.mNetworkConnectCount = Integer.MIN_VALUE;
        this.mediaCodecRender = Integer.MIN_VALUE;
        this.textureRender = Integer.MIN_VALUE;
        this.textureRenderErrorMsg = "";
        this.textureRenderErrorCode = Integer.MIN_VALUE;
        this.codecPool = Integer.MIN_VALUE;
        this.playbackBufferStartT = -2147483648L;
        this.playbackBufferEndT = -2147483648L;
        this.bitrate = -2147483648L;
        this.audioBitrate = -2147483648L;
        this.isColdStart = Integer.MIN_VALUE;
        this.videoAudioGap = -2147483648L;
        this.moovPos = -2147483648L;
        this.mdatPos = -2147483648L;
        this.firstRangeSize = -2147483648L;
        this.minAudioFrameSize = -2147483648L;
        this.minVideoFrameSize = -2147483648L;
        this.netSpeedLevel = -2147483648L;
        this.modelVersion = -2147483648L;
        this.feedInBeforeDecoded = Integer.MIN_VALUE;
        this.mVideoHWErrReason = Integer.MIN_VALUE;
        this.mMaxFramesInMediaCodec = Integer.MIN_VALUE;
        this.mVideoRenderStallCount = Integer.MIN_VALUE;
        this.playerFirstFrameT = -2147483648L;
        this.p2pStragetyMinPlayNum = Integer.MIN_VALUE;
        this.p2pStragetyPlayNum = Integer.MIN_VALUE;
        this.p2pStragetyMinSpeed = Integer.MIN_VALUE;
        this.p2pStragetyProbeSpeed = Integer.MIN_VALUE;
        this.mRadioMode = Integer.MIN_VALUE;
        this.mVideoStreamDisabled = false;
        this.mAudioStreamDisabled = false;
        this.isReplay = Integer.MIN_VALUE;
        this.mEnableNNSR = Integer.MIN_VALUE;
        this.mPreRangeOff = Integer.MIN_VALUE;
        this.mReadCacheMode = Integer.MIN_VALUE;
        this.mSessionID = "";
        this.log_id = "";
        this.mLastSessionID = "";
        this.mPreloadGear = "";
        this.mVideoFileHash = "";
        this.mAudioFileHash = "";
        this.mVideoRenderStallList = "";
        this.mVideoCodecProfile = Integer.MIN_VALUE;
        this.mAudioCodecProfile = Integer.MIN_VALUE;
        this.mVideoStreamDuration = -2147483648L;
        this.mAudioStreamDuration = -2147483648L;
        this.mStSpeed = Float.MIN_VALUE;
        this.mNetQualityInterval = Integer.MIN_VALUE;
        this.mNetQualityIndex = 0;
        this.mNetworkScore = Integer.MIN_VALUE;
        this.mNetworkQualityBitrate = 1.401298464324817E-45d;
        this.mFeatures = null;
        this.mCustomClickT = -2147483648L;
        this.mCustomGetVideoModelT = -2147483648L;
        this.mCustomPlayT = -2147483648L;
        this.mCustomInitEngineT = -2147483648L;
        this.mCustomPlayEngineT = -2147483648L;
        this.mGearStrategyInfo = null;
        this.mSRStrategyInfo = null;
        this.mSRPreloadInfo = null;
        this.mPlayList = null;
        this.mPauseList = null;
        this.mResolutionList = null;
        this.mPlaySpeedList = null;
        this.mRadiomodeList = null;
        this.mLoopList = null;
        this.mErrorList = null;
        this.mRebufList = null;
        this.mSeekList = null;
        this.mAVOutsyncList = null;
        this.mHeadsetStateList = null;
        this.mNoVideoRenderList = null;
        this.mNoAudioRenderList = null;
        this.mPowerList = null;
        this.mChargingList = null;
        this.mAVBadInterlacedList = null;
        this.mForebackSwitchList = null;
        this.mAVOutsyncCount = Integer.MIN_VALUE;
        this.sub_req_finish_t = -2147483648L;
        this.sub_load_finish_t = -2147483648L;
        this.mask_open_t = -2147483648L;
        this.mask_opened_t = -2147483648L;
        this.maskErrc = Integer.MIN_VALUE;
        this.enableSub = Integer.MIN_VALUE;
        this.enableSubThread = Integer.MIN_VALUE;
        this.enableMask = Integer.MIN_VALUE;
        this.enableMaskThread = Integer.MIN_VALUE;
        this.subLanSwichCount = Integer.MIN_VALUE;
        this.subIdsCount = Integer.MIN_VALUE;
        this.mMaskURL = "";
        this.mSubReqURL = "";
        this.mSubError = "";
        this.color_trc = Integer.MIN_VALUE;
        this.mHardwareConfType = Integer.MIN_VALUE;
        this.mScreenWidth = Integer.MIN_VALUE;
        this.mScreenHeight = Integer.MIN_VALUE;
        this.mPixelDensity = Integer.MIN_VALUE;
        this.xdpi = Float.MIN_VALUE;
        this.ydpi = Float.MIN_VALUE;
        this.mSrWidthFactor = Float.MIN_VALUE;
        this.mSrHeightFactor = Float.MIN_VALUE;
        this.mSrProccessSuccessRate = Float.MIN_VALUE;
        this.mSrProcessorCostTime = Float.MIN_VALUE;
        this.mSrAlgorithm = Integer.MIN_VALUE;
        this.mSrEnableBmf = Integer.MIN_VALUE;
        this.mVideoFilterList = null;
        this.mBrightList = null;
        this.mViewSizeList = null;
        this.mMDLRetryList = null;
        this.mIsEngineReuse = false;
        this.mIsViewHidden = Integer.MIN_VALUE;
        this.mHasNoSurfaceWhenAudioRenderStart = Integer.MIN_VALUE;
        this.mCpuRateBegin = 1.401298464324817E-45d;
        this.mCpuRateEnd = 1.401298464324817E-45d;
        this.mCpuSpeedBegin = 1.401298464324817E-45d;
        this.mCpuSpeedEnd = 1.401298464324817E-45d;
        this.mPowerSaveModeBegin = Integer.MIN_VALUE;
        this.mPowerSaveModeEnd = Integer.MIN_VALUE;
        this.mAvgCurrent = Float.MIN_VALUE;
        this.mSensitiveMode = Integer.MIN_VALUE;
        this.mExpirePlayCode = Integer.MIN_VALUE;
        this.mMaskDownloadSize = -2147483648L;
        this.mSubtitleDownloadSize = -2147483648L;
        this.mVideoStyle = Integer.MIN_VALUE;
        this.mDimension = Integer.MIN_VALUE;
        this.mProjectionModel = Integer.MIN_VALUE;
        this.mVrDistanceList = null;
        this.mVrFrameRate = Float.MIN_VALUE;
        this.mVrScreenRefreshRate = Integer.MIN_VALUE;
        this.mVrHeadMovementDelay = -2147483648L;
        this.mCastinfoIsCastLive = Integer.MIN_VALUE;
        this.mCastinfoSourceAppId = Integer.MIN_VALUE;
        this.mCastinfoSceneId = Integer.MIN_VALUE;
        this.mCastinfoProtocal = null;
        this.mViewSize = Integer.MIN_VALUE;
        this.mEngineHash = Integer.MIN_VALUE;
        this.mFromEnginePool = "";
        this.mCorePoolSizeUpperLimit = Integer.MIN_VALUE;
        this.mCorepoolSizeBeforeGetEngine = Integer.MIN_VALUE;
        this.mCountOfEngineInUse = Integer.MIN_VALUE;
        this.mSetSurfaceTimeList = null;
        this.mHostAbiBits = Integer.MIN_VALUE;
        this.mTrVersion = "";
        this.mTrFPS = fValueOf;
        this.mTrEffectList = null;
        this.mTrPerEffectAverageTime = "";
        this.mTrEffectChainAverageTime = fValueOf;
        this.mTrEffectErrorCode = "";
        this.mMapAppLog = new HashMap();
        this.mOttPluginVersion = Integer.MIN_VALUE;
        this.mCompanyID = "";
        this.mCrosstalkCount = -1;
        this.mCustomPlaySessionId = null;
        this.mMDLGroupId = null;
        this.mInBackgroundWhenPlay = Integer.MIN_VALUE;
        this.mInBackgroundWhenStop = Integer.MIN_VALUE;
        this.mVModelHasFallbackApi = false;
        this.enableMDLOnFirstPlay = Integer.MIN_VALUE;
        this.mMdlInvalidCode = Integer.MIN_VALUE;
        this.mMdlInitializeState = Integer.MIN_VALUE;
        this.mVideoAbnormalCode = Integer.MIN_VALUE;
        this.mVideoAbnormalStrategy = Integer.MIN_VALUE;
        this.mVideoAbnormalInterval = Integer.MIN_VALUE;
        this.mMdlInitializeError = null;
        this.mBitrateList = new LinkedHashMap<>();
        this.mQualityList = new LinkedHashMap<>();
        this.mCatowerRttList = new ArrayList<>();
        this.mCatowerRttMsList = new ArrayList<>();
        this.mMdlMultiSpeedList = new ArrayList<>();
        this.mNetworkTypeList = new LinkedHashMap<>();
        this.mSignalStrengthList = new LinkedHashMap<>();
        this.mFeatures = new HashMap();
        this.mGearStrategyInfo = new HashMap();
        this.mCurrentList = new ArrayList<>();
        this.mSRStrategyInfo = new ConcurrentHashMap();
        this.mSRPreloadInfo = new HashMap();
        initParametersIfNeeded();
    }

    private String SerialMapToString(Map map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.isEmpty()) {
                return null;
            }
            return new JSONObject(map).toString();
        } catch (Exception e2) {
            TTVideoEngineLog.e(TAG, e2.toString() + ", :" + map);
            return null;
        }
    }

    private Map<String, Object> doEncryptThings(VideoEventBase videoEventBase) {
        HashMap map = new HashMap();
        LoggerUtils.putToMap((Map) map, "encrypt_version", 1);
        if (videoEventBase != null) {
            LoggerUtils.putToMap((Map) map, "reply_size", LoggerUtils.encryptIntergerV1(videoEventBase.mdlVideoInfo.mdl_reply_size));
            LoggerUtils.putToMap((Map) map, "vs", LoggerUtils.encryptIntergerV1(videoEventBase.vs));
            LoggerUtils.putToMap((Map) map, "mdl_speed", LoggerUtils.encryptIntergerV1(videoEventBase.mdlVideoInfo.mdl_speed));
            LoggerUtils.putToMap(map, "codec", LoggerUtils.encryptStringV1(videoEventBase.codec_type));
        }
        LoggerUtils.putToMap((Map) map, "vps", LoggerUtils.encryptIntergerV1(this.vps));
        LoggerUtils.putToMap((Map) map, "vds", LoggerUtils.encryptIntergerV1(this.vds));
        LoggerUtils.putToMap((Map) map, "accumulate_vds", LoggerUtils.encryptIntergerV1(this.accu_vds));
        LoggerUtils.putToMap((Map) map, "watch_dur", LoggerUtils.encryptIntergerV1(this.watchduration));
        LoggerUtils.putToMap((Map) map, "vpls", LoggerUtils.encryptIntergerV1(this.vpls));
        LoggerUtils.putToMap((Map) map, "bc", LoggerUtils.encryptIntergerV1(this.bc));
        LoggerUtils.putToMap((Map) map, "vt", LoggerUtils.encryptIntergerV1(this.vt));
        LoggerUtils.putToMap((Map) map, "height", LoggerUtils.encryptIntergerV1(this.height));
        LoggerUtils.putToMap((Map) map, "width", LoggerUtils.encryptIntergerV1(this.width));
        LoggerUtils.putToMap((Map) map, "mask_download_size", LoggerUtils.encryptIntergerV1(this.mMaskDownloadSize));
        LoggerUtils.putToMap((Map) map, "subtitle_download_size", LoggerUtils.encryptIntergerV1(this.mSubtitleDownloadSize));
        LoggerUtils.putToMap(map, "st_net_speed", LoggerUtils.encryptFloatV1(this.mStSpeed));
        LoggerUtils.putToMap(map, "initial_resolution", LoggerUtils.encryptStringV1(this.mInitialResolution));
        return map;
    }

    private void initParametersIfNeeded() {
        this.mRadioMode = 0;
        this.mExpirePlayCode = 0;
        this.enableMDLOnFirstPlay = 0;
    }

    private String limitStringLength(String str, int i7) {
        return str.length() > i7 ? str.substring(0, i7) : str;
    }

    private void parseLeaveReason(VideoEventBase videoEventBase) {
        if (videoEventBase.mSourceTypeStr.equals("vid") && this.at <= 0) {
            this.leave_reason = -1002;
        }
        if (this.dns_end_t <= 0 && this.audioDnsT <= 0 && !videoEventBase.mSourceTypeStr.equals("local_url")) {
            this.leave_reason = -1004;
            return;
        }
        if (this.prepare_start_time <= 0) {
            this.leave_reason = -1003;
            return;
        }
        if (this.formater_create_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_FORMATER_CREATING;
            return;
        }
        if (this.demuxer_begin_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_DEMUXER_CREATING;
            return;
        }
        if (this.tranConnectT <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_TCP_CONNECTING;
            return;
        }
        if (this.tranFirstPacketT <= 0) {
            this.leave_reason = -1009;
            return;
        }
        if (this.avformat_open_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AVFORMAT_OPENING;
            return;
        }
        if (this.demuxer_create_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AVFORMAT_FIND_STREAM;
            return;
        }
        if (this.dec_create_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_DEC_CREATING;
            return;
        }
        int i7 = this.mRadioMode;
        if (i7 == 0 && this.v_dec_opened_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_VIDEO_DECODER_OPENING;
            return;
        }
        if (this.a_dec_opened_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AUDIO_DECODER_OPENING;
            return;
        }
        if (this.outlet_create_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_OUTLET_CREATING;
            return;
        }
        if (i7 == 0 && this.videoDeviceOpenedTime <= 0) {
            if (this.surfaceSetTime <= 0) {
                this.leave_reason = EXIT_CODE_BEFORE_SURFACE_NOT_SET;
                return;
            } else {
                this.leave_reason = EXIT_CODE_BEFORE_VIDEO_DEVICE_OPENING;
                return;
            }
        }
        if (this.audioDeviceOpenedTime <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AUDIO_DEVICE_OPENING;
            return;
        }
        if (i7 == 0 && this.receiveFirstVideoFrameT <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_VIDEO_FIRST_PACKET;
            return;
        }
        if (this.receiveFirstAudioFrameT <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AUDIO_FIRST_PACKET;
            return;
        }
        if (i7 == 0 && this.decodeFirstVideoFrameT <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_VIDEO_DECODE_FIRST_FRAME;
            return;
        }
        if (this.decodeFirstAudioFrameT <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AUDIO_DECODE_FIRST_FRAME;
            return;
        }
        if (i7 == 0 && this.v_render_f_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_VIDEO_RENDER_FIRST_FRAME;
        } else if (this.a_render_f_t <= 0) {
            this.leave_reason = EXIT_CODE_BEFORE_AUDIO_RENDER_FIRST_FRAME;
        } else {
            this.leave_reason = EXIT_CODE_BEFORE_FIRST_FRAME_MSG_NOT_REPORT;
        }
    }

    private String parsePreloadGear(String str, long j, long j9) {
        if (str != null && !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            String[] strArrSplit = str.split(";|=");
            if (strArrSplit != null && strArrSplit.length != 0) {
                for (int i7 = 0; i7 < strArrSplit.length - 1; i7 += 2) {
                    try {
                        map.put(strArrSplit[i7], Integer.valueOf(Integer.parseInt(strArrSplit[i7 + 1])));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                if (j > 0) {
                    LoggerUtils.putToMap((Map) map, "vgt0", j);
                }
                if (j9 > 0) {
                    LoggerUtils.putToMap((Map) map, "agt0", j9);
                }
                return SerialMapToString(map);
            }
        }
        return null;
    }

    public JSONObject toJsonObject(VideoEventBase videoEventBase) {
        Map<String, Object> metricsLog;
        int i7;
        String str = null;
        if (videoEventBase == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (this.vt <= 0) {
            parseLeaveReason(videoEventBase);
        }
        LoggerUtils.putToMap(map, "player_sessionid", this.mSessionID);
        LoggerUtils.putToMap(map, "app_sessionid", VideoEventBase.appSessionId);
        LoggerUtils.putToMap(map, "log_type", logType);
        LoggerUtils.putToMap(map, TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, videoEventBase.sdk_version);
        LoggerUtils.putToMap((Map) map, "plugin_exception", this.pluginException);
        LoggerUtils.putToMap(map, "sv", videoEventBase.sv);
        LoggerUtils.putToMap(map, "pv", videoEventBase.pv);
        LoggerUtils.putToMap(map, t.f21505x, videoEventBase.f30764pc);
        LoggerUtils.putToMap(map, "ffv", videoEventBase.ffmpeg_version);
        LoggerUtils.putToMap(map, "vcnv", videoEventBase.libvcn_version);
        LoggerUtils.putToMap(map, "trv", videoEventBase.texturender_version);
        LoggerUtils.putToMap(map, "prldv", videoEventBase.preload_version);
        LoggerUtils.putToMap(map, "abrv", videoEventBase.abr_version);
        LoggerUtils.putToMap(map, "prdtv", videoEventBase.predict_version);
        if (!TextUtils.isEmpty(videoEventBase.mSourceTypeStr) && !videoEventBase.mSourceTypeStr.equals("dir_url")) {
            LoggerUtils.putToMap(map, t.f21486c, videoEventBase.mVid);
        }
        LoggerUtils.putToMap((Map) map, "play_type", videoEventBase.mPlayType);
        LoggerUtils.putToMap((Map) map, "pt", this.pt);
        LoggerUtils.putToMap((Map) map, t.f21502u, this.at);
        LoggerUtils.putToMap((Map) map, "prepare_start_time", this.prepare_start_time);
        LoggerUtils.putToMap((Map) map, "prepare_end_time", this.prepare_end_time);
        LoggerUtils.putToMap((Map) map, "play_preparedt", this.playPreparedT);
        LoggerUtils.putToMap((Map) map, "play_startedt", this.playStartedT);
        LoggerUtils.putToMap((Map) map, "vt", this.vt);
        LoggerUtils.putToMap((Map) map, "v_first_sync_t", this.v_first_sync_t);
        LoggerUtils.putToMap((Map) map, "et", this.et);
        LoggerUtils.putToMap((Map) map, "lt", this.lt);
        LoggerUtils.putToMap((Map) map, "bft", this.bft);
        LoggerUtils.putToMap((Map) map, "bc", this.bc);
        LoggerUtils.putToMap((Map) map, "br", this.br);
        LoggerUtils.putToMap(map, "vu", this.vu);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_VIDEO_DURATION, videoEventBase.vd);
        LoggerUtils.putToMap((Map) map, "vs", videoEventBase.vs);
        LoggerUtils.putToMap((Map) map, "vps", this.vps);
        LoggerUtils.putToMap((Map) map, "vds", this.vds);
        LoggerUtils.putToMap((Map) map, "accumulate_vds", this.accu_vds);
        LoggerUtils.putToMap((Map) map, "width", this.width);
        LoggerUtils.putToMap((Map) map, "height", this.height);
        LoggerUtils.putToMap((Map) map, "async_init", this.asyncInit);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_ASYNC_CODEC_ID, this.asyncCodecId);
        LoggerUtils.putToMap((Map) map, "video_preload_size", this.video_preload_size);
        LoggerUtils.putToMap(map, "df", this.df);
        LoggerUtils.putToMap(map, "lf", this.lf);
        LoggerUtils.putToMap(map, "codec", videoEventBase.codec_type);
        LoggerUtils.putToMap(map, "a_codec", videoEventBase.a_codec_type);
        LoggerUtils.putToMap(map, "render_type", this.render_type);
        LoggerUtils.putToMap((Map) map, "hijack", this.hijack);
        LoggerUtils.putToMap((Map) map, "hw", videoEventBase.mVideoHW);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_HW_USER, videoEventBase.mVideoHWUser);
        LoggerUtils.putToMap((Map) map, "hw_err_reason", this.mVideoHWErrReason);
        LoggerUtils.putToMap((Map) map, "audio_hw_user", videoEventBase.mAudioHwUser);
        LoggerUtils.putToMap((Map) map, "dns_t", this.dnsT);
        LoggerUtils.putToMap((Map) map, "tran_ct", this.tranConnectT);
        LoggerUtils.putToMap((Map) map, "tran_ft", this.tranFirstPacketT);
        LoggerUtils.putToMap((Map) map, "a_dns_t", this.audioDnsT);
        LoggerUtils.putToMap((Map) map, "a_tran_ct", this.audioTranConnectT);
        LoggerUtils.putToMap((Map) map, "a_tran_ft", this.audioTranFirstPacketT);
        LoggerUtils.putToMap((Map) map, "re_f_videoframet", this.receiveFirstVideoFrameT);
        LoggerUtils.putToMap((Map) map, "de_f_videoframet", this.decodeFirstVideoFrameT);
        LoggerUtils.putToMap((Map) map, "re_f_audioframet", this.receiveFirstAudioFrameT);
        LoggerUtils.putToMap((Map) map, "de_f_audioframet", this.decodeFirstAudioFrameT);
        LoggerUtils.putToMap((Map) map, "bu_acu_t", this.bufferAccuT);
        LoggerUtils.putToMap((Map) map, "de_bu_acu_t", this.decoderBufferAccuT);
        LoggerUtils.putToMap(map, "internal_ip", this.internalIP);
        LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_TAG, videoEventBase.mTag);
        LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SUBTAG, videoEventBase.mSubTag);
        LoggerUtils.putToMap(map, "ex", SerialMapToString(this.ex));
        LoggerUtils.putToMap(map, "mdlretry", this.mMDLRetryList);
        LoggerUtils.putToMap((Map) map, "first_buf_startt", this.firstBufferStartT);
        LoggerUtils.putToMap((Map) map, "first_buf_endt", this.firstBufferEndT);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_CUR_PLAY_POS, this.curPlayBackTime);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_ENGINE_STATE, this.engineState);
        LoggerUtils.putToMap(map, IVideoEventLogger.LOG_CALLBACK_VIDEO_OUT_FPS, this.curVideoOutputFps);
        LoggerUtils.putToMap(map, IVideoEventLogger.LOG_CALLBACK_CONTAINER_FPS, this.containerFps);
        LoggerUtils.putToMap((Map) map, "video_decoder_fps", this.curVideoDecoderFps);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_CLOCK_DIFF, this.clockDiff);
        LoggerUtils.putToMap((Map) map, "drop_count", this.dropCount);
        LoggerUtils.putToMap((Map) map, "video_device_opened_t", this.videoDeviceOpenedTime);
        LoggerUtils.putToMap((Map) map, "audio_device_opened_t", this.audioDeviceOpenedTime);
        LoggerUtils.putToMap((Map) map, VideoEventOneOutSync.END_TYPE_FINISH, this.finish);
        LoggerUtils.putToMap((Map) map, "is_start_play_automatically", this.isStartPlayAutomatically);
        LoggerUtils.putToMap(map, "player_create_exception", this.ownPlayerCreateException);
        LoggerUtils.putToMap(map, "custom_str", this.mCustomStr);
        LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_INITIAL_URL, this.mInitialURL);
        LoggerUtils.putToMap(map, "initial_host", this.mInitialHost);
        LoggerUtils.putToMap(map, "initial_ip", this.mInitialIP);
        LoggerUtils.putToMap(map, "initial_resolution", this.mInitialResolution);
        LoggerUtils.putToMap(map, "initial_quality", this.mInitialQuality);
        LoggerUtils.putToMap((Map) map, "initial_quality_type", this.mInitialQualityType);
        LoggerUtils.putToMap((Map) map, "apiver", this.apiver);
        LoggerUtils.putToMap(map, "auth", this.auth);
        LoggerUtils.putToMap((Map) map, "apiver_final", this.apiverFinal);
        LoggerUtils.putToMap(map, "playparam", SerialMapToString(this.playbackparams));
        LoggerUtils.putToMap(map, "vtype", videoEventBase.vtype);
        LoggerUtils.putToMap(map, "dynamic_type", videoEventBase.dynamic_type);
        LoggerUtils.putToMap((Map) map, "lc", this.loopcount);
        LoggerUtils.putToMap((Map) map, "switch_resolution_c", this.switchResolutionCount);
        LoggerUtils.putToMap((Map) map, "watch_dur", this.watchduration);
        LoggerUtils.putToMap((Map) map, SRStrategy.KEY_SR_STRATEGY_CONFIG, this.seekCount);
        LoggerUtils.putToMap((Map) map, "vid_cache", this.useVideoModelCache);
        LoggerUtils.putToMap((Map) map, "custom_p2p_cdn_type", this.customP2PCDNType);
        LoggerUtils.putToMap((Map) map, MetricsSQLiteCacheKt.METRICS_START_TIME, this.startTime);
        LoggerUtils.putToMap((Map) map, "disable_accurate_start", this.disableAccurateStart);
        LoggerUtils.putToMap((Map) map, "audio_codec_nameId", videoEventBase.audioCodecNameId);
        LoggerUtils.putToMap((Map) map, "video_codec_nameId", videoEventBase.videoCodecNameId);
        LoggerUtils.putToMap((Map) map, "format_type", videoEventBase.formatType);
        LoggerUtils.putToMap((Map) map, "surface_set_time", this.surfaceSetTime);
        LoggerUtils.putToMap(map, "surface_code", this.surfaceCode);
        LoggerUtils.putToMap(map, "surface_code_player", this.playerSurfaceCode);
        LoggerUtils.putToMap((Map) map, "frames_drop_set_num", this.mFramesSetDropNum);
        LoggerUtils.putToMap((Map) map, "video_device_start_t", this.videoDeviceStartTime);
        LoggerUtils.putToMap((Map) map, "audio_device_start_t", this.audioDeviceStartTime);
        LoggerUtils.putToMap((Map) map, CampaignEx.JSON_KEY_VIDEO_LENGTHL, this.videoBufferLength);
        LoggerUtils.putToMap((Map) map, "audio_length", this.audioBufferLength);
        LoggerUtils.putToMap((Map) map, "net_block_buffer_threshold", this.netblockBufferthreshold);
        LoggerUtils.putToMap(map, "api_str", this.apiString);
        LoggerUtils.putToMap(map, "net_client", this.netClient);
        LoggerUtils.putToMap((Map) map, "fetch_lv", this.fetchedAndLeaveByUser);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_VOLUME, this.volume);
        LoggerUtils.putToMap((Map) map, "core_volume", this.core_volume);
        LoggerUtils.putToMap((Map) map, "ae_type", this.ae_type);
        LoggerUtils.putToMap((Map) map, "mute", this.mute);
        LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SOURCE_TYPE, videoEventBase.mSourceTypeStr);
        LoggerUtils.putToMap((Map) map, "sharp", this.enableSharp);
        LoggerUtils.putToMap(map, "dns_server_ip", this.dns_server_ip);
        LoggerUtils.putToMap(map, "abr_info", SerialMapToString(videoEventBase.abrInfo));
        LoggerUtils.putToMap(map, "abr_general_info", SerialMapToString(videoEventBase.abrGeneralInfo));
        LoggerUtils.putToMap(map, "enc_key", this.encryptKey);
        LoggerUtils.putToMap(map, "hw_codec_name", this.hwCodecName);
        LoggerUtils.putToMap((Map) map, "hw_codec_exception", this.hwCodecException);
        LoggerUtils.putToMap((Map) map, "enable_bash", this.enableBash);
        LoggerUtils.putToMap((Map) map, "enable_mdl", this.enableMDL);
        LoggerUtils.putToMap((Map) map, "network_try_count", this.netWorkTryCount);
        LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_CHIPBOARD, this.chipBoardName);
        LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_CHIPHARDWARE, this.chipHardwareName);
        LoggerUtils.putToMap(map, "chiphardware_new", this.chipHardwareNameNew);
        LoggerUtils.putToMap((Map) map, "buffer_timeout", this.mBufferTimeout);
        LoggerUtils.putToMap((Map) map, "dns_start_t", this.dns_start_t);
        LoggerUtils.putToMap((Map) map, "dns_end_t", this.dns_end_t);
        LoggerUtils.putToMap(map, "dns_type", videoEventBase.mDNSType);
        LoggerUtils.putToMap((Map) map, "player_created_t", this.player_created_t);
        LoggerUtils.putToMap((Map) map, "errt", this.errt);
        LoggerUtils.putToMap((Map) map, "errc", this.errc);
        LoggerUtils.putToMap((Map) map, "fir_errt", this.first_errt);
        LoggerUtils.putToMap((Map) map, "fir_errc", this.first_errc);
        LoggerUtils.putToMap((Map) map, "fir_errc_in", this.first_errc_internal);
        LoggerUtils.putToMap((Map) map, "vsc", this.vsc);
        LoggerUtils.putToMap(map, "vsc_message", this.vscMessage);
        LoggerUtils.putToMap(map, "sub_events", SerialMapToString(this.subEvents));
        LoggerUtils.putToMap(map, "mask_events", SerialMapToString(this.maskEvents));
        LoggerUtils.putToMap((Map) map, "lv_reason", this.leave_reason);
        LoggerUtils.putToMap((Map) map, "lv_bt", this.leave_block_t);
        LoggerUtils.putToMap((Map) map, "lv_method", this.leave_method);
        LoggerUtils.putToMap((Map) map, "sat", this.seek_accu_t);
        LoggerUtils.putToMap((Map) map, "lsst", this.lastSeekStartT);
        LoggerUtils.putToMap((Map) map, "lset", this.lastSeekEndT);
        LoggerUtils.putToMap((Map) map, "lbst", this.lastBufferStartT);
        LoggerUtils.putToMap((Map) map, "lbet", this.lastBufferEndT);
        LoggerUtils.putToMap((Map) map, "lsp", this.lastSeekPosition);
        LoggerUtils.putToMap((Map) map, "sl_diff", this.server_local_diff);
        LoggerUtils.putToMap(map, "trace_id", this.traceID);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT, this.networkTimeout);
        LoggerUtils.putToMap((Map) map, "is_pref_near_sam", this.isPreferNearestSample);
        LoggerUtils.putToMap((Map) map, "is_disable_short_seek", this.isDisableShortSeek);
        LoggerUtils.putToMap((Map) map, "drm_type", videoEventBase.mDrmType);
        LoggerUtils.putToMap(map, "drm_token_url", videoEventBase.mDrmTokenUrl);
        LoggerUtils.putToMap((Map) map, "check_hijack", this.checkHijack);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.FEATURE_KEY_HIJACK_RETRY, this.hijackRetry);
        LoggerUtils.putToMap((Map) map, "first_hijack_code", this.firstHijackCode);
        LoggerUtils.putToMap((Map) map, "last_hijack_code", this.lastHijackCode);
        LoggerUtils.putToMap(map, "mdl_loader_type", this.loaderType);
        LoggerUtils.putToMap(map, "mdl_version", videoEventBase.mMdlVersion);
        LoggerUtils.putToMap((Map) map, "dns_mod", this.dnsModule);
        LoggerUtils.putToMap((Map) map, "vd_err", this.curVideoDecodeError);
        LoggerUtils.putToMap((Map) map, "ad_err", this.curAudioDecodeError);
        LoggerUtils.putToMap((Map) map, "vr_err", this.curVideoRenderError);
        LoggerUtils.putToMap(map, "net_type", videoEventBase.mNetworkType);
        LoggerUtils.putToMap((Map) map, "vpls", this.vpls);
        LoggerUtils.putToMap((Map) map, "d_apls", this.d_apls);
        LoggerUtils.putToMap((Map) map, "d_vpls", this.d_vpls);
        LoggerUtils.putToMap((Map) map, "mr", this.miss_reason);
        LoggerUtils.putToMap((Map) map, "mr_dv", this.miss_reason_dv);
        LoggerUtils.putToMap((Map) map, "mr_da", this.miss_reason_da);
        LoggerUtils.putToMap(map, "vt_speed", (float) this.firstFrameSpeed);
        LoggerUtils.putToMap(map, "end_speed", (float) this.playEndSpeed);
        LoggerUtils.putToMap((Map) map, "mediacodec_render", this.mediaCodecRender);
        LoggerUtils.putToMap((Map) map, "tr", this.textureRender);
        LoggerUtils.putToMap((Map) map, "tr_err", this.textureRenderErrorCode);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_CODEC_POOL, this.codecPool);
        LoggerUtils.putToMap((Map) map, "bit_rate", this.bitrate);
        LoggerUtils.putToMap((Map) map, "audio_bitrate", this.audioBitrate);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_COLD_START, this.isColdStart);
        LoggerUtils.putToMap((Map) map, "av_gap", this.videoAudioGap);
        LoggerUtils.putToMap((Map) map, "moov_pos", this.moovPos);
        LoggerUtils.putToMap((Map) map, "mdat_pos", this.mdatPos);
        int i9 = this.feedInBeforeDecoded;
        if (i9 > 0) {
            LoggerUtils.putToMap((Map) map, "feed_in_before_decoded", i9);
        }
        LoggerUtils.putToMap((Map) map, "frange_size", this.firstRangeSize);
        LoggerUtils.putToMap((Map) map, "net_speed_level", this.netSpeedLevel);
        LoggerUtils.putToMap((Map) map, "video_model_version", this.modelVersion);
        LoggerUtils.putToMap((Map) map, "prepare_before_play_t", this.prepare_before_play_t);
        LoggerUtils.putToMap((Map) map, "setds_t", this.setds_t);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_PLAY_START_TIME, this.ps_t);
        LoggerUtils.putToMap((Map) map, "pt_new", this.pt_new);
        LoggerUtils.putToMap((Map) map, "a_dns_start_t", this.a_dns_start_t);
        LoggerUtils.putToMap((Map) map, "formater_create_t", this.formater_create_t);
        LoggerUtils.putToMap((Map) map, "avformat_open_t", this.avformat_open_t);
        LoggerUtils.putToMap((Map) map, "demuxer_begin_t", this.demuxer_begin_t);
        LoggerUtils.putToMap((Map) map, "demuxer_create_t", this.demuxer_create_t);
        LoggerUtils.putToMap((Map) map, "dec_create_t", this.dec_create_t);
        LoggerUtils.putToMap((Map) map, "outlet_create_t", this.outlet_create_t);
        LoggerUtils.putToMap((Map) map, "v_render_f_t", this.v_render_f_t);
        LoggerUtils.putToMap((Map) map, "a_render_f_t", this.a_render_f_t);
        LoggerUtils.putToMap((Map) map, "a_dec_start_t", this.a_dec_start_t);
        LoggerUtils.putToMap((Map) map, "v_dec_start_t", this.v_dec_start_t);
        LoggerUtils.putToMap((Map) map, "a_dec_opened_t", this.a_dec_opened_t);
        LoggerUtils.putToMap((Map) map, "v_dec_opened_t", this.v_dec_opened_t);
        LoggerUtils.putToMap((Map) map, "a_http_open_t", this.a_http_open_t);
        LoggerUtils.putToMap((Map) map, "v_http_open_t", this.v_http_open_t);
        LoggerUtils.putToMap((Map) map, "v_tran_open_t", this.v_tran_open_t);
        LoggerUtils.putToMap((Map) map, "a_tran_open_t", this.a_tran_open_t);
        LoggerUtils.putToMap((Map) map, "v_sock_create_t", this.v_sock_create_t);
        LoggerUtils.putToMap((Map) map, "a_sock_create_t", this.a_sock_create_t);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_RADIO_MODE, this.mRadioMode);
        LoggerUtils.putToMap((Map) map, "v_disabled", this.mVideoStreamDisabled ? 1 : 0);
        LoggerUtils.putToMap((Map) map, "a_disabled", this.mAudioStreamDisabled ? 1 : 0);
        LoggerUtils.putToMap((Map) map, "is_replay", this.isReplay);
        LoggerUtils.putToMap(map, "play_log_id", this.log_id);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_ENABLE_NNSR, this.mEnableNNSR);
        LoggerUtils.putToMap((Map) map, "at_r", this.mReadCacheMode);
        LoggerUtils.putToMap((Map) map, "at_rs", this.mPreRangeOff);
        LoggerUtils.putToMap((Map) map, "video_codec_profile", this.mVideoCodecProfile);
        LoggerUtils.putToMap((Map) map, "audio_codec_profile", this.mAudioCodecProfile);
        LoggerUtils.putToMap(map, "last_sessionid", this.mLastSessionID);
        LoggerUtils.putToMap(map, "nettype_list", SerialMapToString(this.mNetworkTypeList));
        LoggerUtils.putToMap(map, "sigstrength_list", SerialMapToString(this.mSignalStrengthList));
        LoggerUtils.putToMap(map, "netspeed_list", this.mMdlMultiSpeedList);
        LoggerUtils.putToMap(map, "quality_list", SerialMapToString(this.mQualityList));
        LoggerUtils.putToMap(map, "bitrate_list", SerialMapToString(this.mBitrateList));
        LoggerUtils.putToMap(map, "catowerrtt_list", this.mCatowerRttList);
        LoggerUtils.putToMap(map, "catowerrttms_list", this.mCatowerRttMsList);
        LoggerUtils.putToMap((Map) map, "netquality_int", this.mNetQualityInterval);
        LoggerUtils.putToMap(map, "features", SerialMapToString(this.mFeatures));
        LoggerUtils.putToMap((Map) map, TTVideoEngineInterface.PLAY_API_KEY_NETWORKCORE, this.mNetworkScore);
        LoggerUtils.putToMap((Map) map, "before_play_buffer_start_t", this.playbackBufferStartT);
        LoggerUtils.putToMap((Map) map, "before_play_buffer_end_t", this.playbackBufferEndT);
        LoggerUtils.putToMap(map, "st_net_speed", this.mStSpeed);
        LoggerUtils.putToMap(map, "v_file_hash", this.mVideoFileHash);
        LoggerUtils.putToMap(map, "a_file_hash", this.mAudioFileHash);
        LoggerUtils.putToMap((Map) map, "max_frame_in_mc", this.mMaxFramesInMediaCodec);
        LoggerUtils.putToMap((Map) map, "video_abnormal_code", this.mVideoAbnormalCode);
        LoggerUtils.putToMap((Map) map, "video_abnormal_strategy", this.mVideoAbnormalStrategy);
        LoggerUtils.putToMap((Map) map, "video_abnormal_interval", this.mVideoAbnormalInterval);
        StringBuilder sb2 = new StringBuilder("video_abnormal_code: ");
        sb2.append(this.mVideoAbnormalCode);
        sb2.append(" video_abnormal_strategy: ");
        sb2.append(this.mVideoAbnormalStrategy);
        sb2.append(" video_abnormal_interval: ");
        e.B(sb2, this.mVideoAbnormalInterval, TAG);
        if (this.startTime == 0 && this.vt > 0 && (i7 = this.feedInBeforeDecoded) > 0 && i7 <= 30 && this.minVideoFrameSize < 150000) {
            String str2 = videoEventBase.vtype;
            if (str2 == null || !str2.equals("dash")) {
                long j = this.minVideoFrameSize;
                long j9 = this.minAudioFrameSize;
                if (j <= j9) {
                    j = j9;
                }
                LoggerUtils.putToMap((Map) map, "min_video_frame_size", j);
                String preloadGear = parsePreloadGear(this.mPreloadGear, j, -1L);
                if (preloadGear != null) {
                    LoggerUtils.putToMap(map, "pgd", preloadGear);
                }
            } else {
                LoggerUtils.putToMap((Map) map, "min_audio_frame_size", this.minAudioFrameSize);
                LoggerUtils.putToMap((Map) map, "min_video_frame_size", this.minVideoFrameSize);
                String preloadGear2 = parsePreloadGear(this.mPreloadGear, this.minVideoFrameSize, this.minAudioFrameSize);
                if (preloadGear2 != null) {
                    LoggerUtils.putToMap(map, "pgd", preloadGear2);
                }
            }
            TTVideoEngineLog.d(TAG, "minVideoFrameSize: " + this.minVideoFrameSize + ", minAudioFrameSize: " + this.minAudioFrameSize);
        }
        LoggerUtils.putToMap(map, "gear_strategy_info", SerialMapToString(this.mGearStrategyInfo));
        LoggerUtils.putToMap(map, "sr_strategy_info", SerialMapToString(this.mSRStrategyInfo));
        LoggerUtils.putToMap(map, "sr_preload_info", SerialMapToString(this.mSRPreloadInfo));
        LoggerUtils.putToMap(map, "mdl_preload_info", videoEventBase.mdl_preload_info);
        LoggerUtils.putToMap(map, "cur_ip", videoEventBase.mdlVideoInfo.mdl_cur_ip);
        LoggerUtils.putToMap(map, "cur_host", videoEventBase.mdlVideoInfo.mdl_cur_host);
        LoggerUtils.putToMap(map, "cur_url", videoEventBase.mdlVideoInfo.mdl_cur_url);
        LoggerUtils.putToMap((Map) map, "reply_size", videoEventBase.mdlVideoInfo.mdl_reply_size);
        LoggerUtils.putToMap((Map) map, "mdl_speed", videoEventBase.mdlVideoInfo.mdl_speed);
        LoggerUtils.putToMap(map, "mdl_file_key", videoEventBase.mdlVideoInfo.mdl_file_key);
        LoggerUtils.putToMap(map, "mdl_re_url", videoEventBase.mdlVideoInfo.mdl_re_url);
        LoggerUtils.putToMap((Map) map, "mdl_ec", videoEventBase.mdlVideoInfo.mdl_error_code);
        LoggerUtils.putToMap((Map) map, "end_t", videoEventBase.mdlVideoInfo.mdl_end_t);
        LoggerUtils.putToMap((Map) map, "mdl_dns_t", videoEventBase.mdlVideoInfo.mdl_dns_t);
        LoggerUtils.putToMap((Map) map, "mdl_seek_num", videoEventBase.mdlVideoInfo.mdl_seek_num);
        LoggerUtils.putToMap((Map) map, "mdl_v_p2p_ier", videoEventBase.mdlVideoInfo.mdl_v_p2p_ier);
        LoggerUtils.putToMap(map, "mdl_ip_list", videoEventBase.mdlVideoInfo.mdl_ip_list);
        LoggerUtils.putToMap(map, "mdl_blocked_ips", videoEventBase.mdlVideoInfo.mdl_blocked_ips);
        LoggerUtils.putToMap(map, "mdl_response_cache", videoEventBase.mdlVideoInfo.mdl_cdn_cache);
        LoggerUtils.putToMap(map, "mdl_response_cinfo", videoEventBase.mdlVideoInfo.mdl_client_info);
        LoggerUtils.putToMap((Map) map, "mdl_disable_seek", videoEventBase.mdlVideoInfo.mdl_disable_seek);
        LoggerUtils.putToMap(map, "a_cur_ip", videoEventBase.mdlAudioInfo.mdl_cur_ip);
        LoggerUtils.putToMap(map, "a_cur_host", videoEventBase.mdlAudioInfo.mdl_cur_host);
        LoggerUtils.putToMap((Map) map, "a_mdl_speed", videoEventBase.mdlAudioInfo.mdl_speed);
        LoggerUtils.putToMap((Map) map, "a_mdl_dns_t", videoEventBase.mdlAudioInfo.mdl_dns_t);
        LoggerUtils.putToMap(map, "a_mdl_ip_list", videoEventBase.mdlAudioInfo.mdl_ip_list);
        LoggerUtils.putToMap(map, "a_mdl_response_cache", videoEventBase.mdlAudioInfo.mdl_cdn_cache);
        LoggerUtils.putToMap(map, "a_mdl_response_cinfo", videoEventBase.mdlAudioInfo.mdl_client_info);
        LoggerUtils.putToMap((Map) map, "custom_click_t", this.mCustomClickT);
        LoggerUtils.putToMap((Map) map, "custom_vm_t", this.mCustomGetVideoModelT);
        LoggerUtils.putToMap((Map) map, "custom_init_t", this.mCustomInitEngineT);
        LoggerUtils.putToMap((Map) map, "custom_play_t", this.mCustomPlayEngineT);
        LoggerUtils.putToMap((Map) map, "v_render_stall_count", this.mVideoRenderStallCount);
        LoggerUtils.putToMap(map, "v_render_stall_list", this.mVideoRenderStallList);
        LoggerUtils.putToMap((Map) map, "screen_w", this.mScreenWidth);
        LoggerUtils.putToMap((Map) map, "screen_h", this.mScreenHeight);
        LoggerUtils.putToMap((Map) map, "p_density", this.mPixelDensity);
        LoggerUtils.putToMap(map, "xdpi", this.xdpi);
        LoggerUtils.putToMap(map, "ydpi", this.ydpi);
        LoggerUtils.putToMap(map, "sr_w", this.mSrWidthFactor);
        LoggerUtils.putToMap(map, "sr_h", this.mSrHeightFactor);
        LoggerUtils.putToMap((Map) map, "sr_algorithm", this.mSrAlgorithm);
        LoggerUtils.putToMap(map, "sr_process_rate", this.mSrProccessSuccessRate);
        LoggerUtils.putToMap(map, "sr_process_act", this.mSrProcessorCostTime);
        LoggerUtils.putToMap((Map) map, "enble_bmf", this.mSrEnableBmf);
        LoggerUtils.putToMap(map, "eye_filter", this.mVideoFilterList);
        LoggerUtils.putToMap(map, "bright_list", this.mBrightList);
        LoggerUtils.putToMap(map, "view_size_list", this.mViewSizeList);
        LoggerUtils.putToMap(map, "vr_distance_list", this.mVrDistanceList);
        LoggerUtils.putToMap(map, "vr_frame_rate", this.mVrFrameRate);
        LoggerUtils.putToMap((Map) map, "vr_screen_refresh_rate", this.mVrScreenRefreshRate);
        LoggerUtils.putToMap((Map) map, "vr_head_movement_delay", this.mVrHeadMovementDelay);
        LoggerUtils.putToMap(map, "play_list", this.mPlayList);
        LoggerUtils.putToMap(map, "pause_list", this.mPauseList);
        LoggerUtils.putToMap(map, "resolution_list", this.mResolutionList);
        LoggerUtils.putToMap(map, "playspeed_list", this.mPlaySpeedList);
        LoggerUtils.putToMap(map, "radiomode_list", this.mRadiomodeList);
        LoggerUtils.putToMap(map, "loop_list", this.mLoopList);
        LoggerUtils.putToMap(map, "error_list", this.mErrorList);
        LoggerUtils.putToMap(map, "rebuf_list", this.mRebufList);
        LoggerUtils.putToMap(map, "seek_list", this.mSeekList);
        LoggerUtils.putToMap(map, "av_outsync_list", this.mAVOutsyncList);
        LoggerUtils.putToMap((Map) map, "av_outsync_count", this.mAVOutsyncCount);
        LoggerUtils.putToMap((Map) map, "color_trc", this.color_trc);
        LoggerUtils.putToMap(map, "headset_list", this.mHeadsetStateList);
        LoggerUtils.putToMap((Map) map, "hw_conf_type", this.mHardwareConfType);
        LoggerUtils.putToMap(map, "no_a_list", this.mNoAudioRenderList);
        LoggerUtils.putToMap(map, "no_v_list", this.mNoVideoRenderList);
        LoggerUtils.putToMap((Map) map, "is_reuse_engine", this.mIsEngineReuse ? 1 : 0);
        LoggerUtils.putToMap((Map) map, "v_duration", this.mVideoStreamDuration);
        LoggerUtils.putToMap((Map) map, "a_duration", this.mAudioStreamDuration);
        LoggerUtils.putToMap((Map) map, "view_hidden", this.mIsViewHidden);
        LoggerUtils.putToMap(map, "power", this.mPowerList);
        LoggerUtils.putToMap(map, "is_charging", this.mChargingList);
        LoggerUtils.putToMap(map, "foreback_switch_list", this.mForebackSwitchList);
        LoggerUtils.putToMap(map, "r_stage_errcs", this.mRenderStageError);
        LoggerUtils.putToMap(map, "bad_interlaced_list", this.mAVBadInterlacedList);
        LoggerUtils.putToMap((Map) map, "no_surface_play", this.mHasNoSurfaceWhenAudioRenderStart);
        LoggerUtils.putToMap((Map) map, "net_conn_cnt", this.mNetworkConnectCount);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_VIDEO_STYLE, this.mVideoStyle);
        LoggerUtils.putToMap((Map) map, "dimension", this.mDimension);
        LoggerUtils.putToMap((Map) map, "projection_model", this.mProjectionModel);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_VIEW_SIZE, this.mViewSize);
        LoggerUtils.putToMap(map, "cpu_rate_begin", (float) this.mCpuRateBegin);
        LoggerUtils.putToMap(map, "cpu_rate_end", (float) this.mCpuRateEnd);
        LoggerUtils.putToMap(map, "cpu_speed_begin", (float) this.mCpuSpeedBegin);
        LoggerUtils.putToMap(map, "cpu_speed_end", (float) this.mCpuSpeedEnd);
        LoggerUtils.putToMap((Map) map, "power_save_begin", this.mPowerSaveModeBegin);
        LoggerUtils.putToMap((Map) map, "power_save_end", this.mPowerSaveModeEnd);
        LoggerUtils.putToMap(map, "battery_current", this.mAvgCurrent);
        LoggerUtils.putToMap(map, "battery_current_list", this.mCurrentList);
        LoggerUtils.putToMap(map, "gear_info_list", videoEventBase.mGearinfoList);
        LoggerUtils.putToMap((Map) map, "engine_hashcode", this.mEngineHash);
        LoggerUtils.putToMap(map, "enginepool_is_from_enginepool", this.mFromEnginePool);
        LoggerUtils.putToMap((Map) map, "enginepool_corepoolsize_upper_limit", this.mCorePoolSizeUpperLimit);
        LoggerUtils.putToMap((Map) map, "enginepool_corepoolsize_before_getengine", this.mCorepoolSizeBeforeGetEngine);
        LoggerUtils.putToMap((Map) map, "enginepool_count_of_engine_in_use", this.mCountOfEngineInUse);
        LoggerUtils.putToMap(map, "tr_v", this.mTrVersion);
        LoggerUtils.putToMap(map, "tr_fps", this.mTrFPS.floatValue());
        LoggerUtils.putToMap(map, "eff_list", limitStringLength(this.mTrEffectList.toString(), 1024));
        LoggerUtils.putToMap(map, "eff_avrtime", limitStringLength(this.mTrPerEffectAverageTime, 256));
        LoggerUtils.putToMap(map, "eff_chain_avrtime", this.mTrEffectChainAverageTime.floatValue());
        LoggerUtils.putToMap(map, "eff_errc", limitStringLength(this.mTrEffectErrorCode, 1024));
        LoggerUtils.putToMap((Map) map, "ott_plugin_v", this.mOttPluginVersion);
        LoggerUtils.putToMap(map, "company_id", this.mCompanyID);
        int i10 = this.mCrosstalkCount;
        if (i10 >= 2) {
            LoggerUtils.putToMap((Map) map, "crosstalk_count", i10);
            LoggerUtils.putToMap(map, "crosstalk_info_list", this.mCrosstalkInfoList);
        }
        int i11 = this.mSensitiveMode;
        if (i11 == 1) {
            str = "user_disagree";
        } else if (i11 == 2) {
            str = "teen_mode";
        } else if (i11 == 3) {
            str = "guest_mode";
        }
        LoggerUtils.putToMap(map, "sensitive_mode", str);
        LoggerUtils.putToMap(map, "target_bitrate", (float) this.mNetworkQualityBitrate);
        LoggerUtils.putToMap((Map) map, "expire_play_code", this.mExpirePlayCode);
        LoggerUtils.putToMap((Map) map, "mask_download_size", this.mMaskDownloadSize);
        LoggerUtils.putToMap((Map) map, "subtitle_download_size", this.mSubtitleDownloadSize);
        LoggerUtils.putToMap((Map) map, "cast_info_is_cast_live", this.mCastinfoIsCastLive);
        LoggerUtils.putToMap((Map) map, "cast_info_source_app_id", this.mCastinfoSourceAppId);
        LoggerUtils.putToMap((Map) map, "cast_info_scene_id", this.mCastinfoSceneId);
        LoggerUtils.putToMap(map, "cast_info_protocal", this.mCastinfoProtocal);
        LoggerUtils.putToMap((Map) map, "host_abi_b", this.mHostAbiBits);
        LoggerUtils.putToMap((Map) map, "has_get_preload_traceid", videoEventBase.mHasGetPreloadTraceId ? 1 : 0);
        LoggerUtils.putToMap(map, "custom_play_session_id", this.mCustomPlaySessionId);
        LoggerUtils.putToMap(map, "mdl_group_id", this.mMDLGroupId);
        LoggerUtils.putToMap((Map) map, "background_play", this.mInBackgroundWhenPlay);
        LoggerUtils.putToMap((Map) map, "background_stop", this.mInBackgroundWhenStop);
        PlayerMetrics playerMetrics = PlayerMetrics.getInstance();
        if (playerMetrics.getAbility() > 0 && (metricsLog = playerMetrics.getMetricsLog()) != null && metricsLog.size() > 0) {
            String strSerialMapToString = SerialMapToString(metricsLog);
            LoggerUtils.putToMap(map, "metrics_info_new", strSerialMapToString);
            TTVideoEngineLog.d(TAG, "metrics_info :" + strSerialMapToString);
        }
        Map<String, Object> allLabels = PortraitEngine.getInstance().getAllLabels();
        if (allLabels != null && allLabels.size() > 0) {
            LoggerUtils.putToMap(map, "portrait_labels", SerialMapToString(allLabels));
        }
        LoggerUtils.putToMap(map, "vs_impression_id", SettingsHelper.helper().getVodString("vs_impression_id", ""));
        if (!TextUtils.isEmpty(videoEventBase.mSourceTypeStr) && videoEventBase.mSourceTypeStr.equals("feed")) {
            LoggerUtils.putToMap((Map) map, "vm_fbapi", this.mVModelHasFallbackApi ? 1 : 0);
        }
        LoggerUtils.putToMap((Map) map, "initial_enable_mdl", this.enableMDLOnFirstPlay);
        LoggerUtils.putToMap((Map) map, "mdl_invalid_code", this.mMdlInvalidCode);
        LoggerUtils.putToMap((Map) map, "mdl_init_state", this.mMdlInitializeState);
        LoggerUtils.putToMap(map, "mdl_init_err", this.mMdlInitializeError);
        Map<String, Object> logData = StrategyHelper.helper().getLogData(videoEventBase.mMediaID);
        if (logData != null && logData.size() > 0) {
            map.putAll(logData);
        }
        StrategyHelper.helper().removeLogData(videoEventBase.mMediaID);
        Map<String, Object> mapPopOnePlayLog = StrategyHelper.helper().popOnePlayLog(videoEventBase.mTraceID);
        if (mapPopOnePlayLog != null && mapPopOnePlayLog.size() > 0) {
            map.putAll(mapPopOnePlayLog);
        }
        LabelUsage labelUsage = this.mLabelUsage;
        if (labelUsage != null) {
            map.put(LabelUsage.KEY_LABEL_USAGE, labelUsage.get(map));
        }
        TTVideoEngineLog.d(TAG, "play_time:" + this.pt + ", pt_new:" + this.pt_new + ",ps_t:" + this.ps_t + ", vv_time:" + this.vt + ", lwp_time:" + this.lt + ", outsync count:" + this.mAVOutsyncCount + ", outsync list:" + this.mAVOutsyncList + ", vs:" + videoEventBase.vs + ", vtype:" + videoEventBase.vtype + ", cur_url:" + videoEventBase.mdlVideoInfo.mdl_cur_url + ", features:" + this.mFeatures + ", exception:" + this.ownPlayerCreateException);
        StringBuilder sb3 = new StringBuilder("no_a_list: ");
        sb3.append(this.mNoAudioRenderList);
        sb3.append(", no_v_list: ");
        sb3.append(this.mNoVideoRenderList);
        TTVideoEngineLog.d(TAG, sb3.toString());
        EventLoggerSource eventLoggerSource = videoEventBase.mDataSource;
        if ((eventLoggerSource != null ? eventLoggerSource.getLogValueInt(148) : 0) == 1) {
            map.putAll(doEncryptThings(videoEventBase));
        }
        if (!TTVideoEngine.sBuryDataOptimize) {
            LoggerUtils.putToMap(map, "init_audio_url", this.mAudioInitUrl);
            LoggerUtils.putToMap(map, "set_surface_time_list", this.mSetSurfaceTimeList);
            LoggerUtils.putToMap((Map) map, "cur_req_pos", videoEventBase.mdlVideoInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "cur_end_pos", videoEventBase.mdlVideoInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "cur_cache_pos", videoEventBase.mdlVideoInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "cache_type", videoEventBase.mdlVideoInfo.mdl_cache_type);
            LoggerUtils.putToMap((Map) map, "down_pos", videoEventBase.mdlVideoInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "player_wait_time", videoEventBase.mdlVideoInfo.mdl_player_wait_time);
            LoggerUtils.putToMap((Map) map, "player_wait_num", videoEventBase.mdlVideoInfo.mdl_player_wait_num);
            LoggerUtils.putToMap((Map) map, "mdl_is_socrf", videoEventBase.mdlVideoInfo.mdl_is_socrf);
            LoggerUtils.putToMap((Map) map, "mdl_req_num", videoEventBase.mdlVideoInfo.mdl_req_num);
            LoggerUtils.putToMap((Map) map, "mdl_url_index", videoEventBase.mdlVideoInfo.mdl_url_index);
            LoggerUtils.putToMap((Map) map, "mdl_cur_source", videoEventBase.mdlVideoInfo.mdl_cur_soure);
            LoggerUtils.putToMap(map, "mdl_extra_info", videoEventBase.mdlVideoInfo.mdl_extra_info);
            LoggerUtils.putToMap((Map) map, "mdl_fs", videoEventBase.mdlVideoInfo.mdl_fs);
            LoggerUtils.putToMap((Map) map, "mdl_stage", videoEventBase.mdlVideoInfo.mdl_stage);
            LoggerUtils.putToMap((Map) map, "req_t", videoEventBase.mdlVideoInfo.mdl_req_t);
            LoggerUtils.putToMap((Map) map, "tcp_con_start_t", videoEventBase.mdlVideoInfo.mdl_tcp_start_t);
            LoggerUtils.putToMap((Map) map, "tcp_con_t", videoEventBase.mdlVideoInfo.mdl_tcp_end_t);
            LoggerUtils.putToMap((Map) map, "tcp_first_pack_t", videoEventBase.mdlVideoInfo.mdl_ttfp);
            LoggerUtils.putToMap((Map) map, "http_first_body_t", videoEventBase.mdlVideoInfo.mdl_httpfb);
            LoggerUtils.putToMap((Map) map, "http_open_end_t", videoEventBase.mdlVideoInfo.mdl_http_open_end_t);
            LoggerUtils.putToMap((Map) map, "http_code", videoEventBase.mdlVideoInfo.mdl_http_code);
            LoggerUtils.putToMap((Map) map, "mdl_p2p_sp", videoEventBase.mdlVideoInfo.mdl_pcdn_full_speed);
            LoggerUtils.putToMap((Map) map, "mdl_res_err", videoEventBase.mdlVideoInfo.mdl_res_err);
            LoggerUtils.putToMap((Map) map, "mdl_read_src", videoEventBase.mdlVideoInfo.mdl_read_src);
            LoggerUtils.putToMap(map, "mdl_last_msg", videoEventBase.mdlVideoInfo.mdl_last_msg);
            LoggerUtils.putToMap(map, "mdl_server_timing", videoEventBase.mdlVideoInfo.mdl_server_timing);
            LoggerUtils.putToMap((Map) map, "mdl_v_lt", videoEventBase.mdlVideoInfo.mdl_v_lt);
            LoggerUtils.putToMap((Map) map, "a_cur_req_pos", videoEventBase.mdlAudioInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "a_cur_end_pos", videoEventBase.mdlAudioInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "a_cur_cache_pos", videoEventBase.mdlAudioInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "a_cache_type", videoEventBase.mdlAudioInfo.mdl_cache_type);
            LoggerUtils.putToMap(map, "a_cur_url", videoEventBase.mdlAudioInfo.mdl_cur_url);
            LoggerUtils.putToMap((Map) map, "a_reply_size", videoEventBase.mdlAudioInfo.mdl_reply_size);
            LoggerUtils.putToMap((Map) map, "a_down_pos", videoEventBase.mdlAudioInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "a_player_wait_time", videoEventBase.mdlAudioInfo.mdl_player_wait_time);
            LoggerUtils.putToMap((Map) map, "a_player_wait_num", videoEventBase.mdlAudioInfo.mdl_player_wait_num);
            LoggerUtils.putToMap(map, "a_mdl_file_key", videoEventBase.mdlAudioInfo.mdl_file_key);
            LoggerUtils.putToMap((Map) map, "a_mdl_is_socrf", videoEventBase.mdlAudioInfo.mdl_is_socrf);
            LoggerUtils.putToMap((Map) map, "a_mdl_req_num", videoEventBase.mdlAudioInfo.mdl_req_num);
            LoggerUtils.putToMap((Map) map, "a_mdl_url_index", videoEventBase.mdlAudioInfo.mdl_url_index);
            LoggerUtils.putToMap(map, "a_mdl_re_url", videoEventBase.mdlAudioInfo.mdl_re_url);
            LoggerUtils.putToMap((Map) map, "a_mdl_cur_source", videoEventBase.mdlAudioInfo.mdl_cur_soure);
            LoggerUtils.putToMap(map, "a_mdl_extra_info", videoEventBase.mdlAudioInfo.mdl_extra_info);
            LoggerUtils.putToMap((Map) map, "a_mdl_ec", videoEventBase.mdlAudioInfo.mdl_error_code);
            LoggerUtils.putToMap((Map) map, "a_mdl_fs", videoEventBase.mdlAudioInfo.mdl_fs);
            LoggerUtils.putToMap((Map) map, "a_mdl_stage", videoEventBase.mdlAudioInfo.mdl_stage);
            LoggerUtils.putToMap((Map) map, "a_req_t", videoEventBase.mdlAudioInfo.mdl_req_t);
            LoggerUtils.putToMap((Map) map, "a_end_t", videoEventBase.mdlAudioInfo.mdl_end_t);
            LoggerUtils.putToMap((Map) map, "a_tcp_con_start_t", videoEventBase.mdlAudioInfo.mdl_tcp_start_t);
            LoggerUtils.putToMap((Map) map, "a_tcp_con_t", videoEventBase.mdlAudioInfo.mdl_tcp_end_t);
            LoggerUtils.putToMap((Map) map, "a_tcp_first_pack_t", videoEventBase.mdlAudioInfo.mdl_ttfp);
            LoggerUtils.putToMap((Map) map, "a_http_first_body_t", videoEventBase.mdlAudioInfo.mdl_httpfb);
            LoggerUtils.putToMap((Map) map, "a_http_open_end_t", videoEventBase.mdlAudioInfo.mdl_http_open_end_t);
            LoggerUtils.putToMap((Map) map, "a_http_code", videoEventBase.mdlAudioInfo.mdl_http_code);
            LoggerUtils.putToMap((Map) map, "a_mdl_res_err", videoEventBase.mdlAudioInfo.mdl_res_err);
            LoggerUtils.putToMap((Map) map, "a_mdl_read_src", videoEventBase.mdlAudioInfo.mdl_read_src);
            LoggerUtils.putToMap((Map) map, "a_mdl_seek_num", videoEventBase.mdlAudioInfo.mdl_seek_num);
            LoggerUtils.putToMap(map, "a_mdl_last_msg", videoEventBase.mdlAudioInfo.mdl_last_msg);
            LoggerUtils.putToMap(map, "a_mdl_server_timing", videoEventBase.mdlAudioInfo.mdl_server_timing);
            LoggerUtils.putToMap(map, "a_mdl_blocked_ips", videoEventBase.mdlAudioInfo.mdl_blocked_ips);
        }
        LoggerUtils.putToMap(map, "source_refresh_log", this.mSourceRefreshLog);
        Map<String, Object> map2 = this.mMapAppLog;
        if (map2 != null && map2.size() > 0) {
            map.putAll(this.mMapAppLog);
            TTVideoEngineLog.d(TAG, "App VV Tacking Log：" + this.mMapAppLog);
        }
        return new JSONObject(map);
    }
}
