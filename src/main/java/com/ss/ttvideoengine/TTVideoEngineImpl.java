package com.ss.ttvideoengine;

import A0.j;
import D.m;
import F0.r;
import H0.k;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.RunnableC1022d;
import com.applovin.impl.N;
import com.bytedance.vcloud.abrmodule.ABRAudioStream;
import com.bytedance.vcloud.abrmodule.ABRBufferInfo;
import com.bytedance.vcloud.abrmodule.ABRConfig;
import com.bytedance.vcloud.abrmodule.ABRResult;
import com.bytedance.vcloud.abrmodule.ABRVideoStream;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.bytedance.vcloud.abrmodule.IABRModule;
import com.bytedance.vcloud.abrmodule.IABRModuleSpeedRecord;
import com.bytedance.vcloud.abrmodule.IBufferInfo;
import com.bytedance.vcloud.abrmodule.IPlayStateSupplier;
import com.bytedance.vcloud.abrmodule.ISegmentInfo;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vodsetting.Module;
import com.google.android.gms.common.util.GmsVersion;
import com.just.agentweb.DefaultWebClient;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderConfig;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttm.player.ABRStrategy;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.FrameMetadataListener;
import com.ss.ttm.player.HLSChooseStreamInterface;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MaskInfo;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.NativeAudioProcessor;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.SubInfo;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttm.player.TraitObject;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.ss.ttvideoengine.VideoInfoCollector;
import com.ss.ttvideoengine.VideoModelCache;
import com.ss.ttvideoengine.abr.SegmentInfo;
import com.ss.ttvideoengine.configcenter.ConfigItemFactory;
import com.ss.ttvideoengine.configcenter.EngineConfig;
import com.ss.ttvideoengine.configcenter.IEngineConfig;
import com.ss.ttvideoengine.configcenter.OptionHolder;
import com.ss.ttvideoengine.configcenter.PlayerConfigExecutor;
import com.ss.ttvideoengine.database.VideoModelDBManager;
import com.ss.ttvideoengine.drm.DrmUtils;
import com.ss.ttvideoengine.fetcher.FetcherApiHelper;
import com.ss.ttvideoengine.fetcher.FetcherMaker;
import com.ss.ttvideoengine.fetcher.SubInfoFetcher;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.fetcher.mdlfethcer.FetcherMakerNew;
import com.ss.ttvideoengine.fetcher.mdlfethcer.MDLFetcherListener;
import com.ss.ttvideoengine.log.EngineInstanceHolder;
import com.ss.ttvideoengine.log.EventLoggerSource;
import com.ss.ttvideoengine.log.ExternVideoLoggerListener;
import com.ss.ttvideoengine.log.HeadsetStateMonitor;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.log.VideoEventBase;
import com.ss.ttvideoengine.log.VideoEventLoggerV2;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.log.VideoEventOneNoRender;
import com.ss.ttvideoengine.metrics.IMediaMetrics;
import com.ss.ttvideoengine.model.DubbedInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.IntertrustDrmHelper;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.ChannelSelect;
import com.ss.ttvideoengine.net.DNSCompletionListener;
import com.ss.ttvideoengine.net.DNSParser;
import com.ss.ttvideoengine.net.NetUtils;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.playermetrcis.PlayerMetrics;
import com.ss.ttvideoengine.portrait.PortraitEngine;
import com.ss.ttvideoengine.preloader.TTAVPreloaderItem;
import com.ss.ttvideoengine.selector.gracie.GracieSelector;
import com.ss.ttvideoengine.selector.shift.SpeedShiftConfig;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConfig;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;
import com.ss.ttvideoengine.source.strategy.CodecStrategyAdapter;
import com.ss.ttvideoengine.source.strategy.SmartUrlFetcher;
import com.ss.ttvideoengine.strategrycenter.StrategyCenter;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.refresh.TTVideoEngineSourceRefreshStrategy;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.superresolution.SRStrategyConfig;
import com.ss.ttvideoengine.utils.DisplayMode;
import com.ss.ttvideoengine.utils.EngineException;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.FormatProvider;
import com.ss.ttvideoengine.utils.IPlayDurationManager;
import com.ss.ttvideoengine.utils.MDLExtraInfoHelper;
import com.ss.ttvideoengine.utils.PlayDurationManager;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import com.ss.ttvideoengine.utils.TimeService;
import com.vungle.ads.internal.model.AdPayload;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes4.dex */
public class TTVideoEngineImpl extends TTVideoEngineInternal implements TTVideoEngineInterface {
    private static final String BASH_PREFIX_NAME = "mem://bash";
    private static final String ERROR_MSG_ENCRYPT_VIDEO_NOT_SUPPORT = "Player can't decode encryted video";
    private static final String EXO_PLAYER_VERSION = "5.0";
    private static final String HEADER_ENGINE_ID = "Engine-ID";
    private static final String HEADER_IS_FALLBACK_API_RETRY = "X-Tt-Fapi";
    private static final String HEADER_IS_FILE_SIZE = "X-VideoModel-FSize";
    private static final String HEADER_IS_FIRST_FRAME_SEC = "X-PCDN-FRange-Sec";
    private static final String HEADER_IS_FIRST_RANGE_SIZE = "X-PCDN-FRange-Size";
    private static final String HEADER_IS_HOST = "Host";
    private static final String HEADER_IS_KEY_TOKEN = "X-Key-Token";
    private static final String HEADER_IS_MDL_GROUP_ID = "X-Tt-GroupId";
    private static final String HEADER_IS_SPEEDTEST = "X-SpeedTest-TimeInternal";
    private static final String HEADER_IS_SUBTAG = "X-Tt-SubTag";
    private static final String HEADER_IS_TAG = "X-Tt-Tag";
    private static final String HEADER_IS_TRACEID = "X-Tt-Traceid";
    private static final String HEADER_IS_VDPDISK = "X-Tt-VdpIo";
    private static final String HLS_MEM_PREFIX_NAME = "mem://hls";
    private static final int MAX_LOG_LINE_LENGTH = 3900;
    private static final String OWN_LITE_PLAYER_VERSION = "4.0";
    private static final String OWN_PLAYER_VERSION = "3.0";
    private static final String OWN_PLAYER_VERSION_BETA = "3.0-beta";
    private static final String OWN_PLAYER_VERSION_PLAYER3 = "3.3";
    private static final int PLAY_TYPE_LIVE = 1;
    private static final int PLAY_TYPE_VIDEO = 0;
    private static final int PLAY_URL_EXPIRE_TIME = 2400;
    private static final String SDK_VERSION = "1.10.172.31-standard";
    private static final String SERVER_LOG_VERSION = "5.6";
    private static final String SYS_PLAYER_VERSION = "1.0";
    private static final String TAG = "TTVideoEngine";
    private static String mAppPath = null;
    private static boolean mIsFirstOpenEngine = true;
    private static Context mSettingConfig;
    private static FetcherMaker sFetcherMaker;
    private String currentHost;
    private Resolution currentResolution;
    private VideoInfo currentVideoInfo;
    private Map<Integer, String> dashAudioUrlMap;
    private Map<Resolution, String> dashVideoUrlMap;
    private Set<Integer> effectTypeSet;
    private Resolution expectedResolution;
    private Resolution lastResolution;
    private int mABR4GMaxResolutionIndex;
    private int mABR4GMaxResolutionMode;
    private String mABR4GMaxResolutionQuality;
    private float mABRBandwidthParameter;
    private int mABRCurrentDownloadedAudioBitrate;
    private int mABREnableAggressivePortraitLowBit;
    private IABRModule mABRModule;
    private int mABRProbeMode;
    private int mABRSpeedPredictOutType;
    private float mABRStallPenaltyParameter;
    private float mABRStartupBandwidthParameter;
    private float mABRSwitchPenaltyParameter;
    private int mABRWithSR;
    private MaskInfo mAIBarrageInfoInterface;
    AIBarrageSimpleCallback mAIBarrageInfoListener;
    private String mAIBarrageUrl;
    private String mAPIString;
    private int mAVsyncRefined;
    private int mAnRenderRefreshSurface;
    private boolean mAsyncInitSR;
    private int mAsyncManageResource;
    private MediaPlayer mAsyncPlayer;
    private int mAsyncSetWindow;
    private int mAudioCodecProfile;
    private int mAudioDecoderGraphMerged;
    private int mAudioGraphRefactor;
    private int mAudioPtsCalibrationType;
    private int mAudioUseDirectBuffer;
    private int mAutoAddMedia;
    private int mAutoDisconnectedCpu;
    private int mAutoRangeOffset;
    private int mBT601CloseCodecAsync;
    private String mBarrageMaskUrl;
    private HashMap<String, String> mBashDashDefaultMDLKeys;
    private boolean mBashRetryRestartPlayer;
    private long mBitrate;
    CacheFilePathListener mCacheFilePathListener;
    private int mCalibrationAudioPts;
    private int mChangeRecBufferSpeed;
    private String mClassLoaderState;
    private int mClipHEAACV2FirstPtsPacket;
    private int mCloseCodecPool;
    private boolean mCloseRenderStartMsgOnSwitchResolutionDone;
    private int mCodecAndSurfaceReuse;
    private int mCodecHistoryLength;
    private int mCodecMaxUsedCount;
    private int mCodecPoolSupportDynamicExtend;
    private int mCodecPoolVersion;
    private CodecStrategyAdapter mCodecStrategyAdapter;
    private float mContainerFPS;
    private int mCreateAudioTrackEarly;
    private int mCurPosition;
    private DNSParser mDNSParser;
    private int mDangerBufferThreshold;
    private DataSource mDataSource;
    private int mDecoderRenderClearSurface;
    private int mDecoderRenderClearTextureRenderRef;
    private int mDecoderRenderContinueRetry;
    private int mDecoderRenderVC2RenderLatencyGeneral;
    private int mDecoderRenderVC2RenderLatencySR;
    private int mDisablePlayerStayAwake;
    private int mDisableSpiltVoiceWrite;
    private int mDiscardCodecStrategy1;
    private int mDiscardCodecStrategy2;
    private DisplayMode mDisplayMode;
    private int mDowngradeResolutionIndex;
    private String mDowngradeResolutionQuality;
    private int mDummySurfaceForbid;
    private VideoInfo mDynamicAudioInfo;
    private boolean mDynamicControlSR;
    private int mDynamicExtendCodecNums;
    private int mDynamicThreadPriorityValue;
    private VideoInfo mDynamicVideoInfo;
    private int mEnableAIBarrage;
    private int mEnableAIBarrageThread;
    private int mEnableAsyncDownload;
    private int mEnableAsyncProbe;
    private int mEnableAudioMemIntergration;
    private int mEnableAudioTrackSmoothClock;
    private int mEnableBarrageMask;
    private int mEnableBufferingLowerCapacity;
    private int mEnableCPPh265CodecOpt;
    private int mEnableCPPh266CodecOpt;
    private int mEnableCacheInfo;
    private int mEnableClearTextureRefAsync;
    private int mEnableClockResumeResetEof;
    private int mEnableCodecRecycle;
    private int mEnableDecoderRenderVC2RenderLatency;
    private int mEnableDemuxNonBlockRead;
    private int mEnableDowngradeAsyncCodec;
    private int mEnableFallbackInMaxInstanceErr;
    private int mEnableFastStop;
    private int mEnableHChipAdaptiveWorkAround;
    private int mEnableHEAACV2PtsMSCorrection;
    private boolean mEnableHeartBeat;
    private boolean mEnableLooperThread;
    private int mEnableMCRenderHandleSAR;
    private int mEnableMChipSkipAdaptiveWorkAround;
    private int mEnableMaskThread;
    private int mEnableMediaCodecDeathCheck;
    private int mEnableMediaCodecFairMutex;
    private int mEnableMediaCodecPipeline;
    private int mEnableMediaCodecRealtime;
    private int mEnableMediaCodecSyncClose;
    private int mEnableMp4Check;
    private int mEnableNativeYV12Render;
    private int mEnableNetLevel;
    private int mEnableOptInaccurateStart;
    private int mEnableOptSeekClk;
    private int mEnableOptSubSearch;
    private int mEnableOptimizeAsyncDownload;
    private int mEnableOptimizeDashSeek;
    private int mEnableOptimizeHWDec2SWDec;
    private int mEnableOptimizeIO;
    private int mEnableOptimizeMp4Abr;
    private int mEnableOptimizePrerender;
    private int mEnableOptimizeRadioMode;
    private boolean mEnableOutletDropLimit;
    private int mEnablePreRenderBufferingUpdate;
    private int mEnablePreloadGear;
    private int mEnableRangeOptimize;
    private int mEnableRecreateSubIfDetached;
    private int mEnableRefreshByTime;
    private int mEnableReportFirstAVSyncFrame;
    private boolean mEnableReportPreloadTraceId;
    private boolean mEnableSCABRStrategy;
    private int mEnableSeekBuffering;
    private boolean mEnableSetupMediaCodec;
    private boolean mEnableSourceRefreshStrategy;
    private boolean mEnableSpeedReport;
    private int mEnableStartPlaySync;
    private int mEnableSub;
    private int mEnableSubThread;
    private int mEnableTextureRenderNoRenderCheck;
    private int mEnableThreadPriority;
    private int mEnableTmpLog;
    private int mEnableVC1BlockList;
    private int mEnableVideoSecondFrame;
    private int mEnableVideoTimestampMonotonic;
    private int mEnableVodVideoRenderStall;
    private int mEnbalePreDemux;
    private String mEngineHash;
    private int mEngineRetryNotify;
    private TTVideoEngineMonitor mEngineStateMonitor;

    @NonNull
    private final TTVideoEngine mEngineWrapper;
    private boolean mErrorRetryOpt;
    private boolean mErrorThrowOptEnable;
    private String mExternLogKey;
    ExternVideoLoggerListener mExternVideoLoggerListener;
    private TTVideoEngineFFmpegProtocol mFFmpegProtocol;
    private String mFallbackAPI;
    private int mFeedPacketUntilEmpty;
    private boolean mFetchWithAbilityOption;
    private VideoInfoFetcher mFetcher;
    private List<String> mFileHashs;
    private int mFilePlayNoBuffering;
    private int mFlushWhenSetSurface;
    private int mForbidBufferingNotFinished;
    private int mForbidFallbackNativeRender;
    private int mForceCloseCodec;
    private String mForceCodec;
    private int mFrameCount;
    private int mFrameNumsInMediaCodec;
    private boolean mGetPositionSkipLooper;
    private int mGiveBackCodecEarly;
    private Handler mHandler;
    private int mHardwareCodecerFlushClose;
    private Map<String, String> mHeaders;
    private HeadsetStateMonitor mHeadsetMonitor;
    private int mHeartBeatInterval;
    private boolean mHeartBeatStarted;
    private int mHlsSubDemuxerProbeType;
    private int mIgnoreAudioRenderEOSDelayMs;
    private int mIgnoreDirectlyBuffering;
    private int mIgnoreSurfaceCreated;
    private String mInitialUrlBeforeMdlProxy;
    private IntertrustDrmHelper mIntertrustDrmHelper;
    private String mKeyseed;

    @NonNull
    ListenerCompact mListenerCompact;
    private int mLiveStartIndex;
    private LoadControl mLoadControlInterface;

    @NonNull
    private IVideoEventLogger mLogger;

    @NonNull
    private TTVideoEngineLooperThread2 mLooperThread;
    private int mMCMaxHeight;
    private int mMCMaxWidth;
    private MDLFetcherListener mMDLFetcherListener;
    private String mMDLGroupId;
    private String mMaskFileHash;
    private long mMaskFileSize;
    private MaskInfo mMaskInfoInterface;
    MaskInfoListener mMaskInfoListener;
    private int mMaxCodecNumsInPool;
    private int mMdlEnableSeekReopen;
    private int mMediaCodecAsyncModeEnable;
    private int mMediaCodecDeathCheckInterval;
    private int mMediaCodecDeathTimeout;
    private Map<String, Object> mMediaInfoMap;
    private int mMediacodecStopTimeout;
    private int mMetrcisAbility;
    private int mMetrcisInterVal;
    private int mNativeCallAbr;
    private int mNativeRenderRotationAdapt;
    private TTVNetClient mNetClient;
    private int mNetSpeedInterval;
    private float mNetworkSpeedReportSamplingRate;
    private int mNoBufferUpdate;
    private int mOnlyPlayAudioForBothStream;
    private int mOpenSubRetryTimes;
    private int mOptAudioRenderTimeReport;

    @NonNull
    private OptionHolder mOptionHolder;
    private int mOverlayMode;
    private boolean mPlayBackUsedSR;
    private boolean mPlayDurationExcludePlayerMethod;
    private long mPlayStartTimestamp;
    PlayerEventSimpleListener mPlayerEventListener;
    private int mPlayerViewHeight;
    private int mPlayerViewWidth;
    private int mPosUpdateInterval;
    private int mPreRenderBufferingUpdatePercentage;
    private int mPreciseCache;
    private long mPrecisePausePts;
    private int mPreferNearestMaxPosOffset;
    private ArrayList<String> mPrivCodecName;
    private int mQueryAdaptivePlayback;
    private int mQueryWinEnable;
    private boolean mQuickGetFileCache;
    private int mReadCacheMode;
    private int mRecBufferThresh;
    private int mRecBufferType;
    private boolean mRefreshSurfaceDone;
    private boolean mRefreshSurfaceFlag;
    private boolean mRefreshTextureSurface;
    private int mRenderStallThreshold;
    private int mReportFirstFrameFrameBufferOnly;
    private int mRetryErrCnt;
    private boolean mSRIgnoreRes;
    private int mSRNotUseReason;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mSecureBufferThreshold;
    private long mSendEngineMsgTimeout;
    private int mSetSurfaceDirectly;
    private int mSetSurfaceRetryCount;
    private int mSetSurfaceRetryInterval;
    private int mSettingCodecName;
    private boolean mSkipStartWhenPrepared;
    private TTVideoEngineSourceRefreshStrategy mSourceRefreshStrategy;
    private SpeedShiftConfig mSpeedShiftConfig;
    private int mStartupMaxBitRateIndex;
    private String mStartupMaxBitRateQuality;
    private SubInfoFetcher mSubFetcher;
    SubInfoSimpleCallBack mSubInfoCallBack;
    private SubInfo mSubInfoInterface;
    SubInfoListener mSubInfoListener;
    private String mSubPathInfo;
    private Surface mSurfaceRecord;
    private TTTestSpeedListener mTTSpeedListener;
    private Handler mTestNetSpeedHandler;
    private TestNetSpeedListener mTestNetSpeedListener;
    private Runnable mTestNetSpeedRunable;
    private int mTextureRenderError;
    private TextureRenderManager mTextureRenderer;
    private String mTextureSRBinPath;
    private String mTextureSRDspModuleName;
    private String mTextureSROclModuleName;
    private VideoSurface mTextureSurface;
    private int mThreadName2CharSuffix;
    private int mThreadPriorityValue;
    private int mThreadSafeRefSwitcher;
    private int mTlsLog;
    protected String mTraceId;
    private String[] mURLs;
    private int mUnsupportedSampleRatesInBinary;
    private boolean mUseFallbackAPI;
    private boolean mUseSRTexture;
    private int mUseVdpDisk;
    private int mUserExitTimeMs;
    private int mVideoCodecProfile;
    VideoEngineInfoListener mVideoEngineInfoListener;
    private String mVideoID;
    VideoInfoListener mVideoInfoListener;
    private IVideoModel mVideoModel;
    private VideoModelCache mVideoModelCache;
    private int mVideoModelVersion;
    private int mWaitingCodecMs;
    private int mWifiDefaultResolutionIndex;
    private String mWifiDefaultResolutionQuality;
    private int mh266NalsizeCheck;

    @NonNull
    private Map<String, IpInfo> urlIPMap;
    private Map<Resolution, Integer> urlIndexMap;
    private static Lock mCreatCacheFileLock = new ReentrantLock();
    private static TextureRenderLog.OnLogListenerExt mTextureLogListenerExt = null;
    private static boolean mHasRegisterMdlProto = false;
    private static boolean mHasRegisterMdlProtoForExo = false;
    private static final Map<Surface, Boolean> mSurfaceHashMap = new ConcurrentHashMap(15);
    private static String mChipBoardName = null;
    private Set<Integer> mSettedKeys = new HashSet();
    private int mTestNetSpeedDiff = 500;
    private int mTestNetSpeed = -1;
    private int mPlayerCache = 0;
    private boolean mHttpsEnabled = false;
    private String mCodecType = "h264";
    private boolean mDashEnabled = false;
    private boolean mBashEnabled = false;
    private boolean mHLSSeamlessSwitch = false;
    private int mHlsEnabled = 0;
    private int mEncryptEnabled = 0;
    private boolean mDirectUrlBashEnabled = false;
    private boolean mIsDashSource = false;
    private boolean mHasSetHardWare = false;
    private boolean mUseServerDecodingMode = false;
    private boolean mHasSetAESrcLoudness = false;
    private boolean mHasSetAESrcPeak = false;
    private boolean mAEForbidCompressor = false;
    private int mSeekEndEnabled = 0;
    private int mAVSyncInterruptEnable = 0;
    private int mEnhancementType = 0;
    private int mScaleType = 0;
    private int mLayoutType = 0;
    private int mRenderType = 3;
    private int mRotation = 0;
    private boolean mIsMirrorHorizontal = false;
    private boolean mIsMirrorVertical = false;
    private int mForbidh265SoftwareDecode = 1;
    private int mHardwareDropNonRef = 0;
    private int mP2PCDNType = 0;
    private int mForbidP2P = 0;
    private int mTestAction = 0;
    private int mDecoderType = 0;
    private int mOpenVoiceEarly = 0;
    private int mBufferDataMiliSeconds = 0;
    private int mNetworkTryCount = -1;
    private int mPlayAPIVersion = 0;
    private String mAuthorization = "";
    private String mSubAuthToken = "";
    private int mDisableAccurateStart = 0;
    private int mEnableSharp = 0;
    private int mEGLNeedWorkAround = 1;
    private int mOriginalRetry = 1;
    private int mStopCloseIO = 0;
    private int mAudioTrackContentType = -1;
    private int mMovPreferNearestSample = 0;
    private int mSkipFfmpegFindStreamInfo = 0;
    private int mMaxFps = 0;
    private int mEnableDynamicFrameDropping = 0;
    private int mFrameDroppingMultiple = 10;
    private int mFrameDroppingCheckPeriod = 300;
    private int mFrameDroppingCheckCount = 3;
    private int mHWMaxFps = 0;
    private int mHWEnableDynamicFrameDropping = 0;
    private int mHWFrameDroppingMultiple = 10;
    private int mHWFrameDroppingCheckPeriod = 300;
    private int mHWFrameDroppingCheckCount = 3;
    private int mEnableHWDropFrameWhenVOIsInDropState = 0;
    private int mEnableHWDropFrameWhenAVOutSyncing = 0;
    private int mCodecFramesDrop = -1;
    private int mFrameDropNum = 2;
    private int mKsyFrameWait = 1;
    private int mLoopReferVideo = 0;
    private int mSkipAudioGraph = 0;
    private int mMediaCodecRender = 1;
    private int mUseMediacodecAudio = 0;
    private int mNotifyBufferingDirectly = 0;
    private int mMediaCodecSkipNonRef = 0;
    private int mUseQcomLowLatency = 0;
    private int mUseQcomVpp = 0;
    private int mQcomVppLevel = -1;
    private int mEnableVolumeBalance = 0;
    private float mAEPreGain = 0.25f;
    private float mAEThreshold = -18.0f;
    private float mAERatio = 8.0f;
    private float mAEPredelay = 0.007f;
    private float mSrcLoudness = 0.0f;
    private float mSrcPeak = 0.0f;
    private float mTarLoudness = -16.0f;
    private float mReleaseTime = 200.0f;
    private float mLookAheadTime = 3.0f;
    private int mAEType = 0;
    private float mLuRange = 0.0f;
    private float mLuStart = 0.0f;
    private float mLuEnd = 0.0f;
    private float mMaxMomLu = 0.0f;
    private float mMaxShortermLu = 0.0f;
    private int mVolumInfoVer = 0;
    private int mDeviceAEPlayAbility = 0;
    private boolean mHasSetAEVolumeInfo = false;
    private String mAEConfigJson = "";
    private String mVolumeInfoJson = "";
    private String mAEGraphConfig = "";
    private boolean mClearShutDown = false;
    private int mAudioStreamType = -2;
    private int mAudioTrackSessionId = -1;
    private int mAudioChannelType = 0;
    private int mSeekMode = 0;
    private int mDisablePlayerTimeOut = 0;
    private int mEnableSeekInterrupt = 0;
    private int mMaxBufferDataMilliSeconds = 5000;
    private int mMediaCodecSyncMode = 0;
    private int mOutputLog = 0;
    private int mExposeSignal = 0;
    private int mBufferTimeout = 30;
    private int mNetworkTimeout = 5;
    private boolean mWaitForFetchInfoResult = true;
    private int mSpeedXDrop = 0;
    private float mSpeedXDropFPSLimit = 50.0f;
    private int mEnableLoadControlBufferingTimeout = 0;
    private int mEnableDebugUINotify = 0;
    private int mGetMasterClockByPts = 0;
    private int mAlwaysDoAVSync = 0;
    private int mEnableFallbackSWDec = 1;
    private int mAudioInfoId = -1;
    private int mEnableDeinterlace = 0;
    private int mTextureRenderForbidReuseVideoSurfaceTexture = 0;
    private int mTextureRenderForbidForbidReuseTexture = 0;
    private int mDecoderRenderVC2PreCreateRender = 0;
    private int mVC2LowerRenderCapacity = 0;
    private int mVC2LowerRenderCapacityNOSR = 0;
    private int mVC2DecodecLowLatency = 0;
    private int mVC2WppMode = 0;
    private int mVC2DynamicControl = 0;
    private int mAudioPtsMSCorrectionExtension = 0;
    private int mLowerAudioMemCapacity = 0;
    private int mVC2ThreadNum = 4;
    private int mSetPlayerSurfaceWithLock = 0;
    private int mEnableSurfaceHashmapJudgement = 0;
    private int mEnableTextureRenderNativeWindow = 0;
    private int mEnableFrameCallbackInRenderThread = 0;
    private int mEnableNotifyRenderException = 0;
    private boolean mHaveSetSpeedTest = false;
    private int mPlayType = 0;
    private SubDesInfoModelProvider mSubDesInfoModel = null;
    private VideoEngineGetInfoListener mVideoEngineGetInfoListener = null;
    private LinkedList<Pair<Surface, Integer>> mExtraSurfaceQueue = new LinkedList<>();
    private TTVideoEngineSurfaceCallback mSurfaceCallback = null;
    private long mPlayStartTime = -1;
    private long mRenderStartTime = -1;
    private long currentBitrate = -1;
    private int mStartupDowngradeType = 0;
    private Resolution mResolutionBeforeDowngrade = null;
    private String mQualityDescBeforeDowngrade = "";
    private long mLastSwitchResolutionTime = 0;
    private boolean mSeamSwitchingResolution = false;
    private boolean mResolutionSwitching = false;
    private long mResolutionSwitchingStartTime = 0;
    private boolean mHasFetchedSubtitle = false;
    private boolean mHasAudioFirstFrameShown = false;
    private int mStartTime = 0;
    private int mLoopStartTime = 0;
    private int mLoopEndTime = 0;
    private int mLoopCount = 0;
    private int mEnableOppoControl = 0;
    private int mReuseSocket = 0;
    private int mDrmType = 0;
    private int mDrmDowngrade = 0;
    private int mDrmCloseRootCheck = 0;
    private boolean mDrmRetry = true;
    private String mFileKey = null;
    private String mDecryptionKey = "";
    private String mSpadea = "";
    private String mTokenUrlTemplate = "";
    private String mGroupID = "";
    private boolean mIsPreloaderItem = false;
    private TTAVPreloaderItem mPreloaderItem = null;
    private String mSubLanIds = "";
    private String mSubIds = "";
    private String mSubFormat = "";
    private String mSubHostName = "";
    private String mSubVersions = "";
    private boolean mIsFeedInfo = false;
    private boolean mIsPlayItem = false;
    private TTVideoEnginePlayItem mPlayItem = null;
    private boolean mFirstURL = true;
    private boolean mFirstHost = true;
    private boolean mFirstIP = true;
    private boolean mFirstQuality = true;
    private boolean mFirstQualityType = true;
    private boolean mFirstResolution = true;
    private boolean mCacheControlEnabled = false;
    private boolean mIsPreDecodeAutoPause = true;
    private boolean mIsPrepareDecodeOnly = false;
    private boolean mOSPlayerIgnoreHeaders = false;
    private long mBufferingStartT = 0;
    private long mPauseStartT = 0;
    private FileDescriptor mPlayFd = null;
    private long mPipeOffset = 0;
    private long mPipeLength = 0;
    private IMediaDataSource mMediaDataSource = null;
    private boolean mUseDNSCache = false;
    private int mDNSExpiredTime = 0;
    private boolean mUseVideoModelCache = false;
    private boolean mUseVideoModelCacheForce = false;
    private int mIsUsePlayerDNS = -1;
    private boolean mIsFetchingInfo = false;
    private int mDataLoaderEnable = 0;
    private HashMap<String, Resolution> mResolutionMap = null;
    private boolean mIsUseBoe = false;
    private int mLimitMDLCacheSize = 0;
    private ArrayList<String> mUsingDataLoaderPlayTaskKeys = new ArrayList<>();
    private ArrayList<String> mUsingDataLoaderPlayFilePaths = new ArrayList<>();
    private String mUsingDataLoaderPlayRawKey = null;
    private boolean mAllowedExpiredModel = false;
    private int mIsDisableShortSeek = 0;
    private int mEnableStartTimeSkipAvSkipSerial = 0;
    private AudioProcessor mAudioProcessor = null;
    private int mAsyncSetAudioProcessor = 0;
    private TraitObjectManager mTraitObjManager = new TraitObjectManager();
    private TTVideoEnginePlayHLSChooseStreamCallback mHLSChooseStreamCb = null;
    private int mAsyncSetHLSChooseStream = 0;
    private int mUseTextureRender = 0;
    private int mCleanSurfaceWhenReset = 0;
    private int mFirstFrameOpenTexture = 0;
    private boolean mTextureFirstFrame = false;
    private boolean mPlayerFirstFrame = false;
    private String mTextureRenderErrorMsg = null;
    private boolean mDecodedVideoFirstFrame = false;
    private int mTextureSrOpen = 0;
    private TextureRenderStrategy mTRSrategy = new TextureRenderStrategy();
    private int mOldTextureAlgType = -1;
    private int mTextureAlgType = -1;
    private int mSrBackend = 0;
    private int mSrScaleType = 0;
    private int mSrPoolSize = 0;
    private String mProgramCacheDir = "";
    private int mUseBmfComponent = 0;
    private int mUseBmfDirectInvoke = 0;
    private Bundle mBmfInitConfigBundle = null;
    private Bundle mBmfSrProcessParam = null;
    private int mMaxTextureWidth = 0;
    private int mMaxTextureHeight = 0;
    private String mSRLibPath = "";
    private Bundle mLensBundle = null;
    private boolean mAsyncInitEffect = false;
    private boolean mEnableSRStrategy = false;
    private SRStrategy mSRStrategy = new SRStrategy();
    private int mEnableVideoFrameMetaCallback = 0;
    private int mNoAVSync = 0;
    private int mRenderHDR2SDR = 0;
    private int mSyncUpdateSurface = 0;
    private Queue<Bundle> mEffectBundle = new LinkedList();
    private Map<Integer, String> currentParams = null;
    private Map<Integer, String> expectedParams = null;
    private String mCurrentQuality = "";
    private String mCurrentQualityDesc = "";
    private int mCurrentQualityType = 0;
    private boolean mAsyncPlayHitVMCache = false;
    private boolean mIsUseServerDns = false;
    private int mUseAudioHWDec = 0;
    private int mDefaultRenderType = 3;
    private boolean mEnableHttps = false;
    private boolean mRetryEnableHttps = false;
    private boolean mCheckHijack = false;
    private boolean mHijackRetry = true;
    private int mHijackRetryCount = 0;
    private int mHijackRetryMainDNSType = 2;
    private int mHijackRetryBackupDNSType = 0;
    private String mCheckInfoString = null;
    private int mEnableFlushSeek = 0;
    private int mSoloPlayEnable = 1;
    private int mCurrentSubId = 0;
    private int mEnableOptSubLoadTime = 0;
    private int mEnableSubtitleSenseBuffering = 0;
    private int mEnableSubtitleLazyLoading = 0;
    private int mMaskDelayLoading = 0;
    private int mMaskEnableDataloader = 1;
    private int mMaskRangeOpt = 1;
    private int mMaskHeaderLen = 0;
    private int mEnablexHEAACSupport = 0;
    private int mDecodeAACThroughFDKAAC = 0;
    private int mEnableAudioSeekingNoAccurate = 0;
    private int mEnableSetPlayInfoToP2P = 1;
    private int mFirstRangeSize = 0;
    private int mNetSpeedLevel = -1;
    private int mSupportPlayWhenNoSurface = 0;
    private int mEnableGetPlayerReqOffset = 1;
    private boolean mShouldUseAudioRenderStart = false;
    private long mLastSetSurfaceNullTime = 0;
    private int mSetValidSurfaceTimeout = 0;
    private int mDelayBufferingUpdate = 0;
    private int mPostPrepare = 0;
    private int mStopSourceAsync = 0;
    private int mDisableHWDecSeamless = 0;
    private int mEnableVideoCodecPixelAlign = 0;
    private int mDisableMcReuse = 0;
    private int mCodecFrcLevel = 0;
    private int mPrepareCacheMs = 1000;
    private float mFirstFrameSecOffset = 0.0f;
    private int mEnableCacheTimeStamp = 0;
    private int mKeepFormatThreadAlive = 0;
    private int mSkipBufferTimeout = 0;
    private final long mSerial = System.currentTimeMillis();
    private int mCacheJFrameField = 0;
    private int mTimeBarPercentage = 0;
    private int mBestResolutionType = 0;
    private int mEnableIndexCache = 0;
    private int mEnableAsync = 0;
    private int mEnableFragRange = 0;
    private int mLazySeek = 1;
    private int mFFCodecerHeaacV2Compat = 0;
    private int mRangeMode = 0;
    private int mReadMode = 0;
    private int mUpdateTimestampMode = 1;
    private int mEnableOpenTimeout = 1;
    private int mSegmentFormatFlag = 2;
    private int mVideoRangeSize = 1048576;
    private int mAudioRangeSize = TTVideoEngineInterface.DEFAULT_AUDIO_RANGE_SIZE;
    private int mVideoRangeTime = 5000;
    private int mAudioRangeTime = 10000;
    private int mSeekExact = 0;
    private int mEnableDirectUrlCheck = 0;
    private int mFindStreamInfoProbeSize = GmsVersion.VERSION_LONGHORN;
    private int mFindStreamInfoProbDuration = 0;
    private int mNetworkReconnectCount = 0;
    private int mDummyAudioSleep = 1;
    private long mVVTime = 0;
    private long mVideoPreloadSize = 0;
    private URLInfo mURLInfo = new URLInfo();
    private int mIsTTHlsDrm = 0;
    private String mTTHlsDrmToken = "";
    private int mVoiceType = -1;
    private int mAccurateLayout = 0;
    private int mFallbackApiRetry = 0;
    private boolean mEnableForceDisableOESRender = false;
    private boolean mForceDisableOESRender = false;
    private int mResumeFileIOBlockThresMs = 0;
    private int mUseCodecPool = 0;
    private int mNeedAdaptiveWorkaround = 0;
    private int mEnableClearMDLCache = 0;
    private int mEglVersion = 2;
    private int mStartupSwitchCSModel = -1;
    private int mStartupModel = -1;
    private long mStartUpBitrate = -1;
    private long mPredictStartBitrate = -1;
    private long mUserExpectedBitrate = -1;
    private long mDowngradeBitrate = -1;
    private long mMaxCacheBitrate = -1;
    private long mAbrStartupBitrateBeforeFitScreen = -1;
    private float mAbrStartUpSpeed = -1.0f;
    private float mAbrStartUpPredictSpeed = -1.0f;
    private float mAbrStartUpAverageSpeed = -1.0f;
    private float mAbrUserQualitySensitivity = -1.0f;
    private int mAbrUserEnterFullScreen = -1;
    private String mAbrVer = null;
    private String mNetVer = null;
    String mStartUpResolution = "";
    private String mAbrSrInfo = "";
    private String mAbrStartupInfo = "";
    private int mGearStrategyEnabled = 0;
    private GearStrategyConfig mGearStrategyConfig = new GearStrategyConfig();
    private Map mGearStrategyEvent = new HashMap();
    private int mEnableABR = 0;
    private int mEnableHlsABR = 0;
    private boolean mABRUsed = false;
    private int mStandAlongAbrStartUp = 0;
    private int mABRTimerIntervalMilliseconds = 500;
    private int mABRSwitchMode = 0;
    private int mABRSwitchSensitivity = 0;
    private int mABRSwitchCSModel = 1;
    private int mABRStartupModel = 0;
    private int mABROnceType = 0;
    private int mABRFixedLevel = 2;
    private int mABRStartupSpeedType = 4;

    public static class DeleteBeforeDirFileRunnable implements Runnable {
        private Context context;

        public DeleteBeforeDirFileRunnable(Context context) {
            this.context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTHelper.deleteBeforeDirFiles(this.context);
        }
    }

    public class IpInfo {
        public String dns;
        public String ip;
        public int isDNSCacheOpen;
        public int isServerDNSOpen;
        public String urlDesc;

        public IpInfo(String str, String str2, int i7, int i9, String str3) {
            this.ip = str;
            this.dns = str2;
            this.isDNSCacheOpen = i7;
            this.isServerDNSOpen = i9;
            this.urlDesc = str3;
        }
    }

    public static class MDLCacheSizeRunnable implements Runnable {
        private WeakReference<TTVideoEngineImpl> mVideoEngineRef;
        private ArrayList<String> temFilePaths;
        private ArrayList<String> temKeys;

        public MDLCacheSizeRunnable(TTVideoEngineImpl tTVideoEngineImpl, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.temKeys = arrayList;
            this.temFilePaths = arrayList2;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mState == 5) {
                return;
            }
            String str = tTVideoEngineImpl.mVideoID;
            String str2 = tTVideoEngineImpl.mMDLGroupId;
            ArrayList<String> arrayList = this.temFilePaths;
            if (arrayList != null && arrayList.size() > 0) {
                for (int i7 = 0; i7 < this.temFilePaths.size(); i7++) {
                    String str3 = this.temFilePaths.get(i7);
                    long cacheFileSizeByFilePath = TTVideoEngine.getCacheFileSizeByFilePath(str3);
                    int missReason = cacheFileSizeByFilePath == 0 ? (int) TTVideoEngine.getMissReason(0, str3, str, str2) : 0;
                    if (tTVideoEngineImpl.mHandler != null) {
                        tTVideoEngineImpl.mHandler.sendMessage(Message.obtain(tTVideoEngineImpl.mHandler, 10, (int) cacheFileSizeByFilePath, missReason, str3));
                    }
                }
                return;
            }
            ArrayList<String> arrayList2 = this.temKeys;
            if (arrayList2 == null || arrayList2.size() <= 0) {
                return;
            }
            for (int i9 = 0; i9 < this.temKeys.size(); i9++) {
                String str4 = this.temKeys.get(i9);
                long cacheFileSize = TTVideoEngine.getCacheFileSize(str4);
                int missReason2 = cacheFileSize == 0 ? (int) TTVideoEngine.getMissReason(1, str4, str, str2) : 0;
                if (tTVideoEngineImpl.mHandler != null) {
                    tTVideoEngineImpl.mHandler.sendMessage(Message.obtain(tTVideoEngineImpl.mHandler, 10, (int) cacheFileSize, missReason2, str4));
                }
            }
        }
    }

    public static class MyABRStrategy extends ABRStrategy {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        @Override // com.ss.ttm.player.ABRStrategy
        public int probeBitrate(int i7) {
            ABRResult predict;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mABRModule == null || (predict = tTVideoEngineImpl.mABRModule.getPredict()) == null || predict.size() <= 0) {
                return -1;
            }
            int bitrate = (int) predict.get(0).getBitrate();
            TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "[ABR] predict next segment bitrate:" + bitrate + "bps, this:" + tTVideoEngineImpl);
            return bitrate;
        }

        private MyABRStrategy(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttm.player.ABRStrategy
        public String probeBitrate(String str) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mABRModule == null) {
                return null;
            }
            String predictByJsonParams = tTVideoEngineImpl.mABRModule.getPredictByJsonParams(str);
            if (!TextUtils.isEmpty(predictByJsonParams)) {
                TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "[ABR] predict next segment result:" + predictByJsonParams + ", this:" + tTVideoEngineImpl);
            }
            return predictByJsonParams;
        }
    }

    public static class MyDNSCompletionListener implements DNSCompletionListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyDNSCompletionListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.net.DNSCompletionListener
        public void onCancelled() {
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "dns cancelled");
        }

        @Override // com.ss.ttvideoengine.net.DNSCompletionListener
        public void onCompletion(JSONObject jSONObject, Error error) {
            String strOptString;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            if (tTVideoEngineImpl.mShouldStop) {
                TTVideoEngineLog.w(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "MyDNSCompletionListener should stop");
                return;
            }
            if (error != null) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "dns failed:" + error.toString());
                tTVideoEngineImpl.receivedError(error);
                return;
            }
            if (jSONObject != null) {
                strOptString = jSONObject.optString(DNSParser.DNS_RESULT_IP);
                long jOptLong = jSONObject.optLong("time");
                String strOptString2 = jSONObject.optString("dns_type");
                if (tTVideoEngineImpl.mLogger != null) {
                    tTVideoEngineImpl.mLogger.setDNSEndTime(jOptLong);
                    tTVideoEngineImpl.mLogger.setStringOption(86, strOptString2);
                }
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                tTVideoEngineImpl._parseDNSComplete(strOptString);
            } else {
                tTVideoEngineImpl.receivedError(new Error("", Error.ResultEmpty, "DNS result empty"));
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "dns parse empty");
            }
        }

        @Override // com.ss.ttvideoengine.net.DNSCompletionListener
        public void onRetry(Error error) {
            if (error != null) {
                return;
            }
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetcher should retry, error:" + error.toString());
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl.mLogger.firstDNSFailed(error);
        }
    }

    public static class MyDrmTokenProcessedListener implements IntertrustDrmHelper.IntertrustDrmHelperListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyDrmTokenProcessedListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.model.IntertrustDrmHelper.IntertrustDrmHelperListener
        public void onError(Error error) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || error == null) {
                return;
            }
            tTVideoEngineImpl.receivedError(error);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[FALL_THROUGH] */
        @Override // com.ss.ttvideoengine.model.IntertrustDrmHelper.IntertrustDrmHelperListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTokenProcessed(com.ss.ttvideoengine.utils.Error r6) {
            /*
                r5 = this;
                r0 = 1
                r1 = 2
                java.lang.ref.WeakReference<com.ss.ttvideoengine.TTVideoEngineImpl> r2 = r5.mVideoEngineRef
                java.lang.Object r2 = r2.get()
                com.ss.ttvideoengine.TTVideoEngineImpl r2 = (com.ss.ttvideoengine.TTVideoEngineImpl) r2
                if (r2 != 0) goto Ld
                return
            Ld:
                boolean r3 = r2.mUserStopped
                if (r3 == 0) goto L12
                return
            L12:
                if (r6 == 0) goto L17
                r2.receivedError(r6)
            L17:
                com.ss.ttvideoengine.model.IVideoModel r6 = com.ss.ttvideoengine.TTVideoEngineImpl.access$4800(r2)
                if (r6 == 0) goto L71
                com.ss.ttvideoengine.model.IVideoModel r6 = com.ss.ttvideoengine.TTVideoEngineImpl.access$4800(r2)
                java.lang.String r6 = r6.getVType()
                r6.getClass()
                r3 = -1
                int r4 = r6.hashCode()
                switch(r4) {
                    case 103407: goto L47;
                    case 108321: goto L3c;
                    case 3075986: goto L31;
                    default: goto L30;
                }
            L30:
                goto L51
            L31:
                java.lang.String r4 = "dash"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L3a
                goto L51
            L3a:
                r3 = r1
                goto L51
            L3c:
                java.lang.String r4 = "mpd"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L45
                goto L51
            L45:
                r3 = r0
                goto L51
            L47:
                java.lang.String r4 = "hls"
                boolean r6 = r6.equals(r4)
                if (r6 != 0) goto L50
                goto L51
            L50:
                r3 = 0
            L51:
                switch(r3) {
                    case 0: goto L72;
                    case 1: goto L71;
                    case 2: goto L71;
                    default: goto L54;
                }
            L54:
                java.lang.String r6 = com.ss.ttvideoengine.TTVideoEngineInternal.logcatTag(r2)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "intertrust drm unsupported vtype:"
                r0.<init>(r3)
                com.ss.ttvideoengine.model.IVideoModel r3 = com.ss.ttvideoengine.TTVideoEngineImpl.access$4800(r2)
                java.lang.String r3 = r3.getVType()
                r0.append(r3)
                java.lang.String r0 = r0.toString()
                com.ss.ttvideoengine.utils.TTVideoEngineLog.w(r6, r0)
            L71:
                r0 = r1
            L72:
                com.ss.ttvideoengine.model.IntertrustDrmHelper r6 = com.ss.ttvideoengine.TTVideoEngineImpl.access$6700(r2)
                if (r6 != 0) goto L82
                java.lang.String r6 = com.ss.ttvideoengine.TTVideoEngineInternal.logcatTag(r2)
                java.lang.String r0 = "mIntertrustDrmHelper is null, return."
                com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r6, r0)
                return
            L82:
                com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r1 = com.ss.ttvideoengine.TTVideoEngineImpl.access$6800(r2)
                java.lang.String r1 = r1.hostURL
                java.lang.String r6 = r6.makeUrl(r1, r0)
                boolean r0 = android.text.TextUtils.isEmpty(r6)
                if (r0 == 0) goto L9f
                com.ss.ttvideoengine.utils.Error r6 = new com.ss.ttvideoengine.utils.Error
                java.lang.String r0 = "kTTVideoErrorDomainIntertrustDRM"
                r1 = -9936(0xffffffffffffd930, float:NaN)
                r6.<init>(r0, r1)
                r2.receivedError(r6)
                return
            L9f:
                java.util.Map r0 = com.ss.ttvideoengine.TTVideoEngineImpl.access$6900(r2)
                com.ss.ttvideoengine.TTVideoEngineImpl.access$7000(r2, r6, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.MyDrmTokenProcessedListener.onTokenProcessed(com.ss.ttvideoengine.utils.Error):void");
        }
    }

    public static class MyFetcherListener implements VideoInfoFetcher.FetcherListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyFetcherListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onCompletion(VideoModel videoModel, Error error) {
            boolean zOnFetchedVideoInfo;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl.mIsFetchingInfo = false;
            if (videoModel == null || error != null) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetch info failed:" + error.toString());
                if (error.parameters.containsKey("log_id")) {
                    tTVideoEngineImpl.mLogger.setStringOption(15, (String) error.parameters.get("log_id"));
                }
                tTVideoEngineImpl._logFetchedFailed(error);
                tTVideoEngineImpl.receivedError(error);
                return;
            }
            tTVideoEngineImpl.mVideoModel = videoModel;
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetch info success");
            tTVideoEngineImpl._logFetchedVideoInfo(videoModel);
            if (tTVideoEngineImpl.mEnableTmpLog == 1) {
                tTVideoEngineImpl.showLongLog(tTVideoEngineImpl.mVideoModel.toMediaInfoJsonString());
            }
            tTVideoEngineImpl.mIsDashSource = videoModel.isDashSource();
            tTVideoEngineImpl.mDashEnabled = tTVideoEngineImpl.mIsDashSource;
            tTVideoEngineImpl.mEngineConfig.setIntOption(17, tTVideoEngineImpl.mIsDashSource ? 1 : 0);
            if (tTVideoEngineImpl.mCodecStrategyAdapter.isCodecStrategyValid()) {
                tTVideoEngineImpl.mCodecStrategyAdapter.correctStrategy(videoModel);
            }
            if (tTVideoEngineImpl.mIsPreloaderItem) {
                return;
            }
            tTVideoEngineImpl.fetchedVideoInfo(videoModel);
            if (tTVideoEngineImpl.mVideoInfoListener != null) {
                if (tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                    if (tTVideoEngineImpl.getConfigInt(558, tTVideoEngineImpl.mWaitForFetchInfoResult ? 1 : 0) != 0) {
                        tTVideoEngineImpl.mLooperThread.sendMainLooperMessage(411, 0, 0, tTVideoEngineImpl.mVideoModel);
                        if (tTVideoEngineImpl.mLooperThread.mMainMsgRetValue.readInt() == 1) {
                            zOnFetchedVideoInfo = true;
                        }
                    } else {
                        tTVideoEngineImpl.mLooperThread.postMainLooperMessage(411, 0, 0, tTVideoEngineImpl.mVideoModel);
                    }
                    zOnFetchedVideoInfo = false;
                } else {
                    zOnFetchedVideoInfo = tTVideoEngineImpl.mVideoInfoListener.onFetchedVideoInfo(videoModel);
                }
                if (zOnFetchedVideoInfo) {
                    tTVideoEngineImpl.mLogger.fetchedAndLeaveByUser(1);
                    return;
                }
                tTVideoEngineImpl.mLogger.fetchedAndLeaveByUser(0);
            }
            if (tTVideoEngineImpl.mCodecStrategyAdapter.isFetchSmartUrl()) {
                tTVideoEngineImpl.configResolution(CodecStrategy.SmartUrlVod.findTargetResolution(tTVideoEngineImpl.mVideoModel));
            }
            tTVideoEngineImpl._parseIPAddress(videoModel);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onLog(String str) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetcher cancelled");
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl._logMessage(str);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onRetry(Error error) {
            if (error == null) {
                return;
            }
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetcher should retry, error:" + error.toString());
            if (tTVideoEngineImpl == null) {
                return;
            }
            tTVideoEngineImpl.mLogger.needRetryToFetch(error, tTVideoEngineImpl.mPlayAPIVersion);
        }

        @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
        public void onStatusException(int i7, String str) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "video status exception:" + i7);
            tTVideoEngineImpl.mIsFetchingInfo = false;
            if (tTVideoEngineImpl.mLogger != null) {
                tTVideoEngineImpl.mLogger.movieFinish(i7, str);
            }
            if (tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                tTVideoEngineImpl.mLooperThread.postMainLooperMessage(410, i7, 0, null);
            } else {
                tTVideoEngineImpl.mListenerCompact.onVideoStatusException(i7);
            }
        }
    }

    public static class MyFrameMetadataListener implements FrameMetadataListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void frameDTSNotify(int i7, long j, long j9) {
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void onFrameAboutToBeRendered(int i7, long j, long j9, Map<Integer, String> map) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mTextureSurface != null) {
                tTVideoEngineImpl.mTextureSurface.frameMetaCallback(j, j9, map);
            }
            if (!tTVideoEngineImpl.mLooperThread.checkSendMainLooper()) {
                tTVideoEngineImpl.mListenerCompact.onFrameAboutToBeRendered(tTVideoEngineImpl.mEngineWrapper, i7, j, j9, map);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("type", Integer.valueOf(i7));
            map2.put("pts", Long.valueOf(j));
            map2.put("wallClockTime", Long.valueOf(j9));
            map2.put("frameData", map);
            tTVideoEngineImpl.mLooperThread.postMainLooperMessage(421, 0, 0, map2);
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void receiveBinarySei(ByteBuffer byteBuffer) {
        }

        @Override // com.ss.ttm.player.FrameMetadataListener
        public void updateFrameTerminatedDTS(int i7, long j, long j9) {
        }

        private MyFrameMetadataListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }
    }

    public static class MyHLSChooseStreamInterface extends HLSChooseStreamInterface {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyHLSChooseStreamInterface(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttm.player.HLSChooseStreamInterface
        public int chooseRenditionInfoId(int i7) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mHLSChooseStreamCb == null) {
                return -1;
            }
            return tTVideoEngineImpl.mHLSChooseStreamCb.chooseRenditionInfoId(i7);
        }

        @Override // com.ss.ttm.player.HLSChooseStreamInterface
        public int chooseVariantBandWidth() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mHLSChooseStreamCb == null) {
                return -1;
            }
            return tTVideoEngineImpl.mHLSChooseStreamCb.chooseVariantBandWidth();
        }

        @Override // com.ss.ttm.player.HLSChooseStreamInterface
        public void streamInfos(HLSChooseStreamInterface.Variant[] variantArr) {
            TTVideoEngineMasterPlaylist tTVideoEngineMasterPlaylistConvert = TTVideoEnginePlayHLSChooseStreamCallback.convert(variantArr);
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || tTVideoEngineImpl.mHLSChooseStreamCb == null) {
                return;
            }
            tTVideoEngineImpl.mHLSChooseStreamCb.streamInfos(tTVideoEngineMasterPlaylistConvert);
        }
    }

    public static class MyLoggerDataSource implements EventLoggerSource {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MyLoggerDataSource(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public Map<String, Long> bytesInfo() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("vds", Long.valueOf(mediaPlayer.getLongOption(45, 0L)));
            map.put("vps", Long.valueOf(mediaPlayer.getLongOption(46, 0L)));
            map.put("download_speed", Long.valueOf(mediaPlayer.getLongOption(63, -1L)));
            map.put("vlen", Long.valueOf(mediaPlayer.getLongOption(72, -1L)));
            map.put("alen", Long.valueOf(mediaPlayer.getLongOption(73, -1L)));
            map.put("vDecLen", Long.valueOf(mediaPlayer.getLongOption(602, -1L)));
            map.put("aDecLen", Long.valueOf(mediaPlayer.getLongOption(603, -1L)));
            map.put("vBaseLen", Long.valueOf(mediaPlayer.getLongOption(604, -1L)));
            map.put("aBaseLen", Long.valueOf(mediaPlayer.getLongOption(605, -1L)));
            map.put("avGap", Long.valueOf(mediaPlayer.getLongOption(606, -1L)));
            map.put("single_vds", Long.valueOf(mediaPlayer.getLongOption(145, 0L)));
            map.put("accu_vds", Long.valueOf(mediaPlayer.getLongOption(476, 0L)));
            return map;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public ArrayList forebackSwitchList() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineGetInfoListener != null) {
                Object info = tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfo(2);
                if (info instanceof ArrayList) {
                    return (ArrayList) info;
                }
            }
            return null;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public float getLogValueFloat(int i7) {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1.0f;
            }
            if (i7 == 82) {
                return mediaPlayer.getFloatOption(151, -1.0f);
            }
            if (i7 != 83) {
                return -1.0f;
            }
            return mediaPlayer.getFloatOption(150, -1.0f);
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public int getLogValueInt(int i7) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return -1;
            }
            switch (i7) {
                case 21:
                    break;
                case 22:
                    break;
                case 23:
                    break;
                case 24:
                    MediaPlayer mediaPlayer = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer != null) {
                        if (tTVideoEngineImpl.mVideoCodecType < 0) {
                            tTVideoEngineImpl.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                        }
                        break;
                    }
                    break;
                case 25:
                    MediaPlayer mediaPlayer2 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer2 != null) {
                        if (tTVideoEngineImpl.mAudioCodecType < 0) {
                            tTVideoEngineImpl.mAudioCodecType = mediaPlayer2.getIntOption(158, -1);
                        }
                        break;
                    }
                    break;
                case 26:
                    break;
                case 27:
                    MediaPlayer mediaPlayer3 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer3 != null) {
                        if (mediaPlayer3.isMute()) {
                        }
                    }
                    break;
                case 30:
                    break;
                case 34:
                    break;
                case 35:
                    break;
                case 36:
                    break;
                case 42:
                    MediaPlayer mediaPlayer4 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer4 != null) {
                        break;
                    }
                    break;
                case 43:
                    MediaPlayer mediaPlayer5 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer5 != null) {
                        break;
                    }
                    break;
                case 44:
                    MediaPlayer mediaPlayer6 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer6 != null) {
                        break;
                    }
                    break;
                case 49:
                    MediaPlayer mediaPlayer7 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer7 != null) {
                        break;
                    }
                    break;
                case 61:
                    MediaPlayer mediaPlayer8 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer8 != null) {
                    }
                    break;
                case 63:
                    if (tTVideoEngineImpl.mVideoCodecProfile == -1) {
                        MediaPlayer mediaPlayer9 = tTVideoEngineImpl.mMediaPlayer;
                        if (mediaPlayer9 != null) {
                            tTVideoEngineImpl.mVideoCodecProfile = mediaPlayer9.getIntOption(403, -1);
                        }
                    }
                    break;
                case 64:
                    if (tTVideoEngineImpl.mAudioCodecProfile == -1) {
                        MediaPlayer mediaPlayer10 = tTVideoEngineImpl.mMediaPlayer;
                        if (mediaPlayer10 != null) {
                            tTVideoEngineImpl.mAudioCodecProfile = mediaPlayer10.getIntOption(402, -1);
                        }
                    }
                    break;
                case 67:
                    if (tTVideoEngineImpl.mCurPosition <= 0) {
                        MediaPlayer mediaPlayer11 = tTVideoEngineImpl.mMediaPlayer;
                        if (mediaPlayer11 != null) {
                        }
                    }
                    break;
                case 69:
                    MediaPlayer mediaPlayer12 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer12 != null) {
                    }
                    break;
                case 77:
                    MediaPlayer mediaPlayer13 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer13 != null) {
                    }
                    break;
                case 79:
                    MediaPlayer mediaPlayer14 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer14 != null) {
                    }
                    break;
                case 81:
                    MediaPlayer mediaPlayer15 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer15 != null) {
                        break;
                    }
                    break;
                case 84:
                    MediaPlayer mediaPlayer16 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer16 != null) {
                    }
                    break;
                case 85:
                    break;
                case 87:
                    if (tTVideoEngineImpl.mSurface == null) {
                    }
                    break;
                case 88:
                    break;
                case 89:
                    HeadsetStateMonitor headsetStateMonitor = tTVideoEngineImpl.mHeadsetMonitor;
                    if (headsetStateMonitor != null) {
                        break;
                    }
                    break;
                case 90:
                    HeadsetStateMonitor headsetStateMonitor2 = tTVideoEngineImpl.mHeadsetMonitor;
                    if (headsetStateMonitor2 != null) {
                        break;
                    }
                    break;
                case 94:
                    if (tTVideoEngineImpl.mVideoEngineGetInfoListener != null) {
                        Object info = tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfo(1);
                        if (info instanceof Integer) {
                        }
                        break;
                    }
                    break;
                case 97:
                    MediaPlayer mediaPlayer17 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer17 != null) {
                    }
                    break;
                case 100:
                    break;
                case 101:
                    break;
                case 103:
                    MediaPlayer mediaPlayer18 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer18 != null) {
                        break;
                    }
                    break;
                case 109:
                    IABRModule iABRModule = tTVideoEngineImpl.mABRModule;
                    if (iABRModule != null) {
                    }
                    break;
                case 113:
                    int i9 = tTVideoEngineImpl.mSetValidSurfaceTimeout;
                    tTVideoEngineImpl.mSetValidSurfaceTimeout = 0;
                    break;
                case 114:
                    MediaPlayer mediaPlayer19 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer19 != null) {
                    }
                    break;
                case 121:
                    break;
                case 122:
                    break;
                case 142:
                    MediaPlayer mediaPlayer20 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer20 != null) {
                    }
                    break;
                case 145:
                    MediaPlayer mediaPlayer21 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer21 != null) {
                    }
                    break;
                case 147:
                    MediaPlayer mediaPlayer22 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer22 != null) {
                        break;
                    }
                    break;
                case 148:
                    break;
                case 154:
                    MediaPlayer mediaPlayer23 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer23 != null) {
                    }
                    break;
                case 156:
                    MediaPlayer mediaPlayer24 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer24 != null) {
                    }
                    break;
            }
            return -1;
        }

        /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
            java.lang.UnsupportedOperationException
            	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1060)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
            	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1085)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
            	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
            */
        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public long getLogValueLong(int r9) {
            /*
                Method dump skipped, instruction units count: 664
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.MyLoggerDataSource.getLogValueLong(int):long");
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public Map<String, Object> getLogValueMap(int i7) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || i7 != 155 || tTVideoEngineImpl.mVideoEngineGetInfoListener == null) {
                return null;
            }
            return tTVideoEngineImpl.mVideoEngineGetInfoListener.getInfoMap(4);
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public String getLogValueStr(int i7) {
            String str;
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            String str2 = "";
            if (tTVideoEngineImpl == null) {
                return "";
            }
            if (i7 == 0) {
                MediaPlayer mediaPlayer2 = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    String stringOption = mediaPlayer2.getStringOption(478);
                    int intOption = tTVideoEngineImpl.mMediaPlayer.getIntOption(141, -1);
                    if (intOption == 1) {
                        stringOption = "h265";
                    } else if (intOption == 33) {
                        stringOption = "h266";
                    }
                    if (!tTVideoEngineImpl.isInHousePlayer() && intOption == 0) {
                        stringOption = "h264";
                    }
                    str = TextUtils.isEmpty(stringOption) ? "unknown_codec" : stringOption;
                    com.mbridge.msdk.video.bt.component.e.A("video codec: ", str, TTVideoEngineInternal.logcatTag(tTVideoEngineImpl));
                    return str;
                }
            } else if (i7 == 1) {
                MediaPlayer mediaPlayer3 = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer3 != null) {
                    int intOption2 = mediaPlayer3.getIntOption(139, -1);
                    if (intOption2 == 0) {
                        return "opengl";
                    }
                    if (intOption2 == 1) {
                        return "nativewindow";
                    }
                }
            } else if (i7 == 2) {
                MediaPlayer mediaPlayer4 = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer4 != null) {
                    return mediaPlayer4.getStringOption(5002);
                }
            } else {
                if (i7 == 3) {
                    return tTVideoEngineImpl.mAPIString;
                }
                if (i7 == 4) {
                    return tTVideoEngineImpl.getNetClientSetByUser() == null ? "own" : "user";
                }
                if (i7 == 5) {
                    MediaPlayer mediaPlayer5 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer5 != null) {
                        return mediaPlayer5.getStringOption(71);
                    }
                } else if (i7 == 110) {
                    MediaPlayer mediaPlayer6 = tTVideoEngineImpl.mMediaPlayer;
                    if (mediaPlayer6 != null) {
                        return mediaPlayer6.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_ERR_NO_VIDEO);
                    }
                } else {
                    if (i7 == 111) {
                        if (TTVideoEngineImpl.mChipBoardName == null) {
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new FileReader("proc/cpuinfo"));
                                String line = bufferedReader.readLine();
                                while (true) {
                                    if (line == null) {
                                        break;
                                    }
                                    if (line.contains("Hardware")) {
                                        String[] strArrSplit = line.split(":");
                                        if (strArrSplit.length > 1) {
                                            str2 = strArrSplit[1];
                                        }
                                    } else {
                                        line = bufferedReader.readLine();
                                    }
                                }
                                String unused = TTVideoEngineImpl.mChipBoardName = str2.trim();
                            } catch (Exception e2) {
                                TTVideoEngineLog.d(e2);
                            }
                        }
                        return TTVideoEngineImpl.mChipBoardName;
                    }
                    switch (i7) {
                        case 29:
                            return tTVideoEngineImpl.mAuthorization;
                        case 37:
                            return DataLoaderHelper.getDataLoader().getStringValue(6);
                        case 46:
                            return tTVideoEngineImpl.mLogger != null ? tTVideoEngineImpl.mLogger.getExtraInfo() : "";
                        case 55:
                            MediaPlayer mediaPlayer7 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer7 != null) {
                                return mediaPlayer7.getStringOption(609);
                            }
                            break;
                        case 65:
                            MediaPlayer mediaPlayer8 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer8 != null) {
                                return mediaPlayer8.getStringOption(516);
                            }
                            break;
                        case 76:
                            return tTVideoEngineImpl.currentVideoInfo != null ? tTVideoEngineImpl.currentVideoInfo.getValueStr(7) : "";
                        case 78:
                            MediaPlayer mediaPlayer9 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer9 != null) {
                                return mediaPlayer9.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST);
                            }
                            break;
                        case 80:
                            MediaPlayer mediaPlayer10 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer10 != null) {
                                return mediaPlayer10.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST);
                            }
                            break;
                        case 102:
                            return tTVideoEngineImpl.mAbrVer;
                        case 139:
                            if (tTVideoEngineImpl.getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_REPORT_PRELOAD_TRACEID, tTVideoEngineImpl.mEnableReportPreloadTraceId ? 1 : 0) != 1) {
                                return null;
                            }
                            String str3 = tTVideoEngineImpl.mVideoID;
                            String str4 = tTVideoEngineImpl.mMDLGroupId;
                            String preloadTraceId = DataLoaderHelper.getDataLoader().getPreloadTraceId(TextUtils.isEmpty(str4) ? str3 : str4);
                            String strLogcatTag = TTVideoEngineInternal.logcatTag(tTVideoEngineImpl);
                            StringBuilder sbQ = Z1.a.q("get preloadTraceId = ", preloadTraceId, ", groupId = ", str4, ", videoID = ");
                            sbQ.append(str3);
                            sbQ.append(", engine = ");
                            sbQ.append(tTVideoEngineImpl);
                            TTVideoEngineLog.i(strLogcatTag, sbQ.toString());
                            if (TextUtils.isEmpty(preloadTraceId)) {
                                return preloadTraceId;
                            }
                            DataLoaderHelper.getDataLoader().resetPreloadTraceId(str3);
                            com.mbridge.msdk.video.bt.component.e.A("reset preloadTraceId = ", preloadTraceId, TTVideoEngineInternal.logcatTag(tTVideoEngineImpl));
                            return preloadTraceId;
                        case 143:
                            return (tTVideoEngineImpl.getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_PRELOAD_GEAR, tTVideoEngineImpl.mEnablePreloadGear) != 1 || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) ? "" : mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRELOAD_GEAR);
                        case 146:
                            MediaPlayer mediaPlayer11 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer11 != null) {
                                String stringOption2 = mediaPlayer11.getStringOption(479);
                                str = TextUtils.isEmpty(stringOption2) ? "unknown_codec" : stringOption2;
                                com.mbridge.msdk.video.bt.component.e.A("audio codec: ", str, TTVideoEngineInternal.logcatTag(tTVideoEngineImpl));
                                return str;
                            }
                            break;
                        case 151:
                            MediaPlayer mediaPlayer12 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer12 != null) {
                                return mediaPlayer12.getStringOption(481);
                            }
                            break;
                        case 157:
                            MediaPlayer mediaPlayer13 = tTVideoEngineImpl.mMediaPlayer;
                            if (mediaPlayer13 != null) {
                                return mediaPlayer13.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_STALL_DIFF_LIST);
                            }
                            break;
                        default:
                            switch (i7) {
                                case 31:
                                    try {
                                        return Build.BOARD;
                                    } catch (Exception e10) {
                                        TTVideoEngineLog.d(e10);
                                        return "";
                                    }
                                case 32:
                                    try {
                                        return Build.HARDWARE;
                                    } catch (Exception e11) {
                                        TTVideoEngineLog.d(e11);
                                        return "";
                                    }
                                case 33:
                                    MediaPlayer mediaPlayer14 = tTVideoEngineImpl.mMediaPlayer;
                                    if (mediaPlayer14 != null) {
                                        return mediaPlayer14.getStringOption(200);
                                    }
                                default:
                                    return "";
                            }
                            break;
                    }
                }
            }
            return "";
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public String getMediaLoaderInfo() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.getConfigInt(160, tTVideoEngineImpl.mDataLoaderEnable) != 0) {
                return DataLoaderHelper.getDataLoader().getPlayLog(tTVideoEngineImpl.mTraceId);
            }
            int configInt = tTVideoEngineImpl != null ? tTVideoEngineImpl.getConfigInt(160, tTVideoEngineImpl.mDataLoaderEnable) : 0;
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "videoEngine is:" + tTVideoEngineImpl + ", dataloader enable:" + configInt);
            return null;
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public void onInfo(int i7, Map map) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            switch (i7) {
                case 0:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                        videoEngineInfos.setKey(VideoEngineInfos.USING_BUFFERING_START_INFOS);
                        videoEngineInfos.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos, false);
                        break;
                    }
                    break;
                case 1:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                        videoEngineInfos2.setKey(VideoEngineInfos.USING_BUFFERING_END_INFOS);
                        videoEngineInfos2.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos2, false);
                        break;
                    }
                    break;
                case 2:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        JSONObject jSONObject = new JSONObject(map);
                        VideoEngineInfos videoEngineInfos3 = new VideoEngineInfos();
                        videoEngineInfos3.setKey(VideoEngineInfos.USING_FIRST_FRAME_SPLIT_INFOS);
                        videoEngineInfos3.setObject(jSONObject);
                        videoEngineInfos3.setGroupID(tTVideoEngineImpl.mGroupID);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos3, true);
                        break;
                    }
                    break;
                case 3:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos4 = new VideoEngineInfos();
                        videoEngineInfos4.setKey(VideoEngineInfos.USING_OUTSYNC_START_INFOS);
                        videoEngineInfos4.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos4, false);
                        break;
                    }
                    break;
                case 4:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos5 = new VideoEngineInfos();
                        videoEngineInfos5.setKey(VideoEngineInfos.USING_OUTSYNC_END_INFOS);
                        videoEngineInfos5.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos5, false);
                        break;
                    }
                    break;
                case 5:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos6 = new VideoEngineInfos();
                        videoEngineInfos6.setKey(VideoEngineInfos.USING_NO_RENDER_START_INFOS);
                        videoEngineInfos6.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos6, false);
                        break;
                    }
                    break;
                case 6:
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos7 = new VideoEngineInfos();
                        videoEngineInfos7.setKey(VideoEngineInfos.USING_NO_RENDER_END_INFOS);
                        videoEngineInfos7.setObject(map);
                        tTVideoEngineImpl.notifyEngineInfo(videoEngineInfos7, false);
                        break;
                    }
                    break;
            }
        }

        @Override // com.ss.ttvideoengine.log.EventLoggerSource
        public Map<String, String> versionInfo() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return null;
            }
            HashMap map = new HashMap();
            String value = TTPlayerConfiger.getValue(14, "");
            int i7 = tTVideoEngineImpl.mPlayerType;
            if (i7 == 0 || i7 == 1) {
                map.put("sv", TTVideoEngineImpl.SERVER_LOG_VERSION);
                MediaPlayer mediaPlayer = tTVideoEngineImpl.mMediaPlayer;
                if (mediaPlayer != null) {
                    String stringOption = mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_PLAYER_LIB_NAME);
                    com.mbridge.msdk.video.bt.component.e.A("playerLibName:", stringOption, TTVideoEngineInternal.logcatTag(tTVideoEngineImpl));
                    if ("ttmplayerbeta" == stringOption) {
                        map.put("pv", TTVideoEngineImpl.OWN_PLAYER_VERSION_BETA);
                    } else {
                        map.put("pv", TTVideoEngineImpl.OWN_PLAYER_VERSION);
                    }
                } else {
                    map.put("pv", TTVideoEngineImpl.OWN_PLAYER_VERSION);
                }
                map.put(t.f21505x, value);
                map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.10.172.31-standard");
            } else if (i7 == 2) {
                map.put("sv", TTVideoEngineImpl.SERVER_LOG_VERSION);
                map.put("pv", "1.0");
                map.put(t.f21505x, "0");
                map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.10.172.31-standard");
            } else if (i7 == 5) {
                map.put("sv", TTVideoEngineImpl.SERVER_LOG_VERSION);
                map.put("pv", TTVideoEngineImpl.EXO_PLAYER_VERSION);
                map.put(t.f21505x, "5");
                map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.10.172.31-standard");
            } else {
                map.put("sv", TTVideoEngineImpl.SERVER_LOG_VERSION);
                map.put("pv", TTVideoEngineImpl.OWN_LITE_PLAYER_VERSION);
                map.put(t.f21505x, value);
                map.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "1.10.172.31-standard");
            }
            map.put("trv", TextureRenderConfig.getValue(24));
            try {
                map.put("ffv", (String) T8.a.class.getMethod("getFFmpegVersion", null).invoke(null, null));
            } catch (Throwable th) {
                TTVideoEngineLog.w(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "get ffmpeg version error: " + th.toString());
            }
            return map;
        }
    }

    public static class MyPlayStateSupplier implements IPlayStateSupplier {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;
        private int mSidxVideoWindowSize = -1;
        private int mSidxAudioWindowSize = -1;

        public MyPlayStateSupplier(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public Map<String, IBufferInfo> getAudioBufferInfo() {
            List<VideoInfo> videoInfoList;
            HashMap map = new HashMap();
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoModel != null && (videoInfoList = tTVideoEngineImpl.mVideoModel.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                        ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                        String valueStr = videoInfo.getValueStr(15);
                        aBRBufferInfo.setStreamId(valueStr);
                        aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                        if (videoInfo.getBitrateFitterInfo() != null) {
                            aBRBufferInfo.setHeadSize(r4.getHeaderSize());
                        }
                        map.put("" + videoInfo.getValueInt(3), aBRBufferInfo);
                    }
                }
            }
            return map;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getAverageDownloadSpeed(int i7, int i9, boolean z3) {
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor != null) {
                return iSpeedPredictor.getAverageDownloadSpeed(i7, i9, z3);
            }
            return -1.0f;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadAudioBitrate() {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return -1;
            }
            return tTVideoEngineImpl.mABRCurrentDownloadedAudioBitrate;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadAudioSegmentIndex() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getIntOption(519, -1);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadVideoBitrate() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getIntOption(601, -1);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentDownloadVideoSegmentIndex() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getIntOption(520, -1);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getCurrentPlaybackTime() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return mediaPlayer.getCurrentPosition();
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getDownloadSpeed() {
            Map<String, String> downloadSpeed;
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor == null || (downloadSpeed = iSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO)) == null || downloadSpeed.get("download_speed") == null) {
                return -1.0f;
            }
            return Float.parseFloat(downloadSpeed.get("download_speed"));
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getLoaderType() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            try {
                return Integer.parseInt(mediaPlayer.getStringOption(200));
            } catch (Exception e2) {
                TTVideoEngineLog.d(e2);
                return -1;
            }
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getMaxCacheAudioTime() {
            MediaPlayer mediaPlayer;
            int intOption;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                return 30000;
            }
            return intOption * 1000;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getMaxCacheVideoTime() {
            MediaPlayer mediaPlayer;
            int intOption;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                return 30000;
            }
            return intOption * 1000;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getNetworkSpeed() {
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor == null) {
                return -1.0f;
            }
            float predictSpeed = iSpeedPredictor.getPredictSpeed(0);
            TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "[ABR] get network speed:" + predictSpeed);
            return predictSpeed;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getNetworkState() {
            return TTNetWorkListener.getInstance().getCurrentAccessType();
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getPlaySpeed() {
            PlaybackParams playbackParams;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (playbackParams = tTVideoEngineImpl.mPlaybackParams) == null) {
                return 1.0f;
            }
            return playbackParams.getSpeed();
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getPlayerAudioCacheTime() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return (int) mediaPlayer.getLongOption(73, -1L);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public int getPlayerVideoCacheTime() {
            MediaPlayer mediaPlayer;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return -1;
            }
            return (int) mediaPlayer.getLongOption(72, -1L);
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public List<? extends ISegmentInfo> getSegmentInfoList(int i7, int i9) {
            MediaPlayer mediaPlayer;
            Object objectOption;
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.mMediaPlayer) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (i7 != this.mSidxVideoWindowSize) {
                this.mSidxVideoWindowSize = i7;
                mediaPlayer.setIntOption(522, i7);
            }
            if (i9 != this.mSidxAudioWindowSize) {
                this.mSidxAudioWindowSize = i9;
                mediaPlayer.setIntOption(523, i9);
            }
            if ((mediaPlayer instanceof MediaPlayerWrapper) && (objectOption = ((MediaPlayerWrapper) mediaPlayer).getObjectOption(521)) != null) {
                for (Object obj : (Object[]) objectOption) {
                    arrayList.add(new SegmentInfo(obj));
                }
            }
            return arrayList;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public float getSpeedConfidence() {
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            if (iSpeedPredictor == null) {
                return -1.0f;
            }
            float lastPredictConfidence = iSpeedPredictor.getLastPredictConfidence();
            TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "[ABR] get network confidence:" + lastPredictConfidence);
            return lastPredictConfidence;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public Queue<IABRModuleSpeedRecord> getTimelineNetworkSpeed() {
            return null;
        }

        @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
        public Map<String, IBufferInfo> getVideoBufferInfo() {
            List<VideoInfo> videoInfoList;
            HashMap map = new HashMap();
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl != null && tTVideoEngineImpl.mVideoModel != null && (videoInfoList = tTVideoEngineImpl.mVideoModel.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                        String valueStr = videoInfo.getValueStr(15);
                        aBRBufferInfo.setStreamId(valueStr);
                        aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                        if (videoInfo.getBitrateFitterInfo() != null) {
                            aBRBufferInfo.setHeadSize(r4.getHeaderSize());
                        }
                        map.put("" + videoInfo.getValueInt(3), aBRBufferInfo);
                    }
                }
            }
            return map;
        }
    }

    public static class MyReleaseRunnable implements Runnable {
        private IABRModule mABRModule;
        private WeakReference<TTVideoEngineImpl> mEngineRef;
        private MediaPlayer mPlayer;

        public MyReleaseRunnable(TTVideoEngineImpl tTVideoEngineImpl, MediaPlayer mediaPlayer, IABRModule iABRModule) {
            this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.mPlayer = mediaPlayer;
            this.mABRModule = iABRModule;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mPlayer != null) {
                try {
                    TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(this.mEngineRef.get()), "MyReleaseRunnable release");
                    this.mPlayer.release();
                    this.mPlayer = null;
                    IABRModule iABRModule = this.mABRModule;
                    if (iABRModule != null) {
                        iABRModule.release();
                        this.mABRModule = null;
                    }
                } catch (Exception e2) {
                    TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(this.mEngineRef.get()), e2.toString());
                }
            }
        }
    }

    public static class MySubFetcherListener implements SubInfoFetcher.FetcherListener {
        private final WeakReference<TTVideoEngineImpl> mVideoEngineRef;

        public MySubFetcherListener(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.fetcher.SubInfoFetcher.FetcherListener
        public void onCompletion(String str, Error error) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mVideoEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            SubInfoListener subInfoListener = tTVideoEngineImpl.mSubInfoListener;
            SubInfoSimpleCallBack subInfoSimpleCallBack = tTVideoEngineImpl.mSubInfoCallBack;
            if (subInfoListener != null && tTVideoEngineImpl.mEnableSub > 0) {
                subInfoListener.onSubPathInfo(str, error);
            } else if (subInfoSimpleCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "mSubInfoListener is null");
            } else {
                subInfoSimpleCallBack.onSubPathInfo(str, error);
            }
            if (str != null && error == null) {
                if (tTVideoEngineImpl.mMediaPlayer == null || tTVideoEngineImpl.mLogger == null) {
                    return;
                }
                tTVideoEngineImpl._setSubInfoToMediaPlayer(str);
                return;
            }
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "sub fetch info failed:" + error.toString());
            if (tTVideoEngineImpl.mLogger != null) {
                tTVideoEngineImpl.mLogger.setSubtitleError(error.toString());
            }
        }

        @Override // com.ss.ttvideoengine.fetcher.SubInfoFetcher.FetcherListener
        public void onLog(String str) {
            TTVideoEngineLog.i(TTVideoEngineInternal.logcatTag(this.mVideoEngineRef.get()), "sub fetcher cancelled");
        }
    }

    public static class MyTextureLogListenerExt implements TextureRenderLog.OnLogListenerExt {
        private MyTextureLogListenerExt() {
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void d(String str, String str2) {
            TTVideoEngineLog.d(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void e(String str, String str2) {
            TTVideoEngineLog.e(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void i(String str, String str2) {
            TTVideoEngineLog.i(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void k(String str, String str2) {
            TTVideoEngineLog.k(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void t(String str, String str2) {
            TTVideoEngineLog.t(str, str2);
        }

        @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
        public void w(String str, String str2) {
            TTVideoEngineLog.w(str, str2);
        }
    }

    public static class RecursionDeleteFileRunnable implements Runnable {
        private File mNeedDeleteFile;

        public RecursionDeleteFileRunnable(File file) {
            this.mNeedDeleteFile = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTHelper.recursionDeleteFile(this.mNeedDeleteFile);
        }
    }

    public static class SmartUrlInfoCallback implements SmartUrlFetcher.Callback {
        private WeakReference<TTVideoEngineImpl> mEngineRef;
        private MyFetcherListener mListener;

        public SmartUrlInfoCallback(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            this.mListener = new MyFetcherListener(tTVideoEngineImpl);
        }

        @Override // com.ss.ttvideoengine.source.strategy.SmartUrlFetcher.Callback
        public void onComplete(@NonNull SmartUrlFetcher.RequestParams requestParams, int i7, @NonNull SmartUrlFetcher.Result result) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            TTVideoEngineLog.d(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetchSmartUrlInfo success " + result);
            tTVideoEngineImpl.mLogger.setIsVideoModelCache(i7 != 1 ? 0 : 1);
            if (result.isEncodeStream()) {
                this.mListener.onCompletion((VideoModel) result.videoModel, null);
            } else if (tTVideoEngineImpl.mCodecStrategyAdapter != null) {
                tTVideoEngineImpl.mCodecStrategyAdapter.fallbackToDirectUrl();
            }
        }

        @Override // com.ss.ttvideoengine.source.strategy.SmartUrlFetcher.Callback
        public void onError(@NonNull SmartUrlFetcher.RequestParams requestParams, @NonNull Error error) {
            TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
            if (tTVideoEngineImpl == null) {
                return;
            }
            TTVideoEngineLog.e(TTVideoEngineInternal.logcatTag(tTVideoEngineImpl), "fetchSmartUrlInfo failed:" + error.toString());
            if (error.parameters.containsKey("log_id")) {
                tTVideoEngineImpl.mLogger.setStringOption(15, (String) error.parameters.get("log_id"));
            }
            tTVideoEngineImpl._logFetchedFailed(error);
            tTVideoEngineImpl.mCodecStrategyAdapter.fallbackToDirectUrl();
        }
    }

    public class TTVideoEngineLooperThread2 {
        public static final int INJECT_MSG_THREAD_NOTALLOW_DESTROY = 0;
        private static final String PARAM_COND = "msgCond";
        private static final String PARAM_OBJ = "paramObj";
        private static final String PARAM_OBJ1 = "paramObj1";
        private static final String PARAM_OBJ2 = "paramObj2";
        private static final String TAG = "TTVideoEngineLooperThread";
        static final long TIMEOUT_MSG_DEFAULT = 500;
        static final long TIMEOUT_MSG_NO_LIMIT = -1;
        private boolean isLastHandlerThreadNull;
        private List<Condition> mCondList;
        private TTVideoEngineImpl mEngine;
        private Lock mEngineMsgLock;
        Parcel mEngineMsgRetValue;
        private Lock mMainMsgLock;
        Parcel mMainMsgRetValue;
        private HandlerThread mMessageThread;
        private Handler mEngineMsgHandler = null;
        private Handler mMainLooperHandler = null;
        private boolean mIsHandlingMainMsg = false;
        boolean mInjectedMsgThread = false;
        boolean mInjectedMsgNotAllowDestroy = false;
        private String lastHandlerThreadStr = "";
        private String lastCallbackLooperStr = "";

        public class MyMainLooperHandler extends Handler {
            private WeakReference<TTVideoEngineImpl> mEngineRef;

            public MyMainLooperHandler(TTVideoEngineImpl tTVideoEngineImpl, @NonNull Looper looper) {
                super(looper);
                this.mEngineRef = null;
                this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Map map;
                Condition condition;
                Object obj;
                TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
                if (tTVideoEngineImpl == null) {
                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "engine is null, return.");
                    return;
                }
                Object obj2 = message.obj;
                String str = null;
                if (obj2 != null) {
                    map = (Map) obj2;
                    condition = map.containsKey(TTVideoEngineLooperThread2.PARAM_COND) ? (Condition) map.get(TTVideoEngineLooperThread2.PARAM_COND) : null;
                    obj = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ) ? map.get(TTVideoEngineLooperThread2.PARAM_OBJ) : null;
                } else {
                    map = null;
                    condition = null;
                    obj = null;
                }
                int i7 = message.what;
                if (i7 != 600) {
                    switch (i7) {
                        case 400:
                            tTVideoEngineImpl.mListenerCompact.onPlaybackStateChanged(tTVideoEngineImpl.mEngineWrapper, message.arg1);
                            break;
                        case 401:
                            int i9 = message.arg1;
                            if (message.arg2 == 1 || i9 != 3) {
                                tTVideoEngineImpl.mListenerCompact.onLoadStateChanged(tTVideoEngineImpl.mEngineWrapper, i9);
                            }
                            break;
                        case 402:
                            tTVideoEngineImpl.mListenerCompact.onVideoSizeChanged(tTVideoEngineImpl.mEngineWrapper, message.arg1, message.arg2);
                            break;
                        case 403:
                            tTVideoEngineImpl.mListenerCompact.onBufferingUpdate(tTVideoEngineImpl.mEngineWrapper, message.arg1);
                            break;
                        case 404:
                            tTVideoEngineImpl.mListenerCompact.onPrepare(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 405:
                            tTVideoEngineImpl.mListenerCompact.onPrepared(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 406:
                            if (obj instanceof String) {
                                String str2 = (String) obj;
                                if (!str2.equals(tTVideoEngineImpl.mTraceId)) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "MSG_NOTIFY_RENDER_START engine:" + tTVideoEngineImpl + ", traceId not same, should be:" + str2 + ", now:" + tTVideoEngineImpl.mTraceId);
                                } else {
                                    tTVideoEngineImpl.mListenerCompact.onRenderStart(tTVideoEngineImpl.mEngineWrapper);
                                }
                            }
                            break;
                        case 407:
                            tTVideoEngineImpl.mListenerCompact.onStreamChanged(tTVideoEngineImpl.mEngineWrapper, message.arg1);
                            break;
                        case 408:
                            tTVideoEngineImpl.mListenerCompact.onCompletion(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 409:
                            tTVideoEngineImpl.mListenerCompact.onError((Error) obj);
                            break;
                        case 410:
                            tTVideoEngineImpl.mListenerCompact.onVideoStatusException(message.arg1);
                            break;
                        case 411:
                            VideoModel videoModel = (VideoModel) obj;
                            VideoInfoListener videoInfoListener = tTVideoEngineImpl.mVideoInfoListener;
                            if (videoInfoListener != null) {
                                boolean zOnFetchedVideoInfo = videoInfoListener.onFetchedVideoInfo(videoModel);
                                TTVideoEngineLooperThread2.this.mMainMsgRetValue.setDataPosition(0);
                                TTVideoEngineLooperThread2.this.mMainMsgRetValue.writeInt(zOnFetchedVideoInfo ? 1 : 0);
                            }
                            break;
                        case 412:
                            VideoEngineInfoListener videoEngineInfoListener = tTVideoEngineImpl.mVideoEngineInfoListener;
                            if (videoEngineInfoListener != null) {
                                videoEngineInfoListener.onVideoEngineInfos((VideoEngineInfos) obj);
                            }
                            break;
                        case 413:
                            Error error = (Error) obj;
                            if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                str = (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                            }
                            tTVideoEngineImpl.mListenerCompact.onVideoURLRouteFailed(error, str);
                            break;
                        case 414:
                            boolean z3 = message.arg1 == 1;
                            SeekCompletionListener seekCompletionListener = tTVideoEngineImpl.mSeekCompletionListener;
                            if (seekCompletionListener != null) {
                                seekCompletionListener.onCompletion(z3);
                                tTVideoEngineImpl.mSeekCompletionListener = null;
                            }
                            break;
                        case 415:
                            if (obj instanceof Map) {
                                Map map2 = (Map) obj;
                                int iIntValue = ((Integer) map2.get("bufferStartAction")).intValue();
                                String str3 = (String) map2.get("traceid");
                                if (str3 == tTVideoEngineImpl.mTraceId) {
                                    tTVideoEngineImpl.mListenerCompact.onBufferStart(message.arg1, message.arg2, iIntValue);
                                } else {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "MSG_NOTIFY_BUFFER_START engine:" + tTVideoEngineImpl + ", traceId not same, should be:" + str3 + ", now:" + tTVideoEngineImpl.mTraceId);
                                }
                            }
                            break;
                        case 416:
                            tTVideoEngineImpl.mListenerCompact.onBufferEnd(message.arg1);
                            break;
                        case 417:
                            tTVideoEngineImpl.mListenerCompact.onVideoStreamBitrateChanged((Resolution) obj, message.arg1);
                            break;
                        case 418:
                            tTVideoEngineImpl.mListenerCompact.onSARChanged(message.arg1, message.arg2);
                            break;
                        case 419:
                            tTVideoEngineImpl.mListenerCompact.onReadyForDisplay(tTVideoEngineImpl.mEngineWrapper);
                            break;
                        case 420:
                            tTVideoEngineImpl.mListenerCompact.onAVBadInterlaced((Map) obj);
                            break;
                        case 421:
                            Map map3 = (Map) obj;
                            tTVideoEngineImpl.mListenerCompact.onFrameAboutToBeRendered(tTVideoEngineImpl.mEngineWrapper, ((Integer) map3.get("type")).intValue(), ((Long) map3.get("pts")).longValue(), ((Long) map3.get("wallClockTime")).longValue(), (HashMap) map3.get("frameData"));
                            break;
                        case 422:
                            if (obj instanceof String) {
                                String str4 = (String) obj;
                                if (!str4.equals(tTVideoEngineImpl.mTraceId)) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "MSG_NOTIFY_VIDEO_SECOND_FRAME engine:" + tTVideoEngineImpl + ", traceId not same, should be:" + str4 + ", now:" + tTVideoEngineImpl.mTraceId);
                                } else {
                                    tTVideoEngineImpl.mListenerCompact.onVideoSecondFrame(tTVideoEngineImpl.mEngineWrapper);
                                }
                            }
                            break;
                        case 423:
                            tTVideoEngineImpl.mLogger.showedFirstAVSyncVideoFrame(((Long) obj).longValue());
                            tTVideoEngineImpl.mListenerCompact.onFirstAVSyncFrame(TTVideoEngineImpl.this.mEngineWrapper);
                            break;
                        case 424:
                            tTVideoEngineImpl.mListenerCompact.onRefreshSurface(TTVideoEngineImpl.this.mEngineWrapper);
                            break;
                        case 425:
                            ListenerCompact listenerCompact = tTVideoEngineImpl.mListenerCompact;
                            if (listenerCompact != null) {
                                listenerCompact.onCurrentPlaybackTimeUpdate(TTVideoEngineImpl.this.mEngineWrapper, message.arg1);
                            }
                            break;
                        default:
                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "unknown message: " + message.what);
                            break;
                    }
                } else {
                    tTVideoEngineImpl.mListenerCompact.onABRPredictBitrate(message.arg1, message.arg2);
                }
                TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = TTVideoEngineLooperThread2.this;
                tTVideoEngineLooperThread2.notifyMsgComplete(tTVideoEngineLooperThread2.mMainMsgLock, condition);
            }
        }

        public class RunnableMsgHandler implements Runnable {
            Message msg;
            WeakReference<Handler> msgHandler;

            public RunnableMsgHandler(Handler handler, Message message) {
                this.msgHandler = new WeakReference<>(handler);
                this.msg = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                Handler handler;
                WeakReference<Handler> weakReference = this.msgHandler;
                if (weakReference == null || (handler = weakReference.get()) == null) {
                    return;
                }
                handler.handleMessage(this.msg);
            }
        }

        public TTVideoEngineLooperThread2(TTVideoEngineImpl tTVideoEngineImpl) {
            this.mEngine = tTVideoEngineImpl;
        }

        private boolean isAsyncParaChanged(HandlerThread handlerThread, Looper looper) {
            String str = "isAsyncParaChanged(" + handlerThread + "，" + looper + ") , ";
            if (looper == null) {
                looper = Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper();
            }
            boolean z3 = true;
            boolean z7 = this.mMainLooperHandler.getLooper() != looper;
            if (handlerThread == null ? this.isLastHandlerThreadNull : this.mMessageThread == handlerThread) {
                z3 = z7;
            }
            String str2 = "last time AsyncPara:" + this.lastHandlerThreadStr + "，" + this.lastCallbackLooperStr;
            String str3 = z3 ? "，AsyncPara have changed！" : "，AsyncPara is same as last time！";
            TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), str + str2 + str3 + " ---TTVideoEnginePool");
            return z3;
        }

        public boolean checkEngineLooperThread(boolean z3) {
            if (this.mIsHandlingMainMsg && z3) {
                TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "mIsHandlingMainMsg return false, thread:" + Looper.myLooper().getThread());
                return false;
            }
            Lock lock = this.mEngineMsgLock;
            if (lock != null) {
                lock.lock();
                if (this.mEngineMsgHandler != null && Looper.myLooper() != this.mEngineMsgHandler.getLooper()) {
                    this.mEngineMsgLock.unlock();
                    return true;
                }
                this.mEngineMsgLock.unlock();
            }
            return false;
        }

        public boolean checkSendMainLooper() {
            if (this.mEngineMsgHandler == null) {
                return false;
            }
            Handler handler = this.mMainLooperHandler;
            if (handler != null && handler.getLooper() != null && this.mMainLooperHandler.getLooper().getThread() != null && !this.mMainLooperHandler.getLooper().getThread().isAlive()) {
                TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "main looper thread is not alive, return false");
                return false;
            }
            Looper looperMyLooper = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
            Handler handler2 = this.mMainLooperHandler;
            if (handler2 != null && handler2.getLooper() != looperMyLooper) {
                return true;
            }
            if (this.mMainLooperHandler != null) {
                TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "mainHandler looper:" + this.mMainLooperHandler.getLooper());
            }
            return false;
        }

        public void closeEngineLooperThread() {
            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), " closeEngineLooperThread, handlerThread:" + this.mMessageThread + " ---TTVideoEnginePool");
            Lock lock = this.mEngineMsgLock;
            if (lock != null) {
                lock.lock();
                List<Condition> list = this.mCondList;
                if (list != null && !list.isEmpty()) {
                    for (int i7 = 0; i7 < this.mCondList.size(); i7++) {
                        this.mCondList.get(i7).signalAll();
                    }
                    this.mCondList.clear();
                }
                Handler handler = this.mEngineMsgHandler;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    Looper looper = this.mEngineMsgHandler.getLooper();
                    if (!this.mInjectedMsgThread || !this.mInjectedMsgNotAllowDestroy) {
                        looper.quit();
                    }
                    this.mEngineMsgHandler = null;
                }
                this.mEngineMsgLock.unlock();
            }
        }

        public boolean isStarted() {
            return this.mEngineMsgHandler != null;
        }

        public void notifyMsgComplete(Lock lock, Condition condition) {
            if (condition != null) {
                lock.lock();
                condition.signal();
                lock.unlock();
            }
        }

        public void postEngineMessage(int i7) {
            postEngineMessage(i7, 0, 0, null);
        }

        public void postEngineMessageDelay(int i7, int i9) {
            postEngineMessageDelay(i7, 0, 0, null, null, i9);
        }

        public void postMainLooperMessage(int i7, int i9, int i10, Object obj) {
            postMainLooperMessage(i7, i9, i10, obj, null);
        }

        public void refreshAsyncPara(HandlerThread handlerThread, Looper looper) {
            if (isAsyncParaChanged(handlerThread, looper)) {
                closeEngineLooperThread();
                start(handlerThread, looper);
            }
        }

        public void runOnLooperThread(Runnable runnable) {
            Handler handler;
            if (!checkEngineLooperThread(false)) {
                runnable.run();
            } else {
                if (this.mEngine.mState == 5 || (handler = this.mEngineMsgHandler) == null) {
                    return;
                }
                handler.post(runnable);
            }
        }

        public boolean sendEngineMessage(int i7, long j) {
            return sendEngineMessage(i7, j, 0, 0, null);
        }

        public void sendMainLooperMessage(int i7, int i9, int i10, Object obj) {
            if (this.mMainLooperHandler != null) {
                HashMap map = new HashMap();
                Condition conditionNewCondition = this.mMainMsgLock.newCondition();
                Message messageObtainMessage = this.mMainLooperHandler.obtainMessage(i7, i9, i10);
                map.put(PARAM_OBJ, obj);
                map.put(PARAM_COND, conditionNewCondition);
                try {
                    try {
                        this.mMainMsgLock.lock();
                        this.mIsHandlingMainMsg = true;
                        messageObtainMessage.obj = map;
                        messageObtainMessage.sendToTarget();
                        conditionNewCondition.await();
                        this.mIsHandlingMainMsg = false;
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                } finally {
                    this.mMainMsgLock.unlock();
                }
            }
        }

        public void setIntValue(int i7, int i9) {
            if (i7 != 0) {
                return;
            }
            this.mInjectedMsgNotAllowDestroy = i9 != 0;
        }

        public void start(HandlerThread handlerThread, Looper looper) {
            TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "start, handlerThread:" + handlerThread);
            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), " start, handlerThread:" + handlerThread + " ---TTVideoEnginePool");
            this.lastHandlerThreadStr = handlerThread + "";
            this.lastCallbackLooperStr = looper + "";
            this.mEngineMsgLock = new ReentrantLock();
            this.mCondList = new ArrayList();
            this.mEngineMsgRetValue = Parcel.obtain();
            if (handlerThread != null) {
                this.mMessageThread = handlerThread;
                this.mInjectedMsgThread = true;
                this.isLastHandlerThreadNull = false;
            } else {
                this.mMessageThread = new HandlerThread("engineMsgLooper");
                this.isLastHandlerThreadNull = true;
            }
            if (this.mMessageThread.getLooper() == null) {
                this.mMessageThread.start();
            }
            this.mEngineMsgHandler = new MessageHandler(this.mEngine, this.mMessageThread.getLooper());
            this.mMainMsgLock = new ReentrantLock();
            this.mMainMsgRetValue = Parcel.obtain();
            if (looper == null) {
                looper = Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper();
            }
            this.mMainLooperHandler = new MyMainLooperHandler(this.mEngine, looper);
            TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "enable engine looper thread");
        }

        public void postEngineMessage(int i7, int i9) {
            postEngineMessage(i7, i9, 0, null);
        }

        public void postEngineMessageDelay(int i7, int i9, int i10, Object obj, Object obj2, int i11) {
            Handler handler;
            if (this.mEngine.mState == 5 || (handler = this.mEngineMsgHandler) == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put(PARAM_OBJ, obj);
            if (obj2 != null) {
                map.put(PARAM_OBJ1, obj2);
            }
            Message messageObtainMessage = handler.obtainMessage(i7, i9, i10);
            messageObtainMessage.obj = map;
            handler.postDelayed(new RunnableMsgHandler(handler, messageObtainMessage), i11);
        }

        public void postMainLooperMessage(int i7, int i9, int i10, Object obj, Object obj2) {
            if (this.mMainLooperHandler != null) {
                HashMap map = new HashMap();
                map.put(PARAM_OBJ, obj);
                if (obj2 != null) {
                    map.put(PARAM_OBJ1, obj2);
                }
                Message messageObtainMessage = this.mMainLooperHandler.obtainMessage(i7, i9, i10);
                messageObtainMessage.obj = map;
                messageObtainMessage.sendToTarget();
            }
        }

        public boolean sendEngineMessage(int i7, long j, int i9) {
            return sendEngineMessage(i7, j, i9, 0, null);
        }

        public class MessageHandler extends Handler {
            private WeakReference<TTVideoEngineImpl> mEngineRef;

            public MessageHandler(TTVideoEngineImpl tTVideoEngineImpl) {
                this.mEngineRef = null;
                this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Map map;
                Object obj;
                Condition condition;
                String str;
                String str2;
                TTVideoEngineImpl tTVideoEngineImpl = this.mEngineRef.get();
                if (tTVideoEngineImpl == null) {
                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "engine is null, return.");
                    return;
                }
                Object obj2 = message.obj;
                str = null;
                String str3 = null;
                str = null;
                String str4 = null;
                map = null;
                Map<Integer, String> map2 = null;
                if (obj2 != null) {
                    map = (Map) obj2;
                    Condition condition2 = map.containsKey(TTVideoEngineLooperThread2.PARAM_COND) ? (Condition) map.get(TTVideoEngineLooperThread2.PARAM_COND) : null;
                    obj = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ) ? map.get(TTVideoEngineLooperThread2.PARAM_OBJ) : null;
                    condition = condition2;
                } else {
                    map = null;
                    obj = null;
                    condition = null;
                }
                int i7 = message.what;
                if (i7 == 111) {
                    TTVideoEngineImpl.this._doSetTraitObject(message.arg1, (TraitObject) obj);
                } else if (i7 != 300) {
                    if (i7 != 301) {
                        switch (i7) {
                            case 1:
                                tTVideoEngineImpl._doPlay();
                                break;
                            case 2:
                                tTVideoEngineImpl._doPause();
                                break;
                            case 3:
                                tTVideoEngineImpl._doStop();
                                break;
                            case 4:
                                tTVideoEngineImpl._doRelease();
                                break;
                            case 5:
                                tTVideoEngineImpl._doReleaseAsync();
                                break;
                            case 6:
                                tTVideoEngineImpl._doSetLooping(message.arg1 == 1);
                                break;
                            case 7:
                                tTVideoEngineImpl._seekTo(message.arg1, false);
                                break;
                            case 8:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_configResolution invalid param");
                                } else {
                                    Resolution resolution = (Resolution) obj;
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        map2 = (Map) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                                    }
                                    tTVideoEngineImpl._switchToResolution(resolution, map2);
                                }
                                break;
                            case 9:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_setPlayerVolume invalid param");
                                } else {
                                    float fFloatValue = ((Float) obj).floatValue();
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        tTVideoEngineImpl.setPlayerVolume(fFloatValue, ((Float) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1)).floatValue());
                                    } else {
                                        tTVideoEngineImpl.setPlayerVolume(fFloatValue, fFloatValue);
                                    }
                                }
                                break;
                            case 10:
                                tTVideoEngineImpl._setPlayerMute(message.arg1 == 1);
                                break;
                            case 11:
                                tTVideoEngineImpl._pauseByInterruption();
                                break;
                            case 12:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetDataSource invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetDataSource((FileDescriptor) obj);
                                }
                                break;
                            case 13:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetDataSource invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetDataSource((IMediaDataSource) obj);
                                }
                                break;
                            case 14:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetVideoID invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetVideoID((String) obj);
                                }
                                break;
                            case 15:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetVideoID invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetPreloaderItem((TTAVPreloaderItem) obj);
                                }
                                break;
                            case 16:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetVideoModel invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetVideoModel((IVideoModel) obj);
                                }
                                break;
                            case 17:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetPlayItem invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetPlayItem((TTVideoEnginePlayItem) obj);
                                }
                                break;
                            case 18:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetLocalURL invalid param");
                                } else {
                                    tTVideoEngineImpl._doSetLocalURL((String) obj);
                                }
                                break;
                            case 19:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetDirectURL invalid param");
                                } else {
                                    String str5 = (String) obj;
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        tTVideoEngineImpl._doSetDirectURL(str5, (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1));
                                    } else {
                                        tTVideoEngineImpl._doSetDirectURL(str5, new String[]{str5});
                                    }
                                }
                                break;
                            case 20:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setDirectUrlUseDataLoader invalid param");
                                } else {
                                    String[] strArr = (String[]) obj;
                                    if (map != null) {
                                        str = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1) ? (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1) : null;
                                        str2 = map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ2) ? (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ2) : null;
                                    } else {
                                        str = null;
                                        str2 = null;
                                    }
                                    tTVideoEngineImpl._doSetDirectUrlUseDataLoader(strArr, str, str2, 0L, null);
                                }
                                break;
                            case 21:
                                if (obj == null) {
                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setDirectUrlUseDataLoader invalid param");
                                } else {
                                    String str6 = (String) obj;
                                    if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                        str4 = (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                                    }
                                    tTVideoEngineImpl.setDirectUrlUseDataLoaderByFilePath(new String[]{str6}, str4);
                                }
                                break;
                            case 22:
                                tTVideoEngineImpl._doPrepare();
                                break;
                            case 23:
                                tTVideoEngineImpl._doStart();
                                break;
                            case 24:
                                tTVideoEngineImpl._doHeartBeatThings();
                                break;
                            default:
                                switch (i7) {
                                    case 26:
                                        if (obj == null) {
                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setStrategySource invalid param");
                                        } else {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setStrategySource");
                                            tTVideoEngineImpl.doSetStrategySource((StrategySource) obj);
                                        }
                                        break;
                                    case 27:
                                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper forceDraw");
                                        tTVideoEngineImpl.doForceDraw();
                                        break;
                                    case 28:
                                        com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("looper setRotation "), message.arg1, TTVideoEngineImpl.this.logcatTag());
                                        tTVideoEngineImpl.doSetRotation(message.arg1);
                                        break;
                                    case 29:
                                        com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("looper setMirrorHorizontal "), message.arg1, TTVideoEngineImpl.this.logcatTag());
                                        tTVideoEngineImpl.doSetMirrorHorizontal(message.arg1 > 0);
                                        break;
                                    case 30:
                                        com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("looper setMirrorVertical "), message.arg1, TTVideoEngineImpl.this.logcatTag());
                                        tTVideoEngineImpl.doSetMirrorVertical(message.arg1 > 0);
                                        break;
                                    case 31:
                                        if (obj == null) {
                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "doSetPlayAuthToken invalid param");
                                        } else {
                                            TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "looper setPlayAuthToken");
                                            tTVideoEngineImpl.doSetPlayAuthToken((String) obj);
                                        }
                                        break;
                                    case 32:
                                        if (obj == null) {
                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "setDirectUrlUseDataLoader invalid param");
                                        } else {
                                            DirectUrlItem directUrlItem = (DirectUrlItem) obj;
                                            tTVideoEngineImpl._doSetDirectUrlUseDataLoader(directUrlItem.allUrls(), directUrlItem.fileKey(), directUrlItem.vid(), directUrlItem.cdnExpiredTime(), directUrlItem.urlExpireTimes());
                                        }
                                        break;
                                    case 33:
                                        tTVideoEngineImpl._doResetByPool();
                                        break;
                                    case 34:
                                        tTVideoEngineImpl._createPlayerAsync();
                                        break;
                                    case 35:
                                        tTVideoEngineImpl._doClearTextureRef();
                                        break;
                                    default:
                                        switch (i7) {
                                            case 50:
                                                tTVideoEngineImpl._doSetAsyncInit(message.arg1 == 1, message.arg2);
                                                break;
                                            case 51:
                                                if (obj == null) {
                                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_setUnSupportSampleRates invalid param");
                                                } else {
                                                    tTVideoEngineImpl._setUnSupportSampleRates((int[]) obj);
                                                }
                                                break;
                                            case 52:
                                                tTVideoEngineImpl._doSetTestSpeedEnable(message.arg1);
                                                break;
                                            case 53:
                                                if (obj == null) {
                                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetPlaybackParams invalid param");
                                                } else {
                                                    tTVideoEngineImpl._doSetPlaybackParams((PlaybackParams) obj);
                                                }
                                                break;
                                            case 54:
                                                tTVideoEngineImpl.lambda$_setSurfaceSync$4((Surface) obj);
                                                break;
                                            case 55:
                                                tTVideoEngineImpl._doSetSurfaceHolder((SurfaceHolder) obj, message.arg1 == 1);
                                                break;
                                            case 56:
                                                tTVideoEngineImpl._doSetPlayerSurface((Surface) obj, message.arg1);
                                                break;
                                            case 57:
                                                String str7 = (String) obj;
                                                if (map != null && map.containsKey(TTVideoEngineLooperThread2.PARAM_OBJ1)) {
                                                    str3 = (String) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1);
                                                }
                                                tTVideoEngineImpl._doSetCustomHeader(str7, str3);
                                                break;
                                            default:
                                                switch (i7) {
                                                    case 101:
                                                        tTVideoEngineImpl._doSetIntOption(message.arg1, message.arg2);
                                                        break;
                                                    case 102:
                                                        if (obj == null) {
                                                            TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetLongOption invalid param for key:" + message.arg1);
                                                        } else {
                                                            tTVideoEngineImpl._doSetLongOption(message.arg1, ((Long) obj).longValue());
                                                        }
                                                        break;
                                                    case 103:
                                                        int i_doGetIntOption = tTVideoEngineImpl._doGetIntOption(message.arg1);
                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(i_doGetIntOption);
                                                        break;
                                                    case 104:
                                                        long j_doGetLongOption = tTVideoEngineImpl._doGetLongOption(message.arg1);
                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeLong(j_doGetLongOption);
                                                        break;
                                                    default:
                                                        switch (i7) {
                                                            case 106:
                                                                float f_doGetFloatOption = tTVideoEngineImpl._doGetFloatOption(message.arg1);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeFloat(f_doGetFloatOption);
                                                                break;
                                                            case 107:
                                                                String str_doGetStringOption = tTVideoEngineImpl._doGetStringOption(message.arg1);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeString(str_doGetStringOption);
                                                                break;
                                                            case 108:
                                                                if (obj == null) {
                                                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetStrungOption invalid param for key:" + message.arg1);
                                                                } else {
                                                                    tTVideoEngineImpl._doSetStringOption(message.arg1, (String) obj);
                                                                }
                                                                break;
                                                            case 109:
                                                                if (obj == null) {
                                                                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doSetObjectOption invalid param for key:" + message.arg1);
                                                                } else {
                                                                    tTVideoEngineImpl._doSetObjectOption(message.arg1, obj);
                                                                }
                                                                break;
                                                            default:
                                                                switch (i7) {
                                                                    case 150:
                                                                        boolean z_doIsSystemPlayer = tTVideoEngineImpl._doIsSystemPlayer();
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(z_doIsSystemPlayer ? 1 : 0);
                                                                        break;
                                                                    case 151:
                                                                        int i_doGetCurrentPlaybackTime = tTVideoEngineImpl._doGetCurrentPlaybackTime();
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(i_doGetCurrentPlaybackTime);
                                                                        break;
                                                                    case 152:
                                                                        int videoWidth = tTVideoEngineImpl.getVideoWidth();
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(videoWidth);
                                                                        break;
                                                                    case 153:
                                                                        int videoHeight = tTVideoEngineImpl.getVideoHeight();
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(videoHeight);
                                                                        break;
                                                                    case 154:
                                                                        JSONObject jSONObject_doGetPlayErrorInfo = tTVideoEngineImpl._doGetPlayErrorInfo();
                                                                        String string = jSONObject_doGetPlayErrorInfo != null ? jSONObject_doGetPlayErrorInfo.toString() : null;
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeValue(string);
                                                                        break;
                                                                    case 155:
                                                                        boolean z_doIsMute = tTVideoEngineImpl._doIsMute();
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.setDataPosition(0);
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(z_doIsMute ? 1 : 0);
                                                                        break;
                                                                    case 156:
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(tTVideoEngineImpl._doSupporth265Playback() ? 1 : 0);
                                                                        break;
                                                                    case 157:
                                                                        TTVideoEngineLooperThread2.this.mEngineMsgRetValue.writeInt(tTVideoEngineImpl._doSupporth266Playback() ? 1 : 0);
                                                                        break;
                                                                    default:
                                                                        TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "unknown message: " + message.what);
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
                    } else if (obj != null) {
                        tTVideoEngineImpl._doParseIPAddress((IVideoModel) obj, map.get(TTVideoEngineLooperThread2.PARAM_OBJ1) != null ? (Error) map.get(TTVideoEngineLooperThread2.PARAM_OBJ1) : null);
                    } else {
                        TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doParseDNSComplete no model");
                    }
                } else if (obj != null) {
                    tTVideoEngineImpl._doParseDNSComplete((String) obj);
                } else {
                    TTVideoEngineLog.w(TTVideoEngineImpl.this.logcatTag(), "_doParseDNSComplete invalid param");
                }
                TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = TTVideoEngineLooperThread2.this;
                tTVideoEngineLooperThread2.notifyMsgComplete(tTVideoEngineLooperThread2.mEngineMsgLock, condition);
            }

            public MessageHandler(TTVideoEngineImpl tTVideoEngineImpl, Looper looper) {
                super(looper);
                this.mEngineRef = null;
                this.mEngineRef = new WeakReference<>(tTVideoEngineImpl);
            }
        }

        public void postEngineMessage(int i7, int i9, int i10) {
            postEngineMessage(i7, i9, i10, null);
        }

        public boolean sendEngineMessage(int i7, long j, int i9, int i10) {
            return sendEngineMessage(i7, j, i9, i10, null);
        }

        public void postEngineMessage(int i7, int i9, int i10, Object obj) {
            postEngineMessage(i7, i9, i10, obj, null);
        }

        public boolean sendEngineMessage(int i7, long j, int i9, int i10, Object obj) {
            return sendEngineMessage(i7, j, i9, i10, obj, null);
        }

        public void postEngineMessage(int i7, int i9, int i10, Object obj, Object obj2) {
            postEngineMessage(i7, i9, i10, obj, obj2, null);
        }

        public boolean sendEngineMessage(int i7, long j, int i9, int i10, Object obj, Object obj2) {
            return sendEngineMessage(i7, j, i9, i10, obj, obj2, false);
        }

        public void postEngineMessage(int i7, int i9, int i10, Object obj, Object obj2, Object obj3) {
            Handler handler;
            if (this.mEngine.mState == 5 || (handler = this.mEngineMsgHandler) == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put(PARAM_OBJ, obj);
            if (obj2 != null) {
                map.put(PARAM_OBJ1, obj2);
            }
            if (obj3 != null) {
                map.put(PARAM_OBJ2, obj3);
            }
            Message messageObtainMessage = handler.obtainMessage(i7, i9, i10);
            messageObtainMessage.obj = map;
            messageObtainMessage.sendToTarget();
        }

        public boolean sendEngineMessage(int i7, long j, int i9, int i10, Object obj, Object obj2, boolean z3) {
            boolean z7 = false;
            if (this.mEngine.mState == 5) {
                return false;
            }
            Handler handler = this.mEngineMsgHandler;
            if (handler != null && this.mEngineMsgLock != null) {
                HashMap map = new HashMap();
                Condition conditionNewCondition = this.mEngineMsgLock.newCondition();
                Message messageObtainMessage = handler.obtainMessage(i7, i9, i10);
                map.put(PARAM_OBJ, obj);
                map.put(PARAM_COND, conditionNewCondition);
                if (obj2 != null) {
                    map.put(PARAM_OBJ1, obj2);
                }
                boolean z10 = true;
                try {
                    try {
                        this.mEngineMsgLock.lock();
                    } catch (InterruptedException e2) {
                        e = e2;
                    }
                    if (this.mEngine.mState == 5) {
                        this.mCondList.remove(conditionNewCondition);
                        this.mEngineMsgLock.unlock();
                        return false;
                    }
                    this.mCondList.add(conditionNewCondition);
                    messageObtainMessage.obj = map;
                    if (z3) {
                        handler.sendMessageAtFrontOfQueue(messageObtainMessage);
                    } else {
                        messageObtainMessage.sendToTarget();
                    }
                    if (j > 0) {
                        boolean zAwait = conditionNewCondition.await(j, TimeUnit.MILLISECONDS);
                        if (!zAwait) {
                            try {
                                if (handler.hasMessages(i7)) {
                                    TTVideoEngineLog.i(TTVideoEngineImpl.this.logcatTag(), "handle message " + i7 + " timeout " + j);
                                    handler.removeMessages(i7);
                                    z10 = false;
                                }
                            } catch (InterruptedException e10) {
                                e = e10;
                                z10 = zAwait;
                                e.printStackTrace();
                                if (this.mEngine.mState != 5) {
                                }
                                this.mCondList.remove(conditionNewCondition);
                                this.mEngineMsgLock.unlock();
                                return z7;
                            }
                        }
                    } else {
                        conditionNewCondition.await();
                    }
                    if (this.mEngine.mState != 5) {
                        z7 = z10;
                    }
                    this.mCondList.remove(conditionNewCondition);
                    this.mEngineMsgLock.unlock();
                } catch (Throwable th) {
                    int i11 = this.mEngine.mState;
                    this.mCondList.remove(conditionNewCondition);
                    this.mEngineMsgLock.unlock();
                    throw th;
                }
            }
            return z7;
        }
    }

    public class URLInfo {
        public String hostURL;
        public String ipURL;
        public boolean isIp;

        private URLInfo() {
            this.isIp = false;
        }

        public String getCurrentURL() {
            return this.isIp ? this.ipURL : this.hostURL;
        }

        public void reset() {
            this.hostURL = null;
            this.ipURL = null;
            this.isIp = false;
        }

        public void setHostURL(String str) {
            this.hostURL = str;
            this.isIp = false;
        }

        public void setIpURL(String str) {
            this.ipURL = str;
            this.isIp = true;
        }
    }

    public TTVideoEngineImpl(Context context, int i7, TTVideoEngine tTVideoEngine) {
        Resolution resolution = Resolution.Undefine;
        this.mABR4GMaxResolutionIndex = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.mWifiDefaultResolutionIndex = resolution2.getIndex();
        this.mStartupMaxBitRateIndex = resolution2.getIndex();
        this.mABRWithSR = 1;
        this.mABR4GMaxResolutionQuality = null;
        this.mWifiDefaultResolutionQuality = null;
        this.mStartupMaxBitRateQuality = null;
        this.mClassLoaderState = null;
        this.mDowngradeResolutionIndex = resolution.getIndex();
        this.mDowngradeResolutionQuality = null;
        this.mNativeCallAbr = 0;
        this.mABR4GMaxResolutionMode = 0;
        this.mABRSpeedPredictOutType = 0;
        this.mABRStartupBandwidthParameter = 0.9f;
        this.mABRStallPenaltyParameter = 9.0f;
        this.mABRSwitchPenaltyParameter = 2.0f;
        this.mABRBandwidthParameter = 1.0f;
        this.mABRProbeMode = 0;
        this.mABREnableAggressivePortraitLowBit = 0;
        this.mScreenWidth = -1;
        this.mScreenHeight = -1;
        this.mPlayerViewWidth = -1;
        this.mPlayerViewHeight = -1;
        this.mDisablePlayerStayAwake = 0;
        this.mEnableSpeedReport = false;
        this.mNetworkSpeedReportSamplingRate = 0.0f;
        this.mEnableNativeYV12Render = 0;
        this.mForceCloseCodec = 0;
        this.mFilePlayNoBuffering = 0;
        this.mNoBufferUpdate = 0;
        this.mClipHEAACV2FirstPtsPacket = 0;
        this.mEnableVideoTimestampMonotonic = 0;
        this.mFeedPacketUntilEmpty = 0;
        this.mEnableDemuxNonBlockRead = 0;
        this.mEnableThreadPriority = 0;
        this.mThreadPriorityValue = 0;
        this.mEnableVodVideoRenderStall = 0;
        this.mRenderStallThreshold = 0;
        this.mEnableOptInaccurateStart = 0;
        this.mEnableOptSeekClk = 0;
        this.mEnableAudioTrackSmoothClock = 0;
        this.mDisableSpiltVoiceWrite = 0;
        this.mIgnoreDirectlyBuffering = 0;
        this.mDynamicThreadPriorityValue = 0;
        this.mEnableMediaCodecRealtime = 1;
        this.mEnablePreRenderBufferingUpdate = 0;
        this.mPreRenderBufferingUpdatePercentage = 0;
        this.mEnableHEAACV2PtsMSCorrection = 0;
        this.mEnableVC1BlockList = 1;
        this.mEnableHChipAdaptiveWorkAround = 0;
        this.mEnableMChipSkipAdaptiveWorkAround = 0;
        this.mEnableCPPh265CodecOpt = 0;
        this.mQuickGetFileCache = false;
        this.mReportFirstFrameFrameBufferOnly = 0;
        this.mEnbalePreDemux = 0;
        this.mEnableCPPh266CodecOpt = 0;
        this.mEnableAudioMemIntergration = 0;
        this.mEnableBufferingLowerCapacity = 0;
        this.mEnableDowngradeAsyncCodec = 0;
        this.mEnableMediaCodecSyncClose = 0;
        this.mEnableSeekBuffering = 0;
        this.mh266NalsizeCheck = 0;
        this.mHardwareCodecerFlushClose = 0;
        this.mOptAudioRenderTimeReport = 0;
        this.mBT601CloseCodecAsync = 0;
        this.mForbidFallbackNativeRender = 0;
        this.mDecoderRenderContinueRetry = 0;
        this.mDecoderRenderClearSurface = 0;
        this.mDecoderRenderClearTextureRenderRef = 0;
        this.mEnableDecoderRenderVC2RenderLatency = 0;
        this.mDecoderRenderVC2RenderLatencyGeneral = 0;
        this.mDecoderRenderVC2RenderLatencySR = 0;
        this.mTraceId = "";
        this.mEnableLooperThread = false;
        this.mBashDashDefaultMDLKeys = new HashMap<>();
        this.mSubPathInfo = null;
        this.mFileHashs = new ArrayList();
        this.mReadCacheMode = 0;
        this.mEnableBarrageMask = 0;
        this.mEnableMaskThread = 0;
        this.mEnableAIBarrageThread = 0;
        this.mEnableAIBarrage = 0;
        this.mLiveStartIndex = -3;
        this.mEnableRefreshByTime = 0;
        this.mEnableSub = 0;
        this.mEnableSubThread = 0;
        this.mOpenSubRetryTimes = -1;
        this.mEnableOptSubSearch = 0;
        this.mEnableRecreateSubIfDetached = 0;
        this.mCurPosition = -1;
        this.mPosUpdateInterval = 0;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mThreadSafeRefSwitcher = 0;
        this.mEnableNetLevel = 0;
        this.mNetSpeedInterval = 0;
        this.mCloseRenderStartMsgOnSwitchResolutionDone = false;
        this.mEnableFastStop = 0;
        this.mEnableCodecRecycle = 0;
        this.mTlsLog = 0;
        this.mIntertrustDrmHelper = null;
        this.mFrameCount = 0;
        this.mHeartBeatStarted = false;
        this.mEnableHeartBeat = false;
        this.mGetPositionSkipLooper = false;
        this.mPlayDurationExcludePlayerMethod = false;
        this.mHeartBeatInterval = 300;
        this.mSRNotUseReason = 0;
        this.mSendEngineMsgTimeout = 0L;
        this.mMediacodecStopTimeout = 0;
        this.mQueryWinEnable = -1;
        this.mPreferNearestMaxPosOffset = -1;
        this.mMediaCodecAsyncModeEnable = -1;
        this.mSettingCodecName = -1;
        this.mPrivCodecName = new ArrayList<>();
        this.mAVsyncRefined = -1;
        this.mOnlyPlayAudioForBothStream = -1;
        this.mIgnoreSurfaceCreated = -1;
        this.mNativeRenderRotationAdapt = 0;
        this.mEnableOutletDropLimit = false;
        this.mPreciseCache = 0;
        this.mMediaInfoMap = new ConcurrentHashMap();
        this.mEnableClockResumeResetEof = 0;
        this.mMdlEnableSeekReopen = 0;
        this.mIgnoreAudioRenderEOSDelayMs = 0;
        this.mAutoAddMedia = 1;
        this.mEnableOptimizeMp4Abr = 0;
        this.mEnableMediaCodecFairMutex = 0;
        this.mEnableRangeOptimize = 0;
        this.mThreadName2CharSuffix = 0;
        this.mEnableOptimizePrerender = 0;
        this.mEnableAsyncDownload = 0;
        this.mEnablePreloadGear = 0;
        this.mEnableAsyncProbe = 0;
        this.mEnableOptimizeAsyncDownload = 0;
        this.mMetrcisAbility = 0;
        this.mMetrcisInterVal = 60;
        this.mEnableCacheInfo = 0;
        this.mEnableOptimizeRadioMode = 0;
        this.mEnableOptimizeIO = 0;
        this.mEnableOptimizeDashSeek = 0;
        this.mAnRenderRefreshSurface = 0;
        this.mSurfaceRecord = null;
        this.mFFmpegProtocol = null;
        this.mForceCodec = null;
        this.mSkipStartWhenPrepared = false;
        this.mEnableMp4Check = 0;
        this.mPrecisePausePts = 0L;
        this.mHlsSubDemuxerProbeType = -1;
        this.mEnableTmpLog = 0;
        this.mCodecAndSurfaceReuse = -1;
        this.mMCMaxWidth = -1;
        this.mMCMaxHeight = -1;
        this.mAsyncManageResource = -1;
        this.mAudioUseDirectBuffer = -1;
        this.mCloseCodecPool = -1;
        this.mMaxCodecNumsInPool = -1;
        this.mDummySurfaceForbid = -1;
        this.mCalibrationAudioPts = -1;
        this.mAudioPtsCalibrationType = -1;
        this.mSetSurfaceRetryCount = -1;
        this.mSetSurfaceRetryInterval = -1;
        this.mChangeRecBufferSpeed = -1;
        this.mEnableVideoSecondFrame = -1;
        this.mGiveBackCodecEarly = -1;
        this.mWaitingCodecMs = -1;
        this.mAsyncSetWindow = -1;
        this.mAutoDisconnectedCpu = -1;
        this.mRetryErrCnt = -1;
        this.mForbidBufferingNotFinished = -1;
        this.mUseVdpDisk = -1;
        this.mEnableReportFirstAVSyncFrame = 1;
        this.mQueryAdaptivePlayback = -1;
        this.mFlushWhenSetSurface = -1;
        this.mEnableMediaCodecDeathCheck = -1;
        this.mMediaCodecDeathCheckInterval = -1;
        this.mMediaCodecDeathTimeout = -1;
        this.mCodecPoolSupportDynamicExtend = -1;
        this.mDynamicExtendCodecNums = -1;
        this.mEnableOptimizeHWDec2SWDec = -1;
        this.mCreateAudioTrackEarly = -1;
        this.mEnableMediaCodecPipeline = -1;
        this.mFrameNumsInMediaCodec = -1;
        this.mEnableMCRenderHandleSAR = -1;
        this.mRecBufferThresh = -1;
        this.mRecBufferType = -1;
        this.mUserExitTimeMs = -1;
        this.mAudioGraphRefactor = -1;
        this.mAudioDecoderGraphMerged = -1;
        this.mCodecPoolVersion = -1;
        this.mDiscardCodecStrategy1 = -1;
        this.mDiscardCodecStrategy2 = -1;
        this.mCodecHistoryLength = -1;
        this.mCodecMaxUsedCount = -1;
        this.mEnableFallbackInMaxInstanceErr = -1;
        this.mSetSurfaceDirectly = -1;
        this.mEnableStartPlaySync = -1;
        this.mEnableClearTextureRefAsync = 0;
        this.mEnableSetupMediaCodec = false;
        this.mEnableSCABRStrategy = false;
        this.mRefreshSurfaceFlag = false;
        this.mRefreshSurfaceDone = false;
        this.mRefreshTextureSurface = false;
        this.effectTypeSet = new CopyOnWriteArraySet();
        this.mEnableReportPreloadTraceId = false;
        this.mErrorThrowOptEnable = false;
        this.mErrorRetryOpt = false;
        this.mMDLGroupId = null;
        this.mInitialUrlBeforeMdlProxy = null;
        this.mBashRetryRestartPlayer = false;
        this.mEngineWrapper = tTVideoEngine;
        if (EngineGlobalConfig.getInstance().getLazyLoadVideodec() != 1) {
            TTVideoEngineLog.d(logcatTag(), "JniUtils.loadLibrary in TTVideoEngineImpl new");
            JniUtils.loadLibrary();
        }
        TTVideoEngineLog.i(logcatTag(), "init, type:" + i7 + ", this:" + this + ", version:1.10.172.31-standard");
        initEngine(context, i7, null);
    }

    private void _ShutdownOldSource() {
        this.mIsLocal = false;
        this.mIsDirectURL = false;
        this.mIsPreloaderItem = false;
        this.mIsPlayItem = false;
        this.mIsFeedInfo = false;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0) {
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
        }
        _reset();
        _resetUrlIndexMap();
        this.mTraitObjManager.removeAll();
        this.mMediaDataSource = null;
        mdlFetcherRemove();
        this.mState = 0;
        this.currentVideoInfo = null;
        this.mDynamicAudioInfo = null;
        this.mDynamicVideoInfo = null;
        this.mVideoModel = null;
        this.mLocalURL = null;
        this.mVideoID = null;
        this.mPlayFd = null;
        this.mDirectURL = null;
        this.mTextureFirstFrame = false;
        this.mTexNotifyFirstFrame = false;
        this.mHasFirstFrameShown = false;
        this.mHasFetchedSubtitle = false;
        this.mHasAudioFirstFrameShown = false;
        this.mPlayDuration.reset();
        this.mIsPlayComplete = false;
        this.mDecodedVideoFirstFrame = false;
        this.mPlayStartTimestamp = 0L;
        this.mHasComplete = false;
        this.mPlayTime = 0L;
        this.mRetryingNotHandleError = false;
        this.dashAudioUrlMap.clear();
        this.mCurPosition = -1;
        this.mVideoCodecType = -1;
        this.mAudioCodecType = -1;
        this.mVideoCodecID = -1;
        this.mAudioCodecID = -1;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mAudioProcessor = null;
        this.mHasSetAESrcPeak = false;
        this.mHasSetAESrcLoudness = false;
        this.mHasSetAEVolumeInfo = false;
        this.mSubDesInfoModel = null;
        this.mSeeking = false;
        this.mPrecisePausePts = 0L;
        this.mEngineConfig.remove(TTVideoEngineInterface.PLAYER_OPTION_SET_PRECISE_PAUSE_PTS);
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setLoggerTimes(63);
        }
        this.mFileHashs.clear();
        this.urlIPMap.clear();
        this.mMDLGroupId = null;
    }

    private void _abnormalOccured(int i7) {
        int configInt;
        if (this.mLogger != null) {
            OptionHolder optionHolder = this.mOptionHolder;
            int configInt2 = -1;
            if (optionHolder != null) {
                configInt2 = getConfigInt(42303, optionHolder.getIntOption(42303, 0));
                configInt = getConfigInt(42302, this.mOptionHolder.getIntOption(42302, -1));
            } else {
                configInt = -1;
            }
            this.mLogger.setIntOption(178, i7);
            this.mLogger.setIntOption(180, configInt2);
            this.mLogger.setIntOption(179, configInt);
            TTVideoEngineLog.i(TAG, "abnormalOccured: " + i7 + " strategy: " + configInt2 + " interval: " + configInt);
        }
    }

    private String _addThirdPartyProtocolHead(String str) {
        TTVideoEngineFFmpegProtocol tTVideoEngineFFmpegProtocol;
        return (str == null || (tTVideoEngineFFmpegProtocol = this.mFFmpegProtocol) == null) ? str : AbstractC3879d.n(tTVideoEngineFFmpegProtocol.getProtocolName(), ":", str);
    }

    private void _audioRenderStart() {
        PlayerEventSimpleListener playerEventSimpleListener;
        TTVideoEngineLog.i(logcatTag(), "_audioRenderStart,this:" + this);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        if (getConfigInt(664, this.mEnableDebugUINotify) != 0 && (playerEventSimpleListener = this.mPlayerEventListener) != null) {
            playerEventSimpleListener.onAudioRenderOpened(mediaPlayer.getIntOption(48, -1), mediaPlayer.getLongOption(156, -1L), mediaPlayer.getLongOption(163, -1L));
        }
        if (!this.mHasAudioFirstFrameShown) {
            this.mHasAudioFirstFrameShown = true;
            this.mLogger.setLongOption(77, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, -1L));
            if (this.mSurface == null && this.mSurfaceHolder == null && this.mRadioModeEnable == 0 && mediaPlayer.getIntOption(62, -100) != 0) {
                this.mLogger.setIntOption(111, 1);
            }
        }
        if (!this.mHasFirstFrameShown || this.mSeamSwitchingResolution) {
            if (mediaPlayer.getIntOption(62, -100) == 0 || this.mRadioModeEnable != 0 || this.mShouldUseAudioRenderStart || (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_SUPPORTPLAY_NOSURFACE, this.mSupportPlayWhenNoSurface) == 1 && this.mSurface == null && this.mSurfaceHolder == null)) {
                _renderStart();
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    private void _bufferEnd(int i7) {
        IVideoEventLogger iVideoEventLogger;
        TTVideoEngineLog.i(logcatTag(), "buffering end,this:" + this + ", code:" + i7);
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null && this.mPlaybackState == 1) {
            iPlayDurationManager.start();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.mBufferingStartT;
        if (j > 0 && jElapsedRealtime >= j) {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.movieStallEnd(i7);
            }
            if (i7 == 0) {
                setPlayInfo(4, 1L);
            }
            int configInt = getConfigInt(668, this.mResumeFileIOBlockThresMs);
            if (configInt > 0 && jElapsedRealtime - this.mBufferingStartT > configInt) {
                String strLogcatTag = logcatTag();
                StringBuilder sbQ = AbstractC3879d.q(configInt, "resume io thres:", " cur block:");
                sbQ.append(jElapsedRealtime - this.mBufferingStartT);
                TTVideoEngineLog.d(strLogcatTag, sbQ.toString());
            }
            this.mBufferingStartT = 0L;
        } else if (this.mNotifyBufferingDirectly == 1 && (iVideoEventLogger = this.mLogger) != null) {
            iVideoEventLogger.playbackBufferEnd();
        }
        this.mBufferingType = -1;
        notifyBufferEnd(i7);
        updateLoadState(1, i7);
        _updateTextureState(1);
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
    }

    private void _bufferStart(int i7) {
        TTVideoEngineLog.i(logcatTag(), "buffering start,this:" + this + ", code:" + i7);
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.stop();
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        boolean z3 = this.mTexNotifyFirstFrame;
        int bufferStartAction = getBufferStartAction();
        if (this.mNotifyBufferingDirectly == 1 && !this.mHasFirstFrameShown) {
            this.mLogger.playbackBufferStart();
        }
        if (this.mHasFirstFrameShown && !this.mSeeking && this.mLoadState != 3 && i7 == 0) {
            this.mLogger.reportBufferingMetrics();
        }
        notifyBufferStart(i7, z3 ? 1 : 0, bufferStartAction);
        StrategyManager.instance().bufferStart(this.mEngineWrapper);
        updateLoadState(2, i7);
        _updateTextureState(4);
    }

    private boolean _checkRefreshSurface() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return mediaPlayer != null && mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCONNECTED_CPU_TRACK, 0) == 1;
    }

    private void _clearSurface() {
        if (getConfigInt(520, this.mClearShutDown ? 1 : 0) == 0) {
            return;
        }
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        clearSurface(surfaceHolder != null ? surfaceHolder.getSurface() : this.mSurface, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _configHardwareDecode() {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._configHardwareDecode():void");
    }

    private void _configNativeRenderRotationAdapt() {
        int vodInt = SettingsHelper.helper().getVodInt(Module.VodKey.NativeRenderRotationAdapt_Int, getConfigInt(566, this.mNativeRenderRotationAdapt));
        if (this.mConfigCenterVersion > 0) {
            this.mEngineConfig.setIntOption(566, vodInt);
        } else {
            this.mNativeRenderRotationAdapt = vodInt;
        }
        com.mbridge.msdk.video.bt.component.e.z(vodInt, "native render rotation adapt: ", logcatTag());
    }

    private void _configNativeYV12Render() {
        int vodInt = SettingsHelper.helper().getVodInt(Module.VodKey.NativeYV12_Int, getConfigInt(543, this.mEnableNativeYV12Render));
        if (this.mConfigCenterVersion > 0) {
            this.mEngineConfig.setIntOption(543, vodInt);
        } else {
            this.mEnableNativeYV12Render = vodInt;
        }
        com.mbridge.msdk.video.bt.component.e.z(vodInt, "enabled native YV12: ", logcatTag());
    }

    private void _configWithAppSettings() {
        if (!this.mSettedKeys.contains(11) && !this.mEngineConfig.isKeySet(11)) {
            this.mBufferTimeout = InfoWrapper.getBufferTimeOut();
            this.mEngineConfig.setIntOption(11, InfoWrapper.getBufferTimeOut());
            TTVideoEngineLog.d(logcatTag(), "==========mBufferTimeout:" + getConfigInt(11, this.mBufferTimeout));
        }
        int i7 = InfoWrapper.geth265SoftwareCapabilityEnable();
        if (!this.mSettedKeys.contains(7)) {
            this.mHardwareDecodeEnablePlayer2 = InfoWrapper.getHardwareEnable();
            if (i7 == 0 && !this.mCodecStrategyAdapter.isCodecStrategyValid() && this.mErrorCount <= 0) {
                this.mHardwareDecodeEnablePlayer2 = 1;
            }
            com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("==========mHardwareDecodeEnablePlayer2:"), this.mHardwareDecodeEnablePlayer2, logcatTag());
        }
        this.mForbidh265SoftwareDecode = i7 != 0 ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _createPlayerAsync() {
        TTVideoEngineLog.i(TAG, "create player async");
        if (this.mAsyncPlayer == null) {
            this.mAsyncPlayer = createMediaPlayer();
        }
    }

    private void _dataLoaderAddEngineRef() {
        DataLoaderHelper.getDataLoader()._addEngine(this.mEngineWrapper, this.mUsingDataLoaderPlayRawKey);
    }

    private void _dataLoaderRemoveEngineRef() {
        DataLoaderHelper.getDataLoader()._removeEngine(this.mEngineWrapper, this.mUsingDataLoaderPlayRawKey);
        if (this.mUsingDataLoaderPlayTaskKeys != null) {
            for (int i7 = 0; i7 < this.mUsingDataLoaderPlayTaskKeys.size(); i7++) {
                DataLoaderHelper.getDataLoader()._removePlayTask(this.mUsingDataLoaderPlayTaskKeys.get(i7));
            }
            for (int i9 = 0; i9 < this.mUsingDataLoaderPlayTaskKeys.size(); i9++) {
                String str = this.mUsingDataLoaderPlayTaskKeys.get(i9);
                TTVideoEngineAdapter.removePlayTask(str);
                TTVideoEngineAdapter.removePreConnectTask(str);
            }
        }
        _resetUsingDataLoaderField();
        this.mBashDashDefaultMDLKeys.clear();
    }

    private void _decoderStart(int i7) {
        PlayerEventSimpleListener playerEventSimpleListener;
        PlayerEventSimpleListener playerEventSimpleListener2;
        if (this.mMediaPlayer == null || getConfigInt(664, this.mEnableDebugUINotify) == 0) {
            return;
        }
        if (i7 == 0 && (playerEventSimpleListener2 = this.mPlayerEventListener) != null) {
            playerEventSimpleListener2.onVideoDecoderOpened(this.mMediaPlayer.getIntOption(157, -1), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, -1L), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, -1L));
            this.mPlayerEventListener.onVideoDecodedFirstFrame(this.mMediaPlayer.getLongOption(77, -1L));
        } else {
            if (i7 != 1 || (playerEventSimpleListener = this.mPlayerEventListener) == null) {
                return;
            }
            playerEventSimpleListener.onAudioDecoderOpened(this.mMediaPlayer.getIntOption(158, -1), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, -1L), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME, -1L));
        }
    }

    private void _doRecordSurface() {
        if (this.mSurfaceRecord != null) {
            Map<Surface, Boolean> map = mSurfaceHashMap;
            if (map.size() >= 15) {
                map.clear();
            }
            if (getIntOption(1071) == 1) {
                map.put(this.mSurfaceRecord, Boolean.TRUE);
            } else {
                map.put(this.mSurfaceRecord, Boolean.FALSE);
            }
        }
    }

    private void _fetchSubInfo() {
        String strBuildHttpsApi = TTVideoEngineUtils.BuildHttpsApi(_getSubApiString());
        com.mbridge.msdk.video.bt.component.e.A("start to fetch sub info:", strBuildHttpsApi, logcatTag());
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSubtitleRequestUrl(strBuildHttpsApi);
        }
        SubInfoFetcher subInfoFetcher = new SubInfoFetcher(this.mContext, getNetClientSetByUser());
        this.mSubFetcher = subInfoFetcher;
        subInfoFetcher.setListener(new MySubFetcherListener(this));
        this.mSubFetcher.fetchInfo(strBuildHttpsApi);
    }

    private void _fetchVideoInfo() {
        VideoModelCache.VideoModelCacheInfo videoModelCacheInfo;
        Handler handler;
        this.mState = 1;
        _resetUrlIndexMap();
        this.mAPIString = TTVideoEngineUtils.BuildHttpsApi(getAPIString());
        com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("start to fetch video info:"), this.mAPIString, logcatTag());
        boolean zOnFetchedVideoInfo = false;
        boolean z3 = getConfigInt(299, this.mUseVideoModelCacheForce ? 1 : 0) == 1;
        if (this.mVideoModelCache != null && !TextUtils.isEmpty(this.mVideoID) && this.mUseVideoModelCache) {
            boolean zIsNetAvailable = NetUtils.isNetAvailable(this.mContext);
            if ((this.mErrorCount <= 1 || !zIsNetAvailable) && (videoModelCacheInfo = this.mVideoModelCache.get(this.mVideoID, this.mAPIString)) != null && (!videoModelCacheInfo.isExpired || z3 || (!zIsNetAvailable && DataLoaderHelper.getDataLoader().isRunning() && getConfigInt(160, this.mDataLoaderEnable) > 0))) {
                TTVideoEngineLog.i(logcatTag(), "using videomodel cache");
                this.mLogger.setIsVideoModelCache(1);
                this.mVideoModel = videoModelCacheInfo.model;
                if (this.mCodecStrategyAdapter.isCodecStrategyValid()) {
                    this.mCodecStrategyAdapter.correctStrategy(this.mVideoModel);
                }
                _logFetchedVideoInfo(this.mVideoModel);
                fetchedVideoInfo(this.mVideoModel);
                if (this.mVideoInfoListener != null) {
                    if (!this.mLooperThread.checkSendMainLooper()) {
                        IVideoModel iVideoModel = this.mVideoModel;
                        if (iVideoModel instanceof VideoModel) {
                            zOnFetchedVideoInfo = this.mVideoInfoListener.onFetchedVideoInfo((VideoModel) iVideoModel);
                        }
                    } else if (getConfigInt(558, this.mWaitForFetchInfoResult ? 1 : 0) != 0) {
                        this.mLooperThread.sendMainLooperMessage(411, 0, 0, this.mVideoModel);
                        this.mLooperThread.mMainMsgRetValue.setDataPosition(0);
                        if (this.mLooperThread.mMainMsgRetValue.readInt() == 1) {
                            zOnFetchedVideoInfo = true;
                        }
                    } else {
                        this.mLooperThread.postMainLooperMessage(411, 0, 0, this.mVideoModel);
                    }
                    if (zOnFetchedVideoInfo) {
                        return;
                    }
                }
                if (getConfigInt(410, this.mAsyncPlayHitVMCache ? 1 : 0) != 1 || (handler = this.mHandler) == null) {
                    _parseIPAddress(this.mVideoModel);
                    return;
                }
                try {
                    handler.post(new d(this, 1));
                    return;
                } catch (Exception e2) {
                    TTVideoEngineLog.e(logcatTag(), e2.toString());
                    _parseIPAddress(this.mVideoModel);
                    return;
                }
            }
        }
        if (this.mUseVideoModelCache) {
            this.mLogger.setIsVideoModelCache(0);
        }
        this.mIsFetchingInfo = true;
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(this.mContext, getNetClientSetByUser(), this.mTag);
        this.mFetcher = videoInfoFetcher;
        videoInfoFetcher.setVideoID(this.mVideoID);
        this.mFetcher.setUseVideoModelCache(this.mUseVideoModelCache);
        this.mFetcher.setUseVideoModelCacheForce(z3);
        this.mFetcher.setPlayType(this.mPlayType);
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_USE_FALLBACK_API, this.mUseFallbackAPI ? 1 : 0) > 0 && this.mFallbackAPI != null) {
            this.mFetcher.setUseFallbakApi(Boolean.TRUE);
        }
        this.mFetcher.setListener(new MyFetcherListener(this));
        VideoInfoFetcher videoInfoFetcher2 = this.mFetcher;
        String str = this.mAPIString;
        int i7 = this.mPlayAPIVersion;
        videoInfoFetcher2.fetchInfo(str, (i7 == 2 || i7 == 4) ? null : this.mAuthorization, i7, this.mKeyseed);
        this.mFetcher.setResolutionMap(this.mResolutionMap);
    }

    private void _firstAVSyncFrame() {
        TTVideoEngineLog.i(logcatTag(), "player callback first av sync frame");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(423, 0, 0, Long.valueOf(jCurrentTimeMillis));
        } else {
            this.mLogger.showedFirstAVSyncVideoFrame(jCurrentTimeMillis);
            this.mListenerCompact.onFirstAVSyncFrame(this.mEngineWrapper);
        }
    }

    private void _formaterStart() {
        PlayerEventSimpleListener playerEventSimpleListener;
        if (getConfigInt(664, this.mEnableDebugUINotify) == 0 || (playerEventSimpleListener = this.mPlayerEventListener) == null || this.mMediaPlayer == null) {
            return;
        }
        playerEventSimpleListener.onMediaOpened(getVideoFormatInfo(), this.mMediaPlayer.getLongOption(621, 0L), this.mMediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 0L));
    }

    private String _generatePlayUrl(String str, Map<String, String> map) {
        return _generatePlayUrl(str, map, null);
    }

    private Map _getCommentInfo() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return null;
        }
        String stringOption = mediaPlayer.getStringOption(47);
        HashMap map = new HashMap();
        if (stringOption != null) {
            for (String str : stringOption.replaceAll(" ", "").split(",")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    @Nullable
    private HashMap<String, Integer> _getMdlErrorInfo() {
        String playLog;
        JSONObject jSONObject = null;
        if (getConfigInt(160, this.mDataLoaderEnable) == 0) {
            return null;
        }
        HashMap<String, Integer> map = new HashMap<>();
        synchronized (this) {
            playLog = DataLoaderHelper.getDataLoader().getPlayLog(this.mTraceId);
        }
        com.mbridge.msdk.video.bt.component.e.s("get mdl info: ", playLog, logcatTag());
        if (playLog != null && !TextUtils.isEmpty(playLog)) {
            try {
                jSONObject = new JSONObject(playLog);
            } catch (JSONException e2) {
                TTVideoEngineLog.e(logcatTag(), e2.toString());
            }
        }
        if (jSONObject != null) {
            try {
                if (!jSONObject.isNull("err_code")) {
                    map.put("mdl_err_code", Integer.valueOf(((Number) jSONObject.get("err_code")).intValue()));
                }
                if (!jSONObject.isNull("sub_err_code")) {
                    map.put("mdl_sub_err_code", Integer.valueOf(((Number) jSONObject.get("sub_err_code")).intValue()));
                }
            } catch (Exception e10) {
                TTVideoEngineLog.d(e10);
            }
        }
        return map;
    }

    private int _getPlayerTime() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    private String _getSubApiString() {
        String strSelectNext = null;
        if (this.mVideoModel == null || this.currentVideoInfo == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        String valueStr = this.currentVideoInfo.getValueStr(28);
        if (valueStr == null) {
            valueStr = "";
        }
        getConfigString(531, this.mSubHostName);
        String configString = getConfigString(546, this.mSubIds);
        getConfigString(547, this.mSubFormat);
        if (TextUtils.isEmpty(BaseAppInfo.mOpenApiHostName)) {
            if (TextUtils.isEmpty(null)) {
                if (this.mPlayAPIVersion == 2) {
                    JSONArray topHostArray = InfoWrapper.getTopHostArray();
                    strSelectNext = !TTHelper.isEmpty(topHostArray) ? (String) topHostArray.opt(0) : AppInfo.getDefaultVodTopHost();
                } else {
                    strSelectNext = ChannelSelect.getInstance().selectNext(this.mPlayAPIVersion, null);
                    if (strSelectNext == null) {
                        strSelectNext = AppInfo.getDefaultVodTopHostV2();
                    }
                }
            }
            StringBuilder sbQ = Z1.a.q(DefaultWebClient.HTTP_SCHEME, strSelectNext, "?", this.mSubAuthToken, "&FileIds=");
            sbQ.append(valueStr);
            sb2.append(sbQ.toString());
        } else if (BaseAppInfo.mOpenApiHostName.startsWith(DefaultWebClient.HTTP_SCHEME) || BaseAppInfo.mOpenApiHostName.startsWith(DefaultWebClient.HTTPS_SCHEME)) {
            sb2.append(BaseAppInfo.mOpenApiHostName + "?" + this.mSubAuthToken + "&FileIds=" + valueStr);
        } else {
            StringBuilder sbQ2 = Z1.a.q(DefaultWebClient.HTTPS_SCHEME, BaseAppInfo.mOpenApiHostName, "?", this.mSubAuthToken, "&FileIds=");
            sbQ2.append(valueStr);
            sb2.append(sbQ2.toString());
        }
        if (!TextUtils.isEmpty(configString)) {
            sb2.append("&SubtitleIds=" + configString);
        }
        return sb2.toString();
    }

    private IABRModule _initABRModule(IVideoModel iVideoModel) {
        float averageDownloadSpeed;
        float averageDownloadSpeed2;
        float predictSpeed;
        float lastPredictConfidence;
        DefaultABRModule defaultABRModule = null;
        if (iVideoModel != null && (this.mEnableABR != 0 || this.mEnableHlsABR != 0 || this.mStandAlongAbrStartUp != 0)) {
            if (!isSupportSeamlessSwitch(iVideoModel) && this.mStandAlongAbrStartUp <= 0) {
                return null;
            }
            this.mABRUsed = this.mEnableABR == 1 || this.mABRUsed;
            com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("[ABR] init ABR, algorithm type:"), TTVideoEngine.sABRAlgorithmType, logcatTag());
            ABRConfig.setSwitchSensitivity(getConfigInt(501, this.mABRSwitchSensitivity));
            ABRConfig.setStallPenaltyParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, this.mABRStallPenaltyParameter));
            ABRConfig.setSwitchPenaltyParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER, this.mABRSwitchPenaltyParameter));
            ABRConfig.setBandwidthParameter(getConfigFloat(TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER, this.mABRBandwidthParameter));
            defaultABRModule = new DefaultABRModule();
            defaultABRModule.init(new MyPlayStateSupplier(this));
            defaultABRModule.setIntOptionForKey(34, getConfigInt(334, this.mScreenWidth));
            defaultABRModule.setIntOptionForKey(35, getConfigInt(335, this.mScreenHeight));
            defaultABRModule.setIntOptionForKey(6, this.mPlayerViewWidth);
            defaultABRModule.setIntOptionForKey(7, this.mPlayerViewHeight);
            defaultABRModule.setLongOptionForKey(26, this.mPlayStartTimestamp);
            ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
            float f5 = 0.0f;
            if (iSpeedPredictor != null) {
                Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO);
                if (downloadSpeed != null && downloadSpeed.get("download_speed") != null) {
                    f5 = Float.parseFloat(downloadSpeed.get("download_speed"));
                }
                predictSpeed = StrategyCenter.sNetAbrSpeedPredictor.getPredictSpeed(0);
                lastPredictConfidence = StrategyCenter.sNetAbrSpeedPredictor.getLastPredictConfidence();
                averageDownloadSpeed2 = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, 1, true);
                averageDownloadSpeed = StrategyCenter.sNetAbrSpeedPredictor.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, this.mABRStartupSpeedType, false);
            } else {
                averageDownloadSpeed = 0.0f;
                averageDownloadSpeed2 = 0.0f;
                predictSpeed = 0.0f;
                lastPredictConfidence = 0.0f;
            }
            defaultABRModule.setFloatOptionForKey(25, f5);
            defaultABRModule.setFloatOptionForKey(23, predictSpeed);
            defaultABRModule.setFloatOptionForKey(24, lastPredictConfidence);
            defaultABRModule.setFloatOptionForKey(27, averageDownloadSpeed2);
            defaultABRModule.setFloatOptionForKey(28, averageDownloadSpeed);
            defaultABRModule.setIntOptionForKey(21, TTNetWorkListener.getInstance().getCurrentAccessType());
            setMediaInfo2Abr(defaultABRModule, iVideoModel);
        }
        return defaultABRModule;
    }

    private boolean _initIntertrustDrm() {
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.stop();
        } else {
            this.mIntertrustDrmHelper = new IntertrustDrmHelper();
        }
        int iInit = this.mIntertrustDrmHelper.init(this.mContext, getConfigInt(38, this.mDrmCloseRootCheck));
        if (iInit == 0) {
            if (this.mIntertrustDrmHelper.start() == -1) {
                receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmInitializeFail));
                return false;
            }
            this.mIntertrustDrmHelper.setListener(new MyDrmTokenProcessedListener(this));
            if (TextUtils.isEmpty(this.mTokenUrlTemplate)) {
                return true;
            }
            this.mIntertrustDrmHelper.setTokenUrlTemplate(this.mTokenUrlTemplate);
            return true;
        }
        if (iInit == -1000) {
            receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmLibUnload));
            return false;
        }
        if (iInit == -1) {
            receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmInitializeFail));
            return false;
        }
        if (iInit == -1002) {
            receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmPluginUnload));
            return false;
        }
        receivedError(new Error(Error.IntertrustDRM, Error.IntertrustDrmInitializeFail, iInit));
        return false;
    }

    private void _initUsingHandle() {
        if (this.mHandler != null) {
            return;
        }
        this.mHandler = new Handler(TTHelper.getLooper()) { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.7
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i7 = message.what;
                if (i7 != 10) {
                    if (i7 == 33) {
                        TTVideoEngineImpl.this._doResetByPool();
                        return;
                    }
                    return;
                }
                String str = (String) message.obj;
                long j = message.arg1;
                int i9 = message.arg2;
                String str2 = (String) TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.get("video");
                String str3 = (String) TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.get("audio");
                if (TTVideoEngineImpl.this.mState == 5) {
                    return;
                }
                if (TextUtils.isEmpty(str3) || !str3.equals(str)) {
                    if (!TextUtils.isEmpty(str2) && str2.equals(str) && TTVideoEngineImpl.this.mLogger != null) {
                        TTVideoEngineImpl.this.mLogger.setDashVideoCacheSize(j);
                        TTVideoEngineImpl.this.mLogger.setIntOption(182, i9);
                    }
                } else if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.setDashAudioCacheSize(j);
                    TTVideoEngineImpl.this.mLogger.setIntOption(183, i9);
                }
                if (TTVideoEngineImpl.this.mUsingDataLoaderPlayFilePaths != null && TTVideoEngineImpl.this.mUsingDataLoaderPlayFilePaths.contains(str)) {
                    TTVideoEngineImpl.this.mVideoPreloadSize += j;
                    if (TTVideoEngineImpl.this.mLogger != null) {
                        TTVideoEngineImpl.this.mLogger.setVideoCacheSize(TTVideoEngineImpl.this.mVideoPreloadSize);
                        TTVideoEngineImpl.this.mLogger.setIntOption(181, i9);
                    }
                    String strLogcatTag = TTVideoEngineImpl.this.logcatTag();
                    StringBuilder sb2 = new StringBuilder("using mdl cache, key :");
                    sb2.append(str);
                    sb2.append(" size = ");
                    sb2.append(j);
                    sb2.append(" vid = ");
                    sb2.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mVideoID) ? "" : TTVideoEngineImpl.this.mVideoID);
                    sb2.append(" groupid = ");
                    sb2.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mMDLGroupId) ? "" : TTVideoEngineImpl.this.mMDLGroupId);
                    sb2.append(" miss reason = ");
                    sb2.append(i9);
                    TTVideoEngineLog.i(strLogcatTag, sb2.toString());
                    if ((TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.size() < 2 || TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.containsValue(str)) && TTVideoEngineImpl.this.mVideoEngineInfoListener != null) {
                        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                        videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_FILEPATH_HIT_CACHE_SIZE);
                        videoEngineInfos.mUsingMDLPlayFilePath = str;
                        videoEngineInfos.mHitCacheSize = j;
                        TTVideoEngineImpl.this.notifyEngineInfo(videoEngineInfos, true);
                        return;
                    }
                    return;
                }
                if (TTVideoEngineImpl.this.mUsingDataLoaderPlayTaskKeys == null || !TTVideoEngineImpl.this.mUsingDataLoaderPlayTaskKeys.contains(str)) {
                    return;
                }
                TTVideoEngineImpl.this.mVideoPreloadSize += j;
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.setVideoCacheSize(TTVideoEngineImpl.this.mVideoPreloadSize);
                }
                String strLogcatTag2 = TTVideoEngineImpl.this.logcatTag();
                StringBuilder sb3 = new StringBuilder("using mdl cache, key :");
                sb3.append(str);
                sb3.append(" size = ");
                sb3.append(j);
                sb3.append(" vid = ");
                sb3.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mVideoID) ? "" : TTVideoEngineImpl.this.mVideoID);
                sb3.append(" groupid = ");
                sb3.append(TextUtils.isEmpty(TTVideoEngineImpl.this.mMDLGroupId) ? "" : TTVideoEngineImpl.this.mMDLGroupId);
                sb3.append(" miss reason = ");
                sb3.append(i9);
                TTVideoEngineLog.i(strLogcatTag2, sb3.toString());
                if ((TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.size() < 2 || TTVideoEngineImpl.this.mBashDashDefaultMDLKeys.containsValue(str)) && TTVideoEngineImpl.this.mVideoEngineInfoListener != null) {
                    VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
                    videoEngineInfos2.setKey(VideoEngineInfos.USING_MDL_HIT_CACHE_SIZE);
                    videoEngineInfos2.mUsingMDLPlayTaskKey = str;
                    videoEngineInfos2.mHitCacheSize = j;
                    TTVideoEngineImpl.this.notifyEngineInfo(videoEngineInfos2, true);
                }
            }
        };
    }

    private boolean _isDashSource(VideoInfo videoInfo) {
        String valueStr = videoInfo.getValueStr(6);
        return !TextUtils.isEmpty(valueStr) && (valueStr.equals("dash") || valueStr.equals(TTVideoEngineInterface.FORMAT_TYPE_MPD));
    }

    private void _isEnableEffect(int i7, int i9) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            TTVideoEngineLog.d(logcatTag(), "_isEnableEffect:" + i9 + ",type:" + i7);
            Bundle bundle = new Bundle();
            bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 19);
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, i7);
            bundle.putInt(TextureRenderKeys.KEY_IS_INT_VALUE, i9);
            videoSurface.setEffect(bundle);
        }
    }

    private boolean _isNeedNotifyMdlErrorCode(Error error) {
        if (getConfigInt(160, this.mDataLoaderEnable) == 0 || DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_ENABLE_NOTIFY_ERROR) == 0) {
            return false;
        }
        return DataLoaderHelper.getDataLoader().getIntValue(DataLoaderHelper.DATALOADER_KEY_STR_NOTIFY_NOT_ONLY_NETWORK_ERROR_CODES) != 0 || DataLoaderHelper.getDataLoader().isNotifyNetworkErrorCodes(error.code);
    }

    private boolean _isUrlExpired(VideoInfo videoInfo, IVideoModel iVideoModel) {
        if (videoInfo == null || iVideoModel == null || getConfigInt(450, this.mAllowedExpiredModel ? 1 : 0) > 0) {
            return false;
        }
        if (iVideoModel.getVideoRefLong(220) <= 0 || !TimeService.isUpdated() || TimeService.currentTimeMillis() - (iVideoModel.getVideoRefLong(220) * 1000) <= -30000) {
            return videoInfo.getValueLong(30) > 0 && TimeService.isUpdated() && TimeService.currentTimeMillis() - (videoInfo.getValueLong(30) * 1000) > -30000;
        }
        return true;
    }

    private void _judgeSurfaceHashMap(Surface surface) {
        if (surface != null) {
            Map<Surface, Boolean> map = mSurfaceHashMap;
            if (map.get(surface) == null || !map.get(surface).booleanValue()) {
                return;
            }
            TTVideoEngineLog.i(TAG, "remain native render from surface hashmap");
            this.mRenderType = 5;
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setIntOption(56, 5);
            }
        }
    }

    private void _logBeginToPlay(String str) {
        if (this.mLogger != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mPlayTime = jCurrentTimeMillis;
            this.mLogger.setDnsMode(getConfigInt(110, this.mIsUsePlayerDNS));
            this.mLogger.beginToPlay(str, jCurrentTimeMillis, BaseAppInfo.mDeviceId);
            this.mTraceId = this.mLogger.getTraceID();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _logFetchedFailed(Error error) {
        this.mLogger.fetchInfoComplete((VideoModel) null, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _logFetchedVideoInfo(IVideoModel iVideoModel) {
        this.mLogger.fetchInfoComplete(iVideoModel, (Error) null);
    }

    private void _logFirstFrame() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (!this.mHasFirstFrameShown) {
            _updateLogTime();
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.showedFirstFrame();
            }
            this.mHasFirstFrameShown = true;
        } else if (mediaPlayer != null) {
            this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
            this.mAudioCodecProfile = mediaPlayer.getIntOption(402, -1);
            this.mVideoCodecProfile = mediaPlayer.getIntOption(403, -1);
        }
        if (mediaPlayer != null) {
            this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
            this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
            this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
            this.mBitrate = mediaPlayer.getLongOption(171, -1L);
            this.mContainerFPS = mediaPlayer.getFloatOption(151, 0.0f);
        }
    }

    private void _logFirstHost(String str) {
        if (this.mFirstHost) {
            this.mFirstHost = false;
            this.mLogger.setInitialHost(str);
        }
        this.mLogger.setCurHost(str);
    }

    private void _logFirstIP(String str) {
        if (this.mFirstIP) {
            this.mFirstIP = false;
            this.mLogger.setInitialIP(str);
        }
        this.mLogger.setCurIP(str);
    }

    private void _logFirstQuality(String str) {
        if (this.mFirstQuality) {
            this.mFirstQuality = false;
            this.mLogger.setInitialQuality(str);
        }
        this.mLogger.setCurQuality(str);
    }

    private void _logFirstQualityType(int i7) {
        if (this.mFirstQualityType) {
            this.mFirstQualityType = false;
            this.mLogger.setInitialQualityType(i7);
        }
    }

    private void _logFirstResolution(Resolution resolution) {
        String str_resolutionToString = _resolutionToString(resolution);
        if (this.mFirstResolution) {
            this.mFirstResolution = resolution == Resolution.Auto;
            this.mLogger.setInitialResolution(str_resolutionToString);
        }
        this.mLogger.setCurResolution(str_resolutionToString);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _logFirstURL(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._logFirstURL(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _logMessage(String str) {
        this.mLogger.logMessage(str);
    }

    private void _logRenderStartTime() {
        if (this.mHasFirstFrameShown || this.mLogger == null) {
            return;
        }
        this.mVVTime = System.currentTimeMillis();
        this.mRenderStartTime = SystemClock.elapsedRealtime();
        TTVideoEngineLog.i(logcatTag(), "mRenderStartTime:" + this.mRenderStartTime + ", curT:" + this.mVVTime);
        this.mLogger.showedOneFrame();
    }

    @Nullable
    private String _mdlUrl(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, long j9, String[] strArr2, int i7) {
        boolean z3;
        IVideoModel iVideoModel = this.mVideoModel;
        boolean z7 = iVideoModel != null && iVideoModel.hasFormat(IVideoModel.Format.HLS);
        if (this.mPlayerType == 0 || (getConfigInt(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ENABLE_NATIVE_MDL, this.mExoEnableNativeMdl ? 1 : 0) != 0 && this.mPlayerType == 5)) {
            z3 = false;
        } else {
            com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("force disable native mal because play type: "), this.mPlayerType, logcatTag());
            z3 = true;
        }
        com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("cdn type is: "), this.mP2PCDNType, logcatTag());
        String strAddPCDNFlag = MDLExtraInfoHelper.addPCDNFlag(this.mP2PCDNType, str5);
        boolean z_removeThirdPartyProtocolHead = _removeThirdPartyProtocolHead(strArr);
        String str_proxyUrl = DataLoaderHelper.getDataLoader()._proxyUrl(str, str2, j, strArr, resolution, str3, videoInfo, str4, strAddPCDNFlag, z3, z7, this.mTTHlsDrmToken, j9, strArr2, i7, this.mEngineHash, this.mEnableSourceRefreshStrategy && TTVideoEngineSourceRefreshStrategy.isEnableM3u8Opt());
        int mdlInvalidCode = DataLoaderHelper.getDataLoader().getMdlInvalidCode();
        if (mdlInvalidCode > 0) {
            this.mLogger.setIntOption(174, mdlInvalidCode);
            if (mdlInvalidCode == IVideoEventLogger.MdlInvalidCode.StateError.ordinal()) {
                loggerSetMdlInitializeState();
            }
        }
        if (z_removeThirdPartyProtocolHead) {
            str_proxyUrl = _addThirdPartyProtocolHead(str_proxyUrl);
        }
        if (!TextUtils.isEmpty(str_proxyUrl)) {
            String strLogcatTag = logcatTag();
            StringBuilder sb2 = new StringBuilder("_mdlUrl get proxyUrl: key = ");
            sb2.append(str);
            sb2.append(", videoId = ");
            String str6 = str2;
            sb2.append(str6);
            TTVideoEngineLog.i(strLogcatTag, sb2.toString());
            if (this.mEnableTmpLog == 1) {
                showLongLog(str_proxyUrl);
            }
            if (str_proxyUrl.startsWith(DataLoaderHelper.MDL_PREFIX)) {
                this.mLogger.setEnableMDL(2);
                if (this.mFirstURL) {
                    this.mLogger.setIntOption(173, 2);
                }
            } else {
                this.mLogger.setEnableMDL(1);
                if (this.mFirstURL) {
                    this.mLogger.setIntOption(173, 1);
                }
            }
            this.mLogger.setProxyUrl(str_proxyUrl);
            if (TextUtils.isEmpty(str2)) {
                str6 = str;
            }
            this.mUsingDataLoaderPlayRawKey = str6;
            if (!TextUtils.isEmpty(str4)) {
                this.mUsingDataLoaderPlayFilePaths.add(str4);
            }
            if (!TextUtils.isEmpty(str)) {
                this.mUsingDataLoaderPlayTaskKeys.add(str);
            }
            _dataLoaderAddEngineRef();
        }
        return str_proxyUrl;
    }

    private void _notifyError(Error error) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iVideoEventLogger.addWatchedDuration(iPlayDurationManager.getPlayedDuration());
            }
            this.mSourceRefreshStrategy.recordLog();
            this.mLogger.movieFinish(error, this.mPlayAPIVersion);
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        this.mStarted = false;
        this.mIsStartPlayAutomatically = true;
        if (_isNeedNotifyMdlErrorCode(error)) {
            error.parameters.putAll(_getMdlErrorInfo());
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(409, 0, 0, error);
        } else {
            this.mListenerCompact.onError(error);
        }
        this.mErrorCount = 0;
        this.mAccumulatedErrorCount = 0;
        this.mErrorEnd = true;
        releaseAsync();
    }

    private void _onABRGetPredictResult(int i7) {
        if (this.mABRModule == null || i7 < 0) {
            return;
        }
        TTVideoEngineLog.d(logcatTag(), "[ABR] predict next segment bitrate:" + i7 + "bps, this:" + this);
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(600, 0, i7, null);
        } else {
            this.mListenerCompact.onABRPredictBitrate(0, i7);
        }
        long j = this.currentBitrate;
        long j9 = i7;
        if (j != j9) {
            this.mLogger.abrEventStart(j, j9);
            this.currentBitrate = j9;
        }
    }

    private void _parseDNS(String str) {
        com.mbridge.msdk.video.bt.component.e.A("hostnameURL:", str, logcatTag());
        if (this.mShouldStop) {
            TTVideoEngineLog.w(logcatTag(), "_parseDNS should stop");
            return;
        }
        this.mState = 2;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setDNSStartTime(System.currentTimeMillis(), 0);
        }
        try {
            DNSParser dNSParser = new DNSParser(this.mContext, new URL(str).getHost(), getNetClientSetByUser());
            this.mDNSParser = dNSParser;
            dNSParser.setCompletionListener(new MyDNSCompletionListener(this));
            if (this.mErrorCount != 0) {
                this.mDNSParser.setForceReparse();
            }
            this.mDNSParser.setIsUseDNSCache(getConfigInt(18, this.mUseDNSCache ? 1 : 0) == 1);
            int configInt = getConfigInt(19, this.mDNSExpiredTime);
            if (configInt > 0) {
                this.mDNSParser.setDNSExpiredTimeInS(configInt);
            }
            boolean z3 = getConfigInt(403, this.mIsUseServerDns ? 1 : 0) == 1;
            if (z3 && this.mVideoModel != null) {
                this.mDNSParser.setIsUseServerDNS(z3);
                this.mDNSParser.setDnsInfo(this.mVideoModel.getDnsInfo(), Long.valueOf(this.mVideoModel.getVideoRefLong(216)));
            }
            this.mDNSParser.start();
        } catch (Exception e2) {
            TTVideoEngineLog.d(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _parseDNSComplete(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(300, 0, 0, str);
        } else {
            _doParseDNSComplete(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _parseIPAddress(IVideoModel iVideoModel) {
        _parseIPAddress(iVideoModel, null);
    }

    private void _pause() {
        TTVideoEngineLog.i(logcatTag(), "_pause");
        if (!this.mPrepared) {
            this.mPausedBeforePrepared = true;
            updatePlaybackState(2);
            return;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            TTVideoEngineLog.d(logcatTag(), "player will pause");
            mediaPlayer.pause();
            updatePlaybackState(2);
            _updateTextureState(2);
        }
        IABRModule iABRModule = this.mABRModule;
        if (iABRModule != null) {
            iABRModule.stop();
            this.mLogger.setIsEnableABR(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x08a3 A[Catch: all -> 0x08b6, TryCatch #2 {all -> 0x08b6, blocks: (B:463:0x0883, B:465:0x08a3, B:468:0x08b9, B:470:0x08bd, B:472:0x08c6, B:474:0x08ce, B:476:0x08d2, B:478:0x08d8, B:481:0x08e8, B:485:0x091a, B:487:0x091e, B:489:0x0926, B:490:0x092f, B:482:0x0904, B:484:0x0908), top: B:680:0x0883 }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x08b9 A[Catch: all -> 0x08b6, TryCatch #2 {all -> 0x08b6, blocks: (B:463:0x0883, B:465:0x08a3, B:468:0x08b9, B:470:0x08bd, B:472:0x08c6, B:474:0x08ce, B:476:0x08d2, B:478:0x08d8, B:481:0x08e8, B:485:0x091a, B:487:0x091e, B:489:0x0926, B:490:0x092f, B:482:0x0904, B:484:0x0908), top: B:680:0x0883 }] */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0add  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0b3a  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0b64  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0c2c  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0c33  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0c46  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0c50  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _playInternal(java.lang.String r42, java.util.Map<java.lang.String, java.lang.String> r43) {
        /*
            Method dump skipped, instruction units count: 3856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._playInternal(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x095c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _playInternal2(java.lang.String r43, java.util.Map<java.lang.String, java.lang.String> r44) {
        /*
            Method dump skipped, instruction units count: 3896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._playInternal2(java.lang.String, java.util.Map):void");
    }

    private void _playVideo(String str, String str2) {
        TTVideoEngineLog.i(logcatTag(), "start to play video, host:" + str + ", ip:" + str2);
        if (this.mShouldStop) {
            TTVideoEngineLog.w(logcatTag(), "_playVideo should stop");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            _playInternal(this.mURLInfo.hostURL, this.mHeaders);
            return;
        }
        this.mURLInfo.setIpURL(str2);
        if (!TextUtils.isEmpty(str)) {
            this.currentHost = str;
            this.mHeaders.put(HEADER_IS_HOST, Z1.a.l(" ", str));
        }
        _playInternal(this.mURLInfo.ipURL, this.mHeaders);
    }

    private void _preBuffering(int i7) {
        TTVideoEngineLog.i(logcatTag(), "preBuffering start,this:" + this + ", code:" + i7);
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.moviePreStalled(i7);
        }
    }

    private void _prepareToPlay() {
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.clear();
        }
        this.mLogger.setTag(this.mTag);
        this.mLogger.setSubTag(this.mSubTag);
        if (this.mPlayStartTimestamp == 0) {
            this.mPlayStartTimestamp = System.currentTimeMillis();
        }
        if (this.mCodecStrategyAdapter.isFetchSmartUrl()) {
            fetchSmartUrlInfo();
            return;
        }
        if (this.mIsLocal || this.mIsDirectURL || this.mPlayFd != null || this.mMediaDataSource != null) {
            _logBeginToPlay(this.mVideoID);
            _logFirstURL(this.mIsLocal ? this.mLocalURL : this.mDirectURL);
            _singleURLParseAndPlay(this.mIsLocal ? this.mLocalURL : this.mDirectURL, this.mHeaders);
        } else if (this.mIsPreloaderItem) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j = this.mPreloaderItem.mUrlTime;
            if (j > 0 && jCurrentTimeMillis - j > 2400) {
                _fetchVideoInfo();
            }
            _logFirstURL(this.mPreloaderItem.mUrl);
            _logBeginToPlay(this.mPreloaderItem.mVideoID);
            _singleURLParseAndPlay(this.mPreloaderItem.mUrl, this.mHeaders);
        } else if (this.mIsPlayItem) {
            _logBeginToPlay(this.mVideoID);
            _logFirstURL(this.mPlayItem.playURL);
            _singleURLParseAndPlay(this.mPlayItem.playURL, this.mHeaders);
        } else if (this.mIsFeedInfo) {
            _logBeginToPlay(this.mVideoID);
            _parseIPAddress(this.mVideoModel);
        } else {
            _logBeginToPlay(this.mVideoID);
            _fetchVideoInfo();
        }
        if (this.mMediaPlayer == null || !isPcdnNeedPlayInfo()) {
            return;
        }
        setPlayInfo(5, 0L);
    }

    private void _refreshSurface() {
        TTVideoEngineLog.i(logcatTag(), "refresh surface");
        if (this.mRefreshSurfaceDone) {
            return;
        }
        this.mRefreshSurfaceDone = true;
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            this.mRefreshTextureSurface = true;
            videoSurface.setIntOption(133, 1);
            return;
        }
        TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = this.mLooperThread;
        if (tTVideoEngineLooperThread2 != null && tTVideoEngineLooperThread2.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(424, 0, 0, null);
            return;
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            listenerCompact.onRefreshSurface(this.mEngineWrapper);
        }
    }

    private boolean _removeThirdPartyProtocolHead(String[] strArr) {
        TTVideoEngineFFmpegProtocol tTVideoEngineFFmpegProtocol;
        if (strArr == null || (tTVideoEngineFFmpegProtocol = this.mFFmpegProtocol) == null) {
            return false;
        }
        String protocolName = tTVideoEngineFFmpegProtocol.getProtocolName();
        boolean z3 = false;
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (strArr[i7].substring(0, protocolName.length()).equals(protocolName)) {
                strArr[i7] = strArr[i7].substring(protocolName.length() + 1);
                z3 = true;
            }
        }
        return z3;
    }

    private void _renderSeekComplete(int i7) {
        com.mbridge.msdk.video.bt.component.e.z(i7, "render seek complete:", logcatTag());
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.renderSeekCompleted(i7);
            this.mLogger.showedOneFrame();
        }
        if (this.mSeeking) {
            this.mSeeking = false;
            this.mSeekingStartTime = 0L;
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.seekCompleted();
                this.mLogger.showedOneFrame();
            }
        }
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
        if (this.mVideoEngineInfoListener != null) {
            TTVideoEngineLog.i(logcatTag(), "render seek complete call back " + i7);
            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
            videoEngineInfos.setKey(VideoEngineInfos.USING_RENDER_SEEK_COMPLETE);
            videoEngineInfos.setObject(Integer.valueOf(i7));
            notifyEngineInfo(videoEngineInfos, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _renderStart() {
        int i7;
        boolean z3;
        TTVideoEngineLog.i(logcatTag(), "start to render,this:" + this);
        _logRenderStartTime();
        if (this.mShouldPlay) {
            updatePlaybackState(1);
        }
        _logFirstFrame();
        _setupSubtitleInfo();
        this.mTexNotifyFirstFrame = true;
        boolean zIsPlaybackUseForEffect = this.mTRSrategy.isPlaybackUseForEffect(1);
        boolean z7 = this.mPlayBackUsedSR;
        if (z7 || zIsPlaybackUseForEffect) {
            if ((z7 && this.mAsyncInitSR) || (zIsPlaybackUseForEffect && this.mAsyncInitEffect && this.mTextureSurface == null)) {
                this.mSRNotUseReason = Error.AsyncIniting;
                EngineThreadPool.addExecuteTask(new k(2, this, zIsPlaybackUseForEffect));
            }
            if (this.mTextureSurface != null && this.mMediaPlayer != null) {
                float f5 = this.mContainerFPS;
                TTVideoEngineLog.d(logcatTag(), "[SRLog]open sr = " + this.mTextureSrOpen + ",open sr check fps: = " + f5);
                if (f5 <= 0.0f || f5 >= 31.0f) {
                    this.mTextureSrOpen = 0;
                    i7 = Error.FPSNotSupport;
                } else {
                    i7 = 0;
                }
                TTVideoEngineLog.d(logcatTag(), "[SRLog]open sr after first frame render open=" + this.mTextureSrOpen + " reason=" + i7);
                doOpenSR(this.mTextureSrOpen, i7);
                this.mTRSrategy.onRenderStart(f5, this.mTextureSurface, this.mHasFirstFrameShown);
                if (getConfigInt(4005, this.mEnableDecoderRenderVC2RenderLatency) > 0 && getConfigInt(588, this.mForceDisableOESRender ? 1 : 0) != 1) {
                    TTVideoEngineLog.i(logcatTag(), "general latency");
                    this.mMediaPlayer.setIntOption(4006, getConfigInt(4007, this.mDecoderRenderVC2RenderLatencyGeneral));
                }
            }
        }
        int i9 = this.mLoadState;
        updateLoadState(1, -1);
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.start();
        }
        int i10 = this.mTestNetSpeedDiff;
        if (this.mTestNetSpeed >= 0 && this.mMediaPlayer != null && i10 > 0) {
            Handler handler = new Handler();
            this.mTestNetSpeedHandler = handler;
            m mVar = new m(i10, 7, this);
            this.mTestNetSpeedRunable = mVar;
            handler.postDelayed(mVar, (i10 / 2) + i10);
        }
        if (this.mRetrying) {
            if (this.mLastPlaybackTime != 0 && !isInHousePlayer()) {
                _seekTo(this.mLastPlaybackTime, this.mRetrying);
            }
            this.mRetrying = false;
            this.mLogger.retryFinish();
        }
        if (this.mStartTime != 0 && !isInHousePlayer()) {
            _seekTo(this.mStartTime, this.mSeamSwitchingResolution);
        }
        this.mStartTime = 0;
        if (this.mSeamSwitchingResolution) {
            z3 = !this.mCloseRenderStartMsgOnSwitchResolutionDone;
            if (this.mLastPlaybackTime == 0 || isInHousePlayer()) {
                this.mSeamSwitchingResolution = false;
                changeResolutionSwitchingState(false);
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.switchResolutionEnd(true);
                }
            } else {
                _seekTo(this.mLastPlaybackTime, this.mSeamSwitchingResolution);
            }
        } else {
            z3 = true;
        }
        this.mErrorCount = 0;
        this.mBestResolutionType = 0;
        this.mEngineConfig.setIntOption(419, 0);
        if (shouldStartTextureRenderCheck() && i9 != 2) {
            this.mTextureSurface.setIntOption(33, 1);
        }
        if (z3) {
            notifyRenderStart();
        }
        if (this.mEnableSurfaceHashmapJudgement > 0) {
            _doRecordSurface();
        }
        setPlayInfo(0, this.mDuration);
        _doRefreshCpu();
    }

    private void _replayOrResume() {
        IpInfo ipInfo;
        if (shouldPrepare()) {
            if (this.mIsLocal || this.mIsDirectURL || this.mPlayFd != null || this.mMediaDataSource != null) {
                _logBeginToPlay(this.mVideoID);
                _singleURLParseAndPlay(this.mIsLocal ? this.mLocalURL : this.mDirectURL, this.mHeaders);
                return;
            }
            if (this.mIsPreloaderItem) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                long j = this.mPreloaderItem.mUrlTime;
                if (j > 0 && jCurrentTimeMillis - j > 2400) {
                    _fetchVideoInfo();
                }
                _logBeginToPlay(this.mPreloaderItem.mVideoID);
                _singleURLParseAndPlay(this.mPreloaderItem.mUrl, this.mHeaders);
                return;
            }
            if (this.mIsPlayItem) {
                _logBeginToPlay(this.mVideoID);
                _singleURLParseAndPlay(this.mPlayItem.playURL, this.mHeaders);
                return;
            }
            _logBeginToPlay(this.mVideoID);
            Map<String, IpInfo> map = this.urlIPMap;
            if (map != null && (ipInfo = map.get(this.mURLInfo.hostURL)) != null) {
                ipInfo.dns = "FromCache";
                this.urlIPMap.put(this.mURLInfo.hostURL, ipInfo);
                _updateVU();
            }
            _playInternal(this.mURLInfo.getCurrentURL(), this.mHeaders);
            return;
        }
        TTVideoEngineLog.d(logcatTag(), "_replayOrResume state:" + this.mPlaybackState + ", playtime:" + this.mPlayTime);
        if (this.mIsPlayComplete || (this.mPlaybackState == 0 && this.mPlayTime == 0)) {
            _sendUrlInfoMsg();
            _sendMdlCacheMsg();
            _logBeginToPlay(this.mVideoID);
            Map<String, String> map2 = this.mHeaders;
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (map2 != null && mediaPlayer != null) {
                map2.put(HEADER_IS_TRACEID, this.mTraceId);
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    sb2.append(entry.getKey());
                    sb2.append(": ");
                    sb2.append(entry.getValue());
                    sb2.append("\r\n");
                }
                this.mMediaPlayer.setStringOption(20, sb2.toString());
            }
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iPlayDurationManager.clear();
            }
        }
        _resumeVideo();
    }

    private void _reset() {
        TTVideoEngineLog.i(logcatTag(), "reset, this:" + this);
        this.mShouldPlay = false;
        this.mPrepared = false;
        this.mIsFetchingInfo = false;
        this.mABRUsed = false;
        TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
        if (tTTestSpeedListener != null) {
            tTTestSpeedListener.mAverageDownloadSpeed = 0.0f;
            tTTestSpeedListener.mAveragePredictSpeed = 0.0f;
            tTTestSpeedListener.mSpeedAverageCount = 0;
        }
        this.mHeaders.clear();
        _stop(true, 6);
        if (this.mMediaPlayer != null) {
            if (this.mHardwareDecodeEnablePlayer2 == 1 && getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_CODEC_AND_SURFACE_REUSE, this.mCodecAndSurfaceReuse) == -1) {
                setSurfaceHook(null);
            }
            if (this.mTextureSrOpen == 1 && this.mPlayBackUsedSR && this.mTextureSurface != null) {
                com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("disable sr while _ShutdownOldSource = "), this.mTextureSrOpen, logcatTag());
                doOpenSR(0, Error.SRReset);
            }
            this.mTRSrategy.reset(this.mTextureSurface, this.mHasFirstFrameShown);
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.pause(false);
            }
            this.mMediaPlayer.reset();
            _clearSurface();
        }
        this.mPlayerFirstFrame = false;
        this.mHasFirstFrameShown = false;
        this.mHasFetchedSubtitle = false;
        this.mHasAudioFirstFrameShown = false;
        this.mHttpsEnabled = false;
        this.mRetryEnableHttps = false;
        this.mKeyseed = null;
        this.mFallbackAPI = null;
        this.mHijackRetryCount = 0;
        this.mRetrying = false;
        this.mLogger.reset();
        this.mFirstResolution = true;
        this.mFirstGetWidthHeight = true;
        this.mSeamSwitchingResolution = false;
        this.mFrameCount = 0;
        this.mPlayStartTime = -1L;
        this.mRenderStartTime = -1L;
        this.mStartupSwitchCSModel = -1;
        this.mStartupModel = -1;
        this.mStartUpBitrate = -1L;
        this.mCheckInfoString = null;
        IABRModule iABRModule = this.mABRModule;
        if (iABRModule != null) {
            iABRModule.release();
            this.mABRModule = null;
        }
        this.mForceCodec = null;
        this.mShouldUseAudioRenderStart = false;
        this.mAudioInfoId = -1;
        this.mEngineConfig.remove(675);
        this.mLastSwitchRadioModeTime = 0L;
        this.mLastSwitchResolutionTime = 0L;
        this.mTextureRenderError = 0;
        this.mLastSetSurfaceNullTime = 0L;
        this.mMaskFileSize = 0L;
        this.effectTypeSet = new CopyOnWriteArraySet();
        if (!TTVideoEngineSourceRefreshStrategy.isEnable()) {
            this.mEnableSourceRefreshStrategy = false;
        }
        this.mSourceRefreshStrategy.reset();
    }

    private void _resetUrlIndexMap() {
        for (Resolution resolution : Resolution.getAllResolutions()) {
            this.urlIndexMap.put(resolution, 0);
            this.dashVideoUrlMap.put(resolution, "");
        }
    }

    private void _resetUsingDataLoaderField() {
        this.mUsingDataLoaderPlayTaskKeys.clear();
        this.mUsingDataLoaderPlayFilePaths.clear();
        this.mUsingDataLoaderPlayRawKey = null;
        this.mMediaInfoMap.clear();
    }

    private String _resolutionToString(Resolution resolution) {
        if (resolution == null) {
            return "nil";
        }
        IVideoModel iVideoModel = this.mVideoModel;
        return iVideoModel != null ? iVideoModel.resolutionToString(resolution) : resolution.toString(VideoRef.TYPE_VIDEO);
    }

    private void _resumeVideo() {
        IVideoModel iVideoModel;
        TTVideoEngineLog.i(logcatTag(), "resumed video, shouldplay:" + this.mShouldPlay + ", mediaplayer:" + this.mMediaPlayer + ", prepared:" + this.mPrepared);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !this.mShouldPlay) {
            return;
        }
        mediaPlayer.setScreenOnWhilePlaying(true);
        if (!this.mPrepared) {
            this.mPausedBeforePrepared = false;
            return;
        }
        if (this.mPlaybackState == 0 || this.mIsPlayComplete) {
            fetchedVideoInfo(this.mVideoModel);
            if (!TextUtils.isEmpty(this.mVideoID) && !this.mIsFeedInfo && (iVideoModel = this.mVideoModel) != null) {
                notifyFetchedVideoInfo(iVideoModel);
            }
        }
        mediaPlayer.setIntOption(100, this.mStartTime);
        mediaPlayer.start();
        _dumpSurface("_renderVideo");
        _updateTextureState(1);
        if (this.mHasFirstFrameShown) {
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iPlayDurationManager.start();
            }
            updatePlaybackState(1);
        }
        if (this.mABRModule != null && ((this.mEnableABR > 0 || this.mEnableHlsABR > 0) && isSupportSeamlessSwitch(this.mVideoModel))) {
            this.mABRModule.start(TTVideoEngine.sABRAlgorithmType, getConfigInt(500, this.mABRTimerIntervalMilliseconds));
            this.mLogger.setIsEnableABR(1);
        }
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
    }

    private void _retry(int i7, Error error) {
        if (i7 == 0) {
            _notifyError(error);
            return;
        }
        if (i7 == 1) {
            if (TextUtils.isEmpty(this.mAuthorization)) {
                _notifyError(error);
                return;
            }
            resetFallbackApi(error);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.getPlayerType() == 1 && getConfigInt(1130, this.mEngineRetryNotify) == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENGINE_RETRY, 1);
            }
            _fetchVideoInfo();
            return;
        }
        if (i7 == 2) {
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.getPlayerType() == 1 && getConfigInt(1130, this.mEngineRetryNotify) == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENGINE_RETRY, 1);
            }
            _tryNextURL(error);
            return;
        }
        if (i7 != 3) {
            if (i7 == 12 && !this.mCodecStrategyAdapter.interceptFallbackRetry(error)) {
                _notifyError(error);
                return;
            }
            return;
        }
        MediaPlayer mediaPlayer3 = this.mMediaPlayer;
        if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 1 && getConfigInt(1130, this.mEngineRetryNotify) == 1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENGINE_RETRY, 1);
        }
        boolean z3 = this.mIsLocal;
        if (z3 || this.mIsDirectURL) {
            _singleURLParseAndPlay(z3 ? this.mLocalURL : this.mDirectURL, this.mHeaders);
            return;
        }
        boolean z7 = this.mIsPreloaderItem;
        if (z7 || this.mIsPlayItem) {
            _singleURLParseAndPlay(z7 ? this.mPreloaderItem.mUrl : this.mPlayItem.playURL, this.mHeaders);
        } else {
            _playInternal(this.mURLInfo.getCurrentURL(), this.mHeaders);
        }
    }

    private void _secondFrame() {
        TTVideoEngineLog.i(logcatTag(), "player callback the second frame");
        if (getConfigInt(661, this.mFirstFrameOpenTexture) == 0 && this.mTextureSurface == null) {
            if (this.mLooperThread.checkSendMainLooper()) {
                this.mLooperThread.postMainLooperMessage(422, 0, 0, this.mTraceId);
            } else {
                this.mListenerCompact.onVideoSecondFrame(this.mEngineWrapper);
            }
        }
    }

    private void _seekComplete(boolean z3) {
        long jMax;
        IVideoEventLogger iVideoEventLogger;
        TTVideoEngineLog.i(logcatTag(), "seek complete");
        if (z3 && (iVideoEventLogger = this.mLogger) != null) {
            iVideoEventLogger.setLoggerTimes(169);
        }
        if (!isInHousePlayer()) {
            this.mSeeking = false;
            this.mSeekingStartTime = 0L;
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.seekCompleted();
                this.mLogger.showedOneFrame();
            }
        }
        if (this.mSeamSwitchingResolution) {
            this.mSeamSwitchingResolution = false;
            changeResolutionSwitchingState(false);
            IVideoEventLogger iVideoEventLogger3 = this.mLogger;
            if (iVideoEventLogger3 != null) {
                iVideoEventLogger3.switchResolutionEnd(true);
            }
        }
        if (shouldStartTextureRenderCheck()) {
            this.mTextureSurface.setIntOption(33, 1);
        }
        notifySeekCompletion(z3);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !isPcdnNeedPlayInfo()) {
            return;
        }
        long longOption = mediaPlayer.getLongOption(73, -1L);
        long longOption2 = mediaPlayer.getLongOption(72, -1L);
        int intOption = mediaPlayer.getIntOption(62, 0);
        int intOption2 = mediaPlayer.getIntOption(61, 0);
        if (intOption == 1 && intOption2 == 1) {
            jMax = Math.max(0L, Math.min(longOption, longOption2));
        } else if (intOption2 == 1) {
            jMax = Math.max(0L, longOption);
        } else if (intOption != 1) {
            return;
        } else {
            jMax = Math.max(0L, longOption2);
        }
        setPlayInfo(5, jMax);
    }

    private void _selectTrack(int i7, int i9) {
        MediaPlayer.TrackInfo[] trackInfo;
        int integer;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || (trackInfo = mediaPlayer.getTrackInfo()) == null) {
            return;
        }
        int i10 = i9 == VideoRef.TYPE_VIDEO ? 1 : 2;
        int length = trackInfo.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                integer = -1;
                break;
            }
            MediaPlayer.TrackInfo trackInfo2 = trackInfo[i11];
            if (trackInfo2.getTrackType() == i10) {
                MediaFormat format = trackInfo2.getFormat();
                if (format.getInteger("bitrate") == i7) {
                    integer = format.getInteger(MediaFormat.KEY_TRACK_ID);
                    break;
                }
            }
            i11++;
        }
        if (integer != -1) {
            this.mMediaPlayer.selectTrack(integer);
        }
    }

    private void _sendMdlCacheMsg() {
        ArrayList arrayList;
        VideoInfo videoInfo;
        if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
            ArrayList arrayList2 = new ArrayList(this.mUsingDataLoaderPlayFilePaths);
            this.mVideoPreloadSize = 0L;
            if (this.mBashDashDefaultMDLKeys.size() == 2) {
                arrayList = new ArrayList(this.mBashDashDefaultMDLKeys.values());
            } else if (this.mIsLocal || this.mIsPlayItem || this.mIsPreloaderItem || this.mIsDirectURL || (videoInfo = this.currentVideoInfo) == null || TextUtils.isEmpty(videoInfo.getValueStr(15))) {
                arrayList = new ArrayList(this.mUsingDataLoaderPlayTaskKeys);
            } else {
                arrayList = new ArrayList();
                arrayList.add(this.currentVideoInfo.getValueStr(15));
            }
            EngineThreadPool.addExecuteTask(new MDLCacheSizeRunnable(this, arrayList, arrayList2));
        }
    }

    private void _sendUrlInfoMsg() {
        ArrayList arrayList = new ArrayList();
        IVideoModel iVideoModel = this.mVideoModel;
        String dynamicType = iVideoModel != null ? iVideoModel.getDynamicType() : "";
        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
        if (!(this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(17) == 1 : this.mDashEnabled) || TextUtils.isEmpty(dynamicType) || !dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE)) {
            VideoInfo videoInfo = this.currentVideoInfo;
            if (videoInfo != null) {
                arrayList.add(videoInfo);
                videoEngineInfos.setKey(VideoEngineInfos.USING_URL_INFOS);
                videoEngineInfos.setUrlInfos(arrayList);
                notifyEngineInfo(videoEngineInfos, true);
                return;
            }
            return;
        }
        VideoInfo videoInfo_videoInfoForResolution = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_VIDEO, this.currentParams);
        Map<Integer, String> map = this.currentParams;
        if (map == null) {
            map = new HashMap<>();
        }
        int videoRefInt = this.mAudioInfoId;
        if (videoRefInt == -1) {
            videoRefInt = this.mVideoModel.getVideoRefInt(230);
        }
        if (videoRefInt >= 0) {
            map.put(42, "" + videoRefInt);
        }
        VideoInfo videoInfo_videoInfoForResolution2 = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_AUDIO, map);
        if (videoInfo_videoInfoForResolution != null) {
            arrayList.add(videoInfo_videoInfoForResolution);
            String valueStr = videoInfo_videoInfoForResolution.getValueStr(15);
            if (valueStr != null) {
                this.mBashDashDefaultMDLKeys.put("video", valueStr);
            }
            this.mDynamicVideoInfo = videoInfo_videoInfoForResolution;
        }
        if (videoInfo_videoInfoForResolution2 != null) {
            arrayList.add(videoInfo_videoInfoForResolution2);
            String valueStr2 = videoInfo_videoInfoForResolution2.getValueStr(15);
            if (valueStr2 != null) {
                this.mBashDashDefaultMDLKeys.put("audio", valueStr2);
            }
            this.mABRCurrentDownloadedAudioBitrate = videoInfo_videoInfoForResolution2.getValueInt(3);
            this.mDynamicAudioInfo = videoInfo_videoInfoForResolution2;
        }
        videoEngineInfos.setKey(VideoEngineInfos.USING_URL_INFOS);
        videoEngineInfos.setUrlInfos(arrayList);
        notifyEngineInfo(videoEngineInfos, true);
    }

    private void _setDataSource(String str, Map<String, String> map) throws IOException {
        if (this.mEnableTmpLog == 1) {
            showLongLog(Z1.a.l("setDatasource before url:", str));
        }
        String str_generatePlayUrl = _generatePlayUrl(str, map);
        if (this.mRetryEnableHttps) {
            str_generatePlayUrl = TTHelper.buildHttpsUrl(str_generatePlayUrl);
        }
        if (this.mEnableTmpLog == 1) {
            showLongLog(Z1.a.l("setDatasource after url:", str_generatePlayUrl));
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setCustomP2PCDNType(this.mP2PCDNType);
        }
        if (!this.mPrepared) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                this.mTraceId = iVideoEventLogger2.getTraceID();
            } else {
                this.mTraceId = TTHelper.genTrackID(BaseAppInfo.mDeviceId, jCurrentTimeMillis);
            }
            if (!TextUtils.isEmpty(this.mTraceId)) {
                map.put(HEADER_IS_TRACEID, this.mTraceId);
                this.mHeaders.put(HEADER_IS_TRACEID, this.mTraceId);
                com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("X-Tt-Traceid:"), this.mTraceId, logcatTag());
            }
            if (!TextUtils.isEmpty(this.mMDLGroupId)) {
                map.put(HEADER_IS_MDL_GROUP_ID, this.mMDLGroupId);
                this.mLogger.setStringOption(156, this.mMDLGroupId);
                com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("X-Tt-GroupId:"), this.mMDLGroupId, logcatTag());
            }
            if (this.mEnableSourceRefreshStrategy) {
                this.mHeaders.put(HEADER_IS_FALLBACK_API_RETRY, String.valueOf(1));
                this.mHeaders.put(HEADER_ENGINE_ID, String.valueOf(this.mEngineHash));
            }
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SOURCE_REFRESH, Integer.valueOf(this.mEnableSourceRefreshStrategy ? 1 : 0));
            int configInt = getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_NET_SPEED_UPDATE_INTERVAL, this.mNetSpeedInterval);
            int i7 = TTVideoEngine.sABRSpeedPredictInputType;
            if (i7 == 1) {
                com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("HEADER_IS_SPEEDTEST single data, interval:"), TTVideoEngine.sTestSpeedInterval, logcatTag());
                this.mHeaders.put(HEADER_IS_SPEEDTEST, String.valueOf(TTVideoEngine.sTestSpeedInterval));
            } else if (i7 == 0 && this.mEnableNetLevel > 0 && configInt > 0) {
                com.mbridge.msdk.video.bt.component.e.p(configInt, "enableNetLevel, interval: ", logcatTag());
                this.mHeaders.put(HEADER_IS_SPEEDTEST, String.valueOf(configInt));
            }
            this.mHeaders.put(HEADER_IS_TAG, TextUtils.isEmpty(this.mTag) ? DataLoaderHelper.PRELOAD_DEFAULT_SCENE : this.mTag);
            int intOption = this.mUseVdpDisk;
            if (this.mConfigCenterVersion > 0) {
                intOption = this.mEngineConfig.getIntOption(801);
                if (intOption == 1) {
                    intOption = 0;
                } else if (intOption == 0) {
                    intOption = 1;
                }
            }
            if (intOption == 0 || intOption == 1) {
                this.mHeaders.put(HEADER_IS_VDPDISK, String.valueOf(intOption));
            }
            if (!TextUtils.isEmpty(this.mSubTag)) {
                this.mHeaders.put(HEADER_IS_SUBTAG, this.mSubTag);
            }
        }
        if (map != null) {
            com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("setDataSource X-Tt-Traceid:"), map.get(HEADER_IS_TRACEID), logcatTag());
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0 && getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_OSPLAYER_IGNORE_HEADERS, this.mOSPlayerIgnoreHeaders ? 1 : 0) != 0) {
            map.clear();
        }
        this.mMediaPlayer.setDataSource(this.mContext, Uri.parse(str_generatePlayUrl), map);
    }

    private void _setExtraSurface() {
        if (this.mTextureSurface != null) {
            while (this.mExtraSurfaceQueue.peek() != null) {
                Pair<Surface, Integer> pairPoll = this.mExtraSurfaceQueue.poll();
                this.mTextureSurface.setExtraRenderSurface((Surface) pairPoll.first, ((Integer) pairPoll.second).intValue());
            }
        }
    }

    private void _setHDRInfoToTexturerender(MediaPlayer mediaPlayer, int i7) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (mediaPlayer == null || videoSurface == null) {
            return;
        }
        videoSurface.setIntOption(8, i7);
        if (TTVideoEngineConfig.setEGLBitDepth > 8) {
            int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BIT_DEPTH, -1);
            com.mbridge.msdk.video.bt.component.e.p(intOption, "bitDepth:", logcatTag());
            videoSurface.setIntOption(130, intOption);
        }
        if (getConfigInt(652, this.mRenderHDR2SDR) == 1) {
            boolean z3 = i7 == 1 || i7 == 2;
            Bundle bundle = new Bundle();
            bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 4);
            if (z3) {
                bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
                bundle.putInt(TextureRenderKeys.KEY_IS_HDR_TYPE, i7);
                bundle.putInt(TextureRenderKeys.KEY_IS_USE_EFFECT, 1);
            } else {
                bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 19);
                bundle.putInt(TextureRenderKeys.KEY_IS_USE_EFFECT, 0);
            }
            videoSurface.setEffect(bundle);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void _setLoggerOptions() {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger == null) {
            return;
        }
        iVideoEventLogger.setIntOption(97, this.mEnableOutletDropLimit ? 1 : 0);
        this.mLogger.setIntOption(93, this.mEnableAudioTrackSmoothClock);
        this.mLogger.setIntOption(94, this.mDisableSpiltVoiceWrite);
        this.mLogger.setIntOption(55, this.mEnableNativeYV12Render);
        this.mLogger.setIntOption(96, StrategyHelper.helper().isRunning() ? 1 : 0);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        int i7 = this.mEnableCPPh265CodecOpt;
        if (i7 > 0 || enableCPPh265CodecOpt > 0) {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (i7 > 0) {
                enableCPPh265CodecOpt = i7;
            }
            iVideoEventLogger2.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_h265_DECODER_OPTIMIZE, Integer.valueOf(enableCPPh265CodecOpt));
        }
        int i9 = this.mOpenVoiceEarly;
        if (i9 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SET_OPEN_VOICE_EARLY, Integer.valueOf(i9));
        }
        int i10 = this.mMaskDelayLoading;
        if (i10 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_DELAY_LOADING, Integer.valueOf(i10));
        }
        int i11 = this.mMaskRangeOpt;
        if (i11 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_ENABLE_RANGE_REQUEST, Integer.valueOf(i11));
        }
        int i12 = this.mEnablePreloadGear;
        if (i12 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRELOAD_GEAR, Integer.valueOf(i12));
        }
        if (this.mIsPrepareDecodeOnly) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PREPARE_DECODE_ONLY, 1);
        }
        int i13 = this.mAsyncManageResource;
        if (i13 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_MANAGE_RESOURCE, Integer.valueOf(i13));
        }
        int i14 = this.mAudioUseDirectBuffer;
        if (i14 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AUDIO_USE_DIRECTBUFFER, Integer.valueOf(i14));
        }
        int i15 = this.mAutoDisconnectedCpu;
        if (i15 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AUTO_DISCONNECTED_CPU, Integer.valueOf(i15));
        }
        int i16 = this.mEnableVideoSecondFrame;
        if (i16 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_VIDEO_SECOND_FRAME, Integer.valueOf(i16));
        }
        int i17 = this.mGiveBackCodecEarly;
        if (i17 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_GIVEBACK_CODEC_EARLY, Integer.valueOf(i17));
        }
        int i18 = this.mQueryAdaptivePlayback;
        if (i18 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_QUERY_ADAPTIVE_PLAYBACK, Integer.valueOf(i18));
        }
        int i19 = this.mCodecPoolSupportDynamicExtend;
        if (i19 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CODECPOOL_SUPPORT_DYNAMIC_EXTEND, Integer.valueOf(i19));
        }
        int i20 = this.mEnableOptimizeHWDec2SWDec;
        if (i20 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OPTIMIZE_HWDEC2SWDEC, Integer.valueOf(i20));
        }
        int i21 = this.mCodecAndSurfaceReuse;
        if (i21 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CODEC_AND_SURFACE_REUSE, Integer.valueOf(i21));
        }
        if (this.mEnableDynamicFrameDropping > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 2);
        } else if (this.mMaxFps > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 1);
        }
        if (1 == this.mHWEnableDynamicFrameDropping) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 3);
        } else if (1 == this.mEnableHWDropFrameWhenVOIsInDropState) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 1);
        } else if (1 == this.mEnableHWDropFrameWhenAVOutSyncing) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 2);
        }
        int i22 = this.mSkipAudioGraph;
        if (i22 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SKIP_AUDIO_OUT, Integer.valueOf(i22));
        }
        int i23 = this.mEnableAIBarrageThread;
        if (i23 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AI_BARRAGE, Integer.valueOf(i23));
        }
        if (this.mPrecisePausePts > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRECISE_PAUSE, 1);
        }
        if (this.mEnbalePreDemux > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRE_DEMUX, 1);
        }
        int i24 = this.mEnableDemuxNonBlockRead;
        if (i24 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DEMUX_NONBLOCK_READ, Integer.valueOf(i24));
        }
        int i25 = this.mEnableMp4Check;
        if (i25 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_AV_INTERLACED_CHECK, Integer.valueOf(i25));
        }
        int i26 = this.mEnableClearMDLCache;
        if (i26 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CLEAR_MDL_CACHE, Integer.valueOf(i26));
        }
        int i27 = this.mEnablexHEAACSupport;
        if (i27 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_xHEAAC, Integer.valueOf(i27));
        }
        int i28 = this.mNoBufferUpdate;
        if (i28 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_NO_BUFFER_UPDATE, Integer.valueOf(i28));
        }
        int i29 = this.mQueryWinEnable;
        if (i29 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_QUERY_WIN, Integer.valueOf(i29));
        }
        int i30 = this.mMediaCodecAsyncModeEnable;
        if (i30 > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MEDIACODEC_ASYNC, Integer.valueOf(i30));
        }
        if (this.mEnableForceDisableOESRender && this.mForceDisableOESRender) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_FORCE_DISABLE_OES_RENDER, 1);
        }
        if (this.mEnableCPPh266CodecOpt > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_CPPh266CODEC_OPT, 1);
        }
        if (this.mEnableAudioMemIntergration > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_AUDIOMEM_INTERGRATION, 1);
        }
        if (this.mEnableBufferingLowerCapacity > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_BUFFERING_LOWERCAPACITY, 1);
        }
        if (this.mEnableDowngradeAsyncCodec > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_DOWNGRADE_ASYNCCODEC, 1);
        }
        if (this.mEnableMediaCodecSyncClose > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_MEDIACODEC_SYNC_CLOSE, 1);
        }
        if (this.mEnableSeekBuffering > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_SEEK_BUFFERING, 1);
        }
        if (this.mAsyncSetWindow > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_SET_SURFACE, 1);
        }
        int i31 = this.mPlayerCache;
        if (i31 > 0) {
            this.mLogger.addFeature("cache", Integer.valueOf(i31));
        }
        OptionHolder optionHolder = this.mOptionHolder;
        if (optionHolder != null && optionHolder.getIntOption(42027, 0) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OUT_THREAD_OPTIMIZE, 1);
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null && iVideoModel.getVideoRefBool(253)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MULTI_BITRATE_REFACTOR, 1);
        }
        if (this.mEnableSourceRefreshStrategy) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_SOURCE_REFRESH, 1);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void _setLoggerOptions2() {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger == null) {
            return;
        }
        iVideoEventLogger.setIntOption(97, this.mEnableOutletDropLimit ? 1 : 0);
        this.mLogger.setIntOption(93, this.mEngineConfig.getIntOption(564));
        this.mLogger.setIntOption(94, this.mEngineConfig.getIntOption(565));
        this.mLogger.setIntOption(55, this.mEngineConfig.getIntOption(543));
        this.mLogger.setIntOption(96, StrategyHelper.helper().isRunning() ? 1 : 0);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        int intOption = this.mEngineConfig.getIntOption(581);
        if (intOption > 0 || enableCPPh265CodecOpt > 0) {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (intOption > 0) {
                enableCPPh265CodecOpt = intOption;
            }
            iVideoEventLogger2.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_h265_DECODER_OPTIMIZE, Integer.valueOf(enableCPPh265CodecOpt));
        }
        if (this.mEngineConfig.getIntOption(371) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 371, this.mLogger, IVideoEventLogger.FEATURE_KEY_SET_OPEN_VOICE_EARLY);
        }
        if (this.mEngineConfig.getIntOption(1300) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 1300, this.mLogger, IVideoEventLogger.FEATURE_KEY_MASK_DELAY_LOADING);
        }
        if (this.mEngineConfig.getIntOption(1302) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 1302, this.mLogger, IVideoEventLogger.FEATURE_KEY_MASK_ENABLE_RANGE_REQUEST);
        }
        if (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_PRELOAD_GEAR) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_PRELOAD_GEAR, this.mLogger, IVideoEventLogger.FEATURE_KEY_PRELOAD_GEAR);
        }
        if (this.mEngineConfig.getIntOption(984) != 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PREPARE_DECODE_ONLY, 1);
        }
        if (this.mEngineConfig.getIntOption(981) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 981, this.mLogger, IVideoEventLogger.FEATURE_KEY_ASYNC_MANAGE_RESOURCE);
        }
        if (this.mEngineConfig.getIntOption(983) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 983, this.mLogger, IVideoEventLogger.FEATURE_KEY_AUDIO_USE_DIRECTBUFFER);
        }
        if (this.mEngineConfig.getIntOption(991) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 991, this.mLogger, IVideoEventLogger.FEATURE_KEY_AUTO_DISCONNECTED_CPU);
        }
        if (this.mEngineConfig.getIntOption(992) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 992, this.mLogger, IVideoEventLogger.FEATURE_KEY_ENABLE_VIDEO_SECOND_FRAME);
        }
        if (this.mEngineConfig.getIntOption(993) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 993, this.mLogger, IVideoEventLogger.FEATURE_KEY_GIVEBACK_CODEC_EARLY);
        }
        if (this.mEngineConfig.getIntOption(998) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 998, this.mLogger, IVideoEventLogger.FEATURE_KEY_QUERY_ADAPTIVE_PLAYBACK);
        }
        if (this.mEngineConfig.getIntOption(1114) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 1114, this.mLogger, IVideoEventLogger.FEATURE_KEY_CODECPOOL_SUPPORT_DYNAMIC_EXTEND);
        }
        if (this.mEngineConfig.getIntOption(1117) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 1117, this.mLogger, IVideoEventLogger.FEATURE_KEY_ENABLE_OPTIMIZE_HWDEC2SWDEC);
        }
        if (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_CODEC_AND_SURFACE_REUSE) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, TTVideoEngineInterface.PLAYER_OPTION_CODEC_AND_SURFACE_REUSE, this.mLogger, IVideoEventLogger.FEATURE_KEY_CODEC_AND_SURFACE_REUSE);
        }
        if (this.mEngineConfig.getIntOption(850) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 2);
        } else if (this.mEngineConfig.getIntOption(205) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_DECODER_DROP, 1);
        }
        if (1 == this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_HW_ENABLE_DYNAMIC_FRAME_DROPPING)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 3);
        } else if (1 == this.mEngineConfig.getIntOption(854)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 1);
        } else if (1 == this.mEngineConfig.getIntOption(855)) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_HW_DECODER_DROP, 2);
        }
        if (this.mEngineConfig.getIntOption(214) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 214, this.mLogger, IVideoEventLogger.FEATURE_KEY_SKIP_AUDIO_OUT);
        }
        if (this.mEngineConfig.getIntOption(511) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 511, this.mLogger, IVideoEventLogger.FEATURE_KEY_AI_BARRAGE);
        }
        if (this.mEngineConfig.getLongOption(TTVideoEngineInterface.PLAYER_OPTION_SET_PRECISE_PAUSE_PTS) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRECISE_PAUSE, 1);
        }
        if (this.mEngineConfig.getIntOption(586) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_PRE_DEMUX, 1);
        }
        if (this.mEngineConfig.getIntOption(561) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 561, this.mLogger, IVideoEventLogger.FEATURE_KEY_DEMUX_NONBLOCK_READ);
        }
        if (this.mEngineConfig.getIntOption(705) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 705, this.mLogger, IVideoEventLogger.FEATURE_KEY_AV_INTERLACED_CHECK);
        }
        if (this.mEngineConfig.getIntOption(603) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 603, this.mLogger, IVideoEventLogger.FEATURE_KEY_CLEAR_MDL_CACHE);
        }
        if (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT, this.mLogger, IVideoEventLogger.FEATURE_KEY_ENABLE_xHEAAC);
        }
        if (this.mEngineConfig.getIntOption(552) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 552, this.mLogger, IVideoEventLogger.FEATURE_KEY_NO_BUFFER_UPDATE);
        }
        if (this.mEngineConfig.getIntOption(953) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 953, this.mLogger, IVideoEventLogger.FEATURE_KEY_QUERY_WIN);
        }
        if (this.mEngineConfig.getIntOption(955) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 955, this.mLogger, IVideoEventLogger.FEATURE_KEY_MEDIACODEC_ASYNC);
        }
        if (this.mEngineConfig.getIntOption(587) == 1 && this.mEngineConfig.getIntOption(588) == 1) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_FORCE_DISABLE_OES_RENDER, 1);
        }
        if (this.mEngineConfig.getIntOption(591) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_CPPh266CODEC_OPT, 1);
        }
        if (this.mEngineConfig.getIntOption(683) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_AUDIOMEM_INTERGRATION, 1);
        }
        if (this.mEngineConfig.getIntOption(685) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_BUFFERING_LOWERCAPACITY, 1);
        }
        if (this.mEngineConfig.getIntOption(686) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_DOWNGRADE_ASYNCCODEC, 1);
        }
        if (this.mEngineConfig.getIntOption(687) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_MEDIACODEC_SYNC_CLOSE, 1);
        }
        if (this.mEngineConfig.getIntOption(688) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_SEEK_BUFFERING, 1);
        }
        if (this.mEngineConfig.getIntOption(1100) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ASYNC_SET_SURFACE, 1);
        }
        if (this.mEngineConfig.getIntOption(0) > 0) {
            com.mbridge.msdk.video.bt.component.e.q(this.mEngineConfig, 0, this.mLogger, "cache");
        }
        if (getConfigInt(42027, 0) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_ENABLE_OUT_THREAD_OPTIMIZE, 1);
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null || !iVideoModel.getVideoRefBool(253)) {
            return;
        }
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MULTI_BITRATE_REFACTOR, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _setSubInfoToMediaPlayer(String str) {
        this.mSubPathInfo = str;
        if (!TextUtils.isEmpty(str) && this.mEnableSubThread > 0) {
            this.mMediaPlayer.setIntOption(618, this.mEnableSub);
            this.mMediaPlayer.setStringOption(617, this.mSubPathInfo);
            this.mLogger.setLongOption(83, System.currentTimeMillis());
        }
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("sub option: ");
        sb2.append(this.mEnableSub);
        sb2.append("sub thread: ");
        sb2.append(this.mEnableSubThread);
        sb2.append(" url:");
        com.mbridge.msdk.video.bt.component.e.w(sb2, this.mSubPathInfo, strLogcatTag);
    }

    private void _setSurfaceSync(Surface surface, long j, boolean z3) {
        if (surface == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            if (this.mLooperThread.sendEngineMessage(54, j, 0, 0, surface) || surface == null) {
                return;
            }
            this.mSetValidSurfaceTimeout = 1;
            return;
        }
        if (z3) {
            EngineThreadPool.addExecuteTaskSync(new RunnableC1022d(21, this, surface), j);
        } else {
            lambda$_setSurfaceSync$4(surface);
        }
    }

    private void _settingThirdPartyProtocol() {
        if (this.mFFmpegProtocol == null || !isInHousePlayer()) {
            return;
        }
        String stringOption = this.mMediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_THIRDPARTY_PROTOCOL_NAME);
        String protocolName = this.mFFmpegProtocol.getProtocolName();
        if (stringOption != null && !stringOption.equals(protocolName)) {
            this.mMediaPlayer.setLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_THIRDPARTY_PROTOCOL_PTR, this.mFFmpegProtocol.getURLProtocol());
        }
        this.mMediaPlayer.setLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_THIRDPARTY_AVDICTIONARY_PTR, this.mFFmpegProtocol.getAVDictionary());
    }

    private void _setupMediaCodec(MediaPlayer mediaPlayer) {
        TTVideoEngineLog.i(TAG, "start to setup mediacodec");
        if (!this.mEnableSetupMediaCodec) {
            TTVideoEngineLog.d(TAG, "disable setup mediacodec");
            return;
        }
        if (mediaPlayer == null) {
            TTVideoEngineLog.i(TAG, "async player is null");
            return;
        }
        if (this.mHardwareDecodeEnablePlayer2 <= 0) {
            TTVideoEngineLog.d(TAG, "not be hardware decoder");
            return;
        }
        if (getConfigInt(332, this.mUseCodecPool) <= 0) {
            TTVideoEngineLog.d(TAG, "codec pool is not used");
            return;
        }
        if (getConfigInt(1125, this.mCodecPoolVersion) != 2) {
            TTVideoEngineLog.d(TAG, "codec pool version is not 2.0");
            return;
        }
        mediaPlayer.setIntOption(59, 1);
        mediaPlayer.setIntOption(400, 1);
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_VERSION, 2);
        mediaPlayer.setIntOption(181, 1);
        mediaPlayer.setIntOption(182, this.mCodecId);
        mediaPlayer.setIntOption(88, getConfigInt(215, this.mMediaCodecRender));
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_FRC_LEVEL, this.mCodecFrcLevel));
        mediaPlayer.setIntOption(574, getConfigInt(578, this.mEnableVC1BlockList));
        mediaPlayer.setIntOption(575, getConfigInt(579, this.mEnableHChipAdaptiveWorkAround));
        mediaPlayer.setIntOption(576, getConfigInt(580, this.mEnableMChipSkipAdaptiveWorkAround));
        mediaPlayer.setIntOption(164, getConfigInt(572, this.mEnableMediaCodecRealtime));
        mediaPlayer.setIntOption(254, getConfigInt(333, this.mNeedAdaptiveWorkaround));
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENVOISINDROPSTATE, getConfigInt(854, this.mEnableHWDropFrameWhenVOIsInDropState));
        mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENAVOUTSYNCING, getConfigInt(855, this.mEnableHWDropFrameWhenAVOutSyncing));
        mediaPlayer.setIntOption(1072, getConfigInt(1210, this.mEnableMediaCodecFairMutex));
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_HEIGHT, this.mMCMaxHeight) <= 0 || getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_WIDTH, this.mMCMaxWidth) <= 0) {
            this.mEngineConfig.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_HEIGHT, MediaPlayer.MEDIA_PLAYER_OPTION_CERT_VERIFY_DETAIL);
            this.mEngineConfig.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_WIDTH, 1920);
        }
        mediaPlayer.setIntOption(1009, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_HEIGHT, this.mMCMaxHeight));
        mediaPlayer.setIntOption(1008, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_MC_MAX_WIDTH, this.mMCMaxWidth));
        if (this.mMaxCodecNumsInPool != -1 || this.mEngineConfig.isKeySet(986)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MAX_CODEC_NUMS_IN_POOL, getConfigInt(986, this.mMaxCodecNumsInPool));
        }
        if (this.mDiscardCodecStrategy1 != -1 || this.mEngineConfig.isKeySet(1126)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY1, getConfigInt(1126, this.mDiscardCodecStrategy1));
        }
        if (this.mDiscardCodecStrategy2 != -1 || this.mEngineConfig.isKeySet(1127)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY2, getConfigInt(1127, this.mDiscardCodecStrategy2));
        }
        if (this.mCodecHistoryLength != -1 || this.mEngineConfig.isKeySet(1128)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_HISTORY_LENGTH, getConfigInt(1128, this.mCodecHistoryLength));
        }
        if (this.mCodecMaxUsedCount != -1 || this.mEngineConfig.isKeySet(1129)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_MAX_USED_COUNT, getConfigInt(1129, this.mCodecMaxUsedCount));
        }
        if (this.mDummySurfaceForbid != -1 || this.mEngineConfig.isKeySet(TTVideoEngineInterface.PLAYER_OPTION_DUMMYSURFACE_FORBID)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DUMMYSURFACE_FORBID, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_DUMMYSURFACE_FORBID, this.mDummySurfaceForbid));
        }
        if (this.mSettingCodecName != -1 || this.mEngineConfig.isKeySet(956)) {
            mediaPlayer.setIntOption(1003, getConfigInt(956, this.mSettingCodecName));
            for (int i7 = 0; i7 < this.mPrivCodecName.size(); i7++) {
                try {
                    mediaPlayer.setStringOption(1002, this.mPrivCodecName.get(i7));
                } catch (IndexOutOfBoundsException unused) {
                    TTVideoEngineLog.w(TAG, "failed to set codec name");
                    mediaPlayer.setIntOption(1003, 0);
                }
            }
        }
        if (this.mMediaCodecAsyncModeEnable != -1 || this.mEngineConfig.isKeySet(955)) {
            mediaPlayer.setIntOption(1000, getConfigInt(955, this.mMediaCodecAsyncModeEnable));
        }
        if (this.mCodecFramesDrop != -1 || this.mEngineConfig.isKeySet(856)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CODECFRAMESDROP, getConfigInt(856, this.mCodecFramesDrop));
        }
        if (this.mEnableMediaCodecDeathCheck != -1 || this.mEngineConfig.isKeySet(1111)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIA_CODEC_DEATH_CHECK, getConfigInt(1111, this.mEnableMediaCodecDeathCheck));
        }
        if (this.mMediaCodecDeathCheckInterval != -1 || this.mEngineConfig.isKeySet(1112)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_CHECK_INTERVAL_MS, getConfigInt(1112, this.mMediaCodecDeathCheckInterval));
        }
        if (this.mMediaCodecDeathTimeout != -1 || this.mEngineConfig.isKeySet(1113)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_TIMEOUT_MS, getConfigInt(1113, this.mMediaCodecDeathTimeout));
        }
        if (this.mEnableMediaCodecPipeline != -1 || this.mEngineConfig.isKeySet(1118)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIACODEC_PIPELINE_CTL, getConfigInt(1118, this.mEnableMediaCodecPipeline));
        }
        if (this.mFrameNumsInMediaCodec != -1 || this.mEngineConfig.isKeySet(1119)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_NUMS_IN_MEDIACODEC, getConfigInt(1119, this.mFrameNumsInMediaCodec));
        }
        if (this.mQueryAdaptivePlayback != -1 || this.mEngineConfig.isKeySet(998)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUERY_ADAPTIVE_PLAYBACK, getConfigInt(998, this.mQueryAdaptivePlayback));
        }
        int i9 = this.mUseQcomVpp;
        if (i9 == 1) {
            mediaPlayer.setIntOption(212, i9);
            mediaPlayer.setIntOption(213, this.mQcomVppLevel);
        }
        if (this.mEnableVideoCodecPixelAlign == 1 || this.mEngineConfig.isKeySet(339)) {
            mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, getConfigInt(339, this.mEnableVideoCodecPixelAlign));
        }
        OptionHolder optionHolder = this.mOptionHolder;
        if (optionHolder != null) {
            mediaPlayer.setIntOption(TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_MC_MONITOR, getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_MC_MONITOR, optionHolder.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_MC_MONITOR, 0)));
        }
        ((MediaPlayerWrapper) mediaPlayer).setupMediaCodec();
        this.mEnableSetupMediaCodec = false;
        TTVideoEngineLog.i(logcatTag(), "success to setup mediacodec");
    }

    private void _setupSubtitleInfo() {
        SubDesInfoModelProvider subDesInfoModelProvider;
        IVideoModel iVideoModel = this.mVideoModel;
        int i7 = 0;
        if (iVideoModel != null && iVideoModel.getSubInfoList() != null && this.mEnableSubThread > 0) {
            int size = this.mVideoModel.getSubInfoList().size();
            com.mbridge.msdk.video.bt.component.e.p(size, "subtitle num: ", logcatTag());
            if (!TextUtils.isEmpty(getConfigString(546, this.mSubIds))) {
                String[] strArrSplit = getConfigString(546, this.mSubIds).split(",");
                if (TextUtils.isEmpty(this.mSubLanIds) || TextUtils.isEmpty(this.mSubVersions)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (com.ss.ttvideoengine.model.SubInfo subInfo : this.mVideoModel.getSubInfoList()) {
                        if (subInfo != null) {
                            for (String str : strArrSplit) {
                                if (!TextUtils.isEmpty(str) && str.equals(Integer.toString(subInfo.getValueInt(0)))) {
                                    arrayList.add(Integer.toString(subInfo.getValueInt(1)));
                                    arrayList2.add(subInfo.getValueStr(3));
                                }
                            }
                        }
                    }
                    this.mSubLanIds = TextUtils.join(",", arrayList);
                    this.mSubVersions = TextUtils.join(",", arrayList2);
                }
            }
            i7 = size;
        }
        TTVideoEngineLog.d(logcatTag(), "_setup subtitle info in");
        int i9 = this.mEnableSubThread;
        if (i9 <= 0 || (subDesInfoModelProvider = this.mSubDesInfoModel) == null) {
            if (i9 <= 0 || this.mHasFetchedSubtitle || i7 <= 0) {
                return;
            }
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setSubtitleIdsCount(i7);
            }
            TTVideoEngineLog.d(logcatTag(), "start fetch subtitle info");
            _fetchSubInfo();
            this.mHasFetchedSubtitle = true;
            return;
        }
        String string = subDesInfoModelProvider.toString();
        if (string == null || string.length() <= 0 || this.mSubDesInfoModel.subtitleCount() <= 0) {
            return;
        }
        IVideoEventLogger iVideoEventLogger2 = this.mLogger;
        if (iVideoEventLogger2 != null) {
            iVideoEventLogger2.setSubtitleIdsCount(i7);
        }
        TTVideoEngineLog.d(logcatTag(), "using subtitle description info for setup subtitle");
        _setSubInfoToMediaPlayer(string);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void _singleURLParseAndPlay(String str, Map<String, String> map) {
        this.mURLInfo.setHostURL(str);
        boolean z_isDashSource = _isDashSource(str);
        this.mIsDashSource = z_isDashSource;
        this.mDashEnabled = z_isDashSource;
        this.mEngineConfig.setIntOption(17, z_isDashSource ? 1 : 0);
        if (_usePlayerDNS(true) || this.mIsLocal) {
            _playInternal(str, map);
            return;
        }
        if (TTHelper.isIP(str)) {
            _playInternal(str, map);
            return;
        }
        if (str.indexOf("http") != 0) {
            _playInternal(str, map);
            return;
        }
        this.urlIPMap.put(this.mURLInfo.hostURL, new IpInfo("", "", getConfigInt(18, this.mUseDNSCache ? 1 : 0), getConfigInt(403, this.mIsUseServerDns ? 1 : 0), "single"));
        this.mURLs = new String[]{str};
        _updateVU();
        _parseDNS(str);
    }

    private void _stop(boolean z3, int i7) {
        IPlayDurationManager iPlayDurationManager;
        IPlayDurationManager iPlayDurationManager2;
        IPlayDurationManager iPlayDurationManager3;
        if (getConfigInt(982, this.mPlayDurationExcludePlayerMethod ? 1 : 0) == 1 && (iPlayDurationManager3 = this.mPlayDuration) != null) {
            iPlayDurationManager3.stop();
        }
        resetTexture();
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        TTVideoEngineLog.i(logcatTag(), "_stop, mState:" + this.mState + ", this:" + this);
        int i9 = this.mState;
        if (i9 == 0) {
            this.mUserStopped = true;
        } else if (i9 == 1) {
            this.mUserStopped = true;
            VideoInfoFetcher videoInfoFetcher = this.mFetcher;
            if (videoInfoFetcher != null) {
                videoInfoFetcher.cancel();
            }
        } else if (i9 == 2) {
            this.mUserStopped = true;
            DNSParser dNSParser = this.mDNSParser;
            if (dNSParser != null) {
                dNSParser.cancel();
            }
        } else if (i9 == 3) {
            this.mUserStopped = true;
        } else if (i9 == 4) {
            this.mUserStopped = true;
            VideoInfoFetcher videoInfoFetcher2 = this.mFetcher;
            if (videoInfoFetcher2 != null) {
                videoInfoFetcher2.cancel();
            }
            DNSParser dNSParser2 = this.mDNSParser;
            if (dNSParser2 != null) {
                dNSParser2.cancel();
            }
        }
        _updateLogger();
        if (mediaPlayer != null && z3 && (mediaPlayer.getPlayerType() != 0 || (mediaPlayer.getPlayerType() == 0 && this.mPrepared))) {
            mediaPlayer.stop();
        }
        if (getConfigInt(982, this.mPlayDurationExcludePlayerMethod ? 1 : 0) != 1 && (iPlayDurationManager2 = this.mPlayDuration) != null) {
            iPlayDurationManager2.stop();
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.stop();
        }
        if (this.mLogger != null) {
            if (mediaPlayer != null) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                _updateCurrentPlaybackPosition(currentPosition, false);
                this.mLogger.curPlayBackTime(currentPosition);
                if (this.mState == 3) {
                    this.mLogger.setHijackCode(mediaPlayer.getIntOption(204, -1));
                }
            }
            if (this.mPlaybackState != 0 && (iPlayDurationManager = this.mPlayDuration) != null) {
                this.mLogger.addWatchedDuration(iPlayDurationManager.getPlayedDuration());
            }
            this.mLogger.stop(i7);
        }
        updatePlaybackState(0);
        this.mHasFirstFrameShown = false;
        this.mHasFetchedSubtitle = false;
        this.mRenderStartTime = -1L;
        this.mPlayStartTime = -1L;
        this.mHasAudioFirstFrameShown = false;
        this.mPlayTime = 0L;
        this.mDecodedVideoFirstFrame = false;
        this.mPlayerFirstFrame = false;
        this.mTextureFirstFrame = false;
        this.mSeeking = false;
        if (i7 != 6) {
            TTVideoEngineSurfaceCallback tTVideoEngineSurfaceCallback = this.mSurfaceCallback;
            if (tTVideoEngineSurfaceCallback != null) {
                SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                if (surfaceHolder != null) {
                    surfaceHolder.removeCallback(tTVideoEngineSurfaceCallback);
                }
                TTVideoEngineLog.i(logcatTag(), "remove surface callback:" + this.mSurfaceCallback);
                this.mSurfaceCallback.reset();
                this.mSurfaceCallback = null;
            }
            this.mSkipStartWhenPrepared = false;
            this.mEngineConfig.remove(681);
            _updateTextureState(3);
            _isEnableEffect(8, 0);
            this.mEnableTextureRenderNativeWindow = 0;
            this.mEnableFrameCallbackInRenderThread = 0;
        }
    }

    private void _streamChanged(int i7) {
        int intOption;
        PlayerEventSimpleListener playerEventSimpleListener;
        String strLogcatTag = logcatTag();
        StringBuilder sbQ = AbstractC3879d.q(i7, "stream ", " changed, state:");
        sbQ.append(this.mPlaybackState);
        sbQ.append(", mPrepared:");
        sbQ.append(this.mPrepared ? 1 : 0);
        sbQ.append(", mLoadState:");
        com.mbridge.msdk.video.bt.component.e.u(sbQ, this.mLoadState, strLogcatTag);
        if (this.mSeeking) {
            this.mSeeking = false;
            this.mSeekingStartTime = 0L;
        }
        if (getConfigInt(664, this.mEnableDebugUINotify) != 0 && (playerEventSimpleListener = this.mPlayerEventListener) != null && this.mMediaPlayer != null) {
            if (i7 == 0) {
                playerEventSimpleListener.onVideoInputFormatChanged(getVideoFormatInfo());
            } else if (i7 == 1) {
                playerEventSimpleListener.onAudioInputFormatChanged(getVideoFormatInfo());
            }
        }
        if (i7 == 0 && !this.mDecodedVideoFirstFrame) {
            this.mDecodedVideoFirstFrame = true;
        }
        if (!this.mPrepared || this.mPlaybackState == 0 || this.mLoadState == 0) {
            return;
        }
        notifyStreamChanged(i7);
        if (i7 != 0 || this.mMediaPlayer == null || this.mTextureSurface == null) {
            return;
        }
        if ((getConfigInt(4009, this.mTextureRenderForbidReuseVideoSurfaceTexture) > 0 || getConfigInt(4010, this.mTextureRenderForbidForbidReuseTexture) > 0) && (intOption = this.mMediaPlayer.getIntOption(157, -1)) > 0) {
            if (getConfigInt(4009, this.mTextureRenderForbidReuseVideoSurfaceTexture) > 0) {
                this.mTextureSurface.setIntOption(116, intOption != 2 ? 1 : 0);
            }
            if (getConfigInt(4010, this.mTextureRenderForbidForbidReuseTexture) > 0) {
                this.mTextureSurface.setIntOption(117, intOption != 2 ? 1 : 0);
            }
        }
    }

    private void _syncPlayInfoToMdl() {
        long jMax;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            if (isPcdnNeedPlayInfo() || DataLoaderHelper.getDataLoader().isNeedPlayInfo()) {
                if (this.mIsPlayComplete || this.mErrorEnd) {
                    TTVideoEngineLog.d(logcatTag(), "_syncPlayInfoToMdl complete");
                    return;
                }
                long longOption = mediaPlayer.getLongOption(73, -1L);
                long longOption2 = mediaPlayer.getLongOption(72, -1L);
                int intOption = mediaPlayer.getIntOption(62, 0);
                int intOption2 = mediaPlayer.getIntOption(61, 0);
                if (intOption == 1 && intOption2 == 1) {
                    jMax = Math.max(0L, Math.min(longOption, longOption2));
                } else if (intOption2 == 1) {
                    jMax = Math.max(0L, longOption);
                } else if (intOption != 1) {
                    return;
                } else {
                    jMax = Math.max(0L, longOption2);
                }
                setPlayInfo(5, jMax);
            }
        }
    }

    private void _tryNextURL(Error error) {
        Integer num;
        Map<Resolution, Integer> map = this.urlIndexMap;
        if (map == null || (num = map.get(this.currentResolution)) == null) {
            return;
        }
        this.urlIndexMap.put(this.currentResolution, Integer.valueOf(num.intValue() + 1));
        _parseIPAddress(this.mVideoModel, error);
    }

    private void _tryRegisterMdlHandle(MediaPlayer mediaPlayer) {
        TTVideoEngineLog.i(logcatTag(), "_tryRegisterMdlHandle, player type:" + mediaPlayer.getPlayerType());
        if ((mHasRegisterMdlProto || mediaPlayer.getPlayerType() != 1) && (getConfigInt(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ENABLE_NATIVE_MDL, this.mExoEnableNativeMdl ? 1 : 0) == 0 || mHasRegisterMdlProtoForExo || mediaPlayer.getPlayerType() != 5)) {
            return;
        }
        long longValue = DataLoaderHelper.getDataLoader().getLongValue(1003);
        if (longValue != -1) {
            DataLoaderHelper.getDataLoader().setIntValue(1004, (int) mediaPlayer.setLongOption(500, longValue));
            mHasRegisterMdlProto = mediaPlayer.getPlayerType() == 1;
            mHasRegisterMdlProtoForExo = mediaPlayer.getPlayerType() == 5;
        }
        TTVideoEngineLog.i(logcatTag(), "get handle: " + longValue);
    }

    private void _updateCurrentPlaybackPosition(int i7, boolean z3) {
        if (getConfigInt(602, this.mPosUpdateInterval) <= 0 || this.mCurPosition == i7 || i7 < 0) {
            return;
        }
        this.mCurPosition = i7;
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (!z3 || listenerCompact == null) {
            return;
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(425, i7, 0, null);
        } else {
            listenerCompact.onCurrentPlaybackTimeUpdate(this.mEngineWrapper, i7);
        }
    }

    private void _updateEffectLog() {
        if (this.mTextureSurface != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : this.effectTypeSet) {
                float floatOption = this.mTextureSurface.getFloatOption(124, num.intValue());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", num);
                linkedHashMap.put("avrtime", Float.valueOf(floatOption));
                arrayList.add(linkedHashMap.toString());
                int intOption = this.mTextureSurface.getIntOption(126, num.intValue());
                if (intOption > 0) {
                    String stringOption = this.mTextureSurface.getStringOption(127, num.intValue());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("type", num);
                    linkedHashMap2.put("errc", Integer.valueOf(intOption));
                    linkedHashMap2.put("errmsg", stringOption);
                    arrayList2.add(linkedHashMap2.toString());
                }
            }
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setFloatOption(162, this.mTextureSurface.getFloatOption(120));
                this.mLogger.setStringOption(163, arrayList.toString());
                this.mLogger.setFloatOption(164, this.mTextureSurface.getFloatOption(125));
                if (!arrayList2.isEmpty()) {
                    this.mLogger.setStringOption(165, arrayList2.toString());
                }
                float floatOption2 = this.mTextureSurface.getFloatOption(131);
                float floatOption3 = this.mTextureSurface.getFloatOption(132);
                this.mLogger.setFloatOption(167, floatOption2);
                this.mLogger.setFloatOption(166, floatOption3);
            }
        }
    }

    private void _updateLogTime() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (this.mLogger == null || mediaPlayer == null || this.mHasFirstFrameShown) {
            return;
        }
        if (getConfigInt(1301, this.mMaskEnableDataloader) > 0) {
            this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MASK_ENABLE_DATALOADER, Integer.valueOf(getConfigInt(1301, this.mMaskEnableDataloader)));
        }
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CHANGE_REC_BUFFER_SPEED, Integer.valueOf(getConfigInt(990, this.mChangeRecBufferSpeed)));
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_REUSE_CODEC_FROM_POOL, Integer.valueOf(mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_FROM_POOL, -1)));
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_MC_MONITOR, Integer.valueOf(getConfigInt(1111, this.mEnableMediaCodecDeathCheck)));
        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_CREATE_AUDIO_TRACK_EARLY, Integer.valueOf(getConfigInt(1110, this.mCreateAudioTrackEarly)));
        long longOption = mediaPlayer.getLongOption(68, -1L);
        this.mLogger.setDNSParseTime(longOption, 1);
        this.mLogger.setTranConnectTime(mediaPlayer.getLongOption(69, -1L));
        this.mLogger.setTranFirstPacketTime(mediaPlayer.getLongOption(70, -1L));
        this.mLogger.setAudioDNSParseTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, -1L), 1);
        this.mLogger.setAudioTranConnectTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME, -1L));
        this.mLogger.setAudioTranFirstPacketTime(mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME, -1L));
        this.mLogger.setReceiveFirstVideoFrameTime(mediaPlayer.getLongOption(75, -1L));
        this.mLogger.setReceiveFirstAudioFrameTime(mediaPlayer.getLongOption(76, -1L));
        this.mLogger.setDecodeFirstVideoFrameTime(mediaPlayer.getLongOption(77, -1L));
        this.mLogger.setDecodeFirstAudioFrameTime(mediaPlayer.getLongOption(78, -1L));
        this.mLogger.setPlayerHostAddr(mediaPlayer.getStringOption(71));
        this.mLogger.deviceStartTime(1, mediaPlayer.getLongOption(156, -1L));
        this.mLogger.deviceStartTime(0, mediaPlayer.getLongOption(155, -1L));
        this.mLogger.devicedOpenedTime(1, mediaPlayer.getLongOption(163, -1L));
        this.mLogger.devicedOpenedTime(0, mediaPlayer.getLongOption(162, -1L));
        long longOption2 = mediaPlayer.getLongOption(210, -1L);
        this.mLogger.setFirstPlayerFirstFrameTime(longOption2);
        if (longOption > 0) {
            this.mLogger.setDNSEndTime(longOption);
        }
        long longOption3 = mediaPlayer.getLongOption(622, -1L);
        if (longOption3 > 0) {
            this.mLogger.setDNSStartTime(longOption3, 1);
        }
        long longOption4 = mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DNS_START_TIME, -1L);
        if (longOption4 > 0) {
            this.mLogger.setLongOption(66, longOption4);
        }
        this.mLogger.setLongOption(67, mediaPlayer.getLongOption(620, -1L));
        this.mLogger.setLongOption(68, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME, -1L));
        this.mLogger.setLongOption(78, mediaPlayer.getLongOption(621, -1L));
        this.mLogger.setLongOption(69, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, -1L));
        this.mLogger.setLongOption(70, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_DEC_CREATE_TIME, -1L));
        this.mLogger.setLongOption(71, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_CREATE_TIME, -1L));
        this.mLogger.setLongOption(72, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, -1L));
        this.mLogger.setLongOption(73, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME, -1L));
        this.mLogger.setLongOption(74, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME, -1L));
        this.mLogger.setLongOption(75, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME, -1L));
        this.mLogger.setLongOption(76, longOption2);
        this.mLogger.setLongOption(77, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, -1L));
        this.mLogger.setLongOption(87, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_RES_FINSIH_TIME, -1L));
        this.mLogger.setLongOption(88, mediaPlayer.getLongOption(307, -1L));
        this.mLogger.setLongOption(120, mediaPlayer.getLongOption(583, -1L));
        this.mLogger.setLongOption(121, mediaPlayer.getLongOption(588, -1L));
        this.mLogger.setLongOption(122, mediaPlayer.getLongOption(584, -1L));
        this.mLogger.setLongOption(123, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRANS_OPEN_START_TIME, -1L));
        this.mLogger.setLongOption(124, mediaPlayer.getLongOption(585, -1L));
        this.mLogger.setLongOption(125, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SOCKET_CREATE_SUCCESS_TIME, -1L));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void _updateLogger() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            if (mediaPlayer != null) {
                iVideoEventLogger.curVideoOutputFps(mediaPlayer.getFloatOption(150, -1.0f));
                this.mLogger.containerFps(mediaPlayer.getFloatOption(151, -1.0f));
                this.mLogger.curVideoDecoderFps(mediaPlayer.getIntOption(186, -1));
                this.mLogger.clockDiff(mediaPlayer.getLongOption(152, -1L));
                this.mLogger.dropCount(mediaPlayer.getIntOption(153, -1));
                this.mLogger.enableSharp(mediaPlayer.getIntOption(189, -1));
                this.mLogger.curVideoDecodeError(mediaPlayer.getIntOption(221, -1));
                this.mLogger.curAudioDecodeError(mediaPlayer.getIntOption(222, -1));
                this.mLogger.curVideoRenderError(mediaPlayer.getIntOption(245, -1));
                if (this.mHardwareDecodeEnablePlayer2 > 0) {
                    this.mLogger.hwCodecName(mediaPlayer.getStringOption(187));
                    this.mLogger.hwCodecException(mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_GET_HW_CODEC_EXCEPTION, -1));
                }
                if (this.mPlaybackState != 0) {
                    this.mLogger.setAudioBufferLength(mediaPlayer.getLongOption(73, -1L));
                    this.mLogger.setVideoBufferLength(mediaPlayer.getLongOption(72, -1L));
                }
                this.mLogger.setTextureRenderError(this.mTextureRenderErrorMsg);
                this.mLogger.setLongOption(21, mediaPlayer.getLongOption(171, -1L));
                this.mLogger.setLongOption(56, mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RATE, -1L));
                this.mLogger.setLongOption(82, mediaPlayer.getLongOption(850, -1L));
                this.mLogger.setLongOption(84, mediaPlayer.getLongOption(851, -1L));
                this.mLogger.setLongOption(85, mediaPlayer.getLongOption(852, -1L));
                int intOption = mediaPlayer.getIntOption(62, -1);
                int intOption2 = mediaPlayer.getIntOption(61, -1);
                if (intOption == 0) {
                    this.mLogger.setIntOption(12, 1);
                } else {
                    this.mLogger.setIntOption(12, 0);
                }
                if (intOption2 == 0) {
                    this.mLogger.setIntOption(13, 1);
                } else {
                    this.mLogger.setIntOption(13, 0);
                }
                this.mLogger.setIntOption(89, mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_TRC, -1));
                _updateLogTime();
                HashMap map = new HashMap();
                map.put("abrv", this.mAbrVer);
                ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
                if (iSpeedPredictor != null) {
                    this.mNetVer = iSpeedPredictor.getVersion();
                }
                map.put("netv", this.mNetVer);
                map.put("used", Integer.valueOf(this.mABRUsed ? 1 : 0));
                map.put("pcnt", Integer.valueOf(mediaPlayer.getIntOption(179, 0)));
                map.put("scnt", Integer.valueOf(mediaPlayer.getIntOption(173, 0)));
                map.put("apbr", Integer.valueOf(mediaPlayer.getIntOption(174, 0)));
                map.put("apsp", Float.valueOf(mediaPlayer.getFloatOption(175, 0.0f)));
                map.put("adbr", Integer.valueOf(mediaPlayer.getIntOption(610, 0)));
                TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
                map.put("npad", Float.valueOf(tTTestSpeedListener == null ? 0.0f : tTTestSpeedListener.mAverageDownloadSpeed));
                TTTestSpeedListener tTTestSpeedListener2 = this.mTTSpeedListener;
                map.put("npap", Float.valueOf(tTTestSpeedListener2 == null ? 0.0f : tTTestSpeedListener2.mAveragePredictSpeed));
                map.put("adob", Integer.valueOf(mediaPlayer.getIntOption(615, 0)));
                map.put("aplb", Integer.valueOf(mediaPlayer.getIntOption(614, 0)));
                map.put("avbl", Float.valueOf(mediaPlayer.getFloatOption(616, 0.0f)));
                map.put("iast", Integer.valueOf(this.mStandAlongAbrStartUp));
                map.put("acsm", Integer.valueOf(this.mStartupSwitchCSModel));
                map.put("stbr", Long.valueOf(this.mStartUpBitrate));
                map.put("uebr", Long.valueOf(this.mUserExpectedBitrate));
                map.put("stre", this.mStartUpResolution);
                map.put("dgbt", Long.valueOf(this.mDowngradeBitrate));
                this.mLogger.setAbrInfo(map);
                if (this.mABRUsed || this.mStandAlongAbrStartUp > 0 || getConfigInt(583, this.mGearStrategyEnabled) > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("adtp", Integer.valueOf(TTVideoEngine.sABRAlgorithmType));
                    map2.put("sptp", Integer.valueOf(TTVideoEngine.sNetSpeedAbrPredictType));
                    map2.put("astp", Integer.valueOf(this.mStartupModel));
                    map2.put("mcbr", Long.valueOf(this.mMaxCacheBitrate));
                    map2.put("stsp", Float.valueOf(this.mAbrStartUpSpeed));
                    map2.put("spsp", Float.valueOf(this.mAbrStartUpPredictSpeed));
                    map2.put("sasp", Float.valueOf(this.mAbrStartUpAverageSpeed));
                    map2.put("stfs", Long.valueOf(this.mAbrStartupBitrateBeforeFitScreen));
                    map2.put("suqs", Float.valueOf(this.mAbrUserQualitySensitivity));
                    map2.put("suef", Integer.valueOf(this.mAbrUserEnterFullScreen));
                    map2.put("srif", this.mAbrSrInfo);
                    map2.put("stif", this.mAbrStartupInfo);
                    IABRModule iABRModule = this.mABRModule;
                    if (iABRModule != null) {
                        map2.put("abif", iABRModule.getStringOption(81, ""));
                    }
                    ArrayList arrayList = new ArrayList();
                    IVideoModel iVideoModel = this.mVideoModel;
                    if (iVideoModel != null) {
                        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
                        if (videoInfoList == null) {
                            videoInfoList = Collections.emptyList();
                        }
                        for (VideoInfo videoInfo : videoInfoList) {
                            if (videoInfo != null) {
                                HashMap map3 = new HashMap();
                                map3.put("br", Integer.valueOf(videoInfo.getValueInt(3)));
                                String valueStr = videoInfo.getValueStr(32);
                                if (TextUtils.isEmpty(valueStr)) {
                                    map3.put("def", _resolutionToString(videoInfo.getResolution()));
                                } else {
                                    map3.put("def", valueStr);
                                }
                                arrayList.add(map3);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        map2.put("brs", arrayList.toArray());
                    }
                    this.mLogger.setAbrGeneralInfo(map2);
                }
            }
            this.mLogger.setIntOption(11, this.mRadioModeEnable);
            this.mLogger.setIntOption(79, isplaybackUsedSR() ? 1 : 0);
            this.mLogger.setIntOption(80, this.mReadCacheMode);
            this.mLogger.setIntOption(81, this.mAutoRangeOffset);
            this.mLogger.setIntOption(133, this.mEnableSRStrategy ? 1 : 0);
            SRStrategy sRStrategy = this.mSRStrategy;
            sRStrategy.setStrategyInfo("ss", Integer.valueOf(sRStrategy.getSRStatus()));
            this.mSRStrategy.setStrategyInfo(SRStrategy.KEY_ENABLE_SR_STRATEGY, Integer.valueOf(this.mEnableSRStrategy ? 1 : 0));
            this.mSRStrategy.setStrategyInfo(SRStrategy.KEY_ENABLE_ABR_SR, Integer.valueOf(getConfigInt(571, this.mABRWithSR)));
            SRStrategy sRStrategy2 = this.mSRStrategy;
            Resolution resolution = this.currentResolution;
            sRStrategy2.setStrategyInfo(SRStrategy.KEY_CURRENT_RESOLUTION, Integer.valueOf(resolution != null ? resolution.getIndex() : -1));
            SRStrategy sRStrategy3 = this.mSRStrategy;
            String str = this.mCurrentQualityDesc;
            if (str == null) {
                str = "";
            }
            sRStrategy3.setStrategyInfo(SRStrategy.KEY_CURRENT_QUALITY_DESC, str);
            SRStrategy sRStrategy4 = this.mSRStrategy;
            Resolution resolution2 = this.mResolutionBeforeDowngrade;
            sRStrategy4.setStrategyInfo(SRStrategy.KEY_ORIGIN_RESOLUTION, Integer.valueOf(resolution2 != null ? resolution2.getIndex() : -1));
            SRStrategy sRStrategy5 = this.mSRStrategy;
            String str2 = this.mQualityDescBeforeDowngrade;
            sRStrategy5.setStrategyInfo(SRStrategy.KEY_ORIGIN_QUALITY_DESC, str2 != null ? str2 : "");
            this.mLogger.setSRStrategyInfo(this.mSRStrategy);
            this.mLogger.setGearStrategyEvent(this.mGearStrategyEvent);
            this.mSourceRefreshStrategy.recordLog();
        }
        _updateEffectLog();
    }

    private void _updateTextureState(int i7) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(1, i7);
        }
    }

    private void _updateVU() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, IpInfo> entry : this.urlIPMap.entrySet()) {
            String key = entry.getKey();
            IpInfo value = entry.getValue();
            if (key != null && value != null) {
                HashMap mapQ = N.q("url", key);
                mapQ.put(DNSParser.DNS_RESULT_IP, value.ip);
                mapQ.put("dns", value.dns);
                mapQ.put("dns_cache_open", Integer.valueOf(value.isDNSCacheOpen));
                mapQ.put("server_dns_open", Integer.valueOf(value.isServerDNSOpen));
                mapQ.put("url_desc", value.urlDesc);
                if (this.mIsDirectURL && !TextUtils.isEmpty(this.mGroupID)) {
                    mapQ.put("gid", this.mGroupID);
                }
                arrayList.add(mapQ);
            }
        }
        if (this.mIsDirectURL) {
            return;
        }
        this.mLogger.setVUArray(arrayList);
    }

    private boolean _usePlayerDNS(boolean z3) {
        IVideoEventLogger iVideoEventLogger;
        int configInt = getConfigInt(110, this.mIsUsePlayerDNS);
        if ((configInt == 1 || z3) && (iVideoEventLogger = this.mLogger) != null) {
            iVideoEventLogger.setStringOption(86, IVideoEventLogger.LOGGER_DNS_TYPE_LOCAL);
        }
        if (configInt == 1) {
            return true;
        }
        if (configInt == 0) {
            return false;
        }
        return z3;
    }

    private boolean _validateVideo() {
        if (this.mPlayAPIVersion >= 2) {
            return true;
        }
        try {
            String videoRefStr = this.mVideoModel.getVideoRefStr(105);
            if ((TextUtils.isEmpty(videoRefStr) || "0".equals(videoRefStr) || isOSPlayer()) ? false : !this.mVideoID.equals(_getCommentInfo().get("vid"))) {
                this.mLogger.validateVideoMetaInfoFail(new Error(Error.VideoOwnPlayer, Error.VideoValiateFail, "header meta validate failed"));
            }
        } catch (NullPointerException unused) {
            TTVideoEngineLog.e(logcatTag(), "fetcher video model null");
        }
        return true;
    }

    private void _videoBitrateChanged(int i7) {
        Resolution resolution = Resolution.Undefine;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null && iVideoModel.hasData()) {
            Resolution[] allResolutions = Resolution.getAllResolutions();
            int i9 = 0;
            while (true) {
                if (i9 < allResolutions.length) {
                    VideoInfo videoInfo = this.mVideoModel.getVideoInfo(allResolutions[i9], VideoRef.TYPE_VIDEO, (Map<Integer, String>) null);
                    if (videoInfo != null && videoInfo.getValueInt(3) == i7) {
                        resolution = allResolutions[i9];
                        this.lastResolution = this.currentResolution;
                        this.currentBitrate = i7;
                        this.currentResolution = resolution;
                        this.mCurrentQualityDesc = videoInfo.getValueStr(32);
                        _logFirstResolution(this.currentResolution);
                        this.mLogger.configResolution(_resolutionToString(this.currentResolution), _resolutionToString(this.lastResolution));
                        this.mLogger.setCurrentQualityDesc(this.mCurrentQualityDesc);
                        break;
                    }
                    i9++;
                } else {
                    break;
                }
            }
        }
        String strLogcatTag = logcatTag();
        StringBuilder sbQ = AbstractC3879d.q(i7, "video bitrate changed:", ", resoluton:");
        sbQ.append(resolution.toString(VideoRef.TYPE_VIDEO));
        TTVideoEngineLog.i(strLogcatTag, sbQ.toString());
        if (this.mPlaybackState == 2 && this.mSeamSwitchingResolution) {
            this.mSeamSwitchingResolution = false;
            changeResolutionSwitchingState(false);
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.switchResolutionEnd(true);
            }
        } else {
            if (this.mResolutionSwitching) {
                this.mLogger.switchResolutionEnd(false);
            }
            changeResolutionSwitchingState(false);
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(417, i7, 0, resolution);
        } else {
            this.mListenerCompact.onVideoStreamBitrateChanged(resolution, i7);
        }
        if (this.mEnableABR == 1 || this.mEnableHlsABR == 1) {
            this.mLogger.abrEventEnd(i7);
        }
    }

    private VideoInfo _videoInfoForResolution(Resolution resolution, int i7, Map<Integer, String> map) {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null || !iVideoModel.hasData()) {
            return null;
        }
        VideoInfo videoInfo = this.mVideoModel.getVideoInfo(resolution, i7, map, true);
        if (videoInfo != null) {
            int videoRefInt = this.mVideoModel.getVideoRefInt(7);
            if (videoRefInt == VideoRef.TYPE_AUDIO && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                this.currentResolution = videoInfo.getResolution();
                this.mCurrentQualityDesc = videoInfo.getValueStr(32);
            } else if (videoRefInt == VideoRef.TYPE_VIDEO && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                this.currentResolution = videoInfo.getResolution();
                this.mCurrentQualityDesc = videoInfo.getValueStr(32);
            }
            this.mLogger.setCurrentQualityDesc(this.mCurrentQualityDesc);
            this.mLogger.configResolution(_resolutionToString(this.currentResolution), "");
        }
        return videoInfo;
    }

    private void _videoRenderStartNotify() {
        MediaPlayer mediaPlayer;
        PlayerEventSimpleListener playerEventSimpleListener;
        if (getConfigInt(664, this.mEnableDebugUINotify) == 0 || (mediaPlayer = this.mMediaPlayer) == null || (playerEventSimpleListener = this.mPlayerEventListener) == null) {
            return;
        }
        playerEventSimpleListener.onVideoRenderOpened(mediaPlayer.getIntOption(139, -1), this.mMediaPlayer.getLongOption(155, -1L), this.mMediaPlayer.getLongOption(162, -1L));
    }

    public static /* synthetic */ int access$308(TTVideoEngineImpl tTVideoEngineImpl) {
        int i7 = tTVideoEngineImpl.mFrameCount;
        tTVideoEngineImpl.mFrameCount = i7 + 1;
        return i7;
    }

    private String[] addMdlFlag(String[] strArr, String str) {
        if (getConfigInt(302, this.mForbidP2P) == 0) {
            return strArr;
        }
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (!TextUtils.isEmpty(strArr[i7])) {
                strArr[i7] = TTHelper.appendQueryString(strArr[i7], "p2p=0");
            }
        }
        return strArr;
    }

    private void changeResolutionSwitchingState(boolean z3) {
        if (z3) {
            this.mResolutionSwitching = true;
            this.mResolutionSwitchingStartTime = SystemClock.currentThreadTimeMillis();
        } else {
            this.mResolutionSwitching = false;
            this.mResolutionSwitchingStartTime = 0L;
        }
    }

    private int clearByErrcode(Error error, boolean z3) {
        switch (error.code) {
            case Error.AVErrorInvalidData /* -1094995529 */:
            case MediaPlayer.MEDIA_PLAYER_INVALID_INPUT_DATA_ERROR /* -499985 */:
            case MediaPlayer.MEDIA_PLAYER_AUDIO_DECODER_WRITE_ERROR /* -499978 */:
            case MediaPlayer.MEDIA_PLAYER_VIDEO_DECODER_WRITE_ERROR /* -499977 */:
                if (getConfigInt(603, this.mEnableClearMDLCache) > 0) {
                    clearMdlCache();
                }
                return 11;
            case MediaPlayer.MEDIA_PLAYER_HIJACK_VID_ERROR /* -499972 */:
            case MediaPlayer.MEDIA_PLAYER_HIJACK_MEDIA_TYPE_ERROR /* -499970 */:
                return clearHijackIpCacheByErrcode(error, z3);
            default:
                return 11;
        }
    }

    private int clearHijackIpCacheByErrcode(Error error, boolean z3) {
        IVideoModel iVideoModel;
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_HIJACK_RETRY, this.mHijackRetry ? 1 : 0) != 1) {
            _notifyError(error);
            return 10;
        }
        this.mLogger.setHijackCode(error.code);
        int configInt = getConfigInt(424, this.mHijackRetryMainDNSType);
        int configInt2 = getConfigInt(425, this.mHijackRetryBackupDNSType);
        TTVideoEngine.setDNSType(configInt, configInt2);
        TTVideoEngine.removeCacheFile(this.mVideoModel);
        DataLoaderHelper.getDataLoader().clearNetinfoCache();
        DataLoaderHelper.getDataLoader().setIntValue(90, configInt);
        DataLoaderHelper.getDataLoader().setIntValue(91, configInt2);
        if (this.mHijackRetryCount != 0 || z3 || (iVideoModel = this.mVideoModel) == null || !iVideoModel.getVideoRefBool(106)) {
            this.mHijackRetryCount = 0;
            _notifyError(error);
            return 10;
        }
        this.mHijackRetryCount++;
        this.mRetryEnableHttps = true;
        return 2;
    }

    private int clearMdlCache() {
        for (String str : this.mFileHashs) {
            TTVideoEngineLog.i(logcatTag(), "clear mdl cache by filekey: " + str);
            TTVideoEngine.forceRemoveCacheFile(str);
        }
        return 0;
    }

    private void createDefaultCacheFileDirectory() {
        if (mCreatCacheFileLock.tryLock()) {
            try {
                if (!mIsFirstOpenEngine) {
                    mCreatCacheFileLock.unlock();
                    return;
                }
                mIsFirstOpenEngine = false;
                String defaultCacheFileDirPath = getDefaultCacheFileDirPath();
                File file = new File(defaultCacheFileDirPath);
                if (!file.exists()) {
                    file.mkdirs();
                } else if (file.list() != null) {
                    File file2 = new File(defaultCacheFileDirPath + "tem");
                    file.renameTo(file2);
                    file.mkdirs();
                    EngineThreadPool.addExecuteTask(new RecursionDeleteFileRunnable(file2));
                }
                EngineThreadPool.addExecuteTask(new DeleteBeforeDirFileRunnable(this.mContext.getApplicationContext()));
            } catch (Throwable unused) {
            }
            mCreatCacheFileLock.unlock();
        }
    }

    private boolean deleteCacheFile() {
        String filePath = getFilePath();
        if (filePath == null || filePath.length() == 0) {
            return true;
        }
        File file = new File(filePath);
        try {
            if (file.isFile()) {
                return file.delete();
            }
            return false;
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doForceDraw() {
        TTVideoEngineLog.d(logcatTag(), "forceDraw " + this.mTextureSurface);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(25, 1);
        }
    }

    private boolean doOpenSR(int i7, int i9) {
        String strLogcatTag = logcatTag();
        StringBuilder sbS = AbstractC3879d.s("[SRLog]doOpenSR open=", i7, " reason=", i9, " mTextureSurface=");
        sbS.append(this.mTextureSurface);
        sbS.append(" mHasFirstFrameShown=");
        sbS.append(this.mHasFirstFrameShown);
        TTVideoEngineLog.i(strLogcatTag, sbS.toString());
        this.mTextureSrOpen = i7;
        if (i7 == 0) {
            this.mSRNotUseReason = i9;
        }
        VideoSurface videoSurface = this.mTextureSurface;
        boolean z3 = false;
        if (videoSurface == null) {
            return false;
        }
        try {
            if (1 == i7 && !this.mHasFirstFrameShown) {
                return false;
            }
            videoSurface.setSuperResolutionMode(i7);
            z3 = true;
            return true;
        } catch (Exception e2) {
            TTVideoEngineLog.i(logcatTag(), "[SRLog]doOpenSR catch exception e=" + e2);
            return z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doSetDisplayMode, reason: merged with bridge method [inline-methods] */
    public void lambda$setDisplayMode$0(View view, int i7) {
        com.mbridge.msdk.video.bt.component.e.p(i7, "setDisplayMode ", logcatTag());
        _doSetIntOption(4, i7);
        DisplayMode displayMode = this.mDisplayMode;
        if (displayMode != null) {
            displayMode.setDisplayView(view);
            displayMode.setDisplayMode(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetMirrorHorizontal(boolean z3) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        this.mIsMirrorHorizontal = z3;
        videoSurface.setIntOption(30, z3 ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetMirrorVertical(boolean z3) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        this.mIsMirrorVertical = z3;
        videoSurface.setIntOption(31, z3 ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetPlayAuthToken(String str) {
        String strOptString;
        String strBase64Decode = TTHelper.base64Decode(str);
        if (TextUtils.isEmpty(strBase64Decode)) {
            strOptString = "";
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strBase64Decode);
                String strOptString2 = jSONObject.optString("GetPlayInfoToken");
                this.mAuthorization = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    this.mAuthorization = strBase64Decode;
                }
                strOptString = jSONObject.optString("TokenVersion");
            } catch (JSONException e2) {
                e2.printStackTrace();
                this.mAuthorization = strBase64Decode;
                strOptString = "";
            }
        }
        if (TextUtils.isEmpty(strOptString) || !strOptString.equals("V2")) {
            this.mPlayAPIVersion = 2;
        } else {
            this.mPlayAPIVersion = 4;
        }
        com.mbridge.msdk.video.bt.component.e.B(com.mbridge.msdk.video.bt.component.e.k("setPlayAuthToken ", str, " version = "), this.mPlayAPIVersion, logcatTag());
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayAPIVersion(this.mPlayAPIVersion, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetRotation(int i7) {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        if (i7 != 0 && i7 != 90 && i7 != 180 && i7 != 270) {
            i7 = 0;
        }
        this.mRotation = i7;
        videoSurface.setIntOption(29, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSetStrategySource(StrategySource strategySource) {
        _ShutdownOldSource();
        try {
            this.mCodecStrategyAdapter.setStrategySource(strategySource);
        } catch (EngineException e2) {
            e2.printStackTrace();
        }
    }

    private void fallbackOSPlayer() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() != 0) {
            this.mMediaPlayer.releaseAsync();
            this.mMediaPlayer = null;
        }
        MediaPlayer mediaPlayer2 = this.mAsyncPlayer;
        if (mediaPlayer2 != null && mediaPlayer2.getPlayerType() != 0) {
            this.mAsyncPlayer.releaseAsync();
            this.mAsyncPlayer = null;
        }
        TTVideoEngineLog.d(logcatTag(), "license invalid fallback to os player");
        this.mPlayerType = 2;
    }

    private void fetchSmartUrlInfo() {
        this.mState = 1;
        this.mIsFetchingInfo = true;
        TTVideoEngineLog.d(logcatTag(), "start to fetch smart url info.");
        _resetUrlIndexMap();
        CodecStrategyAdapter codecStrategyAdapter = this.mCodecStrategyAdapter;
        if (codecStrategyAdapter != null) {
            codecStrategyAdapter.fetchSmartUrlInfo(new SmartUrlInfoCallback(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchedVideoInfo(IVideoModel iVideoModel) {
        VideoInfo videoInfo;
        if (iVideoModel == null || (videoInfo = iVideoModel.getVideoInfo(this.currentResolution, (Map<Integer, String>) null)) == null) {
            return;
        }
        setDisplayVideoSize(videoInfo.getValueInt(1), videoInfo.getValueInt(2));
    }

    private static HashMap<String, Object> generateCrosstalkMap(String str, String str2, int i7, String str3) {
        HashMap<String, Object> map = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            map.put(ITTVideoEngineEventSource.KEY_TAG, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(ITTVideoEngineEventSource.KEY_SUBTAG, str2);
        }
        map.put("islive", Integer.valueOf(i7));
        if (!TextUtils.isEmpty(str3)) {
            map.put("enginehash", str3);
        }
        return map;
    }

    private static String generateCrosstalkStr(Map map) {
        try {
            return new JSONObject(map).toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private int getBufferStartAction() {
        boolean z3 = this.mSeeking;
        if (z3 && this.mResolutionSwitching) {
            return this.mSeekingStartTime > this.mResolutionSwitchingStartTime ? 1 : 2;
        }
        if (z3) {
            return 1;
        }
        return this.mResolutionSwitching ? 2 : 0;
    }

    private String getDefaultCacheFileDirPath() {
        String appFilesPath = TTHelper.getAppFilesPath(this.mContext);
        if (appFilesPath != null) {
            return com.mbridge.msdk.video.bt.component.e.i(AbstractC4428f.b(appFilesPath), File.separator, "mediattmp");
        }
        return null;
    }

    private String getFilePath() {
        if (this.mIsLocal || this.mIsPlayItem || this.mIsPreloaderItem || !this.mIsDirectURL) {
            return null;
        }
        return this.mFileKey;
    }

    private String getMediaFileKey() {
        String valueStr;
        String valueStr2;
        String valueStr3;
        long valueLong;
        if (!this.mIsLocal && !this.mIsPlayItem && !this.mIsPreloaderItem) {
            if (this.mIsDirectURL) {
                return this.mFileKey;
            }
            if (this.mVideoModel == null) {
                return null;
            }
            VideoInfo videoInfo = this.currentVideoInfo;
            if (videoInfo != null) {
                valueStr = videoInfo.getValueStr(26);
                valueLong = this.currentVideoInfo.getValueLong(12);
                valueStr2 = this.currentVideoInfo.getValueStr(5);
                valueStr3 = this.currentVideoInfo.getValueStr(15);
            } else {
                valueStr = null;
                valueStr2 = null;
                valueStr3 = null;
                valueLong = 0;
            }
            if (!TextUtils.isEmpty(valueStr) && !TextUtils.isEmpty(valueStr2) && !TextUtils.isEmpty(valueStr3) && valueLong != 0) {
                return !TextUtils.isEmpty(valueStr2) ? String.format("%s_%s_%s_%d_%s", this.mVideoID, valueStr, valueStr3, Long.valueOf(valueLong), TTHelper.customBase64Encode(valueStr2)) : String.format("%s_%s_%s_%d", this.mVideoID, valueStr, valueStr3, Long.valueOf(valueLong));
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initEngine(Context context, int i7, Map map) {
        super.initEngine(context, i7);
        this.mOutputLog = TTVideoEngine.getPlayerOutputLog();
        this.mFirstURL = true;
        this.mFirstIP = true;
        this.mFirstHost = true;
        this.mUseFallbackAPI = true;
        this.currentResolution = Resolution.Standard;
        this.expectedResolution = Resolution.Auto;
        this.urlIndexMap = new HashMap();
        this.dashVideoUrlMap = new HashMap();
        this.dashAudioUrlMap = new HashMap();
        _resetUrlIndexMap();
        this.urlIPMap = new HashMap();
        this.mHeaders = new ConcurrentHashMap();
        this.mTextureFirstFrame = false;
        this.mPlayerFirstFrame = false;
        this.mSendEngineMsgTimeout = 500L;
        int i9 = TTVideoEngine.sUseConfigCenter;
        this.mConfigCenterVersion = i9;
        if (i9 > 0) {
            this.mEngineConfig = new EngineConfig(TTVideoEngine.sConfigCenterCheckDiff > 0, new ConcurrentHashMap());
            this.mPlayerConfigExecutor = new PlayerConfigExecutor(this.mConfigCenterVersion > 1);
            com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("ConfigCenter is used, cc Version:"), this.mConfigCenterVersion, logcatTag());
        } else {
            this.mEngineConfig = IEngineConfig.EMPTY;
            this.mPlayerConfigExecutor = PlayerConfigExecutor.EMPTY;
        }
        this.mDataLoaderEnable = EngineGlobalConfig.getInstance().isOnlyUseMediaLoader() ? 1 : 0;
        this.mEngineConfig.setIntOption(160, EngineGlobalConfig.getInstance().isOnlyUseMediaLoader() ? 1 : 0);
        TTVideoEngineLog.d(logcatTag(), "DataLoaderEnable is: " + getConfigInt(160, this.mDataLoaderEnable));
        if (i7 == 3) {
            TTVideoEngine.setForceUseLitePlayer(true);
        }
        this.mListenerCompact = new ListenerCompact();
        this.mHeadsetMonitor = HeadsetStateMonitor.getInstance(context);
        this.mLogger = new VideoEventLoggerV2(context, new MyLoggerDataSource(this), this.mHeadsetMonitor);
        TTVideoEngineMonitor tTVideoEngineMonitor = TTVideoEngineMonitor.getInstance(context);
        this.mEngineStateMonitor = tTVideoEngineMonitor;
        if (tTVideoEngineMonitor != null) {
            tTVideoEngineMonitor.startObserve(hashCode(), this.mEngineWrapper);
        }
        this.mLogger.setUploadLogEnabled(true);
        this.mLogger.configResolution(_resolutionToString(this.currentResolution), "");
        this.mLogger.setIntOption(132, hashCode());
        if (!EngineGlobalConfig.getInstance().isOnlyUseMediaLoader()) {
            createDefaultCacheFileDirectory();
        }
        this.mPlayDuration = new PlayDurationManager(this.mHeadsetMonitor);
        if (!TimeService.isUpdated()) {
            TimeService.updateTimeFromNTP(this.mContext);
        }
        EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorRegister(this.mEngineWrapper, this.mSerial));
        this.mLooperThread = new TTVideoEngineLooperThread2(this);
        this.mEnableLooperThread = SettingsHelper.helper().getVodInt(Module.VodKey.EngineEnableLooper_Int, 0) != 0;
        HandlerThread handlerThread = null;
        Looper looper = (map == null || !map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_CALLBACK_LOOPER)) ? null : (Looper) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_CALLBACK_LOOPER);
        if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_ENABLE_LOOPER)) {
            this.mEnableLooperThread = ((Boolean) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_ENABLE_LOOPER)).booleanValue();
        }
        if (StrategyManager.instance().enableEngineLooper()) {
            this.mEnableLooperThread = true;
        }
        if (this.mEnableLooperThread) {
            if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD)) {
                handlerThread = (HandlerThread) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD);
            }
            if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD_NOT_ALLOW_DESTROY)) {
                this.mLooperThread.setIntValue(0, ((Integer) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD_NOT_ALLOW_DESTROY)).intValue());
            }
            this.mLooperThread.start(handlerThread, looper);
        }
        this.mDisplayMode = new DisplayMode();
        StrategyManager.instance().engineCreate(this);
        VideoEventManager.instance.setContext(context);
        initMDLFetcher(context);
        this.mEngineHash = String.valueOf(hashCode());
        this.mCodecStrategyAdapter = new CodecStrategyAdapter(this);
        this.mSourceRefreshStrategy = new TTVideoEngineSourceRefreshStrategy(this.mEngineHash, this.mEngineWrapper);
        this.mOptionHolder = new OptionHolder();
        EngineInstanceHolder.getInstance().add(this.mEngineWrapper);
        com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("initEngine, engine hash:"), this.mEngineHash, logcatTag());
    }

    private void initMDLFetcher(Context context) {
    }

    private void initSr(VideoSurface videoSurface) {
        com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("initSr,mTextureAlgType:"), this.mTextureAlgType, logcatTag());
        if (this.mTextureAlgType == -1 || videoSurface == null) {
            return;
        }
        Bundle bundle = this.mLensBundle != null ? new Bundle(this.mLensBundle) : new Bundle();
        bundle.putInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE, 5);
        bundle.putInt(TextureRenderKeys.KEY_IS_ACTION, 21);
        bundle.putInt(TextureRenderKeys.KEY_SR_ALG_TYPE, this.mTextureAlgType);
        bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_WIDTH, this.mMaxTextureWidth);
        bundle.putInt(TextureRenderKeys.KEY_SR_ALG_MAX_SIZE_HEIGHT, this.mMaxTextureHeight);
        bundle.putInt(TextureRenderKeys.KEY_IS_ENABLE_BMF, EngineGlobalConfig.getInstance().getEnableBmf());
        bundle.putInt(TextureRenderKeys.KEY_SR_BMF_BACKEND, this.mSrBackend);
        bundle.putInt(TextureRenderKeys.KEY_BMF_SCALE_TYPE, this.mSrScaleType);
        bundle.putInt("pool_size", this.mSrPoolSize);
        bundle.putString(TextureRenderKeys.KEY_KERNEL_BIN_PATH, this.mTextureSRBinPath);
        bundle.putString(TextureRenderKeys.KEY_OCL_MODLE_NAME, this.mTextureSROclModuleName);
        bundle.putString(TextureRenderKeys.KEY_DSP_MODLE_NAME, this.mTextureSRDspModuleName);
        bundle.putString(TextureRenderKeys.KEY_MODULE_NAME, FeatureManager.getModuleName());
        bundle.putString(TextureRenderKeys.KEY_BMF_PROGRAM_CACHE_DIR, this.mProgramCacheDir);
        bundle.putInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT, this.mUseBmfComponent);
        bundle.putString(TextureRenderKeys.KEY_SR_LIB_PATH, this.mSRLibPath);
        bundle.putInt(TextureRenderKeys.KEY_IS_USE_BMF_DIRECTINVOKE, this.mUseBmfDirectInvoke);
        bundle.putBundle(TextureRenderKeys.KEY_IS_EFFECT_INIT_CONFIG_BUNDLE, this.mBmfInitConfigBundle);
        bundle.putBundle(TextureRenderKeys.KEY_IS_PROCESS_CONFIG_BUNDLE, this.mBmfSrProcessParam);
        videoSurface.setEffect(bundle);
    }

    private VideoSurface initTextureRender(boolean z3) {
        TTVideoEngineLog.i(logcatTag(), "use sr tex = " + z3);
        TextureRenderManager textureRenderManager = this.mTextureRenderer;
        if (textureRenderManager == null) {
            return null;
        }
        int i7 = getConfigInt(650, this.mOverlayMode) != 0 ? 4 : 0;
        EffectConfig effectConfig = new EffectConfig();
        effectConfig.setEffectOpen(5, z3 ? 1 : 0);
        if (this.mTRSrategy.isInitForEffect(1)) {
            effectConfig.setEffectOpen(1, 1);
        }
        effectConfig.setEGLBitDepth(TTVideoEngineConfig.setEGLBitDepth);
        VideoSurface videoSurfaceGenAvaiableSurface = textureRenderManager.genAvaiableSurface(effectConfig, i7);
        if (videoSurfaceGenAvaiableSurface != null) {
            if (z3) {
                initSr(videoSurfaceGenAvaiableSurface);
            }
            this.mTRSrategy.didInitTextureRender(videoSurfaceGenAvaiableSurface);
            videoSurfaceGenAvaiableSurface.setIntOption(26, this.mLayoutType);
        }
        return videoSurfaceGenAvaiableSurface;
    }

    private boolean isPcdnNeedPlayInfo() {
        return EngineGlobalConfig.getInstance().getPcdnAuto() == 1 ? this.mEnableSetPlayInfoToP2P == 1 : this.mP2PCDNType > 0;
    }

    private boolean isPlayerSupportSeekMode() {
        return isPlayerType(0) || isPlayerType(1) || isPlayerType(3) || isPlayerType(4);
    }

    private boolean isSupportBash(int i7) {
        return ((getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_SEGMENT_FORMAT_FLAG, this.mSegmentFormatFlag) >> i7) & 1) == 1;
    }

    private boolean isSupportFileCache(String str, IVideoModel iVideoModel) {
        if (iVideoModel != null && (iVideoModel.hasFormat(IVideoModel.Format.DASH) || iVideoModel.getSource() == IVideoModel.Source.LIVE)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return (FormatProvider.FormatProviderHolder.isM3u8(str) || FormatProvider.FormatProviderHolder.isMpd(str)) ? false : true;
    }

    private boolean isSupportHLSSeamlessSwitch(IVideoModel iVideoModel) {
        if (iVideoModel != null && iVideoModel.hasFormat(IVideoModel.Format.HLS)) {
            return iVideoModel.isSupportHLSSeamlessSwitch();
        }
        return false;
    }

    private static boolean isSupportSeamlessSwitch(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith(BASH_PREFIX_NAME) || lowerCase.startsWith(HLS_MEM_PREFIX_NAME) || FormatProvider.FormatProviderHolder.isM3u8(str) || FormatProvider.FormatProviderHolder.isMpd(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$_fetchVideoInfo$6() {
        _parseIPAddress(this.mVideoModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$_playInternal$7(Looper looper) {
        setupTextureRender();
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(logcatTag(), "[SRLog]setupTextureRender in child thread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$_playInternal2$8(Looper looper) {
        setupTextureRender();
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setLooper(looper);
        }
        TTVideoEngineLog.d(logcatTag(), "[SRLog]setupTextureRender in child thread");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$_renderStart$10(int i7) {
        TestNetSpeedListener testNetSpeedListener;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            long longOption = mediaPlayer.getLongOption(63, 0L);
            if (longOption >= 0 && (testNetSpeedListener = this.mTestNetSpeedListener) != null) {
                testNetSpeedListener.onSpeedReceive(longOption);
            }
            int i9 = this.mTestNetSpeed;
            if ((i9 == 1 || (i9 == 0 && longOption < 0)) && i7 > 0) {
                this.mTestNetSpeedHandler.postDelayed(this.mTestNetSpeedRunable, i7);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$_renderStart$9(boolean z3) {
        this.mTRSrategy.setIsInitForEffect(1, z3);
        VideoSurface videoSurfaceInitTextureRender = initTextureRender(true);
        if (videoSurfaceInitTextureRender != null) {
            videoSurfaceInitTextureRender.release();
        }
        this.mAsyncInitSR = false;
        this.mAsyncInitEffect = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveEvent$5() {
        int i7 = this.mState;
        if (i7 != 0 && i7 != 4 && i7 != 5) {
            _updateLogger();
            this.mLogger.addWatchedDuration(this.mPlayDuration.getPlayedDuration());
            this.mLogger.saveEvent();
        } else {
            TTVideoEngineLog.e(logcatTag(), "invalid state: " + this.mState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSubDesInfoModel$3(SubDesInfoModelProvider subDesInfoModelProvider) {
        this.mSubDesInfoModel = subDesInfoModelProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupTextureRender$1(int i7) {
        this.mTextureRenderError = i7;
        if (getConfigInt(1504, this.mEnableNotifyRenderException) > 0) {
            Error error = new Error(Error.TextureRender, Error.RenderException, i7);
            if (this.mLooperThread.checkSendMainLooper()) {
                this.mLooperThread.postMainLooperMessage(409, 0, 0, error);
            } else {
                this.mListenerCompact.onError(error);
            }
        }
        if (i7 == 1 || i7 == 2) {
            this.mSRStrategy.onSRStatus(2, i7 == 1 ? Error.InitFail : Error.ExecuteFail);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$setupTextureRender$2(VideoSurface videoSurface, Surface surface) {
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            return listenerCompact.onSetSurface(this.mEngineWrapper, videoSurface, surface);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$snapshot$d0aa4498$1(SnapshotListener snapshotListener, ByteBuffer byteBuffer, int i7, int i9) {
        if (byteBuffer == null) {
            snapshotListener.onSnapShot(null, 0, 0);
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i9, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBuffer);
            snapshotListener.onSnapShot(bitmapCreateBitmap, i7, i9);
        }
        return 0;
    }

    private void loggerSetMdlInitializeState() {
        int mdlInitializeState = DataLoaderHelper.getDataLoader().getMdlInitializeState();
        if (mdlInitializeState == IVideoEventLogger.MdlInitializeState.InitializeError.ordinal()) {
            this.mLogger.setStringOption(176, DataLoaderHelper.getDataLoader().getMdlInitializeErrorString());
        }
        this.mLogger.setIntOption(175, mdlInitializeState);
    }

    private void mdlFetcherRemove() {
        FetcherMaker.remove(this.mVideoID);
        try {
            FetcherMakerNew.removeListener(this.mMDLFetcherListener);
        } catch (Throwable th) {
            TTVideoEngineLog.i(logcatTag(), "fetcherMakerNew exception " + th);
        }
        this.mMDLFetcherListener = null;
    }

    private void mdlFetcherStore() {
        FetcherMaker.store(this.mVideoID, this.mKeyseed, this.mFallbackAPI, this.mVideoModelVersion);
        if (this.mMDLFetcherListener == null) {
            this.mMDLFetcherListener = new EngineMDLFetcherListener(this.mEngineWrapper);
        }
        try {
            FetcherMakerNew.storeListener(this.mMDLFetcherListener);
        } catch (Throwable th) {
            TTVideoEngineLog.i(logcatTag(), "fetcherMakerNew exception " + th);
        }
    }

    private String produceUserAgentString() {
        int i7 = BaseAppInfo.mAppID;
        String traceID = this.mLogger.getTraceID();
        if (TextUtils.isEmpty(traceID)) {
            traceID = "null";
        }
        return String.format("appId:%d,os:Android,traceId:%s,appSessionId:%s,tag:%s", Integer.valueOf(i7), traceID, VideoEventBase.appSessionId, TextUtils.isEmpty(this.mTag) ? DataLoaderHelper.PRELOAD_DEFAULT_SCENE : this.mTag);
    }

    private void releaseTextureRenderRef() {
        if (this.mTextureRenderer == null) {
            return;
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            TTVideoEngineLog.i(logcatTag(), "release video surface : " + videoSurface);
            doOpenSR(0, Error.SRReset);
            videoSurface.release();
            this.mTextureSurface = null;
        }
        this.mTextureRenderer = null;
        this.mRenderHDR2SDR = 0;
        this.mEngineConfig.remove(652);
        this.mSyncUpdateSurface = 0;
        this.mTextureRenderError = 0;
        TTVideoEngineLog.i(logcatTag(), "mTextureRenderer become to null");
    }

    private void resetFallbackApi(Error error) {
        String str = this.mFallbackAPI;
        if (str != null && "dash".equals(TTHelper.getParam(str, "format_type")) && (-9993 == error.code || !isInHousePlayer())) {
            this.mFallbackAPI = TTHelper.overrideUrlParam(this.mFallbackAPI, "format_type", TTVideoEngineInterface.FORMAT_TYPE_MP4);
        }
        if (this.mFallbackAPI != null) {
            if (-9993 == error.code || !isInHousePlayer()) {
                this.mFallbackAPI = TTHelper.overrideUrlParam(this.mFallbackAPI, TTVideoEngineInterface.PLAY_API_KEY_CODEC, "0");
            }
        }
    }

    private void resetMediaPlayerOptions2() {
        super.resetMediaPlayerOptions();
        this.mPlayerConfigExecutor.execute(this.mEngineConfig.getItemMap(), 1);
        this.mMediaPlayer.setIntOption(59, this.mHardwareDecodeEnablePlayer2);
        if (this.mEngineConfig.getIntOption(329) == 1) {
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN, this.mEngineConfig.getFloatOption(325));
            this.mMediaPlayer.setFloatOption(304, this.mEngineConfig.getFloatOption(326));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY, this.mEngineConfig.getFloatOption(328));
            this.mMediaPlayer.setFloatOption(305, this.mEngineConfig.getFloatOption(327));
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, this.mEngineConfig.getIntOption(343));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, this.mEngineConfig.getFloatOption(345));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, this.mEngineConfig.getFloatOption(344));
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, this.mEngineConfig.getFloatOption(346));
            this.mMediaPlayer.setFloatOption(1151, this.mEngineConfig.getFloatOption(348));
            this.mMediaPlayer.setFloatOption(1152, this.mEngineConfig.getFloatOption(349));
            this.mMediaPlayer.setFloatOption(1153, this.mEngineConfig.getFloatOption(TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG));
            this.mMediaPlayer.setFloatOption(1154, this.mEngineConfig.getFloatOption(351));
            this.mMediaPlayer.setFloatOption(1155, this.mEngineConfig.getFloatOption(352));
            this.mMediaPlayer.setFloatOption(1156, this.mEngineConfig.getFloatOption(353));
            this.mMediaPlayer.setFloatOption(1157, this.mEngineConfig.getFloatOption(354));
            this.mMediaPlayer.setIntOption(1159, this.mEngineConfig.getIntOption(356));
            this.mMediaPlayer.setIntOption(1160, this.mEngineConfig.getIntOption(357));
            this.mMediaPlayer.setStringOption(1158, this.mEngineConfig.getStringOption(355));
            this.mMediaPlayer.setStringOption(1161, this.mEngineConfig.getStringOption(360));
            this.mMediaPlayer.setStringOption(1162, this.mEngineConfig.getStringOption(361));
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, (this.mIsStartPlayAutomatically && this.mIsPreDecodeAutoPause) ? 0 : 1);
        TTVideoEngineLog.i(logcatTag(), "pre decode auto pause : " + this.mIsPreDecodeAutoPause);
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("read cache mode : ");
        sb2.append(this.mIsStartPlayAutomatically);
        sb2.append("start time skip: ");
        com.mbridge.msdk.video.bt.component.e.u(sb2, this.mEnableStartTimeSkipAvSkipSerial, strLogcatTag);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE, this.mIsStartPlayAutomatically ? 0 : this.mReadCacheMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET, this.mAutoRangeOffset);
        this.mMediaPlayer.setIntOption(1013, this.mEnableStartTimeSkipAvSkipSerial);
        if (this.mDangerBufferThreshold > 0) {
            TTVideoEngineLog.i(logcatTag(), "buffer threshold enable");
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, this.mDangerBufferThreshold);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD, this.mSecureBufferThreshold);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_SW_FORBIDDEN, this.mForbidh265SoftwareDecode);
        this.mMediaPlayer.setStringOption(462, DrmUtils.getEngineUniqueId(this.mContext));
        long drmExpireTime = DrmUtils.getDrmExpireTime(this.mAuthorization);
        if (drmExpireTime > 0) {
            this.mMediaPlayer.setLongOption(471, drmExpireTime);
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            String encryptedLocalTime = listenerCompact.getEncryptedLocalTime();
            if (TextUtils.isEmpty(encryptedLocalTime)) {
                return;
            }
            this.mMediaPlayer.setStringOption(472, encryptedLocalTime);
        }
    }

    private void resetTexture() {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return;
        }
        videoSurface.setIntOption(29, 0);
        this.mTextureSurface.setIntOption(31, 0);
        this.mTextureSurface.setIntOption(30, 0);
        setTextureLayoutMode(this.mLayoutType);
        if (this.mRotation != 0 || this.mIsMirrorVertical || this.mIsMirrorHorizontal) {
            this.mTextureSurface.setIntOption(25, 1);
        }
    }

    private void setDisplayVideoSize(int i7, int i9) {
        DisplayMode displayMode = this.mDisplayMode;
        if (displayMode == null || this.mUseTextureRender != 0 || i7 <= 0 || i9 <= 0) {
            return;
        }
        displayMode.setVideoSize(i7, i9);
    }

    private void setFloatOption2(int i7, float f5) {
        if (i7 == 359) {
            this.mSpeedXDropFPSLimit = f5;
        } else if (i7 == 526) {
            this.mABRStartupBandwidthParameter = f5;
        } else if (i7 == 535) {
            this.mNetworkSpeedReportSamplingRate = f5;
            this.mLogger.setFloatOption(20, f5);
        } else if (i7 == 651) {
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setFloatOption(4, f5);
            }
        } else if (i7 == 722) {
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setVrDisplayDistance(f5);
            }
        } else if (i7 != 723) {
            super.setFloatOption(i7, f5);
        } else {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.setVrDisplayFrameRate(f5);
            }
        }
        TTVideoEngineLog.i(logcatTag(), "set float option key:" + i7 + ",value:" + f5);
    }

    private void setMediaBuffer2Abr(IABRModule iABRModule, IVideoModel iVideoModel) {
        List<VideoInfo> videoInfoList;
        if (iVideoModel != null) {
            if ((this.mStandAlongAbrStartUp == 0 && this.mEnableABR == 0 && this.mEnableHlsABR == 0) || (videoInfoList = iVideoModel.getVideoInfoList()) == null || videoInfoList.size() == 0) {
                return;
            }
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(15);
                    iABRModule.addBufferInfo(videoInfo.getMediatype(), valueStr, videoInfo.getValueInt(3), getConfigInt(584, this.mQuickGetFileCache ? 1 : 0) == 1 ? TTVideoEngine.quickGetCacheFileSize(valueStr) : TTVideoEngine.getCacheFileSize(valueStr), videoInfo.getValueInt(38));
                }
            }
            iABRModule.setIntOptionForKey(34, getConfigInt(334, this.mScreenWidth));
            iABRModule.setIntOptionForKey(35, getConfigInt(335, this.mScreenHeight));
            iABRModule.setIntOptionForKey(6, this.mPlayerViewWidth);
            iABRModule.setIntOptionForKey(7, this.mPlayerViewHeight);
            iABRModule.setStringOptionForKey(75, this.mTag);
            iABRModule.setStringOptionForKey(76, this.mSubTag);
            JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject("abr_params");
            if (vodJsonObject != null) {
                this.mAbrUserQualitySensitivity = (float) vodJsonObject.optDouble(PortraitEngine.LABEL_USER_QUALITY_SENSITIVITY);
                this.mAbrUserEnterFullScreen = vodJsonObject.optInt("user_enter_full_screen");
                iABRModule.setFloatOptionForKey(72, this.mAbrUserQualitySensitivity);
                iABRModule.setIntOptionForKey(73, this.mAbrUserEnterFullScreen);
                String strLogcatTag = logcatTag();
                StringBuilder sb2 = new StringBuilder("standalong abr start up set mAbrUserQualitySensitivity=");
                sb2.append(this.mAbrUserQualitySensitivity);
                sb2.append(" mAbrUserEnterFullScreen=");
                com.mbridge.msdk.video.bt.component.e.u(sb2, this.mAbrUserEnterFullScreen, strLogcatTag);
            }
        }
    }

    private void setMediaInfo2Abr(IABRModule iABRModule, IVideoModel iVideoModel) {
        HashMap map;
        HashMap map2;
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList == null || videoInfoList.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (VideoInfo videoInfo : videoInfoList) {
            if (videoInfo != null) {
                if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                    ABRVideoStream aBRVideoStream = new ABRVideoStream();
                    String valueStr = videoInfo.getValueStr(15);
                    aBRVideoStream.setStreamId(valueStr);
                    aBRVideoStream.setBandWidth(videoInfo.getValueInt(3));
                    aBRVideoStream.setCodec(videoInfo.getValueStr(8));
                    aBRVideoStream.setRealBitrate(videoInfo.getValueInt(44));
                    int valueInt = videoInfo.getValueInt(1);
                    int valueInt2 = videoInfo.getValueInt(2);
                    aBRVideoStream.setWidth(valueInt);
                    aBRVideoStream.setHeight(valueInt2);
                    aBRVideoStream.setFrameRate(-1);
                    aBRVideoStream.setSegmentDuration(5000);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(aBRVideoStream);
                    }
                    boolean zBooleanValue = this.mSRStrategy.videoInfoSupportSR(videoInfo, videoInfoList).booleanValue();
                    int resolutionIndex = SRStrategy.getResolutionIndex(videoInfo);
                    aBRVideoStream.setSupportSR(zBooleanValue ? 1 : 0);
                    aBRVideoStream.setResolution(resolutionIndex);
                } else {
                    ABRAudioStream aBRAudioStream = new ABRAudioStream();
                    String valueStr2 = videoInfo.getValueStr(15);
                    aBRAudioStream.setStreamId(valueStr2);
                    aBRAudioStream.setBandWidth(videoInfo.getValueInt(3));
                    aBRAudioStream.setCodec(videoInfo.getValueStr(8));
                    aBRAudioStream.setRealBitrate(videoInfo.getValueInt(44));
                    aBRAudioStream.setSampleRate(-1);
                    aBRAudioStream.setSegmentDuration(5000);
                    if (!TextUtils.isEmpty(valueStr2)) {
                        arrayList2.add(aBRAudioStream);
                    }
                }
            }
        }
        iABRModule.setMediaInfo(arrayList, arrayList2);
        String configString = getConfigString(538, this.mABR4GMaxResolutionQuality);
        Resolution resolutionValueOf = Resolution.valueOf(getConfigInt(502, this.mABR4GMaxResolutionIndex));
        HashMap map3 = null;
        if (resolutionValueOf != null || !TextUtils.isEmpty(configString)) {
            if (TextUtils.isEmpty(configString)) {
                map = null;
            } else {
                map = new HashMap();
                map.put(32, configString);
            }
            if (iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) map, true) != null) {
                iABRModule.setLongOptionForKey(2, r3.getValueInt(3));
            }
        }
        Resolution resolutionValueOf2 = Resolution.valueOf(getConfigInt(536, this.mWifiDefaultResolutionIndex));
        String configString2 = getConfigString(539, this.mWifiDefaultResolutionQuality);
        if (resolutionValueOf2 != null || !TextUtils.isEmpty(configString2)) {
            if (TextUtils.isEmpty(configString2)) {
                map2 = null;
            } else {
                map2 = new HashMap();
                map2.put(32, configString2);
            }
            if (iVideoModel.getVideoInfo(resolutionValueOf2, (Map<Integer, String>) map2, true) != null) {
                iABRModule.setLongOptionForKey(12, r3.getValueInt(3));
            }
        }
        Resolution resolutionValueOf3 = Resolution.valueOf(getConfigInt(537, this.mStartupMaxBitRateIndex));
        String configString3 = getConfigString(540, this.mStartupMaxBitRateQuality);
        if (resolutionValueOf3 != null || !TextUtils.isEmpty(configString3)) {
            if (!TextUtils.isEmpty(configString3)) {
                map3 = new HashMap();
                map3.put(32, configString3);
            }
            if (iVideoModel.getVideoInfo(resolutionValueOf3, (Map<Integer, String>) map3, true) != null) {
                iABRModule.setLongOptionForKey(13, r3.getValueInt(3));
            }
        }
        iABRModule.setIntOptionForKey(66, iVideoModel.getVideoRefInt(3));
        String videoRefStr = iVideoModel.getVideoRefStr(VideoRef.VALUE_VIDEO_REF_PALLAS_VID_LABELS);
        if (!TextUtils.isEmpty(videoRefStr)) {
            iABRModule.setStringOptionForKey(69, videoRefStr);
        }
        iABRModule.setIntOptionForKey(82, this.mABREnableAggressivePortraitLowBit);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void setMediaPlayerOptions2() {
        super.setMediaPlayerOptions();
        _configNativeRenderRotationAdapt();
        _configNativeYV12Render();
        this.mPlayerConfigExecutor.execute(this.mEngineConfig.getItemMap(), 0);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, this.mCurrentSubId);
        this.mMediaPlayer.setIntOption(81, this.mEngineConfig.getIntOption(11));
        this.mMediaPlayer.setIntOption(110, this.mEngineConfig.getIntOption(202));
        this.mMediaPlayer.setIntOption(36, this.mLayoutType);
        this.mMediaPlayer.setIntOption(9, this.mNetworkTimeout * TTVideoEngineInterface.PLAYER_TIME_BASE);
        this.mMediaPlayer.setIntOption(111, this.mUnsupportedSampleRatesInBinary);
        this.mMediaPlayer.setIntOption(79, this.mTestNetSpeed);
        this.mMediaPlayer.setIntOption(66, this.mTestNetSpeedDiff);
        this.mMediaPlayer.setIntOption(133, this.mDisableAccurateStart);
        int intOption = this.mEngineConfig.getIntOption(0);
        if (intOption != 0 && this.mCacheControlEnabled) {
            this.mMediaPlayer.setIntOption(24, intOption);
        }
        int renderType = EngineGlobalConfig.getInstance().getRenderType();
        if (renderType != -1) {
            this.mMediaPlayer.setIntOption(56, renderType);
            com.mbridge.msdk.video.bt.component.e.z(renderType, "set renderType from static context, renderType:", logcatTag());
        } else {
            this.mMediaPlayer.setIntOption(56, this.mRenderType);
        }
        this.mMediaPlayer.setIntOption(211, this.mNotifyBufferingDirectly);
        if (EngineGlobalConfig.getInstance().getALogWriteAddr() > 0) {
            this.mMediaPlayer.setLongOption(231, EngineGlobalConfig.getInstance().getALogWriteAddr());
        }
        this.mMediaPlayer.setIntOption(223, this.mOutputLog);
        if (EngineGlobalConfig.getInstance().getOutputLogLevelPercise() >= 0) {
            this.mMediaPlayer.setIntOption(1501, EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
            TTVideoEngineLog.d(logcatTag(), "set media Player percise loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
        } else {
            this.mMediaPlayer.setIntOption(984, EngineGlobalConfig.getInstance().getOutputLogLevel());
            TTVideoEngineLog.d(logcatTag(), "set media Player loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevel());
        }
        AudioProcessor audioProcessor = this.mAudioProcessor;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setAudioProcessor(audioProcessor);
        }
        if (this.mHLSChooseStreamCb != null) {
            this.mMediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
        }
        for (Map.Entry<Integer, TraitObject> entry : this.mTraitObjManager.getAll().entrySet()) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setTraitObject(entry.getKey().intValue(), entry.getValue());
        }
        this.mMediaPlayer.setIntOption(48, this.mVoiceType);
        int i7 = this.mHardwareDropNonRef;
        if (i7 > 0) {
            this.mMediaPlayer.setIntOption(252, i7);
        }
        this.mMediaPlayer.setIntOption(149, this.mEnableOutletDropLimit ? 1 : 0);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        if (enableCPPh265CodecOpt > 0) {
            this.mMediaPlayer.setIntOption(580, enableCPPh265CodecOpt);
        } else {
            this.mMediaPlayer.setIntOption(580, this.mEngineConfig.getIntOption(581));
        }
        if (this.mHardwareDecodeEnablePlayer2 == 1) {
            this.mMediaPlayer.setIntOption(254, this.mEngineConfig.getIntOption(333));
            this.mMediaPlayer.setIntOption(400, this.mEngineConfig.getIntOption(332));
            this.mMediaPlayer.setIntOption(90, this.mEngineConfig.getIntOption(120));
            this.mMediaPlayer.setIntOption(215, this.mEngineConfig.getIntOption(324));
            this.mMediaPlayer.setIntOption(216, this.mEngineConfig.getIntOption(323));
            int i9 = this.mUseQcomVpp;
            if (i9 == 1) {
                this.mMediaPlayer.setIntOption(212, i9);
                this.mMediaPlayer.setIntOption(213, this.mQcomVppLevel);
            }
            if (this.mEngineConfig.getIntOption(401) == 1) {
                this.mMediaPlayer.setIntOption(184, 1);
            }
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS, this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS));
            if (this.mEngineConfig.getIntOption(339) == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, this.mEngineConfig.getIntOption(339));
            }
            this.mMediaPlayer.setIntOption(401, this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_DISABLE_MC_REUSE));
        }
        if (this.mHardwareDecodeEnablePlayer2 <= 0) {
            this.mMediaPlayer.setIntOption(4007, this.mEngineConfig.getIntOption(120));
        }
        int intOption2 = this.mEngineConfig.getIntOption(675);
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (intOption2 == -1) {
                intOption2 = iVideoModel.getVideoRefInt(230);
            }
            mediaPlayer.setIntOption(662, intOption2);
        } else {
            this.mMediaPlayer.setIntOption(662, intOption2);
        }
        if (this.mEngineConfig.getIntOption(956) != -1) {
            this.mMediaPlayer.setIntOption(1003, this.mEngineConfig.getIntOption(956));
            for (int i10 = 0; i10 < this.mPrivCodecName.size(); i10++) {
                this.mMediaPlayer.setStringOption(1002, this.mPrivCodecName.get(i10));
            }
        }
        int intOption3 = this.mEngineConfig.getIntOption(650);
        if ((intOption3 == 2 || intOption3 == 4) && this.mTextureSurface != null) {
            this.mEngineConfig.setIntOption(620, 1);
            this.mEngineConfig.setIntOption(613, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 1);
            this.mMediaPlayer.setIntOption(333, 1);
            if (intOption3 == 4) {
                this.mIsMute = true;
            }
        }
        this.mMediaPlayer.setIntOption(333, this.mEngineConfig.getIntOption(613));
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer2).setFrameMetadataListener(new MyFrameMetadataListener());
        }
        _setLoggerOptions2();
    }

    public static void setNativeMDLRegister() {
        mHasRegisterMdlProto = true;
    }

    private void setSRInitConfigWithBundle(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i7 = bundle.getInt(TextureRenderKeys.KEY_SR_ALG_TYPE);
        String string = bundle.getString(TextureRenderKeys.KEY_KERNEL_BIN_PATH);
        String string2 = bundle.getString(TextureRenderKeys.KEY_OCL_MODLE_NAME);
        String string3 = bundle.getString(TextureRenderKeys.KEY_DSP_MODLE_NAME);
        int i9 = bundle.getInt(TextureRenderKeys.KEY_SR_BMF_BACKEND);
        int i10 = bundle.getInt(TextureRenderKeys.KEY_BMF_SCALE_TYPE);
        int i11 = bundle.getInt("pool_size");
        String string4 = bundle.getString(TextureRenderKeys.KEY_BMF_PROGRAM_CACHE_DIR);
        int i12 = bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_COMPONENT);
        String string5 = bundle.getString(TextureRenderKeys.KEY_SR_LIB_PATH);
        int i13 = bundle.getInt(TextureRenderKeys.KEY_IS_USE_BMF_DIRECTINVOKE);
        Bundle bundle2 = bundle.getBundle(TextureRenderKeys.KEY_IS_EFFECT_INIT_CONFIG_BUNDLE);
        Bundle bundle3 = bundle.getBundle(TextureRenderKeys.KEY_IS_PROCESS_CONFIG_BUNDLE);
        this.mOldTextureAlgType = this.mTextureAlgType;
        this.mTextureAlgType = i7;
        this.mTextureSRBinPath = string;
        this.mTextureSROclModuleName = string2;
        this.mTextureSRDspModuleName = string3;
        this.mSrBackend = i9;
        this.mSrScaleType = i10;
        this.mSrPoolSize = i11;
        this.mProgramCacheDir = string4;
        this.mUseBmfComponent = i12;
        this.mSRLibPath = string5;
        this.mUseBmfDirectInvoke = i13;
        this.mBmfInitConfigBundle = bundle2;
        this.mBmfSrProcessParam = bundle3;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSrAlgorithm(i7);
            this.mLogger.setSrScaleType(i10);
            this.mLogger.setEnableBmfSr(EngineGlobalConfig.getInstance().getEnableBmf());
        }
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("[SRLog]sr init config = ");
        sb2.append(this.mTextureAlgType);
        sb2.append(",");
        sb2.append(this.mTextureSRBinPath);
        sb2.append(",");
        sb2.append(this.mTextureSROclModuleName);
        sb2.append(", ");
        com.mbridge.msdk.video.bt.component.e.C(sb2, this.mTextureSRDspModuleName, strLogcatTag);
    }

    private void setSpeedTest() {
        if (this.mHaveSetSpeedTest) {
            return;
        }
        this.mTTSpeedListener = new TTTestSpeedListener(this.mEngineWrapper, StrategyCenter.sNetSpeedPredictor, StrategyCenter.sNetAbrSpeedPredictor);
        DataLoaderHelper.getDataLoader().setTestSpeedListener(this.mTTSpeedListener);
        this.mHaveSetSpeedTest = true;
        this.mLogger.setIntOption(17, TTVideoEngine.sTestSpeedSampleInterval);
        this.mLogger.setIntOption(18, TTVideoEngine.sIsReportTestSpeedInfo);
        this.mLogger.setIntOption(19, TTVideoEngine.sReportSpeedInfoMaxWindowSize);
        this.mLogger.setSpeedPredictorAlgoType(TTVideoEngine.sNetSpeedAbrPredictType);
    }

    private void setSurfaceDimensionsToTextureRender() {
        VideoSurface videoSurface = this.mTextureSurface;
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder == null || videoSurface == null) {
            return;
        }
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        if (surfaceFrame != null) {
            TTVideoEngineLog.i(TAG, "setSurfaceDimensionsToTextureRender vs:" + videoSurface);
        }
        videoSurface.setSurfaceDimensions(surfaceFrame.right - surfaceFrame.left, surfaceFrame.bottom - surfaceFrame.top);
    }

    private void setSurfaceHook(Surface surface) {
        setSurfaceHookTimeOut(surface, 0);
    }

    private void setSurfaceHookTimeOut(Surface surface, int i7) {
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("setSurfaceHook, player:");
        sb2.append(mediaPlayer);
        sb2.append(", surface:");
        sb2.append(surface);
        sb2.append(", texturesurface:");
        sb2.append(this.mTextureSurface);
        sb2.append(", this:");
        sb2.append(this);
        sb2.append(", timeoutMs:");
        com.mbridge.msdk.video.bt.component.e.u(sb2, i7, strLogcatTag);
        if (this.mEnableSurfaceHashmapJudgement > 0) {
            _judgeSurfaceHashMap(surface);
        }
        if (mediaPlayer != null) {
            this.mLogger.setSurfaceSourceType(IVideoEventLogger.SET_SURFACE_TYPE_EXTERNAL);
            this.mLogger.setSurfaceBegin();
            if ((getConfigInt(661, this.mFirstFrameOpenTexture) == 1 && this.mSurfaceHolder == null && !this.mPlayerFirstFrame) || (getConfigInt(587, this.mEnableForceDisableOESRender ? 1 : 0) == 1 && getConfigInt(588, this.mForceDisableOESRender ? 1 : 0) == 1)) {
                _doSetPlayerSurfaceTimeOut(surface, 1, i7);
            } else {
                String strLogcatTag2 = logcatTag();
                StringBuilder sb3 = new StringBuilder("set surface to player = ");
                Surface surface2 = this.mTextureSurface;
                if (surface2 == null) {
                    surface2 = surface;
                }
                sb3.append(surface2);
                TTVideoEngineLog.i(strLogcatTag2, sb3.toString());
                Surface surface3 = this.mTextureSurface;
                if (surface3 == null) {
                    surface3 = surface;
                }
                _doSetPlayerSurfaceTimeOut(surface3, 0, i7);
                VideoSurface videoSurface = this.mTextureSurface;
                if (videoSurface != null && this.mTextureRenderer != null) {
                    videoSurface.updateRenderSurface(surface);
                    this.mLogger.useTextureRender(1);
                }
            }
            if (this.mEnableSurfaceHashmapJudgement > 0 && surface != null) {
                this.mSurfaceRecord = surface;
            }
            this.mLogger.setSurfaceEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x000f A[PHI: r2
  0x000f: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:8:0x0009, B:10:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void setTextureLayoutMode(int r4) {
        /*
            r3 = this;
            com.ss.texturerender.VideoSurface r0 = r3.mTextureSurface
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            if (r4 == 0) goto L10
            r2 = 1
            if (r4 == r2) goto Lf
            r2 = 2
            if (r4 == r2) goto Lf
            goto L10
        Lf:
            r1 = r2
        L10:
            r4 = 26
            r0.setIntOption(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.setTextureLayoutMode(int):void");
    }

    private void setupTextureRender() {
        TTVideoEngineLog.i(logcatTag(), "[SRLog]setupTextureRender");
        this.mTextureRenderError = 0;
        this.mTextureRenderer = TextureRenderManager.getManager();
        TTVideoEngineLog.i(logcatTag(), "get texture renderer start");
        TextureRenderManager textureRenderManager = this.mTextureRenderer;
        if (textureRenderManager == null) {
            this.mUseTextureRender = 0;
            TTVideoEngineLog.e(logcatTag(), "couldn't get rendererManager");
            return;
        }
        textureRenderManager.setContext(this.mContext);
        if (mTextureLogListenerExt == null) {
            MyTextureLogListenerExt myTextureLogListenerExt = new MyTextureLogListenerExt();
            mTextureLogListenerExt = myTextureLogListenerExt;
            TextureRenderLog.setOnLogListenerExt(0, myTextureLogListenerExt);
        }
        boolean z3 = this.mUseSRTexture;
        this.mPlayBackUsedSR = z3;
        EffectConfig effectConfig = new EffectConfig();
        TextureRenderStrategy textureRenderStrategy = this.mTRSrategy;
        if (textureRenderStrategy != null) {
            this.mAsyncInitEffect = textureRenderStrategy.getAsyncEffect(effectConfig);
        }
        if (this.mEffectBundle.isEmpty() && this.mAsyncInitEffect) {
            if (z3 && this.mAsyncInitSR) {
                effectConfig.setEffectOpen(5, 1);
            }
            if (!this.mTextureRenderer.isEffectAvailable(effectConfig, 0)) {
                if (z3) {
                    this.mUseSRTexture = false;
                    return;
                }
                return;
            }
        } else if (this.mEffectBundle.isEmpty() && z3 && this.mAsyncInitSR && !this.mTextureRenderer.isSRRenderAvaiable(0)) {
            TTVideoEngineLog.i(TAG, "sr instance not exist, useSR:" + z3 + ", asyncInitSR:" + this.mAsyncInitSR);
            this.mUseSRTexture = false;
            this.mSRStrategy.onSRStatus(2, Error.SRInstanceNotExist);
            return;
        }
        this.mAsyncInitSR = false;
        this.mAsyncInitEffect = false;
        if (this.mTextureRenderer.isSRRenderAvaiable(0) && (this.mUseSRTexture || this.mPlayBackUsedSR)) {
            this.mPlayBackUsedSR = true;
            z3 = true;
        }
        VideoSurface videoSurfaceInitTextureRender = initTextureRender(z3);
        if (videoSurfaceInitTextureRender == null) {
            this.mUseTextureRender = 0;
            this.mTextureRenderErrorMsg = this.mTextureRenderer.getTextureError();
            TTVideoEngineLog.e(logcatTag(), "genOffscreenSurface failed = " + this.mTextureRenderErrorMsg);
            return;
        }
        videoSurfaceInitTextureRender.ignoreSRResolutionCheck(this.mSRIgnoreRes);
        videoSurfaceInitTextureRender.setOnDrawFrameListener(new VideoSurface.OnDrawFrameListener() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.1
            private int mUsingSr = 0;
            private int mUsingSharpe = 0;

            @Override // com.ss.texturerender.VideoSurface.OnDrawFrameListener
            public void onDraw(long j) {
                if (TTVideoEngineImpl.this.mDecodedVideoFirstFrame) {
                    TTVideoEngineImpl.access$308(TTVideoEngineImpl.this);
                    if (TTVideoEngineImpl.this.mTextureSurface != null) {
                        int intOption = TTVideoEngineImpl.this.mTextureSurface.getIntOption(6);
                        int intOption2 = TTVideoEngineImpl.this.mTextureSurface.getIntOption(15);
                        if (this.mUsingSr != intOption || this.mUsingSharpe != intOption2) {
                            String strLogcatTag = TTVideoEngineImpl.this.logcatTag();
                            StringBuilder sbQ = AbstractC3879d.q(intOption, "[SRLog]using sr:", " frameCount:");
                            sbQ.append(TTVideoEngineImpl.this.mFrameCount);
                            sbQ.append("usingSharpe:");
                            sbQ.append(intOption2);
                            TTVideoEngineLog.d(strLogcatTag, sbQ.toString());
                            this.mUsingSr = intOption;
                            this.mUsingSharpe = intOption2;
                            TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                            if (tTVideoEngineImpl.getConfigInt(4005, tTVideoEngineImpl.mEnableDecoderRenderVC2RenderLatency) > 0) {
                                if (this.mUsingSr > 0 || this.mUsingSharpe > 0) {
                                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "sr latency mode");
                                    TTVideoEngineImpl.this.setIntOption(4006, 0);
                                } else {
                                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "non sr latency mode");
                                    TTVideoEngineImpl.this.setIntOption(4006, 1);
                                }
                            }
                            TTVideoEngineImpl.this.mSRStrategy.onSRStatus(intOption, 0);
                        }
                    }
                    TTVideoEngineImpl tTVideoEngineImpl2 = TTVideoEngineImpl.this;
                    ListenerCompact listenerCompact = tTVideoEngineImpl2.mListenerCompact;
                    if (listenerCompact != null) {
                        listenerCompact.onFrameDraw(tTVideoEngineImpl2.mFrameCount, null);
                    }
                }
                if (!TTVideoEngineImpl.this.mTextureFirstFrame && TTVideoEngineImpl.this.mDecodedVideoFirstFrame) {
                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "recive first frame render from texture");
                    TTVideoEngineImpl.this.mTextureFirstFrame = true;
                }
                if (TTVideoEngineImpl.this.mPlayerFirstFrame) {
                    TTVideoEngineImpl tTVideoEngineImpl3 = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl3.mTexNotifyFirstFrame || !tTVideoEngineImpl3.mShouldPlay || tTVideoEngineImpl3.getConfigInt(661, tTVideoEngineImpl3.mFirstFrameOpenTexture) == 1) {
                        return;
                    }
                    com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("render start by texture, state ="), TTVideoEngineImpl.this.mPlaybackState, TTVideoEngineImpl.this.logcatTag());
                    TTVideoEngineImpl.this._renderStart();
                }
            }
        });
        videoSurfaceInitTextureRender.setOnErrorListener(new VideoSurface.OnErrorListener() { // from class: com.ss.ttvideoengine.f
            @Override // com.ss.texturerender.VideoSurface.OnErrorListener
            public final void onError(int i7) {
                this.f30763a.lambda$setupTextureRender$1(i7);
            }
        });
        videoSurfaceInitTextureRender.setIntOption(34, this.mEnableTextureRenderNoRenderCheck);
        if (getConfigInt(4009, this.mTextureRenderForbidReuseVideoSurfaceTexture) > 0) {
            videoSurfaceInitTextureRender.setIntOption(116, this.mHardwareDecodeEnablePlayer2 <= 0 ? 1 : 0);
        }
        if (getConfigInt(4010, this.mTextureRenderForbidForbidReuseTexture) > 0) {
            videoSurfaceInitTextureRender.setIntOption(117, this.mHardwareDecodeEnablePlayer2 <= 0 ? 1 : 0);
        }
        videoSurfaceInitTextureRender.setNoRenderListener(new VideoSurface.OnNoRenderListener() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.2
            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public void onNoRenderEnd(int i7) {
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.AVNoRenderEnd(0);
                }
            }

            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public void onNoRenderStart(int i7) {
                if (TTVideoEngineImpl.this.mLogger != null) {
                    TTVideoEngineImpl.this.mLogger.AVNoRenderStart(0, VideoEventOneNoRender.unifyReason(i7));
                }
            }
        });
        videoSurfaceInitTextureRender.setOnSetSurfaceListener(new r(this, 29));
        videoSurfaceInitTextureRender.setIntOption(3, 1);
        videoSurfaceInitTextureRender.setIntOption(2, getConfigInt(650, this.mOverlayMode) == 2 ? 1 : 0);
        videoSurfaceInitTextureRender.setIntOption(150, this.mEnableTextureRenderNativeWindow);
        videoSurfaceInitTextureRender.setIntOption(149, this.mEnableFrameCallbackInRenderThread);
        while (!this.mEffectBundle.isEmpty()) {
            videoSurfaceInitTextureRender.setEffect(this.mEffectBundle.poll());
        }
        TTVideoEngineLog.i(logcatTag(), "get a surface = " + videoSurfaceInitTextureRender);
        this.mTextureSurface = videoSurfaceInitTextureRender;
        String stringOption = videoSurfaceInitTextureRender.getStringOption(119);
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setStringOption(161, stringOption);
        }
        if (shouldStartTextureRenderCheck()) {
            videoSurfaceInitTextureRender.setIntOption(33, 1);
        }
        setSurfaceDimensionsToTextureRender();
        resetTexture();
    }

    private boolean shouldStartTextureRenderCheck() {
        return (this.mTextureSurface == null || this.mRadioModeEnable == 1 || this.mEnableTextureRenderNoRenderCheck != 1 || this.mSeeking || this.mSeamSwitchingResolution || this.mLoadState != 1 || this.mPlaybackState != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLongLog(String str) {
        if (this.mEnableTmpLog != 1) {
            return;
        }
        if (str != null) {
            int length = str.length();
            int iMin = MAX_LOG_LINE_LENGTH;
            if (length > MAX_LOG_LINE_LENGTH) {
                int length2 = str.length();
                int i7 = 0;
                while (iMin < length2) {
                    TTVideoEngineLog.d(logcatTag(), str.substring(i7, iMin));
                    i7 += MAX_LOG_LINE_LENGTH;
                    iMin = Math.min(iMin + MAX_LOG_LINE_LENGTH, length2);
                }
                TTVideoEngineLog.i(logcatTag(), str.substring(i7, iMin));
                return;
            }
        }
        TTVideoEngineLog.i(logcatTag(), str);
    }

    public void _configResolution(Resolution resolution, Map<Integer, String> map) {
        Map<Integer, String> map2;
        Resolution resolution2 = Resolution.Auto;
        if (resolution != resolution2 || FeatureManager.hasPermission("abr")) {
            if (this.mSRStrategy.getSRStrategyMode() == 0 && this.mHasFirstFrameShown) {
                VideoSurface videoSurface = this.mTextureSurface;
                int intOption = videoSurface != null ? videoSurface.getIntOption(6) : 0;
                if (this.currentResolution != resolution || ((((map2 = this.currentParams) != null || map != null) && (map2 == null || !map2.equals(map))) || 1 == intOption)) {
                    this.mSRStrategy.updateConfig(SRStrategyConfig.newConfig().resolutionChanged(true));
                    this.mTextureSrOpen = 0;
                    this.mSRNotUseReason = Error.ResolutionChanged;
                    doOpenSR(0, Error.ResolutionChanged);
                }
            }
            if (getConfigInt(503, this.mABRSwitchMode) == 0 && this.mState == 3) {
                setIntOption(1001, resolution == resolution2 ? 1 : 0);
                setIntOption(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR, resolution == resolution2 ? 1 : 0);
            }
            if (resolution != resolution2) {
                int i7 = this.mState;
                if (i7 != 0 && i7 != 1 && !this.mIsPlayComplete) {
                    if (i7 == 3) {
                        if (this.mLooperThread.checkEngineLooperThread(false)) {
                            this.mLooperThread.postEngineMessage(8, 0, 0, resolution, map);
                            return;
                        } else {
                            _switchToResolution(resolution, map);
                            return;
                        }
                    }
                    return;
                }
                this.lastResolution = resolution;
                this.currentResolution = resolution;
                this.currentParams = map;
                if (TextUtils.isEmpty(this.mDirectURL) && TextUtils.isEmpty(this.mLocalURL)) {
                    this.mLogger.configResolution(_resolutionToString(resolution), _resolutionToString(resolution));
                }
            }
        }
    }

    public void _doClearTextureRef() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(null);
        }
        releaseTextureRenderRef();
    }

    public void _doEnableABR() {
        if (this.mEnableABR != 1 && this.mEnableHlsABR != 1) {
            IABRModule iABRModule = this.mABRModule;
            if (iABRModule != null) {
                iABRModule.stop();
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setIsEnableABR(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.mABRModule == null) {
            this.mABRModule = _initABRModule(this.mVideoModel);
        }
        if (this.mABRModule == null || !isSupportSeamlessSwitch(this.mVideoModel)) {
            return;
        }
        this.mABRModule.start(TTVideoEngine.sABRAlgorithmType, this.mABRTimerIntervalMilliseconds);
        IVideoEventLogger iVideoEventLogger2 = this.mLogger;
        if (iVideoEventLogger2 != null) {
            iVideoEventLogger2.setIsEnableABR(1);
        }
    }

    public int _doGetCurrentPlaybackTime() {
        int i_getPlayerTime = (this.mSeamSwitchingResolution || (this.mSeekMode == 0 && this.mSeeking)) ? this.mLastPlaybackTime : _getPlayerTime();
        _updateCurrentInfoToMDL(i_getPlayerTime);
        return i_getPlayerTime;
    }

    public float _doGetFloatOption(int i7) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i7 == 70) {
                if (this.mContainerFPS <= 0.0f && mediaPlayer != null) {
                    this.mContainerFPS = mediaPlayer.getFloatOption(151, 0.0f);
                }
                return this.mContainerFPS;
            }
            if (i7 == 71) {
                if (mediaPlayer != null) {
                    return mediaPlayer.getFloatOption(150, 0.0f);
                }
                return 0.0f;
            }
            if (i7 != 474) {
                return super.getFloatOption(i7);
            }
            TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
            if (tTTestSpeedListener == null) {
                return 0.0f;
            }
            return tTTestSpeedListener.mAverageDownloadSpeed;
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return 0.0f;
        }
    }

    public int _doGetIntOption(int i7) {
        long wiredPlayedDuration;
        int valueInt;
        VideoInfo videoInfo;
        if (this.mConfigCenterVersion > 0) {
            return _doGetIntOption2(i7);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i7 == 0) {
                if (mediaPlayer != null) {
                    return mediaPlayer.getIntOption(24, -1);
                }
                return -1;
            }
            if (i7 != 4) {
                if (i7 == 58) {
                    if (this.mVideoCodecProfile == -1 && mediaPlayer != null) {
                        this.mVideoCodecProfile = mediaPlayer.getIntOption(403, -1);
                    }
                    return this.mVideoCodecProfile;
                }
                if (i7 == 59) {
                    if (this.mAudioCodecProfile == -1 && mediaPlayer != null) {
                        this.mAudioCodecProfile = mediaPlayer.getIntOption(402, -1);
                    }
                    return this.mAudioCodecProfile;
                }
                if (i7 == 83) {
                    IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
                    if (iPlayDurationManager == null) {
                        return -1;
                    }
                    wiredPlayedDuration = iPlayDurationManager.getWiredPlayedDuration();
                } else if (i7 == 84) {
                    IPlayDurationManager iPlayDurationManager2 = this.mPlayDuration;
                    if (iPlayDurationManager2 == null) {
                        return -1;
                    }
                    wiredPlayedDuration = iPlayDurationManager2.getWirelessPlayedDuration(this.mContext);
                } else {
                    if (i7 == 301) {
                        return this.mP2PCDNType;
                    }
                    if (i7 == 302) {
                        return this.mForbidP2P;
                    }
                    if (i7 == 424) {
                        return this.mHijackRetryMainDNSType;
                    }
                    if (i7 == 425) {
                        return this.mHijackRetryBackupDNSType;
                    }
                    if (i7 == 700) {
                        if (mediaPlayer != null) {
                            return mediaPlayer.getIntOption(961, -1);
                        }
                        return -1;
                    }
                    if (i7 == 701) {
                        if (mediaPlayer != null) {
                            return mediaPlayer.getIntOption(569, -1);
                        }
                        return -1;
                    }
                    switch (i7) {
                        case 4:
                            break;
                        case 26:
                            return this.mReuseSocket;
                        case 29:
                        case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR /* 494 */:
                            return this.mEnableABR;
                        case 33:
                            return this.mBashEnabled ? 1 : 0;
                        case 52:
                            return this.mSeamSwitchingResolution ? this.mLastPlaybackTime : _getPlayerTime();
                        case 160:
                            return this.mDataLoaderEnable;
                        case 199:
                            return this.mUseTextureRender;
                        case 313:
                            return this.mCheckHijack ? 1 : 0;
                        case 343:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, 0);
                            }
                            return -1;
                        case 371:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(540, -1);
                            }
                            return -1;
                        case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_BARRAGE_MASK /* 499 */:
                            return this.mEnableBarrageMask;
                        case 512:
                            return this.mEnableAIBarrage;
                        case 525:
                            return this.mABRSpeedPredictOutType;
                        case 530:
                            return this.mCurrentSubId;
                        case 533:
                            return this.mEnableSub;
                        case 596:
                            return this.mSeekMode;
                        case 650:
                            return this.mOverlayMode;
                        case 655:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(541, 0);
                            }
                            return -1;
                        case 660:
                            valueInt = this.mSRNotUseReason;
                            if (valueInt >= 0) {
                                VideoSurface videoSurface = this.mTextureSurface;
                                if (videoSurface == null) {
                                    valueInt = this.mStarted ? Error.TextureRenderNotInit : Error.PlayNotCall;
                                } else {
                                    if (videoSurface.getIntOption(10) != 1) {
                                        TextureRenderManager textureRenderManager = this.mTextureRenderer;
                                        return (textureRenderManager == null || !textureRenderManager.isSRRenderAvaiable(0)) ? Error.NotInit : Error.InitedUseOtherRender;
                                    }
                                    if (this.mTextureSurface.getIntOption(6) == 1) {
                                        return 0;
                                    }
                                    valueInt = Error.UserNotCallOpen;
                                }
                            }
                            return valueInt;
                        case 667:
                            IVideoModel iVideoModel = this.mVideoModel;
                            if (iVideoModel != null && (videoInfo = iVideoModel.getVideoInfo(this.currentResolution, 0, (Map<Integer, String>) null)) != null) {
                                valueInt = videoInfo.getValueInt(41);
                                return valueInt;
                            }
                            return 0;
                        case 1001:
                            return this.mEnableHlsABR;
                        case 1071:
                            if (this.mTextureSurface != null) {
                                return 0;
                            }
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(139, -1);
                            }
                            return -1;
                        case TTVideoEngineInterface.PLAYER_OPTION_GET_FORMAT_TYPE /* 1403 */:
                            IVideoEventLogger iVideoEventLogger = this.mLogger;
                            if (iVideoEventLogger != null) {
                                return iVideoEventLogger.getIntOption(49);
                            }
                            return -1;
                        case TTVideoEngineInterface.PLAYER_OPTION_INT_ALLOW_ALL_EXTENSIONS /* 1405 */:
                            return this.mAllowAllExtensions;
                        case TTVideoEngineInterface.PLAYER_OPTION_INT_ENABLE_SOURCE_REFRESH_STRATEGY /* 1420 */:
                            return this.mEnableSourceRefreshStrategy ? 1 : 0;
                        default:
                            switch (i7) {
                                case 40:
                                    IVideoEventLogger iVideoEventLogger2 = this.mLogger;
                                    if (iVideoEventLogger2 != null) {
                                        return iVideoEventLogger2.getCurDecoderBufferCount();
                                    }
                                    return -1;
                                case 41:
                                    IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                                    if (iVideoEventLogger3 == null) {
                                        return -1;
                                    }
                                    wiredPlayedDuration = iVideoEventLogger3.getCurDecoderBufferAccuT();
                                    break;
                                    break;
                                case 42:
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(153, -1);
                                    }
                                    return -1;
                                case 43:
                                    if (this.mVideoCodecType < 0 && mediaPlayer != null) {
                                        this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                                    }
                                    return this.mVideoCodecType;
                                case 44:
                                    if (this.mAudioCodecType < 0 && mediaPlayer != null) {
                                        this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
                                    }
                                    return this.mAudioCodecType;
                                case 45:
                                    if (this.mVideoCodecID < 0 && mediaPlayer != null) {
                                        this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
                                    }
                                    return this.mVideoCodecID;
                                case 46:
                                    if (this.mAudioCodecID < 0 && mediaPlayer != null) {
                                        this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
                                    }
                                    return this.mAudioCodecID;
                                default:
                                    switch (i7) {
                                        case 256:
                                            if (mediaPlayer != null) {
                                                return mediaPlayer.getIntOption(989, 0);
                                            }
                                            return -1;
                                        case 257:
                                            return this.mEnablePlaySpeedExtend;
                                        case 258:
                                            return this.mEnableMasterM3u8Optimize;
                                        default:
                                            return super.getIntOption(i7);
                                    }
                            }
                            break;
                    }
                }
                return (int) wiredPlayedDuration;
            }
            return this.mLayoutType;
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return -1;
        }
    }

    public int _doGetIntOption2(int i7) {
        long wiredPlayedDuration;
        int valueInt;
        VideoInfo videoInfo;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i7 == 0) {
                if (mediaPlayer != null) {
                    return mediaPlayer.getIntOption(24, -1);
                }
                return -1;
            }
            if (i7 != 4) {
                if (i7 == 58) {
                    if (this.mVideoCodecProfile == -1 && mediaPlayer != null) {
                        this.mVideoCodecProfile = mediaPlayer.getIntOption(403, -1);
                    }
                    return this.mVideoCodecProfile;
                }
                if (i7 == 59) {
                    if (this.mAudioCodecProfile == -1 && mediaPlayer != null) {
                        this.mAudioCodecProfile = mediaPlayer.getIntOption(402, -1);
                    }
                    return this.mAudioCodecProfile;
                }
                if (i7 == 83) {
                    IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
                    if (iPlayDurationManager == null) {
                        return -1;
                    }
                    wiredPlayedDuration = iPlayDurationManager.getWiredPlayedDuration();
                } else if (i7 == 84) {
                    IPlayDurationManager iPlayDurationManager2 = this.mPlayDuration;
                    if (iPlayDurationManager2 == null) {
                        return -1;
                    }
                    wiredPlayedDuration = iPlayDurationManager2.getWirelessPlayedDuration(this.mContext);
                } else {
                    if (i7 == 700) {
                        if (mediaPlayer != null) {
                            return mediaPlayer.getIntOption(961, -1);
                        }
                        return -1;
                    }
                    if (i7 == 701) {
                        if (mediaPlayer != null) {
                            return mediaPlayer.getIntOption(569, -1);
                        }
                        return -1;
                    }
                    switch (i7) {
                        case 4:
                            break;
                        case 29:
                        case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR /* 494 */:
                            return this.mEnableABR;
                        case 52:
                            return this.mSeamSwitchingResolution ? this.mLastPlaybackTime : _getPlayerTime();
                        case 199:
                            return this.mUseTextureRender;
                        case 256:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(989, 0);
                            }
                            return -1;
                        case 301:
                            return this.mP2PCDNType;
                        case 343:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, 0);
                            }
                            return -1;
                        case 371:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(540, -1);
                            }
                            return -1;
                        case 530:
                            return this.mCurrentSubId;
                        case 533:
                            return this.mEnableSub;
                        case 596:
                            return this.mSeekMode;
                        case 655:
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(541, 0);
                            }
                            return -1;
                        case 660:
                            valueInt = this.mSRNotUseReason;
                            if (valueInt >= 0) {
                                VideoSurface videoSurface = this.mTextureSurface;
                                if (videoSurface == null) {
                                    valueInt = this.mStarted ? Error.TextureRenderNotInit : Error.PlayNotCall;
                                } else {
                                    if (videoSurface.getIntOption(10) != 1) {
                                        TextureRenderManager textureRenderManager = this.mTextureRenderer;
                                        return (textureRenderManager == null || !textureRenderManager.isSRRenderAvaiable(0)) ? Error.NotInit : Error.InitedUseOtherRender;
                                    }
                                    if (this.mTextureSurface.getIntOption(6) == 1) {
                                        return 0;
                                    }
                                    valueInt = Error.UserNotCallOpen;
                                }
                            }
                            return valueInt;
                        case 667:
                            IVideoModel iVideoModel = this.mVideoModel;
                            if (iVideoModel != null && (videoInfo = iVideoModel.getVideoInfo(this.currentResolution, 0, (Map<Integer, String>) null)) != null) {
                                valueInt = videoInfo.getValueInt(41);
                                return valueInt;
                            }
                            return 0;
                        case 1001:
                            return this.mEnableHlsABR;
                        case 1071:
                            if (this.mTextureSurface != null) {
                                return 0;
                            }
                            if (mediaPlayer != null) {
                                return mediaPlayer.getIntOption(139, -1);
                            }
                            return -1;
                        case TTVideoEngineInterface.PLAYER_OPTION_GET_FORMAT_TYPE /* 1403 */:
                            IVideoEventLogger iVideoEventLogger = this.mLogger;
                            if (iVideoEventLogger != null) {
                                return iVideoEventLogger.getIntOption(49);
                            }
                            return -1;
                        default:
                            switch (i7) {
                                case 40:
                                    IVideoEventLogger iVideoEventLogger2 = this.mLogger;
                                    if (iVideoEventLogger2 != null) {
                                        return iVideoEventLogger2.getCurDecoderBufferCount();
                                    }
                                    return -1;
                                case 41:
                                    IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                                    if (iVideoEventLogger3 == null) {
                                        return -1;
                                    }
                                    wiredPlayedDuration = iVideoEventLogger3.getCurDecoderBufferAccuT();
                                    break;
                                    break;
                                case 42:
                                    if (mediaPlayer != null) {
                                        return mediaPlayer.getIntOption(153, -1);
                                    }
                                    return -1;
                                case 43:
                                    if (this.mVideoCodecType < 0 && mediaPlayer != null) {
                                        this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                                    }
                                    return this.mVideoCodecType;
                                case 44:
                                    if (this.mAudioCodecType < 0 && mediaPlayer != null) {
                                        this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
                                    }
                                    return this.mAudioCodecType;
                                case 45:
                                    if (this.mVideoCodecID < 0 && mediaPlayer != null) {
                                        this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
                                    }
                                    return this.mVideoCodecID;
                                case 46:
                                    if (this.mAudioCodecID < 0 && mediaPlayer != null) {
                                        this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
                                    }
                                    return this.mAudioCodecID;
                                default:
                                    return super.getIntOption(i7);
                            }
                            break;
                    }
                }
                return (int) wiredPlayedDuration;
            }
            return this.mLayoutType;
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return -1;
        }
    }

    public long _doGetLongOption(int i7) {
        if (this.mConfigCenterVersion > 0) {
            return _doGetLongOption2(i7);
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i7 == 81) {
                if (mediaPlayer == null) {
                    return -1L;
                }
                long longOption = mediaPlayer.getLongOption(240, 0L);
                TTVideoEngineLog.i(logcatTag(), "get value of KeyIsLastBufferSizeU64: " + longOption);
                return longOption;
            }
            if (i7 == 315) {
                if (mediaPlayer != null) {
                    return mediaPlayer.getLongOption(46, 0L);
                }
                return -1L;
            }
            if (i7 == 461) {
                return this.mVideoPreloadSize;
            }
            if (i7 == 950) {
                return this.mSendEngineMsgTimeout;
            }
            if (i7 == 614) {
                long j = this.mPlayStartTime;
                TTVideoEngineLog.i(logcatTag(), "get mPlayStartTime:" + j);
                return j;
            }
            if (i7 == 615) {
                long j9 = this.mRenderStartTime;
                TTVideoEngineLog.i(logcatTag(), "get mRenderStartTime:" + j9);
                return j9;
            }
            switch (i7) {
                case 60:
                    if (this.mBitrate < 0 && mediaPlayer != null) {
                        this.mBitrate = mediaPlayer.getLongOption(171, 0L);
                    }
                    return this.mBitrate;
                case 61:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(73, 0L);
                    }
                    return -1L;
                case 62:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(72, 0L);
                    }
                    return -1L;
                case 63:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(63, -1L);
                    }
                    return -1L;
                case 64:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RATE, -1L);
                    }
                    return -1L;
                default:
                    return super.getLongOption(i7);
            }
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return -1L;
        }
    }

    public long _doGetLongOption2(int i7) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i7 == 81) {
                if (mediaPlayer == null) {
                    return -1L;
                }
                long longOption = mediaPlayer.getLongOption(240, 0L);
                TTVideoEngineLog.i(logcatTag(), "get value of KeyIsLastBufferSizeU64: " + longOption);
                return longOption;
            }
            if (i7 == 315) {
                if (mediaPlayer != null) {
                    return mediaPlayer.getLongOption(46, 0L);
                }
                return -1L;
            }
            if (i7 == 461) {
                return this.mVideoPreloadSize;
            }
            if (i7 == 614) {
                long j = this.mPlayStartTime;
                TTVideoEngineLog.i(logcatTag(), "get mPlayStartTime:" + j);
                return j;
            }
            if (i7 == 615) {
                long j9 = this.mRenderStartTime;
                TTVideoEngineLog.i(logcatTag(), "get mRenderStartTime:" + j9);
                return j9;
            }
            switch (i7) {
                case 60:
                    if (this.mBitrate < 0 && mediaPlayer != null) {
                        this.mBitrate = mediaPlayer.getLongOption(171, 0L);
                    }
                    return this.mBitrate;
                case 61:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(73, 0L);
                    }
                    return -1L;
                case 62:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(72, 0L);
                    }
                    return -1L;
                case 63:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(63, -1L);
                    }
                    return -1L;
                case 64:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RATE, -1L);
                    }
                    return -1L;
                default:
                    return super.getLongOption(i7);
            }
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return -1L;
        }
    }

    public JSONObject _doGetPlayErrorInfo() {
        try {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.getIntOption(5000, 0) != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(this.mMediaPlayer.getIntOption(26, 1) == 1 ? "breakpad crash" : "simple crash", this.mMediaPlayer.getStringOption(5001));
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public String _doGetStringOption(int i7) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        String string = "";
        try {
            if (i7 == 80) {
                return mediaPlayer != null ? mediaPlayer.getStringOption(142) : "";
            }
            if (i7 == 82) {
                return TTVideoEngine.isForceUsePluginPlayer() ? MediaPlayerWrapper.getPluginVersion() : TTPlayerConfiger.getValue(14, "");
            }
            if (i7 != 462) {
                if (i7 != 477) {
                    return i7 != 716 ? i7 != 957 ? super.getStringOption(i7) : mediaPlayer != null ? mediaPlayer.getStringOption(1002) : "" : mediaPlayer != null ? mediaPlayer.getStringOption(473) : "";
                }
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                return iVideoEventLogger != null ? iVideoEventLogger.getStringOption(47) : "";
            }
            Map<String, IpInfo> map = this.urlIPMap;
            if (map == null) {
                return "";
            }
            for (Map.Entry<String, IpInfo> entry : map.entrySet()) {
                String key = entry.getKey();
                IpInfo value = entry.getValue();
                if (key != null && value != null) {
                    HashMap map2 = new HashMap();
                    map2.put(DNSParser.DNS_RESULT_IP, value.ip);
                    map2.put("dns", value.dns);
                    map2.put("dns_cache_open", Integer.valueOf(value.isDNSCacheOpen));
                    map2.put("server_dns_open", Integer.valueOf(value.isServerDNSOpen));
                    map2.put("url_desc", value.urlDesc);
                    string = map2.toString();
                }
            }
            return string;
        } catch (Throwable th) {
            TTVideoEngineLog.d(th);
            return "";
        }
    }

    public void _doHeartBeatThings() {
        _syncPlayInfoToMdl();
        if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
            DataLoaderHelper.getDataLoader().updateCurrentNetStatus();
        }
        this.mLooperThread.postEngineMessageDelay(24, getConfigInt(657, this.mHeartBeatInterval));
    }

    public boolean _doIsMute() {
        return super.isMute();
    }

    public boolean _doIsSystemPlayer() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.isOSPlayer() || mediaPlayer.getPlayerType() == 5;
        }
        int i7 = this.mPlayerType;
        return i7 == 2 || i7 == 5;
    }

    public void _doMetrics() {
        int configInt;
        if (!(TTVideoEngine.sColdStartOptimize && this.mIsColdStart == 1) && (configInt = getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_ABILITY, this.mMetrcisAbility)) > 0) {
            PlayerMetrics playerMetrics = PlayerMetrics.getInstance();
            playerMetrics.setMetricsAbilityOption(configInt);
            playerMetrics.setMetricsIntervalOption(getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_INTERVAL, this.mMetrcisInterVal));
            playerMetrics.startMetric(this.mContext);
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.addFeature("metrics", 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doParseDNSComplete(java.lang.String r13) {
        /*
            r12 = this;
            boolean r0 = r12.mShouldStop
            if (r0 == 0) goto Le
            java.lang.String r13 = r12.logcatTag()
            java.lang.String r0 = "_doParseDNSComplete should stop"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.w(r13, r0)
            return
        Le:
            com.ss.ttvideoengine.log.IVideoEventLogger r0 = r12.mLogger
            if (r0 == 0) goto L1a
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 0
            r0.setDNSParseTime(r1, r3)
        L1a:
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r0 = r12.mURLInfo
            java.lang.String r0 = r0.hostURL
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r0 = r0.getHost()
            java.lang.String r1 = r12.logcatTag()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "dns success, host:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = ", ip:"
            r2.append(r3)
            r2.append(r13)
            java.lang.String r2 = r2.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r1, r2)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = ""
            if (r1 != 0) goto L62
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r1 = r12.mURLInfo     // Catch: java.lang.Exception -> L56
            java.lang.String r1 = r1.hostURL     // Catch: java.lang.Exception -> L56
            if (r1 == 0) goto L62
            java.lang.String r1 = r1.replaceFirst(r0, r13)     // Catch: java.lang.Exception -> L56
            goto L63
        L56:
            r1 = move-exception
            java.lang.String r3 = r12.logcatTag()
            java.lang.String r1 = r1.toString()
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r3, r1)
        L62:
            r1 = r2
        L63:
            com.ss.ttvideoengine.net.DNSParser r3 = r12.mDNSParser
            if (r3 == 0) goto L6b
            java.lang.String r2 = r3.getTypeStr()
        L6b:
            r6 = r2
            java.util.Map<java.lang.String, com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo> r2 = r12.urlIPMap
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r3 = r12.mURLInfo
            java.lang.String r3 = r3.hostURL
            java.lang.Object r2 = r2.get(r3)
            com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo r2 = (com.ss.ttvideoengine.TTVideoEngineImpl.IpInfo) r2
            if (r2 == 0) goto L7f
            r2.ip = r13
            r2.dns = r6
            goto L9e
        L7f:
            java.util.Map<java.lang.String, com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo> r2 = r12.urlIPMap
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r3 = r12.mURLInfo
            java.lang.String r10 = r3.hostURL
            com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo r11 = new com.ss.ttvideoengine.TTVideoEngineImpl$IpInfo
            com.ss.ttvideoengine.net.DNSParser r3 = r12.mDNSParser
            boolean r7 = r3.getIsUseDNSCache()
            com.ss.ttvideoengine.net.DNSParser r3 = r12.mDNSParser
            boolean r8 = r3.getIsUseServerDNS()
            java.lang.String r9 = ""
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r5, r6, r7, r8, r9)
            r2.put(r10, r11)
        L9e:
            r12._updateVU()
            com.ss.ttvideoengine.TTVideoEngineImpl$URLInfo r2 = r12.mURLInfo
            java.lang.String r2 = r2.hostURL
            r12._logFirstURL(r2)
            r12._logFirstHost(r0)
            r12._logFirstIP(r13)
            r12._playVideo(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._doParseDNSComplete(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0aad  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0aca  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b22  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0bc9  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0bea  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0bed  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0bf1  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0c3a  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0c40  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0c8c  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0d10  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0d43  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0dcf  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0df5  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0dfd  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0e06  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0e1d  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x112f  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x1133 A[LOOP:6: B:564:0x1130->B:566:0x1133, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:574:0x119c  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x11ab  */
    /* JADX WARN: Removed duplicated region for block: B:625:0x0aa1 A[EDGE_INSN: B:625:0x0aa1->B:298:0x0aa1 BREAK  A[LOOP:7: B:280:0x0a59->B:297:0x0a9e], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r50v0, types: [com.ss.ttvideoengine.TTVideoEngineImpl, com.ss.ttvideoengine.TTVideoEngineInterface, com.ss.ttvideoengine.TTVideoEngineInternal] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doParseIPAddress(com.ss.ttvideoengine.model.IVideoModel r51, com.ss.ttvideoengine.utils.Error r52) {
        /*
            Method dump skipped, instruction units count: 4649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._doParseIPAddress(com.ss.ttvideoengine.model.IVideoModel, com.ss.ttvideoengine.utils.Error):void");
    }

    public void _doPause() {
        this.mShouldPlay = false;
        this.mLogger.pause();
        _pause();
        this.mPauseStartT = SystemClock.elapsedRealtime();
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.stop();
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
    }

    public void _doPlay() {
        _initUsingHandle();
        boolean z3 = true;
        this.mShouldPlay = true;
        this.mShouldStop = false;
        this.mUserStopped = false;
        this.mAccumulatedErrorCount = 0;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.mResolutionMap);
        }
        if (this.mHasComplete) {
            this.mLogger.setIntOption(14, 1);
            this.mHasComplete = false;
        }
        EngineInstanceHolder.getInstance().add(this.mEngineWrapper);
        if (!this.mIsStartPlayAutomatically && this.mPlayTime <= 0 && !this.mPrepared) {
            z3 = false;
        }
        _play(z3);
        this.mIsPlayComplete = false;
    }

    public void _doPrepare() {
        this.mIsStartPlayAutomatically = false;
        this.mShouldPlay = false;
        this.mShouldStop = false;
        this.mUserStopped = false;
        this.mAccumulatedErrorCount = 0;
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.mResolutionMap);
        }
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setLoggerTimes(65);
        }
        _play(false);
        this.mIsPlayComplete = false;
    }

    public void _doRefreshCpu() {
        if (!(TTVideoEngine.sColdStartOptimize && this.mIsColdStart == 1) && getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_ABILITY, this.mMetrcisAbility) > 0) {
            PlayerMetrics playerMetrics = PlayerMetrics.getInstance();
            playerMetrics.setMetricsAbilityOption(getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_ABILITY, this.mMetrcisAbility));
            playerMetrics.setMetricsIntervalOption(getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_METRICS_INTERVAL, this.mMetrcisInterVal));
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                playerMetrics.beginCpuRefresh(mediaPlayer.getStringOption(MediaPlayer.MEDIA_PLAYER_OPTION_THREAD_TIDS));
                playerMetrics.refreshWhenBegin();
            }
        }
    }

    public void _doRelease() {
        EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorUnregister(this.mSerial));
        this.mShouldPlay = false;
        _stop(false, 1);
        releaseTextureRenderRef();
        this.mSourceRefreshStrategy.release();
        this.mCodecStrategyAdapter.release();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.mMediaPlayer = null;
                throw th;
            }
            this.mMediaPlayer = null;
            _clearSurface();
        }
        IABRModule iABRModule = this.mABRModule;
        if (iABRModule != null) {
            iABRModule.release();
            this.mABRModule = null;
        }
        _doReleaseCommon();
    }

    public void _doReleaseAsync() {
        if (!isInHousePlayer()) {
            release();
            return;
        }
        EngineThreadPool.addExecuteTask(new VideoInfoCollector.myVideoCollectorUnregister(this.mSerial));
        this.mShouldPlay = false;
        _stop(false, 2);
        if (this.mMediaPlayer != null) {
            if (getConfigInt(951, this.mSurfaceHolderByKernel) != 0) {
                if (this.mSurfaceHolder != null) {
                    this.mMediaPlayer.setDisplay(null);
                }
                if (this.mSurface != null) {
                    setSurfaceHook(null);
                }
            } else if (this.mSurfaceHolder != null || this.mSurface != null) {
                setSurfaceHook(null);
            }
            releaseTextureRenderRef();
        }
        this.mSourceRefreshStrategy.release();
        this.mCodecStrategyAdapter.release();
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.mAsyncPlayer = null;
        }
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        IABRModule iABRModule = this.mABRModule;
        this.mMediaPlayer = null;
        this.mABRModule = null;
        if (mediaPlayer2 != null) {
            EngineThreadPool.addExecuteTask(new MyReleaseRunnable(this, mediaPlayer2, iABRModule));
        }
        _doReleaseCommon();
    }

    public void _doReleaseCommon() {
        TTVideoEngineMonitor tTVideoEngineMonitor = this.mEngineStateMonitor;
        if (tTVideoEngineMonitor != null) {
            tTVideoEngineMonitor.stopObserve(hashCode());
        }
        EngineInstanceHolder.getInstance().remove(this.mEngineWrapper);
        NetUtils.release(this.mContext);
        mdlFetcherRemove();
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.release();
        }
        this.mTraitObjManager.removeAll();
        this.mAudioProcessor = null;
        this.mPreloaderItem = null;
        this.mIsPreloaderItem = false;
        this.mFileKey = null;
        this.mMaskInfoInterface = null;
        this.mAIBarrageInfoInterface = null;
        this.mSubInfoInterface = null;
        this.mSubPathInfo = null;
        this.mHasSetAESrcPeak = false;
        this.mHasSetAESrcLoudness = false;
        this.mHasSetAEVolumeInfo = false;
        this.mSRNotUseReason = 0;
        this.mDisplayMode = null;
        _dataLoaderRemoveEngineRef();
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.release();
            this.mIntertrustDrmHelper = null;
        }
        this.mState = 5;
        this.mLooperThread.closeEngineLooperThread();
    }

    public void _doResetByPool() {
        TTVideoEngineLog.i(logcatTag(), "_doResetByPool, Engine:" + this.mEngineWrapper);
        _ShutdownOldSource();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(1302, 0);
        }
        TTVideoEngineLog.i(logcatTag(), "templog:resetWhenReuse");
        resetAllOptions();
        TTVideoEngineMonitor tTVideoEngineMonitor = this.mEngineStateMonitor;
        if (tTVideoEngineMonitor != null) {
            tTVideoEngineMonitor.stopObserve(hashCode());
        }
        TTVideoEnginePool.getInstance().resetFinish(this.mEngineWrapper);
    }

    public void _doSetAsyncInit(boolean z3, int i7) {
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        this.mAsyncInitEnable = z3 ? 1 : 0;
        if (this.mVideoModel != null) {
            i7 = -1;
        }
        this.mCodecId = i7;
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("setAsyncInit enable:");
        sb2.append(this.mAsyncInitEnable);
        sb2.append(" codecid:");
        com.mbridge.msdk.video.bt.component.e.u(sb2, this.mCodecId, strLogcatTag);
        if (mediaPlayer == null || this.mHardwareDecodeEnablePlayer2 != 1) {
            return;
        }
        mediaPlayer.setIntOption(181, this.mAsyncInitEnable);
        mediaPlayer.setIntOption(182, this.mCodecId);
        this.mLogger.useAsyncInit(this.mAsyncInitEnable, this.mCodecId);
    }

    public void _doSetCustomHeader(String str, String str2) {
        Map<String, String> map;
        if (TextUtils.isEmpty(str) || (map = this.mHeaders) == null) {
            return;
        }
        map.put(str.substring(0, 1).toUpperCase() + str.substring(1), str2);
    }

    public void _doSetDataSource(FileDescriptor fileDescriptor) {
        _ShutdownOldSource();
        this.mPlayFd = fileDescriptor;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSourceType(6, null);
        }
    }

    public void _doSetDirectURL(String str, String[] strArr) {
        if (!Arrays.equals(this.mOriginalUrls, strArr) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) {
            com.mbridge.msdk.video.bt.component.e.A("set direct url:", str, logcatTag());
            _ShutdownOldSource();
            this.mState = 0;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mIsDirectURL = true;
        this.mDirectURL = str;
        this.mDirectUrlSrc = str;
        this.mOriginalUrls = strArr;
        this.mBufferingStartT = 0L;
        this.mFileKey = null;
        Resolution resolution = Resolution.Undefine;
        this.currentResolution = resolution;
        this.mLogger.configResolution(_resolutionToString(resolution), "");
        this.mLogger.setSourceType(1, "");
    }

    public void _doSetDirectUrlUseDataLoader(String[] strArr, String str, @Nullable String str2, long j, String[] strArr2) {
        String str3;
        if (strArr == null || strArr.length == 0 || TextUtils.isEmpty(strArr[0])) {
            TTVideoEngineLog.e(logcatTag(), "invalid urls list, it is empty");
            return;
        }
        this.mInitialUrlBeforeMdlProxy = strArr[0];
        if (TextUtils.isEmpty(str)) {
            _doSetDirectURL(strArr[0], strArr);
            this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.EmptyKey.ordinal());
        } else {
            if (getConfigInt(160, this.mDataLoaderEnable) != 0) {
                _resetUsingDataLoaderField();
                TTVideoEngineLog.i(logcatTag(), "setDirectUrlUseDataLoader key = " + str + ", videoId = " + str2);
                String str_mdlUrl = _mdlUrl(str, str2, (long) getConfigInt(161, this.mLimitMDLCacheSize), strArr, Resolution.Undefine, this.mDecryptionKey, null, null, null, j, strArr2, this.mRetryErrCnt);
                if (!this.mFileHashs.contains(str)) {
                    this.mFileHashs.add(str);
                }
                if (TextUtils.isEmpty(str_mdlUrl)) {
                    _doSetDirectURL(strArr[0], strArr);
                    str3 = str2;
                } else {
                    str3 = str2;
                    this.mVideoID = str3;
                    if (getConfigInt(606, this.mEnableDirectUrlCheck) == 1) {
                        for (String str4 : strArr) {
                            if (!URLUtil.isValidUrl(str4)) {
                            }
                        }
                        TTVideoEngineLog.e(logcatTag(), "invalid urls list, all url invalid");
                        receivedError(new Error(Error.VideoOwnPlayer, Error.InvalidUrl, "Direct url is invalid url."));
                        return;
                    }
                    _doSetDirectURL(str_mdlUrl, strArr);
                    StrategyHelper.buildMediaInfo(this.mMediaInfoMap, str3, str, strArr);
                }
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setProxyUrl(str_mdlUrl);
                }
                this.mVideoID = str3;
            }
            _doSetDirectURL(strArr[0], strArr);
            this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
        }
        str3 = str2;
        this.mVideoID = str3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:1098:0x1026  */
    /* JADX WARN: Removed duplicated region for block: B:885:0x0d06  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void _doSetIntOption(int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 6428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl._doSetIntOption(int, int):void");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void _doSetIntOption2(int i7, int i9) {
        int i10 = i9;
        switch (i7) {
            case 4:
                this.mLayoutType = i10;
                if (this.mTextureSurface == null) {
                    MediaPlayer mediaPlayer = this.mMediaPlayer;
                    if (mediaPlayer != null) {
                        mediaPlayer.setIntOption(36, i10);
                    }
                } else {
                    setTextureLayoutMode(i10);
                }
                break;
            case 5:
                if ((i10 == 1 || i10 == 2) && !FeatureManager.hasPermission("vr_panorama")) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, logcatTag());
                    return;
                }
                this.mRenderType = i10;
                MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setIntOption(56, i10);
                }
                break;
            case 6:
                if (i10 != 0) {
                    _doSetStringOption2(1000, "h265");
                }
                break;
            case 7:
                this.mHasSetHardWare = true;
                MediaPlayer mediaPlayer3 = this.mAsyncPlayer;
                if (mediaPlayer3 == null) {
                    mediaPlayer3 = this.mMediaPlayer;
                }
                this.mHardwareDecodeEnablePlayer2 = i10;
                this.mSettedKeys.add(Integer.valueOf(i7));
                com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("hardware enable = "), this.mHardwareDecodeEnablePlayer2, logcatTag());
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setIntOption(59, i10);
                }
                break;
            case 12:
                if (DataLoaderHelper.getDataLoader().getIntValue(12) == 200) {
                    i10 = 0;
                }
                this.mNetworkTimeout = i10;
                MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setIntOption(9, TTVideoEngineInterface.PLAYER_TIME_BASE * i10);
                }
                this.mLogger.setIntOption(25, i10);
                break;
            case 20:
                this.mDisableAccurateStart = i10;
                this.mLogger.setDisableAccurateStart(i10);
                MediaPlayer mediaPlayer5 = this.mMediaPlayer;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.setIntOption(133, i10);
                }
                break;
            case 21:
                if (i10 != 1) {
                    this.mUseVideoModelCache = false;
                } else {
                    this.mUseVideoModelCache = true;
                    this.mVideoModelCache = VideoModelCache.getInstance();
                    VideoModelDBManager.getInstance(this.mContext);
                }
                break;
            case 22:
                VideoModelCache videoModelCache = this.mVideoModelCache;
                if (videoModelCache != null) {
                    videoModelCache.setTimeOutInSec(i10);
                }
                break;
            case 23:
                VideoModelCache videoModelCache2 = this.mVideoModelCache;
                if (videoModelCache2 != null) {
                    videoModelCache2.setCacheNb(i10);
                }
                break;
            case 29:
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR /* 494 */:
                if (!FeatureManager.hasPermission("abr")) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, logcatTag());
                    return;
                }
                this.mEnableABR = i10;
                _doEnableABR();
                MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                if (mediaPlayer6 != null) {
                    mediaPlayer6.setIntOption(172, this.mEnableABR);
                }
                break;
                break;
            case 31:
                MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                if (mediaPlayer7 != null) {
                    mediaPlayer7.setIntOption(59, i10);
                }
                break;
            case 199:
                this.mUseTextureRender = i10;
                DisplayMode displayMode = this.mDisplayMode;
                if (displayMode != null) {
                    displayMode.setEnable(i10 == 0);
                }
                if (i10 == 1) {
                    MediaPlayer mediaPlayer8 = this.mAsyncPlayer;
                    if (mediaPlayer8 == null) {
                        mediaPlayer8 = this.mMediaPlayer;
                    }
                    if (mediaPlayer8 != null && this.mTextureSurface == null && (this.mEngineConfig.getIntOption(TTVideoEngineInterface.PLAYER_OPTION_VC2_LOWER_RENDER_CAPACITY) <= 0 || this.mHardwareDecodeEnablePlayer2 != 0 || this.mRenderType != 5)) {
                        setupTextureRender();
                        VideoSurface videoSurface = this.mTextureSurface;
                        if (videoSurface != null) {
                            videoSurface.updateTexDimension(getVideoWidth(), getVideoHeight());
                        }
                        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                        if (surfaceHolder == null) {
                            Surface surface = this.mSurface;
                            if (surface != null) {
                                setSurfaceHook(surface);
                            }
                        } else {
                            setSurfaceHook(surfaceHolder.getSurface());
                        }
                    }
                }
                break;
            case 201:
                this.mTestNetSpeedDiff = i10;
                if (i10 < 500) {
                    this.mTestNetSpeedDiff = 500;
                    TTVideoEngineLog.e(TAG, "setIntOption: netspeed diff is less than 500ms,set it to 500ms");
                }
                MediaPlayer mediaPlayer9 = this.mMediaPlayer;
                if (mediaPlayer9 != null) {
                    mediaPlayer9.setIntOption(66, this.mTestNetSpeedDiff);
                }
                break;
            case 206:
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.didSentEvent(i10);
                }
                break;
            case 301:
                if (!FeatureManager.hasPermission("pcdn")) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, logcatTag());
                    return;
                }
                this.mP2PCDNType = i10;
                break;
            case 320:
            case 472:
                this.mOutputLog = i10;
                MediaPlayer mediaPlayer10 = this.mMediaPlayer;
                if (mediaPlayer10 != null) {
                    mediaPlayer10.setIntOption(223, i10);
                }
                DataLoaderHelper.getDataLoader().setIntValue(512, i10);
                break;
            case 322:
                this.mNotifyBufferingDirectly = i10;
                MediaPlayer mediaPlayer11 = this.mMediaPlayer;
                if (mediaPlayer11 != null) {
                    mediaPlayer11.setIntOption(211, i10);
                }
                this.mLogger.setIntOption(26, i10);
                break;
            case 341:
                this.mPlayerViewWidth = i10;
                IABRModule iABRModule = this.mABRModule;
                if (iABRModule != null) {
                    iABRModule.setIntOptionForKey(6, i10);
                }
                IVideoEventLogger iVideoEventLogger2 = this.mLogger;
                if (iVideoEventLogger2 != null) {
                    iVideoEventLogger2.setPlayerViewSize(i10, 0);
                }
                break;
            case 342:
                this.mPlayerViewHeight = i10;
                IABRModule iABRModule2 = this.mABRModule;
                if (iABRModule2 != null) {
                    iABRModule2.setIntOptionForKey(7, i10);
                }
                IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                if (iVideoEventLogger3 != null) {
                    iVideoEventLogger3.setPlayerViewSize(0, i10);
                }
                break;
            case 372:
                this.mCloseRenderStartMsgOnSwitchResolutionDone = i10 != 0;
                break;
            case 411:
                TTPlayerConfiger.setValue(24, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_SET_VOICE /* 430 */:
                this.mVoiceType = i10;
                MediaPlayer mediaPlayer12 = this.mMediaPlayer;
                if (mediaPlayer12 != null) {
                    mediaPlayer12.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, i10);
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_h266 /* 432 */:
                if (i10 != 0) {
                    _doSetStringOption2(1000, "h266");
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_AUDIO_PROCESSOR_ASYNC /* 442 */:
                this.mAsyncSetAudioProcessor = i10;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_HLS_CHOOSE_STREAM_ASYNC /* 444 */:
                this.mAsyncSetHLSChooseStream = i10;
                break;
            case 460:
                this.mHardwareDropNonRef = i10;
                MediaPlayer mediaPlayer13 = this.mMediaPlayer;
                if (mediaPlayer13 != null) {
                    mediaPlayer13.setIntOption(252, i10);
                }
                this.mLogger.setIntOption(32, this.mHardwareDropNonRef);
                break;
            case 470:
                TTVideoEngineConfig.openPerformanceUtils = i10 == 1;
                break;
            case 471:
                return;
            case 480:
                if (!FeatureManager.hasPermission(FeatureManager.AUDIO_ONLY)) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, logcatTag());
                    return;
                }
                this.mRadioModeEnable = i10;
                this.mLastSwitchRadioModeTime = System.currentTimeMillis();
                MediaPlayer mediaPlayer14 = this.mMediaPlayer;
                if (mediaPlayer14 != null) {
                    mediaPlayer14.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, i10);
                }
                this.mLogger.setIntOption(45, i10);
                this.mLogger.setIntOption(11, i10);
                if (!shouldStartTextureRenderCheck()) {
                    VideoSurface videoSurface2 = this.mTextureSurface;
                    if (videoSurface2 != null && i10 == 1) {
                        videoSurface2.setIntOption(33, 0);
                    }
                } else {
                    this.mTextureSurface.setIntOption(33, 1);
                }
                break;
                break;
            case 504:
                this.mABRSwitchCSModel = i10;
                ABRConfig.setSwitchModel(i9);
                break;
            case 505:
                this.mABRStartupModel = i10;
                ABRConfig.setStartupModel(i9);
                break;
            case 506:
                this.mABRFixedLevel = i10;
                ABRConfig.setFixedLevel(i9);
                break;
            case 510:
                if (!FeatureManager.hasPermission(FeatureManager.SUBTITLE_MASK)) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, logcatTag());
                    return;
                }
                this.mEnableMaskThread = i10;
                IVideoEventLogger iVideoEventLogger4 = this.mLogger;
                if (iVideoEventLogger4 != null) {
                    iVideoEventLogger4.setIntOption(46, i10);
                }
                break;
                break;
            case 521:
                this.mStandAlongAbrStartUp = i10;
                if (i10 > 0 && this.mEnableABR == 0 && this.mEnableHlsABR == 0) {
                    TTVideoEngine.sABRAlgorithmType = 4;
                }
                break;
            case 522:
                this.mEnableSpeedReport = i10 != 0;
                this.mLogger.setIntOption(18, i10);
                break;
            case 523:
                TTVideoEngine.sReportSpeedInfoMaxWindowSize = i10;
                this.mLogger.setIntOption(19, i10);
                break;
            case 530:
                this.mCurrentSubId = i10;
                MediaPlayer mediaPlayer15 = this.mMediaPlayer;
                if (mediaPlayer15 != null && this.mLogger != null) {
                    mediaPlayer15.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, i10);
                    this.mLogger.addSubtitleSwitchTime();
                }
                break;
            case 533:
                this.mEnableSub = i10;
                MediaPlayer mediaPlayer16 = this.mMediaPlayer;
                if (mediaPlayer16 != null) {
                    mediaPlayer16.setIntOption(618, i10);
                }
                IVideoEventLogger iVideoEventLogger5 = this.mLogger;
                if (iVideoEventLogger5 != null) {
                    iVideoEventLogger5.setIntOption(49, i10);
                }
                break;
            case 534:
                if (!FeatureManager.hasPermission(FeatureManager.SUBTITLE_MASK)) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, logcatTag());
                    return;
                }
                this.mEnableSubThread = i10;
                IVideoEventLogger iVideoEventLogger6 = this.mLogger;
                if (iVideoEventLogger6 != null) {
                    iVideoEventLogger6.setIntOption(47, i10);
                }
                break;
                break;
            case 574:
                this.mABRStartupSpeedType = i10;
                GracieSelector.setSpeedType(i9);
                break;
            case 596:
                if (isPlayerSupportSeekMode()) {
                    this.mSeekMode = i10;
                }
                break;
            case 604:
                this.mEnableNetLevel = i10 <= 0 ? 0 : 1;
                IVideoEventLogger iVideoEventLogger7 = this.mLogger;
                if (iVideoEventLogger7 != null) {
                    iVideoEventLogger7.setIntOption(22, i10);
                }
                break;
            case 605:
                IVideoEventLogger iVideoEventLogger8 = this.mLogger;
                if (iVideoEventLogger8 != null) {
                    iVideoEventLogger8.setIntOption(23, i10);
                }
                break;
            case 612:
                this.mIsPreDecodeAutoPause = i10 != 0;
                break;
            case 617:
                IVideoEventLogger iVideoEventLogger9 = this.mLogger;
                if (iVideoEventLogger9 != null) {
                    iVideoEventLogger9.setIntOption(52, i10);
                }
                break;
            case 618:
                IVideoEventLogger iVideoEventLogger10 = this.mLogger;
                if (iVideoEventLogger10 != null) {
                    iVideoEventLogger10.setIntOption(126, i10);
                }
                break;
            case 621:
                this.mLogger.setIntOption(177, i10);
                break;
            case 654:
                this.mSyncUpdateSurface = i10;
                VideoSurface videoSurface3 = this.mTextureSurface;
                if (videoSurface3 != null) {
                    videoSurface3.setIntOption(9, i10);
                }
                break;
            case 673:
                this.mEnableOutletDropLimit = i10 == 1;
                MediaPlayer mediaPlayer17 = this.mMediaPlayer;
                if (mediaPlayer17 != null) {
                    mediaPlayer17.setIntOption(149, i10);
                }
                this.mLogger.setIntOption(97, this.mEnableOutletDropLimit ? 1 : 0);
                break;
            case 704:
                this.mLogger.setIntOption(100, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_TEXTURE_RENDER_NO_RENDER_CHECK /* 708 */:
                this.mEnableTextureRenderNoRenderCheck = i10;
                VideoSurface videoSurface4 = this.mTextureSurface;
                if (videoSurface4 != null) {
                    videoSurface4.setIntOption(34, i10);
                }
                break;
            case 710:
                this.mEnableTmpLog = i10;
                this.mLogger.setIntOption(112, i10);
                break;
            case 724:
                IVideoEventLogger iVideoEventLogger11 = this.mLogger;
                if (iVideoEventLogger11 != null) {
                    iVideoEventLogger11.setVrScreenRefreshRate(i10);
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_SETSURFACE_TIMEOUT_CREATED /* 740 */:
                TTVideoEngineConfig.setSurfaceTimeoutForCreated = i10;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_SETSURFACE_TIMEOUT_DESTROY /* 741 */:
                TTVideoEngineConfig.setSurfaceTimeoutForDestroy = i10;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_FETCH_WITH_ABILITY_OPTION /* 743 */:
                this.mFetchWithAbilityOption = i10 == 1;
                break;
            case 802:
                if (i10 > 0) {
                    this.mRetryErrCnt = i10;
                }
                break;
            case 1001:
                if (!FeatureManager.hasPermission("abr")) {
                    com.mbridge.msdk.video.bt.component.e.r("set int option failed key:", i7, " value:", i10, TAG);
                    return;
                }
                this.mEnableHlsABR = i10;
                _doEnableABR();
                MediaPlayer mediaPlayer18 = this.mMediaPlayer;
                if (mediaPlayer18 != null) {
                    mediaPlayer18.setIntOption(180, this.mEnableHlsABR);
                }
                break;
                break;
            case 1072:
                TTVideoEngineConfig.setEGLBitDepth = i10;
                break;
            case 1074:
                this.mLogger.setDuration(i10);
                break;
            case 1133:
                this.mEnableSetupMediaCodec = i10 > 0;
                break;
            case 1135:
                this.mSetSurfaceDirectly = i10;
                break;
            case 1206:
                IVideoEventLogger iVideoEventLogger12 = this.mLogger;
                if (iVideoEventLogger12 != null) {
                    iVideoEventLogger12.setIntOption(129, i10);
                }
                break;
            case 1207:
                IVideoEventLogger iVideoEventLogger13 = this.mLogger;
                if (iVideoEventLogger13 != null) {
                    iVideoEventLogger13.setIntOption(130, i10);
                }
                break;
            case 1208:
                IVideoEventLogger iVideoEventLogger14 = this.mLogger;
                if (iVideoEventLogger14 != null) {
                    iVideoEventLogger14.setIntOption(131, i10);
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_BASH_RETRY_RESTART_PLAYER /* 1225 */:
                this.mBashRetryRestartPlayer = i10 == 1;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR_AGGRESSIVE_PORTRIT_LOW_BIT /* 1413 */:
                this.mABREnableAggressivePortraitLowBit = i10;
                break;
            case 1502:
                this.mOutputLog = i10;
                MediaPlayer mediaPlayer19 = this.mMediaPlayer;
                if (mediaPlayer19 != null) {
                    mediaPlayer19.setIntOption(223, i10);
                }
                break;
            case 1503:
                this.mEnableTextureRenderNativeWindow = i10;
                VideoSurface videoSurface5 = this.mTextureSurface;
                if (videoSurface5 != null) {
                    videoSurface5.setIntOption(150, i10);
                }
                break;
            case 1600:
                this.mEnableFrameCallbackInRenderThread = i10;
                VideoSurface videoSurface6 = this.mTextureSurface;
                if (videoSurface6 != null) {
                    videoSurface6.setIntOption(149, i10);
                }
                break;
            case 4006:
                MediaPlayer mediaPlayer20 = this.mMediaPlayer;
                if (mediaPlayer20 != null) {
                    if (i10 != 0) {
                        mediaPlayer20.setIntOption(4006, this.mEngineConfig.getIntOption(4007));
                    } else {
                        mediaPlayer20.setIntOption(4006, this.mEngineConfig.getIntOption(4008));
                    }
                }
                break;
            case 4011:
                this.mDecoderRenderVC2PreCreateRender = i10;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_VC2_THREAD_PRIORITY /* 4012 */:
                TTPlayerConfiger.setValue(34, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_VC2_THREAD_PRIORITY_VALUE /* 4013 */:
                TTPlayerConfiger.setValue(35, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_VC2_THREAD_PRIORITY_LITE /* 4015 */:
                TTPlayerConfiger.setValue(36, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_VC2_DYNAMIC_CONTROL /* 4019 */:
                this.mVC2DynamicControl = i10;
                if (((i10 & 8) == 8 && this.mHardwareDecodeEnablePlayer2 <= 0) || (i10 & 8) != 8) {
                    if ((i10 & 2) == 2) {
                        this.mEngineConfig.setIntOption(685, 1);
                    }
                    if ((this.mVC2DynamicControl & 4) == 4) {
                        TTPlayerConfiger.setValue(34, 1);
                    }
                }
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_VC2_STACKSIZE_OPT /* 4020 */:
                TTPlayerConfiger.setValue(39, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_VC2_STACKSIZE_VALUE /* 4021 */:
                TTPlayerConfiger.setValue(40, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_SURFACE_HASHMAP_JUDGEMENT /* 4025 */:
                this.mEnableSurfaceHashmapJudgement = i10;
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_ENABLE_VC2_DEC_POOL /* 4100 */:
                TTPlayerConfiger.setValue(41, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_GET_VC2_DEC_POOL_SIZE /* 4101 */:
                TTPlayerConfiger.setValue(42, i10);
                break;
            case TTVideoEngineInterface.PLAYER_OPTION_DISABLE_THREAD_POOL_USING /* 4200 */:
                this.mDisableThreadPoolUsing = i10;
                break;
            case 5001:
                MediaPlayer mediaPlayer21 = this.mMediaPlayer;
                if (mediaPlayer21 != null && mediaPlayer21.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5001, i10);
                }
                this.mExoRenderReadyMs = i10;
                break;
            case 5002:
                MediaPlayer mediaPlayer22 = this.mMediaPlayer;
                if (mediaPlayer22 != null && mediaPlayer22.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5002, i10);
                }
                this.mExoConsecutiveFailNum = i10;
                break;
            case 5003:
                MediaPlayer mediaPlayer23 = this.mMediaPlayer;
                if (mediaPlayer23 != null && mediaPlayer23.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5003, i10);
                }
                this.mExoCodecReusable = i10;
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE /* 5004 */:
                MediaPlayer mediaPlayer24 = this.mMediaPlayer;
                if (mediaPlayer24 != null && mediaPlayer24.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE, i10);
                }
                this.mExoCodecAsyncInitEnable = i10;
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER /* 5005 */:
                MediaPlayer mediaPlayer25 = this.mMediaPlayer;
                if (mediaPlayer25 != null && mediaPlayer25.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER, i10);
                }
                this.mExoAllowMediaCodecHelper = i10;
                break;
            default:
                super.setIntOption(i7, i9);
                break;
        }
        TTVideoEngineLog.i(logcatTag(), "set int op key:" + i7 + " value:" + i10);
    }

    public void _doSetLocalURL(String str) {
        if (str != null && !str.equals(this.mLocalURL) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) {
            TTVideoEngineLog.i(logcatTag(), "set local url:".concat(str));
            _ShutdownOldSource();
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mFirstURL = true;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mIsLocal = true;
        this.mLocalURL = str;
        this.mBufferingStartT = 0L;
        this.mLogger.setSourceType(0, "");
        this.mFileKey = null;
        Resolution resolution = Resolution.Undefine;
        this.currentResolution = resolution;
        this.mLogger.configResolution(_resolutionToString(resolution), "");
    }

    public void _doSetLongOption(int i7, long j) {
        if (this.mConfigCenterVersion > 0) {
            _doSetLongOption2(i7, j);
            return;
        }
        if (ConfigItemFactory.isCommonPlayerOption(i7)) {
            this.mOptionHolder.setLongOption(i7, j);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setLongOption(i7, j);
            }
        }
        if (i7 != 440) {
            if (i7 == 709) {
                this.mPrecisePausePts = j;
                MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setLongOption(668, j);
                }
            } else if (i7 != 725) {
                super.setLongOption(i7, j);
            } else {
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setVrHeadMovementDelay(j);
                }
            }
        } else if (j > 0) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.mAudioProcessor = nativeAudioProcessor;
            nativeAudioProcessor.setNativeWrapper(j);
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null) {
                ((MediaPlayerWrapper) mediaPlayer3).setAudioProcessor(this.mAudioProcessor);
            }
        }
        TTVideoEngineLog.i(logcatTag(), "set long option key:" + i7 + ",value:" + j);
    }

    public void _doSetLongOption2(int i7, long j) {
        if (i7 != 440) {
            if (i7 != 725) {
                super.setLongOption(i7, j);
            } else {
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setVrHeadMovementDelay(j);
                }
            }
        } else if (j > 0) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.mAudioProcessor = nativeAudioProcessor;
            nativeAudioProcessor.setNativeWrapper(j);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(this.mAudioProcessor);
            }
        }
        TTVideoEngineLog.i(logcatTag(), "set long option key:" + i7 + ",value:" + j);
    }

    public void _doSetLooping(boolean z3) {
        super.setLooping(z3);
        this.mLogger.setLooping(z3);
    }

    public void _doSetObjectOption(int i7, Object obj) {
        if (i7 != 441) {
            if (i7 == 443 && obj != null && (obj instanceof TTVideoEnginePlayHLSChooseStreamCallback)) {
                this.mHLSChooseStreamCb = (TTVideoEnginePlayHLSChooseStreamCallback) obj;
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
                    return;
                }
                return;
            }
            return;
        }
        if (obj == null || !(obj instanceof AudioProcessor)) {
            return;
        }
        AudioProcessor audioProcessor = (AudioProcessor) obj;
        this.mAudioProcessor = audioProcessor;
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 != null) {
            ((MediaPlayerWrapper) mediaPlayer2).setAudioProcessor(audioProcessor);
        }
    }

    public void _doSetPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        boolean zIsExpired = tTVideoEnginePlayItem.isExpired();
        if (TextUtils.isEmpty(tTVideoEnginePlayItem.playURL) || zIsExpired) {
            setVideoID(tTVideoEnginePlayItem.vid);
            return;
        }
        _ShutdownOldSource();
        if (!tTVideoEnginePlayItem.equals(this.mPlayItem)) {
            if (this.mPlayItem != null) {
                _reset();
            }
            this.mIsPlayItem = true;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mAPIString = null;
        }
        this.mStarted = false;
        this.mPlayItem = tTVideoEnginePlayItem;
        this.mBufferingStartT = 0L;
        Resolution resolution = tTVideoEnginePlayItem.resolution;
        if (resolution != null) {
            this.currentResolution = resolution;
        }
        String str = tTVideoEnginePlayItem.vid;
        this.mVideoID = str;
        this.mLogger.setSourceType(2, str);
        this.mFileKey = null;
    }

    public void _doSetPlaybackParams(PlaybackParams playbackParams) {
        super.setPlaybackParams(playbackParams);
        if (playbackParams != null && playbackParams.getSpeed() != -1.0f) {
            this.mSRStrategy.updateConfig(SRStrategyConfig.newConfig().setIsSpeed(((int) (playbackParams.getSpeed() * 100.0f)) != 100));
        }
        if (this.mMediaPlayer != null && this.mSRStrategy.getSRStrategyMode() == 0 && this.mHasFirstFrameShown) {
            this.mTextureSrOpen = this.mSRStrategy.isSRSatisfied() ? 1 : 0;
            int sRNotUseReason = this.mSRStrategy.getSRNotUseReason();
            this.mSRNotUseReason = sRNotUseReason;
            doOpenSR(this.mTextureSrOpen, sRNotUseReason);
        }
        if (playbackParams != null) {
            this.mLogger.setPlaybackParams(playbackParams);
        }
    }

    public void _doSetPlayerSurface(Surface surface, int i7) {
        _doSetPlayerSurfaceTimeOut(surface, i7, 0);
    }

    public void _doSetPlayerSurfaceTimeOut(Surface surface, int i7, int i9) {
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (mediaPlayer != null) {
            if (surface == null) {
                ((MediaPlayerWrapper) mediaPlayer).setSurfaceTimeOut(null, i9);
                return;
            }
            if (i7 == 1) {
                ((MediaPlayerWrapper) mediaPlayer).setSurfaceTimeOut(surface, i9);
                this.mLogger.setPlayerSurface(surface.toString());
                return;
            }
            MediaPlayerWrapper mediaPlayerWrapper = (MediaPlayerWrapper) mediaPlayer;
            Surface surface2 = this.mTextureSurface;
            if (surface2 == null) {
                surface2 = surface;
            }
            mediaPlayerWrapper.setSurfaceTimeOut(surface2, i9);
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                surface = videoSurface;
            }
            iVideoEventLogger.setPlayerSurface(surface.toString());
        }
    }

    public void _doSetPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        int i7 = tTAVPreloaderItem.mResolution;
        if (i7 == 0) {
            this.currentResolution = Resolution.Standard;
        } else if (i7 == 1) {
            this.currentResolution = Resolution.High;
        } else if (i7 == 2) {
            this.currentResolution = Resolution.SuperHigh;
        } else if (i7 == 3) {
            this.currentResolution = Resolution.ExtremelyHigh;
        } else {
            if (i7 != 4) {
                setVideoID(tTAVPreloaderItem.mVideoID);
                return;
            }
            this.currentResolution = Resolution.FourK;
        }
        _ShutdownOldSource();
        TTAVPreloaderItem tTAVPreloaderItem2 = this.mPreloaderItem;
        if (tTAVPreloaderItem2 != null && !tTAVPreloaderItem2.equals(tTAVPreloaderItem)) {
            _reset();
            this.mIsLocal = false;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mFetcher = null;
            this.mAPIString = null;
        }
        this.mStarted = false;
        this.mIsPreloaderItem = true;
        this.mPreloaderItem = tTAVPreloaderItem;
        this.mBufferingStartT = 0L;
        String str = tTAVPreloaderItem.mVideoID;
        this.mVideoID = str;
        this.mLogger.setSourceType(3, str);
        this.mFileKey = null;
        TTVideoEngineLog.i(logcatTag(), "set preloaderitem");
    }

    public void _doSetStringOption(int i7, String str) {
        if (this.mConfigCenterVersion > 0) {
            _doSetStringOption2(i7, str);
            return;
        }
        if (ConfigItemFactory.isCommonPlayerOption(i7)) {
            this.mOptionHolder.setStringOption(i7, str);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setStringOption(i7, str);
            }
        }
        if (i7 == 355) {
            this.mAEConfigJson = str;
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setStringOption(1158, str);
            }
        } else if (i7 == 549) {
            this.mSubVersions = str;
        } else if (i7 == 659) {
            this.mClassLoaderState = str;
        } else if (i7 == 662) {
            this.mCheckInfoString = str;
        } else if (i7 == 715) {
            this.mLogger.setStringOption(113, str);
        } else if (i7 != 957) {
            if (i7 == 1000) {
                this.mSettedKeys.add(Integer.valueOf(i7));
                this.mCodecType = str;
            } else if (i7 == 1205) {
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setStringOption(128, str);
                    if ("get existing from EnginePool".equals(str) || "new by EnginePool".equals(str)) {
                        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_IS_FROM_ENGINEPOOL, 1);
                    }
                }
            } else if (i7 == 360) {
                this.mVolumeInfoJson = str;
            } else if (i7 == 361) {
                this.mAEGraphConfig = str;
            } else if (i7 == 531) {
                this.mSubHostName = str;
            } else if (i7 != 532) {
                switch (i7) {
                    case 538:
                        this.mABR4GMaxResolutionQuality = str;
                        break;
                    case 539:
                        this.mWifiDefaultResolutionQuality = str;
                        break;
                    case 540:
                        this.mStartupMaxBitRateQuality = str;
                        break;
                    default:
                        switch (i7) {
                            case 545:
                                this.mDowngradeResolutionQuality = str;
                                break;
                            case 546:
                                this.mSubIds = str;
                                break;
                            case 547:
                                this.mSubFormat = str;
                                break;
                            default:
                                switch (i7) {
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_LOAD_CONFIG /* 1410 */:
                                        this.mPlayLoadConfig = str;
                                        break;
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG /* 1411 */:
                                        this.mPlayRangeConfig = str;
                                        break;
                                    case TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_BUFFER_CONFIG /* 1412 */:
                                        this.mPlayBufferConfig = str;
                                        break;
                                    default:
                                        super.setStringOption(i7, str);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.mSubLanIds = str;
            }
        } else if (!this.mPrivCodecName.contains(str)) {
            this.mPrivCodecName.add(str);
        }
        TTVideoEngineLog.i(logcatTag(), "set string option key:" + i7 + " value:" + str);
    }

    public void _doSetStringOption2(int i7, String str) {
        if (i7 == 532) {
            this.mSubLanIds = str;
        } else if (i7 == 549) {
            this.mSubVersions = str;
        } else if (i7 == 659) {
            this.mClassLoaderState = str;
        } else if (i7 == 715) {
            this.mLogger.setStringOption(113, str);
        } else if (i7 != 957) {
            if (i7 != 1205) {
                super.setStringOption(i7, str);
            } else {
                IVideoEventLogger iVideoEventLogger = this.mLogger;
                if (iVideoEventLogger != null) {
                    iVideoEventLogger.setStringOption(128, str);
                    if ("get existing from EnginePool".equals(str) || "new by EnginePool".equals(str)) {
                        this.mLogger.addFeature(IVideoEventLogger.FEATURE_KEY_IS_FROM_ENGINEPOOL, 1);
                    }
                }
            }
        } else if (!this.mPrivCodecName.contains(str)) {
            this.mPrivCodecName.add(str);
        }
        TTVideoEngineLog.i(logcatTag(), "set string option key:" + i7 + " value:" + str);
    }

    /* JADX INFO: renamed from: _doSetSurface, reason: merged with bridge method [inline-methods] */
    public void lambda$_setSurfaceSync$4(Surface surface) {
        IVideoEventLogger iVideoEventLogger;
        this.mSurface = surface;
        if (surface != null && (iVideoEventLogger = this.mLogger) != null && !this.mHasFirstFrameShown) {
            iVideoEventLogger.setSurface(surface.toString());
        }
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (mediaPlayer != null) {
            setSurfaceHook(this.mSurface);
        }
    }

    public void _doSetSurfaceHolder(SurfaceHolder surfaceHolder, boolean z3) {
        IPlayDurationManager iPlayDurationManager;
        if (z3 && (iPlayDurationManager = this.mPlayDuration) != null) {
            iPlayDurationManager.stop();
        }
        SurfaceHolder surfaceHolder2 = this.mSurfaceHolder;
        TTVideoEngineSurfaceCallback tTVideoEngineSurfaceCallback = this.mSurfaceCallback;
        if (tTVideoEngineSurfaceCallback != null && surfaceHolder2 != null) {
            TTVideoEngineLog.d(logcatTag(), "remove callback:" + this.mSurfaceCallback + ", surfaceholder:" + surfaceHolder + ", mSurface:" + this.mSurface + ", mSurfaceHolder:" + this.mSurfaceHolder);
            tTVideoEngineSurfaceCallback.reset();
            surfaceHolder2.removeCallback(tTVideoEngineSurfaceCallback);
            this.mSurfaceCallback = null;
        }
        this.mSurfaceHolder = surfaceHolder;
        if (getConfigInt(951, this.mSurfaceHolderByKernel) != 0) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                this.mLogger.setSurfaceSourceType(IVideoEventLogger.SET_SURFACE_TYPE_EXTERNAL);
                this.mLogger.setSurfaceBegin();
                mediaPlayer.setDisplay(surfaceHolder);
                this.mLogger.setSurfaceEnd();
                if (surfaceHolder != null) {
                    this.mLogger.setSurface(surfaceHolder.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (surfaceHolder == null) {
            setSurfaceHook(null);
            return;
        }
        Surface surface = surfaceHolder.getSurface();
        addSurfaceCallback(surfaceHolder);
        setSurfaceHook(surface);
        if (surface != null) {
            this.mLogger.setSurface("SurfaceHolderWithSurface@" + surface.toString());
        }
        setSurfaceDimensionsToTextureRender();
    }

    public void _doSetSurfaceTimeOut(Surface surface, int i7) {
        IVideoEventLogger iVideoEventLogger;
        this.mSurface = surface;
        if (surface != null && (iVideoEventLogger = this.mLogger) != null && !this.mHasFirstFrameShown) {
            iVideoEventLogger.setSurface(surface.toString());
        }
        MediaPlayer mediaPlayer = this.mAsyncPlayer;
        if (mediaPlayer == null) {
            mediaPlayer = this.mMediaPlayer;
        }
        if (mediaPlayer != null) {
            setSurfaceHookTimeOut(this.mSurface, i7);
        }
    }

    public void _doSetTestSpeedEnable(int i7) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(79, i7);
        }
    }

    public void _doSetTraitObject(int i7, TraitObject traitObject) {
        this.mTraitObjManager.put(i7, traitObject);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            ((MediaPlayerWrapper) mediaPlayer).setTraitObject(i7, traitObject);
        }
    }

    public void _doSetVideoID(String str) {
        if (str != null && !str.equals(this.mVideoID) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) {
            TTVideoEngineLog.i(logcatTag(), "set video id:".concat(str));
            _ShutdownOldSource();
            this.mIsLocal = false;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mVideoID = str;
        this.mBufferingStartT = 0L;
        this.mLogger.setSourceType(5, str);
        this.mFileKey = null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void _doSetVideoModel(IVideoModel iVideoModel) {
        String videoRefStr = iVideoModel.getVideoRefStr(2);
        if (TextUtils.isEmpty(videoRefStr)) {
            TTVideoEngineLog.i(logcatTag(), "_doSetVideoModel vid is empty");
            return;
        }
        if (!iVideoModel.equals(this.mVideoModel) && (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 1L) || this.mEngineHasUsed)) {
            TTVideoEngineLog.i(logcatTag(), "_doSetVideoModel VideoModel is new");
            _ShutdownOldSource();
            this.mIsLocal = false;
            this.mFirstURL = true;
            this.mFirstIP = true;
            this.mFirstHost = true;
            this.mState = 0;
            this.mUserStopped = false;
            this.mLastPlaybackTime = 0;
            this.mFetcher = null;
            this.mAPIString = null;
        }
        this.mEngineHasUsed = true;
        this.mStarted = false;
        this.mVideoModel = iVideoModel;
        this.mKeyseed = iVideoModel.getVideoRefStr(218);
        String videoRefStr2 = this.mVideoModel.getVideoRefStr(217);
        this.mFallbackAPI = videoRefStr2;
        if (!TextUtils.isEmpty(videoRefStr2)) {
            this.mLogger.setIntOption(172, 1);
        }
        this.mVideoModelVersion = this.mVideoModel.getVideoRefInt(9);
        this.mVideoModel.setUpResolution(this.mResolutionMap);
        this.mVideoID = videoRefStr;
        boolean zHasFormat = this.mVideoModel.hasFormat(IVideoModel.Format.DASH);
        this.mIsDashSource = zHasFormat;
        this.mDashEnabled = zHasFormat;
        this.mEngineConfig.setIntOption(17, zHasFormat ? 1 : 0);
        mdlFetcherStore();
        this.mIsFeedInfo = true;
        this.mBufferingStartT = 0L;
        this.mLogger.setSourceType(4, this.mVideoID);
        this.mLogger.setFeed(iVideoModel);
        this.mFileKey = null;
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("set video model, fallback api:");
        sb2.append(this.mFallbackAPI);
        sb2.append(",keyseed:");
        com.mbridge.msdk.video.bt.component.e.C(sb2, this.mKeyseed, strLogcatTag);
        if (this.mEnableTmpLog == 1) {
            showLongLog(this.mVideoModel.toMediaInfoJsonString());
        }
    }

    public void _doStart() {
        this.mShouldPlay = true;
        this.mShouldStop = false;
        this.mUserStopped = false;
        this.mAccumulatedErrorCount = 0;
        _play(true);
        this.mIsPlayComplete = false;
    }

    public void _doStop() {
        int i7;
        _stop(true, 0);
        int configInt = getConfigInt(991, this.mAutoDisconnectedCpu);
        if (configInt == 1) {
            boolean z_checkRefreshSurface = _checkRefreshSurface();
            this.mRefreshSurfaceFlag = z_checkRefreshSurface;
            if (z_checkRefreshSurface) {
                _refreshSurface();
            } else {
                this.mRefreshSurfaceDone = false;
            }
        }
        if (getConfigInt(27, this.mCleanWhenStop) > 0) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.reset();
                this.mPrepared = false;
            }
            int configInt2 = getConfigInt(542, this.mCleanSurfaceWhenReset);
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null && this.mTextureSurface != null && (configInt2 > 0 || (configInt == 1 && this.mRefreshTextureSurface))) {
                mediaPlayer2.setSurface(null);
            }
            if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_DECODERRENDER_CLEAR_TEXTURERENDERREF, this.mDecoderRenderClearTextureRenderRef) > 0 && (i7 = this.mVideoCodecType) > 0 && i7 != 2) {
                releaseTextureRenderRef();
            }
            if (configInt == 1 && this.mRefreshTextureSurface) {
                releaseTextureRenderRef();
                this.mRefreshTextureSurface = false;
            }
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 0) {
                this.mMediaPlayer.release();
                this.mMediaPlayer = null;
            }
            MediaPlayer mediaPlayer4 = this.mAsyncPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
                this.mAsyncPlayer = null;
            }
            this.mState = 0;
        }
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null && videoSurface.getIntOption(133) == 1) {
            MediaPlayer mediaPlayer5 = this.mAsyncPlayer;
            if (mediaPlayer5 == null) {
                mediaPlayer5 = this.mMediaPlayer;
            }
            if (mediaPlayer5 != null) {
                mediaPlayer5.setSurface(null);
            }
            releaseTextureRenderRef();
            TTVideoEngineLog.i(logcatTag(), "texturerender connected cpu,reset");
        }
        Handler handler = this.mTestNetSpeedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mTestNetSpeedRunable);
        }
        _dataLoaderRemoveEngineRef();
        this.mSRStrategy.resetAll();
        this.mSRNotUseReason = 0;
        this.mGearStrategyEnabled = 0;
        this.mGearStrategyConfig = new GearStrategyConfig();
        this.mEngineConfig.remove(583);
    }

    public boolean _doSupporth265Playback() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.mMediaPlayer.getDuration();
            long longOption = this.mMediaPlayer.getLongOption(72, -1L);
            if (this.mMediaPlayer.getIntOption(157, -1) == 5 && this.mPlaybackState == 1 && this.mLoadState == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.mMediaPlayer.getIntOption(160, 100);
                long longOption2 = this.mMediaPlayer.getLongOption(152, -1L);
                int intOption2 = this.mMediaPlayer.getIntOption(153, -1);
                float floatOption = this.mMediaPlayer.getFloatOption(151, 0.0f);
                if (floatOption > getConfigInt(205, this.mMaxFps)) {
                    floatOption /= 2.0f;
                }
                int configInt = getConfigInt(207, this.mFrameDropNum);
                int i7 = (((int) floatOption) * configInt) / (configInt + 1);
                TTVideoEngineLog.d(logcatTag(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i7 + ", vs =" + intOption);
                if (longOption2 <= -350) {
                    if (intOption2 >= (i7 * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public boolean _doSupporth266Playback() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.mMediaPlayer.getDuration();
            long longOption = this.mMediaPlayer.getLongOption(72, -1L);
            if (this.mMediaPlayer.getIntOption(157, -1) == 7 && this.mPlaybackState == 1 && this.mLoadState == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.mMediaPlayer.getIntOption(160, 100);
                long longOption2 = this.mMediaPlayer.getLongOption(152, -1L);
                int intOption2 = this.mMediaPlayer.getIntOption(153, -1);
                float floatOption = this.mMediaPlayer.getFloatOption(151, 0.0f);
                if (floatOption > getConfigInt(205, this.mMaxFps)) {
                    floatOption /= 2.0f;
                }
                int configInt = getConfigInt(207, this.mFrameDropNum);
                int i7 = (((int) floatOption) * configInt) / (configInt + 1);
                TTVideoEngineLog.d(logcatTag(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i7 + ", vs =" + intOption);
                if (longOption2 <= -350) {
                    if (intOption2 >= (i7 * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return true;
    }

    public void _dumpSurface(String str) {
        if (TTVideoEngineLog.d()) {
            Surface surface = this.mSurface;
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this);
            sb2.append(" -> ");
            sb2.append(str);
            sb2.append(" dumpSurface: mSurface = ");
            sb2.append(surface);
            if (surface != null) {
                sb2.append(" isValid = ");
                sb2.append(surface.isValid());
            }
            sb2.append(", mSurfaceHolder = ");
            sb2.append(surfaceHolder);
            if (surfaceHolder != null) {
                Surface surface2 = surfaceHolder.getSurface();
                sb2.append(" surface = ");
                sb2.append(surface2);
                if (surface2 != null) {
                    sb2.append(" isValid = ");
                    sb2.append(surface2.isValid());
                }
            }
            VideoSurface videoSurface = this.mTextureSurface;
            sb2.append(", mTextureSurface = ");
            sb2.append(videoSurface);
            if (videoSurface != null) {
                sb2.append(" isValid = ");
                sb2.append(videoSurface.isValid());
            }
            TTVideoEngineLog.d(logcatTag(), sb2.toString());
        }
    }

    public void _pauseByInterruption() {
        TTVideoEngineLog.i(logcatTag(), "_pause ");
        if (!this.mPrepared) {
            this.mPausedBeforePrepared = true;
            return;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            TTVideoEngineLog.i(logcatTag(), "player will pause by interruption");
            mediaPlayer.pause();
            this.mPlaybackState = 2;
        }
    }

    public void _play(boolean z3) {
        TTAVPreloaderItem tTAVPreloaderItem;
        TTVideoEngineLog.i(logcatTag(), "_play, mState:" + this.mState + ", byPlay:" + z3 + ", this:" + this);
        this.mStarted = true;
        this.mPausedBeforePrepared = false;
        if (z3) {
            this.mIsStartPlayAutomatically = true;
            StrategyManager.instance().enginePlay(this.mEngineWrapper);
            setSpeedTest();
        }
        _initUsingHandle();
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            if (z3) {
                iVideoEventLogger.setLoggerTimes(64);
                if (this.mPlayStartTime < 0) {
                    this.mPlayStartTime = SystemClock.elapsedRealtime();
                    TTVideoEngineLog.i(logcatTag(), "mPlayStartTime:" + this.mPlayStartTime + ", curT:" + System.currentTimeMillis());
                }
            } else {
                iVideoEventLogger.setIntOption(31, 1);
                this.mLogger.setLoggerTimes(65);
            }
            this.mLogger.play(z3);
        }
        _configWithAppSettings();
        int i7 = this.mState;
        if (i7 != 0) {
            if (i7 == 1) {
                if (this.mVideoModel == null) {
                    if (this.mIsFetchingInfo) {
                        return;
                    }
                    _prepareToPlay();
                    return;
                } else {
                    if (!this.mIsPreloaderItem || (tTAVPreloaderItem = this.mPreloaderItem) == null) {
                        _logBeginToPlay(this.mVideoID);
                    } else {
                        _logBeginToPlay(tTAVPreloaderItem.mVideoID);
                    }
                    _parseIPAddress(this.mVideoModel);
                    return;
                }
            }
            if (i7 == 3) {
                _replayOrResume();
                return;
            } else if (i7 != 4) {
                return;
            }
        }
        _prepareToPlay();
    }

    public void _seekTo(int i7, boolean z3) {
        com.mbridge.msdk.video.bt.component.e.z(i7, "_seekTo:", logcatTag());
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null || !this.mStarted) {
            _seekComplete(false);
            return;
        }
        int i_getPlayerTime = z3 ? this.mLastPlaybackTime : _getPlayerTime();
        this.mSeeking = true;
        this.mSeekingStartTime = SystemClock.currentThreadTimeMillis();
        this.mLastPlaybackTime = i7;
        setPlayInfo(6, 1L);
        if (this.mSeekMode == 0 || !isPlayerSupportSeekMode()) {
            mediaPlayer.seekTo(i7);
        } else if (mediaPlayer instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer).seekTo(i7, this.mSeekMode);
        }
        setPlayInfo(1, i7);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        this.mLogger.seekTo(i_getPlayerTime, i7, z3);
    }

    public void _setPlayerMute(boolean z3) {
        super.setIsMute(z3);
    }

    public void _setUnSupportSampleRates(int[] iArr) {
        if (iArr.length <= 0) {
            return;
        }
        int length = MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES.length;
        this.mUnsupportedSampleRatesInBinary = 0;
        for (int i7 : iArr) {
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                if (MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES[i9] == i7) {
                    this.mUnsupportedSampleRatesInBinary = (1 << i9) | this.mUnsupportedSampleRatesInBinary;
                    break;
                }
                i9++;
            }
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(111, this.mUnsupportedSampleRatesInBinary);
        }
    }

    public void _switchToResolution(Resolution resolution, Map<Integer, String> map) {
        IPlayDurationManager iPlayDurationManager;
        int mediatype;
        int valueInt;
        Map<Integer, String> map2;
        if (this.currentResolution == resolution && (((map2 = this.currentParams) == null && map == null) || (map2 != null && map2.equals(map)))) {
            TTVideoEngineLog.e(logcatTag(), "switch to the same resolution:" + _resolutionToString(resolution) + ", drop");
            return;
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel == null) {
            return;
        }
        if (this.currentResolution != resolution && this.mListenerCompact != null) {
            VideoInfo videoInfo = iVideoModel.getVideoInfo(resolution, iVideoModel.getVideoRefInt(7), map, false);
            IVideoModel iVideoModel2 = this.mVideoModel;
            VideoInfo videoInfo2 = iVideoModel2.getVideoInfo(this.currentResolution, iVideoModel2.getVideoRefInt(7), this.currentParams, false);
            if (videoInfo2 != null && videoInfo != null) {
                if (videoInfo.getValueInt(3) == videoInfo2.getValueInt(3)) {
                    notifyStreamChanged(this.mVideoModel.getVideoRefInt(7));
                }
            }
        }
        this.lastResolution = this.currentResolution;
        this.mLastSwitchResolutionTime = System.currentTimeMillis();
        this.currentResolution = resolution;
        this.currentParams = map;
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("will switch to resolution:");
        sb2.append(_resolutionToString(this.currentResolution));
        sb2.append(", from resolution:");
        com.mbridge.msdk.video.bt.component.e.C(sb2, _resolutionToString(this.lastResolution), strLogcatTag);
        if (map != null) {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String strLogcatTag2 = logcatTag();
                StringBuilder sb3 = new StringBuilder("will switch to params, Key = ");
                sb3.append(entry.getKey());
                sb3.append(",Value = ");
                com.mbridge.msdk.video.bt.component.e.C(sb3, entry.getValue(), strLogcatTag2);
            }
        }
        boolean zIsSupportSeamlessSwitch = isSupportSeamlessSwitch(this.mVideoModel);
        if (zIsSupportSeamlessSwitch && this.mPlaybackState != 2) {
            int i7 = VideoRef.TYPE_VIDEO;
            if (this.mVideoModel.hasData()) {
                if (map == null) {
                    map = new HashMap<>();
                }
                String stringOption = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(1000) : this.mCodecType;
                if (stringOption.equals("h266") && this.mVideoModel.getVideoRefBool(VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266)) {
                    map.put(8, "h266");
                } else if (stringOption.equals("h265") && this.mVideoModel.getVideoRefBool(204)) {
                    map.put(8, "h265");
                } else if (this.mVideoModel.getVideoRefBool(203)) {
                    map.put(8, "h264");
                }
                VideoInfo videoInfo_videoInfoForResolution = _videoInfoForResolution(this.currentResolution, this.mVideoModel.getVideoRefInt(7), map);
                if (videoInfo_videoInfoForResolution != null) {
                    valueInt = videoInfo_videoInfoForResolution.getValueInt(3);
                    mediatype = videoInfo_videoInfoForResolution.getMediatype();
                } else {
                    mediatype = i7;
                    valueInt = 0;
                }
                if (this.mVideoEngineInfoListener != null) {
                    ArrayList arrayList = new ArrayList();
                    if (this.mVideoModel.hasFormat(IVideoModel.Format.DASH)) {
                        String dynamicType = this.mVideoModel.getDynamicType();
                        if (!TextUtils.isEmpty(dynamicType) && dynamicType.equals(TTVideoEngineInterface.DYNAMIC_TYPE_SEGMENTBASE)) {
                            VideoInfo videoInfo_videoInfoForResolution2 = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_VIDEO, map);
                            VideoInfo videoInfo_videoInfoForResolution3 = _videoInfoForResolution(this.currentResolution, VideoRef.TYPE_AUDIO, map);
                            if (videoInfo_videoInfoForResolution2 != null) {
                                arrayList.add(videoInfo_videoInfoForResolution2);
                            }
                            if (videoInfo_videoInfoForResolution3 != null) {
                                arrayList.add(videoInfo_videoInfoForResolution3);
                            }
                        }
                    } else if (videoInfo_videoInfoForResolution != null) {
                        arrayList.add(videoInfo_videoInfoForResolution);
                    }
                    if (arrayList.size() > 0) {
                        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                        videoEngineInfos.setKey(VideoEngineInfos.USING_URL_INFOS);
                        videoEngineInfos.setUrlInfos(arrayList);
                        notifyEngineInfo(videoEngineInfos, true);
                    }
                }
            } else {
                mediatype = i7;
                valueInt = 0;
            }
            if (this.mMediaPlayer != null && isInHousePlayer()) {
                this.mLogger.switchResolution(_resolutionToString(this.currentResolution), _resolutionToString(this.lastResolution), false);
                changeResolutionSwitchingState(true);
                this.mMediaPlayer.switchStream(valueInt, mediatype);
                return;
            }
        }
        if (!this.mSeamSwitchingResolution) {
            this.mSeamSwitchingResolution = true;
            this.mLogger.switchResolution(_resolutionToString(this.currentResolution), _resolutionToString(this.lastResolution), true);
            changeResolutionSwitchingState(true);
            if (!zIsSupportSeamlessSwitch && (iPlayDurationManager = this.mPlayDuration) != null) {
                iPlayDurationManager.stop();
            }
            this.mLastPlaybackTime = _getPlayerTime();
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        _parseIPAddress(this.mVideoModel);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
    }

    public void _updateCurrentInfoToMDL(int i7) {
        setPlayInfo(1, i7);
        if (getConfigInt(656, this.mEnableHeartBeat ? 1 : 0) != 1) {
            _syncPlayInfoToMdl();
            if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
                DataLoaderHelper.getDataLoader().updateCurrentNetStatus();
            }
        }
    }

    public synchronized void addSurfaceCallback(SurfaceHolder surfaceHolder) {
        if (this.mSurfaceCallback == null) {
            TTVideoEngineSurfaceCallback tTVideoEngineSurfaceCallback = new TTVideoEngineSurfaceCallback(this.mEngineWrapper);
            this.mSurfaceCallback = tTVideoEngineSurfaceCallback;
            surfaceHolder.addCallback(tTVideoEngineSurfaceCallback);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void addVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mListenerCompact.addVideoEngineCallback(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void asyncInitSR(boolean z3) {
        this.mAsyncInitSR = z3;
        TTVideoEngineLog.i(logcatTag(), "[SRLog]asyncInitSR = " + z3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean clearSurface(Surface surface, boolean z3) {
        try {
            return TextureRenderManager.getManager().clearSurface(surface, z3);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void clearTextureRef() {
        TTVideoEngineLog.i(logcatTag(), "clearTextureRef," + this);
        if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_CLEAR_TEXTUREREF_ASYNC, this.mEnableClearTextureRefAsync) == 1 && this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(35);
        } else {
            _doClearTextureRef();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void configParams(Resolution resolution, Map<Integer, String> map) {
        TTVideoEngineLog.i(logcatTag(), "configParams res:" + resolution + ", params:" + map);
        if (resolution == null) {
            return;
        }
        _configResolution(resolution, map);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void configResolution(Resolution resolution) {
        TTVideoEngineLog.i(logcatTag(), "configResolution " + resolution);
        if (resolution == null) {
            return;
        }
        _configResolution(resolution, null);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public MediaPlayer createMediaPlayer() {
        updateConfigParams(this.mConfigParams);
        MediaPlayer mediaPlayerCreate = MediaPlayerWrapper.create(this.mContext, this.mPlayerDegradeMode, this.mConfigParams);
        if (mediaPlayerCreate == null) {
            return null;
        }
        MediaPlayerWrapper mediaPlayerWrapper = (MediaPlayerWrapper) mediaPlayerCreate;
        if (mediaPlayerWrapper.hasException() && this.mLogger != null) {
            StringBuilder sbC = AbstractC4428f.c(mediaPlayerWrapper.getExceptionStr(), ",customState:");
            sbC.append(this.mClassLoaderState);
            this.mLogger.logPluginException(sbC.toString());
        }
        if (mediaPlayerWrapper.getPlayerClient() == null) {
            return null;
        }
        _setupMediaCodec(mediaPlayerCreate);
        _tryRegisterMdlHandle(mediaPlayerCreate);
        TTVideoEngineAdapter.tryRegisterHlsProxyHandle(mediaPlayerCreate);
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayerCreatedT(System.currentTimeMillis());
        }
        this.mPlayerConfigExecutor.setMediaPlayer(mediaPlayerCreate);
        com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("_playInternal MediaPlayerWrapper.create done videoId = "), this.mVideoID, logcatTag());
        return mediaPlayerCreate;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public synchronized void createPlayer() {
        if (this.mAsyncPlayer == null) {
            this.mAsyncPlayer = createMediaPlayer();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void createPlayerAsync() {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(34);
        } else {
            _createPlayerAsync();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public ArrayList<HashMap<String, Object>> crosstalkHappen(ArrayList<TTVideoEngine> arrayList, HashMap<String, TTVideoEngineMonitor.TTVideoEngineLivePlayerInfo> map) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList<HashMap<String, Object>> arrayList3 = new ArrayList<>();
        HashMap<String, Object> mapGenerateCrosstalkMap = generateCrosstalkMap(this.mTag, this.mSubTag, 0, null);
        arrayList3.add(mapGenerateCrosstalkMap);
        String strGenerateCrosstalkStr = generateCrosstalkStr(mapGenerateCrosstalkMap);
        if (!TextUtils.isEmpty(strGenerateCrosstalkStr)) {
            arrayList2.add(strGenerateCrosstalkStr);
        }
        for (TTVideoEngine tTVideoEngine : arrayList) {
            if (!tTVideoEngine.equals(this.mEngineWrapper)) {
                HashMap<String, Object> mapGenerateCrosstalkMap2 = generateCrosstalkMap(tTVideoEngine.getTag(), tTVideoEngine.getSubTag(), 0, null);
                arrayList3.add(mapGenerateCrosstalkMap2);
                String strGenerateCrosstalkStr2 = generateCrosstalkStr(mapGenerateCrosstalkMap2);
                if (!TextUtils.isEmpty(strGenerateCrosstalkStr2)) {
                    arrayList2.add(strGenerateCrosstalkStr2);
                }
            }
        }
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                TTVideoEngineMonitor.TTVideoEngineLivePlayerInfo tTVideoEngineLivePlayerInfo = map.get(str);
                if (tTVideoEngineLivePlayerInfo != null) {
                    String strGenerateCrosstalkStr3 = generateCrosstalkStr(generateCrosstalkMap(tTVideoEngineLivePlayerInfo.mTag, tTVideoEngineLivePlayerInfo.mSubTag, 1, str));
                    if (!TextUtils.isEmpty(strGenerateCrosstalkStr3)) {
                        arrayList2.add(strGenerateCrosstalkStr3);
                    }
                }
            }
        } else if (arrayList2.size() >= 2) {
            this.mLogger.crosstalkHappen(arrayList2.size(), arrayList2);
        }
        return arrayList3;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void dynamicControlSR(boolean z3) {
        this.mDynamicControlSR = z3;
        TTVideoEngineLog.i(logcatTag(), "[SRLog]dynamicControlSR = " + z3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void forceDraw() {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(27);
        } else {
            doForceDraw();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getAPIString() {
        int decodeMethod = 0;
        if (!TextUtils.isEmpty(this.mFallbackAPI)) {
            try {
                decodeMethod = JniUtils.getDecodeMethod();
            } catch (Exception unused) {
            }
            StringBuilder sb2 = new StringBuilder(this.mFallbackAPI);
            sb2.append(String.format("&method=%d", Integer.valueOf(decodeMethod)));
            if (!TextUtils.isEmpty(this.mForceCodec)) {
                sb2.append("&force_codec=" + this.mForceCodec);
            }
            String string = sb2.toString();
            com.mbridge.msdk.video.bt.component.e.A("api string from fallback api:", string, logcatTag());
            return string;
        }
        HashMap map = new HashMap();
        boolean zTryLoadPlayerPlugin = MediaPlayerWrapper.tryLoadPlayerPlugin();
        String value = TTPlayerConfiger.getValue(14, "");
        boolean z3 = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(17) == 1 : this.mDashEnabled;
        if (!zTryLoadPlayerPlugin) {
            this.mHardwareDecodeEnablePlayer2 = 0;
        }
        if (this.mPlayerType == 2 && getConfigInt(34, this.mDrmType) == 2) {
            map.put("format_type", TTVideoEngineInterface.FORMAT_TYPE_MPD);
        }
        if (getConfigInt(312, this.mEnableHttps ? 1 : 0) == 1 || this.mRetryEnableHttps) {
            this.mHttpsEnabled = true;
            map.put(TTVideoEngineInterface.PLAY_API_KEY_SSL, "1");
        } else {
            this.mHttpsEnabled = false;
        }
        map.put(TTVideoEngineInterface.PLAY_API_KEY_PLAYERVERSION, value);
        if (this.mEnableMaskThread > 1) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_BARRAGEMASK, "1");
        }
        int lastPortraitResult = PortraitNetworkScore.getInstance().getLastPortraitResult();
        if (lastPortraitResult != -1) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_NETWORKCORE, String.valueOf(lastPortraitResult));
        }
        if (!TextUtils.isEmpty(this.mForceCodec)) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_FORCE_CODEC, this.mForceCodec);
        }
        Map<String, String> playerAbility = TTVideoEngine.getPlayerAbility(this.mPlayerType);
        if (this.mFetchWithAbilityOption && !playerAbility.isEmpty()) {
            try {
                map.put(TTVideoEngineInterface.PLAY_API_KEY_SDK_OPTIONS, new JSONObject(playerAbility).toString());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        TTVideoEngineLog.i(logcatTag(), map.toString());
        FetcherApiHelper fetcherApiHelper = new FetcherApiHelper(this.mAuthorization, this.mPlayAPIVersion, z3, (this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(600) : this.mHlsEnabled) > 0, (this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(601) : this.mEncryptEnabled) > 0, this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(1000) : this.mCodecType);
        fetcherApiHelper.setParams(map);
        return fetcherApiHelper.getAPIString();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getAudioLatencyTime() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getIntOption(567, 0);
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public int getAudioLatencytime() {
        return getAudioLatencyTime();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean getCacheControlEnabled() {
        return this.mCacheControlEnabled;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public List<String> getCacheKeys() {
        return new ArrayList(this.mUsingDataLoaderPlayTaskKeys);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getCurrentPlayPath() {
        return this.mIsLocal ? this.mLocalURL : this.mURLInfo.hostURL;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getCurrentPlaybackTime() {
        int i7 = this.mState;
        if (i7 != 3) {
            int i9 = (this.mSeamSwitchingResolution || i7 == 4) ? this.mLastPlaybackTime : -1;
            com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("state not correct return:"), this.mState, logcatTag());
            return i9;
        }
        int i10 = this.mPlaybackState;
        if ((i10 != 1 && i10 != 2 && !this.mPrepared) || this.mShouldStop) {
            com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("playbackstate not correct return:"), this.mPlaybackState, logcatTag());
            return -1;
        }
        if (this.mHasComplete) {
            int i11 = this.mDuration;
            if (i11 > 0) {
                return i11;
            }
            return -1;
        }
        if (getConfigInt(663, this.mGetPositionSkipLooper ? 1 : 0) == 1 || !this.mLooperThread.checkEngineLooperThread(true)) {
            return _doGetCurrentPlaybackTime();
        }
        if (!this.mLooperThread.sendEngineMessage(151, getConfigInt(950, (int) this.mSendEngineMsgTimeout))) {
            return -1;
        }
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getCurrentPlaybackTimeAsync() {
        int i7 = this.mPlayerType;
        return (i7 == 2 || i7 == 5 || getConfigInt(602, this.mPosUpdateInterval) <= 0) ? getCurrentPlaybackTime() : this.mCurPosition;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getCurrentQualityDesc() {
        return this.mCurrentQualityDesc;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Resolution getCurrentResolution() {
        return this.currentResolution;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getDirectUrl() {
        return this.mDirectURL;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getDubbedMemUrl(List<DubbedInfo> list) {
        JSONArray jSONArray;
        DubbedInfo dubbedInfo;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        TTVideoEngineImpl tTVideoEngineImpl = this;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray5 = new JSONArray();
                    JSONArray jSONArray6 = new JSONArray();
                    for (DubbedInfo dubbedInfo2 : list) {
                        if (dubbedInfo2 != null) {
                            if (TextUtils.isEmpty(dubbedInfo2.mFileKey)) {
                                jSONArray = jSONArray6;
                                dubbedInfo = dubbedInfo2;
                                jSONArray2 = jSONArray5;
                            } else {
                                jSONArray = jSONArray6;
                                jSONArray2 = jSONArray5;
                                String str_mdlUrl = _mdlUrl(dubbedInfo2.mFileKey, null, tTVideoEngineImpl.getConfigInt(161, tTVideoEngineImpl.mLimitMDLCacheSize), dubbedInfo2.getUrls(), Resolution.Undefine, null, null, null, null, 0L, null, -1);
                                if (TextUtils.isEmpty(str_mdlUrl)) {
                                    dubbedInfo = dubbedInfo2;
                                } else {
                                    dubbedInfo = dubbedInfo2;
                                    dubbedInfo.mMainUrl = str_mdlUrl;
                                    dubbedInfo.mBackupUrl1 = str_mdlUrl;
                                }
                            }
                            JSONObject bashJsonObject = dubbedInfo.toBashJsonObject();
                            if (bashJsonObject == null) {
                                tTVideoEngineImpl = this;
                                jSONArray6 = jSONArray;
                                jSONArray5 = jSONArray2;
                            } else {
                                int i7 = dubbedInfo.mMediaType;
                                if (i7 == 0) {
                                    jSONArray3 = jSONArray2;
                                    jSONArray3.put(bashJsonObject);
                                } else {
                                    jSONArray3 = jSONArray2;
                                    if (i7 == 1) {
                                        jSONArray4 = jSONArray;
                                        jSONArray4.put(bashJsonObject);
                                    }
                                    tTVideoEngineImpl = this;
                                    jSONArray6 = jSONArray4;
                                    jSONArray5 = jSONArray3;
                                }
                                jSONArray4 = jSONArray;
                                tTVideoEngineImpl = this;
                                jSONArray6 = jSONArray4;
                                jSONArray5 = jSONArray3;
                            }
                        }
                    }
                    jSONObject.put("dynamic_video_list", jSONArray5);
                    jSONObject.put("dynamic_audio_list", jSONArray6);
                    return "mem://bash/url_index:0/segment_format:1/" + jSONObject.toString();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public float getFloatOption(int i7) {
        if (i7 != 474) {
            return _doGetFloatOption(i7);
        }
        TTTestSpeedListener tTTestSpeedListener = this.mTTSpeedListener;
        if (tTTestSpeedListener == null) {
            return 0.0f;
        }
        return tTTestSpeedListener.mAverageDownloadSpeed;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public GearStrategyConfig getGearStrategyEngineConfig() {
        return this.mGearStrategyConfig;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getHash() {
        return this.mEngineHash;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public IVideoModel getIVideoModel() {
        return this.mVideoModel;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getIntOption(int i7) {
        return _doGetIntOption(i7);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public IVideoEventLogger getLogger() {
        return this.mLogger;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public long getLongOption(int i7) {
        return _doGetLongOption(i7);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public boolean getLooping(boolean z3) {
        return this.mLooping;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public float getMaxVolume() {
        Context context = this.mContext;
        if (context == null) {
            return 0.0f;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        return (audioManager != null ? audioManager.getStreamMaxVolume(3) : 0) >= 0 ? r0 : 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public MediaPlayer getMediaPlayer() {
        return this.mMediaPlayer;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public MediaTrackInfoModel[] getMediaTrackInfos() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(473);
            if (!TextUtils.isEmpty(stringOption)) {
                ArrayList arrayList = new ArrayList();
                MediaTrackInfoModel[] mediaTrackInfoModelArr = null;
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(stringOption);
                        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                            JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.getString("media_track_info"));
                            jSONObject.put(TextureRenderKeys.KEY_IS_INDEX, jSONObjectOptJSONObject.getInt(TextureRenderKeys.KEY_IS_INDEX));
                            jSONObject.put("type", Integer.parseInt(jSONObject.getString("type")));
                            arrayList.add(new MediaTrackInfoModel(jSONObject));
                        }
                        mediaTrackInfoModelArr = new MediaTrackInfoModel[arrayList.size()];
                        arrayList.toArray(mediaTrackInfoModelArr);
                        return mediaTrackInfoModelArr;
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                        return mediaTrackInfoModelArr;
                    }
                } catch (Throwable unused) {
                    return mediaTrackInfoModelArr;
                }
            }
        }
        return new MediaTrackInfoModel[0];
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public IMediaMetrics getMetrics(int i7) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger == null) {
            return null;
        }
        return iVideoEventLogger.buildMetrics(i7);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean getMirrorHorizontal() {
        return this.mIsMirrorHorizontal;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean getMirrorVertical() {
        return this.mIsMirrorVertical;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public TTVNetClient getNetClientSetByUser() {
        TTVNetClient tTVNetClient = this.mNetClient;
        if (tTVNetClient != null) {
            return tTVNetClient;
        }
        TTVNetClient tTVNetClient2 = TTVideoEngineConfig.gNetClient;
        if (tTVNetClient2 != null) {
            return tTVNetClient2;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getPlayAPIVersion() {
        return this.mPlayAPIVersion;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public JSONObject getPlayErrorInfo() {
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doGetPlayErrorInfo();
        }
        this.mLooperThread.sendEngineMessage(154, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        String str = (String) this.mLooperThread.mEngineMsgRetValue.readValue(getClass().getClassLoader());
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getPlayerSessionId() {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            return iVideoEventLogger.getStringOption(86);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getQualityDescBeforeDowngrade() {
        return this.mQualityDescBeforeDowngrade;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Resolution getResolutionBeforeDowngrade() {
        return this.mResolutionBeforeDowngrade;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public int getRotation() {
        return this.mRotation;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Nullable
    public Map<String, Object> getStrategyLogData(String str) {
        return StrategyHelper.helper().getLogData(this.mVideoID, str);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public StrategySource getStrategySource() {
        return this.mCodecStrategyAdapter.getStrategySource();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public String getStringOption(int i7) {
        return _doGetStringOption(i7);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getSubTag() {
        return this.mSubTag;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Nullable
    public String getSubtitleContentInfo(int i7) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && (mediaPlayer instanceof MediaPlayerWrapper)) {
            return ((MediaPlayerWrapper) mediaPlayer).getSubtitleContent(i7);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public Surface getSurface() {
        TTVideoEngineLog.i(logcatTag(), "getSurface:" + this.mSurface + ", this:" + this);
        return this.mSurface;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getTag() {
        return this.mTag;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public VideoSurface getTextureSurface() {
        return this.mTextureSurface;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getTraceId() {
        return this.mTraceId;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return null;
        }
        return mediaPlayer.getTrackInfo();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public EventLoggerSource getVideoEngineDataSource() {
        return new MyLoggerDataSource(this);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public VideoFormatInfo getVideoFormatInfo() {
        VideoFormatInfo videoFormatInfo = new VideoFormatInfo();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(516);
            if (!TextUtils.isEmpty(stringOption)) {
                if (stringOption.indexOf(TTVideoEngineInterface.FORMAT_TYPE_MP4) > 0) {
                    videoFormatInfo.fileFormat = TTVideoEngineInterface.FORMAT_TYPE_MP4;
                } else {
                    int iIndexOf = stringOption.indexOf(",");
                    if (iIndexOf < 0) {
                        videoFormatInfo.fileFormat = stringOption;
                    } else {
                        videoFormatInfo.fileFormat = stringOption.substring(0, iIndexOf);
                    }
                }
            }
            videoFormatInfo.bitrate = this.mMediaPlayer.getLongOption(171, 0L);
            videoFormatInfo.videoCodecName = this.mMediaPlayer.getIntOption(157, -1);
            videoFormatInfo.videoProfile = this.mMediaPlayer.getIntOption(403, -1);
            videoFormatInfo.width = this.mMediaPlayer.getVideoWidth();
            videoFormatInfo.height = this.mMediaPlayer.getVideoHeight();
            videoFormatInfo.rotation = this.mMediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION, -1);
            videoFormatInfo.containerFps = this.mMediaPlayer.getFloatOption(151, 0.0f);
            videoFormatInfo.audioCodecName = this.mMediaPlayer.getIntOption(158, -1);
            videoFormatInfo.audioProfile = this.mMediaPlayer.getIntOption(402, -1);
            videoFormatInfo.channels = this.mMediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CHANNELS, -1);
            videoFormatInfo.sampleRate = this.mMediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SAMPLE_RATE, -1);
        }
        return videoFormatInfo;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String getVideoID() {
        return this.mVideoID;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public VideoModel getVideoModel() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel instanceof VideoModel) {
            return (VideoModel) iVideoModel;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void ignoreSRResolutionLimit(boolean z3) {
        this.mSRIgnoreRes = z3;
        TTVideoEngineLog.i(logcatTag(), "[SRLog]ignoreSRResolutionLimit ignore=" + z3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void initSRStrategyConfig(SRStrategyConfig sRStrategyConfig) {
        TTVideoEngineLog.i(logcatTag(), "[SRLog]initSRStrategyConfig mSRStrategy=" + this.mSRStrategy + " config=" + sRStrategyConfig);
        if (sRStrategyConfig == null) {
            return;
        }
        this.mEnableSRStrategy = true;
        sRStrategyConfig.setStrategyType(1);
        this.mSRStrategy.setSRStrategyMode(0);
        this.mSRStrategy.updateConfig(sRStrategyConfig);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isDashSource() {
        return this.mIsDashSource;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isMute() {
        boolean z3 = this.mIsMute;
        if (this.mState != 3 || (!this.mShouldPlay && this.mPlaybackState != 2)) {
            return z3;
        }
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doIsMute();
        }
        this.mLooperThread.sendEngineMessage(155, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt() == 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isPrepared() {
        return this.mPrepared;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isReleased() {
        return this.mReleased;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isReportLogEnable() {
        return this.mLogger.isUploadLogEnabled();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isSupportHDR() {
        return InfoWrapper.isHDREnable();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isSupportSR() {
        return InfoWrapper.isSREnable();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public boolean isSystemPlayer() {
        return _doIsSystemPlayer();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean isplaybackUsedSR() {
        VideoSurface videoSurface = this.mTextureSurface;
        boolean z3 = false;
        if (videoSurface != null && videoSurface.getIntOption(6) == 1) {
            z3 = true;
        }
        TTVideoEngineLog.i(logcatTag(), "isplaybackUsedSR ,mPlayBackUsedSR = " + this.mPlayBackUsedSR + ", mTextureSrOpen = " + this.mTextureSrOpen + ", ret = " + z3);
        return z3;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.TTVideoEngineInterface
    public String logcatTag() {
        return this.mEngineWrapper.logcatTag();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyBufferEnd(int i7) {
        TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = this.mLooperThread;
        if (tTVideoEngineLooperThread2 != null && tTVideoEngineLooperThread2.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(416, i7, 0, null);
            return;
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            listenerCompact.onBufferEnd(i7);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyBufferStart(int i7, int i9, int i10) {
        if (!this.mLooperThread.checkSendMainLooper()) {
            this.mListenerCompact.onBufferStart(i7, i9, i10);
            return;
        }
        HashMap map = new HashMap();
        map.put("bufferStartAction", Integer.valueOf(i10));
        map.put("traceid", this.mTraceId);
        this.mLooperThread.postMainLooperMessage(415, i7, i9, map);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyBufferingUpdate(int i7) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(403, i7, 0, null);
        } else {
            this.mListenerCompact.onBufferingUpdate(this.mEngineWrapper, i7);
        }
        _doMetrics();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void notifyCacheEnd() {
        if (this.mVideoEngineInfoListener != null) {
            TTVideoEngineLog.i(logcatTag(), "notify cache end. source id: " + this.mUsingDataLoaderPlayRawKey);
            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
            videoEngineInfos.setKey(VideoEngineInfos.USING_MDL_CACHE_END);
            notifyEngineInfo(videoEngineInfos, true);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyCompletion() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(408, 0, 0, null);
        } else {
            this.mListenerCompact.onCompletion(this.mEngineWrapper);
        }
    }

    public void notifyEngineInfo(VideoEngineInfos videoEngineInfos, boolean z3) {
        if (this.mVideoEngineInfoListener == null) {
            return;
        }
        if (!this.mLooperThread.checkSendMainLooper()) {
            this.mVideoEngineInfoListener.onVideoEngineInfos(videoEngineInfos);
        } else if (z3) {
            this.mLooperThread.postMainLooperMessage(412, 0, 0, videoEngineInfos);
        } else {
            this.mLooperThread.postEngineMessage(412, 0, 0, videoEngineInfos);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyError(Error error) {
        _notifyError(error);
    }

    public void notifyFetchedVideoInfo(IVideoModel iVideoModel) {
        if (this.mVideoInfoListener == null) {
            return;
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(411, 0, 0, iVideoModel);
        } else {
            this.mVideoInfoListener.onFetchedVideoInfo((VideoModel) iVideoModel);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyInfoIdChanged(int i7) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.onVideoInfoIdChanged(i7);
        }
        this.mListenerCompact.onInfoIdChanged(i7);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyLoadStateChanged(int i7) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(401, i7, this.mShouldPlay ? 1 : 0, null);
        } else if (this.mShouldPlay || i7 != 3) {
            this.mListenerCompact.onLoadStateChanged(this.mEngineWrapper, i7);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyPlaybackStateChanged(int i7) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(400, this.mPlaybackState, 0, null);
        } else {
            this.mListenerCompact.onPlaybackStateChanged(this.mEngineWrapper, this.mPlaybackState);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyPrepare() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(404, 0, 0, null);
        } else {
            this.mListenerCompact.onPrepare(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyPrepared() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(405, 0, 0, null);
        } else {
            this.mListenerCompact.onPrepared(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyReadyForDisplay() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(419, 0, 0, null);
        } else {
            this.mListenerCompact.onReadyForDisplay(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyRenderStart() {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(406, 0, 0, this.mTraceId);
        } else {
            this.mListenerCompact.onRenderStart(this.mEngineWrapper);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifySARChanged(int i7, int i9) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(418, i7, i9, null);
        } else {
            this.mListenerCompact.onSARChanged(i7, i9);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifySeekCompletion(boolean z3) {
        if (this.mSeekCompletionListener == null) {
            return;
        }
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(414, z3 ? 1 : 0, 0, null);
        } else {
            this.mSeekCompletionListener.onCompletion(z3);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyStreamChanged(int i7) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(407, i7, 0, null);
        } else {
            this.mListenerCompact.onStreamChanged(this.mEngineWrapper, i7);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void notifyVideoSizeChanged(int i7, int i9) {
        if (this.mLooperThread.checkSendMainLooper()) {
            this.mLooperThread.postMainLooperMessage(402, i7, i9, null);
        } else {
            this.mListenerCompact.onVideoSizeChanged(this.mEngineWrapper, i7, i9);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerBufferingUpdate(MediaPlayer mediaPlayer, int i7) {
        if (this.mIsLocal) {
            i7 = 100;
        }
        this.mLoadedProgress = i7;
        setPlayInfo(2, i7);
        notifyBufferingUpdate(i7);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerCompletion(MediaPlayer mediaPlayer) {
        TTVideoEngineLog.i(logcatTag(), "receive onCompletion,this:" + this);
        this.mLogger.watchFinish();
        if (this.mLooping) {
            this.mLogger.loopAgain();
        } else {
            this.mIsPlayComplete = true;
            updatePlaybackState(0);
            IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
            if (iPlayDurationManager != null) {
                iPlayDurationManager.stop();
                this.mLogger.addWatchedDuration(this.mPlayDuration.getPlayedDuration());
            }
            _updateCurrentPlaybackPosition(this.mDuration, true);
            this.mLogger.curPlayBackTime(this.mDuration);
            _updateLogger();
            this.mLogger.movieFinish(3);
            this.mHasFirstFrameShown = false;
            this.mHasFetchedSubtitle = false;
            this.mPlayStartTime = -1L;
            this.mRenderStartTime = -1L;
            this.mHasAudioFirstFrameShown = false;
            this.mSeamSwitchingResolution = false;
            changeResolutionSwitchingState(false);
            this.mLastPlaybackTime = 0;
            this.mRetrying = false;
            this.mStarted = false;
            this.mHasComplete = true;
            this.mSeeking = false;
            _updateTextureState(3);
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setIntOption(33, 0);
            }
        }
        notifyCompletion();
        if (mediaPlayer.isOSPlayer()) {
            this.mPrepared = false;
        }
        this.mStartTime = 0;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public boolean onMediaPlayerError(MediaPlayer mediaPlayer, int i7, int i9) {
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            iPlayDurationManager.stop();
        }
        updatePlaybackState(3);
        updateLoadState(3, -1);
        if (this.mState == 0) {
            TTVideoEngineLog.i(logcatTag(), "invalid state,return directly");
            return true;
        }
        String stringOption = mediaPlayer.getStringOption(5002);
        String domainForPlayer = Error.getDomainForPlayer(mediaPlayer);
        if (!domainForPlayer.equals(Error.VideoOwnPlayer) || !this.mRetryingNotHandleError) {
            Error error = new Error(domainForPlayer, i7, i9, stringOption);
            this.mError = error;
            receivedError(error);
            return true;
        }
        TTVideoEngineLog.i(logcatTag(), "retrying, not handle error: " + i7 + ", i1:" + i9);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public boolean onMediaPlayerInfo(MediaPlayer mediaPlayer, int i7, int i9) {
        if (i7 == 3) {
            TTVideoEngineLog.i(logcatTag(), "player callback render start");
            _videoRenderStartNotify();
            if (getConfigInt(661, this.mFirstFrameOpenTexture) == 1) {
                this.mPlayerFirstFrame = true;
                _renderStart();
                if (this.mTextureSurface != null && this.mSurface != null && this.mSurfaceHolder == null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    mediaPlayer.setSurface(this.mTextureSurface);
                    this.mTextureSurface.updateRenderSurface(this.mSurface);
                    TTVideoEngineLog.i(logcatTag(), "renderstart change to texturesurface,time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                }
            } else if (this.mTextureSurface == null || (getConfigInt(587, this.mEnableForceDisableOESRender ? 1 : 0) == 1 && getConfigInt(588, this.mForceDisableOESRender ? 1 : 0) == 1)) {
                TTVideoEngineLog.i(logcatTag(), "render start by player");
                _renderStart();
            } else {
                this.mPlayerFirstFrame = true;
                if (this.mTextureFirstFrame) {
                    TTVideoEngineLog.i(logcatTag(), "render start by player after texture");
                    _renderStart();
                }
            }
            if (!isInHousePlayer()) {
                _streamChanged(0);
            }
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null && mediaPlayer != null) {
                videoSurface.setIntOption(133, mediaPlayer.getIntOption(139, -1));
            }
        } else if (i7 != 4) {
            if (i7 == 701) {
                _bufferStart(i9);
            } else if (i7 != 702) {
                switch (i7) {
                    case MediaPlayer.MEDIA_INFO_POSITION_UPDATE /* -268435438 */:
                        _updateCurrentPlaybackPosition(i9, true);
                        _updateCurrentInfoToMDL(i9);
                        break;
                    case MediaPlayer.MEDIA_INFO_BARRAGE_MASK_INFO /* -268435392 */:
                        IVideoEventLogger iVideoEventLogger = this.mLogger;
                        if (iVideoEventLogger != null) {
                            iVideoEventLogger.setMaskErrorCode(i9);
                        }
                        break;
                    case MediaPlayer.MEDIA_INFO_VIDEO_READY_FOR_DISPLAY /* -268435390 */:
                        notifyReadyForDisplay();
                        break;
                    case MediaPlayer.MEDIA_INFO_VIDEO_SECOND_FRAME /* -268435388 */:
                        _secondFrame();
                        break;
                    case 801:
                        _seekComplete(false);
                        break;
                    case MediaPlayer.MEDIA_INFO_STREAM_CHANGED /* 251658244 */:
                        _streamChanged(i9);
                        break;
                    case MediaPlayer.MEDIA_INFO_AUDIO_RENDER_START /* 251658252 */:
                        _audioRenderStart();
                        break;
                    default:
                        switch (i7) {
                            case MediaPlayer.MEDIA_INFO_INFO_ID_CHANGED /* -268435436 */:
                                notifyInfoIdChanged(i9);
                                break;
                            case MediaPlayer.MEDIA_INFO_PRECISE_PAUSED /* -268435435 */:
                                updatePlaybackState(2);
                                break;
                            case MediaPlayer.MEDIA_INFO_ABR_GET_PREDICT /* -268435434 */:
                                _onABRGetPredictResult(i9);
                                break;
                            default:
                                switch (i7) {
                                    case MediaPlayer.MEDIA_INFO_PREBUFFERING_START /* -268435408 */:
                                        _preBuffering(i9);
                                        break;
                                    case MediaPlayer.MEDIA_INFO_AVOUTSYNC_START /* -268435407 */:
                                        com.mbridge.msdk.video.bt.component.e.z(i9, "av outsync start:", logcatTag());
                                        this.mLogger.AVOutSyncStart(i9);
                                        break;
                                    case MediaPlayer.MEDIA_INFO_AVOUTSYNC_END /* -268435406 */:
                                        com.mbridge.msdk.video.bt.component.e.z(i9, "av outsync end:", logcatTag());
                                        this.mLogger.AVOutSyncEnd(i9);
                                        break;
                                    case MediaPlayer.MEDIA_INFO_FORMATER_START /* -268435405 */:
                                        _formaterStart();
                                        break;
                                    case MediaPlayer.MEDIA_INFO_DECODER_START /* -268435404 */:
                                        _decoderStart(i9);
                                        break;
                                    case MediaPlayer.MEDIA_NO_AVRENDER_START /* -268435403 */:
                                        this.mLogger.AVNoRenderStart(i9, 0);
                                        break;
                                    case MediaPlayer.MEDIA_NO_AVRENDER_END /* -268435402 */:
                                        this.mLogger.AVNoRenderEnd(i9);
                                        break;
                                    case MediaPlayer.MEDIA_STARTTIME_NO_VIDEO_FRAME /* -268435401 */:
                                        com.mbridge.msdk.video.bt.component.e.z(i9, "starttime is bigger than video duration:", logcatTag());
                                        this.mShouldUseAudioRenderStart = true;
                                        break;
                                    default:
                                        switch (i7) {
                                            case MediaPlayer.MEDIA_INFO_FIRST_AVSYNC_FRAME /* -268435386 */:
                                                _firstAVSyncFrame();
                                                break;
                                            case MediaPlayer.MEDIA_INFO_REFRESH_SURFACE /* -268435385 */:
                                                _refreshSurface();
                                                break;
                                            case MediaPlayer.MEDIA_INFO_VIDEO_ABNORMAL_OCCURED /* -268435384 */:
                                                _abnormalOccured(i9);
                                                break;
                                            case MediaPlayer.MEDIA_INFO_RENDER_EXCEPTION /* -268435383 */:
                                                com.mbridge.msdk.video.bt.component.e.p(i9, "MEDIA_INFO_RENDER_EXCEPTION:", TAG);
                                                if (this.mTextureSurface == null && getConfigInt(1504, this.mEnableNotifyRenderException) > 0) {
                                                    Error error = new Error(Error.VideoOwnPlayer, Error.RenderException, i9);
                                                    if (!this.mLooperThread.checkSendMainLooper()) {
                                                        this.mListenerCompact.onError(error);
                                                    } else {
                                                        this.mLooperThread.postMainLooperMessage(409, 0, 0, error);
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (i7) {
                                                    case MediaPlayer.MEDIA_INFO_FIRST_FRAME_AFTER_SEEK /* 251658248 */:
                                                        _renderSeekComplete(i9);
                                                        break;
                                                    case MediaPlayer.MEDIA_INFO_VIDEO_STREAM_BITRATE_CHANGED /* 251658249 */:
                                                        _videoBitrateChanged(i9);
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
            } else {
                _bufferEnd(i9);
            }
        } else if (this.mPlaybackState != 0) {
            _logFirstFrame();
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerPrepared(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        VideoSurface videoSurface;
        if (this.mShouldStop || (mediaPlayer2 = this.mMediaPlayer) == null) {
            return;
        }
        TTVideoEngineLog.i(logcatTag(), "receive onPrepared");
        int intOption = mediaPlayer2.getIntOption(141, -1);
        if (intOption == 33 && !FeatureManager.hasPermission("h266")) {
            receivedError(new Error(Error.LicenseCheck, Error.LicenceFailed, Error.h266CheckFailed));
            return;
        }
        int intOption2 = mediaPlayer2.getIntOption(44, -1);
        TTVideoEngineLog.d(logcatTag(), "onPrepared mediaFormat " + intOption2 + ", videoCodecID " + intOption);
        if (intOption2 == 5 && !FeatureManager.hasPermission("dash")) {
            receivedError(new Error(Error.LicenseCheck, Error.LicenceFailed, Error.DashCheckFailed));
            return;
        }
        if (intOption2 == 6 && !FeatureManager.hasPermission("bash")) {
            receivedError(new Error(Error.LicenseCheck, Error.LicenceFailed, Error.BashCheckFailed));
            return;
        }
        if (!this.mErrorRetryOpt) {
            this.mErrorCount = 0;
        }
        this.mError = null;
        this.mDuration = mediaPlayer.getDuration();
        this.mPrepared = true;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.prepareEnd();
            this.mLogger.setDuration(this.mDuration);
        }
        setDisplayVideoSize(getVideoWidth(), getVideoHeight());
        StrategyManager.instance().onPrepared(this);
        notifyPrepared();
        _dumpSurface("onPrepared");
        boolean z3 = getConfigInt(681, this.mSkipStartWhenPrepared ? 1 : 0) == 1;
        TTVideoEngineLog.i(logcatTag(), "mPausedBeforePrepared:" + this.mPausedBeforePrepared + ", mShouldPlay:" + this.mShouldPlay + ", mIsStartPlayAutomatically:" + this.mIsStartPlayAutomatically + ", mIsPreDecodeAutoPause:" + this.mIsPreDecodeAutoPause + ", skip start:" + z3 + ", isOsPlayer:" + isOSPlayer());
        if (!z3 && ((!this.mPausedBeforePrepared && this.mShouldPlay) || (!isOSPlayer() && !this.mIsStartPlayAutomatically && this.mIsPreDecodeAutoPause))) {
            mediaPlayer.start();
        }
        if (this.mSeamSwitchingResolution && !this.mShouldPlay) {
            mediaPlayer.start();
            mediaPlayer.pause();
            _updateTextureState(2);
        }
        if (!TextUtils.isEmpty(this.mSubPathInfo) && this.mSeamSwitchingResolution && this.mEnableSubThread > 0) {
            mediaPlayer2.setIntOption(618, this.mEnableSub);
            mediaPlayer2.setStringOption(617, this.mSubPathInfo);
            String strLogcatTag = logcatTag();
            StringBuilder sb2 = new StringBuilder("sub option: ");
            sb2.append(this.mEnableSub);
            sb2.append(" url:");
            com.mbridge.msdk.video.bt.component.e.w(sb2, this.mSubPathInfo, strLogcatTag);
        }
        if (this.mPlaybackParams != null && isOSPlayer()) {
            mediaPlayer.setPlaybackParams(this.mPlaybackParams);
            this.mLogger.setPlaybackParams(this.mPlaybackParams);
        }
        int intOption3 = mediaPlayer.getIntOption(62, -100);
        int intOption4 = mediaPlayer.getIntOption(61, -100);
        if (intOption3 == 0) {
            this.mLogger.setIntOption(12, 1);
        } else {
            this.mLogger.setIntOption(12, 0);
        }
        if (intOption4 == 0) {
            this.mLogger.setIntOption(13, 1);
        } else {
            this.mLogger.setIntOption(13, 0);
        }
        TTVideoEngineLog.i(logcatTag(), "videoEnabled:" + intOption3 + ",audioEnabled:" + intOption4);
        if (intOption3 == 0 && this.mEnableTextureRenderNoRenderCheck == 1 && (videoSurface = this.mTextureSurface) != null) {
            this.mEnableTextureRenderNoRenderCheck = 0;
            videoSurface.setIntOption(34, 0);
        }
        long longOption = mediaPlayer2.getLongOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_STREAM_DURATION, -1L);
        long longOption2 = mediaPlayer2.getLongOption(525, -1L);
        this.mLogger.setLongOption(98, longOption);
        this.mLogger.setLongOption(99, longOption2);
        if (getConfigInt(656, this.mEnableHeartBeat ? 1 : 0) == 1 && !this.mHeartBeatStarted) {
            this.mLooperThread.postEngineMessage(24);
            this.mHeartBeatStarted = true;
        }
        if (mediaPlayer.isOSPlayer() && this.mRadioModeEnable == 1 && !this.mHasFirstFrameShown) {
            TTVideoEngineLog.i(logcatTag(), "OSPlayer in radioMode enter renderStart");
            _renderStart();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerSARChanged(MediaPlayer mediaPlayer, int i7, int i9) {
        TTVideoEngineLog.i(logcatTag(), "onSARChanged = " + i7 + ", " + i9);
        notifySARChanged(i7, i9);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerSeekComplete(MediaPlayer mediaPlayer, boolean z3) {
        _seekComplete(z3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void onMediaPlayerVideoSizeChanged(MediaPlayer mediaPlayer, int i7, int i9) {
        TTVideoEngineLog.i(logcatTag(), "video size changed = " + i7 + ", " + i9);
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface != null) {
            videoSurface.updateTexDimension(i7, i9);
            if (this.mPlayBackUsedSR && !this.mSRIgnoreRes && !videoSurface.supportProcessResolution(i7, i9)) {
                TTVideoEngineLog.i(logcatTag(), "VideoSurface resolution not support for sr");
                doOpenSR(0, Error.ResolutionNotSupport);
            }
            if (mediaPlayer != null) {
                videoSurface.setIntOption(133, mediaPlayer.getIntOption(139, -1));
                videoSurface.setIntOption(169, mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DATASPACE, -1));
            }
        }
        int intOption = mediaPlayer.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_TRC, -1);
        com.mbridge.msdk.video.bt.component.e.p(intOption, "colorTrc ", logcatTag());
        int i10 = intOption == 16 ? 1 : intOption == 18 ? 2 : 0;
        _setHDRInfoToTexturerender(mediaPlayer, i10);
        this.mLogger.setIntOption(90, i10);
        setDisplayVideoSize(i7, i9);
        notifyVideoSizeChanged(i7, i9);
        if (this.mSeamSwitchingResolution || !this.mFirstGetWidthHeight) {
            return;
        }
        TTVideoEngineLog.d(logcatTag(), "changed video size set");
        this.mFirstGetWidthHeight = false;
        this.mLogger.setStartPlayWidth(i7);
        this.mLogger.setStartPlayHeight(i9);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void openTextureSR(boolean z3, boolean z7) {
        TTVideoEngineLog.i(logcatTag(), "[SRLog]openTextureSR =  sr = " + z3 + ", open =" + z7 + " srStrategyMode=" + this.mSRStrategy.getSRStrategyMode());
        if (FeatureManager.hasPermission("super_resolution")) {
            if (!isSupportSR()) {
                TTVideoEngineLog.d(logcatTag(), "[SRLog]openTextureSR disabled by VodSettings");
                return;
            }
            if (this.mSRStrategy.getSRStrategyMode() == 0) {
                return;
            }
            this.mSRStrategy.setSRStrategyMode(1);
            this.mUseSRTexture = z3;
            this.mTextureSrOpen = z7 ? 1 : 0;
            int i7 = (z3 && z7) ? 0 : Error.UserClose;
            if (this.mDynamicControlSR) {
                doOpenSR(z7 ? 1 : 0, i7);
            }
        }
    }

    public int parseP2PCDNType(String str) {
        int iIndexOf;
        int i7;
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf("cdn_type=")) == -1 || (i7 = iIndexOf + 9) >= str.length()) {
            return 0;
        }
        char cCharAt = str.charAt(i7);
        if (Character.isDigit(cCharAt)) {
            return Character.getNumericValue(cCharAt);
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void pause() {
        TTVideoEngineLog.i(logcatTag(), "pause," + this);
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(2);
        } else {
            _doPause();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void pauseByInterruption() {
        TTVideoEngineLog.i(logcatTag(), "pause by interruption");
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(11);
        } else {
            _pauseByInterruption();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void play() {
        TTVideoEngineLog.i(logcatTag(), "play:" + this);
        if (this.mState == 5) {
            TTVideoEngineLog.e(logcatTag(), "already released, return");
            return;
        }
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnginePlay(this.mEngineWrapper);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(1);
        } else {
            _doPlay();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void prepare() {
        TTVideoEngineLog.i(logcatTag(), "prepare," + this);
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(22);
        } else {
            _doPrepare();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void receivedError(Error error) {
        int i7;
        IVideoModel iVideoModel;
        IntertrustDrmHelper intertrustDrmHelper;
        this.mAllowedExpiredModel = false;
        _updateLogTime();
        if (this.mUserStopped) {
            this.mState = 0;
            return;
        }
        int i9 = this.mPlayAPIVersion;
        int i_getPlayerTime = _getPlayerTime();
        if (!this.mRetrying) {
            int i10 = this.mStartTime;
            if (i10 != 0) {
                this.mLastPlaybackTime = i10;
                this.mStartTime = 0;
            } else if (isInHousePlayer() || (!isInHousePlayer() && this.mPrepared && !this.mSeamSwitchingResolution)) {
                int i11 = this.mDuration;
                if (i11 <= 0 || i_getPlayerTime - i11 <= -1000) {
                    this.mLastPlaybackTime = i_getPlayerTime;
                } else {
                    this.mLastPlaybackTime = 0;
                }
            }
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        boolean z3 = mediaPlayer != null && (mediaPlayer.isOSPlayer() || this.mMediaPlayer.getPlayerType() == 3 || this.mMediaPlayer.getPlayerType() == 4 || this.mMediaPlayer.getPlayerType() == 5);
        int i12 = 2;
        if (!isInHousePlayer() && getConfigInt(34, this.mDrmType) == 2) {
            z3 = false;
        }
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 != null && (mediaPlayer2.getPlayerType() == 0 || this.mMediaPlayer.getPlayerType() == 2)) {
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mIsStartPlayAutomatically = true;
        }
        this.mErrorCount++;
        this.mAccumulatedErrorCount++;
        this.mState = 4;
        TTVideoEngineLog.i(logcatTag(), "videoEngine failed:" + error.toString());
        if (this.mShouldStop) {
            return;
        }
        if (error.code == -30001) {
            TTVideoEngineLog.d(logcatTag(), "auth failed");
            int i13 = error.internalCode;
            if (i13 == -310000 || i13 == -310003 || i13 == -310001 || i13 == -310002) {
                this.mMediaPlayer.release();
                this.mMediaPlayer = null;
                _notifyError(error);
                return;
            } else if (!FeatureManager.isLicenseExpired()) {
                _notifyError(error);
                return;
            }
        }
        int i14 = error.code;
        if (i14 == -1094995529) {
            TTVideoEngineLog.e(logcatTag(), "Invalid data found when processing input, not need to retry");
            _notifyError(error);
            return;
        }
        if (i14 == -499697 || i14 == -499696) {
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            _notifyError(error);
            return;
        }
        if (i14 == -499981 && !this.mCodecStrategyAdapter.isCodecStrategyValid()) {
            TTVideoEngineLog.e(logcatTag(), "Start codec failed, not need to retry");
            _notifyError(error);
            return;
        }
        int i15 = error.code;
        if (i15 == -9965) {
            TTVideoEngineLog.e(logcatTag(), "Data source is not set or invalid, not need to retry");
            _notifyError(error);
            return;
        }
        if (i15 == -499897) {
            TTVideoEngineLog.e(logcatTag(), "http forbidden 403");
            this.mLogger.setIntOption(142, 1);
            _notifyError(error);
            return;
        }
        if (error.domain.equals(Error.IntertrustDRM) && (intertrustDrmHelper = this.mIntertrustDrmHelper) != null) {
            intertrustDrmHelper.stop();
        }
        int i16 = error.code;
        if (i16 == -9939) {
            _notifyError(error);
            return;
        }
        if (i16 == -9987) {
            TTVideoEngineLog.e(logcatTag(), "can't decrypt video");
            _notifyError(error);
            return;
        }
        if (i16 == -9988) {
            TTVideoEngineLog.e(logcatTag(), "decode encryptionkey error, not need to retry");
            _notifyError(error);
            return;
        }
        if (i16 == -9990) {
            TTVideoEngineLog.e(logcatTag(), "invalid request, no need to retry");
            _notifyError(error);
            return;
        }
        if (this.mErrorCount >= 3) {
            TTVideoEngineLog.e(logcatTag(), "videoEngine retry failed");
            _notifyError(error);
            return;
        }
        if (this.mAccumulatedErrorCount >= getConfigInt(28, this.mMaxAccumulatedCountSetByUser)) {
            TTVideoEngineLog.e(logcatTag(), "videoEngine retry failed:reach maxAccumulatedErrorCount");
            _notifyError(error);
            return;
        }
        int i17 = error.code;
        if (i17 == -9966) {
            TTVideoEngineLog.e(logcatTag(), "invalid url");
            _notifyError(error);
            return;
        }
        if (i17 == -499897) {
            if (this.mIsDirectURL) {
                TTVideoEngineLog.e(logcatTag(), "directUrl 403");
                this.mLogger.setIntOption(142, 1);
                _notifyError(error);
                return;
            }
            TTVideoEngineLog.e(logcatTag(), String.format(Locale.getDefault(), "-499897 happen, enable MDL:%d, MDL running:%d, mdlFallbackApiRetry option:%d", Integer.valueOf(getConfigInt(160, this.mDataLoaderEnable)), Integer.valueOf(DataLoaderHelper.getDataLoader().isRunning() ? 1 : 0), Integer.valueOf(this.mFallbackApiRetry)));
            this.mLogger.setIntOption(142, 2);
        }
        String currentURL = this.mURLInfo.getCurrentURL();
        if ((error.domain.equals(Error.VideoOSPlayer) || error.equals(Error.VideoExoPlayer) || error.code == -499975) && !TextUtils.isEmpty(currentURL) && currentURL.startsWith(Module.MDL)) {
            if (this.mIsDirectURL && this.mDirectURL.startsWith(Module.MDL)) {
                DataLoaderHelper.getDataLoader().setIntValue(1004, -1);
                this.mDirectURL = DataLoaderHelper.getDataLoader()._getProxyUrl(this.mDirectURL);
                String strLogcatTag = logcatTag();
                StringBuilder sb2 = new StringBuilder("mdl failed: mIsDirectURL: ");
                sb2.append(this.mIsDirectURL);
                sb2.append(", mDirectUrlSrc: ");
                com.mbridge.msdk.video.bt.component.e.C(sb2, this.mDirectUrlSrc, strLogcatTag);
            } else if (!TextUtils.isEmpty(currentURL) && currentURL.startsWith(Module.MDL)) {
                DataLoaderHelper.getDataLoader().setIntValue(1004, -1);
                this.mURLInfo.setHostURL(DataLoaderHelper.getDataLoader()._getProxyUrl(currentURL));
                TTVideoEngineLog.i(logcatTag(), "mdl failed: urlInfo: ".concat(currentURL));
            } else if (error.domain.equals(Error.VideoOSPlayer) || error.domain.equals(Error.VideoExoPlayer)) {
                DataLoaderHelper.getDataLoader().setIntValue(1004, -1);
            }
        }
        this.mRetrying = true;
        if (error.domain.equals(Error.VideoOwnPlayer)) {
            this.mRetryingNotHandleError = true;
        }
        int retryStrategy = error.getRetryStrategy();
        String stringOption = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(1000) : this.mCodecType;
        boolean z7 = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(17) == 1 : this.mDashEnabled;
        boolean z10 = this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(33) == 1 : this.mBashEnabled;
        if ((stringOption.equals("h265") || stringOption.equals("h266") || z7 || z10 || this.mHttpsEnabled) && z3) {
            if (this.mConfigCenterVersion > 0) {
                this.mEngineConfig.setStringOption(1000, "h264");
            } else {
                this.mCodecType = "h264";
            }
            this.mDashEnabled = false;
            this.mEngineConfig.setIntOption(17, 0);
            this.mBashEnabled = false;
            this.mEngineConfig.setIntOption(33, 0);
            this.mEnableHttps = false;
            this.mEngineConfig.setIntOption(312, 0);
            this.mRetryEnableHttps = false;
            this.mForceCodec = "h264";
            retryStrategy = 1;
        }
        int iClearByErrcode = clearByErrcode(error, z3);
        if (iClearByErrcode == 10) {
            return;
        }
        if (iClearByErrcode != 11) {
            retryStrategy = iClearByErrcode;
        }
        int i18 = error.code;
        if (i18 == -499699 || i18 == -499698) {
            if (getConfigInt(37, this.mDrmRetry ? 1 : 0) != 1) {
                _notifyError(error);
                return;
            } else {
                this.mDrmType = 0;
                this.mEngineConfig.setIntOption(34, 0);
                retryStrategy = 3;
            }
        }
        if (this.mErrorCount == 2) {
            retryStrategy = 1;
        }
        if (this.mIsLocal || this.mIsDirectURL || ((z10 && this.mBashRetryRestartPlayer) || ((iVideoModel = this.mVideoModel) != null && iVideoModel.getVideoRefBool(253)))) {
            retryStrategy = 3;
        }
        if (this.mIsPlayItem) {
            this.mIsPlayItem = false;
            retryStrategy = 1;
        }
        com.mbridge.msdk.video.bt.component.e.z(retryStrategy, "retry strategy:", logcatTag());
        if (i9 != this.mPlayAPIVersion) {
            String strLogcatTag2 = logcatTag();
            StringBuilder sbQ = AbstractC3879d.q(i9, "APIVersion rollback from PLAY_API_VERSION_", " to PLAY_API_VERSION_");
            sbQ.append(this.mPlayAPIVersion);
            sbQ.append(" errorCount:");
            com.mbridge.msdk.video.bt.component.e.u(sbQ, this.mErrorCount, strLogcatTag2);
        }
        String str = this.mURLInfo.hostURL;
        if (!TextUtils.isEmpty(str) && str.startsWith(BASH_PREFIX_NAME)) {
            String.format("mem://bash/url_index:%d", this.urlIndexMap.get(this.currentResolution));
        }
        if (retryStrategy == 3 && !this.mIsLocal && error.code == -2139062143) {
            this.mMediaPlayer = null;
        }
        if (this.mIsPreloaderItem) {
            if (this.mVideoModel == null) {
                VideoInfoFetcher videoInfoFetcher = this.mFetcher;
                if (videoInfoFetcher != null) {
                    videoInfoFetcher.cancel();
                }
                i12 = 1;
            }
            this.mIsPreloaderItem = false;
            retryStrategy = i12;
        }
        if (error.code == -499981 && this.mCodecStrategyAdapter.isCodecStrategyValid()) {
            retryStrategy = 12;
        }
        if (error.code == -30001 && FeatureManager.isLicenseExpired()) {
            fallbackOSPlayer();
            i7 = 3;
        } else {
            i7 = retryStrategy;
        }
        if (i7 != 0) {
            this.mLogger.movieShouldRetry(error, i7, i9);
        }
        if (i7 == 1) {
            if (this.mLooperThread.checkSendMainLooper()) {
                this.mLooperThread.postMainLooperMessage(413, 0, 0, error, this.mAPIString);
            } else {
                this.mListenerCompact.onVideoURLRouteFailed(error, this.mAPIString);
            }
        }
        _retry(i7, error);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.TTVideoEngineInterface
    public void refreshEnginePara(Context context, int i7, Map map) {
        String strLogcatTag = logcatTag();
        StringBuilder sbQ = AbstractC3879d.q(i7, "refreshEnginePara, type:", ", Engine：");
        sbQ.append(this.mEngineWrapper);
        sbQ.append(", version:1.10.172.31-standard");
        TTVideoEngineLog.i(strLogcatTag, sbQ.toString());
        TTVideoEngineMonitor tTVideoEngineMonitor = this.mEngineStateMonitor;
        if (tTVideoEngineMonitor != null) {
            tTVideoEngineMonitor.startObserve(hashCode(), this.mEngineWrapper);
        }
        this.mContext = context;
        this.mPlayerType = i7;
        TTPlayerConfiger.setValue(1, (i7 == 2 || i7 == 5) ? 0 : 1);
        TTPlayerConfiger.setValue(2, i7 == 1);
        TTPlayerConfiger.setValue(26, i7 == 5);
        if (!TimeService.isUpdated()) {
            TimeService.updateTimeFromNTP(this.mContext);
        }
        TTVideoEngineLooperThread2 tTVideoEngineLooperThread2 = this.mLooperThread;
        byte b8 = tTVideoEngineLooperThread2 != null && tTVideoEngineLooperThread2.isStarted();
        this.mEnableLooperThread = SettingsHelper.helper().getVodInt(Module.VodKey.EngineEnableLooper_Int, 0) != 0;
        if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_ENABLE_LOOPER)) {
            this.mEnableLooperThread = ((Boolean) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_ENABLE_LOOPER)).booleanValue();
        }
        if (this.mEnableLooperThread) {
            HandlerThread handlerThread = null;
            Looper looper = (map == null || !map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_CALLBACK_LOOPER)) ? null : (Looper) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_CALLBACK_LOOPER);
            if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD)) {
                handlerThread = (HandlerThread) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD);
            }
            if (map != null && map.containsKey(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD_NOT_ALLOW_DESTROY)) {
                this.mLooperThread.setIntValue(0, ((Integer) map.get(TTVideoEngineInterface.ENGINE_PARAM_KEY_HANDLER_THREAD_NOT_ALLOW_DESTROY)).intValue());
            }
            if (b8 == true) {
                TTVideoEngineLog.i(logcatTag(), " Async->Async ---TTVideoEnginePool");
                this.mLooperThread.refreshAsyncPara(handlerThread, looper);
            } else {
                TTVideoEngineLog.i(logcatTag(), " Sync->Async ---TTVideoEnginePool");
                this.mLooperThread.start(handlerThread, looper);
            }
        } else if (b8 == true) {
            TTVideoEngineLog.i(logcatTag(), " Async->Sync ---TTVideoEnginePool");
            this.mLooperThread.closeEngineLooperThread();
        } else {
            TTVideoEngineLog.i(logcatTag(), " Sync->Sync ---TTVideoEnginePool");
        }
        this.mDataLoaderEnable = EngineGlobalConfig.getInstance().isOnlyUseMediaLoader() ? 1 : 0;
        this.mPlayDuration = new PlayDurationManager(this.mHeadsetMonitor);
        super.refreshEnginePara(context, i7, map);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void release() {
        TTVideoEngineLog.i(logcatTag(), "release," + this);
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        this.mShouldStop = true;
        this.mPrepared = false;
        this.mReleased = true;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(4);
        } else {
            _doRelease();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void releaseAsync() {
        PlayerMetrics.getInstance().refreshWhenEnd();
        TTVideoEngineLog.i(logcatTag(), "releaseAsync," + this);
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        this.mShouldStop = true;
        this.mPrepared = false;
        this.mReleased = true;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(5);
        } else {
            _doReleaseAsync();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void removeVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mListenerCompact.removeVideoEngineCallback(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void resetAllOptions() {
        this.mEngineConfig.reset();
        this.mPlayerCache = 0;
        this.mEnhancementType = 0;
        this.mScaleType = 0;
        this.mLayoutType = 0;
        this.mSettedKeys.clear();
        this.mCodecType = "h264";
        this.mRenderType = 3;
        this.mHardwareDecodeEnablePlayer2 = 0;
        this.mDecoderType = 0;
        this.mOpenVoiceEarly = 0;
        this.mBufferDataMiliSeconds = 0;
        this.mBufferTimeout = 30;
        this.mNetworkTimeout = 5;
        this.mTestAction = 0;
        this.mHlsEnabled = 0;
        this.mEncryptEnabled = 0;
        this.mDashEnabled = false;
        this.mBashEnabled = false;
        this.mHLSSeamlessSwitch = false;
        this.mEnableABR = 0;
        this.mStandAlongAbrStartUp = 0;
        this.mCleanSurfaceWhenReset = 0;
        this.mUseDNSCache = false;
        this.mDNSExpiredTime = 0;
        this.mDisableAccurateStart = 0;
        this.mP2PCDNType = 0;
        this.mForbidP2P = 0;
        this.mUseVideoModelCache = false;
        this.mVideoModelCache = null;
        this.mUseVideoModelCacheForce = false;
        this.mLoopStartTime = 0;
        this.mIsPreDecodeAutoPause = true;
        this.mLoopEndTime = 0;
        this.mLoopCount = 0;
        this.mReuseSocket = 0;
        this.mDataLoaderEnable = 0;
        this.mEnableOppoControl = 0;
        this.mIsUsePlayerDNS = -1;
        this.mEnableSharp = 0;
        this.mIsUseBoe = false;
        this.mEGLNeedWorkAround = 1;
        this.mOriginalRetry = 1;
        this.mLimitMDLCacheSize = 0;
        this.mTestNetSpeedDiff = 500;
        this.mMaxBufferDataMilliSeconds = 5000;
        this.mMovPreferNearestSample = 0;
        this.mSkipFfmpegFindStreamInfo = 0;
        this.mMaxFps = 0;
        this.mEnableDynamicFrameDropping = 0;
        this.mFrameDroppingMultiple = 10;
        this.mFrameDroppingCheckPeriod = 300;
        this.mFrameDroppingCheckCount = 3;
        this.mHWMaxFps = 0;
        this.mHWEnableDynamicFrameDropping = 0;
        this.mHWFrameDroppingMultiple = 10;
        this.mHWFrameDroppingCheckPeriod = 300;
        this.mHWFrameDroppingCheckCount = 3;
        this.mEnableHWDropFrameWhenVOIsInDropState = 0;
        this.mEnableHWDropFrameWhenAVOutSyncing = 0;
        this.mCodecFramesDrop = -1;
        this.mFrameDropNum = 2;
        this.mKsyFrameWait = 1;
        this.mLoopReferVideo = 0;
        this.mSkipAudioGraph = 0;
        this.mMediaCodecRender = 1;
        this.mUseMediacodecAudio = 0;
        this.mMediaCodecSyncMode = 0;
        this.mOutputLog = 0;
        this.mExposeSignal = 0;
        this.mNotifyBufferingDirectly = 0;
        this.mUseQcomLowLatency = 0;
        this.mMediaCodecSkipNonRef = 0;
        this.mAVSyncInterruptEnable = 0;
        this.mEnableVolumeBalance = 0;
        this.mBestResolutionType = 0;
        this.mDisablePlayerTimeOut = 0;
        this.mEnableSeekInterrupt = 0;
        this.mAllowedExpiredModel = false;
        this.mUseTextureRender = 0;
        this.mIsDisableShortSeek = 0;
        this.mEnableStartTimeSkipAvSkipSerial = 0;
        this.mEnableHttps = false;
        this.mCheckHijack = false;
        this.mAsyncPlayHitVMCache = false;
        this.mIsUseServerDns = false;
        TTPlayerConfiger.setValue(24, 24);
        this.mUseAudioHWDec = 0;
        this.mDefaultRenderType = 3;
        this.mSeekEndEnabled = 0;
        this.mDrmType = 0;
        this.mDrmDowngrade = 0;
        this.mDrmRetry = true;
        this.mDrmCloseRootCheck = 0;
        this.mSoloPlayEnable = 1;
        this.mTimeBarPercentage = 0;
        this.mEnableIndexCache = 0;
        this.mCacheJFrameField = 0;
        this.mEnableFragRange = 0;
        this.mRangeMode = 0;
        this.mLazySeek = 1;
        this.mFFCodecerHeaacV2Compat = 0;
        this.mReadMode = 0;
        this.mVideoRangeSize = 1048576;
        this.mAudioRangeSize = TTVideoEngineInterface.DEFAULT_AUDIO_RANGE_SIZE;
        this.mVideoRangeTime = 5000;
        this.mAudioRangeTime = 10000;
        this.mHijackRetryMainDNSType = 2;
        this.mHijackRetryBackupDNSType = 0;
        this.mHijackRetry = true;
        this.mIsTTHlsDrm = 0;
        this.mABRSpeedPredictOutType = 0;
        this.mVoiceType = -1;
        this.mUseCodecPool = 0;
        this.mAccurateLayout = 0;
        this.mHardwareDropNonRef = 0;
        TTVideoEngineConfig.openPerformanceUtils = false;
        this.mFallbackApiRetry = 0;
        this.mEnableSourceRefreshStrategy = false;
        this.mEglVersion = 2;
        this.mNeedAdaptiveWorkaround = 0;
        this.mABRTimerIntervalMilliseconds = 500;
        this.mABRSwitchMode = 0;
        this.mABRSwitchSensitivity = 0;
        this.mABRSwitchCSModel = 1;
        this.mABROnceType = 0;
        this.mABRStartupSpeedType = 4;
        this.mABRStartupModel = 0;
        this.mABRWithSR = 0;
        this.mABRFixedLevel = 2;
        Resolution resolution = Resolution.Undefine;
        this.mABR4GMaxResolutionIndex = resolution.getIndex();
        this.mDowngradeResolutionIndex = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.mWifiDefaultResolutionIndex = resolution2.getIndex();
        this.mABR4GMaxResolutionMode = 0;
        this.mStartupMaxBitRateIndex = resolution2.getIndex();
        this.mABRProbeMode = 0;
        this.mABREnableAggressivePortraitLowBit = 0;
        this.mScreenWidth = -1;
        this.mScreenHeight = -1;
        this.mPlayerViewWidth = -1;
        this.mPlayerViewHeight = -1;
        this.mEnableAsync = 0;
        this.mRadioModeEnable = 0;
        this.mDelayBufferingUpdate = 0;
        this.mPostPrepare = 0;
        this.mStopSourceAsync = 0;
        this.mDisableHWDecSeamless = 0;
        this.mDisableMcReuse = 0;
        this.mFirstRangeSize = 0;
        this.mFirstFrameSecOffset = 0.0f;
        this.mNetSpeedLevel = -1;
        this.mEnableVideoCodecPixelAlign = 0;
        this.mSegmentFormatFlag = 2;
        this.mEnableDirectUrlCheck = 0;
        this.mCodecFrcLevel = 0;
        this.mPrepareCacheMs = 1000;
        this.mUseFallbackAPI = true;
        this.mDirectUrlBashEnabled = false;
        this.mUpdateTimestampMode = 1;
        this.mEnableOpenTimeout = 1;
        this.mEnableBarrageMask = 0;
        this.mEnableAIBarrage = 0;
        this.mEnableMaskThread = 0;
        this.mEnableAIBarrageThread = 0;
        this.mEnableCacheTimeStamp = 0;
        this.mEnableSub = 0;
        this.mEnableOptSubLoadTime = 0;
        this.mMaskDelayLoading = 0;
        this.mMaskRangeOpt = 1;
        this.mMaskHeaderLen = 0;
        this.mMaskEnableDataloader = 1;
        this.mEnableSubThread = 0;
        this.mThreadSafeRefSwitcher = 0;
        this.mOpenSubRetryTimes = -1;
        this.mEnableOptSubSearch = 0;
        this.mEnableRecreateSubIfDetached = 0;
        this.mSeekExact = 0;
        this.mKeepFormatThreadAlive = 0;
        this.mAEType = 0;
        this.mSkipBufferTimeout = 0;
        this.mLiveStartIndex = -3;
        this.mEnableRefreshByTime = 0;
        this.mCurrentSubId = 0;
        this.mEnableFlushSeek = 0;
        this.mSpeedXDrop = 0;
        this.mUseServerDecodingMode = false;
        this.mEnableSpeedReport = false;
        TTVideoEngine.sReportSpeedInfoMaxWindowSize = 100;
        this.mEnableClearMDLCache = 0;
        this.mClearShutDown = false;
        this.mPosUpdateInterval = 0;
        this.mEnableLoadControlBufferingTimeout = 0;
        this.mFindStreamInfoProbeSize = GmsVersion.VERSION_LONGHORN;
        this.mFindStreamInfoProbDuration = 0;
        this.mNetworkReconnectCount = 0;
        this.mDummyAudioSleep = 1;
        this.mDisablePlayerStayAwake = 0;
        this.mEnableVideoFrameMetaCallback = 0;
        this.mNoAVSync = 0;
        this.mOverlayMode = 0;
        this.mRenderHDR2SDR = 0;
        this.mSyncUpdateSurface = 0;
        this.mEnableHeartBeat = false;
        this.mHeartBeatInterval = 300;
        this.mEnableNativeYV12Render = 0;
        this.mForceCloseCodec = 0;
        this.mFilePlayNoBuffering = 0;
        this.mNoBufferUpdate = 0;
        this.mClipHEAACV2FirstPtsPacket = 0;
        this.mWaitForFetchInfoResult = true;
        this.mGetPositionSkipLooper = false;
        this.mFirstFrameOpenTexture = 0;
        this.mEnableDebugUINotify = 0;
        this.mSendEngineMsgTimeout = 0L;
        this.mGetMasterClockByPts = 0;
        this.mAlwaysDoAVSync = 0;
        this.mResumeFileIOBlockThresMs = 0;
        this.mSurfaceHolderByKernel = 0;
        this.mMediacodecStopTimeout = 0;
        this.mEnableFastStop = 0;
        this.mEnableCodecRecycle = 0;
        this.mEnableVideoTimestampMonotonic = 0;
        this.mFeedPacketUntilEmpty = 0;
        this.mEnableDemuxNonBlockRead = 0;
        this.mEnableFallbackSWDec = 1;
        this.mEnableThreadPriority = 0;
        this.mThreadPriorityValue = 0;
        this.mEnableVodVideoRenderStall = 0;
        this.mRenderStallThreshold = 0;
        this.mEnableOptInaccurateStart = 0;
        this.mEnableOptSeekClk = 0;
        this.mEnableAudioTrackSmoothClock = 0;
        this.mDisableSpiltVoiceWrite = 0;
        this.mNativeRenderRotationAdapt = 0;
        this.mIgnoreAudioRenderEOSDelayMs = 0;
        this.mIgnoreDirectlyBuffering = 0;
        this.mDynamicThreadPriorityValue = 0;
        this.mAudioStreamType = -2;
        this.mAudioChannelType = 0;
        this.mAudioTrackSessionId = -1;
        this.mEnableOutletDropLimit = false;
        this.mEnableMediaCodecRealtime = 1;
        this.mQueryWinEnable = -1;
        this.mPreferNearestMaxPosOffset = -1;
        this.mMediaCodecAsyncModeEnable = -1;
        this.mSettingCodecName = -1;
        this.mAVsyncRefined = -1;
        this.mOnlyPlayAudioForBothStream = -1;
        this.mCodecAndSurfaceReuse = -1;
        this.mMCMaxWidth = -1;
        this.mMCMaxHeight = -1;
        this.mIgnoreSurfaceCreated = -1;
        this.mForbidBufferingNotFinished = -1;
        this.mAudioInfoId = -1;
        this.mPreciseCache = 0;
        this.mEnableClockResumeResetEof = 0;
        this.mMdlEnableSeekReopen = 0;
        this.mSkipStartWhenPrepared = false;
        this.mNativeCallAbr = 0;
        this.mEnablePreRenderBufferingUpdate = 0;
        this.mPreRenderBufferingUpdatePercentage = 0;
        this.mGearStrategyEnabled = 0;
        this.mQuickGetFileCache = false;
        this.mEnableHEAACV2PtsMSCorrection = 0;
        this.mEnableVC1BlockList = 1;
        this.mEnableHChipAdaptiveWorkAround = 0;
        this.mEnableMChipSkipAdaptiveWorkAround = 0;
        this.mEnableCPPh265CodecOpt = 0;
        this.mEnableMp4Check = 0;
        this.mEnableDeinterlace = 0;
        this.mReportFirstFrameFrameBufferOnly = 0;
        this.mEnableTextureRenderNoRenderCheck = 0;
        this.mSupportPlayWhenNoSurface = 0;
        this.mEnableGetPlayerReqOffset = 1;
        this.mExoRenderReadyMs = -1;
        this.mExoConsecutiveFailNum = -1;
        this.mExoCodecReusable = 0;
        this.mExoCodecAsyncInitEnable = 0;
        this.mExoAllowMediaCodecHelper = 0;
        this.mEnableTmpLog = 0;
        this.mEnbalePreDemux = 0;
        this.mEnableForceDisableOESRender = false;
        this.mForceDisableOESRender = false;
        this.mStopCloseIO = 0;
        this.mEnableCPPh266CodecOpt = 0;
        this.mEnableAudioMemIntergration = 0;
        this.mEnableBufferingLowerCapacity = 0;
        this.mAutoAddMedia = 1;
        this.mForbidOSPlayer = 0;
        this.mIsStartPlayAutomatically = true;
        this.mCleanWhenStop = 0;
        this.mMaxAccumulatedCountSetByUser = 30;
        this.mSetTrackVolume = 0;
        this.mDisableResetSystemVolume = 0;
        this.mFallbackExoFirst = -1;
        this.mPrecisePausePts = 0L;
        this.mSubHostName = "";
        this.mSubLanIds = "";
        this.mSubIds = "";
        this.mSubFormat = "";
        this.mABR4GMaxResolutionQuality = null;
        this.mDowngradeResolutionQuality = null;
        this.mWifiDefaultResolutionQuality = null;
        this.mStartupMaxBitRateQuality = null;
        this.mClassLoaderState = null;
        this.mCheckInfoString = null;
        this.mPrivCodecName.clear();
        this.mCodecType = "h264";
        this.mExoLoadControlParameters = null;
        this.mEnableSetPlayInfoToP2P = 1;
        this.mUseVdpDisk = -1;
        this.mTestNetSpeed = -1;
        this.mEnableNetLevel = 0;
        this.mTestNetSpeedListener = null;
        this.mTTSpeedListener = null;
        this.mHttpsEnabled = false;
        this.mIsDashSource = false;
        this.mHasSetHardWare = false;
        this.mHasSetAESrcLoudness = false;
        this.mHasSetAESrcPeak = false;
        this.mHasSetAEVolumeInfo = false;
        this.mAEForbidCompressor = false;
        this.mRotation = 0;
        this.mIsMirrorHorizontal = false;
        this.mIsMirrorVertical = false;
        this.mForbidh265SoftwareDecode = 1;
        this.mPlayAPIVersion = 0;
        this.mAuthorization = "";
        this.mSubAuthToken = "";
        this.mUseQcomVpp = 0;
        this.mQcomVppLevel = -1;
        this.mAEPreGain = 0.25f;
        this.mAEThreshold = -18.0f;
        this.mAERatio = 8.0f;
        this.mAEPredelay = 0.007f;
        this.mSrcLoudness = 0.0f;
        this.mSrcPeak = 0.0f;
        this.mTarLoudness = -16.0f;
        this.mReleaseTime = 200.0f;
        this.mLookAheadTime = 3.0f;
        this.mSpeedXDropFPSLimit = 50.0f;
        this.mEnableTextureRenderNoRenderCheck = 0;
        this.mVideoID = null;
        this.mHaveSetSpeedTest = false;
        this.mPlayType = 0;
        this.mHeaders.clear();
        this.mNetClient = null;
        this.mDataSource = null;
        this.mSubDesInfoModel = null;
        this.mListenerCompact = new ListenerCompact();
        this.mMaskInfoListener = null;
        this.mAIBarrageInfoListener = null;
        this.mSubInfoListener = null;
        this.mSubInfoCallBack = null;
        this.mVideoInfoListener = null;
        this.mVideoEngineInfoListener = null;
        this.mCacheFilePathListener = null;
        this.mExternVideoLoggerListener = null;
        this.mPlayerEventListener = null;
        this.mVideoEngineGetInfoListener = null;
        this.mExternLogKey = null;
        synchronized (this.mExtraSurfaceQueue) {
            this.mExtraSurfaceQueue.clear();
        }
        this.mSurfaceCallback = null;
        this.mVideoModel = null;
        this.mKeyseed = null;
        this.mFallbackAPI = null;
        this.mVideoModelVersion = 0;
        this.mLogger.reset();
        this.mFetcher = null;
        DNSParser dNSParser = this.mDNSParser;
        if (dNSParser != null) {
            dNSParser.setCompletionListener(null);
            this.mDNSParser = null;
        }
        SubInfoFetcher subInfoFetcher = this.mSubFetcher;
        if (subInfoFetcher != null) {
            subInfoFetcher.setListener(null);
            this.mSubFetcher = null;
        }
        this.mPlayStartTime = -1L;
        this.mRenderStartTime = -1L;
        this.currentBitrate = -1L;
        this.currentResolution = Resolution.Standard;
        this.expectedResolution = Resolution.Auto;
        this.lastResolution = resolution;
        this.mLastSwitchResolutionTime = 0L;
        this.currentVideoInfo = null;
        this.mDynamicAudioInfo = null;
        this.mDynamicVideoInfo = null;
        this.mURLs = null;
        this.urlIndexMap.clear();
        this.urlIPMap.clear();
        this.dashVideoUrlMap.clear();
        this.dashAudioUrlMap.clear();
        this.currentHost = "";
        this.mAPIString = null;
        this.mSeamSwitchingResolution = false;
        this.mResolutionSwitching = false;
        this.mResolutionSwitchingStartTime = 0L;
        this.mHasFetchedSubtitle = false;
        this.mHasAudioFirstFrameShown = false;
        this.mStartTime = 0;
        this.mFileKey = null;
        this.mDecryptionKey = "";
        this.mSpadea = "";
        this.mTokenUrlTemplate = "";
        this.mGroupID = "";
        this.mIsPreloaderItem = false;
        this.mPreloaderItem = null;
        this.mIsFeedInfo = false;
        this.mIsPlayItem = false;
        this.mPlayItem = null;
        this.mFirstURL = true;
        this.mFirstHost = true;
        this.mFirstIP = true;
        this.mFirstQuality = true;
        this.mFirstQualityType = true;
        this.mFirstResolution = true;
        this.mCacheControlEnabled = false;
        this.mIsPrepareDecodeOnly = false;
        this.mOSPlayerIgnoreHeaders = false;
        this.mUnsupportedSampleRatesInBinary = 0;
        this.mBufferingStartT = 0L;
        this.mPauseStartT = 0L;
        this.mPlayFd = null;
        this.mPipeOffset = 0L;
        this.mPipeLength = 0L;
        this.mMediaDataSource = null;
        this.mVideoModelCache = null;
        this.mIsFetchingInfo = false;
        this.mResolutionMap = null;
        this.mUsingDataLoaderPlayTaskKeys.clear();
        this.mUsingDataLoaderPlayFilePaths.clear();
        this.mUsingDataLoaderPlayRawKey = null;
        this.mAudioProcessor = null;
        this.mTraitObjManager.removeAll();
        this.mTextureFirstFrame = false;
        this.mPlayerFirstFrame = false;
        this.mTextureRenderErrorMsg = null;
        this.mDecodedVideoFirstFrame = false;
        this.mTextureSrOpen = 0;
        this.mOldTextureAlgType = -1;
        this.mTextureAlgType = -1;
        this.mTextureSRBinPath = null;
        this.mTextureSROclModuleName = null;
        this.mTextureSRDspModuleName = null;
        this.mMaxTextureWidth = 0;
        this.mMaxTextureHeight = 0;
        this.mLensBundle = null;
        this.mPlayBackUsedSR = false;
        this.mTRSrategy.reset(this.mTextureSurface, this.mHasFirstFrameShown);
        this.mUseSRTexture = false;
        this.mSRIgnoreRes = false;
        this.mAsyncInitSR = false;
        this.mAsyncInitEffect = false;
        this.mDynamicControlSR = false;
        this.mSRStrategy = new SRStrategy();
        this.mOverlayMode = 0;
        this.mEffectBundle.clear();
        this.mEnableSRStrategy = false;
        this.currentParams = null;
        this.expectedParams = null;
        this.mCurrentQuality = "";
        this.mCurrentQualityDesc = "";
        this.mCurrentQualityType = 0;
        this.mHandler = null;
        this.mRetryEnableHttps = false;
        this.mHijackRetryCount = 0;
        this.mCheckInfoString = null;
        this.mShouldUseAudioRenderStart = false;
        this.mLastSetSurfaceNullTime = 0L;
        this.mSetValidSurfaceTimeout = 0;
        this.mLoadControlInterface = null;
        this.mMaskInfoInterface = null;
        this.mAIBarrageInfoInterface = null;
        this.mSubInfoInterface = null;
        this.mVVTime = 0L;
        this.mVideoPreloadSize = 0L;
        this.mURLInfo = new URLInfo();
        this.mTTHlsDrmToken = "";
        this.mAsyncPlayer = null;
        this.mStartupSwitchCSModel = -1;
        this.mStartupModel = -1;
        this.mStartUpBitrate = -1L;
        this.mPredictStartBitrate = -1L;
        this.mUserExpectedBitrate = -1L;
        this.mDowngradeBitrate = -1L;
        this.mMaxCacheBitrate = -1L;
        this.mAbrStartupBitrateBeforeFitScreen = -1L;
        this.mAbrStartUpSpeed = -1.0f;
        this.mAbrStartUpPredictSpeed = -1.0f;
        this.mAbrStartUpAverageSpeed = -1.0f;
        this.mAbrUserQualitySensitivity = -1.0f;
        this.mAbrUserEnterFullScreen = -1;
        this.mAbrVer = null;
        this.mNetVer = null;
        this.mStartUpResolution = "";
        this.mAbrSrInfo = "";
        this.mAbrStartupInfo = "";
        this.mGearStrategyEnabled = 0;
        this.mGearStrategyConfig = new GearStrategyConfig();
        this.mSpeedShiftConfig = null;
        this.mABRModule = null;
        this.mPlayStartTimestamp = 0L;
        this.mABRCurrentDownloadedAudioBitrate = 0;
        this.mABRStartupBandwidthParameter = 0.9f;
        this.mABRStallPenaltyParameter = 9.0f;
        this.mABRSwitchPenaltyParameter = 2.0f;
        this.mABRBandwidthParameter = 1.0f;
        this.mNetworkSpeedReportSamplingRate = 0.0f;
        this.mEnableDowngradeAsyncCodec = 0;
        this.mEnableMediaCodecSyncClose = 0;
        this.mEnableSeekBuffering = 0;
        this.mh266NalsizeCheck = 0;
        this.mHardwareCodecerFlushClose = 0;
        this.mOptAudioRenderTimeReport = 0;
        this.mBT601CloseCodecAsync = 0;
        this.mForbidFallbackNativeRender = 0;
        this.mDecoderRenderContinueRetry = 0;
        this.mDecoderRenderClearSurface = 0;
        this.mDecoderRenderClearTextureRenderRef = 0;
        this.mTraceId = "";
        this.mVC2DecodecLowLatency = 0;
        this.mVC2WppMode = 0;
        this.mVC2DynamicControl = 0;
        this.mAudioPtsMSCorrectionExtension = 0;
        this.mFetchWithAbilityOption = false;
        this.mLowerAudioMemCapacity = 0;
        this.mVC2ThreadNum = 4;
        this.mEnableLooperThread = false;
        this.mBashDashDefaultMDLKeys.clear();
        this.mBarrageMaskUrl = null;
        this.mAIBarrageUrl = null;
        this.mMaskFileHash = null;
        this.mSubPathInfo = null;
        this.mFileHashs.clear();
        this.mReadCacheMode = 0;
        this.mAutoRangeOffset = 0;
        this.mDangerBufferThreshold = 0;
        this.mSecureBufferThreshold = 0;
        this.mCurPosition = -1;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mIntertrustDrmHelper = null;
        this.mFrameCount = 0;
        this.mHeartBeatStarted = false;
        this.mPlayDurationExcludePlayerMethod = false;
        this.mSRNotUseReason = 0;
        this.mMDLFetcherListener = null;
        this.mFFmpegProtocol = null;
        this.mForceCodec = null;
        this.mHlsSubDemuxerProbeType = -1;
        this.mAsyncManageResource = -1;
        this.mAudioUseDirectBuffer = -1;
        this.mCloseCodecPool = -1;
        this.mMaxCodecNumsInPool = -1;
        this.mDummySurfaceForbid = -1;
        this.mEnableOptimizeMp4Abr = 0;
        this.mEnableMediaCodecFairMutex = 0;
        this.mEnableRangeOptimize = 0;
        this.mThreadName2CharSuffix = 0;
        this.mEnableOptimizePrerender = 0;
        this.mEnableAsyncDownload = 0;
        this.mEnablePreloadGear = 0;
        this.mEnableAsyncProbe = 0;
        this.mEnableOptimizeAsyncDownload = 0;
        this.mEnableCacheInfo = 0;
        this.mEnableOptimizeRadioMode = 0;
        this.mEnableOptimizeIO = 0;
        this.mEnableOptimizeDashSeek = 0;
        this.mAnRenderRefreshSurface = 0;
        this.mBashRetryRestartPlayer = false;
        this.mEnableSCABRStrategy = false;
        this.mDisplayMode = new DisplayMode();
        this.mEnableReportFirstAVSyncFrame = 1;
        this.mEnableReportPreloadTraceId = false;
        super.resetAllOptions();
        this.effectTypeSet = new CopyOnWriteArraySet();
        this.mErrorThrowOptEnable = false;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void resetByPool() {
        TTVideoEngineLog.i(logcatTag(), "resetByPool,  Engine:" + this.mEngineWrapper);
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(33);
        } else {
            _doResetByPool();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void resetByPoolSyncPart() {
        TTVideoEngineLog.i(logcatTag(), "resetByPoolSyncPart,this:" + this);
        setSurfaceSync(null);
        setSurfaceHolderSync(null);
        releaseTextureRenderRef();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void resetMediaPlayerOptions() {
        super.resetMediaPlayerOptions();
        if (this.mEnableVolumeBalance == 1) {
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREGAIN, this.mAEPreGain);
            this.mMediaPlayer.setFloatOption(304, this.mAEThreshold);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY, this.mAEPredelay);
            this.mMediaPlayer.setFloatOption(305, this.mAERatio);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, this.mAEType);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, this.mSrcLoudness);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, this.mTarLoudness);
            this.mMediaPlayer.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, this.mSrcPeak);
            this.mMediaPlayer.setFloatOption(1151, this.mReleaseTime);
            this.mMediaPlayer.setFloatOption(1152, this.mLookAheadTime);
            this.mMediaPlayer.setFloatOption(1153, this.mLuRange);
            this.mMediaPlayer.setFloatOption(1154, this.mLuStart);
            this.mMediaPlayer.setFloatOption(1155, this.mLuEnd);
            this.mMediaPlayer.setFloatOption(1156, this.mMaxMomLu);
            this.mMediaPlayer.setFloatOption(1157, this.mMaxShortermLu);
            this.mMediaPlayer.setIntOption(1159, this.mVolumInfoVer);
            this.mMediaPlayer.setIntOption(1160, this.mDeviceAEPlayAbility);
            this.mMediaPlayer.setStringOption(1158, this.mAEConfigJson);
            this.mMediaPlayer.setStringOption(1161, this.mVolumeInfoJson);
            this.mMediaPlayer.setStringOption(1162, this.mAEGraphConfig);
        }
        this.mMediaPlayer.setIntOption(224, this.mEnableClockResumeResetEof);
        this.mMediaPlayer.setIntOption(302, this.mEnableVolumeBalance);
        this.mMediaPlayer.setIntOption(370, this.mEnableLoadControlBufferingTimeout);
        this.mMediaPlayer.setIntOption(570, this.mMdlEnableSeekReopen);
        this.mMediaPlayer.setIntOption(855, this.mAVSyncInterruptEnable);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, (this.mIsStartPlayAutomatically && this.mIsPreDecodeAutoPause) ? 0 : 1);
        TTVideoEngineLog.i(logcatTag(), "pre decode auto pause : " + this.mIsPreDecodeAutoPause);
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("read cache mode : ");
        sb2.append(this.mIsStartPlayAutomatically);
        sb2.append("start time skip: ");
        com.mbridge.msdk.video.bt.component.e.u(sb2, this.mEnableStartTimeSkipAvSkipSerial, strLogcatTag);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE, this.mIsStartPlayAutomatically ? 0 : this.mReadCacheMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET, this.mAutoRangeOffset);
        this.mMediaPlayer.setIntOption(1013, this.mEnableStartTimeSkipAvSkipSerial);
        if (this.mDangerBufferThreshold > 0) {
            TTVideoEngineLog.i(logcatTag(), "buffer threshold enable");
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL, 1);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, this.mDangerBufferThreshold);
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD, this.mSecureBufferThreshold);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_BYTEVC1_SW_FORBIDDEN, this.mForbidh265SoftwareDecode);
        this.mMediaPlayer.setStringOption(462, DrmUtils.getEngineUniqueId(this.mContext));
        long drmExpireTime = DrmUtils.getDrmExpireTime(this.mAuthorization);
        if (drmExpireTime > 0) {
            this.mMediaPlayer.setLongOption(471, drmExpireTime);
        }
        ListenerCompact listenerCompact = this.mListenerCompact;
        if (listenerCompact != null) {
            String encryptedLocalTime = listenerCompact.getEncryptedLocalTime();
            if (TextUtils.isEmpty(encryptedLocalTime)) {
                return;
            }
            this.mMediaPlayer.setStringOption(472, encryptedLocalTime);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void saveEvent() {
        this.mLooperThread.runOnLooperThread(new d(this, 0));
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Bitmap saveFrame() {
        VideoSurface videoSurface = this.mTextureSurface;
        if (videoSurface == null) {
            return null;
        }
        try {
            return videoSurface.saveFrame();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void seekTo(int i7, SeekCompletionListener seekCompletionListener) {
        com.mbridge.msdk.video.bt.component.e.z(i7, "seek to time:", logcatTag());
        this.mSeekCompletionListener = seekCompletionListener;
        if (this.mMediaPlayer != null && this.mStarted) {
            _updateCurrentPlaybackPosition(i7, false);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(7, i7);
        } else {
            _seekTo(i7, false);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setABRListener(ABRListener aBRListener) {
        this.mListenerCompact.setABRListener(aBRListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAIBarrageInfoListener(AIBarrageSimpleCallback aIBarrageSimpleCallback) {
        com.mbridge.msdk.video.bt.component.e.u(new StringBuilder("AIBarrage: set listen exist: "), aIBarrageSimpleCallback != null ? 1 : 0, logcatTag());
        this.mAIBarrageInfoListener = aIBarrageSimpleCallback;
        if (this.mAIBarrageInfoInterface == null) {
            this.mAIBarrageInfoInterface = new MaskInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.4
                @Override // com.ss.ttm.player.MaskInfo
                public void onMaskInfoCallback(int i7, int i9, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mAIBarrageInfoListener == null || tTVideoEngineImpl.getConfigInt(512, tTVideoEngineImpl.mEnableAIBarrage) <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "AIBarrage listener is null or switcher is off");
                    } else {
                        TTVideoEngineImpl.this.mAIBarrageInfoListener.onBarrageInfoCallBack(i7, i9, str);
                    }
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAIBarrageUrl(String str) {
        com.mbridge.msdk.video.bt.component.e.A("AIBarrage: setUrl ", str, logcatTag());
        this.mAIBarrageUrl = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAdditionSubModel(SubModelProvider subModelProvider) {
        TTVideoEngineLog.d(logcatTag(), "subtitle: set addition sub model: " + subModelProvider.toString());
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setStringOption(1600, subModelProvider.toString());
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setAsyncInit(boolean z3, int i7) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(50, z3 ? 1 : 0, i7);
        } else {
            _doSetAsyncInit(z3, i7);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        if (this.mAsyncSetAudioProcessor == 1 && this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(109, TTVideoEngineInterface.PLAYER_OPTION_AUDIO_PROCESSOR_OBJECT, 0, audioProcessor);
            return;
        }
        this.mAudioProcessor = audioProcessor;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(audioProcessor);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setAutoRangeRead(int i7, int i9) {
        TTVideoEngineLog.i(logcatTag(), "set auto range read = " + i7 + ", " + i9);
        this.mReadCacheMode = i7;
        this.mAutoRangeOffset = i9;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBarrageMaskHeadLen(int i7) {
        com.mbridge.msdk.video.bt.component.e.z(i7, "setBarrageMaskHeadLen ", logcatTag());
        this.mMaskHeaderLen = i7;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBarrageMaskUrl(String str) {
        com.mbridge.msdk.video.bt.component.e.A("setBarrageMaskUrl ", str, logcatTag());
        this.mBarrageMaskUrl = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBarrageMaskUrlUseDataLoader(String str, String str2) {
        com.mbridge.msdk.video.bt.component.e.A("setBarrageMaskUrl ", str, logcatTag());
        this.mBarrageMaskUrl = str;
        this.mMaskFileHash = str2;
        StrategyHelper.buildMaskInfo(this.mMediaInfoMap, str, str2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setBufferThresholdControl(int i7, int i9) {
        TTVideoEngineLog.i(logcatTag(), "setBufferThresholdControl= " + i7 + ", " + i9);
        if (i7 <= 0 || i9 <= 0) {
            return;
        }
        if (DataLoaderHelper.getDataLoader().getIntValue(1150) == 1) {
            i7 = 0;
            i9 = 0;
        }
        this.mDangerBufferThreshold = i7;
        this.mSecureBufferThreshold = i9;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCacheControlEnabled(boolean z3) {
        this.mCacheControlEnabled = z3;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCacheFilePathListener(CacheFilePathListener cacheFilePathListener) {
        this.mCacheFilePathListener = cacheFilePathListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCacheInfoLists(String[] strArr, long[] jArr) {
        DataLoaderHelper.getDataLoader().setCacheInfoLists(strArr, jArr);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomHeader(String str, String str2) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(57, 0, 0, str, str2);
        } else {
            _doSetCustomHeader(str, str2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomHeaderSync(String str, String str2) {
        _doSetCustomHeader(str, str2);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setCustomInfo(videoEventCustomInfo, obj);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setCustomStr(String str) {
        if (this.mLogger == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (str.length() > 512) {
            str = str.substring(0, 512);
            TTVideoEngineLog.i(logcatTag(), "customStr too long to be truncated!");
        }
        this.mLogger.setCustomStr(str);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDataSource(DataSource dataSource) {
        this.mDataSource = dataSource;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDecryptionKey(String str) {
        TTVideoEngineLog.i(logcatTag(), "setDecryptionKey");
        this.mDecryptionKey = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDefaultFileCacheDir(String str) {
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setDirectURL(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(19, 0, 0, str);
        } else {
            _doSetDirectURL(str, new String[]{str});
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(str, str2, this.mVideoID);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoaderByFilePath(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(21, 0, 0, str, str2);
        } else {
            setDirectUrlUseDataLoaderByFilePath(new String[]{str}, str2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDisplayMode(View view, int i7) {
        this.mLooperThread.runOnLooperThread(new j(this, view, i7));
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setEffect(Bundle bundle) {
        TTVideoEngineLog.d(logcatTag(), "setEffect:" + bundle.toString() + " TextureSurface:" + this.mTextureSurface);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_ACTION) == 21 && bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) == 5) {
            setSRInitConfigWithBundle(bundle);
        } else if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) == 1) {
            bundle.putBoolean(TextureRenderStrategyInterface.KEY_STRATEGY_HAS_FIRST_FRAME_SHOW, this.mHasFirstFrameShown);
            this.mTRSrategy.setEffect(bundle, this.mTextureSurface);
        } else {
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setEffect(bundle);
            } else {
                this.mEffectBundle.offer(bundle);
            }
        }
        this.mLogger.setEffect(bundle);
        try {
            if (bundle.containsKey(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
                this.effectTypeSet.add(Integer.valueOf(bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setEncodedKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(logcatTag(), "setEncodedKey");
        this.mSpadea = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setExpectedParams(@NonNull Resolution resolution, @Nullable Map<Integer, String> map) {
        this.expectedResolution = resolution;
        this.expectedParams = map;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setExternLogListener(ExternVideoLoggerListener externVideoLoggerListener, String str) {
        this.mExternVideoLoggerListener = externVideoLoggerListener;
        this.mExternLogKey = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setExtraSurface(Surface surface, int i7) {
        synchronized (this.mExtraSurfaceQueue) {
            this.mExtraSurfaceQueue.offer(new Pair<>(surface, Integer.valueOf(i7)));
            _setExtraSurface();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setFFmpegProtocolObject(TTVideoEngineFFmpegProtocol tTVideoEngineFFmpegProtocol) {
        if (tTVideoEngineFFmpegProtocol == null) {
            return;
        }
        this.mFFmpegProtocol = tTVideoEngineFFmpegProtocol;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setFileCacheDir(String str) {
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setFloatOption(int i7, float f5) {
        if (this.mConfigCenterVersion > 0) {
            setFloatOption2(i7, f5);
            return;
        }
        if (ConfigItemFactory.isCommonPlayerOption(i7)) {
            this.mOptionHolder.setFloatOption(i7, f5);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setFloatOption(i7, f5);
            }
        }
        if (i7 == 359) {
            this.mSpeedXDropFPSLimit = f5;
        } else if (i7 == 535) {
            this.mNetworkSpeedReportSamplingRate = f5;
            this.mLogger.setFloatOption(20, f5);
        } else if (i7 == 651) {
            VideoSurface videoSurface = this.mTextureSurface;
            if (videoSurface != null) {
                videoSurface.setFloatOption(4, f5);
            }
        } else if (i7 == 722) {
            IVideoEventLogger iVideoEventLogger = this.mLogger;
            if (iVideoEventLogger != null) {
                iVideoEventLogger.setVrDisplayDistance(f5);
            }
        } else if (i7 != 723) {
            switch (i7) {
                case 325:
                    this.mAEPreGain = f5;
                    break;
                case 326:
                    this.mAEThreshold = f5;
                    break;
                case 327:
                    this.mAERatio = f5;
                    break;
                case 328:
                    this.mAEPredelay = f5;
                    break;
                default:
                    switch (i7) {
                        case 344:
                            this.mTarLoudness = f5;
                            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS, f5);
                            }
                            break;
                        case 345:
                            this.mHasSetAESrcLoudness = true;
                            this.mSrcLoudness = f5;
                            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
                            if (mediaPlayer3 != null) {
                                mediaPlayer3.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS, f5);
                            }
                            break;
                        case 346:
                            this.mHasSetAESrcPeak = true;
                            this.mSrcPeak = f5;
                            MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                            if (mediaPlayer4 != null) {
                                mediaPlayer4.setFloatOption(MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK, f5);
                            }
                            break;
                        case 347:
                            this.mAEForbidCompressor = f5 > 0.0f;
                            break;
                        case 348:
                            this.mReleaseTime = f5;
                            break;
                        case 349:
                            this.mLookAheadTime = f5;
                            break;
                        case TTVideoEngineInterface.PLAYER_OPTION_AE_LU_RANG /* 350 */:
                            this.mLuRange = f5;
                            MediaPlayer mediaPlayer5 = this.mMediaPlayer;
                            if (mediaPlayer5 != null) {
                                mediaPlayer5.setFloatOption(1153, f5);
                            }
                            break;
                        case 351:
                            this.mLuStart = f5;
                            MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                            if (mediaPlayer6 != null) {
                                mediaPlayer6.setFloatOption(1154, f5);
                            }
                            break;
                        case 352:
                            this.mLuEnd = f5;
                            MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                            if (mediaPlayer7 != null) {
                                mediaPlayer7.setFloatOption(1155, f5);
                            }
                            break;
                        case 353:
                            this.mMaxMomLu = f5;
                            MediaPlayer mediaPlayer8 = this.mMediaPlayer;
                            if (mediaPlayer8 != null) {
                                mediaPlayer8.setFloatOption(1156, f5);
                            }
                            break;
                        case 354:
                            this.mMaxShortermLu = f5;
                            MediaPlayer mediaPlayer9 = this.mMediaPlayer;
                            if (mediaPlayer9 != null) {
                                mediaPlayer9.setFloatOption(1157, f5);
                            }
                            break;
                        default:
                            switch (i7) {
                                case 526:
                                    this.mABRStartupBandwidthParameter = f5;
                                    break;
                                case TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER /* 527 */:
                                    this.mABRStallPenaltyParameter = f5;
                                    break;
                                case TTVideoEngineInterface.PLAYER_OPTION_ABR_SWITCH_PENALTY_PARAMETER /* 528 */:
                                    this.mABRSwitchPenaltyParameter = f5;
                                    break;
                                case TTVideoEngineInterface.PLAYER_OPTION_ABR_BANDWIDTH_PARAMETER /* 529 */:
                                    this.mABRBandwidthParameter = f5;
                                    break;
                                default:
                                    super.setFloatOption(i7, f5);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            IVideoEventLogger iVideoEventLogger2 = this.mLogger;
            if (iVideoEventLogger2 != null) {
                iVideoEventLogger2.setVrDisplayFrameRate(f5);
            }
        }
        TTVideoEngineLog.i(logcatTag(), "set float option key:" + i7 + ",value:" + f5);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGearStrategyEngineConfig(GearStrategyConfig gearStrategyConfig) {
        if (gearStrategyConfig == null) {
            return;
        }
        this.mGearStrategyConfig = gearStrategyConfig;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setGearStrategyListener(IGearStrategyListener iGearStrategyListener, Object obj) {
        TTVideoEngineLog.i(logcatTag(), "[GearStrategy]setGearStrategyListener listener=" + iGearStrategyListener + " userData=" + obj);
        this.mGearStrategyConfig.setGearStrategyListener(iGearStrategyListener).setUserData(obj);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGroupID(String str) {
        this.mGroupID = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setGroupIdUseDataLoader(String str) {
        this.mMDLGroupId = str;
        com.mbridge.msdk.video.bt.component.e.C(new StringBuilder("set groupID: "), this.mMDLGroupId, logcatTag());
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setIntOption(int i7, int i9) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(101, i7, i9);
        } else {
            _doSetIntOption(i7, i9);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setIsMute(boolean z3) {
        TTVideoEngineLog.i(logcatTag(), "setIsMute:" + z3);
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(10, z3 ? 1 : 0);
        } else {
            _setPlayerMute(z3);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLensParams(Bundle bundle) {
        this.mLensBundle = bundle;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setListener(VideoEngineListener videoEngineListener) {
        TTVideoEngineLog.d(logcatTag(), "setListener " + videoEngineListener);
        this.mListenerCompact.setVideoEngineListener(videoEngineListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLiveID(String str) {
        setVideoID(str);
        this.mLogger.setPlayType(1);
        this.mPlayType = 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLoadControl(LoadControl loadControl) {
        this.mLoadControlInterface = loadControl;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLocalURL(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(18, 0, 0, str);
        } else {
            _doSetLocalURL(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLoggerIntOption(int i7, int i9) {
        this.mLogger.setIntOption(i7, i9);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setLoggerLongOption(int i7, long j) {
        this.mLogger.setLongOption(i7, j);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLongOption(int i7, long j) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(102, i7, 0, Long.valueOf(j));
        } else {
            _doSetLongOption(i7, j);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLooping(boolean z3) {
        TTVideoEngineLog.i(logcatTag(), "setLooping:" + z3);
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(6, z3 ? 1 : 0);
        } else {
            _doSetLooping(z3);
        }
        com.mbridge.msdk.video.bt.component.e.z(z3 ? 1 : 0, "set looping value:", logcatTag());
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMaskInfoListener(MaskInfoListener maskInfoListener) {
        this.mMaskInfoListener = maskInfoListener;
        if (this.mMaskInfoInterface == null) {
            this.mMaskInfoInterface = new MaskInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.3
                @Override // com.ss.ttm.player.MaskInfo
                public void onMaskInfoCallback(int i7, int i9, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mMaskInfoListener == null || tTVideoEngineImpl.getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_OPEN_BARRAGE_MASK, tTVideoEngineImpl.mEnableBarrageMask) <= 0) {
                        return;
                    }
                    TTVideoEngineImpl.this.mMaskInfoListener.onMaskInfoCallback(i7, i9, str);
                }
            };
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void setMediaPlayerOptions() {
        super.setMediaPlayerOptions();
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLUSH_SEEK, this.mEnableFlushSeek);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, this.mCurrentSubId);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_OPT_SUB_FIRST_LOAD_TIME, this.mEnableOptSubLoadTime);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_SENSE_BUFFERING, this.mEnableSubtitleSenseBuffering);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUBTITLE_LAZY_LOADING, this.mEnableSubtitleLazyLoading);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MASK_DELAY_LOADING, this.mMaskDelayLoading);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_XHEAAC_SUPPORT, this.mEnablexHEAACSupport);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DECODE_AAC_THROUGH_FDKAAC, this.mDecodeAACThroughFDKAAC);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AUDIO_SEEKING_NO_ACCURATE, this.mEnableAudioSeekingNoAccurate);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_SAFE_REF, this.mThreadSafeRefSwitcher);
        this.mMediaPlayer.setIntOption(853, this.mOpenSubRetryTimes);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPT_SUB_SEARCH, this.mEnableOptSubSearch);
        this.mMediaPlayer.setIntOption(854, this.mEnableRecreateSubIfDetached);
        this.mMediaPlayer.setIntOption(185, this.mSoloPlayEnable);
        this.mMediaPlayer.setIntOption(201, this.mIsDisableShortSeek);
        this.mMediaPlayer.setIntOption(95, this.mMovPreferNearestSample);
        this.mMediaPlayer.setIntOption(96, this.mSkipFfmpegFindStreamInfo);
        this.mMediaPlayer.setIntOption(133, this.mDisableAccurateStart);
        this.mMediaPlayer.setIntOption(81, this.mBufferTimeout);
        this.mMediaPlayer.setIntOption(9, this.mNetworkTimeout * TTVideoEngineInterface.PLAYER_TIME_BASE);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, this.mOriginalRetry);
        this.mMediaPlayer.setIntOption(253, this.mAccurateLayout);
        int i7 = this.mEGLNeedWorkAround;
        if (i7 == 0) {
            this.mMediaPlayer.setIntOption(183, i7);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE, this.mOpenVoiceEarly);
        this.mMediaPlayer.setIntOption(67, this.mDecoderType);
        this.mMediaPlayer.setIntOption(86, this.mBufferDataMiliSeconds);
        this.mMediaPlayer.setIntOption(110, this.mMaxBufferDataMilliSeconds);
        this.mMediaPlayer.setIntOption(111, this.mUnsupportedSampleRatesInBinary);
        this.mMediaPlayer.setIntOption(159, this.mFrameDropNum);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, this.mLoopReferVideo);
        this.mMediaPlayer.setIntOption(79, this.mTestNetSpeed);
        this.mMediaPlayer.setIntOption(66, this.mTestNetSpeedDiff);
        int i9 = this.mPlayerCache;
        if (i9 != 0 && this.mCacheControlEnabled) {
            this.mMediaPlayer.setIntOption(24, i9);
        }
        this.mMediaPlayer.setIntOption(83, this.mTestAction);
        this.mMediaPlayer.setIntOption(37, this.mEnhancementType);
        this.mMediaPlayer.setIntOption(38, this.mScaleType);
        this.mMediaPlayer.setIntOption(36, this.mLayoutType);
        int renderType = EngineGlobalConfig.getInstance().getRenderType();
        if (renderType != -1) {
            this.mMediaPlayer.setIntOption(56, renderType);
            com.mbridge.msdk.video.bt.component.e.z(renderType, "set renderType from static context, renderType:", logcatTag());
        } else {
            this.mMediaPlayer.setIntOption(56, this.mRenderType);
        }
        this.mMediaPlayer.setIntOption(301, this.mExposeSignal);
        this.mMediaPlayer.setIntOption(211, this.mNotifyBufferingDirectly);
        this.mMediaPlayer.setIntOption(247, this.mDisablePlayerTimeOut);
        this.mMediaPlayer.setIntOption(248, this.mEnableSeekInterrupt);
        this.mMediaPlayer.setIntOption(134, this.mMaxFps);
        this.mMediaPlayer.setIntOption(1010, this.mEnableDynamicFrameDropping);
        this.mMediaPlayer.setIntOption(1011, this.mFrameDroppingMultiple);
        this.mMediaPlayer.setIntOption(1012, this.mFrameDroppingCheckPeriod);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DYNAMIC_DROPPING_CHECK_COUNT, this.mFrameDroppingCheckCount);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_SETMAXFPS, this.mHWMaxFps);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_ENABLE_DYNAMICFRAMEDROPPING, this.mHWEnableDynamicFrameDropping);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_DYNAMICFRAMEDROPPING_MULTIPLE, this.mHWFrameDroppingMultiple);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_DYNAMICFRAMEDROPPING_CHECKPERIOD, this.mHWFrameDroppingCheckPeriod);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_HW_DYNAMICDROPPING_CHECKCOUNT, this.mHWFrameDroppingCheckCount);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENVOISINDROPSTATE, this.mEnableHWDropFrameWhenVOIsInDropState);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_HWDROPFRAME_WHENAVOUTSYNCING, this.mEnableHWDropFrameWhenAVOutSyncing);
        int i10 = this.mCodecFramesDrop;
        if (i10 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CODECFRAMESDROP, i10);
        }
        this.mMediaPlayer.setIntOption(192, this.mKsyFrameWait);
        this.mMediaPlayer.setIntOption(358, this.mSpeedXDrop);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, this.mStopSourceAsync);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE, this.mPostPrepare);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE, this.mDelayBufferingUpdate);
        this.mMediaPlayer.setIntOption(199, this.mSkipAudioGraph);
        this.mMediaPlayer.setIntOption(256, this.mEglVersion);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, this.mCodecFrcLevel);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS, this.mPrepareCacheMs);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, this.mEnableCacheTimeStamp);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE, this.mKeepFormatThreadAlive);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT, this.mSkipBufferTimeout);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_POSITION_UPDATE_INTERVAL, this.mPosUpdateInterval);
        _configNativeRenderRotationAdapt();
        this.mMediaPlayer.setIntOption(565, this.mNativeRenderRotationAdapt);
        this.mMediaPlayer.setIntOption(664, this.mIgnoreAudioRenderEOSDelayMs);
        this.mMediaPlayer.setIntOption(666, this.mEnableMp4Check);
        this.mMediaPlayer.setIntOption(1004, this.mEnableDeinterlace);
        this.mMediaPlayer.setLongOption(668, this.mPrecisePausePts);
        int i11 = this.mMaxCodecNumsInPool;
        if (i11 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MAX_CODEC_NUMS_IN_POOL, i11);
        }
        if (this.mHardwareDecodeEnablePlayer2 == 1) {
            this.mMediaPlayer.setIntOption(254, this.mNeedAdaptiveWorkaround);
            this.mMediaPlayer.setIntOption(400, this.mUseCodecPool);
            this.mMediaPlayer.setIntOption(90, this.mMediaCodecSyncMode);
            this.mMediaPlayer.setIntOption(215, this.mUseQcomLowLatency);
            this.mMediaPlayer.setIntOption(216, this.mMediaCodecSkipNonRef);
            int i12 = this.mUseQcomVpp;
            if (i12 == 1) {
                this.mMediaPlayer.setIntOption(212, i12);
                this.mMediaPlayer.setIntOption(213, this.mQcomVppLevel);
            }
            if (this.mEnableOppoControl == 1) {
                this.mMediaPlayer.setIntOption(184, 1);
            }
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS, this.mDisableHWDecSeamless);
            int i13 = this.mEnableVideoCodecPixelAlign;
            if (i13 == 1) {
                this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, i13);
            }
            this.mMediaPlayer.setIntOption(401, this.mDisableMcReuse);
        }
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIOTRACK_CONTENTTYPE, this.mAudioTrackContentType);
        if (this.mEnableSharp == 1) {
            this.mMediaPlayer.setIntOption(189, 1);
        }
        if (this.mTimeBarPercentage == 1) {
            this.mMediaPlayer.setIntOption(312, 1);
        }
        if (EngineGlobalConfig.getInstance().getALogWriteAddr() > 0) {
            this.mMediaPlayer.setLongOption(231, EngineGlobalConfig.getInstance().getALogWriteAddr());
        }
        this.mMediaPlayer.setIntOption(223, this.mOutputLog);
        if (EngineGlobalConfig.getInstance().getOutputLogLevelPercise() >= 0) {
            this.mMediaPlayer.setIntOption(1501, EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
            TTVideoEngineLog.d(logcatTag(), "set media Player percise loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevelPercise());
        } else {
            this.mMediaPlayer.setIntOption(984, EngineGlobalConfig.getInstance().getOutputLogLevel());
            TTVideoEngineLog.d(logcatTag(), "set media Player loglever:" + EngineGlobalConfig.getInstance().getOutputLogLevel());
        }
        AudioProcessor audioProcessor = this.mAudioProcessor;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setAudioProcessor(audioProcessor);
        }
        if (this.mHLSChooseStreamCb != null) {
            this.mMediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
        }
        for (Map.Entry<Integer, TraitObject> entry : this.mTraitObjManager.getAll().entrySet()) {
            ((MediaPlayerWrapper) this.mMediaPlayer).setTraitObject(entry.getKey().intValue(), entry.getValue());
        }
        this.mMediaPlayer.setIntOption(48, this.mVoiceType);
        int i14 = this.mHardwareDropNonRef;
        if (i14 > 0) {
            this.mMediaPlayer.setIntOption(252, i14);
        }
        this.mMediaPlayer.setIntOption(88, this.mMediaCodecRender);
        this.mMediaPlayer.setIntOption(97, this.mUseMediacodecAudio);
        this.mMediaPlayer.setIntOption(536, this.mFindStreamInfoProbeSize);
        this.mMediaPlayer.setIntOption(537, this.mFindStreamInfoProbDuration);
        this.mMediaPlayer.setIntOption(538, this.mNetworkReconnectCount);
        this.mMediaPlayer.setIntOption(539, this.mDummyAudioSleep);
        this.mMediaPlayer.setIntOption(5003, this.mDisablePlayerStayAwake);
        _configNativeYV12Render();
        this.mMediaPlayer.setIntOption(542, this.mEnableNativeYV12Render);
        this.mMediaPlayer.setIntOption(550, this.mForceCloseCodec);
        this.mMediaPlayer.setIntOption(551, this.mFilePlayNoBuffering);
        this.mMediaPlayer.setIntOption(552, this.mNoBufferUpdate);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, this.mEnableDebugUINotify);
        this.mMediaPlayer.setIntOption(654, this.mGetMasterClockByPts);
        this.mMediaPlayer.setIntOption(348, this.mAlwaysDoAVSync);
        this.mMediaPlayer.setIntOption(557, this.mClipHEAACV2FirstPtsPacket);
        this.mMediaPlayer.setIntOption(558, this.mEnableVideoTimestampMonotonic);
        this.mMediaPlayer.setIntOption(559, this.mFeedPacketUntilEmpty);
        this.mMediaPlayer.setIntOption(257, this.mEnableFallbackSWDec);
        this.mMediaPlayer.setIntOption(560, this.mEnableDemuxNonBlockRead);
        this.mMediaPlayer.setIntOption(952, this.mMediacodecStopTimeout);
        this.mMediaPlayer.setIntOption(561, this.mEnableThreadPriority);
        this.mMediaPlayer.setIntOption(562, this.mThreadPriorityValue);
        this.mMediaPlayer.setIntOption(322, this.mRenderStallThreshold);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_INACCURATE_START, this.mEnableOptInaccurateStart);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_SEEK_CLK, this.mEnableOptSeekClk);
        this.mMediaPlayer.setIntOption(563, this.mEnableAudioTrackSmoothClock);
        this.mMediaPlayer.setIntOption(564, this.mDisableSpiltVoiceWrite);
        this.mMediaPlayer.setIntOption(566, this.mIgnoreDirectlyBuffering);
        this.mMediaPlayer.setIntOption(149, this.mEnableOutletDropLimit ? 1 : 0);
        this.mMediaPlayer.setIntOption(164, this.mEnableMediaCodecRealtime);
        this.mMediaPlayer.setIntOption(571, this.mEnablePreRenderBufferingUpdate);
        this.mMediaPlayer.setIntOption(572, this.mPreRenderBufferingUpdatePercentage);
        this.mMediaPlayer.setIntOption(573, this.mEnableHEAACV2PtsMSCorrection);
        this.mMediaPlayer.setIntOption(574, this.mEnableVC1BlockList);
        this.mMediaPlayer.setIntOption(575, this.mEnableHChipAdaptiveWorkAround);
        this.mMediaPlayer.setIntOption(576, this.mEnableMChipSkipAdaptiveWorkAround);
        int enableCPPh265CodecOpt = EngineGlobalConfig.getInstance().getEnableCPPh265CodecOpt();
        if (enableCPPh265CodecOpt > 0) {
            this.mMediaPlayer.setIntOption(580, enableCPPh265CodecOpt);
        } else {
            this.mMediaPlayer.setIntOption(580, this.mEnableCPPh265CodecOpt);
        }
        this.mMediaPlayer.setIntOption(582, this.mReportFirstFrameFrameBufferOnly);
        this.mMediaPlayer.setIntOption(587, this.mEnbalePreDemux);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FAST_STOP, this.mEnableFastStop);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CODEC_RECYCLE, this.mEnableCodecRecycle);
        this.mMediaPlayer.setIntOption(480, this.mTlsLog);
        this.mMediaPlayer.setIntOption(672, this.mStopCloseIO);
        this.mMediaPlayer.setIntOption(591, this.mEnableCPPh266CodecOpt);
        this.mMediaPlayer.setIntOption(673, this.mEnableAudioMemIntergration);
        this.mMediaPlayer.setIntOption(674, this.mEnableBufferingLowerCapacity);
        this.mMediaPlayer.setIntOption(675, this.mEnableDowngradeAsyncCodec);
        this.mMediaPlayer.setIntOption(676, this.mEnableMediaCodecSyncClose);
        this.mMediaPlayer.setIntOption(677, this.mEnableSeekBuffering);
        this.mMediaPlayer.setIntOption(592, this.mh266NalsizeCheck);
        this.mMediaPlayer.setIntOption(593, this.mHardwareCodecerFlushClose);
        this.mMediaPlayer.setIntOption(594, this.mOptAudioRenderTimeReport);
        this.mMediaPlayer.setIntOption(595, this.mBT601CloseCodecAsync);
        this.mMediaPlayer.setIntOption(4001, this.mForbidFallbackNativeRender);
        this.mMediaPlayer.setIntOption(4002, this.mDecoderRenderContinueRetry);
        this.mMediaPlayer.setIntOption(4003, this.mDecoderRenderClearSurface);
        this.mMediaPlayer.setIntOption(4005, this.mEnableDecoderRenderVC2RenderLatency);
        this.mMediaPlayer.setIntOption(1071, this.mEnableOptimizeMp4Abr);
        this.mMediaPlayer.setIntOption(1072, this.mEnableMediaCodecFairMutex);
        this.mMediaPlayer.setIntOption(1074, this.mEnableRangeOptimize);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_THREADNAME_TWO_CHAR_PAD, this.mThreadName2CharSuffix);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_PRERENDER, this.mEnableOptimizePrerender);
        this.mMediaPlayer.setIntOption(581, this.mVC2DecodecLowLatency);
        this.mMediaPlayer.setIntOption(4008, this.mVC2WppMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC_DOWNLOAD, this.mEnableAsyncDownload);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PRELOAD_GEAR, this.mEnablePreloadGear);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC_PROBE, this.mEnableAsyncProbe);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_ASYNC_DOWNLOAD, this.mEnableOptimizeAsyncDownload);
        this.mMediaPlayer.setIntOption(598, this.mAudioPtsMSCorrectionExtension);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_INFO, this.mEnableCacheInfo);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_RADIO_MODE, this.mEnableOptimizeRadioMode);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_IO, this.mEnableOptimizeIO);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_DASH_SEEK, this.mEnableOptimizeDashSeek);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ANRENDER_REFRESH_SURFACE, this.mAnRenderRefreshSurface);
        this.mMediaPlayer.setIntOption(4009, this.mLowerAudioMemCapacity);
        this.mMediaPlayer.setIntOption(4010, this.mVC2ThreadNum);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_USE_TARGET_WINDOW, this.mSetPlayerSurfaceWithLock);
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_RENDER_EXCEPTION, this.mEnableNotifyRenderException);
        if (this.mHardwareDecodeEnablePlayer2 <= 0) {
            this.mMediaPlayer.setIntOption(4007, this.mDecoderRenderVC2PreCreateRender);
        }
        int i15 = this.mQueryWinEnable;
        if (i15 != -1) {
            this.mMediaPlayer.setIntOption(982, i15);
        }
        int i16 = this.mPreferNearestMaxPosOffset;
        if (i16 != -1) {
            this.mMediaPlayer.setIntOption(985, i16);
        }
        int i17 = this.mMediaCodecAsyncModeEnable;
        if (i17 != -1) {
            this.mMediaPlayer.setIntOption(1000, i17);
        }
        int i18 = this.mHlsSubDemuxerProbeType;
        if (i18 != -1) {
            this.mMediaPlayer.setIntOption(1070, i18);
        }
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            int videoRefInt = this.mAudioInfoId;
            if (videoRefInt == -1) {
                videoRefInt = iVideoModel.getVideoRefInt(230);
            }
            mediaPlayer.setIntOption(662, videoRefInt);
        } else {
            this.mMediaPlayer.setIntOption(662, this.mAudioInfoId);
        }
        _setLoggerOptions();
        int i19 = this.mSettingCodecName;
        if (i19 != -1) {
            this.mMediaPlayer.setIntOption(1003, i19);
            for (int i20 = 0; i20 < this.mPrivCodecName.size(); i20++) {
                this.mMediaPlayer.setStringOption(1002, this.mPrivCodecName.get(i20));
            }
        }
        int i21 = this.mAVsyncRefined;
        if (i21 != -1) {
            this.mMediaPlayer.setIntOption(1005, i21);
        }
        int i22 = this.mOnlyPlayAudioForBothStream;
        if (i22 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ONLY_PLAY_AUDIO_FOR_BOTH_STREAM, i22);
        }
        int i23 = this.mCodecAndSurfaceReuse;
        if (i23 != -1) {
            this.mMediaPlayer.setIntOption(1007, i23);
        }
        int i24 = this.mMCMaxWidth;
        if (i24 != -1) {
            this.mMediaPlayer.setIntOption(1008, i24);
        }
        int i25 = this.mMCMaxHeight;
        if (i25 != -1) {
            this.mMediaPlayer.setIntOption(1009, i25);
        }
        int i26 = this.mIgnoreSurfaceCreated;
        if (i26 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_IGNORE_SURFACE_CREATED, i26);
        }
        int i27 = this.mForbidBufferingNotFinished;
        if (i27 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FORBID_BUFFERING_VDEC_NOT_FINISHED, i27);
        }
        if (this.mIsPrepareDecodeOnly) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_DECODE_ONLY, 1);
        }
        int i28 = this.mAsyncManageResource;
        if (i28 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ASYNC_MANAGE_RESOURCE, i28);
        }
        int i29 = this.mAudioUseDirectBuffer;
        if (i29 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_USE_DIRECT_BUFFER, i29);
        }
        int i30 = this.mCloseCodecPool;
        if (i30 != -1) {
            this.mMediaPlayer.setIntOption(1040, i30);
        }
        int i31 = this.mDummySurfaceForbid;
        if (i31 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DUMMYSURFACE_FORBID, i31);
        }
        int i32 = this.mCalibrationAudioPts;
        if (i32 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CALIBRATION_AUDIO_PTS, i32);
        }
        int i33 = this.mAudioPtsCalibrationType;
        if (i33 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CALIBRATION_AUDIO_TYPE, i33);
        }
        int i34 = this.mSetSurfaceRetryCount;
        if (i34 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_SURFACE_RETRY_COUNT, i34);
        }
        int i35 = this.mSetSurfaceRetryInterval;
        if (i35 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_SURFACE_RETRY_INTERVAL, i35);
        }
        int i36 = this.mChangeRecBufferSpeed;
        if (i36 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CHANGE_REC_BUFFER_SPEED, i36);
        }
        int i37 = this.mEnableVideoSecondFrame;
        if (i37 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SECOND_FRAME, i37);
        }
        int i38 = this.mGiveBackCodecEarly;
        if (i38 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_GIVEBACK_CODEC_EARLY, i38);
        }
        int i39 = this.mWaitingCodecMs;
        if (i39 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_WAITING_CODEC, i39);
        }
        int i40 = this.mAsyncSetWindow;
        if (i40 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ASYNC_SET_WINDOW, i40);
        }
        int i41 = this.mAutoDisconnectedCpu;
        if (i41 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUTO_DISCONNECTED_CPU, i41);
        }
        int i42 = this.mEnableReportFirstAVSyncFrame;
        if (i42 == 1) {
            this.mMediaPlayer.setIntOption(475, i42);
        }
        int i43 = this.mQueryAdaptivePlayback;
        if (i43 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_QUERY_ADAPTIVE_PLAYBACK, i43);
        }
        int i44 = this.mFlushWhenSetSurface;
        if (i44 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FLUSH_WHEN_SETSURFACE, i44);
        }
        int i45 = this.mEnableMediaCodecDeathCheck;
        if (i45 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIA_CODEC_DEATH_CHECK, i45);
        }
        int i46 = this.mMediaCodecDeathCheckInterval;
        if (i46 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_CHECK_INTERVAL_MS, i46);
        }
        int i47 = this.mMediaCodecDeathTimeout;
        if (i47 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_DEATH_TIMEOUT_MS, i47);
        }
        int i48 = this.mCodecPoolSupportDynamicExtend;
        if (i48 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_SUPPORT_DYNAMIC_EXTEND, i48);
        }
        int i49 = this.mDynamicExtendCodecNums;
        if (i49 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_EXTEND_CODEC_NUMS, i49);
        }
        int i50 = this.mEnableOptimizeHWDec2SWDec;
        if (i50 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPTIMIZE_HWDEC2SWDEC, i50);
        }
        int i51 = this.mCreateAudioTrackEarly;
        if (i51 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CREATE_AUDIOTRACK_EARLY, i51);
        }
        int i52 = this.mEnableMediaCodecPipeline;
        if (i52 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_MEDIACODEC_PIPELINE_CTL, i52);
        }
        int i53 = this.mFrameNumsInMediaCodec;
        if (i53 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_NUMS_IN_MEDIACODEC, i53);
        }
        int i54 = this.mEnableMCRenderHandleSAR;
        if (i54 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_MC_RENDER_HANDLE_SAR, i54);
        }
        int i55 = this.mRecBufferThresh;
        if (i55 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_REC_BUFFER_THRESH, i55);
        }
        int i56 = this.mRecBufferType;
        if (i56 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_REC_BUFFER_TYPE, i56);
        }
        int i57 = this.mUserExitTimeMs;
        if (i57 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_USER_EXIT_TIME, i57);
        }
        int i58 = this.mAudioGraphRefactor;
        if (i58 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_GRAPH_REFACTOR, i58);
        }
        int i59 = this.mAudioDecoderGraphMerged;
        if (i59 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_AND_GRAPH_MERGE, i59);
        }
        int i60 = this.mCodecPoolVersion;
        if (i60 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_VERSION, i60);
        }
        int i61 = this.mDiscardCodecStrategy1;
        if (i61 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY1, i61);
        }
        int i62 = this.mDiscardCodecStrategy2;
        if (i62 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_DISCARD_CODEC_STRATEGY2, i62);
        }
        int i63 = this.mCodecHistoryLength;
        if (i63 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_HISTORY_LENGTH, i63);
        }
        int i64 = this.mCodecMaxUsedCount;
        if (i64 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_CODEC_MAX_USED_COUNT, i64);
        }
        int i65 = this.mEnableFallbackInMaxInstanceErr;
        if (i65 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_FALLBACK_IN_MAX_INSTANCE_ERR, i65);
        }
        int i66 = this.mEnableStartPlaySync;
        if (i66 != -1) {
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_START_PLAY_SYNC, i66);
        }
        int i67 = this.mOverlayMode;
        if ((i67 == 2 || i67 == 4) && this.mTextureSurface != null) {
            this.mNoAVSync = 1;
            this.mEnableVideoFrameMetaCallback = 1;
            this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 1);
            if (this.mOverlayMode == 4) {
                this.mIsMute = true;
            }
        }
        this.mMediaPlayer.setIntOption(333, this.mEnableVideoFrameMetaCallback);
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer2).setFrameMetadataListener(new MyFrameMetadataListener());
        }
        this.mOptionHolder.apply(this.mMediaPlayer);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMirrorHorizontal(boolean z3) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(29, z3 ? 1 : 0);
        } else {
            doSetMirrorHorizontal(z3);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setMirrorVertical(boolean z3) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(30, z3 ? 1 : 0);
        } else {
            doSetMirrorVertical(z3);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setNetworkClient(TTVNetClient tTVNetClient) {
        this.mNetClient = tTVNetClient;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setObjectOption(int i7, Object obj) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(109, i7, 0, obj);
        } else {
            _doSetObjectOption(i7, obj);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayAPIVersion(int i7, String str) {
        com.mbridge.msdk.video.bt.component.e.z(i7, "setPlayAPIVersion:", logcatTag());
        this.mPlayAPIVersion = i7;
        this.mAuthorization = str;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayAPIVersion(i7, str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayAuthToken(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(31, 0, 0, str);
        } else {
            doSetPlayAuthToken(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayInfo(int i7, long j) {
        int i9;
        if (getConfigInt(160, this.mDataLoaderEnable) > 0) {
            if (TextUtils.isEmpty(this.mTraceId)) {
                TTVideoEngineLog.t(logcatTag(), "trace id null, not allow setplayinfo");
                return;
            }
            switch (i7) {
                case 0:
                    i9 = 22;
                    break;
                case 1:
                    i9 = 23;
                    break;
                case 2:
                    i9 = 24;
                    break;
                case 3:
                    i9 = 25;
                    break;
                case 4:
                    i9 = 26;
                    break;
                case 5:
                    MediaPlayer mediaPlayer = this.mMediaPlayer;
                    if (mediaPlayer == null) {
                        TTVideoEngineLog.t("MDL-SETPLAYINFO", "mediaplayer is null not allow set PLAY_INFO_CURRENT_BUFFER");
                        return;
                    }
                    if (j == -1) {
                        j = mediaPlayer.getLongOption(73, -1L);
                        long longOption = mediaPlayer.getLongOption(72, -1L);
                        if (j >= 0 && longOption >= 0) {
                            j = Math.min(j, longOption);
                        } else if (longOption >= 0) {
                            j = longOption;
                        }
                    }
                    i9 = 27;
                    break;
                case 6:
                    i9 = 28;
                    break;
                default:
                    i9 = -1;
                    break;
            }
            if (this.mEnableSetPlayInfoToP2P == 0 || getConfigInt(302, this.mForbidP2P) == 1) {
                DataLoaderHelper.getDataLoader().setPlayInfoOnlyForPreload(i9, this.mTraceId, this.mVideoID, j);
            } else {
                DataLoaderHelper.getDataLoader().setPlayInfo(i9, this.mTraceId, this.mVideoID, j);
            }
            if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 8L)) {
                return;
            }
            TTVideoEngineLog.t("MDL-SETPLAYINFO", "set play info into mdl key:" + i9 + "value:" + j + "traceid:" + this.mTraceId);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        if (tTVideoEnginePlayItem == null) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(17, 0, 0, tTVideoEnginePlayItem);
        } else {
            _doSetPlayItem(tTVideoEnginePlayItem);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setPlaybackParams(PlaybackParams playbackParams) {
        if (playbackParams != null) {
            TTVideoEngineLog.d(logcatTag(), "setPlaybackParams:" + playbackParams + ", speed:" + playbackParams.getSpeed() + ", pitch:" + playbackParams.getPitch());
        }
        this.mPlaybackParams = playbackParams;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(53, 0, 0, playbackParams);
        } else {
            _doSetPlaybackParams(playbackParams);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayerEventListener(PlayerEventSimpleListener playerEventSimpleListener) {
        this.mPlayerEventListener = playerEventSimpleListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayerHLSChooseStreamCallback(TTVideoEnginePlayHLSChooseStreamCallback tTVideoEnginePlayHLSChooseStreamCallback) {
        if (this.mAsyncSetHLSChooseStream == 1 && this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(109, 443, 0, tTVideoEnginePlayHLSChooseStreamCallback);
            return;
        }
        this.mHLSChooseStreamCb = tTVideoEnginePlayHLSChooseStreamCallback;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setTraitObject(7, new MyHLSChooseStreamInterface(this));
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPlayerSurface(Surface surface, int i7, int i9) {
        if (!this.mLooperThread.checkEngineLooperThread(false)) {
            _doSetPlayerSurface(surface, i7);
        } else if (i9 == 1) {
            this.mLooperThread.sendEngineMessage(56, getConfigInt(950, (int) this.mSendEngineMsgTimeout), i7, 0, surface);
        } else {
            this.mLooperThread.postEngineMessage(56, i7, 0, surface);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        if (tTAVPreloaderItem == null) {
            this.mIsPreloaderItem = false;
            return;
        }
        if (TextUtils.isEmpty(tTAVPreloaderItem.mUrl)) {
            setVideoID(tTAVPreloaderItem.mVideoID);
        } else if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(15, 0, 0, tTAVPreloaderItem);
        } else {
            _doSetPreloaderItem(tTAVPreloaderItem);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setQcomVpp(boolean z3, int i7) {
        this.mUseQcomVpp = z3 ? 1 : 0;
        this.mQcomVppLevel = i7;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setRadioMode(boolean z3) {
        setIntOption(480, z3 ? 1 : 0);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setReportLogEnable(boolean z3) {
        TTVideoEngineLog.d(logcatTag(), "setReportLogEnable " + z3);
        this.mLogger.setUploadLogEnabled(z3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setResolutionMap(HashMap<String, Resolution> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.mResolutionMap = map;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setRotation(int i7) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(28, i7);
        } else {
            doSetRotation(i7);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setSARChangeListener(SARChangeListener sARChangeListener) {
        this.mListenerCompact.setSARChangeListener(sARChangeListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSRInitConfig(int i7, String str, String str2, String str3, int i9, int i10, int i11) {
        this.mOldTextureAlgType = this.mTextureAlgType;
        this.mTextureAlgType = i7;
        this.mTextureSRBinPath = str;
        this.mTextureSROclModuleName = str2;
        this.mTextureSRDspModuleName = str3;
        this.mSrBackend = i9;
        this.mSrScaleType = i10;
        this.mSrPoolSize = i11;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSrAlgorithm(i7);
            this.mLogger.setSrScaleType(i10);
            this.mLogger.setEnableBmfSr(EngineGlobalConfig.getInstance().getEnableBmf());
        }
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("[SRLog]sr init config = ");
        sb2.append(this.mTextureAlgType);
        sb2.append(",");
        sb2.append(this.mTextureSRBinPath);
        sb2.append(",");
        sb2.append(this.mTextureSROclModuleName);
        sb2.append(", ");
        com.mbridge.msdk.video.bt.component.e.C(sb2, this.mTextureSRDspModuleName, strLogcatTag);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSpeedShiftConfig(SpeedShiftConfig speedShiftConfig) {
        this.mSpeedShiftConfig = speedShiftConfig;
        this.mBestResolutionType = 3;
        this.mEngineConfig.setIntOption(419, 3);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSrMaxTextureSize(int i7, int i9) {
        this.mMaxTextureWidth = i7;
        this.mMaxTextureHeight = i9;
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("[SRLog]setSrMaxTextureSize:");
        sb2.append(this.mMaxTextureWidth);
        sb2.append(",");
        com.mbridge.msdk.video.bt.component.e.u(sb2, this.mMaxTextureHeight, strLogcatTag);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setSrMaxTexureSize(int i7, int i9) {
        setSrMaxTextureSize(i7, i9);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setStartTime(int i7) {
        com.mbridge.msdk.video.bt.component.e.z(i7, "setStartTime:", logcatTag());
        this.mStartTime = i7;
        this.mLogger.setStartTime(i7);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setStrategySource(StrategySource strategySource) {
        if (strategySource == null) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(26, 0, 0, strategySource);
        } else {
            doSetStrategySource(strategySource);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setStreamInfoListener(StreamInfoListener streamInfoListener) {
        this.mListenerCompact.setStreamInfoListener(streamInfoListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setStringOption(int i7, String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(108, i7, 0, str);
        } else {
            _doSetStringOption(i7, str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubAuthToken(String str) {
        String strBase64Decode = TTHelper.base64Decode(str);
        if (!TextUtils.isEmpty(strBase64Decode)) {
            try {
                String strOptString = new JSONObject(strBase64Decode).optString("GetSubtitleAuthToken");
                this.mSubAuthToken = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    this.mSubAuthToken = strBase64Decode;
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        com.mbridge.msdk.video.bt.component.e.s("setSubAuthToken ", str, logcatTag());
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubDesInfoModel(SubDesInfoModelProvider subDesInfoModelProvider) {
        TTVideoEngineLog.d(logcatTag(), "subtitle: set subtitle description info: " + subDesInfoModelProvider.toString());
        this.mLooperThread.runOnLooperThread(new RunnableC1022d(22, this, subDesInfoModelProvider));
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubInfoCallBack(SubInfoSimpleCallBack subInfoSimpleCallBack) {
        this.mSubInfoCallBack = subInfoSimpleCallBack;
        com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("subtitle: set callback, null: %d"), subInfoSimpleCallBack == null ? 1 : 0, logcatTag());
        if (this.mSubInfoInterface == null) {
            this.mSubInfoInterface = new SubInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.6
                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback(int i7, int i9, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null");
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("info", str);
                        jSONObject.put("pts", i9);
                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: callback: " + str);
                        TTVideoEngineImpl.this.mSubInfoCallBack.onSubInfoCallback(i7, jSONObject.toString());
                    } catch (JSONException unused) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "put content field failed");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback2(int i7, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                    } else {
                        TTVideoEngineImpl.this.mSubInfoCallBack.onSubInfoCallback(i7, str);
                        com.mbridge.msdk.video.bt.component.e.s("subtitle: callback2: ", str, TTVideoEngineImpl.this.logcatTag());
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished(int i7) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                    } else {
                        TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle call back: finished old did call back");
                        TTVideoEngineImpl.this.mSubInfoCallBack.onSubLoadFinished(i7 >= 0 ? 1 : 0);
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished2(int i7, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null or mEnableSub == 0");
                        return;
                    }
                    TTVideoEngineLog.d(TTVideoEngineImpl.this.logcatTag(), "subtitle: call back: finished did call back");
                    int i9 = i7 >= 0 ? 1 : 0;
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (i9 == 1) {
                            i7 = 0;
                        }
                        jSONObject.put(Module.ResponseKey.Code, i7);
                        str = jSONObject.toString();
                    } catch (JSONException unused) {
                    }
                    TTVideoEngineImpl.this.mSubInfoCallBack.onSubLoadFinished2(i9, str);
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubSwitchCompleted(int i7, int i9) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoCallBack == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoCallBack is null");
                    } else {
                        TTVideoEngineImpl.this.mSubInfoCallBack.onSubSwitchCompleted(i7, i9);
                    }
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSubInfoListener(SubInfoListener subInfoListener) {
        com.mbridge.msdk.video.bt.component.e.B(new StringBuilder("subtitle: set info listener, null: %d"), subInfoListener == null ? 1 : 0, logcatTag());
        this.mSubInfoListener = subInfoListener;
        if (this.mSubInfoInterface == null) {
            this.mSubInfoInterface = new SubInfo() { // from class: com.ss.ttvideoengine.TTVideoEngineImpl.5
                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback(int i7, int i9, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoListener == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoListener is null");
                    } else {
                        TTVideoEngineImpl.this.mSubInfoListener.onSubInfoCallback(i7, i9, str);
                        com.mbridge.msdk.video.bt.component.e.s("subtitle: listener: ", str, TTVideoEngineImpl.this.logcatTag());
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubInfoCallback2(int i7, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = TTVideoEngineImpl.this;
                    if (tTVideoEngineImpl.mSubInfoListener == null || tTVideoEngineImpl.mEnableSub <= 0) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "mSubInfoListener is null");
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String strOptString = jSONObject.optString("info");
                        TTVideoEngineImpl.this.mSubInfoListener.onSubInfoCallback(i7, jSONObject.optInt("pts"), strOptString);
                    } catch (JSONException unused) {
                        TTVideoEngineLog.e(TTVideoEngineImpl.this.logcatTag(), "construct json failed");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished(int i7) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubLoadFinished2(int i7, String str) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public void onSubSwitchCompleted(int i7, int i9) {
                }
            };
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setSurface(Surface surface) {
        TTVideoEngineLog.i(logcatTag(), "setsurface = " + surface + ", pre-surface:" + this.mSurface + ",this:" + this);
        if (surface == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(54, 0, 0, surface);
        } else {
            lambda$_setSurfaceSync$4(surface);
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        setSurfaceHolder(surfaceHolder, false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceHolderSync(SurfaceHolder surfaceHolder) {
        TTVideoEngineLog.i(logcatTag(), "setSurfaceHolderSync = " + surfaceHolder + ", this:" + this);
        if (surfaceHolder == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (!this.mLooperThread.checkEngineLooperThread(false)) {
            _doSetSurfaceHolder(surfaceHolder, false);
        } else {
            if (this.mLooperThread.sendEngineMessage(55, getConfigInt(950, (int) this.mSendEngineMsgTimeout), 0, 0, surfaceHolder) || surfaceHolder == null) {
                return;
            }
            this.mSetValidSurfaceTimeout = 1;
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceSync(Surface surface) {
        TTVideoEngineLog.i(logcatTag(), "setSurfaceSync = " + surface + ",this:" + this);
        _setSurfaceSync(surface, (long) getConfigInt(950, (int) this.mSendEngineMsgTimeout), false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTTHlsDrmToken(String str) {
        this.mTTHlsDrmToken = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTestSpeedEnable(int i7, TestNetSpeedListener testNetSpeedListener) {
        if (FeatureManager.hasPermission(FeatureManager.NET_SPEED)) {
            this.mTestNetSpeed = i7;
            this.mTestNetSpeedListener = testNetSpeedListener;
            if (this.mLooperThread.checkEngineLooperThread(false)) {
                this.mLooperThread.postEngineMessage(52, i7);
            } else {
                _doSetTestSpeedEnable(i7);
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTokenUrlTemplate(String str) {
        this.mTokenUrlTemplate = str;
        IntertrustDrmHelper intertrustDrmHelper = this.mIntertrustDrmHelper;
        if (intertrustDrmHelper != null) {
            intertrustDrmHelper.setTokenUrlTemplate(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setTraitObject(int i7, TraitObject traitObject) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(111, i7, 0, traitObject);
        } else {
            _doSetTraitObject(i7, traitObject);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setUnSupportSampleRates(int[] iArr) {
        if (isInHousePlayer()) {
            if (this.mLooperThread.checkEngineLooperThread(false)) {
                this.mLooperThread.postEngineMessage(51, 0, 0, iArr);
            } else {
                _setUnSupportSampleRates(iArr);
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoBufferDetailListener(VideoBufferDetailListener videoBufferDetailListener) {
        this.mListenerCompact.setVideoBufferDetailListener(videoBufferDetailListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoBufferListener(VideoBufferListener videoBufferListener) {
        TTVideoEngineLog.d(logcatTag(), "setVideoBufferListener " + videoBufferListener);
        this.mListenerCompact.setVideoBufferListener(videoBufferListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        TTVideoEngineLog.d(logcatTag(), "setVideoEngineSimpleCallback " + videoEngineCallback);
        this.mListenerCompact.setVideoEngineCallback(videoEngineCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoEngineGetInfoListener(VideoEngineGetInfoListener videoEngineGetInfoListener) {
        this.mVideoEngineGetInfoListener = videoEngineGetInfoListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        this.mVideoEngineInfoListener = videoEngineInfoListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoEngineSimpleCallback(VideoEngineSimpleCallback videoEngineSimpleCallback) {
        setVideoEngineCallback(videoEngineSimpleCallback);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoID(String str) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(14, 0, 0, str);
        } else {
            _doSetVideoID(str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoInfoListener(VideoInfoListener videoInfoListener) {
        TTVideoEngineLog.d(logcatTag(), "setVideoInfoListener " + videoInfoListener);
        this.mVideoInfoListener = videoInfoListener;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoModel(VideoModel videoModel) {
        setVideoModel((IVideoModel) videoModel);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setVideoURLRouteListener(VideoURLRouteListener videoURLRouteListener) {
        this.mListenerCompact.setVideoURLRouteListener(videoURLRouteListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal, com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setVolume(float f5, float f10) {
        TTVideoEngineLog.i(logcatTag(), "setVolume left:" + f5 + " right:" + f10);
        this.mLeftVolume = f5;
        this.mRightVolume = f10;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(9, 0, 0, Float.valueOf(f5), Float.valueOf(f10));
        } else {
            setPlayerVolume(f5, f10);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void snapshot(SnapshotListener snapshotListener) {
        if (snapshotListener == null) {
            TTVideoEngineLog.d(logcatTag(), "snapshotListener is null");
            return;
        }
        if (this.mTextureSurface == null) {
            TTVideoEngineLog.d(logcatTag(), "TextureSurface is null");
            snapshotListener.onSnapShot(null, 0, 0);
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean(TextureRenderKeys.KEY_IS_ORIGIN_VIDEO, true);
            this.mTextureSurface.saveFrame(bundle, new e(snapshotListener));
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void start() {
        TTVideoEngineLog.i(logcatTag(), "start");
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnginePlay(this.mEngineWrapper);
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(23);
        } else {
            _doStart();
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void stop() {
        TTVideoEngineLog.i(logcatTag(), "stop:" + this);
        Iterator<VideoEngineStateListener> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineStop(this.mEngineWrapper);
        }
        this.mShouldPlay = false;
        this.mIsFetchingInfo = false;
        this.mTextureFirstFrame = false;
        this.mTexNotifyFirstFrame = false;
        this.mShouldStop = true;
        this.mRenderHDR2SDR = 0;
        this.mEngineConfig.remove(652);
        this.mSyncUpdateSurface = 0;
        this.mLoopStartTime = 0;
        this.mEngineConfig.remove(24);
        this.mLoopEndTime = 0;
        this.mEngineConfig.remove(25);
        this.mIsPrepareDecodeOnly = false;
        this.mEngineConfig.remove(984);
        this.mOSPlayerIgnoreHeaders = false;
        this.mEngineConfig.remove(TTVideoEngineInterface.PLAYER_OPTION_OSPLAYER_IGNORE_HEADERS);
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(3);
        } else {
            _doStop();
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public String[] supportedQualityInfos() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            return iVideoModel.getSupportQualityInfos();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public Resolution[] supportedResolutionTypes() {
        TTAVPreloaderItem tTAVPreloaderItem;
        if (this.mIsPreloaderItem && (tTAVPreloaderItem = this.mPreloaderItem) != null) {
            return tTAVPreloaderItem.supportResolutions();
        }
        IVideoModel iVideoModel = this.mVideoModel;
        return iVideoModel != null ? iVideoModel.getSupportResolutions() : new Resolution[0];
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public List<com.ss.ttvideoengine.model.SubInfo> supportedSubInfoList() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            return iVideoModel.getSubInfoList();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public int[] supportedSubtitleLangs() {
        IVideoModel iVideoModel = this.mVideoModel;
        if (iVideoModel != null) {
            return iVideoModel.getSupportSubtitleLangs();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean supporth265Playback() {
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doSupporth265Playback();
        }
        this.mLooperThread.sendEngineMessage(156, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt() == 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public boolean supporth266Playback() {
        if (!this.mLooperThread.checkEngineLooperThread(true)) {
            return _doSupporth266Playback();
        }
        this.mLooperThread.sendEngineMessage(157, -1L);
        this.mLooperThread.mEngineMsgRetValue.setDataPosition(0);
        return this.mLooperThread.mEngineMsgRetValue.readInt() == 1;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void updateLoadState(int i7, int i9) {
        MediaPlayer mediaPlayer;
        IVideoEventLogger iVideoEventLogger;
        IVideoEventLogger iVideoEventLogger2;
        int movieStalledType;
        if (this.mLoadState != i7) {
            TTVideoEngineLog.i(logcatTag(), "load state changed, prev:" + this.mLoadState + ", current:" + i7);
            if (i7 == 2) {
                if (this.mHasFirstFrameShown && !this.mSeeking && this.mLoadState != 3) {
                    int i_getPlayerTime = _getPlayerTime();
                    this.mBufferingType = i9;
                    IVideoEventLogger iVideoEventLogger3 = this.mLogger;
                    if (iVideoEventLogger3 != null) {
                        iVideoEventLogger3.movieStalled(i9, i_getPlayerTime);
                        movieStalledType = this.mLogger.getMovieStalledType();
                    } else {
                        movieStalledType = -1;
                    }
                    if (i9 == 0) {
                        setPlayInfo(3, movieStalledType);
                    }
                    this.mBufferingStartT = SystemClock.elapsedRealtime();
                }
                if (this.mHasFirstFrameShown && this.mSeeking && (iVideoEventLogger2 = this.mLogger) != null) {
                    iVideoEventLogger2.setIntOption(155, i9 + 1);
                    this.mLogger.setLoggerTimes(170);
                }
            }
            if (i7 == 1 && this.mHasFirstFrameShown && this.mSeeking && (iVideoEventLogger = this.mLogger) != null) {
                iVideoEventLogger.setLoggerTimes(171);
            }
            this.mLoadState = i7;
            notifyLoadStateChanged(i7);
            if (i7 != 2 || (mediaPlayer = this.mMediaPlayer) == null) {
                return;
            }
            long longOption = mediaPlayer.getLongOption(665, 0L);
            if (longOption > 0) {
                HashMap map = new HashMap();
                map.put("diff", Long.valueOf(longOption));
                this.mLogger.onAVBadInterlaced(longOption);
                if (this.mLooperThread.checkSendMainLooper()) {
                    this.mLooperThread.postMainLooperMessage(420, 0, 0, map);
                } else {
                    this.mListenerCompact.onAVBadInterlaced(map);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInternal
    public void updatePlaybackState(int i7) {
        if (this.mPlaybackState != i7) {
            TTVideoEngineLog.i(logcatTag(), "playback state changed, prev:" + this.mPlaybackState + ", current:" + i7);
            this.mPlaybackState = i7;
            notifyPlaybackStateChanged(i7);
            TTVideoEngineMonitor tTVideoEngineMonitor = this.mEngineStateMonitor;
            if (tTVideoEngineMonitor != null) {
                if (i7 == 1) {
                    tTVideoEngineMonitor.engineStateChange(hashCode(), true);
                } else {
                    tTVideoEngineMonitor.engineStateChange(hashCode(), false);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void updateSRStrategyConfig(SRStrategyConfig sRStrategyConfig) {
        TTVideoEngineLog.i(logcatTag(), "[SRLog]updateSRStrategyConfig mSRStrategy=" + this.mSRStrategy + " config=" + sRStrategyConfig);
        this.mSRStrategy.updateConfig(sRStrategyConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private String _generatePlayUrl(String str, Map<String, String> map, List<VideoInfo> list) {
        String strReplaceAll;
        byte b8;
        String host;
        boolean z3 = false;
        if (!(this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(33) == 1 : this.mBashEnabled) || TextUtils.isEmpty(str) || str.startsWith(BASH_PREFIX_NAME) || str.startsWith(HLS_MEM_PREFIX_NAME)) {
            strReplaceAll = str;
            b8 = true;
        } else {
            if (this.mEnableTmpLog == 1) {
                showLongLog("brian is support bash:" + isSupportBash(this.mVideoModel));
            }
            if (isSupportBash(this.mVideoModel)) {
                strReplaceAll = String.format("mem://bash/url_index:%d/check_hijack:%d/segment_format:%d/%s", this.urlIndexMap.get(this.currentResolution), Integer.valueOf(getConfigInt(313, this.mCheckHijack ? 1 : 0)), Integer.valueOf(this.mVideoModel.hasFormat(IVideoModel.Format.DASH) ? 1 : 2), (list != null ? VideoRef.VideoListToBashString(list) : this.mVideoModel.getVideoRefStr(8)).replaceAll("\\\\/", "/"));
                b8 = true;
            } else {
                if (getConfigInt(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_DIRECT_URL_BASH, this.mDirectUrlBashEnabled ? 1 : 0) == 1 && isSupportBash(str)) {
                    strReplaceAll = String.format("mem://bash/url_index:0/segment_format:%d/{\"dynamic_video\":{\"dynamic_video_list\":[{\"main_url\":\"%s\"}]}}", 2, str);
                    b8 = false;
                }
                strReplaceAll = str;
                b8 = true;
            }
        }
        if (this.mConfigCenterVersion <= 0) {
            z3 = this.mHLSSeamlessSwitch;
        } else if (this.mEngineConfig.getIntOption(671) == 1) {
            z3 = true;
        }
        if (z3 && !TextUtils.isEmpty(strReplaceAll) && !strReplaceAll.startsWith(BASH_PREFIX_NAME) && !strReplaceAll.startsWith(HLS_MEM_PREFIX_NAME) && isSupportHLSSeamlessSwitch(this.mVideoModel)) {
            strReplaceAll = String.format("mem://hls/url_index:%d/%s", this.urlIndexMap.get(this.currentResolution), (list != null ? VideoRef.VideoListToBashString(list) : this.mVideoModel.getVideoRefStr(8)).replaceAll("\\\\/", "/"));
        }
        if (b8 != false && !TextUtils.isEmpty(strReplaceAll) && map != null && map.containsKey(HEADER_IS_HOST)) {
            String string = map.get(HEADER_IS_HOST).toString();
            try {
                host = new URI(str).getHost();
            } catch (URISyntaxException e2) {
                TTVideoEngineLog.d(e2);
                host = null;
            }
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(host)) {
                strReplaceAll = strReplaceAll.replaceAll(string.trim(), host);
            }
        }
        if (getConfigInt(302, this.mForbidP2P) == 1) {
            Map<String, String> map2 = map == null ? new HashMap<>() : map;
            map2.remove("X-Tt-CDN");
            map2.put("X-Tt-CDN", "0");
        }
        this.mLogger.setEnableBash(strReplaceAll.startsWith(BASH_PREFIX_NAME) ? 1 : 0);
        return strReplaceAll;
    }

    private void _parseIPAddress(IVideoModel iVideoModel, Error error) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(301, 0, 0, iVideoModel, error);
        } else {
            _doParseIPAddress(iVideoModel, error);
        }
    }

    private boolean isSupportBash(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return false;
        }
        if ((iVideoModel.hasFormat(IVideoModel.Format.DASH) && isSupportBash(1)) || (iVideoModel.hasFormat(IVideoModel.Format.MP4) && isSupportBash(2))) {
            return iVideoModel.isSupportBash();
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j9) {
        this.mPipeOffset = j;
        this.mPipeLength = j9;
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(12, 0, 0, fileDescriptor);
        } else {
            _doSetDataSource(fileDescriptor);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceHolder(SurfaceHolder surfaceHolder, boolean z3) {
        TTVideoEngineLog.i(logcatTag(), "setSurfaceHolder = " + surfaceHolder + ", this:" + this);
        if (surfaceHolder == null) {
            this.mLastSetSurfaceNullTime = System.currentTimeMillis();
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(55, z3 ? 1 : 0, 0, surfaceHolder);
        } else {
            _doSetSurfaceHolder(surfaceHolder, z3);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setVideoModel(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(16, 0, 0, iVideoModel);
        } else {
            _doSetVideoModel(iVideoModel);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String str, String str2, @Nullable String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(new String[]{str}, str2, str3);
    }

    private boolean _isDashSource(String str) {
        return FormatProvider.FormatProviderHolder.isMpd(str);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectURL(String str, String str2) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(19, 0, 0, str, str2);
        } else {
            _doSetDirectURL(str, str2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    @Deprecated
    public void setPlayAuthToken(String str, int i7) {
        com.mbridge.msdk.video.bt.component.e.p(i7, "setPlayAPIVersion:", logcatTag());
        this.mPlayAPIVersion = i7;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setPlayAPIVersion(i7, str);
        }
        String strBase64Decode = TTHelper.base64Decode(str);
        if (TextUtils.isEmpty(strBase64Decode)) {
            return;
        }
        try {
            String strOptString = new JSONObject(strBase64Decode).optString("GetPlayInfoToken");
            this.mAuthorization = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.mAuthorization = strBase64Decode;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            this.mAuthorization = strBase64Decode;
        }
    }

    private boolean isSupportBash(String str) {
        if (!TextUtils.isEmpty(str) && isSupportBash(2)) {
            String lowerCase = str.toLowerCase();
            if (!lowerCase.startsWith(AdPayload.FILE_SCHEME) && !lowerCase.startsWith("/") && !FormatProvider.FormatProviderHolder.isM3u8(str) && !FormatProvider.FormatProviderHolder.isMpd(str)) {
                return true;
            }
        }
        return false;
    }

    public void _doSetDataSource(IMediaDataSource iMediaDataSource) {
        _ShutdownOldSource();
        this.mMediaDataSource = iMediaDataSource;
        IVideoEventLogger iVideoEventLogger = this.mLogger;
        if (iVideoEventLogger != null) {
            iVideoEventLogger.setSourceType(7, null);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String[] strArr, String str) {
        setDirectUrlUseDataLoader(strArr, str, this.mVideoID);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str) {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.mInitialUrlBeforeMdlProxy = strArr[0];
            if (TextUtils.isEmpty(str)) {
                setDirectURL(strArr[0]);
                this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.EmptyFilepath.ordinal());
                return;
            }
            if (getConfigInt(160, this.mDataLoaderEnable) == 0) {
                setDirectURL(strArr[0]);
                this.mLogger.setIntOption(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
                return;
            }
            _resetUsingDataLoaderField();
            String strKeyFromFilePath = TTHelper.keyFromFilePath(this.mContext, str);
            String str_mdlUrl = _mdlUrl(strKeyFromFilePath, this.mVideoID, getConfigInt(161, this.mLimitMDLCacheSize), strArr, Resolution.Undefine, this.mDecryptionKey, null, str, null, 0L, null, -1);
            if (!this.mFileHashs.contains(strKeyFromFilePath)) {
                this.mFileHashs.add(strKeyFromFilePath);
            }
            if (TextUtils.isEmpty(str_mdlUrl)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(str_mdlUrl);
                return;
            }
        }
        TTVideoEngineLog.e(logcatTag(), "invalid urls list, it is empty");
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSurfaceSync(Surface surface, long j) {
        if (j < 0) {
            j = 0;
        }
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("setSurfaceSync = ");
        sb2.append(surface);
        sb2.append(",timeout:");
        sb2.append(j);
        sb2.append("this:");
        sb2.append(this);
        sb2.append(",setSurfaceDirectly:");
        com.mbridge.msdk.video.bt.component.e.u(sb2, this.mSetSurfaceDirectly, strLogcatTag);
        if (this.mSetSurfaceDirectly > 0) {
            MediaPlayer mediaPlayer = this.mAsyncPlayer;
            if (mediaPlayer == null) {
                mediaPlayer = this.mMediaPlayer;
            }
            if (mediaPlayer != null && mediaPlayer.getPlayerType() == 1) {
                if (surface == null) {
                    this.mLastSetSurfaceNullTime = System.currentTimeMillis();
                }
                _doSetSurfaceTimeOut(surface, (int) j);
                return;
            }
        }
        _setSurfaceSync(surface, j, true);
    }

    private boolean isSupportSeamlessSwitch(IVideoModel iVideoModel) {
        boolean z3;
        boolean z7;
        if (iVideoModel == null) {
            return false;
        }
        if (this.mConfigCenterVersion > 0) {
            z3 = this.mEngineConfig.getIntOption(33) == 1;
        } else {
            z3 = this.mBashEnabled;
        }
        if (this.mConfigCenterVersion > 0) {
            z7 = this.mEngineConfig.getIntOption(671) == 1;
        } else {
            z7 = this.mHLSSeamlessSwitch;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.DASH)) {
            return true;
        }
        return iVideoModel.hasFormat(IVideoModel.Format.MP4) ? z3 && isSupportBash(iVideoModel) : iVideoModel.hasFormat(IVideoModel.Format.HLS) && z7 && isSupportHLSSeamlessSwitch(iVideoModel);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(String[] strArr, String str, @Nullable String str2) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(20, 0, 0, strArr, str, str2);
        } else {
            _doSetDirectUrlUseDataLoader(strArr, str, str2, 0L, null);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(13, 0, 0, iMediaDataSource);
        } else {
            _doSetDataSource(iMediaDataSource);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoader(DirectUrlItem directUrlItem) {
        if (this.mLooperThread.checkEngineLooperThread(false)) {
            this.mLooperThread.postEngineMessage(32, 0, 0, directUrlItem);
        } else {
            _doSetDirectUrlUseDataLoader(directUrlItem.allUrls(), directUrlItem.fileKey(), directUrlItem.vid(), directUrlItem.cdnExpiredTime(), directUrlItem.urlExpireTimes());
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setSRInitConfig(int i7, String str, String str2, String str3) {
        this.mOldTextureAlgType = this.mTextureAlgType;
        this.mTextureAlgType = i7;
        this.mTextureSRBinPath = str;
        this.mTextureSROclModuleName = str2;
        this.mTextureSRDspModuleName = str3;
        this.mLogger.setSrAlgorithm(i7);
        this.mLogger.setEnableBmfSr(EngineGlobalConfig.getInstance().getEnableBmf());
        String strLogcatTag = logcatTag();
        StringBuilder sb2 = new StringBuilder("[SRLog]sr init config = ");
        sb2.append(this.mTextureAlgType);
        sb2.append(",");
        sb2.append(this.mTextureSRBinPath);
        sb2.append(",");
        sb2.append(this.mTextureSROclModuleName);
        sb2.append(", ");
        com.mbridge.msdk.video.bt.component.e.C(sb2, this.mTextureSRDspModuleName, strLogcatTag);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngineInterface
    public void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str, String str2) {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.mInitialUrlBeforeMdlProxy = strArr[0];
            if (TextUtils.isEmpty(str2)) {
                setDirectUrlUseDataLoader(strArr, str);
                return;
            }
            _resetUsingDataLoaderField();
            String str_mdlUrl = _mdlUrl(str, this.mVideoID, getConfigInt(161, this.mLimitMDLCacheSize), strArr, Resolution.Undefine, this.mDecryptionKey, null, str2, null, 0L, null, -1);
            if (!this.mFileHashs.contains(str)) {
                this.mFileHashs.add(str);
            }
            if (TextUtils.isEmpty(str_mdlUrl)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(str_mdlUrl);
                return;
            }
        }
        TTVideoEngineLog.e(logcatTag(), "invalid urls list, it is empty");
    }

    public void _doSetDirectURL(String str, String str2) {
        _doSetDirectURL(str, new String[]{str});
        this.mFileKey = str2;
    }

    public TTVideoEngineImpl(Context context, int i7, Map map, TTVideoEngine tTVideoEngine) {
        Resolution resolution = Resolution.Undefine;
        this.mABR4GMaxResolutionIndex = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.mWifiDefaultResolutionIndex = resolution2.getIndex();
        this.mStartupMaxBitRateIndex = resolution2.getIndex();
        this.mABRWithSR = 1;
        this.mABR4GMaxResolutionQuality = null;
        this.mWifiDefaultResolutionQuality = null;
        this.mStartupMaxBitRateQuality = null;
        this.mClassLoaderState = null;
        this.mDowngradeResolutionIndex = resolution.getIndex();
        this.mDowngradeResolutionQuality = null;
        this.mNativeCallAbr = 0;
        this.mABR4GMaxResolutionMode = 0;
        this.mABRSpeedPredictOutType = 0;
        this.mABRStartupBandwidthParameter = 0.9f;
        this.mABRStallPenaltyParameter = 9.0f;
        this.mABRSwitchPenaltyParameter = 2.0f;
        this.mABRBandwidthParameter = 1.0f;
        this.mABRProbeMode = 0;
        this.mABREnableAggressivePortraitLowBit = 0;
        this.mScreenWidth = -1;
        this.mScreenHeight = -1;
        this.mPlayerViewWidth = -1;
        this.mPlayerViewHeight = -1;
        this.mDisablePlayerStayAwake = 0;
        this.mEnableSpeedReport = false;
        this.mNetworkSpeedReportSamplingRate = 0.0f;
        this.mEnableNativeYV12Render = 0;
        this.mForceCloseCodec = 0;
        this.mFilePlayNoBuffering = 0;
        this.mNoBufferUpdate = 0;
        this.mClipHEAACV2FirstPtsPacket = 0;
        this.mEnableVideoTimestampMonotonic = 0;
        this.mFeedPacketUntilEmpty = 0;
        this.mEnableDemuxNonBlockRead = 0;
        this.mEnableThreadPriority = 0;
        this.mThreadPriorityValue = 0;
        this.mEnableVodVideoRenderStall = 0;
        this.mRenderStallThreshold = 0;
        this.mEnableOptInaccurateStart = 0;
        this.mEnableOptSeekClk = 0;
        this.mEnableAudioTrackSmoothClock = 0;
        this.mDisableSpiltVoiceWrite = 0;
        this.mIgnoreDirectlyBuffering = 0;
        this.mDynamicThreadPriorityValue = 0;
        this.mEnableMediaCodecRealtime = 1;
        this.mEnablePreRenderBufferingUpdate = 0;
        this.mPreRenderBufferingUpdatePercentage = 0;
        this.mEnableHEAACV2PtsMSCorrection = 0;
        this.mEnableVC1BlockList = 1;
        this.mEnableHChipAdaptiveWorkAround = 0;
        this.mEnableMChipSkipAdaptiveWorkAround = 0;
        this.mEnableCPPh265CodecOpt = 0;
        this.mQuickGetFileCache = false;
        this.mReportFirstFrameFrameBufferOnly = 0;
        this.mEnbalePreDemux = 0;
        this.mEnableCPPh266CodecOpt = 0;
        this.mEnableAudioMemIntergration = 0;
        this.mEnableBufferingLowerCapacity = 0;
        this.mEnableDowngradeAsyncCodec = 0;
        this.mEnableMediaCodecSyncClose = 0;
        this.mEnableSeekBuffering = 0;
        this.mh266NalsizeCheck = 0;
        this.mHardwareCodecerFlushClose = 0;
        this.mOptAudioRenderTimeReport = 0;
        this.mBT601CloseCodecAsync = 0;
        this.mForbidFallbackNativeRender = 0;
        this.mDecoderRenderContinueRetry = 0;
        this.mDecoderRenderClearSurface = 0;
        this.mDecoderRenderClearTextureRenderRef = 0;
        this.mEnableDecoderRenderVC2RenderLatency = 0;
        this.mDecoderRenderVC2RenderLatencyGeneral = 0;
        this.mDecoderRenderVC2RenderLatencySR = 0;
        this.mTraceId = "";
        this.mEnableLooperThread = false;
        this.mBashDashDefaultMDLKeys = new HashMap<>();
        this.mSubPathInfo = null;
        this.mFileHashs = new ArrayList();
        this.mReadCacheMode = 0;
        this.mEnableBarrageMask = 0;
        this.mEnableMaskThread = 0;
        this.mEnableAIBarrageThread = 0;
        this.mEnableAIBarrage = 0;
        this.mLiveStartIndex = -3;
        this.mEnableRefreshByTime = 0;
        this.mEnableSub = 0;
        this.mEnableSubThread = 0;
        this.mOpenSubRetryTimes = -1;
        this.mEnableOptSubSearch = 0;
        this.mEnableRecreateSubIfDetached = 0;
        this.mCurPosition = -1;
        this.mPosUpdateInterval = 0;
        this.mAudioCodecProfile = -1;
        this.mVideoCodecProfile = -1;
        this.mBitrate = -1L;
        this.mContainerFPS = 0.0f;
        this.mThreadSafeRefSwitcher = 0;
        this.mEnableNetLevel = 0;
        this.mNetSpeedInterval = 0;
        this.mCloseRenderStartMsgOnSwitchResolutionDone = false;
        this.mEnableFastStop = 0;
        this.mEnableCodecRecycle = 0;
        this.mTlsLog = 0;
        this.mIntertrustDrmHelper = null;
        this.mFrameCount = 0;
        this.mHeartBeatStarted = false;
        this.mEnableHeartBeat = false;
        this.mGetPositionSkipLooper = false;
        this.mPlayDurationExcludePlayerMethod = false;
        this.mHeartBeatInterval = 300;
        this.mSRNotUseReason = 0;
        this.mSendEngineMsgTimeout = 0L;
        this.mMediacodecStopTimeout = 0;
        this.mQueryWinEnable = -1;
        this.mPreferNearestMaxPosOffset = -1;
        this.mMediaCodecAsyncModeEnable = -1;
        this.mSettingCodecName = -1;
        this.mPrivCodecName = new ArrayList<>();
        this.mAVsyncRefined = -1;
        this.mOnlyPlayAudioForBothStream = -1;
        this.mIgnoreSurfaceCreated = -1;
        this.mNativeRenderRotationAdapt = 0;
        this.mEnableOutletDropLimit = false;
        this.mPreciseCache = 0;
        this.mMediaInfoMap = new ConcurrentHashMap();
        this.mEnableClockResumeResetEof = 0;
        this.mMdlEnableSeekReopen = 0;
        this.mIgnoreAudioRenderEOSDelayMs = 0;
        this.mAutoAddMedia = 1;
        this.mEnableOptimizeMp4Abr = 0;
        this.mEnableMediaCodecFairMutex = 0;
        this.mEnableRangeOptimize = 0;
        this.mThreadName2CharSuffix = 0;
        this.mEnableOptimizePrerender = 0;
        this.mEnableAsyncDownload = 0;
        this.mEnablePreloadGear = 0;
        this.mEnableAsyncProbe = 0;
        this.mEnableOptimizeAsyncDownload = 0;
        this.mMetrcisAbility = 0;
        this.mMetrcisInterVal = 60;
        this.mEnableCacheInfo = 0;
        this.mEnableOptimizeRadioMode = 0;
        this.mEnableOptimizeIO = 0;
        this.mEnableOptimizeDashSeek = 0;
        this.mAnRenderRefreshSurface = 0;
        this.mSurfaceRecord = null;
        this.mFFmpegProtocol = null;
        this.mForceCodec = null;
        this.mSkipStartWhenPrepared = false;
        this.mEnableMp4Check = 0;
        this.mPrecisePausePts = 0L;
        this.mHlsSubDemuxerProbeType = -1;
        this.mEnableTmpLog = 0;
        this.mCodecAndSurfaceReuse = -1;
        this.mMCMaxWidth = -1;
        this.mMCMaxHeight = -1;
        this.mAsyncManageResource = -1;
        this.mAudioUseDirectBuffer = -1;
        this.mCloseCodecPool = -1;
        this.mMaxCodecNumsInPool = -1;
        this.mDummySurfaceForbid = -1;
        this.mCalibrationAudioPts = -1;
        this.mAudioPtsCalibrationType = -1;
        this.mSetSurfaceRetryCount = -1;
        this.mSetSurfaceRetryInterval = -1;
        this.mChangeRecBufferSpeed = -1;
        this.mEnableVideoSecondFrame = -1;
        this.mGiveBackCodecEarly = -1;
        this.mWaitingCodecMs = -1;
        this.mAsyncSetWindow = -1;
        this.mAutoDisconnectedCpu = -1;
        this.mRetryErrCnt = -1;
        this.mForbidBufferingNotFinished = -1;
        this.mUseVdpDisk = -1;
        this.mEnableReportFirstAVSyncFrame = 1;
        this.mQueryAdaptivePlayback = -1;
        this.mFlushWhenSetSurface = -1;
        this.mEnableMediaCodecDeathCheck = -1;
        this.mMediaCodecDeathCheckInterval = -1;
        this.mMediaCodecDeathTimeout = -1;
        this.mCodecPoolSupportDynamicExtend = -1;
        this.mDynamicExtendCodecNums = -1;
        this.mEnableOptimizeHWDec2SWDec = -1;
        this.mCreateAudioTrackEarly = -1;
        this.mEnableMediaCodecPipeline = -1;
        this.mFrameNumsInMediaCodec = -1;
        this.mEnableMCRenderHandleSAR = -1;
        this.mRecBufferThresh = -1;
        this.mRecBufferType = -1;
        this.mUserExitTimeMs = -1;
        this.mAudioGraphRefactor = -1;
        this.mAudioDecoderGraphMerged = -1;
        this.mCodecPoolVersion = -1;
        this.mDiscardCodecStrategy1 = -1;
        this.mDiscardCodecStrategy2 = -1;
        this.mCodecHistoryLength = -1;
        this.mCodecMaxUsedCount = -1;
        this.mEnableFallbackInMaxInstanceErr = -1;
        this.mSetSurfaceDirectly = -1;
        this.mEnableStartPlaySync = -1;
        this.mEnableClearTextureRefAsync = 0;
        this.mEnableSetupMediaCodec = false;
        this.mEnableSCABRStrategy = false;
        this.mRefreshSurfaceFlag = false;
        this.mRefreshSurfaceDone = false;
        this.mRefreshTextureSurface = false;
        this.effectTypeSet = new CopyOnWriteArraySet();
        this.mEnableReportPreloadTraceId = false;
        this.mErrorThrowOptEnable = false;
        this.mErrorRetryOpt = false;
        this.mMDLGroupId = null;
        this.mInitialUrlBeforeMdlProxy = null;
        this.mBashRetryRestartPlayer = false;
        this.mEngineWrapper = tTVideoEngine;
        if (EngineGlobalConfig.getInstance().getLazyLoadVideodec() != 1) {
            TTVideoEngineLog.d(logcatTag(), "JniUtils.loadLibrary in TTVideoEngineImpl new");
            JniUtils.loadLibrary();
        }
        TTVideoEngineLog.i(logcatTag(), "init2, type:" + i7 + ", this:" + this + ", version:1.10.172.31-standard");
        initEngine(context, i7, map);
    }
}
