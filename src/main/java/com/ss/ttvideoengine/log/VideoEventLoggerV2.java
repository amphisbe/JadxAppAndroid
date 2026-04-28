package com.ss.ttvideoengine.log;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResultCollection;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kuaishou.weapon.p0.t;
import com.kwai.network.a.B;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.BaseAppInfo;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoInfoCollector;
import com.ss.ttvideoengine.log.DeviceMonitorUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.metrics.IMediaMetrics;
import com.ss.ttvideoengine.metrics.MetricsFactory;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.model.VideoStyle;
import com.ss.ttvideoengine.net.DNSServerIP;
import com.ss.ttvideoengine.portrait.LabelUsage;
import com.ss.ttvideoengine.portrait.NetworkPortraitData;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.ScreenUtils;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import com.ss.ttvideoengine.utils.TimeService;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimerTask;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventLoggerV2 implements IVideoEventLogger {
    private static final int LOGGER_STATE_ERROR = 5;
    private static final int LOGGER_STATE_IDLE = 0;
    private static final int LOGGER_STATE_LOADING = 3;
    private static final int LOGGER_STATE_PLAYING = 2;
    private static final int LOGGER_STATE_SEEKING = 4;
    private static final int LOGGER_STATE_STARTING = 1;
    public static final String SETTINGS_CALCULATE_INTERVAL = "calculate_interval";
    public static final String SETTINGS_LINK_FUNCTION_OFFSET = "link_function_offset";
    public static final String SETTINGS_NET_QUALITY = "net_quality";
    private static final String TAG = "VideoEventLoggerV2";
    public static int sIsColdStart = 1;
    private String mAudioInitURL;
    private String mAuth;
    private PortraitNetworkScore.BitrateCalculationTask mBitrateCalculationTask;
    private BrightnessMonitor mBrightMonitor;
    private Context mContext;
    private String mCustomStr;

    @NonNull
    private final EventLoggerSource mDataSource;
    private ArrayList mErrorInfo;

    @NonNull
    private final VideoEventAbrEvent mEventAbrSwitch;

    @NonNull
    private VideoEventBase mEventBase;

    @NonNull
    private final VideoEventOneEvent mEventOneEvent;

    @NonNull
    private final VideoEventOneNoRender mEventOneNoRender;

    @NonNull
    private final VideoEventOneOpera mEventOneOpera;

    @NonNull
    private final VideoEventOneOutSync mEventOneOutSync;
    private VideoEventSampleRecord mEventSample;
    private EventSaver mEventSaver;
    private FeatureConfigs mFeatureConfigs;
    private boolean mFetchComplete;
    private VideoFilterMonitor mFilterMonitor;
    private ArrayList mFirstDNSErrorInfo;
    private Error mFirstError;
    private final HeadsetStateHistory mHeadsetStateHistory;
    private final HeadsetStateMonitor mHeadsetStateMonitor;
    private String mInitialHost;
    private String mInitialIP;
    private String mInitialURL;
    private LabelUsage mLabelUsage;
    private boolean mLeave;
    private ArrayList<String> mMDLRetryInfo;
    private Map mMainError;
    private boolean mNetSpeedForAudio;
    private PortraitNetworkScore.NetworkQualityAlgorithm mNetworkQualityAlgorithm;
    private ArrayList mRetryFetchErrorInfo;
    private ArrayList<String> mSetSurfaceTimeList;
    private SuperResolutionMonitor mSrMonitor;
    private boolean mUploadLogEnabled;
    private VRTracker mVRTracker;
    private ArrayList mVUArray;
    private VegaCollector mVegaCollector;
    private IVideoModel mVideoModel;
    private ViewSizeMonitor mViewSizeMonitor;
    private static Map sFeatures = new HashMap();
    public static boolean sEnableContentDataReport = false;
    private boolean mIsLocal = false;
    private int mAsyncInit = Integer.MIN_VALUE;
    private int mUseCodecPool = Integer.MIN_VALUE;
    private String mInitialResolution = "";
    private String mInitialQuality = "";
    private int mInitialQualityType = Integer.MIN_VALUE;
    private String mProxyUrl = "";
    private String mMessage = "";
    private int mIsStartPlayAutomatically = Integer.MIN_VALUE;
    private int mBufferDataSeconds = Integer.MIN_VALUE;
    private int mLoopCount = 0;
    private boolean mLooping = false;
    private Map mPlaybackParams = null;
    private int mCustomP2PCDNType = Integer.MIN_VALUE;
    private String mP2PUrl = "";
    private String mP2PSDKVersion = "";
    private int mDuration = Integer.MIN_VALUE;
    private int mStartTime = Integer.MIN_VALUE;
    private int mWidth = Integer.MIN_VALUE;
    private int mHeight = Integer.MIN_VALUE;
    private int mDisableAccurateStart = Integer.MIN_VALUE;
    private long mSurfaceSetTime = -2147483648L;
    private String mSurfaceCode = null;
    private int mNetWorkTryCount = Integer.MIN_VALUE;
    private long mDecodeBufferingStartT = 0;
    private int mAsyncCodecId = Integer.MIN_VALUE;
    private int mEnableBash = Integer.MIN_VALUE;
    private int mPlayCount = 0;
    public int mCurDecoderBufferCount = 0;
    public long mCurDecoderBufferAccuT = 0;
    public int mCurBufferCount = 0;
    public int mNetBufferIndex = 0;
    public int mBreakCount = 0;
    private int mApiVer = Integer.MIN_VALUE;
    private int mSwitchResolutionCount = 0;
    private int mSeekCount = 0;
    private long mBlockBeginT = -2147483648L;
    private long mSeekBeginT = -2147483648L;
    private long mAccumVPS = 0;
    private long mAccumVDS = 0;
    private int mState = 0;
    private String mExtraInfo = "";
    private int mLeaveReason = -1002;
    private long mBitrate = -2147483648L;
    private long mAudioBitrate = -2147483648L;
    private int mFirstRangeSize = Integer.MIN_VALUE;
    private int mNetSpeedLevel = Integer.MIN_VALUE;
    private int mModelVersion = Integer.MIN_VALUE;
    public int mMediaCodecRender = Integer.MIN_VALUE;
    public int mBufferTimeout = Integer.MIN_VALUE;
    public int mNetworkTimeout = Integer.MIN_VALUE;
    private long prepare_before_play_t = -2147483648L;
    private long setds_t = -2147483648L;
    private long ps_t = -2147483648L;
    private int mRadioMode = Integer.MIN_VALUE;
    private boolean mVideoStreamDisabled = false;
    private boolean mAudioStreamDisabled = false;
    private int mIsReplay = Integer.MIN_VALUE;
    private int mEnableNNSR = Integer.MIN_VALUE;
    private int mReadCacheMode = Integer.MIN_VALUE;
    private int mPreRangeOff = Integer.MIN_VALUE;
    private boolean mIsEngineReuse = false;
    private boolean mEnableSpeedReport = false;
    private float mNetworkSpeedPredictSamplingRate = Float.MIN_VALUE;
    private String mPlayerSurfaceCode = null;
    private TimerTask mTimerTask = null;
    private int mNetLevelIntervalMs = 0;
    private int mNetLevelMaxCount = 100;
    private int mNetSpeedUpdateInterval = 0;
    private long mMDLDownloadSize = 0;
    private long mMDLDownloadTime = 0;
    private String mNetworkQualityVar = null;
    private int mReportLevel = 12;
    private Map mFeatures = new HashMap();
    private int mHardwareConfType = Integer.MIN_VALUE;
    private int mSubLanSwitchCount = 0;
    private int mSubIdsCount = Integer.MIN_VALUE;
    private int mEnableSub = Integer.MIN_VALUE;
    private int mEnableOptSubLoad = Integer.MIN_VALUE;
    private int mEnableSubThread = Integer.MIN_VALUE;
    private int mEnableMask = Integer.MIN_VALUE;
    private int mEnableMaskThread = Integer.MIN_VALUE;
    private String mSubReqURL = "";
    private String mMaskURL = "";
    private String mSubError = "";
    private int mMaskErrc = Integer.MIN_VALUE;
    private int mMaskRangeOpt = Integer.MIN_VALUE;
    private int mMaskEnableDataloader = Integer.MIN_VALUE;
    private int mMaskDelayLoading = Integer.MIN_VALUE;
    private String mMaskFileHash = "";
    private long mMaskFileSize = -2147483648L;
    private ArrayList<String> mPlayList = new ArrayList<>();
    private ArrayList<String> mPauseList = new ArrayList<>();
    private ArrayList<String> mResolutionList = new ArrayList<>();
    private ArrayList<String> mPlaySpeedList = new ArrayList<>();
    private ArrayList<String> mRadiomodeList = new ArrayList<>();
    private ArrayList<String> mLoopList = new ArrayList<>();
    private ArrayList<String> mErrorList = new ArrayList<>();
    private ArrayList<Integer> mPowerList = new ArrayList<>();
    private ArrayList<Integer> mChargingList = new ArrayList<>();
    private ArrayList<String> mAVBadInterlacedList = new ArrayList<>();
    private boolean mAVOutSyncing = false;
    private Error mCurError = null;
    private int mRetryStrategy = -1;
    private long mRetryStartT = -2147483648L;
    public long mCustomClickT = -2147483648L;
    public long mCustomGetVideoModelT = -2147483648L;
    public long mCustomInitEngineT = -2147483648L;
    public long mCustomPlayEngineT = -2147483648L;
    public int mEngineHash = Integer.MIN_VALUE;
    private long mSetSurfaceBeginT = -2147483648L;
    private String mSetSurfaceType = null;
    private String mFromEnginePool = DataLoaderHelper.PRELOAD_DEFAULT_SCENE;
    private int mCorePoolSizeUpperLimit = Integer.MIN_VALUE;
    private int mCorepoolSizeBeforeGetEngine = Integer.MIN_VALUE;
    private int mCountOfEngineInUse = Integer.MIN_VALUE;
    private ArrayList<String> mVrDistanceList = new ArrayList<>();
    private float mVrFrameRate = Float.MIN_VALUE;
    private int mVrScreenRefreshRate = Integer.MIN_VALUE;
    private long mVrHeadMovementDelay = -2147483648L;
    private HashMap<String, Object> mCastObject = null;
    private int mOttPluginVersion = Integer.MIN_VALUE;
    private String mCompanyID = "";
    private ArrayList<String> mTrEffectList = new ArrayList<>();
    private String mTrPerEffectAverageTime = "";
    private String mTrEffectErrorCode = "";
    private ContentDataReporter mContentDataReporter = null;
    private boolean mUrlMatchCondition = false;

    @NonNull
    private VideoEventOnePlay mEvent = new VideoEventOnePlay();

    /* JADX INFO: renamed from: com.ss.ttvideoengine.log.VideoEventLoggerV2$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo;

        static {
            int[] iArr = new int[IVideoEventLogger.VideoEventCustomInfo.values().length];
            $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo = iArr;
            try {
                iArr[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_FFTIME_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_FFTIME_VIDEOMODEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_FFTIME_CUSTOMPLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_FFTIME_INITENGINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_FFTIME_PLAYENGINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_CAST_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_OTT_PLUGIN_VERSION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_COMPANY_ID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_CUSTOM_PLAY_SESSION_ID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static class AsyncGetLogDataRunnable implements Runnable {
        private final Context rContext;
        private final VideoEventOnePlay rEvent;
        VideoEventBase rEventBase;
        EventSaver rEventSaver;
        private final Handler rHandler = new Handler(Looper.getMainLooper());
        VideoEventLoggerV2 rLogger;
        PortraitNetworkScore.NetworkQualityAlgorithm rQualityAlg;

        public AsyncGetLogDataRunnable(Context context, VideoEventOnePlay videoEventOnePlay, VideoEventLoggerV2 videoEventLoggerV2, VideoEventBase videoEventBase, PortraitNetworkScore.NetworkQualityAlgorithm networkQualityAlgorithm, EventSaver eventSaver) {
            this.rEvent = videoEventOnePlay;
            this.rContext = context;
            this.rLogger = videoEventLoggerV2;
            this.rEventBase = videoEventBase;
            this.rQualityAlg = networkQualityAlgorithm;
            this.rEventSaver = eventSaver;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$run$0(boolean z3, JSONObject jSONObject) {
            VideoEventManager.instance.addEvent(z3, jSONObject);
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineLog.i(VideoEventLoggerV2.TAG, "AyncGetLogDataRunnable enter");
            VideoEventOnePlay videoEventOnePlay = this.rEvent;
            if (videoEventOnePlay == null) {
                TTVideoEngineLog.e(VideoEventLoggerV2.TAG, "rEvent is null, return.");
                return;
            }
            VideoEventLoggerV2.updateTimeConsumingEventData(this.rContext, videoEventOnePlay, this.rEventBase, this.rQualityAlg);
            JSONObject jsonObject = this.rEvent.toJsonObject(this.rEventBase);
            boolean z3 = this.rEventBase.isUploadLogEnabled;
            this.rEventSaver.remove(this.rEvent.mSessionID);
            this.rEventSaver.uploadIfExits(this.rEventBase.isUploadLogEnabled);
            this.rHandler.post(new a(jsonObject, 0, z3));
        }
    }

    public class FeatureConfigs {
        private int mEnableBufferDirectly = 0;
        private int mFirstBufEndMs = 0;
        private int mEnableVolumeBalance = 0;
        private int mAEType = -1;
        private int mEnableEngineLooper = 0;
        private int mEnableAutoRange = 0;
        private int mEnableHwDropNonRef = 0;
        private int mEnableHttps = 0;
        private int mEnableFallbackApi = 0;
        private int mEnableAsyncPosition = 0;
        private int mEnableLoadControl = 0;
        private int mRenderType = Integer.MIN_VALUE;
        private int mImageScaleType = 0;
        private int mAudioRenderType = Integer.MIN_VALUE;
        private int mSkipFindStreamInfo = 0;
        private int mEnableAsyncPrepare = 0;
        private int mCodecFrcLevel = 0;
        private int mEnableLazySeek = 0;
        private int mKeepFormatThreadAlive = 0;
        private int mHDRType = 0;
        private int mEnableABRStartup = 0;
        private int mEnableThreadPriority = 0;
        private int mEnableSmoothClock = 0;
        private int mDisableSplitVoice = 0;
        private int mEnableNativeYV12 = 0;
        private int mEnableStrategyCenter = 0;
        private int mEnableOutletDropLimit = -1;
        private int mEnableGearStrategy = 0;
        private int mEnableSRStrategy = 0;

        public FeatureConfigs() {
        }
    }

    public class MyTimerTask extends TimerTask {
        private MyTimerTask() {
        }

        private <T> void addIfChanged(@NonNull LinkedHashMap<String, T> linkedHashMap, int i7, @NonNull T t10) {
            int size = linkedHashMap.size();
            if (size <= 0) {
                linkedHashMap.put(Integer.toString(i7), t10);
            } else {
                if (t10.equals(linkedHashMap.get((String) linkedHashMap.keySet().toArray()[size - 1]))) {
                    return;
                }
                linkedHashMap.put(Integer.toString(i7), t10);
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            float f5;
            VideoEventBase videoEventBase = VideoEventLoggerV2.this.mEventBase;
            VideoEventOnePlay videoEventOnePlay = VideoEventLoggerV2.this.mEvent;
            NetworkPortraitData portraitData = PortraitNetworkScore.getInstance().getPortraitData();
            int networkRTTLevel = PortraitNetworkScore.getInstance().getNetworkRTTLevel();
            int networkRTTMS = PortraitNetworkScore.getInstance().getNetworkRTTMS();
            int logValueLong = videoEventBase.mCurrentConfigBitrate;
            int size = videoEventOnePlay.mCatowerRttList.size();
            String netType = VideoEventBase.getNetType();
            String signalStrength = VideoEventBase.getSignalStrength();
            String str = videoEventBase.mCurQuality;
            if (logValueLong < 0) {
                logValueLong = (int) VideoEventLoggerV2.this.mDataSource.getLogValueLong(75);
            }
            if (videoEventOnePlay.mCatowerRttList.isEmpty()) {
                videoEventOnePlay.mCatowerRttList.addAll(portraitData.getRttHistoryData(0));
            }
            if (videoEventOnePlay.mCatowerRttMsList.isEmpty()) {
                videoEventOnePlay.mCatowerRttMsList.addAll(portraitData.getRttMsHistoryData(0));
            }
            if (videoEventOnePlay.mMdlMultiSpeedList.isEmpty()) {
                videoEventOnePlay.mMdlMultiSpeedList.addAll(portraitData.getNetSpeedHistoryData(0));
            }
            if (size >= VideoEventLoggerV2.this.mNetLevelMaxCount && size > 0) {
                videoEventOnePlay.mCatowerRttList.remove(0);
            }
            videoEventOnePlay.mCatowerRttList.add(Integer.valueOf(networkRTTLevel));
            int size2 = videoEventOnePlay.mCatowerRttMsList.size();
            if (size2 >= VideoEventLoggerV2.this.mNetLevelMaxCount && size2 > 0) {
                videoEventOnePlay.mCatowerRttMsList.remove(0);
            }
            videoEventOnePlay.mCatowerRttMsList.add(Integer.valueOf(networkRTTMS));
            synchronized (VideoEventLoggerV2.TAG) {
                try {
                    f5 = VideoEventLoggerV2.this.mMDLDownloadTime > 0 ? ((VideoEventLoggerV2.this.mMDLDownloadSize * 8) * 1000.0f) / VideoEventLoggerV2.this.mMDLDownloadTime : -1.0f;
                    VideoEventLoggerV2.this.mMDLDownloadTime = 0L;
                    VideoEventLoggerV2.this.mMDLDownloadSize = 0L;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f5 > 0.0f || !VideoEventLoggerV2.this.mNetSpeedForAudio) {
                int size3 = videoEventOnePlay.mMdlMultiSpeedList.size();
                if (size3 >= VideoEventLoggerV2.this.mNetLevelMaxCount && size3 > 0) {
                    videoEventOnePlay.mMdlMultiSpeedList.remove(0);
                }
                videoEventOnePlay.mMdlMultiSpeedList.add(Float.valueOf(f5));
            }
            portraitData.setNetSpeed(f5);
            if (logValueLong > 0) {
                addIfChanged(videoEventOnePlay.mBitrateList, videoEventOnePlay.mNetQualityIndex, Integer.valueOf(logValueLong));
            }
            if (!TextUtils.isEmpty(str)) {
                addIfChanged(videoEventOnePlay.mQualityList, videoEventOnePlay.mNetQualityIndex, str);
            }
            if (!TextUtils.isEmpty(netType)) {
                addIfChanged(videoEventOnePlay.mNetworkTypeList, videoEventOnePlay.mNetQualityIndex, netType);
            }
            if (!TextUtils.isEmpty(signalStrength)) {
                addIfChanged(videoEventOnePlay.mSignalStrengthList, videoEventOnePlay.mNetQualityIndex, signalStrength);
            }
            int size4 = videoEventOnePlay.mCurrentList.size();
            if (size4 >= VideoEventLoggerV2.this.mNetLevelMaxCount && size4 > 0) {
                videoEventOnePlay.mCurrentList.remove(0);
            }
            float batteryCurrent = VideoEventLoggerV2.this.mEventBase.getBatteryCurrent();
            if (batteryCurrent != -1.0f) {
                videoEventOnePlay.mCurrentList.add(Float.valueOf(batteryCurrent));
            }
            videoEventOnePlay.mNetQualityIndex++;
        }
    }

    public static class StatisticDataRunnable implements Runnable {
        private final WeakReference<VideoEventOnePlay> rEvent;
        private final WeakReference<VideoEventBase> rEventBase;

        public StatisticDataRunnable(VideoEventOnePlay videoEventOnePlay, VideoEventBase videoEventBase) {
            this.rEvent = new WeakReference<>(videoEventOnePlay);
            this.rEventBase = new WeakReference<>(videoEventBase);
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceMonitorUtils.CPUInfo currentCPUInfo;
            VideoEventOnePlay videoEventOnePlay = this.rEvent.get();
            VideoEventBase videoEventBase = this.rEventBase.get();
            if (videoEventOnePlay == null || videoEventBase == null || (currentCPUInfo = videoEventBase.getCurrentCPUInfo()) == null) {
                return;
            }
            double d9 = currentCPUInfo.cpuAppRate;
            if (d9 <= 0.0d) {
                d9 = 1.401298464324817E-45d;
            }
            videoEventOnePlay.mCpuRateBegin = d9;
            double d10 = currentCPUInfo.cpuAppSpeed;
            videoEventOnePlay.mCpuSpeedBegin = d10 > 0.0d ? d10 : 1.401298464324817E-45d;
        }
    }

    public VideoEventLoggerV2(Context context, EventLoggerSource eventLoggerSource, HeadsetStateMonitor headsetStateMonitor) {
        this.mFetchComplete = false;
        this.mSetSurfaceTimeList = null;
        this.mDataSource = eventLoggerSource;
        this.mEventBase = new VideoEventBase(eventLoggerSource, this.mUploadLogEnabled, context);
        VideoEventOneOpera videoEventOneOpera = new VideoEventOneOpera(this.mEventBase);
        this.mEventOneOpera = videoEventOneOpera;
        this.mEventOneEvent = new VideoEventOneEvent(this.mEventBase, videoEventOneOpera);
        this.mEventSample = new VideoEventSampleRecord(this.mEventBase);
        this.mEventOneOutSync = new VideoEventOneOutSync(this.mEventBase);
        this.mEventOneNoRender = new VideoEventOneNoRender(this.mEventBase);
        this.mEventAbrSwitch = new VideoEventAbrEvent(this.mEventBase);
        this.mEventSaver = EventSaver.getInstance(context);
        this.mFeatureConfigs = new FeatureConfigs();
        this.mRetryFetchErrorInfo = new ArrayList();
        this.mMDLRetryInfo = new ArrayList<>();
        this.mFirstDNSErrorInfo = new ArrayList();
        this.mErrorInfo = new ArrayList();
        this.mVUArray = new ArrayList();
        this.mLeave = true;
        this.mFetchComplete = false;
        this.mContext = context;
        this.mHeadsetStateMonitor = headsetStateMonitor;
        this.mHeadsetStateHistory = new HeadsetStateHistory(headsetStateMonitor);
        this.mSrMonitor = new SuperResolutionMonitor();
        this.mFilterMonitor = new VideoFilterMonitor();
        this.mBrightMonitor = new BrightnessMonitor(this.mContext);
        this.mViewSizeMonitor = new ViewSizeMonitor();
        this.mSetSurfaceTimeList = new ArrayList<>();
        this.mLabelUsage = new LabelUsage();
        this.mVegaCollector = new VegaCollector();
        this.mVRTracker = new VRTracker();
    }

    private void _accumulateVPS() {
        Map<String, Long> mapBytesInfo;
        EventLoggerSource eventLoggerSource = this.mDataSource;
        if (eventLoggerSource == null || (mapBytesInfo = eventLoggerSource.bytesInfo()) == null) {
            return;
        }
        long jSafelyUnbox = TTHelper.safelyUnbox(mapBytesInfo.get("vps"));
        long jSafelyUnbox2 = TTHelper.safelyUnbox(mapBytesInfo.get("vds"));
        this.mAccumVPS += jSafelyUnbox;
        this.mAccumVDS += jSafelyUnbox2;
        StringBuilder sb2 = new StringBuilder("_accumulateVPS accumVPS:");
        sb2.append(this.mAccumVPS);
        sb2.append(", accumVDS:");
        sb2.append(this.mAccumVDS);
        AbstractC4549a.p(sb2, ", vps:", jSafelyUnbox, ", vds:");
        sb2.append(jSafelyUnbox2);
        TTVideoEngineLog.i(TAG, sb2.toString());
    }

    private void _checkFirstFrameTimes() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.dnsT <= 0) {
            videoEventOnePlay.dnsModule = 1;
            videoEventOnePlay.dnsT = this.mDataSource.getLogValueLong(7);
        }
        if (this.mEvent.tranConnectT <= 0) {
            long logValueLong = this.mDataSource.getLogValueLong(10);
            if (logValueLong > this.ps_t) {
                this.mEvent.tranConnectT = logValueLong;
            }
        }
        if (this.mEvent.tranFirstPacketT <= 0) {
            long logValueLong2 = this.mDataSource.getLogValueLong(11);
            if (logValueLong2 > this.ps_t) {
                this.mEvent.tranFirstPacketT = logValueLong2;
            }
        }
        VideoEventOnePlay videoEventOnePlay2 = this.mEvent;
        if (videoEventOnePlay2.audioDnsT <= 0) {
            videoEventOnePlay2.audioDnsT = this.mDataSource.getLogValueLong(51);
        }
        if (this.mEvent.audioTranConnectT <= 0) {
            long logValueLong3 = this.mDataSource.getLogValueLong(52);
            if (logValueLong3 > this.ps_t) {
                this.mEvent.audioTranConnectT = logValueLong3;
            }
        }
        if (this.mEvent.audioTranFirstPacketT <= 0) {
            long logValueLong4 = this.mDataSource.getLogValueLong(53);
            if (logValueLong4 > this.ps_t) {
                this.mEvent.audioTranFirstPacketT = logValueLong4;
            }
        }
        VideoEventOnePlay videoEventOnePlay3 = this.mEvent;
        if (videoEventOnePlay3.receiveFirstVideoFrameT <= 0) {
            videoEventOnePlay3.receiveFirstVideoFrameT = this.mDataSource.getLogValueLong(12);
        }
        VideoEventOnePlay videoEventOnePlay4 = this.mEvent;
        if (videoEventOnePlay4.receiveFirstAudioFrameT <= 0) {
            videoEventOnePlay4.receiveFirstAudioFrameT = this.mDataSource.getLogValueLong(13);
        }
        VideoEventOnePlay videoEventOnePlay5 = this.mEvent;
        if (videoEventOnePlay5.decodeFirstVideoFrameT <= 0) {
            videoEventOnePlay5.decodeFirstVideoFrameT = this.mDataSource.getLogValueLong(14);
        }
        VideoEventOnePlay videoEventOnePlay6 = this.mEvent;
        if (videoEventOnePlay6.decodeFirstAudioFrameT <= 0) {
            videoEventOnePlay6.decodeFirstAudioFrameT = this.mDataSource.getLogValueLong(15);
        }
        VideoEventOnePlay videoEventOnePlay7 = this.mEvent;
        if (videoEventOnePlay7.videoDeviceStartTime <= 0) {
            videoEventOnePlay7.videoDeviceStartTime = this.mDataSource.getLogValueLong(17);
        }
        VideoEventOnePlay videoEventOnePlay8 = this.mEvent;
        if (videoEventOnePlay8.audioDeviceStartTime <= 0) {
            videoEventOnePlay8.audioDeviceStartTime = this.mDataSource.getLogValueLong(16);
        }
        VideoEventOnePlay videoEventOnePlay9 = this.mEvent;
        if (videoEventOnePlay9.videoDeviceOpenedTime <= 0) {
            videoEventOnePlay9.videoDeviceOpenedTime = this.mDataSource.getLogValueLong(19);
        }
        VideoEventOnePlay videoEventOnePlay10 = this.mEvent;
        if (videoEventOnePlay10.audioDeviceOpenedTime <= 0) {
            videoEventOnePlay10.audioDeviceOpenedTime = this.mDataSource.getLogValueLong(18);
        }
        VideoEventOnePlay videoEventOnePlay11 = this.mEvent;
        if (videoEventOnePlay11.playPreparedT <= 0) {
            videoEventOnePlay11.playPreparedT = this.mDataSource.getLogValueLong(38);
        }
        VideoEventOnePlay videoEventOnePlay12 = this.mEvent;
        if (videoEventOnePlay12.playStartedT <= 0) {
            videoEventOnePlay12.playStartedT = this.mDataSource.getLogValueLong(39);
        }
        VideoEventOnePlay videoEventOnePlay13 = this.mEvent;
        if (videoEventOnePlay13.v_http_open_t <= 0) {
            videoEventOnePlay13.v_http_open_t = this.mDataSource.getLogValueLong(115);
        }
        VideoEventOnePlay videoEventOnePlay14 = this.mEvent;
        if (videoEventOnePlay14.a_http_open_t <= 0) {
            videoEventOnePlay14.a_http_open_t = this.mDataSource.getLogValueLong(116);
        }
        VideoEventOnePlay videoEventOnePlay15 = this.mEvent;
        if (videoEventOnePlay15.v_tran_open_t <= 0) {
            videoEventOnePlay15.v_tran_open_t = this.mDataSource.getLogValueLong(117);
        }
        VideoEventOnePlay videoEventOnePlay16 = this.mEvent;
        if (videoEventOnePlay16.a_tran_open_t <= 0) {
            videoEventOnePlay16.a_tran_open_t = this.mDataSource.getLogValueLong(118);
        }
        VideoEventOnePlay videoEventOnePlay17 = this.mEvent;
        if (videoEventOnePlay17.v_sock_create_t <= 0) {
            videoEventOnePlay17.v_sock_create_t = this.mDataSource.getLogValueLong(119);
        }
        VideoEventOnePlay videoEventOnePlay18 = this.mEvent;
        if (videoEventOnePlay18.a_sock_create_t <= 0) {
            videoEventOnePlay18.a_sock_create_t = this.mDataSource.getLogValueLong(120);
        }
    }

    private void _clear() {
        this.mRetryFetchErrorInfo = new ArrayList();
        this.mMDLRetryInfo = new ArrayList<>();
        this.mFirstDNSErrorInfo = new ArrayList();
        this.mErrorInfo = new ArrayList();
        this.mEventOneNoRender.reset();
        this.mState = 0;
        this.mBlockBeginT = -2147483648L;
        this.mAccumVPS = 0L;
        this.mAccumVDS = 0L;
        this.mBitrate = -2147483648L;
        this.mAudioBitrate = -2147483648L;
        this.mLeave = true;
        this.mCurBufferCount = 0;
        this.mNetBufferIndex = 0;
        this.mCurDecoderBufferCount = 0;
        this.mBreakCount = 0;
        this.mCurDecoderBufferAccuT = 0L;
        this.mLoopCount = 0;
        this.mLooping = false;
        this.mSwitchResolutionCount = 0;
        this.mSeekCount = 0;
        this.mSeekBeginT = -2147483648L;
        this.prepare_before_play_t = -2147483648L;
        this.ps_t = -2147483648L;
        this.setds_t = -2147483648L;
        this.mRadioMode = Integer.MIN_VALUE;
        this.mAudioStreamDisabled = false;
        this.mVideoStreamDisabled = false;
        this.mIsReplay = Integer.MIN_VALUE;
        this.mSurfaceCode = null;
        this.mSurfaceSetTime = -2147483648L;
        this.mPlayList = new ArrayList<>();
        this.mPauseList = new ArrayList<>();
        this.mResolutionList = new ArrayList<>();
        this.mPlaySpeedList = new ArrayList<>();
        this.mRadiomodeList = new ArrayList<>();
        this.mLoopList = new ArrayList<>();
        this.mErrorList = new ArrayList<>();
        this.mPowerList = new ArrayList<>();
        this.mChargingList = new ArrayList<>();
        this.mAVBadInterlacedList = new ArrayList<>();
        this.mCurError = null;
        this.mRetryStartT = -2147483648L;
        this.mRetryStrategy = -1;
        this.mCustomClickT = -2147483648L;
        this.mCustomGetVideoModelT = -2147483648L;
        this.mCustomInitEngineT = -2147483648L;
        this.mCustomPlayEngineT = -2147483648L;
        this.mAVOutSyncing = false;
        this.mEnableSub = Integer.MIN_VALUE;
        this.mEnableOptSubLoad = Integer.MIN_VALUE;
        this.mEnableSubThread = Integer.MIN_VALUE;
        this.mEnableMask = Integer.MIN_VALUE;
        this.mEnableMaskThread = Integer.MIN_VALUE;
        this.mMaskURL = null;
        this.mSubReqURL = null;
        this.mSubError = null;
        this.mSubIdsCount = Integer.MIN_VALUE;
        this.mSubLanSwitchCount = 0;
        this.mMaskErrc = Integer.MIN_VALUE;
        this.mFeatureConfigs.mHDRType = 0;
        this.mFeatureConfigs.mEnableABRStartup = 0;
        this.mFeatureConfigs.mEnableThreadPriority = 0;
        this.mSrMonitor = new SuperResolutionMonitor();
        this.mFilterMonitor = new VideoFilterMonitor();
        this.mBrightMonitor.stop();
        this.mBrightMonitor = new BrightnessMonitor(this.mContext);
        this.mViewSizeMonitor.reset();
        this.mFeatures.clear();
        this.mHeadsetStateHistory.reset();
        this.mFeatureConfigs.mEnableGearStrategy = 0;
        this.mFeatureConfigs.mEnableSRStrategy = 0;
        this.mFromEnginePool = "after clear V2";
        this.mCorePoolSizeUpperLimit = Integer.MIN_VALUE;
        this.mCorepoolSizeBeforeGetEngine = Integer.MIN_VALUE;
        this.mCountOfEngineInUse = Integer.MIN_VALUE;
        this.mVrDistanceList = new ArrayList<>();
        this.mVrFrameRate = Float.MIN_VALUE;
        this.mVrScreenRefreshRate = Integer.MIN_VALUE;
        this.mVrHeadMovementDelay = -2147483648L;
        this.mSetSurfaceBeginT = -2147483648L;
        this.mSetSurfaceType = null;
        this.mSetSurfaceTimeList = new ArrayList<>();
        this.mPlayerSurfaceCode = null;
        this.mMaskFileSize = -2147483648L;
        this.mMaskDelayLoading = Integer.MIN_VALUE;
        this.mMaskFileHash = "";
        this.mMaskRangeOpt = Integer.MIN_VALUE;
        this.mMaskEnableDataloader = Integer.MIN_VALUE;
        this.mTrEffectList = new ArrayList<>();
        this.mTrPerEffectAverageTime = "";
        this.mTrEffectErrorCode = "";
        this.mOttPluginVersion = Integer.MIN_VALUE;
        this.mCompanyID = "";
        this.mVRTracker = new VRTracker();
    }

    private void _getCastInfo() {
        HashMap<String, Object> map = this.mCastObject;
        if (map != null) {
            if (map.containsKey(IVideoEventLogger.CAST_INFO_IS_CAST_LIVE)) {
                this.mEvent.mCastinfoIsCastLive = ((Integer) this.mCastObject.get(IVideoEventLogger.CAST_INFO_IS_CAST_LIVE)).intValue();
            }
            if (this.mCastObject.containsKey(IVideoEventLogger.CAST_INFO_SOURCE_APP_ID)) {
                this.mEvent.mCastinfoSourceAppId = ((Integer) this.mCastObject.get(IVideoEventLogger.CAST_INFO_SOURCE_APP_ID)).intValue();
            }
            if (this.mCastObject.containsKey(IVideoEventLogger.CAST_INFO_SCENE_ID)) {
                this.mEvent.mCastinfoSceneId = ((Integer) this.mCastObject.get(IVideoEventLogger.CAST_INFO_SCENE_ID)).intValue();
            }
            if (this.mCastObject.containsKey(IVideoEventLogger.CAST_INFO_PROTOCAL)) {
                this.mEvent.mCastinfoProtocal = (String) this.mCastObject.get(IVideoEventLogger.CAST_INFO_PROTOCAL);
            }
            StringBuilder sb2 = new StringBuilder("get CastInfo, castLive:");
            sb2.append(this.mEvent.mCastinfoIsCastLive);
            sb2.append(", sourceAppId:");
            sb2.append(this.mEvent.mCastinfoSourceAppId);
            sb2.append(", sceneId:");
            sb2.append(this.mEvent.mCastinfoSceneId);
            sb2.append(", protocal:");
            e.w(sb2, this.mEvent.mCastinfoProtocal, TAG);
        }
    }

    private Map _getFirstFrameSplitInfo() {
        HashMap map = new HashMap(7);
        map.put("format_open_input", Long.valueOf(this.mEvent.demuxer_create_t));
        map.put("tran_connect", Long.valueOf(this.mEvent.tranConnectT));
        map.put("http_response", Long.valueOf(this.mEvent.httpResponseT));
        map.put("receive_first_video_frame", Long.valueOf(this.mEvent.receiveFirstVideoFrameT));
        map.put("decode_first_video_frame", Long.valueOf(this.mEvent.decodeFirstVideoFrameT));
        map.put("render_first_video_frame", Long.valueOf(this.mEvent.v_render_f_t));
        map.put("prepared", Long.valueOf(this.mEvent.player_prepared_time));
        return map;
    }

    private void _getMaskEvents() {
        if (!TTVideoEngine.sBuryDataOptimize || this.mEnableMask <= 0) {
            HashMap map = new HashMap(11);
            LoggerUtils.putToMap((Map) map, "mask_open_ts", this.mEvent.mask_open_t);
            LoggerUtils.putToMap((Map) map, "mask_opened_ts", this.mEvent.mask_opened_t);
            LoggerUtils.putToMap((Map) map, "mask_errc", this.mMaskErrc);
            LoggerUtils.putToMap((Map) map, "mask_enable", this.mEnableMask);
            LoggerUtils.putToMap((Map) map, IVideoEventLogger.FEATURE_KEY_MASK_THREAD, this.mEnableMaskThread);
            LoggerUtils.putToMap(map, "mask_url", this.mMaskURL);
            LoggerUtils.putToMap((Map) map, "mask_range_opt", this.mMaskRangeOpt);
            LoggerUtils.putToMap((Map) map, "mask_enable_mdl", this.mMaskEnableDataloader);
            LoggerUtils.putToMap((Map) map, IVideoEventLogger.FEATURE_KEY_MASK_DELAY_LOADING, this.mMaskDelayLoading);
            LoggerUtils.putToMap(map, "mask_file_hash", this.mMaskFileHash);
            LoggerUtils.putToMap((Map) map, "mask_file_size", this.mMaskFileSize);
            this.mEvent.maskEvents = map;
            return;
        }
        HashMap map2 = new HashMap(9);
        LoggerUtils.putToMap((Map) map2, "mask_enable", this.mEnableMask);
        LoggerUtils.putToMap((Map) map2, IVideoEventLogger.FEATURE_KEY_MASK_THREAD, this.mEnableMaskThread);
        LoggerUtils.putToMap((Map) map2, "mask_range_opt", this.mMaskRangeOpt);
        LoggerUtils.putToMap((Map) map2, "mask_enable_mdl", this.mMaskEnableDataloader);
        LoggerUtils.putToMap((Map) map2, IVideoEventLogger.FEATURE_KEY_MASK_DELAY_LOADING, this.mMaskDelayLoading);
        LoggerUtils.putToMap((Map) map2, "mask_file_size", this.mMaskFileSize);
        int i7 = this.mMaskErrc;
        if (i7 < 0) {
            LoggerUtils.putToMap((Map) map2, "mask_errc", i7);
            LoggerUtils.putToMap(map2, "mask_url", this.mMaskURL);
            LoggerUtils.putToMap(map2, "mask_file_hash", this.mMaskFileHash);
        }
        this.mEvent.maskEvents = map2;
    }

    private void _getSubEvents() {
        if (TTVideoEngine.sBuryDataOptimize && this.mEnableSub > 0) {
            HashMap map = new HashMap(5);
            LoggerUtils.putToMap((Map) map, "sub_enable", this.mEnableSub);
            LoggerUtils.putToMap((Map) map, "sub_enable_opt_load", this.mEnableOptSubLoad);
            LoggerUtils.putToMap((Map) map, IVideoEventLogger.FEATURE_KEY_SUB_THREAD, this.mEnableSubThread);
            if (!TextUtils.isEmpty(this.mSubError)) {
                LoggerUtils.putToMap(map, "sub_error", this.mSubError);
                LoggerUtils.putToMap(map, "sub_req_url", this.mSubReqURL);
            }
            this.mEvent.subEvents = map;
            return;
        }
        HashMap map2 = new HashMap(9);
        LoggerUtils.putToMap((Map) map2, "sub_langs_c", this.mSubIdsCount);
        LoggerUtils.putToMap((Map) map2, "sub_req_fin_ts", this.mEvent.sub_req_finish_t);
        LoggerUtils.putToMap((Map) map2, "sub_load_fin_ts", this.mEvent.sub_load_finish_t);
        LoggerUtils.putToMap((Map) map2, "sub_switch_c", this.mSubLanSwitchCount);
        LoggerUtils.putToMap(map2, "sub_error", this.mSubError);
        LoggerUtils.putToMap(map2, "sub_req_url", this.mSubReqURL);
        LoggerUtils.putToMap((Map) map2, "sub_enable", this.mEnableSub);
        LoggerUtils.putToMap((Map) map2, "sub_enable_opt_load", this.mEnableOptSubLoad);
        LoggerUtils.putToMap((Map) map2, IVideoEventLogger.FEATURE_KEY_SUB_THREAD, this.mEnableSubThread);
        this.mEvent.subEvents = map2;
    }

    private void _parseUrlLogID() {
        String strDecode;
        if (!TextUtils.isEmpty(this.mInitialURL)) {
            strDecode = this.mInitialURL;
        } else if (!TextUtils.isEmpty(this.mProxyUrl)) {
            strDecode = this.mProxyUrl;
        } else if (TextUtils.isEmpty(this.mAudioInitURL)) {
            return;
        } else {
            strDecode = this.mAudioInitURL;
        }
        try {
            strDecode = URLDecoder.decode(strDecode, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            TTVideoEngineLog.e(TAG, "exception:" + e2.toString());
        } catch (IllegalArgumentException e10) {
            TTVideoEngineLog.e(TAG, "exception:" + e10.toString());
        }
        int iIndexOf = strDecode.indexOf("&l=");
        if (iIndexOf > 0) {
            int iIndexOf2 = strDecode.indexOf("&", iIndexOf + 1);
            this.mEvent.log_id = iIndexOf2 > 0 ? strDecode.substring(iIndexOf + 3, iIndexOf2) : strDecode.substring(iIndexOf + 3);
        }
    }

    private void _sendEvent() {
        if (this.mEvent == null) {
            return;
        }
        TTVideoEngineLog.i(TAG, "sendEvent pt_new:" + this.mEvent.pt_new + ", mEvent:" + this.mEvent + ", eventBase:" + this.mEventBase);
        if (this.mEvent.pt_new > 0 || this.ps_t > 0) {
            updateEventData();
            EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(this.mContext, this.mEvent, this, this.mEventBase, this.mNetworkQualityAlgorithm, this.mEventSaver));
            contentReporterStartTaskIfNeeded();
            _clear();
        }
    }

    private void _setDefaultExitReason(int i7) {
        if (i7 == 6 || i7 == 0) {
            this.mLeaveReason = VideoEventOnePlay.EXIT_CODE_BEFORE_DNS_PARSED;
            return;
        }
        if (i7 == 1 || i7 == 4 || i7 == 2 || i7 == 3 || i7 == 7) {
            this.mLeaveReason = -1004;
        } else if (i7 == 5) {
            this.mLeaveReason = -1002;
        }
    }

    private void _updateFeatures() {
        TreeMap treeMap = new TreeMap();
        treeMap.putAll(sFeatures);
        treeMap.putAll(this.mFeatures);
        int i7 = this.mEventBase.mVideoHW;
        if (i7 != 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_VIDEO_HW, Integer.valueOf(i7));
        }
        int i9 = this.mEventBase.mAudioHwUser;
        if (i9 != 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_AUDIO_HW, Integer.valueOf(i9));
        }
        int i10 = this.mAsyncInit;
        if (i10 > 0) {
            treeMap.put("async_init", Integer.valueOf(i10));
        }
        int i11 = this.mUseCodecPool;
        if (i11 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_CODEC_POOL, Integer.valueOf(i11));
        }
        if (this.mEventBase.codec_type.equals("h265")) {
            treeMap.put("h265", 1);
        } else if (this.mEventBase.codec_type.equals("h266")) {
            treeMap.put("h266", 1);
        }
        int i12 = this.mNetworkTimeout;
        if (i12 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_NETWORK_TIMEOUT, Integer.valueOf(i12));
        }
        int i13 = this.mBufferTimeout;
        if (i13 > 0) {
            treeMap.put("buffer_timeout", Integer.valueOf(i13));
        }
        if (this.mFeatureConfigs.mEnableBufferDirectly > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_BUFFER_DIRECTLY, Integer.valueOf(this.mFeatureConfigs.mEnableBufferDirectly));
        }
        if (this.mFeatureConfigs.mFirstBufEndMs > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_FIRST_BUFFER_END_MS, Integer.valueOf(this.mFeatureConfigs.mFirstBufEndMs));
        }
        int i14 = this.mEvent.textureRender;
        if (i14 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_OES_TEXTURE, Integer.valueOf(i14));
        }
        int i15 = this.mEnableNNSR;
        if (i15 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_SR, Integer.valueOf(i15));
        }
        if (this.mFeatureConfigs.mEnableVolumeBalance > 0) {
            if (this.mFeatureConfigs.mAEType == 0) {
                treeMap.put("volume_balance", 1);
            } else if (this.mFeatureConfigs.mAEType == 1) {
                treeMap.put(IVideoEventLogger.FEATURE_KEY_VOLUME_BALANCEV2, 1);
            } else if (this.mFeatureConfigs.mAEType == 4) {
                treeMap.put(IVideoEventLogger.FEATURE_KEY_VOLUME_BALANCE_TOB, 1);
            }
        }
        int i16 = this.mEnableBash;
        if (i16 > 0) {
            treeMap.put("bash", Integer.valueOf(i16));
        }
        int i17 = this.mEventBase.is_enable_abr;
        if (i17 > 0) {
            treeMap.put("abr", Integer.valueOf(i17));
        }
        if (this.mFeatureConfigs.mEnableEngineLooper > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_ENGINE_LOOPER, Integer.valueOf(this.mFeatureConfigs.mEnableEngineLooper));
        }
        if (this.mFeatureConfigs.mEnableAutoRange > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_AUTO_RANGE, Integer.valueOf(this.mFeatureConfigs.mEnableAutoRange));
        }
        if (this.mFeatureConfigs.mEnableHwDropNonRef > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HW_DROP, Integer.valueOf(this.mFeatureConfigs.mEnableHwDropNonRef));
        }
        if (this.mFeatureConfigs.mEnableHttps > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HTTPS, Integer.valueOf(this.mFeatureConfigs.mEnableHttps));
        }
        int i18 = this.mEvent.checkHijack;
        if (i18 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HIJACK, Integer.valueOf(i18));
        }
        int i19 = this.mEvent.hijackRetry;
        if (i19 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HIJACK_RETRY, Integer.valueOf(i19));
        }
        if (this.mFeatureConfigs.mEnableFallbackApi > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_FALLBACK_API, Integer.valueOf(this.mFeatureConfigs.mEnableFallbackApi));
        }
        if (this.mFeatureConfigs.mEnableAsyncPosition > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_ASYNC_POSITION, Integer.valueOf(this.mFeatureConfigs.mEnableAsyncPosition));
        }
        int i20 = this.mEventBase.mReuseSocket;
        if (i20 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_SOCKET_REUSE, Integer.valueOf(i20));
        }
        int i21 = this.mEventBase.mEnableMDL;
        if (i21 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_TYPE, Integer.valueOf(i21));
        }
        if (this.mFeatureConfigs.mEnableLoadControl > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_ENABLE_LOAD_CONTROL, Integer.valueOf(this.mFeatureConfigs.mEnableLoadControl));
        }
        if (this.mFeatureConfigs.mRenderType == 5) {
            if (this.mEventBase.mVideoHW == 0) {
                treeMap.put("render_type", 5);
            } else {
                treeMap.put("render_type", 3);
            }
        } else if (this.mFeatureConfigs.mRenderType >= 0) {
            treeMap.put("render_type", Integer.valueOf(this.mFeatureConfigs.mRenderType));
        }
        treeMap.put(IVideoEventLogger.FEATURE_KEY_IMAGE_SCALE, Integer.valueOf(this.mFeatureConfigs.mImageScaleType));
        int i22 = this.mMediaCodecRender;
        if (i22 >= 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MC_RENDER, Integer.valueOf(i22));
        }
        if (this.mFeatureConfigs.mAudioRenderType >= 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_AUDIO_RENDER_TYPE, Integer.valueOf(this.mFeatureConfigs.mAudioRenderType));
        }
        if (this.mFeatureConfigs.mSkipFindStreamInfo > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_SKIP_FIND_STREAM_INFO, Integer.valueOf(this.mFeatureConfigs.mSkipFindStreamInfo));
        }
        if (this.mFeatureConfigs.mEnableAsyncPrepare > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_ENABLE_ASYNC_PREPARE, Integer.valueOf(this.mFeatureConfigs.mEnableAsyncPrepare));
        }
        if (this.mFeatureConfigs.mCodecFrcLevel > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_CODEC_FRC_LEVEL, Integer.valueOf(this.mFeatureConfigs.mCodecFrcLevel));
        }
        if (this.mFeatureConfigs.mEnableLazySeek > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_LAZY_SEEK, Integer.valueOf(this.mFeatureConfigs.mEnableLazySeek));
        }
        if (this.mFeatureConfigs.mKeepFormatThreadAlive > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_KEEP_FORMAT_THREAD_ALIVE, Integer.valueOf(this.mFeatureConfigs.mKeepFormatThreadAlive));
        }
        int i23 = this.mEvent.isDisableShortSeek;
        if (i23 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_DISABLE_SHORT_SEEK, Integer.valueOf(i23));
        }
        int i24 = this.mEvent.isPreferNearestSample;
        if (i24 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MOV_PREFER_NEAR_SAMPLE, Integer.valueOf(i24));
        }
        int i25 = this.mEnableSubThread;
        if (i25 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_SUB_THREAD, Integer.valueOf(i25));
        }
        int i26 = this.mEnableMaskThread;
        if (i26 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MASK_THREAD, Integer.valueOf(i26));
        }
        if ((this.mFeatureConfigs.mHDRType & 1) == 1) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HDR_PQ, 1);
        }
        if ((this.mFeatureConfigs.mHDRType & 2) == 2) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HDR_HLG, 1);
        }
        if (this.mFeatureConfigs.mEnableABRStartup > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_ABR_STARTUP, 1);
        }
        if (this.mFeatureConfigs.mEnableGearStrategy > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_GEAR_STRATEGY, Integer.valueOf(this.mFeatureConfigs.mEnableGearStrategy));
        }
        if (this.mFeatureConfigs.mEnableSRStrategy > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_SR_STRATEGY, Integer.valueOf(this.mFeatureConfigs.mEnableSRStrategy));
        }
        if (this.mFeatureConfigs.mEnableThreadPriority > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_THREAD_PRIORITY, 1);
        }
        if (this.mFeatureConfigs.mEnableSmoothClock > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_SMOOTH_CLOCK, 1);
        }
        if (this.mFeatureConfigs.mDisableSplitVoice > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_DISABLE_SPLIT_VOICE, 1);
        }
        if (this.mEventBase.mVideoHW == 0 && this.mFeatureConfigs.mEnableNativeYV12 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_NATIVE_YV12_RENDER, 1);
        }
        if (this.mEvent.mAudioCodecProfile == 28) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_HEAACV2, 1);
        }
        if (this.mFeatureConfigs.mEnableStrategyCenter > 0) {
            treeMap.put("strategy_center", 1);
        } else {
            treeMap.put("strategy_center", 0);
        }
        if (this.mFeatureConfigs.mEnableOutletDropLimit >= 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_ENABLE_OUTLET_DROP_LIMIT, Integer.valueOf(this.mFeatureConfigs.mEnableOutletDropLimit));
        }
        int intValue = DataLoaderHelper.getDataLoader().getIntValue(8);
        if (intValue > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_SOCKET_REUSE, Integer.valueOf(intValue));
        }
        int intValue2 = DataLoaderHelper.getDataLoader().getIntValue(1001);
        if (intValue2 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_PRE_CONNECT, Integer.valueOf(intValue2));
        }
        if (DataLoaderHelper.getDataLoader().getIntValue(7) > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_ENABLE_EXTERN_DNS, 1);
            if (TextUtils.equals(this.mEventBase.mDNSType, IVideoEventLogger.LOGGER_DNS_TYPE_HTTP_OWN) || TextUtils.equals(this.mEventBase.mDNSType, IVideoEventLogger.LOGGER_DNS_TYPE_HTTP_GOOGLE) || TextUtils.equals(this.mEventBase.mDNSType, IVideoEventLogger.LOGGER_DNS_TYPE_CUSTOM_INNER_BYTEDANCE_HTTPDNS)) {
                treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_HTTPDNS, 1);
            }
        }
        int intValue3 = DataLoaderHelper.getDataLoader().getIntValue(114);
        if (intValue3 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_PREPARSE_DNS, Integer.valueOf(intValue3));
        }
        int intValue4 = DataLoaderHelper.getDataLoader().getIntValue(105);
        if (intValue4 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_DNS_REFRESH, Integer.valueOf(intValue4));
        }
        int intValue5 = DataLoaderHelper.getDataLoader().getIntValue(103);
        if (intValue5 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_DNS_PARALLEL_PARSE, Integer.valueOf(intValue5));
        }
        int intValue6 = DataLoaderHelper.getDataLoader().getIntValue(115);
        if (intValue6 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_BACKUP_IP, Integer.valueOf(intValue6));
        }
        int intValue7 = DataLoaderHelper.getDataLoader().getIntValue(101);
        if (intValue7 > 0) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_SESSION_REUSE, Integer.valueOf(intValue7));
        }
        int intValue8 = DataLoaderHelper.getDataLoader().getIntValue(100);
        if (intValue8 == 3) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_TLS_VERSION, Integer.valueOf(intValue8));
        }
        long longValue = DataLoaderHelper.getDataLoader().getLongValue(1152);
        String stringValue = DataLoaderHelper.getDataLoader().getStringValue(DataLoaderHelper.DATALOADER_KEY_STRING_IS_SOCKET_TRAIN_CENTER_CONFIG);
        if (longValue > 0 && !TextUtils.isEmpty(stringValue)) {
            treeMap.put(IVideoEventLogger.FEATURE_KEY_MDL_SOCKET_MONITOR, 1);
        }
        this.mEvent.mFeatures = treeMap;
    }

    private void _upload(int i7) {
        this.mEvent.leave_method = i7;
        TimerTask timerTask = this.mTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.mTimerTask = null;
        }
        PortraitNetworkScore.BitrateCalculationTask bitrateCalculationTask = this.mBitrateCalculationTask;
        if (bitrateCalculationTask != null) {
            bitrateCalculationTask.cancel();
            this.mBitrateCalculationTask = null;
        }
        if (this.mEnableSpeedReport) {
            this.mEventSample.stopRecord();
        }
        _sendEvent();
        this.mEvent = new VideoEventOnePlay();
        this.mEventSample.mEventBase = this.mEventBase;
        this.mEventOneEvent.reset();
        this.mEventOneOpera.reset();
        this.mEventOneOutSync.reset();
        this.mEventAbrSwitch.reset();
    }

    public static void addFeatureGlobal(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        sFeatures.put(str, obj);
        TTVideoEngineLog.d(TAG, "addFeatureGlobal, key:" + str + ", value:" + obj);
    }

    private void callbackNoRenderEnd(int i7) {
        HashMap map = new HashMap(2);
        map.put("type", Integer.valueOf(i7));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        EventLoggerSource eventLoggerSource = this.mDataSource;
        if (eventLoggerSource != null) {
            eventLoggerSource.onInfo(6, map);
        }
    }

    private void collectPowerStatistics() {
        int iIsPowerSaveMode;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase.mEnablePowerReport) {
            double cPURate = videoEventBase.getCPURate();
            double cPUSpeed = this.mEventBase.getCPUSpeed();
            if (cPURate <= 0.0d || cPUSpeed <= 0.0d) {
                EngineThreadPool.addExecuteTask(new StatisticDataRunnable(this.mEvent, this.mEventBase));
            } else {
                VideoEventOnePlay videoEventOnePlay = this.mEvent;
                videoEventOnePlay.mCpuRateBegin = cPURate;
                videoEventOnePlay.mCpuSpeedBegin = cPUSpeed;
            }
            HashMap<String, Object> chargingState = this.mEventBase.getChargingState();
            if (chargingState != null) {
                this.mPowerList.add((Integer) chargingState.get("power"));
                this.mChargingList.add((Integer) chargingState.get("isCharging"));
            }
        }
        if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 2L) || (iIsPowerSaveMode = DeviceMonitorUtils.isPowerSaveMode(this.mContext)) < 0) {
            return;
        }
        this.mEvent.mPowerSaveModeBegin = iIsPowerSaveMode;
    }

    private void contentReporterStartTaskIfNeeded() {
        if (sEnableContentDataReport && this.mUrlMatchCondition) {
            this.mUrlMatchCondition = false;
            this.mContentDataReporter.startTask(this.mEvent, this.mEventBase);
        }
    }

    private boolean enableReport(int i7) {
        return (i7 & this.mReportLevel) != 0;
    }

    private static int getAppBits() {
        return 64;
    }

    private static int getHostabiBits() {
        int appBits = getAppBits();
        int osBits = getOsBits();
        if (appBits == osBits) {
            return appBits;
        }
        TTVideoEngineLog.i(TAG, "appBits:" + appBits + " != osBits:" + osBits);
        return -1;
    }

    private static int getOsBits() {
        String property = System.getProperty("os.arch");
        return (property == null || !property.contains("64")) ? 32 : 64;
    }

    private int getScreenHeight() {
        if (BaseAppInfo.mScreenHeight <= 0) {
            BaseAppInfo.mScreenHeight = ScreenUtils.getRealScreenSize(this.mContext).y;
        }
        return BaseAppInfo.mScreenHeight;
    }

    private int getScreenWidth() {
        if (BaseAppInfo.mScreenWidth <= 0) {
            BaseAppInfo.mScreenWidth = ScreenUtils.getRealScreenSize(this.mContext).x;
        }
        return BaseAppInfo.mScreenWidth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveEvent$0() {
        updateTimeConsumingEventData(this.mContext, this.mEvent, this.mEventBase, this.mNetworkQualityAlgorithm);
        this.mEventSaver.save(this.mEvent, this.mEventBase);
    }

    private void updateEventData() {
        String str;
        String str2;
        EventLoggerSource eventLoggerSource = this.mDataSource;
        if (eventLoggerSource != null) {
            Map<String, Long> mapBytesInfo = eventLoggerSource.bytesInfo();
            if (mapBytesInfo != null) {
                long jLongValue = mapBytesInfo.get("vps").longValue();
                long jLongValue2 = mapBytesInfo.get("vds").longValue();
                long jLongValue3 = mapBytesInfo.get("single_vds").longValue();
                long jLongValue4 = mapBytesInfo.get("accu_vds").longValue();
                VideoEventOnePlay videoEventOnePlay = this.mEvent;
                str = "";
                videoEventOnePlay.vps = this.mAccumVPS + jLongValue;
                if (this.mLooping) {
                    videoEventOnePlay.vds = this.mAccumVDS + jLongValue3;
                } else {
                    videoEventOnePlay.vds = this.mAccumVDS + jLongValue2;
                }
                videoEventOnePlay.accu_vds = this.mAccumVDS + jLongValue4;
                StringBuilder sb2 = new StringBuilder("_sendEvent accumVDS:");
                sb2.append(this.mAccumVDS);
                AbstractC4549a.p(sb2, ", vds:", jLongValue2, ", single_vds:");
                sb2.append(jLongValue3);
                sb2.append(", mEvent.vds:");
                sb2.append(this.mEvent.vds);
                sb2.append(", accu_vds:");
                sb2.append(jLongValue4);
                TTVideoEngineLog.i(TAG, sb2.toString());
                EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorAddConsumeSize(this.mEvent.vps));
            } else {
                str = "";
            }
            this.mEvent.render_type = this.mDataSource.getLogValueStr(1);
            logMessage(this.mDataSource.getLogValueStr(2));
            this.mEvent.apiString = this.mDataSource.getLogValueStr(3);
            this.mEvent.netClient = this.mDataSource.getLogValueStr(4);
            this.mEvent.engineState = this.mDataSource.getLogValueInt(23);
            this.mEvent.isPreferNearestSample = this.mDataSource.getLogValueInt(34);
            this.mEvent.networkTimeout = this.mDataSource.getLogValueInt(35);
            this.mEvent.isDisableShortSeek = this.mDataSource.getLogValueInt(36);
            if (this.mEvent.internalIP == null) {
                String logValueStr = this.mDataSource.getLogValueStr(5);
                if (logValueStr == null) {
                    logValueStr = str;
                }
                this.mEvent.internalIP = logValueStr;
            }
            String logValueStr2 = this.mDataSource.getLogValueStr(33);
            if (!TextUtils.isEmpty(logValueStr2)) {
                this.mEvent.loaderType = logValueStr2;
            }
            _checkFirstFrameTimes();
            this.mEvent.core_volume = this.mDataSource.getLogValueInt(61);
            this.mEvent.mute = this.mDataSource.getLogValueInt(27);
            this.mEvent.apiverFinal = this.mDataSource.getLogValueInt(30);
            this.mEvent.chipBoardName = this.mDataSource.getLogValueStr(31);
            this.mEvent.chipHardwareName = this.mDataSource.getLogValueStr(32);
            this.mEvent.chipHardwareNameNew = this.mDataSource.getLogValueStr(111);
            if (this.mFeatureConfigs.mEnableVolumeBalance > 0) {
                if (this.mFeatureConfigs.mAEType == 0) {
                    this.mEvent.ae_type = 0;
                } else if (this.mFeatureConfigs.mAEType == 1) {
                    this.mEvent.ae_type = 1;
                }
            }
            if (!TTVideoEngine.sColdStartOptimize || sIsColdStart == 0) {
                this.mEvent.videoAudioGap = this.mDataSource.getLogValueLong(54);
                this.mEvent.moovPos = this.mDataSource.getLogValueLong(57);
                this.mEvent.mdatPos = this.mDataSource.getLogValueLong(58);
            }
            int logValueInt = this.mDataSource.getLogValueInt(100);
            if (logValueInt != 0) {
                this.mEvent.textureRenderErrorCode = logValueInt;
            }
            if (!TTVideoEngine.sBuryDataOptimize) {
                this.mEvent.minAudioFrameSize = this.mDataSource.getLogValueLong(140);
                this.mEvent.minVideoFrameSize = this.mDataSource.getLogValueLong(141);
                this.mEvent.feedInBeforeDecoded = this.mDataSource.getLogValueInt(142);
                this.mEvent.mPreloadGear = this.mDataSource.getLogValueStr(143);
                int logValueInt2 = this.mDataSource.getLogValueInt(145);
                float logValueFloat = this.mDataSource.getLogValueFloat(82);
                if (logValueInt2 > 0 && logValueFloat > 0.0f) {
                    this.mEvent.netblockBufferthreshold = (int) (((double) (logValueInt2 / logValueFloat)) * 1000.0d);
                }
            }
            VideoEventOnePlay videoEventOnePlay2 = this.mEvent;
            if (videoEventOnePlay2.mVideoCodecProfile == Integer.MIN_VALUE) {
                videoEventOnePlay2.mVideoCodecProfile = this.mDataSource.getLogValueInt(63);
            }
            VideoEventOnePlay videoEventOnePlay3 = this.mEvent;
            if (videoEventOnePlay3.mAudioCodecProfile == Integer.MIN_VALUE) {
                videoEventOnePlay3.mAudioCodecProfile = this.mDataSource.getLogValueInt(64);
            }
            this.mEvent.mVideoHWErrReason = this.mDataSource.getLogValueInt(77);
            this.mEvent.mMaxFramesInMediaCodec = this.mDataSource.getLogValueInt(147);
            this.mEvent.mIsViewHidden = this.mDataSource.getLogValueInt(87);
            this.mEvent.mVideoRenderStallCount = this.mDataSource.getLogValueInt(156);
            this.mEvent.mVideoRenderStallList = this.mDataSource.getLogValueStr(157);
            HashMap<String, Object> chargingState = this.mEventBase.getChargingState();
            if (chargingState != null) {
                this.mPowerList.add((Integer) chargingState.get("power"));
                this.mChargingList.add((Integer) chargingState.get("isCharging"));
            }
            ArrayList arrayListForebackSwitchList = this.mDataSource.forebackSwitchList();
            if (arrayListForebackSwitchList != null) {
                this.mEvent.mForebackSwitchList = arrayListForebackSwitchList;
            }
            EventLoggerSource eventLoggerSource2 = this.mDataSource;
            if (eventLoggerSource2 != null) {
                this.mEvent.mMapAppLog = eventLoggerSource2.getLogValueMap(155);
            }
            this.mEvent.mNetworkConnectCount = this.mDataSource.getLogValueInt(114);
            long logValueLong = this.mDataSource.getLogValueLong(137);
            if (logValueLong > 0) {
                this.mEvent.mMaskDownloadSize = logValueLong;
            }
            long logValueLong2 = this.mDataSource.getLogValueLong(138);
            if (logValueLong2 > 0) {
                this.mEvent.mSubtitleDownloadSize = logValueLong2;
            }
            this.mEvent.mInBackgroundWhenStop = this.mDataSource.getLogValueInt(94);
        } else {
            str = "";
        }
        int i7 = this.mDuration;
        if (i7 > 0) {
            this.mEventBase.vd = i7;
        }
        Context context = this.mContext;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("VideoEventLogger", 0);
            str2 = str;
            this.mEvent.mLastSessionID = sharedPreferences.getString("playersessionid", str2);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("playersessionid", this.mEventBase.mSessionID);
            editorEdit.apply();
        } else {
            str2 = str;
        }
        VideoEventOnePlay videoEventOnePlay4 = this.mEvent;
        VideoEventBase videoEventBase = this.mEventBase;
        videoEventOnePlay4.mSessionID = videoEventBase.mSessionID;
        videoEventOnePlay4.leave_reason = this.mLeaveReason;
        videoEventOnePlay4.apiver = this.mApiVer;
        videoEventOnePlay4.auth = this.mAuth;
        videoEventOnePlay4.startTime = this.mStartTime;
        videoEventOnePlay4.disableAccurateStart = this.mDisableAccurateStart;
        videoEventOnePlay4.vu = this.mVUArray;
        videoEventOnePlay4.lf = videoEventBase.mLastResolution;
        videoEventOnePlay4.df = videoEventBase.mCurrentResolution;
        videoEventOnePlay4.isStartPlayAutomatically = this.mIsStartPlayAutomatically;
        videoEventOnePlay4.bufferSeconds = this.mBufferDataSeconds;
        videoEventOnePlay4.loopcount = this.mLoopCount;
        videoEventOnePlay4.width = this.mWidth;
        videoEventOnePlay4.height = this.mHeight;
        videoEventOnePlay4.p2pUrl = this.mP2PUrl;
        videoEventOnePlay4.customP2PCDNType = this.mCustomP2PCDNType;
        videoEventOnePlay4.asyncInit = this.mAsyncInit;
        videoEventOnePlay4.asyncCodecId = this.mAsyncCodecId;
        videoEventOnePlay4.dns_server_ip = DNSServerIP.getDNSServerIP();
        VideoEventOnePlay videoEventOnePlay5 = this.mEvent;
        videoEventOnePlay5.bc = this.mCurBufferCount;
        videoEventOnePlay5.br = this.mBreakCount;
        videoEventOnePlay5.bitrate = this.mBitrate;
        videoEventOnePlay5.audioBitrate = this.mAudioBitrate;
        videoEventOnePlay5.firstRangeSize = this.mFirstRangeSize;
        videoEventOnePlay5.netSpeedLevel = this.mNetSpeedLevel;
        videoEventOnePlay5.modelVersion = this.mModelVersion;
        videoEventOnePlay5.mRadioMode = this.mRadioMode;
        videoEventOnePlay5.mAudioStreamDisabled = this.mAudioStreamDisabled;
        videoEventOnePlay5.mVideoStreamDisabled = this.mVideoStreamDisabled;
        videoEventOnePlay5.isReplay = this.mIsReplay;
        videoEventOnePlay5.mediaCodecRender = this.mMediaCodecRender;
        videoEventOnePlay5.codecPool = this.mUseCodecPool;
        long j = this.mSurfaceSetTime;
        if (j > 0) {
            videoEventOnePlay5.surfaceSetTime = j;
        }
        videoEventOnePlay5.surfaceCode = this.mSurfaceCode;
        videoEventOnePlay5.playerSurfaceCode = this.mPlayerSurfaceCode;
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        if (videoEventOneEvent != null) {
            videoEventOnePlay5.bufferAccuT = videoEventOneEvent.mAccuCostTime;
        }
        videoEventOnePlay5.decoderBufferAccuT = this.mCurDecoderBufferAccuT;
        videoEventOnePlay5.seekCount = this.mSeekCount;
        videoEventOnePlay5.switchResolutionCount = this.mSwitchResolutionCount;
        videoEventOnePlay5.mEnableNNSR = this.mEnableNNSR;
        videoEventOnePlay5.mReadCacheMode = this.mReadCacheMode;
        videoEventOnePlay5.mPreRangeOff = this.mPreRangeOff;
        videoEventOnePlay5.mBufferTimeout = this.mBufferTimeout;
        videoEventOnePlay5.mCustomPlayEngineT = this.mCustomPlayEngineT;
        videoEventOnePlay5.mCustomInitEngineT = this.mCustomInitEngineT;
        VideoEventOnePlay videoEventOnePlay6 = this.mEvent;
        videoEventOnePlay6.mCustomGetVideoModelT = this.mCustomGetVideoModelT;
        videoEventOnePlay6.mCustomClickT = this.mCustomClickT;
        videoEventOnePlay6.mHardwareConfType = this.mHardwareConfType;
        videoEventOnePlay6.mScreenWidth = getScreenWidth();
        this.mEvent.mScreenHeight = getScreenHeight();
        this.mEvent.mPixelDensity = ScreenUtils.getScreenPixelDensity();
        this.mEvent.xdpi = ScreenUtils.getScreenXdpi();
        this.mEvent.ydpi = ScreenUtils.getScreenYdpi();
        if (this.mSrMonitor.getWidthFactor() > 0.0f) {
            this.mEvent.mSrWidthFactor = this.mSrMonitor.getWidthFactor();
        }
        if (this.mSrMonitor.getHeightFactor() > 0.0f) {
            this.mEvent.mSrHeightFactor = this.mSrMonitor.getHeightFactor();
        }
        this.mEvent.mSrProccessSuccessRate = this.mSrMonitor.getProccessSuccessRate();
        this.mEvent.mSrProcessorCostTime = this.mSrMonitor.getProcessorAverageCostTime();
        this.mEvent.mSrAlgorithm = this.mSrMonitor.getSrAlgorithm();
        this.mEvent.mSrEnableBmf = this.mSrMonitor.getEnableBmf();
        this.mEvent.mVideoFilterList = this.mFilterMonitor.getList();
        this.mEvent.mBrightList = this.mBrightMonitor.getList();
        this.mEvent.mViewSizeList = this.mViewSizeMonitor.getHistory();
        VideoEventOnePlay videoEventOnePlay7 = this.mEvent;
        videoEventOnePlay7.mLabelUsage = this.mLabelUsage;
        videoEventOnePlay7.mEngineHash = this.mEngineHash;
        videoEventOnePlay7.mFromEnginePool = this.mFromEnginePool;
        videoEventOnePlay7.mCorePoolSizeUpperLimit = this.mCorePoolSizeUpperLimit;
        videoEventOnePlay7.mCorepoolSizeBeforeGetEngine = this.mCorepoolSizeBeforeGetEngine;
        videoEventOnePlay7.mCountOfEngineInUse = this.mCountOfEngineInUse;
        HashMap map = new HashMap();
        for (int i9 = 0; i9 < this.mRetryFetchErrorInfo.size() && i9 < 3; i9++) {
            try {
                map.put(String.format("fetchretry%d", Integer.valueOf(i9)), this.mRetryFetchErrorInfo.get(i9));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        for (int i10 = 0; i10 < this.mFirstDNSErrorInfo.size() && i10 < 3; i10++) {
            map.put(String.format("ldns%d", Integer.valueOf(i10)), ((Error) this.mFirstDNSErrorInfo.get(i10)).toMap());
        }
        for (int i11 = 0; i11 < this.mErrorInfo.size(); i11++) {
            if (i11 < 2 || i11 == this.mErrorInfo.size() - 1) {
                map.put(String.format("error%d", Integer.valueOf(i11)), this.mErrorInfo.get(i11));
            }
        }
        if (!TextUtils.isEmpty(this.mMessage)) {
            map.put("log", this.mMessage);
        }
        if (!TextUtils.isEmpty(this.mEvent.textureRenderErrorMsg)) {
            map.put("tr_err_msg", this.mEvent.textureRenderErrorMsg);
        }
        this.mMessage = str2;
        this.mEvent.ex = map;
        this.mExtraInfo = map.toString();
        String str3 = this.mCustomStr;
        if (str3 != null) {
            this.mEvent.mCustomStr = str3;
        }
        String str4 = this.mInitialURL;
        if (str4 != null) {
            this.mEvent.mInitialURL = str4;
        }
        String str5 = this.mAudioInitURL;
        if (str5 != null) {
            this.mEvent.mAudioInitUrl = str5;
        }
        String str6 = this.mInitialHost;
        if (str6 != null) {
            this.mEvent.mInitialHost = str6;
        }
        String str7 = this.mInitialIP;
        if (str7 != null) {
            this.mEvent.mInitialIP = str7;
        }
        String str8 = this.mInitialResolution;
        if (str8 != null) {
            this.mEvent.mInitialResolution = str8;
        }
        String str9 = this.mInitialQuality;
        if (str9 != null) {
            this.mEvent.mInitialQuality = str9;
        }
        VideoEventOnePlay videoEventOnePlay8 = this.mEvent;
        videoEventOnePlay8.mInitialQualityType = this.mInitialQualityType;
        Map map2 = this.mPlaybackParams;
        if (map2 != null) {
            videoEventOnePlay8.playbackparams = map2;
        }
        String str10 = this.mSubReqURL;
        if (str10 != null) {
            videoEventOnePlay8.mSubReqURL = str10;
        }
        String str11 = this.mMaskURL;
        if (str11 != null) {
            videoEventOnePlay8.mMaskURL = str11;
        }
        String str12 = this.mSubError;
        if (str12 != null) {
            videoEventOnePlay8.mSubError = str12;
        }
        if (videoEventOnePlay8.mask_opened_t <= 0) {
            videoEventOnePlay8.mask_opened_t = -2147483648L;
        }
        if (videoEventOnePlay8.mask_open_t <= 0) {
            videoEventOnePlay8.mask_open_t = -2147483648L;
        }
        if (videoEventOnePlay8.sub_req_finish_t <= 0) {
            videoEventOnePlay8.sub_req_finish_t = -2147483648L;
        }
        if (videoEventOnePlay8.sub_load_finish_t <= 0) {
            videoEventOnePlay8.sub_load_finish_t = -2147483648L;
        }
        videoEventOnePlay8.enableSub = this.mEnableSub;
        videoEventOnePlay8.enableSubThread = this.mEnableSubThread;
        videoEventOnePlay8.enableMask = this.mEnableMask;
        videoEventOnePlay8.enableMaskThread = this.mEnableMaskThread;
        videoEventOnePlay8.maskErrc = this.mMaskErrc;
        videoEventOnePlay8.subLanSwichCount = this.mSubLanSwitchCount;
        videoEventOnePlay8.subIdsCount = this.mSubIdsCount;
        videoEventOnePlay8.enableBash = this.mEnableBash;
        videoEventOnePlay8.enableMDL = this.mEventBase.mEnableMDL;
        videoEventOnePlay8.netWorkTryCount = this.mNetWorkTryCount;
        videoEventOnePlay8.isColdStart = sIsColdStart;
        sIsColdStart = 0;
        if (videoEventOnePlay8.lastSeekEndT < videoEventOnePlay8.lastSeekStartT) {
            videoEventOnePlay8.lastSeekEndT = -2147483648L;
        }
        if (videoEventOnePlay8.lastResolutionEndT < videoEventOnePlay8.lastResolutionStartT) {
            videoEventOnePlay8.lastResolutionEndT = -2147483648L;
        }
        videoEventOnePlay8.prepare_before_play_t = this.prepare_before_play_t;
        videoEventOnePlay8.setds_t = this.setds_t;
        videoEventOnePlay8.pt = videoEventOnePlay8.pt_new;
        videoEventOnePlay8.ps_t = this.ps_t;
        if (videoEventOnePlay8.et <= 0 && videoEventOnePlay8.vt > 0) {
            videoEventOnePlay8.et = System.currentTimeMillis();
        }
        VideoEventOnePlay videoEventOnePlay9 = this.mEvent;
        videoEventOnePlay9.mPlayList = this.mPlayList;
        videoEventOnePlay9.mPauseList = this.mPauseList;
        videoEventOnePlay9.mResolutionList = this.mResolutionList;
        videoEventOnePlay9.mPlaySpeedList = this.mPlaySpeedList;
        videoEventOnePlay9.mRadiomodeList = this.mRadiomodeList;
        videoEventOnePlay9.mLoopList = this.mLoopList;
        videoEventOnePlay9.mErrorList = this.mErrorList;
        videoEventOnePlay9.mRebufList = this.mEventOneEvent.mRebufList;
        videoEventOnePlay9.mSeekList = this.mEventOneOpera.mSeekList;
        videoEventOnePlay9.mHeadsetStateList = this.mHeadsetStateHistory.get();
        VideoEventOnePlay videoEventOnePlay10 = this.mEvent;
        VideoEventOneOutSync videoEventOneOutSync = this.mEventOneOutSync;
        videoEventOnePlay10.mAVOutsyncList = videoEventOneOutSync.mList;
        videoEventOnePlay10.mAVOutsyncCount = videoEventOneOutSync.mAVOutSyncCount;
        videoEventOnePlay10.mMDLRetryList = this.mMDLRetryInfo;
        videoEventOnePlay10.mPowerList = this.mPowerList;
        videoEventOnePlay10.mChargingList = this.mChargingList;
        videoEventOnePlay10.mAVBadInterlacedList = this.mAVBadInterlacedList;
        videoEventOnePlay10.mVrDistanceList = this.mVrDistanceList;
        videoEventOnePlay10.mVrFrameRate = this.mVrFrameRate;
        videoEventOnePlay10.mVrScreenRefreshRate = this.mVrScreenRefreshRate;
        videoEventOnePlay10.mVrHeadMovementDelay = this.mVrHeadMovementDelay;
        videoEventOnePlay10.mSetSurfaceTimeList = this.mSetSurfaceTimeList;
        if (this.mEventOneNoRender.isStarted()) {
            this.mEventOneNoRender.end(0, "exit");
            callbackNoRenderEnd(this.mEventOneNoRender.getType());
        }
        this.mEvent.mNoVideoRenderList = this.mEventOneNoRender.getVideoHistory();
        this.mEvent.mNoAudioRenderList = this.mEventOneNoRender.getAudioHistory();
        VideoEventOnePlay videoEventOnePlay11 = this.mEvent;
        videoEventOnePlay11.mTrEffectList = this.mTrEffectList;
        videoEventOnePlay11.mTrPerEffectAverageTime = this.mTrPerEffectAverageTime;
        videoEventOnePlay11.mTrEffectErrorCode = this.mTrEffectErrorCode;
        videoEventOnePlay11.mOttPluginVersion = this.mOttPluginVersion;
        videoEventOnePlay11.mCompanyID = this.mCompanyID;
        _getMaskEvents();
        _getSubEvents();
        if (TextUtils.isEmpty(this.mEvent.log_id)) {
            _parseUrlLogID();
        }
        if (this.mBlockBeginT > 0) {
            this.mEvent.leave_block_t = (int) (SystemClock.elapsedRealtime() - this.mBlockBeginT);
        }
        VideoEventOneOpera videoEventOneOpera = this.mEventOneOpera;
        if (videoEventOneOpera != null) {
            this.mEvent.seek_accu_t = videoEventOneOpera.mAccuCostTime;
        }
        if (TimeService.isUpdated()) {
            this.mEvent.server_local_diff = TimeService.currentTimeMillis() - System.currentTimeMillis();
        }
        _updateFeatures();
        _getCastInfo();
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            VideoStyle videoStyle = iVideoModel.getVideoStyle();
            if (videoStyle != null && videoStyle.getValueInt(0) == 1) {
                VideoEventOnePlay videoEventOnePlay12 = this.mEvent;
                videoEventOnePlay12.mVideoStyle = 1;
                videoEventOnePlay12.mDimension = videoStyle.getValueInt(1);
                this.mEvent.mProjectionModel = videoStyle.getValueInt(2);
                this.mEvent.mViewSize = videoStyle.getValueInt(3);
            }
        } else {
            VRTracker vRTracker = this.mVRTracker;
            if (vRTracker != null) {
                this.mEvent.mVideoStyle = vRTracker.getVideoStyle();
                this.mEvent.mDimension = this.mVRTracker.getDimension();
                this.mEvent.mProjectionModel = this.mVRTracker.getProjectStyle();
                this.mEvent.mViewSize = this.mVRTracker.getViewSize();
            }
        }
        this.mVegaCollector.retrieveEventParam(this.mEventBase, this.mEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateTimeConsumingEventData(Context context, VideoEventOnePlay videoEventOnePlay, VideoEventBase videoEventBase, PortraitNetworkScore.NetworkQualityAlgorithm networkQualityAlgorithm) {
        int iIsPowerSaveMode;
        IVideoModel iVideoModel;
        String str;
        if (videoEventOnePlay == null) {
            TTVideoEngineLog.e(TAG, "event is null, return.");
            return;
        }
        videoEventOnePlay.volume = (int) TTHelper.getVolume(context);
        if (videoEventBase != null) {
            videoEventBase.updateMDLInfo();
            ArrayList<String> arrayList = new ArrayList<>();
            if ((videoEventBase.mSourceTypeStr.equals("vid") || videoEventBase.mSourceTypeStr.equals("feed")) && (iVideoModel = videoEventBase.mVideoModel) != null) {
                for (VideoInfo videoInfo : iVideoModel.getVideoInfoList()) {
                    String valueStr = videoInfo.getValueStr(48);
                    String valueStr2 = videoInfo.getValueStr(18);
                    String valueStr3 = videoInfo.getValueStr(8);
                    valueStr3.getClass();
                    switch (valueStr3) {
                        case "h264":
                            str = "0";
                            break;
                        case "h265":
                            str = "1";
                            break;
                        case "h266":
                            str = "2";
                            break;
                        default:
                            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
                            break;
                    }
                    arrayList.add(valueStr2 + '_' + valueStr + '_' + str);
                }
                videoEventBase.mGearinfoList = arrayList;
            }
            videoEventBase.mNetworkType = VideoEventBase.getNetType();
            if (videoEventBase.mdlVideoInfo.mdl_cache_type == 2) {
                videoEventOnePlay.mFeatures.put("preload", 1);
            }
            Map map = videoEventBase.mdlFeatures;
            if (map != null && !map.isEmpty()) {
                videoEventOnePlay.mFeatures.putAll(videoEventBase.mdlFeatures);
                int i7 = videoEventBase.mdlP2pLoader;
                if (i7 >= 0) {
                    videoEventOnePlay.loaderType = String.valueOf(i7);
                }
            }
        }
        videoEventOnePlay.mSensitiveMode = TTVideoEngineUtils.getSensitiveScene();
        if (videoEventBase.mEnablePowerReport) {
            double cPURate = videoEventBase.getCPURate();
            double cPUSpeed = videoEventBase.getCPUSpeed();
            double dFloatValue = 0.0d;
            if (cPURate <= 0.0d || cPUSpeed <= 0.0d) {
                DeviceMonitorUtils.CPUInfo currentCPUInfo = videoEventBase.getCurrentCPUInfo();
                if (currentCPUInfo != null) {
                    double d9 = currentCPUInfo.cpuAppRate;
                    if (d9 <= 0.0d) {
                        d9 = 1.401298464324817E-45d;
                    }
                    videoEventOnePlay.mCpuRateEnd = d9;
                    double d10 = currentCPUInfo.cpuAppSpeed;
                    videoEventOnePlay.mCpuSpeedEnd = d10 > 0.0d ? d10 : 1.401298464324817E-45d;
                }
            } else {
                videoEventOnePlay.mCpuRateEnd = cPURate;
                videoEventOnePlay.mCpuSpeedEnd = cPUSpeed;
            }
            if (!videoEventOnePlay.mCurrentList.isEmpty()) {
                Iterator<Float> it = videoEventOnePlay.mCurrentList.iterator();
                while (it.hasNext()) {
                    dFloatValue += (double) it.next().floatValue();
                }
                videoEventOnePlay.mAvgCurrent = (float) (dFloatValue / ((double) videoEventOnePlay.mCurrentList.size()));
            }
        }
        if (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 2L) && (iIsPowerSaveMode = DeviceMonitorUtils.isPowerSaveMode(context)) >= 0) {
            videoEventOnePlay.mPowerSaveModeEnd = iIsPowerSaveMode;
        }
        videoEventOnePlay.mNetworkScore = PortraitNetworkScore.getInstance().getPortraitResult();
        if (networkQualityAlgorithm != null) {
            videoEventOnePlay.mNetworkQualityBitrate = networkQualityAlgorithm.calculateTargetBitrate(new ArrayList(videoEventOnePlay.mCatowerRttMsList), new ArrayList(videoEventOnePlay.mMdlMultiSpeedList));
        }
        videoEventOnePlay.mHostAbiBits = getHostabiBits();
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void AVNoRenderEnd(int i7) {
        e.p(i7, "AVNoRenderEnd, type: ", TAG);
        if (!this.mEventOneNoRender.isStarted()) {
            TTVideoEngineLog.i(TAG, "AVNoRenderEnd, not started before, abort");
            return;
        }
        if (!this.mEventOneNoRender.isType(i7)) {
            TTVideoEngineLog.i(TAG, "AVNoRenderEnd, type does not match, abort");
            return;
        }
        this.mEventOneNoRender.end(0, "wait");
        callbackNoRenderEnd(i7);
        if (i7 == 0) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_NO_VIDEO_RENDER, false);
        } else if (i7 == 1) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_NO_AUDIO_RENDER, false);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void AVNoRenderStart(int i7, int i9) {
        TTVideoEngineLog.d(TAG, "AVNoRenderStart, type: " + i7 + ", reason: " + i9);
        if (this.mEventOneNoRender.isStarted()) {
            this.mEventOneNoRender.updateReason(i9);
            TTVideoEngineLog.d(TAG, "AVNoRenderStart event is already started, abort");
            return;
        }
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        long lastRebufTime = videoEventOneEvent != null ? videoEventOneEvent.getLastRebufTime() : -1L;
        VideoEventOneOpera videoEventOneOpera = this.mEventOneOpera;
        this.mEventOneNoRender.start(i7, i9, 0, lastRebufTime, videoEventOneOpera != null ? videoEventOneOpera.getLastSeekTime() : -1L, this.mHeadsetStateHistory.getLastSwitchTime());
        String renderStageError = this.mEventOneNoRender.getRenderStageError();
        if (!TextUtils.isEmpty(renderStageError)) {
            this.mEvent.mRenderStageError = renderStageError;
        }
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        long j = videoEventOnePlay.vt;
        long j9 = j > 0 ? j - videoEventOnePlay.pt_new : -1L;
        HashMap map = new HashMap();
        map.put("type", Integer.valueOf(i7));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        map.put("codec", this.mEventBase.getCodecType());
        map.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, this.mEventBase.getCurResolution());
        map.put(IVideoEventLogger.LOG_CALLBCK_QUALITY_DESC, this.mEventBase.mCurrentQualityDesc);
        map.put("hw", Integer.valueOf(this.mEventBase.mVideoHW));
        map.put(IVideoEventLogger.LOG_CALLBACK_PLAY_START_TIME, Long.valueOf(this.ps_t));
        map.put(IVideoEventLogger.LOG_CALLBACK_FIRST_FRAME_COST, Long.valueOf(j9));
        long j10 = this.mEvent.lastSeekStartT;
        if (j10 != -2147483648L) {
            map.put(IVideoEventLogger.LOG_CALLBACK_LAST_SEEK_TIME, Long.valueOf(j10));
        }
        EventLoggerSource eventLoggerSource = this.mDataSource;
        if (eventLoggerSource != null) {
            map.put(IVideoEventLogger.LOG_CALLBACK_ENABLE_NNSR, Integer.valueOf(eventLoggerSource.getLogValueInt(101)));
            map.put(IVideoEventLogger.LOG_CALLBACK_TEXTURE_RENDER_ERROR, Integer.valueOf(this.mDataSource.getLogValueInt(100)));
            map.put(IVideoEventLogger.LOG_CALLBACK_LAST_SWITCH_RESOLUTION_TIME, Long.valueOf(this.mDataSource.getLogValueLong(92)));
            this.mDataSource.onInfo(5, map);
        }
        if (i7 == 0) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_NO_VIDEO_RENDER, true);
        } else if (i7 == 1) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_NO_AUDIO_RENDER, true);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void AVOutSyncEnd(int i7) {
        this.mEventOneOutSync.AVOutSyncEnd(i7, "wait");
        this.mAVOutSyncing = false;
        if (this.mState == 2) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_AVOUTSYNC, false);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void AVOutSyncStart(int i7) {
        this.mAVOutSyncing = true;
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        long lastRebufTime = videoEventOneEvent != null ? videoEventOneEvent.getLastRebufTime() : -1L;
        VideoEventOneOpera videoEventOneOpera = this.mEventOneOpera;
        this.mEventOneOutSync.AVOutSyncStart(i7, lastRebufTime, videoEventOneOpera != null ? videoEventOneOpera.getLastSeekTime() : -1L, this.mHeadsetStateHistory.getLastSwitchTime());
        if (this.mState == 2) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_AVOUTSYNC, true);
        }
    }

    public void _recordExitReason(int i7, boolean z3) {
        if (this.mEvent == null) {
            return;
        }
        if (!z3) {
            this.mLeaveReason = VideoEventOnePlay.EXIT_CODE_AFTER_PLAYING;
            this.mBlockBeginT = -2147483648L;
            return;
        }
        this.mLeaveReason = i7;
        if (i7 == -1002 || i7 == -1003 || i7 == -1004 || i7 == -1005) {
            if (this.mBlockBeginT <= 0) {
                this.mBlockBeginT = SystemClock.elapsedRealtime();
            }
        } else if (i7 == -2003 || i7 == -2002) {
            this.mBlockBeginT = SystemClock.elapsedRealtime();
        } else {
            this.mBlockBeginT = -2147483648L;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void abrEventEnd(long j) {
        this.mEventAbrSwitch.abrSwitchEnd(j);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void abrEventStart(long j, long j9) {
        this.mEventAbrSwitch.abrSwitchStart(j, j9);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void accuBuffingTime(long j) {
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void accumulateSize() {
        _accumulateVPS();
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void addFeature(String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        this.mFeatures.put(str, obj);
        TTVideoEngineLog.d(TAG, "addFeature, key:" + str + ", value:" + obj);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void addLabelUsage(@NonNull Map<String, Object> map) {
        this.mLabelUsage.addUsage(map);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void addSubtitleSwitchTime() {
        this.mSubLanSwitchCount++;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void addWatchedDuration(int i7) {
        this.mEvent.watchduration = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void beginToPlay(String str, long j, String str2) {
        this.mState = 1;
        this.mEventBase.beginToPlay(str, str2);
        if (!TTVideoEngine.sColdStartOptimize || sIsColdStart == 0) {
            this.mEventBase.registerNetwork();
        }
        if (this.mIsReplay == 1) {
            this.setds_t = j;
        }
        if (this.ps_t <= 0) {
            this.ps_t = j;
            collectPowerStatistics();
        }
        this.mLeave = true;
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        videoEventOnePlay.traceID = this.mEventBase.mSessionID;
        if (this.mIsReplay == 1) {
            videoEventOnePlay.prepare_start_time = j;
        } else {
            videoEventOnePlay.prepare_start_time = -2147483648L;
        }
        videoEventOnePlay.prepare_end_time = -2147483648L;
        videoEventOnePlay.dnsT = -2147483648L;
        videoEventOnePlay.tranConnectT = -2147483648L;
        videoEventOnePlay.tranFirstPacketT = -2147483648L;
        videoEventOnePlay.audioDnsT = -2147483648L;
        videoEventOnePlay.audioTranConnectT = -2147483648L;
        videoEventOnePlay.audioTranFirstPacketT = -2147483648L;
        videoEventOnePlay.receiveFirstVideoFrameT = -2147483648L;
        videoEventOnePlay.receiveFirstAudioFrameT = -2147483648L;
        videoEventOnePlay.decodeFirstVideoFrameT = -2147483648L;
        videoEventOnePlay.decodeFirstAudioFrameT = -2147483648L;
        videoEventOnePlay.videoDeviceStartTime = -2147483648L;
        videoEventOnePlay.audioDeviceStartTime = -2147483648L;
        videoEventOnePlay.videoDeviceOpenedTime = -2147483648L;
        videoEventOnePlay.audioDeviceOpenedTime = -2147483648L;
        this.mPlayCount++;
        videoEventOnePlay.lastSeekStartT = -2147483648L;
        videoEventOnePlay.lastSeekEndT = -2147483648L;
        videoEventOnePlay.lastBufferStartT = -2147483648L;
        videoEventOnePlay.lastBufferEndT = -2147483648L;
        videoEventOnePlay.lastResolutionStartT = -2147483648L;
        videoEventOnePlay.lastResolutionEndT = -2147483648L;
        videoEventOnePlay.lastSeekPosition = Integer.MIN_VALUE;
        videoEventOnePlay.mIsEngineReuse = this.mIsEngineReuse;
        this.mVegaCollector.reset();
        if (!this.mIsEngineReuse) {
            this.mIsEngineReuse = true;
        }
        if (this.mEventBase.mSourceTypeStr.equals("vid")) {
            _recordExitReason(-1002, true);
        } else if (this.mEventBase.mSourceTypeStr.equals("local_url")) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_BEFORE_DNS_PARSED, true);
        } else {
            int i7 = this.mEvent.dnsModule;
            if (i7 == 0) {
                _recordExitReason(-1003, true);
            } else if (i7 == 1) {
                _recordExitReason(VideoEventOnePlay.EXIT_CODE_BEFORE_DNS_PARSED, true);
            }
        }
        if (this.mEnableSpeedReport) {
            this.mEventSample.startRecord();
        }
        StringBuilder sb2 = new StringBuilder("netlevel interval:");
        sb2.append(this.mNetLevelIntervalMs);
        sb2.append(", max count:");
        e.u(sb2, this.mNetLevelMaxCount, TAG);
        if (this.mNetLevelIntervalMs <= 0 || this.mTimerTask != null) {
            return;
        }
        NetworkPortraitData portraitData = PortraitNetworkScore.getInstance().getPortraitData();
        portraitData.setSampleInterval(this.mNetLevelIntervalMs);
        portraitData.setMaxCount(this.mNetLevelMaxCount);
        this.mTimerTask = new MyTimerTask();
        portraitData.start();
        portraitData.schedule(this.mTimerTask, this.mNetLevelIntervalMs);
        VideoEventOnePlay videoEventOnePlay2 = this.mEvent;
        int i9 = this.mNetLevelIntervalMs;
        videoEventOnePlay2.mNetQualityInterval = i9;
        int i10 = i9 / 3;
        this.mNetSpeedUpdateInterval = i10;
        this.mNetSpeedUpdateInterval = Math.max(i10, 200);
        synchronized (TAG) {
            this.mMDLDownloadTime = 0L;
            this.mMDLDownloadSize = 0L;
        }
        this.mNetworkQualityAlgorithm = PortraitNetworkScore.getInstance().genNetworkQualityAlg();
        String str3 = this.mNetworkQualityVar;
        if (str3 != null && !str3.isEmpty()) {
            this.mNetworkQualityAlgorithm.setStringOption(4, this.mNetworkQualityVar);
            this.mNetworkQualityVar = null;
        }
        JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject(SETTINGS_NET_QUALITY);
        int iOptInt = vodJsonObject == null ? 0 : vodJsonObject.optInt(SETTINGS_CALCULATE_INTERVAL);
        if (this.mBitrateCalculationTask != null || iOptInt <= 0) {
            return;
        }
        PortraitNetworkScore.BitrateCalculationTask bitrateCalculationTask = new PortraitNetworkScore.BitrateCalculationTask(portraitData, this.mNetworkQualityAlgorithm);
        this.mBitrateCalculationTask = bitrateCalculationTask;
        portraitData.schedule(bitrateCalculationTask, iOptInt);
        TTVideoEngineLog.d(TAG, "bitrate calculate interval: " + iOptInt);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void bufferDataSeconds(int i7) {
        this.mBufferDataSeconds = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public IMediaMetrics buildMetrics(int i7) {
        return MetricsFactory.createMetrics(i7, this.mEvent);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void clockDiff(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.clockDiff = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void codecName(int i7, int i9) {
        if (this.mEvent == null) {
            return;
        }
        if (i7 == 0) {
            this.mEventBase.videoCodecNameId = i9;
        } else {
            if (i7 != 1) {
                return;
            }
            this.mEventBase.audioCodecNameId = i9;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void configResolution(String str, String str2) {
        this.mEventBase.configResolution(str, str2);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void containerFps(float f5) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.containerFps = f5;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void crosstalkHappen(int i7, ArrayList arrayList) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        videoEventOnePlay.mCrosstalkCount = i7;
        videoEventOnePlay.mCrosstalkInfoList = arrayList;
        _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_CROSS_TALKING, true);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void curAudioDecodeError(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null && i7 > 0) {
            videoEventOnePlay.curAudioDecodeError = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void curPlayBackTime(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.curPlayBackTime = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void curVideoDecodeError(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null && i7 > 0) {
            videoEventOnePlay.curVideoDecodeError = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void curVideoDecoderFps(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.curVideoDecoderFps = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void curVideoOutputFps(float f5) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.curVideoOutputFps = f5;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void curVideoRenderError(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null && i7 >= 0) {
            videoEventOnePlay.curVideoRenderError = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void deviceStartTime(int i7, long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        if (i7 == 0) {
            videoEventOnePlay.videoDeviceStartTime = j;
        } else {
            if (i7 != 1) {
                return;
            }
            videoEventOnePlay.audioDeviceStartTime = j;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void devicedOpenedTime(int i7, long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        if (i7 == 0) {
            videoEventOnePlay.videoDeviceOpenedTime = j;
        } else {
            if (i7 != 1) {
                return;
            }
            videoEventOnePlay.audioDeviceOpenedTime = j;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void didSentEvent(int i7) {
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void dropCount(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.dropCount = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void enableSharp(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.enableSharp = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void enableStartPlayAutomatically(boolean z3) {
        if (z3) {
            this.mIsStartPlayAutomatically = 1;
        } else {
            this.mIsStartPlayAutomatically = 0;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void engineState(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.engineState = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void fetchInfoComplete(VideoModel videoModel, Error error) {
        fetchInfoComplete((IVideoModel) videoModel, error);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void fetchedAndLeaveByUser(int i7) {
        this.mEvent.fetchedAndLeaveByUser = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void firstDNSFailed(Error error) {
        this.mFirstDNSErrorInfo.add(error);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public int getAsyncInit() {
        return this.mAsyncInit;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public Map<String, Object> getCoreEventParam() {
        return this.mVegaCollector.get();
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public long getCurDecoderBufferAccuT() {
        return this.mCurDecoderBufferAccuT;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public int getCurDecoderBufferCount() {
        return this.mCurDecoderBufferCount;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public String getEncryptKey() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            return videoEventOnePlay.encryptKey;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public String getExtraInfo() {
        return this.mExtraInfo;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public Error getFirstError() {
        return this.mFirstError;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public int getIntOption(int i7) {
        VideoEventBase videoEventBase;
        if (i7 == 49 && (videoEventBase = this.mEventBase) != null) {
            return videoEventBase.formatType;
        }
        return -1;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public long getLeaveWaitTime() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            long j = videoEventOnePlay.pt_new;
            if (j > 0) {
                long j9 = videoEventOnePlay.lt;
                if (j9 > 0) {
                    return j9 - j;
                }
            }
        }
        return 0L;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public int getMovieStalledType() {
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        if (videoEventOneEvent != null) {
            return videoEventOneEvent.getMovieStalledType();
        }
        return -1;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public long getStalledAudioBufferTime() {
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        if (videoEventOneEvent != null) {
            return videoEventOneEvent.getStatlledAudioBufferTime();
        }
        return -1L;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public long getStalledVideoBufferTime() {
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        if (videoEventOneEvent != null) {
            return videoEventOneEvent.getStalledVideoBufferTime();
        }
        return -1L;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public String getStringOption(int i7) {
        String str = "";
        try {
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
        }
        if (i7 != 47) {
            if (i7 == 86) {
                str = this.mEventBase.mSessionID;
            }
            return str;
        }
        str = this.mEventBase.mSourceTypeStr;
        return str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public String getTraceID() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            return videoEventOnePlay.traceID;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void hwCodecException(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.hwCodecException = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void hwCodecName(String str) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.hwCodecName = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void initContentReporterIfNeeded(String str) {
        if (!TextUtils.isEmpty(str) && sEnableContentDataReport && str.contains("trans_vdata_to_content=1")) {
            if (this.mContentDataReporter == null) {
                this.mContentDataReporter = new ContentDataReporter(this.mContext);
            }
            this.mUrlMatchCondition = true;
            this.mContentDataReporter.setInitialUrl(str);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public boolean isUploadLogEnabled() {
        return this.mUploadLogEnabled;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void logFirstError(Error error) {
        this.mFirstError = error;
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null && videoEventOnePlay.first_errc == Integer.MIN_VALUE && videoEventOnePlay.first_errt == Integer.MIN_VALUE && videoEventOnePlay.first_errc_internal == Integer.MIN_VALUE) {
            videoEventOnePlay.first_errt = error.getType();
            VideoEventOnePlay videoEventOnePlay2 = this.mEvent;
            videoEventOnePlay2.first_errc = error.code;
            videoEventOnePlay2.first_errc_internal = error.internalCode;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void logMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mMessage = e.i(new StringBuilder(), this.mMessage, str);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void logPluginException(String str) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.pluginException = 1;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mEvent.ownPlayerCreateException = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void loopAgain() {
        this.mLoopCount++;
        TTVideoEngineUtils.addToList(this.mLoopList, String.valueOf(System.currentTimeMillis()));
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void mdlRetryResult(int i7, String str, Error error) {
        HashMap map = new HashMap();
        if (error != null) {
            map = error.toMap();
        }
        map.put("result", Integer.valueOf(i7));
        if (str != null) {
            map.put("filehash", str);
        }
        TTVideoEngineUtils.addToList(this.mMDLRetryInfo, new JSONObject(map).toString(), 2);
        if (i7 != 0) {
            this.mEvent.mExpirePlayCode = 3;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void movieBufferDidReachEnd() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.bft <= 0) {
            videoEventOnePlay.bft = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void movieFinish(com.ss.ttvideoengine.utils.Error r17, int r18) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.log.VideoEventLoggerV2.movieFinish(com.ss.ttvideoengine.utils.Error, int):void");
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void moviePreStalled(int i7) {
        TTVideoEngineLog.i(TAG, "movie may stall");
        this.mEventOneEvent.moviePreStalled(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d8  */
    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void movieShouldRetry(com.ss.ttvideoengine.utils.Error r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.log.VideoEventLoggerV2.movieShouldRetry(com.ss.ttvideoengine.utils.Error, int, int):void");
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void movieStallEnd(int i7) {
        if (i7 == 0 && this.mState == 3) {
            this.mState = 2;
            this.mEventOneEvent.movieStallEnd("wait");
        }
        if (this.mEvent == null) {
            return;
        }
        if (i7 == 0) {
            if (this.mState != 4) {
                _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_LOADING_NET, false);
            }
        } else if (i7 == 1) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_DECODE, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.firstBufferEndT <= 0) {
            videoEventOnePlay.firstBufferEndT = jCurrentTimeMillis;
        }
        if (i7 == 1) {
            long j = this.mDecodeBufferingStartT;
            if (j > 0 && jCurrentTimeMillis >= j) {
                this.mCurDecoderBufferAccuT += jCurrentTimeMillis - j;
                this.mDecodeBufferingStartT = 0L;
            }
        }
        videoEventOnePlay.lastBufferEndT = jCurrentTimeMillis;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void movieStalled(int i7, int i9) {
        e.z(i7, "movieStalled, type: ", TAG);
        if (i7 == 0) {
            int i10 = this.mState;
            if (i10 != 3 && i10 != 4) {
                this.mState = 3;
                int i11 = this.mNetBufferIndex + 1;
                this.mNetBufferIndex = i11;
                this.mEventOneEvent.movieStalled(i9, i11);
            }
            this.mCurBufferCount++;
            if (this.mState != 4) {
                _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_LOADING_NET, true);
            }
        } else if (i7 == 1) {
            this.mCurDecoderBufferCount++;
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_DECODE, true);
        }
        if (this.mEvent == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.firstBufferStartT <= 0) {
            videoEventOnePlay.firstBufferStartT = jCurrentTimeMillis;
        }
        if (i7 == 1) {
            this.mDecodeBufferingStartT = jCurrentTimeMillis;
        }
        videoEventOnePlay.lastBufferStartT = jCurrentTimeMillis;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void needRetryToFetch(Error error, int i7) {
        HashMap map = error.toMap();
        map.put("apiver", Integer.valueOf(i7));
        this.mRetryFetchErrorInfo.add(map);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void onAVBadInterlaced(long j) {
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        if (videoEventOneEvent != null) {
            videoEventOneEvent.onAVBadInterlaced();
        }
        VideoEventOneOutSync videoEventOneOutSync = this.mEventOneOutSync;
        if (videoEventOneOutSync != null) {
            videoEventOneOutSync.onAVBadInterlaced();
        }
        VideoEventOneNoRender videoEventOneNoRender = this.mEventOneNoRender;
        if (videoEventOneNoRender != null) {
            videoEventOneNoRender.onAVBadInterlaced();
        }
        HashMap map = new HashMap(3);
        map.put("pts", PerfUtils.NATIVE_SECURITY_SESSION_ID);
        map.put("type", "non");
        map.put("diff", Long.toString(j));
        TTVideoEngineUtils.addToList(this.mAVBadInterlacedList, new JSONObject(map).toString());
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void onVideoInfoIdChanged(int i7) {
        VideoInfo videoInfoByInfoId;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null || (videoInfoByInfoId = iVideoModel.getVideoInfoByInfoId(i7)) == null) {
            return;
        }
        int mediatype = videoInfoByInfoId.getMediatype();
        String valueStr = videoInfoByInfoId.getValueStr(6);
        if (mediatype == VideoRef.TYPE_AUDIO) {
            if ("dash".equals(valueStr) || "bash".equals(valueStr)) {
                this.mEventBase.mCurDashAudioInfoId = i7;
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void pause() {
        EventLoggerSource eventLoggerSource = this.mDataSource;
        int logValueInt = eventLoggerSource != null ? eventLoggerSource.getLogValueInt(67) : -1;
        HashMap map = new HashMap(2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("p", Integer.valueOf(logValueInt));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(jCurrentTimeMillis));
        TTVideoEngineUtils.addToList(this.mPauseList, new JSONObject(map).toString());
        this.mBrightMonitor.setPlaying(false);
        if (this.mAVOutSyncing) {
            this.mEventOneOutSync.setLongValue(1, jCurrentTimeMillis);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void play(boolean z3) {
        EventLoggerSource eventLoggerSource = this.mDataSource;
        int logValueInt = eventLoggerSource != null ? eventLoggerSource.getLogValueInt(67) : -1;
        HashMap map = new HashMap(2);
        map.put("p", Integer.valueOf(logValueInt));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        TTVideoEngineUtils.addToList(this.mPlayList, new JSONObject(map).toString());
        if (z3 && enableReport(4)) {
            this.mBrightMonitor.setPlaying(true);
            this.mBrightMonitor.start();
        }
        this.mViewSizeMonitor.tryAddLastSizeToHistory();
        if (enableReport(8)) {
            this.mHeadsetStateMonitor.start();
            this.mHeadsetStateHistory.start();
        }
        if (z3) {
            VideoEventOnePlay videoEventOnePlay = this.mEvent;
            if (videoEventOnePlay.mInBackgroundWhenPlay == Integer.MIN_VALUE) {
                videoEventOnePlay.mInBackgroundWhenPlay = this.mDataSource.getLogValueInt(94);
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void playbackBufferEnd() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.playbackBufferEndT <= 0) {
            videoEventOnePlay.playbackBufferEndT = System.currentTimeMillis();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void playbackBufferStart() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.playbackBufferStartT <= 0) {
            videoEventOnePlay.playbackBufferStartT = System.currentTimeMillis();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void prepareEnd() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.vt <= 0) {
            videoEventOnePlay.prepare_end_time = System.currentTimeMillis();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void prepareStart() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.vt <= 0) {
            videoEventOnePlay.prepare_start_time = System.currentTimeMillis();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void recordBlockReason(int i7, boolean z3) {
        if (this.mEvent == null) {
            return;
        }
        if (z3) {
            this.mLeaveReason = i7;
            this.mBlockBeginT = SystemClock.elapsedRealtime();
        } else {
            this.mLeaveReason = Integer.MIN_VALUE;
            this.mBlockBeginT = -2147483648L;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void renderSeekCompleted(int i7) {
        _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_LOADING_SEEK, false);
        this.mState = 2;
        this.mEventOneOpera.endSeek("wait", i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void reportBufferingMetrics() {
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        if (videoEventOneEvent != null) {
            videoEventOneEvent.triggerBufferStartCb();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void reset() {
        this.mIsLocal = false;
        this.mLeave = true;
        this.mRetryFetchErrorInfo = new ArrayList();
        this.mMDLRetryInfo = new ArrayList<>();
        this.mFirstDNSErrorInfo = new ArrayList();
        this.mErrorInfo = new ArrayList();
        this.mVUArray = new ArrayList();
        this.mCustomStr = null;
        this.mInitialURL = null;
        this.mAudioInitURL = null;
        this.mInitialHost = null;
        this.mInitialIP = null;
        this.mInitialResolution = null;
        this.mInitialQuality = null;
        this.mInitialQualityType = Integer.MIN_VALUE;
        this.mMessage = "";
        this.mBufferDataSeconds = Integer.MIN_VALUE;
        this.mPlaybackParams = null;
        this.mDuration = Integer.MIN_VALUE;
        this.mStartTime = Integer.MIN_VALUE;
        this.mCurBufferCount = 0;
        this.mNetBufferIndex = 0;
        this.mCurDecoderBufferCount = 0;
        this.mBreakCount = 0;
        this.mCurDecoderBufferAccuT = 0L;
        this.mSeekCount = 0;
        this.mSwitchResolutionCount = 0;
        this.mAccumVPS = 0L;
        this.mAccumVDS = 0L;
        this.mRadioMode = Integer.MIN_VALUE;
        this.mEnableNNSR = Integer.MIN_VALUE;
        this.mReadCacheMode = Integer.MIN_VALUE;
        this.mPreRangeOff = Integer.MIN_VALUE;
        this.mAudioStreamDisabled = false;
        this.mVideoStreamDisabled = false;
        this.mMediaCodecRender = Integer.MIN_VALUE;
        this.mWidth = Integer.MIN_VALUE;
        this.mHeight = Integer.MIN_VALUE;
        this.mProxyUrl = null;
        this.mFetchComplete = false;
        this.mEnableBash = Integer.MIN_VALUE;
        VideoEventBase videoEventBase = this.mEventBase;
        int i7 = videoEventBase.mEnableMDL;
        boolean z3 = videoEventBase.mEnablePowerReport;
        videoEventBase.unregisterNetwork();
        VideoEventBase videoEventBase2 = new VideoEventBase(this.mDataSource, this.mUploadLogEnabled, this.mContext);
        this.mEventBase = videoEventBase2;
        videoEventBase2.mEnableMDL = i7;
        videoEventBase2.mEnablePowerReport = z3;
        VideoEventSampleRecord videoEventSampleRecord = new VideoEventSampleRecord(videoEventBase2);
        this.mEventSample = videoEventSampleRecord;
        videoEventSampleRecord.mSampingRate = this.mNetworkSpeedPredictSamplingRate;
        VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
        VideoEventBase videoEventBase3 = this.mEventBase;
        videoEventOneEvent.mEventBase = videoEventBase3;
        this.mEventOneOpera.mEventBase = videoEventBase3;
        this.mEventOneOutSync.mEventBase = videoEventBase3;
        this.mEventAbrSwitch.mEventBase = videoEventBase3;
        this.mEventOneNoRender.updateEventBase(videoEventBase3);
        this.mFeatureConfigs = new FeatureConfigs();
        this.mViewSizeMonitor = new ViewSizeMonitor();
        this.mLabelUsage = new LabelUsage();
        this.mFirstError = null;
        this.mUrlMatchCondition = false;
        this.mVegaCollector.reset();
        this.mVRTracker = new VRTracker();
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void retryFinish() {
        if (this.mCurError != null && this.mRetryStartT > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.mRetryStartT;
            HashMap map = new HashMap(5);
            EventLoggerSource eventLoggerSource = this.mDataSource;
            AbstractC4549a.n(this.mCurError.code, eventLoggerSource != null ? eventLoggerSource.getLogValueInt(67) : -1, "ec", "p", map);
            map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(jCurrentTimeMillis));
            map.put(t.j, Long.valueOf(j));
            map.put("st", Integer.valueOf(this.mRetryStrategy));
            TTVideoEngineUtils.addToList(this.mErrorList, new JSONObject(map).toString(), 3);
        }
        this.mCurError = null;
        this.mRetryStartT = -2147483648L;
        this.mRetryStrategy = -1;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void saveEvent() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        long j = videoEventOnePlay.pt_new;
        if (j > 0 || this.ps_t > 0) {
            if (!this.mLeave || j <= 0 || videoEventOnePlay.vt > 0) {
                videoEventOnePlay.et = System.currentTimeMillis();
            } else if (videoEventOnePlay.lt <= 0) {
                videoEventOnePlay.lt = System.currentTimeMillis();
            }
            this.mEventBase.updateVideoInfo(null);
            updateEventData();
            EngineThreadPool.addExecuteTask(new B(this, 11));
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void seekCompleted() {
        if (this.mSeekBeginT > 0) {
            this.mSeekBeginT = -2147483648L;
            VideoEventOnePlay videoEventOnePlay = this.mEvent;
            if (videoEventOnePlay != null) {
                videoEventOnePlay.lastSeekEndT = System.currentTimeMillis();
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void seekTo(int i7, int i9, boolean z3) {
        if (this.mLeave) {
            return;
        }
        if (!z3) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.mState == 3) {
                this.mEventOneEvent.movieStallEnd("seek");
                this.mEvent.lastBufferEndT = jCurrentTimeMillis;
            }
            if (this.mState == 4) {
                this.mEventOneOpera.endSeek("seek", 0);
            }
            int i10 = this.mSeekCount + 1;
            this.mSeekCount = i10;
            this.mState = 4;
            this.mEventOneOpera.beginSeek(i7, i9, i10);
            VideoEventOneOpera videoEventOneOpera = this.mEventOneOpera;
            VideoEventOnePlay videoEventOnePlay = this.mEvent;
            videoEventOneOpera.mLastBufferStartT = videoEventOnePlay.lastBufferStartT;
            videoEventOneOpera.mLastBufferEndT = videoEventOnePlay.lastBufferEndT;
            this.mSeekBeginT = jCurrentTimeMillis;
            if (videoEventOnePlay != null) {
                videoEventOnePlay.lastSeekStartT = jCurrentTimeMillis;
                videoEventOnePlay.lastSeekPosition = i9;
            }
            this.mSeekBeginT = SystemClock.elapsedRealtime();
            if (this.mAVOutSyncing) {
                this.mEventOneOutSync.AVOutSyncEnd(i7, "seek");
                this.mAVOutSyncing = false;
            }
        }
        _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_LOADING_SEEK, true);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setAbrGeneralInfo(Map<String, Object> map) {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.abrGeneralInfo = map;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setAbrInfo(Map<String, Object> map) {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.abrInfo = map;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setAudioBufferLength(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.audioBufferLength = (int) j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setAudioDNSParseTime(long j, int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.audioDnsT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setAudioTranConnectTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.audioTranConnectT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setAudioTranFirstPacketTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.audioTranFirstPacketT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCheckHijack(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.checkHijack = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCurHost(String str) {
        if (this.mEventBase == null || str == null || str.isEmpty()) {
            return;
        }
        this.mEventBase.setCurHost(str);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCurIP(String str) {
        if (this.mEventBase == null || str == null || str.isEmpty()) {
            return;
        }
        this.mEventBase.setCurIP(str);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCurQuality(String str) {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.setCurQuality(str);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCurResolution(String str) {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.setCurResolution(str);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCurURL(String str) {
        if (this.mEventBase == null || str == null || str.isEmpty()) {
            return;
        }
        this.mEventBase.setCurURL(str);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCurrentQualityDesc(String str) {
        this.mEventBase.setCurrentQualityDesc(str);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        TTVideoEngineLog.d(TAG, "brian setCustomInfo key:" + videoEventCustomInfo + ", value:" + obj);
        if (this.mEvent != null) {
            try {
                switch (AnonymousClass2.$SwitchMap$com$ss$ttvideoengine$log$IVideoEventLogger$VideoEventCustomInfo[videoEventCustomInfo.ordinal()]) {
                    case 1:
                        this.mCustomClickT = ((Long) obj).longValue();
                        break;
                    case 2:
                        this.mCustomGetVideoModelT = ((Long) obj).longValue();
                        break;
                    case 3:
                        break;
                    case 4:
                        this.mCustomInitEngineT = ((Long) obj).longValue();
                        break;
                    case 5:
                        this.mCustomPlayEngineT = ((Long) obj).longValue();
                        break;
                    case 6:
                        if (obj instanceof HashMap) {
                            this.mCastObject = (HashMap) obj;
                        }
                        break;
                    case 7:
                        this.mOttPluginVersion = ((Integer) obj).intValue();
                        break;
                    case 8:
                        this.mCompanyID = (String) obj;
                        break;
                    case 9:
                        this.mEvent.mCustomPlaySessionId = (String) obj;
                        break;
                    default:
                        TTVideoEngineLog.e(TAG, "setCustomInfo invalid key:" + videoEventCustomInfo + ", value:" + obj);
                        break;
                }
            } catch (Exception e2) {
                TTVideoEngineLog.e(TAG, "setCustomInfo fail:" + e2.toString());
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCustomP2PCDNType(int i7) {
        this.mCustomP2PCDNType = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setCustomStr(String str) {
        this.mCustomStr = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDNSEndTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.dns_end_t = j;
            if (this.mLeave && videoEventOnePlay.dnsModule == 0) {
                _recordExitReason(VideoEventOnePlay.EXIT_CODE_BEFORE_DNS_PARSED, true);
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDNSParseTime(long j, int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null && videoEventOnePlay.dnsT <= 0) {
            videoEventOnePlay.dnsT = j;
            videoEventOnePlay.dnsModule = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDNSStartTime(long j, int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.dns_start_t = j;
            videoEventOnePlay.dnsModule = i7;
            if (this.mLeave && i7 == 0) {
                _recordExitReason(-1004, true);
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDashAudioCacheSize(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.d_apls = j;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDashVideoCacheSize(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.d_vpls = j;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDecodeFirstAudioFrameTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.decodeFirstAudioFrameT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDecodeFirstVideoFrameTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.decodeFirstVideoFrameT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDisableAccurateStart(int i7) {
        this.mDisableAccurateStart = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDnsMode(int i7) {
        int i9;
        if (i7 == 1 || ((i7 != 0 && this.mEventBase.mSourceTypeStr.equals("dir_url")) || (i9 = this.mEventBase.mEnableMDL) == 1 || i9 == 2)) {
            this.mEvent.dnsModule = 1;
        } else {
            this.mEvent.dnsModule = 0;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDrmTokenUrl(String str) {
        this.mEventBase.mDrmTokenUrl = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDrmType(int i7) {
        this.mEventBase.mDrmType = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setDuration(int i7) {
        this.mDuration = i7;
        this.mEventBase.vd = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setEffect(Bundle bundle) {
        this.mFilterMonitor.setEffect(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putLong("time", jCurrentTimeMillis);
        this.mTrEffectList.add(bundle2.toString());
        if (bundle == null || bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) != 8) {
            return;
        }
        int i7 = bundle.getInt(TextureRenderKeys.KEY_IS_VR_MODEL);
        int i9 = bundle.getInt(TextureRenderKeys.KEY_IS_VIEW_SIZE);
        int i10 = bundle.getInt(TextureRenderKeys.KEY_IS_VIDEO_STYLE);
        this.mVRTracker.setVideoStyle(1);
        this.mVRTracker.setViewSize(i9);
        this.mVRTracker.setDimension(i10);
        this.mVRTracker.setProjectStyle(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setEnableBash(int i7) {
        this.mEnableBash = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setEnableBmfSr(int i7) {
        this.mSrMonitor.setEnableBmf(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setEnableMDL(int i7) {
        this.mEventBase.mEnableMDL = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setEncryptKey(String str) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.encryptKey = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setFeed(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        updateVideoInfo(iVideoModel);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setFirstPlayerFirstFrameTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null && videoEventOnePlay.playerFirstFrameT <= 0) {
            videoEventOnePlay.playerFirstFrameT = j;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setFloatOption(int i7, float f5) {
        if (i7 == 20) {
            this.mNetworkSpeedPredictSamplingRate = f5;
            this.mEventSample.setSamplingRate(f5);
            return;
        }
        if (i7 == 162) {
            this.mEvent.mTrFPS = Float.valueOf(f5);
        } else if (i7 == 164) {
            this.mEvent.mTrEffectChainAverageTime = Float.valueOf(f5);
        } else if (i7 == 166) {
            this.mSrMonitor.setProcessorAverageCostTime(f5);
        } else {
            if (i7 != 167) {
                return;
            }
            this.mSrMonitor.setProccessSuccessRate(f5);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setFramesDropNum(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.mFramesSetDropNum = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setGearStrategyEvent(Map<String, Object> map) {
        this.mEvent.mGearStrategyInfo.putAll(map);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setHijackCode(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null || i7 == -1) {
            return;
        }
        if (videoEventOnePlay.firstHijackCode == Integer.MIN_VALUE) {
            videoEventOnePlay.firstHijackCode = i7;
        } else {
            videoEventOnePlay.lastHijackCode = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setHijackRetry(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.hijackRetry = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setInitialHost(String str) {
        this.mInitialHost = str;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.mInitialHost = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setInitialIP(String str) {
        this.mInitialIP = str;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.mInitialIP = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setInitialQuality(String str) {
        this.mInitialQuality = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setInitialQualityType(int i7) {
        this.mInitialQualityType = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setInitialResolution(String str) {
        this.mInitialResolution = str;
        HashMap map = new HashMap(5);
        map.put("to", str);
        map.put("p", -1);
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        map.put(t.j, 0);
        map.put("seam", Boolean.FALSE);
        TTVideoEngineUtils.addToList(this.mResolutionList, new JSONObject(map).toString());
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setInitialURL(String str, String str2) {
        this.mInitialURL = str;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.mInitialURL = str;
        }
        this.mAudioInitURL = str2;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setIntOption(int i7, int i9) {
        if (i7 == 54) {
            this.mFeatureConfigs.mAEType = i9;
        }
        if (i7 == 55) {
            this.mFeatureConfigs.mEnableNativeYV12 = i9;
            return;
        }
        if (i7 == 59) {
            this.mFirstRangeSize = i9;
            return;
        }
        if (i7 == 60) {
            this.mNetSpeedLevel = i9;
            return;
        }
        if (i7 == 111) {
            this.mEvent.mHasNoSurfaceWhenAudioRenderStart = i9;
            return;
        }
        if (i7 == 112) {
            this.mEventBase.mEnableTmpLog = i9 == 1;
            return;
        }
        if (i7 == 126) {
            this.mEventBase.mEnablePowerReport = i9 == 1;
            return;
        }
        if (i7 == 127) {
            this.mFeatureConfigs.mEnableGearStrategy = i9;
            return;
        }
        switch (i7) {
            case 11:
                this.mRadioMode = i9;
                break;
            case 12:
                this.mVideoStreamDisabled = i9 == 1;
                break;
            case 13:
                this.mAudioStreamDisabled = i9 == 1;
                break;
            case 14:
                this.mIsReplay = i9;
                break;
            default:
                switch (i7) {
                    case 16:
                        this.mEventBase.mAudioHwUser = i9;
                        break;
                    case 17:
                        this.mEventSample.setInterval(i9);
                        break;
                    case 18:
                        if (i9 == 0) {
                            this.mEnableSpeedReport = false;
                            this.mEventSample.stopRecord();
                        } else {
                            this.mEnableSpeedReport = true;
                            this.mEventSample.startRecord();
                        }
                        break;
                    case 19:
                        this.mEventSample.setMaxWindowSize(i9);
                        break;
                    default:
                        switch (i7) {
                            case 22:
                                this.mNetLevelIntervalMs = i9;
                                break;
                            case 23:
                                this.mNetLevelMaxCount = i9;
                                break;
                            case 24:
                                this.mBufferTimeout = i9;
                                break;
                            case 25:
                                this.mNetworkTimeout = i9;
                                break;
                            case 26:
                                this.mFeatureConfigs.mEnableBufferDirectly = i9;
                                break;
                            case 27:
                                this.mFeatureConfigs.mFirstBufEndMs = i9;
                                break;
                            default:
                                switch (i7) {
                                    case 29:
                                        this.mFeatureConfigs.mEnableVolumeBalance = i9;
                                        break;
                                    case 30:
                                        this.mFeatureConfigs.mEnableEngineLooper = i9;
                                        break;
                                    case 31:
                                        this.mFeatureConfigs.mEnableAutoRange = i9;
                                        break;
                                    case 32:
                                        this.mFeatureConfigs.mEnableHwDropNonRef = i9;
                                        break;
                                    case 33:
                                        this.mFeatureConfigs.mEnableHttps = i9;
                                        break;
                                    case 34:
                                        this.mFeatureConfigs.mEnableFallbackApi = i9;
                                        break;
                                    case 35:
                                        this.mFeatureConfigs.mEnableAsyncPosition = i9;
                                        break;
                                    case 36:
                                        this.mFeatureConfigs.mEnableLoadControl = i9;
                                        break;
                                    case 37:
                                        this.mFeatureConfigs.mRenderType = i9;
                                        break;
                                    case 38:
                                        this.mFeatureConfigs.mImageScaleType = i9;
                                        break;
                                    case 39:
                                        this.mFeatureConfigs.mAudioRenderType = i9;
                                        break;
                                    case 40:
                                        this.mFeatureConfigs.mSkipFindStreamInfo = i9;
                                        break;
                                    case 41:
                                        this.mFeatureConfigs.mEnableAsyncPrepare = i9;
                                        break;
                                    case 42:
                                        this.mFeatureConfigs.mCodecFrcLevel = i9;
                                        break;
                                    case 43:
                                        this.mFeatureConfigs.mEnableLazySeek = i9;
                                        break;
                                    case 44:
                                        this.mFeatureConfigs.mKeepFormatThreadAlive = i9;
                                        break;
                                    case 45:
                                        HashMap map = new HashMap(3);
                                        EventLoggerSource eventLoggerSource = this.mDataSource;
                                        int logValueInt = eventLoggerSource != null ? eventLoggerSource.getLogValueInt(67) : -1;
                                        map.put(t.f21490g, Integer.valueOf(i9));
                                        map.put("p", Integer.valueOf(logValueInt));
                                        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
                                        TTVideoEngineUtils.addToList(this.mRadiomodeList, new JSONObject(map).toString());
                                        break;
                                    case 46:
                                        this.mEnableMaskThread = i9;
                                        break;
                                    case 47:
                                        this.mEnableSubThread = i9;
                                        break;
                                    case 48:
                                        this.mEnableMask = i9;
                                        break;
                                    case 49:
                                        this.mEnableSub = i9;
                                        break;
                                    case 50:
                                        this.mEnableOptSubLoad = i9;
                                        break;
                                    case 62:
                                        this.mModelVersion = i9;
                                        break;
                                    case 100:
                                        this.mReportLevel = i9;
                                        this.mEventOneOpera.mReportSeek = enableReport(1);
                                        break;
                                    case 102:
                                        this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_REASON, Integer.valueOf(i9));
                                        break;
                                    case 104:
                                        this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_ERROR, Integer.valueOf(i9));
                                        break;
                                    case 129:
                                        this.mCorePoolSizeUpperLimit = i9;
                                        break;
                                    case 130:
                                        this.mCorepoolSizeBeforeGetEngine = i9;
                                        break;
                                    case 131:
                                        this.mCountOfEngineInUse = i9;
                                        break;
                                    case 132:
                                        this.mEngineHash = i9;
                                        break;
                                    case 133:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_ENABLE_SR_STRATEGY, Integer.valueOf(i9));
                                        this.mFeatureConfigs.mEnableSRStrategy = i9;
                                        break;
                                    case 134:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_ENABLE_ABR_SR, Integer.valueOf(i9));
                                        break;
                                    case 138:
                                        this.mEvent.mSRStrategyInfo.put("ss", Integer.valueOf(i9));
                                        break;
                                    case 139:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_FAIL_REASON, Integer.valueOf(i9));
                                        break;
                                    case 140:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_STRATEGY_MODE, Integer.valueOf(i9));
                                        break;
                                    case 142:
                                        this.mEvent.mExpirePlayCode = i9;
                                        break;
                                    case 143:
                                        this.mMaskRangeOpt = i9;
                                        break;
                                    case 144:
                                        this.mMaskEnableDataloader = i9;
                                        break;
                                    case 145:
                                        this.mMaskDelayLoading = i9;
                                        break;
                                    case 148:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_SATISFIED, Integer.valueOf(i9));
                                        break;
                                    case 149:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_USE_TEXTURE, Integer.valueOf(i9));
                                        break;
                                    case 150:
                                        this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_OPEN, Integer.valueOf(i9));
                                        break;
                                    case 155:
                                        VideoEventOneOpera videoEventOneOpera = this.mEventOneOpera;
                                        if (videoEventOneOpera != null) {
                                            videoEventOneOpera.setLoadTypeWhenSeek(i9);
                                        }
                                        break;
                                    case 172:
                                        this.mEvent.mVModelHasFallbackApi = i9 == 1;
                                        break;
                                    case 173:
                                        this.mEvent.enableMDLOnFirstPlay = i9;
                                        break;
                                    case 174:
                                        this.mEvent.mMdlInvalidCode = i9;
                                        break;
                                    case 175:
                                        this.mEvent.mMdlInitializeState = i9;
                                        break;
                                    case 177:
                                        this.mNetSpeedForAudio = i9 > 0;
                                        break;
                                    case 178:
                                        this.mEvent.mVideoAbnormalCode = i9;
                                        break;
                                    case 179:
                                        this.mEvent.mVideoAbnormalInterval = i9;
                                        break;
                                    case 180:
                                        this.mEvent.mVideoAbnormalStrategy = i9;
                                        break;
                                    case 181:
                                        this.mEvent.miss_reason = i9;
                                        break;
                                    case 182:
                                        this.mEvent.miss_reason_dv = i9;
                                        break;
                                    case 183:
                                        this.mEvent.miss_reason_da = i9;
                                        break;
                                    case 184:
                                        this.mVRTracker.setVideoStyle(i9);
                                        break;
                                    case 185:
                                        this.mVRTracker.setDimension(i9);
                                        break;
                                    case 186:
                                        this.mVRTracker.setProjectStyle(i9);
                                        break;
                                    case 187:
                                        this.mVRTracker.setViewSize(i9);
                                        break;
                                    default:
                                        switch (i7) {
                                            case 79:
                                                this.mEnableNNSR = i9;
                                                break;
                                            case 80:
                                                this.mReadCacheMode = i9;
                                                break;
                                            case 81:
                                                this.mPreRangeOff = i9;
                                                break;
                                            default:
                                                switch (i7) {
                                                    case 89:
                                                        this.mEvent.color_trc = i9;
                                                        break;
                                                    case 90:
                                                        if (i9 > 0) {
                                                            FeatureConfigs featureConfigs = this.mFeatureConfigs;
                                                            featureConfigs.mHDRType = i9 | featureConfigs.mHDRType;
                                                        }
                                                        break;
                                                    case 91:
                                                        this.mFeatureConfigs.mEnableABRStartup = i9;
                                                        break;
                                                    case 92:
                                                        if (i9 > 0) {
                                                            this.mFeatureConfigs.mEnableThreadPriority = i9;
                                                        }
                                                        break;
                                                    case 93:
                                                        this.mFeatureConfigs.mEnableSmoothClock = i9;
                                                        break;
                                                    case 94:
                                                        this.mFeatureConfigs.mDisableSplitVoice = i9;
                                                        break;
                                                    case 95:
                                                        this.mHardwareConfType = i9;
                                                        break;
                                                    case 96:
                                                        this.mFeatureConfigs.mEnableStrategyCenter = i9;
                                                        break;
                                                    case 97:
                                                        this.mFeatureConfigs.mEnableOutletDropLimit = i9;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setIsEnableABR(int i7) {
        this.mEventBase.is_enable_abr = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setIsMultiDimensionsInput(int i7) {
        this.mEventBase.is_multi_dimensionsInput = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setIsMultiDimensionsOut(int i7) {
        this.mEventBase.is_multi_dimensions = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setIsVideoModelCache(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.useVideoModelCache = i7;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setLoggerTimes(int i7) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        switch (i7) {
            case 63:
                if (this.setds_t <= 0) {
                    this.setds_t = jCurrentTimeMillis;
                }
                break;
            case 64:
                VideoEventOnePlay videoEventOnePlay = this.mEvent;
                if (videoEventOnePlay.pt_new <= 0) {
                    videoEventOnePlay.pt_new = jCurrentTimeMillis;
                }
                break;
            case 65:
                if (this.prepare_before_play_t <= 0) {
                    this.prepare_before_play_t = jCurrentTimeMillis;
                }
                break;
            default:
                switch (i7) {
                    case 169:
                        VideoEventOneOpera videoEventOneOpera = this.mEventOneOpera;
                        if (videoEventOneOpera != null) {
                            videoEventOneOpera.setSeekCompleteTime(jCurrentTimeMillis);
                        }
                        break;
                    case 170:
                        VideoEventOneOpera videoEventOneOpera2 = this.mEventOneOpera;
                        if (videoEventOneOpera2 != null) {
                            videoEventOneOpera2.setSeekLoadingBeginTime(jCurrentTimeMillis);
                        }
                        break;
                    case 171:
                        VideoEventOneOpera videoEventOneOpera3 = this.mEventOneOpera;
                        if (videoEventOneOpera3 != null) {
                            videoEventOneOpera3.setSeekLoadingEndTime(jCurrentTimeMillis);
                        }
                        break;
                }
                break;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setLongOption(int i7, long j) {
        if (i7 == 21) {
            this.mBitrate = j;
        }
        if (i7 == 56) {
            this.mAudioBitrate = j;
            return;
        }
        if (i7 == 101) {
            this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_BITRATE, Long.valueOf(j));
            return;
        }
        if (i7 == 103) {
            this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_SPEED, Long.valueOf(j));
            return;
        }
        if (i7 == 147) {
            this.mMaskFileSize = j;
            return;
        }
        if (i7 == 87) {
            this.mEvent.httpResponseT = j;
            return;
        }
        if (i7 == 88) {
            this.mEvent.player_prepared_time = j;
            return;
        }
        if (i7 == 98) {
            this.mEvent.mVideoStreamDuration = j;
            this.mEventOneOutSync.mVideoStreamDuration = j;
            return;
        }
        if (i7 == 99) {
            this.mEvent.mAudioStreamDuration = j;
            this.mEventOneOutSync.mAudioStreamDuration = j;
            return;
        }
        if (i7 == 136) {
            this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_BITRATE_BEFORE_DOWNGRADE, Long.valueOf(j));
            return;
        }
        if (i7 == 137) {
            this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_BITRATE_AFTER_DOWNGRADE, Long.valueOf(j));
            return;
        }
        switch (i7) {
            case 66:
                this.mEvent.a_dns_start_t = j;
                break;
            case 67:
                this.mEvent.formater_create_t = j;
                break;
            case 68:
                this.mEvent.avformat_open_t = j;
                break;
            case 69:
                this.mEvent.demuxer_create_t = j;
                break;
            case 70:
                this.mEvent.dec_create_t = j;
                break;
            case 71:
                this.mEvent.outlet_create_t = j;
                break;
            case 72:
                this.mEvent.v_dec_start_t = j;
                break;
            case 73:
                this.mEvent.a_dec_start_t = j;
                break;
            case 74:
                this.mEvent.v_dec_opened_t = j;
                break;
            case 75:
                this.mEvent.a_dec_opened_t = j;
                break;
            case 76:
                this.mEvent.v_render_f_t = j;
                break;
            case 77:
                this.mEvent.a_render_f_t = j;
                break;
            case 78:
                this.mEvent.demuxer_begin_t = j;
                break;
            default:
                switch (i7) {
                    case 82:
                        this.mEvent.sub_load_finish_t = j;
                        break;
                    case 83:
                        this.mEvent.sub_req_finish_t = j;
                        break;
                    case 84:
                        this.mEvent.mask_open_t = j;
                        break;
                    case 85:
                        this.mEvent.mask_opened_t = j;
                        break;
                    default:
                        switch (i7) {
                            case 105:
                                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_SELECT_BEGIN, Long.valueOf(j));
                                break;
                            case 106:
                                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_SELECT_END, Long.valueOf(j));
                                break;
                            case 107:
                                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_ON_BEFORE_BEGIN, Long.valueOf(j));
                                break;
                            case 108:
                                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_ON_BEFORE_END, Long.valueOf(j));
                                break;
                            case 109:
                                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_ON_AFTER_BEGIN, Long.valueOf(j));
                                break;
                            case 110:
                                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_ON_AFTER_END, Long.valueOf(j));
                                break;
                            default:
                                switch (i7) {
                                    case 120:
                                        this.mEvent.v_http_open_t = j;
                                        break;
                                    case 121:
                                        this.mEvent.a_http_open_t = j;
                                        break;
                                    case 122:
                                        this.mEvent.v_tran_open_t = j;
                                        break;
                                    case 123:
                                        this.mEvent.a_tran_open_t = j;
                                        break;
                                    case 124:
                                        this.mEvent.v_sock_create_t = j;
                                        break;
                                    case 125:
                                        this.mEvent.a_sock_create_t = j;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setLooping(boolean z3) {
        this.mLooping = z3;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setMaskErrorCode(int i7) {
        this.mMaskErrc = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setMaskUrl(String str) {
        this.mMaskURL = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setMediaCodecRender(int i7) {
        this.mMediaCodecRender = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setNetWorkTryCount(int i7) {
        this.mNetWorkTryCount = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setNetworkSpeedFrom(double d9, int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        if (i7 == 0) {
            videoEventOnePlay.firstFrameSpeed = d9;
        } else {
            if (i7 != 1) {
                return;
            }
            videoEventOnePlay.playEndSpeed = d9;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setP2PCDNType(int i7) {
        this.mEventBase.setP2PCDNType(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setP2PSDKVersion(String str) {
        if (str != null) {
            this.mP2PSDKVersion = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setP2PUrl(String str) {
        if (str != null) {
            this.mP2PUrl = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlayAPIVersion(int i7, String str) {
        this.mApiVer = i7;
        this.mAuth = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlayType(int i7) {
        this.mEventBase.mPlayType = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlaybackParams(PlaybackParams playbackParams) {
        if (this.mEvent == null) {
            return;
        }
        float speed = playbackParams.getSpeed();
        HashMap map = new HashMap(3);
        map.put("AFMode", Integer.valueOf(playbackParams.getAudioFallbackMode()));
        map.put(TextureRenderKeys.KEY_IS_PITCH, Float.valueOf(playbackParams.getPitch()));
        map.put("speed", Float.valueOf(speed));
        this.mPlaybackParams = map;
        if (this.mEventBase.mPlaySpeed != speed || this.mPlaySpeedList.isEmpty()) {
            this.mEventBase.mPlaySpeed = speed;
            HashMap map2 = new HashMap(3);
            EventLoggerSource eventLoggerSource = this.mDataSource;
            int logValueInt = eventLoggerSource != null ? eventLoggerSource.getLogValueInt(67) : -1;
            map2.put("to", Float.valueOf(this.mEventBase.mPlaySpeed));
            map2.put("p", Integer.valueOf(logValueInt));
            map2.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
            TTVideoEngineUtils.addToList(this.mPlaySpeedList, new JSONObject(map2).toString());
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlayerCreatedT(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null || videoEventOnePlay.player_created_t > 0) {
            return;
        }
        videoEventOnePlay.player_created_t = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlayerHostAddr(String str) {
        if (this.mEvent == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.mEvent.internalIP = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlayerSurface(String str) {
        if (TextUtils.isEmpty(this.mPlayerSurfaceCode)) {
            this.mPlayerSurfaceCode = str;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setPlayerViewSize(int i7, int i9) {
        this.mViewSizeMonitor.setSize(i7, i9);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setProxyUrl(String str) {
        this.mProxyUrl = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setReceiveFirstAudioFrameTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.receiveFirstAudioFrameT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setReceiveFirstVideoFrameTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.receiveFirstVideoFrameT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSRPreloadInfo(Map<String, Object> map) {
        this.mEvent.mSRPreloadInfo = map;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSRStrategyInfo(SRStrategy sRStrategy) {
        this.mEvent.mSRStrategyInfo.putAll(sRStrategy.getStrategyInfo());
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSourceRefreshLog(JSONObject jSONObject) {
        this.mEvent.mSourceRefreshLog = jSONObject;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSourceType(int i7, String str) {
        if (i7 == 0) {
            this.mIsLocal = true;
        }
        this.mEventBase.setSourceType(i7, str);
        this.mPlayCount = 0;
        _setDefaultExitReason(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSpeedPredictorAlgoType(int i7) {
        this.mEventBase.speed_predict_type = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSrAlgorithm(int i7) {
        this.mSrMonitor.setAlgorithm(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSrScaleType(int i7) {
        this.mSrMonitor.setSrScaleType(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setStartPlayHeight(int i7) {
        this.mHeight = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setStartPlayWidth(int i7) {
        this.mWidth = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setStartTime(int i7) {
        this.mStartTime = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setStringOption(int i7, String str) {
        switch (i7) {
            case 15:
                this.mEvent.log_id = str;
                break;
            case 53:
                this.mEventBase.mOriginVid = str;
                break;
            case 86:
                this.mEventBase.mDNSType = str;
                break;
            case 113:
                PortraitNetworkScore.NetworkQualityAlgorithm networkQualityAlgorithm = this.mNetworkQualityAlgorithm;
                if (networkQualityAlgorithm == null) {
                    this.mNetworkQualityVar = str;
                } else {
                    networkQualityAlgorithm.setStringOption(4, str);
                }
                break;
            case 128:
                this.mFromEnginePool = str;
                break;
            case 135:
                try {
                    this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_STRATEGY_CONFIG, new JSONObject(str));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 141:
                this.mEvent.mGearStrategyInfo.put(IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, str);
                break;
            case 146:
                this.mMaskFileHash = str;
                break;
            case 151:
                try {
                    this.mEvent.mSRStrategyInfo.put(SRStrategy.KEY_SR_MEDIA_INFO, new JSONArray(str));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
            case 152:
                this.mEvent.mVideoFileHash = str;
                break;
            case 153:
                this.mEvent.mAudioFileHash = str;
                break;
            case 154:
                this.mEventBase.mMediaID = str;
                break;
            case 156:
                this.mEvent.mMDLGroupId = str;
                break;
            case 161:
                this.mEvent.mTrVersion = str;
                break;
            case 163:
                this.mTrPerEffectAverageTime = str;
                break;
            case 165:
                this.mTrEffectErrorCode = str;
                break;
            case 176:
                this.mEvent.mMdlInitializeError = str;
                break;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSubTag(String str) {
        if (this.mEventBase == null || str == null || str.isEmpty()) {
            return;
        }
        this.mEventBase.mSubTag = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSubtitleError(String str) {
        this.mSubError = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSubtitleIdsCount(int i7) {
        this.mSubIdsCount = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSubtitleRequestUrl(String str) {
        this.mSubReqURL = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSurface(String str) {
        if (TextUtils.isEmpty(this.mSurfaceCode)) {
            this.mSurfaceCode = str;
        }
        if (this.mSurfaceSetTime <= 0) {
            this.mSurfaceSetTime = System.currentTimeMillis();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSurfaceBegin() {
        if (!TTVideoEngine.sBuryDataOptimize && this.mSetSurfaceTimeList.size() <= 20 && this.mSetSurfaceBeginT <= 0) {
            this.mSetSurfaceBeginT = System.currentTimeMillis();
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSurfaceEnd() {
        if (TTVideoEngine.sBuryDataOptimize || this.mSetSurfaceBeginT <= 0 || TextUtils.isEmpty(this.mSetSurfaceType)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mSetSurfaceBeginT;
        HashMap map = new HashMap(1);
        map.put(this.mSetSurfaceType, Long.valueOf(jCurrentTimeMillis));
        this.mSetSurfaceTimeList.add(map.toString());
        this.mSetSurfaceBeginT = -2147483648L;
        this.mSetSurfaceType = null;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setSurfaceSourceType(String str) {
        if (TextUtils.isEmpty(str) || this.mSetSurfaceType != null) {
            return;
        }
        this.mSetSurfaceType = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setTag(String str) {
        if (this.mEventBase == null || str == null || str.isEmpty()) {
            return;
        }
        this.mEventBase.mTag = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setTextureRenderError(String str) {
        if (this.mEvent == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.mEvent.textureRenderErrorMsg = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setTraceID(String str) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.traceID = str;
        }
        this.mEventBase.mTraceID = str;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setTranConnectTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.tranConnectT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setTranFirstPacketTime(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.tranFirstPacketT = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setUploadLogEnabled(boolean z3) {
        this.mUploadLogEnabled = z3;
        this.mEventBase.isUploadLogEnabled = z3;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVUArray(ArrayList arrayList) {
        this.mVUArray = arrayList;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVideoBufferLength(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.videoBufferLength = (int) j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVideoCacheSize(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.vpls = j;
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVrDisplayDistance(float f5) {
        HashMap map = new HashMap(2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("distc", Float.valueOf(f5));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(jCurrentTimeMillis));
        this.mVrDistanceList.add(new JSONObject(map).toString());
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVrDisplayFrameRate(float f5) {
        this.mVrFrameRate = f5;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVrHeadMovementDelay(long j) {
        this.mVrHeadMovementDelay = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setVrScreenRefreshRate(int i7) {
        this.mVrScreenRefreshRate = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void showedFirstAVSyncVideoFrame(long j) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay.vt <= 0 || videoEventOnePlay.v_first_sync_t > 0) {
            return;
        }
        videoEventOnePlay.v_first_sync_t = j;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void showedFirstFrame() {
        if (this.mDataSource != null) {
            this.mDataSource.onInfo(2, _getFirstFrameSplitInfo());
            VideoEventOnePlay videoEventOnePlay = this.mEvent;
            if (videoEventOnePlay != null) {
                videoEventOnePlay.mStSpeed = TTVideoEngine.getNetworkSpeedFromPredictor();
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void showedOneFrame() {
        if (this.mState != 4 || this.mLeave) {
            this.mState = 2;
            this.mLeave = false;
            if (this.mIsReplay == 1) {
                VideoEventOnePlay videoEventOnePlay = this.mEvent;
                if (videoEventOnePlay.prepare_end_time <= 0) {
                    videoEventOnePlay.prepare_end_time = System.currentTimeMillis();
                }
            }
            VideoEventOnePlay videoEventOnePlay2 = this.mEvent;
            if (videoEventOnePlay2.vt <= 0) {
                videoEventOnePlay2.vt = System.currentTimeMillis();
                VideoEventOneEvent videoEventOneEvent = this.mEventOneEvent;
                if (videoEventOneEvent != null) {
                    videoEventOneEvent.showedFirstFrame();
                }
                VideoEventOneOutSync videoEventOneOutSync = this.mEventOneOutSync;
                if (videoEventOneOutSync != null) {
                    videoEventOneOutSync.showedFirstFrame();
                }
                VideoEventOneNoRender videoEventOneNoRender = this.mEventOneNoRender;
                if (videoEventOneNoRender != null) {
                    videoEventOneNoRender.showedFirstFrame();
                }
                this.mEventBase.showedOneFrame();
                EventLoggerSource eventLoggerSource = this.mDataSource;
                if (eventLoggerSource != null) {
                    this.mEvent.mVideoCodecProfile = eventLoggerSource.getLogValueInt(63);
                    this.mEvent.mAudioCodecProfile = this.mDataSource.getLogValueInt(64);
                }
                if (this.mAsyncInit == 1 && this.mDataSource.getLogValueInt(97) == 0) {
                    this.mAsyncInit = -1;
                }
            }
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_PLAYING, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void stop(int r11) {
        /*
            r10 = this;
            com.ss.ttvideoengine.log.BrightnessMonitor r0 = r10.mBrightMonitor
            r0.stop()
            com.ss.ttvideoengine.log.HeadsetStateHistory r0 = r10.mHeadsetStateHistory
            r0.stop()
            int r0 = r10.mState
            if (r0 != 0) goto Lf
            return
        Lf:
            long r0 = java.lang.System.currentTimeMillis()
            int r2 = r10.mState
            r3 = 4
            java.lang.String r4 = "exit"
            r5 = 0
            if (r2 != r3) goto L22
            com.ss.ttvideoengine.log.VideoEventOneOpera r2 = r10.mEventOneOpera
            r2.endSeek(r4, r5)
            r2 = r5
            goto L23
        L22:
            r2 = 1
        L23:
            int r3 = r10.mState
            r6 = 3
            if (r3 != r6) goto L32
            com.ss.ttvideoengine.log.VideoEventOneEvent r2 = r10.mEventOneEvent
            r2.movieStallEnd(r4)
            com.ss.ttvideoengine.log.VideoEventOnePlay r2 = r10.mEvent
            r2.lastBufferEndT = r0
            r2 = r5
        L32:
            r10.mState = r5
            boolean r3 = r10.mLeave
            r6 = 0
            if (r3 == 0) goto L51
            com.ss.ttvideoengine.log.VideoEventOnePlay r3 = r10.mEvent
            long r8 = r3.pt_new
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 <= 0) goto L51
            long r8 = r3.vt
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 > 0) goto L51
            long r8 = r3.lt
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 > 0) goto L55
            r3.lt = r0
            goto L55
        L51:
            com.ss.ttvideoengine.log.VideoEventOnePlay r3 = r10.mEvent
            r3.et = r0
        L55:
            if (r2 == 0) goto L5c
            com.ss.ttvideoengine.log.VideoEventBase r0 = r10.mEventBase
            r0.movieFinish()
        L5c:
            boolean r0 = r10.mAVOutSyncing
            if (r0 == 0) goto L76
            com.ss.ttvideoengine.log.EventLoggerSource r0 = r10.mDataSource
            if (r0 == 0) goto L6c
            r1 = 67
            int r0 = r0.getLogValueInt(r1)
            long r0 = (long) r0
            goto L6e
        L6c:
            r0 = -1
        L6e:
            com.ss.ttvideoengine.log.VideoEventOneOutSync r2 = r10.mEventOneOutSync
            int r0 = (int) r0
            r2.AVOutSyncEnd(r0, r4)
            r10.mAVOutSyncing = r5
        L76:
            com.ss.ttvideoengine.log.VideoEventOnePlay r0 = r10.mEvent
            long r0 = r0.playerFirstFrameT
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 > 0) goto L88
            java.util.Map r0 = r10._getFirstFrameSplitInfo()
            com.ss.ttvideoengine.log.EventLoggerSource r1 = r10.mDataSource
            r2 = 2
            r1.onInfo(r2, r0)
        L88:
            r10._upload(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.log.VideoEventLoggerV2.stop(int):void");
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void switchResolution(String str, String str2, boolean z3) {
        if (z3) {
            if (this.mState == 4) {
                this.mEventOneOpera.endSeek("switch", 0);
            }
            if (this.mState == 3) {
                this.mEventOneEvent.movieStallEnd("switch");
                this.mEvent.lastBufferEndT = System.currentTimeMillis();
            }
        }
        if (this.mAVOutSyncing) {
            this.mEventOneOutSync.AVOutSyncEnd((int) (this.mDataSource != null ? r2.getLogValueInt(67) : -1L), "switch");
            this.mAVOutSyncing = false;
        }
        this.mEvent.et = System.currentTimeMillis();
        if (!str.equals(str2)) {
            this.mSwitchResolutionCount++;
        }
        this.mEventBase.configResolution(str, str2);
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.lastResolutionStartT = System.currentTimeMillis();
        }
        if (z3) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_SWITCH, true);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void switchResolutionEnd(boolean z3) {
        if (z3) {
            if (this.mState == 4) {
                this.mEventOneOpera.endSeek("wait", 0);
            }
            if (this.mState == 3) {
                this.mState = 2;
            }
        }
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.lastResolutionEndT = System.currentTimeMillis();
            VideoEventOnePlay videoEventOnePlay2 = this.mEvent;
            long j = videoEventOnePlay2.lastResolutionStartT;
            if (j > 0) {
                long j9 = videoEventOnePlay2.lastResolutionEndT - j;
                EventLoggerSource eventLoggerSource = this.mDataSource;
                int logValueInt = eventLoggerSource != null ? eventLoggerSource.getLogValueInt(67) : -1;
                HashMap map = new HashMap(5);
                map.put("to", this.mEventBase.mCurrentResolution);
                map.put("p", Integer.valueOf(logValueInt));
                map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
                map.put(t.j, Long.valueOf(j9));
                map.put("seam", Boolean.valueOf(z3));
                TTVideoEngineUtils.addToList(this.mResolutionList, new JSONObject(map).toString());
            }
        }
        if (z3) {
            _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_SWITCH, false);
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void updateGlobalNetworkSpeed(long j, long j9, int i7) {
        if (i7 == this.mNetSpeedUpdateInterval || i7 == -1) {
            synchronized (TAG) {
                TTVideoEngineLog.d(TAG, "global speed size:" + j + ", time:" + j9 + ", totalsize:" + this.mMDLDownloadSize + ", totaltime:" + this.mMDLDownloadTime);
                this.mMDLDownloadSize = this.mMDLDownloadSize + j;
                this.mMDLDownloadTime = this.mMDLDownloadTime + j9;
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void updateMultiNetworkSpeed(final String str) {
        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventLoggerV2.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (VideoEventLoggerV2.TAG) {
                    try {
                        try {
                            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("data");
                            long jMax = 0;
                            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                                JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.getJSONObject(i7).optJSONArray("downinfo");
                                if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                    for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                                        JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i9);
                                        long jOptLong = jSONObject.optLong("size");
                                        long jOptLong2 = jSONObject.optLong("costTime");
                                        if (jOptLong != 0 || jOptLong2 != -1) {
                                            VideoEventLoggerV2.this.mMDLDownloadSize += jOptLong;
                                            jMax = Math.max(jMax, jOptLong2);
                                        }
                                    }
                                }
                            }
                            VideoEventLoggerV2.this.mMDLDownloadTime = jMax;
                            TTVideoEngineLog.d(VideoEventLoggerV2.TAG, "update multi speed size:" + VideoEventLoggerV2.this.mMDLDownloadSize + ", time:" + VideoEventLoggerV2.this.mMDLDownloadTime);
                        } catch (Exception e2) {
                            TTVideoEngineLog.e(VideoEventLoggerV2.TAG, "update networkspeed error " + e2.toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void updateNetworkSpeedPredictorSampleMutiValue(SpeedPredictorResultCollection speedPredictorResultCollection, SpeedPredictorResultCollection speedPredictorResultCollection2, long j) {
        VideoEventSampleRecord videoEventSampleRecord;
        if (speedPredictorResultCollection == null || speedPredictorResultCollection2 == null || (videoEventSampleRecord = this.mEventSample) == null) {
            return;
        }
        videoEventSampleRecord.updateNetworkMutiSpeed(speedPredictorResultCollection, speedPredictorResultCollection2, j);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void updateNetworkSpeedPredictorSampleValue(String str, String str2, float f5, float f10, float f11, float f12, long j, Map<String, String> map, Map<String, String> map2) {
        VideoEventSampleRecord videoEventSampleRecord = this.mEventSample;
        if (videoEventSampleRecord == null) {
            return;
        }
        videoEventSampleRecord.updateNetworkSpeed(str, str2, f5, f10, f11, f12, j, map, map2);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void updateVideoInfo(VideoModel videoModel) {
        updateVideoInfo((IVideoModel) videoModel);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void useAsyncInit(int i7, int i9) {
        this.mAsyncInit = i7;
        this.mAsyncCodecId = i9;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void useCodecPool(int i7) {
        this.mUseCodecPool = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void useHardwareDecode(int i7) {
        this.mEventBase.useVideoHW(i7);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void useTextureRender(int i7) {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.textureRender = i7;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void validateVideoMetaInfoFail(Error error) {
        this.mEvent.hijack = 1;
        this.mErrorInfo.add(error);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void watchFinish() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay == null) {
            return;
        }
        videoEventOnePlay.finish = 1;
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void fetchInfoComplete(IVideoModel iVideoModel, Error error) {
        if (iVideoModel != null) {
            updateVideoInfo(iVideoModel);
            VideoEventOnePlay videoEventOnePlay = this.mEvent;
            if (videoEventOnePlay.vt <= 0) {
                videoEventOnePlay.at = System.currentTimeMillis();
            }
            this.mFetchComplete = true;
            int i7 = this.mEvent.dnsModule;
            if (i7 == 1) {
                _recordExitReason(VideoEventOnePlay.EXIT_CODE_BEFORE_DNS_PARSED, true);
            } else if (i7 == 0) {
                _recordExitReason(-1004, true);
            }
        }
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void setFeed(VideoModel videoModel) {
        setFeed((IVideoModel) videoModel);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void updateVideoInfo(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        this.mEventBase.setVideoInfo(iVideoModel);
        this.mVideoModel = iVideoModel;
        this.mLabelUsage.updateByVideoModel(iVideoModel);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    @Deprecated
    public void switchResolution() {
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        if (videoEventOnePlay != null) {
            videoEventOnePlay.lastResolutionStartT = System.currentTimeMillis();
        }
        _recordExitReason(VideoEventOnePlay.EXIT_CODE_AFTER_SWITCH, true);
    }

    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    public void movieFinish(int i7, String str) {
        boolean z3;
        boolean z7 = false;
        if (this.mState == 4) {
            this.mEventOneOpera.endSeek("error", 0);
            z3 = false;
        } else {
            z3 = true;
        }
        if (this.mState == 3) {
            this.mEventOneEvent.movieStallEnd("error");
            this.mEvent.lastBufferEndT = System.currentTimeMillis();
        } else {
            z7 = z3;
        }
        this.mState = 5;
        if (z7) {
            this.mEventBase.movieFinish();
        }
        VideoEventOnePlay videoEventOnePlay = this.mEvent;
        videoEventOnePlay.vsc = i7;
        videoEventOnePlay.vscMessage = str;
        movieFinish(5);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    @Override // com.ss.ttvideoengine.log.IVideoEventLogger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void movieFinish(int r8) {
        /*
            r7 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 5
            r3 = 0
            if (r8 == r2) goto L2d
            int r2 = r7.mState
            r4 = 4
            java.lang.String r5 = "wait"
            if (r2 != r4) goto L16
            com.ss.ttvideoengine.log.VideoEventOneOpera r2 = r7.mEventOneOpera
            r2.endSeek(r5, r3)
            r2 = r3
            goto L17
        L16:
            r2 = 1
        L17:
            int r4 = r7.mState
            r6 = 3
            if (r4 != r6) goto L26
            com.ss.ttvideoengine.log.VideoEventOneEvent r2 = r7.mEventOneEvent
            r2.movieStallEnd(r5)
            com.ss.ttvideoengine.log.VideoEventOnePlay r2 = r7.mEvent
            r2.lastBufferEndT = r0
            r2 = r3
        L26:
            if (r2 == 0) goto L2d
            com.ss.ttvideoengine.log.VideoEventBase r2 = r7.mEventBase
            r2.movieFinish()
        L2d:
            boolean r2 = r7.mAVOutSyncing
            if (r2 == 0) goto L49
            com.ss.ttvideoengine.log.EventLoggerSource r2 = r7.mDataSource
            if (r2 == 0) goto L3d
            r4 = 67
            int r2 = r2.getLogValueInt(r4)
            long r4 = (long) r2
            goto L3f
        L3d:
            r4 = -1
        L3f:
            com.ss.ttvideoengine.log.VideoEventOneOutSync r2 = r7.mEventOneOutSync
            int r4 = (int) r4
            java.lang.String r5 = "finish"
            r2.AVOutSyncEnd(r4, r5)
            r7.mAVOutSyncing = r3
        L49:
            boolean r2 = r7.mLeave
            if (r2 == 0) goto L5a
            com.ss.ttvideoengine.log.VideoEventOnePlay r2 = r7.mEvent
            long r3 = r2.vt
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L5a
            r2.lt = r0
            goto L5e
        L5a:
            com.ss.ttvideoengine.log.VideoEventOnePlay r2 = r7.mEvent
            r2.et = r0
        L5e:
            r7._upload(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.log.VideoEventLoggerV2.movieFinish(int):void");
    }
}
