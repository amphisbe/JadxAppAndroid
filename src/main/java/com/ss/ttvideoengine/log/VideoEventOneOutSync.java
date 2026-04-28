package com.ss.ttvideoengine.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.effect.ICEffect.ICEffectKeys;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.log.DeviceMonitorUtils;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventOneOutSync {
    public static final String END_TYPE_ERROR = "error";
    public static final String END_TYPE_EXIT = "exit";
    public static final String END_TYPE_FINISH = "finish";
    public static final String END_TYPE_SEEK = "seek";
    public static final String END_TYPE_SWITCH = "switch";
    public static final String END_TYPE_WAIT = "wait";
    public static final String EVENT_TYPE_OUTSYNC = "av_outsync";
    private static final String TAG = "VideoEventOneOutSync";
    public static final int VIDEO_OUTSYNC_KEY_PAUSE_TIME = 1;
    public static final String monitorName = "videoplayer_oneevent";
    public EventContext mContext;
    public VideoEventBase mEventBase;
    public ArrayList<String> mList = new ArrayList<>();
    public int mAVOutSyncCount = 0;
    public int mIndex = 0;
    public long mFirstFrameTime = -2147483648L;
    public long mLastEventTime = -2147483648L;
    public long mVideoStreamDuration = -2147483648L;
    public long mAudioStreamDuration = -2147483648L;
    public int mIsAVBadInterlaced = 0;

    public static class AsyncGetLogDataRunnable implements Runnable {
        private Context rContext;
        private VideoEventOneOutSync rEvent;
        private VideoEventBase rEventBase;
        private EventContext rEventContext;
        private Handler rHandler = new Handler(Looper.getMainLooper());

        public AsyncGetLogDataRunnable(Context context, VideoEventOneOutSync videoEventOneOutSync, VideoEventBase videoEventBase, EventContext eventContext) {
            this.rEvent = videoEventOneOutSync;
            this.rEventBase = videoEventBase;
            this.rContext = context;
            this.rEventContext = eventContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoEventOneOutSync videoEventOneOutSync = this.rEvent;
            if (videoEventOneOutSync == null) {
                return;
            }
            VideoEventBase videoEventBase = this.rEventBase;
            final boolean z3 = videoEventBase != null && videoEventBase.isUploadLogEnabled;
            final JSONObject jsonObject = videoEventOneOutSync.toJsonObject(this.rEventContext, videoEventBase);
            Handler handler = this.rHandler;
            if (handler == null || handler.getLooper() == null) {
                VideoEventManager.instance.addEventV2(z3, jsonObject, "videoplayer_oneevent");
            } else {
                this.rHandler.post(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventOneOutSync.AsyncGetLogDataRunnable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoEventManager.instance.addEventV2(z3, jsonObject, "videoplayer_oneevent");
                    }
                });
                this.rEvent.mLastEventTime = this.rEventContext.mEndT;
            }
        }
    }

    public class EventContext {
        private long mAudioBaseLenMs;
        private long mAudioDecoderLenMs;
        private long mAudioFormaterLenMs;
        private int mBeginPos;
        private int mBitrateAfter;
        private int mBitrateBefore;
        public int mBt;
        private long mCostTime;
        public double mCpuRate;
        public double mCpuSpeed;
        public float mCurrent;
        private int mDropCount;
        private int mEndPos;
        private long mEndT;
        private String mEndType;
        public int mHeadset;
        public int mIsABR;
        public int mIsBackground;
        public int mIsCharging;
        public int mIsRadioMode;
        public long mLastAVSwitchInterval;
        public long mLastForebackSwitchInterval;
        public long mLastHeadsetSwitchInterval;
        private long mLastRebufT;
        public long mLastResSwitchInterval;
        private long mLastSeekT;
        public long mMaxAVDiff;
        private ArrayList<Long> mPauseTimeList;
        public int mPower;
        public int mPowerSaveMode;
        private String mPtsList;
        private String mQualityDescAfter;
        private String mQualityDescBefore;
        private String mResolultionAfter;
        private String mResolutionBefore;
        private long mStartT;
        private long mVideoBaseLenMs;
        private String mVideoDecFpsList;
        private long mVideoDecoderLenMs;
        private long mVideoFormaterLenMS;

        private EventContext() {
            this.mStartT = -2147483648L;
            this.mEndT = -2147483648L;
            this.mPtsList = null;
            this.mDropCount = Integer.MIN_VALUE;
            this.mAudioFormaterLenMs = -2147483648L;
            this.mVideoFormaterLenMS = -2147483648L;
            this.mAudioDecoderLenMs = -2147483648L;
            this.mVideoDecoderLenMs = -2147483648L;
            this.mAudioBaseLenMs = -2147483648L;
            this.mVideoBaseLenMs = -2147483648L;
            this.mResolutionBefore = null;
            this.mResolultionAfter = null;
            this.mBitrateBefore = Integer.MIN_VALUE;
            this.mBitrateAfter = Integer.MIN_VALUE;
            this.mVideoDecFpsList = null;
            this.mLastRebufT = -2147483648L;
            this.mLastSeekT = -2147483648L;
            this.mBeginPos = Integer.MIN_VALUE;
            this.mEndPos = Integer.MIN_VALUE;
            this.mCostTime = -2147483648L;
            this.mEndType = null;
            this.mIsABR = Integer.MIN_VALUE;
            this.mQualityDescBefore = "";
            this.mQualityDescAfter = "";
            this.mIsRadioMode = Integer.MIN_VALUE;
            this.mLastAVSwitchInterval = -2147483648L;
            this.mLastResSwitchInterval = -2147483648L;
            this.mHeadset = Integer.MIN_VALUE;
            this.mBt = Integer.MIN_VALUE;
            this.mLastHeadsetSwitchInterval = -2147483648L;
            this.mPower = Integer.MIN_VALUE;
            this.mIsCharging = Integer.MIN_VALUE;
            this.mMaxAVDiff = -2147483648L;
            this.mIsBackground = Integer.MIN_VALUE;
            this.mLastForebackSwitchInterval = -2147483648L;
            this.mPauseTimeList = new ArrayList<>();
            this.mCpuRate = 1.401298464324817E-45d;
            this.mCpuSpeed = 1.401298464324817E-45d;
            this.mPowerSaveMode = Integer.MIN_VALUE;
            this.mCurrent = Float.MIN_VALUE;
        }
    }

    public static class StatisticDataRunnable implements Runnable {
        private final WeakReference<EventContext> rEvent;
        private final WeakReference<VideoEventBase> rEventBase;

        public StatisticDataRunnable(EventContext eventContext, VideoEventBase videoEventBase) {
            this.rEvent = new WeakReference<>(eventContext);
            this.rEventBase = new WeakReference<>(videoEventBase);
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceMonitorUtils.CPUInfo currentCPUInfo;
            EventContext eventContext = this.rEvent.get();
            VideoEventBase videoEventBase = this.rEventBase.get();
            if (eventContext == null || videoEventBase == null || (currentCPUInfo = videoEventBase.getCurrentCPUInfo()) == null) {
                return;
            }
            double d9 = currentCPUInfo.cpuAppRate;
            if (d9 <= 0.0d) {
                d9 = 1.401298464324817E-45d;
            }
            eventContext.mCpuRate = d9;
            double d10 = currentCPUInfo.cpuAppSpeed;
            eventContext.mCpuSpeed = d10 > 0.0d ? d10 : 1.401298464324817E-45d;
        }
    }

    public VideoEventOneOutSync(VideoEventBase videoEventBase) {
        this.mContext = null;
        this.mEventBase = videoEventBase;
        this.mContext = new EventContext();
    }

    private void _triggerOutSyncEndCb() {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase == null || videoEventBase.mDataSource == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(IVideoEventLogger.LOG_CALLBACK_BEGIN_POS, Integer.valueOf(this.mContext.mBeginPos));
        map.put(IVideoEventLogger.LOG_CALLBACK_END_POS, Integer.valueOf(this.mContext.mEndPos));
        map.put(IVideoEventLogger.LOG_CALLBACK_RENDER_DROP_COUNT, Integer.valueOf(this.mContext.mDropCount));
        map.put(IVideoEventLogger.LOG_CALLBACK_CONTAINER_FPS, Float.valueOf(this.mEventBase.mDataSource.getLogValueFloat(82)));
        map.put(IVideoEventLogger.LOG_CALLBACK_VIDEO_OUT_FPS, Float.valueOf(this.mEventBase.mDataSource.getLogValueFloat(83)));
        map.put(IVideoEventLogger.LOG_CALLBACK_CLOCK_DIFF, Long.valueOf(this.mEventBase.mDataSource.getLogValueLong(45)));
        map.put(IVideoEventLogger.LOG_CALLBACK_DECODE_TIME, Long.valueOf(this.mEventBase.mDataSource.getLogValueInt(84) > 0 ? 1000 / r1 : 0L));
        this.mEventBase.mDataSource.onInfo(4, map);
    }

    private void _triggerOutSyncStartCb() {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase == null || videoEventBase.mDataSource == null) {
            return;
        }
        this.mEventBase.mDataSource.onInfo(3, new HashMap());
    }

    public void AVOutSyncEnd(int i7, String str) {
        if (this.mContext.mStartT <= 0) {
            TTVideoEngineLog.w(TAG, "Invalid start time, return." + this.mContext.mStartT);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.mContext.mStartT;
        if (j <= 200) {
            _triggerOutSyncEndCb();
            this.mContext = new EventContext();
            return;
        }
        this.mContext.mEndType = str;
        this.mContext.mEndPos = i7;
        this.mContext.mEndT = jCurrentTimeMillis;
        this.mContext.mCostTime = j;
        this.mIndex++;
        this.mAVOutSyncCount++;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            this.mContext.mResolultionAfter = videoEventBase.mCurrentResolution;
            this.mContext.mBitrateAfter = this.mEventBase.mCurrentConfigBitrate;
            this.mContext.mQualityDescAfter = this.mEventBase.mCurrentQualityDesc;
            EventLoggerSource eventLoggerSource = this.mEventBase.mDataSource;
            if (eventLoggerSource != null) {
                this.mContext.mDropCount = eventLoggerSource.getLogValueInt(79);
                this.mContext.mPtsList = this.mEventBase.mDataSource.getLogValueStr(78);
                this.mContext.mVideoDecFpsList = this.mEventBase.mDataSource.getLogValueStr(80);
                this.mContext.mMaxAVDiff = this.mEventBase.mDataSource.getLogValueLong(96);
            }
        }
        HashMap map = new HashMap();
        map.put("ps", Integer.valueOf(this.mContext.mBeginPos));
        map.put("pe", Integer.valueOf(this.mContext.mEndPos));
        map.put("st", Long.valueOf(this.mContext.mStartT));
        map.put(t.j, Long.valueOf(this.mContext.mCostTime));
        this.mList.add(new JSONObject(map).toString());
        sendOutSyncEvent();
        _triggerOutSyncEndCb();
        this.mContext = new EventContext();
    }

    public void AVOutSyncStart(int i7, long j, long j9, long j10) {
        int iIsPowerSaveMode;
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mContext.mStartT = jCurrentTimeMillis;
        this.mContext.mBeginPos = i7;
        if (j == 0) {
            EventContext eventContext = this.mContext;
            eventContext.mLastRebufT = eventContext.mStartT;
        } else {
            this.mContext.mLastRebufT = j;
        }
        if (j9 == 0) {
            EventContext eventContext2 = this.mContext;
            eventContext2.mLastSeekT = eventContext2.mStartT;
        } else {
            this.mContext.mLastSeekT = j9;
        }
        if (j10 > 0) {
            this.mContext.mLastHeadsetSwitchInterval = jCurrentTimeMillis - j10;
        }
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            this.mContext.mResolutionBefore = videoEventBase.mCurrentResolution;
            this.mContext.mBitrateBefore = this.mEventBase.mCurrentConfigBitrate;
            this.mContext.mQualityDescBefore = this.mEventBase.mCurrentQualityDesc;
            Map map = this.mEventBase.abrInfo;
            if (map != null && (obj = map.get("abr_used")) != null) {
                this.mContext.mIsABR = ((Integer) obj).intValue();
            }
            EventLoggerSource eventLoggerSource = this.mEventBase.mDataSource;
            if (eventLoggerSource != null) {
                Map<String, Long> playerBufferString = LoggerUtils.parsePlayerBufferString(eventLoggerSource.getLogValueStr(55));
                if (playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_LENGTH) != null) {
                    this.mContext.mVideoFormaterLenMS = playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_LENGTH).longValue();
                }
                if (playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_LENGTH) != null) {
                    this.mContext.mAudioFormaterLenMs = playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_LENGTH).longValue();
                }
                if (playerBufferString.get(LoggerUtils.KEY_DECODER_VIDEO_LENGTH) != null) {
                    this.mContext.mVideoDecoderLenMs = playerBufferString.get(LoggerUtils.KEY_DECODER_VIDEO_LENGTH).longValue();
                }
                if (playerBufferString.get(LoggerUtils.KEY_DECODER_AUDIO_LENGTH) != null) {
                    this.mContext.mAudioDecoderLenMs = playerBufferString.get(LoggerUtils.KEY_DECODER_AUDIO_LENGTH).longValue();
                }
                if (playerBufferString.get(LoggerUtils.KEY_BASE_VIDEO_LENGTH) != null) {
                    this.mContext.mVideoBaseLenMs = playerBufferString.get(LoggerUtils.KEY_BASE_VIDEO_LENGTH).longValue();
                }
                if (playerBufferString.get(LoggerUtils.KEY_BASE_AUDIO_LENGTH) != null) {
                    this.mContext.mAudioBaseLenMs = playerBufferString.get(LoggerUtils.KEY_BASE_AUDIO_LENGTH).longValue();
                }
                this.mContext.mIsRadioMode = this.mEventBase.mDataSource.getLogValueInt(88);
                this.mContext.mHeadset = this.mEventBase.mDataSource.getLogValueInt(89);
                this.mContext.mBt = this.mEventBase.mDataSource.getLogValueInt(90);
                this.mContext.mIsBackground = this.mEventBase.mDataSource.getLogValueInt(94);
                long logValueLong = this.mEventBase.mDataSource.getLogValueLong(91);
                if (logValueLong > 0) {
                    this.mContext.mLastAVSwitchInterval = jCurrentTimeMillis - logValueLong;
                }
                long logValueLong2 = this.mEventBase.mDataSource.getLogValueLong(92);
                if (logValueLong2 > 0) {
                    this.mContext.mLastResSwitchInterval = jCurrentTimeMillis - logValueLong2;
                }
                long logValueLong3 = this.mEventBase.mDataSource.getLogValueLong(95);
                if (logValueLong3 > 0) {
                    this.mContext.mLastForebackSwitchInterval = jCurrentTimeMillis - logValueLong3;
                }
                HashMap<String, Object> chargingState = this.mEventBase.getChargingState();
                if (chargingState != null) {
                    this.mContext.mPower = ((Integer) chargingState.get("power")).intValue();
                    this.mContext.mIsCharging = ((Integer) chargingState.get("isCharging")).intValue();
                }
            }
            VideoEventBase videoEventBase2 = this.mEventBase;
            if (videoEventBase2.mEnablePowerReport) {
                double cPURate = videoEventBase2.getCPURate();
                double cPUSpeed = this.mEventBase.getCPUSpeed();
                if (cPURate <= 0.0d || cPUSpeed <= 0.0d) {
                    EngineThreadPool.addExecuteTask(new StatisticDataRunnable(this.mContext, this.mEventBase));
                } else {
                    EventContext eventContext3 = this.mContext;
                    eventContext3.mCpuRate = cPURate;
                    eventContext3.mCpuSpeed = cPUSpeed;
                }
                this.mContext.mCurrent = this.mEventBase.getBatteryCurrent();
            }
            if (!TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 2L) && (iIsPowerSaveMode = DeviceMonitorUtils.isPowerSaveMode(this.mEventBase.mContext)) >= 0) {
                this.mContext.mPowerSaveMode = iIsPowerSaveMode;
            }
        }
        _triggerOutSyncStartCb();
    }

    public void onAVBadInterlaced() {
        this.mIsAVBadInterlaced = 1;
    }

    public void reset() {
        this.mList = new ArrayList<>();
        this.mAVOutSyncCount = 0;
        this.mIndex = 0;
        this.mFirstFrameTime = -2147483648L;
        this.mLastEventTime = -2147483648L;
        this.mIsAVBadInterlaced = 0;
    }

    public void sendOutSyncEvent() {
        TTVideoEngineLog.i(TAG, "report oussync event");
        this.mEventBase.updateVideoInfo(null);
        VideoEventBase videoEventBase = this.mEventBase;
        EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(videoEventBase.mContext, this, videoEventBase, this.mContext));
    }

    public void setLongValue(int i7, long j) {
        if (i7 != 1) {
            return;
        }
        this.mContext.mPauseTimeList.add(Long.valueOf(j));
    }

    public void showedFirstFrame() {
        this.mFirstFrameTime = System.currentTimeMillis();
    }

    public JSONObject toJsonObject(EventContext eventContext, VideoEventBase videoEventBase) {
        HashMap map = new HashMap();
        if (videoEventBase != null) {
            LoggerUtils.putToMap(map, "player_sessionid", this.mEventBase.mSessionID);
            String str = videoEventBase.mCurURL;
            if (str == null || str.isEmpty()) {
                LoggerUtils.putToMap(map, "cdn_url", videoEventBase.mInitialURL);
            } else {
                LoggerUtils.putToMap(map, "cdn_url", videoEventBase.mCurURL);
            }
            String str2 = videoEventBase.mCurIP;
            if (str2 == null || str2.isEmpty()) {
                LoggerUtils.putToMap(map, "cdn_ip", videoEventBase.mInitialIP);
            } else {
                LoggerUtils.putToMap(map, "cdn_ip", videoEventBase.mCurIP);
            }
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SOURCE_TYPE, videoEventBase.mSourceTypeStr);
            LoggerUtils.putToMap(map, t.f21486c, videoEventBase.mVid);
            LoggerUtils.putToMap(map, "pv", videoEventBase.pv);
            LoggerUtils.putToMap(map, t.f21505x, videoEventBase.f30764pc);
            LoggerUtils.putToMap(map, "sv", videoEventBase.sv);
            LoggerUtils.putToMap(map, TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, videoEventBase.sdk_version);
            LoggerUtils.putToMap(map, "vtype", videoEventBase.vtype);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_TAG, videoEventBase.mTag);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SUBTAG, videoEventBase.mSubTag);
            LoggerUtils.putToMap((Map) map, "p2p_cdn_type", videoEventBase.mP2PCDNType);
            LoggerUtils.putToMap(map, "codec", videoEventBase.codec_type);
            LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_VIDEO_CODEC_NAME_ID, videoEventBase.videoCodecNameId);
            LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_AUDIO_CODEC_NAME_ID, videoEventBase.audioCodecNameId);
            LoggerUtils.putToMap((Map) map, "format_type", videoEventBase.formatType);
            LoggerUtils.putToMap((Map) map, "drm_type", videoEventBase.mDrmType);
            LoggerUtils.putToMap(map, "play_speed", videoEventBase.mPlaySpeed);
            LoggerUtils.putToMap(map, "net_type", videoEventBase.mNetworkType);
            LoggerUtils.putToMap(map, "mdl_version", videoEventBase.mMdlVersion);
            LoggerUtils.putToMap((Map) map, "enable_mdl", videoEventBase.mEnableMDL);
            LoggerUtils.putToMap((Map) map, "video_hw", videoEventBase.mVideoHW);
            LoggerUtils.putToMap((Map) map, "user_hw", videoEventBase.mVideoHWUser);
        }
        LoggerUtils.putToMap(map, ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, EVENT_TYPE_OUTSYNC);
        LoggerUtils.putToMap((Map) map, "st", eventContext.mStartT);
        LoggerUtils.putToMap((Map) map, "et", eventContext.mEndT);
        LoggerUtils.putToMap((Map) map, "cost_time", eventContext.mCostTime);
        LoggerUtils.putToMap(map, "end_type", eventContext.mEndType);
        LoggerUtils.putToMap((Map) map, "audio_len_before", eventContext.mAudioFormaterLenMs);
        LoggerUtils.putToMap((Map) map, "video_len_before", eventContext.mVideoFormaterLenMS);
        LoggerUtils.putToMap((Map) map, "alen_dec_before", eventContext.mAudioDecoderLenMs);
        LoggerUtils.putToMap((Map) map, "vlen_dec_before", eventContext.mVideoDecoderLenMs);
        LoggerUtils.putToMap((Map) map, "alen_base_before", eventContext.mAudioBaseLenMs);
        LoggerUtils.putToMap((Map) map, "vlen_base_before", eventContext.mVideoBaseLenMs);
        LoggerUtils.putToMap(map, "resolution_before", eventContext.mResolutionBefore);
        LoggerUtils.putToMap(map, "resolution_after", eventContext.mResolultionAfter);
        LoggerUtils.putToMap((Map) map, "bitrate_before", eventContext.mBitrateBefore);
        LoggerUtils.putToMap((Map) map, "bitrate_after", eventContext.mBitrateAfter);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_INDEX, this.mIndex);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_RADIO_MODE, eventContext.mIsRadioMode);
        LoggerUtils.putToMap((Map) map, "last_av_switch_interval", eventContext.mLastAVSwitchInterval);
        LoggerUtils.putToMap((Map) map, "last_res_switch_interval", eventContext.mLastResSwitchInterval);
        LoggerUtils.putToMap((Map) map, "headset", eventContext.mHeadset);
        LoggerUtils.putToMap((Map) map, "bt", eventContext.mBt);
        LoggerUtils.putToMap((Map) map, "last_headset_switch_interval", eventContext.mLastHeadsetSwitchInterval);
        LoggerUtils.putToMap((Map) map, "power", eventContext.mPower);
        LoggerUtils.putToMap((Map) map, "is_charging", eventContext.mIsCharging);
        LoggerUtils.putToMap((Map) map, "max_av_diff", eventContext.mMaxAVDiff);
        LoggerUtils.putToMap((Map) map, "is_background", eventContext.mIsBackground);
        LoggerUtils.putToMap((Map) map, "last_foreback_switch_interval", eventContext.mLastForebackSwitchInterval);
        LoggerUtils.putToMap((Map) map, "first_frame_interval", this.mFirstFrameTime > 0 ? eventContext.mStartT - this.mFirstFrameTime : -1L);
        LoggerUtils.putToMap((Map) map, "last_event_interval", this.mLastEventTime > 0 ? eventContext.mStartT - this.mLastEventTime : -1L);
        LoggerUtils.putToMap(map, "pts_list", eventContext.mPtsList);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_BEGIN_POS, eventContext.mBeginPos);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_END_POS, eventContext.mEndPos);
        LoggerUtils.putToMap((Map) map, "drop_cnt", eventContext.mDropCount);
        LoggerUtils.putToMap(map, "v_dec_fps_list", eventContext.mVideoDecFpsList);
        if (eventContext.mLastRebufT > 0) {
            LoggerUtils.putToMap((Map) map, "last_rebuf_interval", eventContext.mStartT - eventContext.mLastRebufT);
        }
        if (eventContext.mLastSeekT > 0) {
            LoggerUtils.putToMap((Map) map, "last_seek_interval", eventContext.mStartT - eventContext.mLastSeekT);
        }
        LoggerUtils.putToMap((Map) map, "is_abr", eventContext.mIsABR);
        LoggerUtils.putToMap(map, "quality_desc_before", eventContext.mQualityDescBefore);
        LoggerUtils.putToMap(map, "quality_desc_after", eventContext.mQualityDescAfter);
        LoggerUtils.putToMap(map, "pause_time_list", eventContext.mPauseTimeList);
        LoggerUtils.putToMap((Map) map, "bad_interlaced", this.mIsAVBadInterlaced);
        LoggerUtils.putToMap((Map) map, "v_duration", this.mVideoStreamDuration);
        LoggerUtils.putToMap((Map) map, "a_duration", this.mAudioStreamDuration);
        LoggerUtils.putToMap(map, "cpu_rate", (float) eventContext.mCpuRate);
        LoggerUtils.putToMap(map, "cpu_speed", (float) eventContext.mCpuSpeed);
        LoggerUtils.putToMap((Map) map, "power_save_mode", eventContext.mPowerSaveMode);
        LoggerUtils.putToMap(map, "battery_current", eventContext.mCurrent);
        return new JSONObject(map);
    }
}
