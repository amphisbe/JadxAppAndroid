package com.ss.ttvideoengine.log;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.video.bt.component.e;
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
public class VideoEventOneNoRender {
    public static final String END_TYPE_EXIT = "exit";
    public static final String END_TYPE_WAIT = "wait";
    public static final String EVENT_TYPE = "av_norender";
    public static final int NO_RENDER_DURATION_UPLOAD_THRESHOLD = 1000;
    public static final int REASON_PLAYER = 0;
    public static final int REASON_TEXTURE_RENDER_NO_CALLBACK = 1;
    public static final int REASON_TEXTURE_RENDER_NO_DRAW = 2;
    private static final String TAG = "VideoEventOneNoRender";
    public static final int TYPE_AUDIO = 1;
    public static final int TYPE_VIDEO = 0;
    public static final String monitorName = "videoplayer_oneevent";
    private int index;
    private boolean isStarted;
    private ArrayList<String> mAudioHistoryList;
    private VideoEventBase mEventBase;
    private ArrayList<String> mVideoHistoryList;
    public long mFirstFrameTime = -2147483648L;
    public int mIsAVBadInterlaced = 0;
    private EventContext mEventContext = new EventContext();

    public static class AsyncGetLogDataRunnable implements Runnable {
        private final VideoEventOneNoRender event;
        private final VideoEventBase eventBase;
        private final EventContext eventContext;
        private final Handler handler = new Handler(Looper.getMainLooper());

        public AsyncGetLogDataRunnable(VideoEventOneNoRender videoEventOneNoRender, VideoEventBase videoEventBase, EventContext eventContext) {
            this.event = videoEventOneNoRender;
            this.eventBase = videoEventBase;
            this.eventContext = eventContext;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$run$0(boolean z3, JSONObject jSONObject) {
            VideoEventManager.instance.addEventV2(z3, jSONObject, "videoplayer_oneevent");
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoEventOneNoRender videoEventOneNoRender = this.event;
            if (videoEventOneNoRender == null) {
                return;
            }
            VideoEventBase videoEventBase = this.eventBase;
            this.handler.post(new a(videoEventOneNoRender.toJsonObject(videoEventBase, this.eventContext), 1, videoEventBase != null && videoEventBase.isUploadLogEnabled));
        }
    }

    public static class EventContext {
        long audioBaseLengthMs;
        long audioDecoderLengthMs;
        long audioFormatLengthMs;
        long costTime;
        int mBeginPos;
        int mBt;
        double mCpuRate;
        double mCpuSpeed;
        float mCurrent;
        long mDequeueOutputBufferCountInEnd;
        long mDequeueOutputBufferCountInStart;
        int mEnableGloablMuteFeature;
        int mEndPos;
        long mEndT;
        String mEndType;
        int mGlobalMute;
        int mHeadset;
        int mIsABR;
        int mIsBackground;
        int mIsRadioMode;
        long mLastAVSwitchInterval;
        long mLastForebackSwitchInterval;
        long mLastHeadsetSwitchInterval;
        long mLastRebufT;
        long mLastResSwitchInterval;
        long mLastSeekT;
        long mLastSetSurfaceNullInterval;
        int mMcMonitorQueueSizeInEnd;
        int mMcMonitorQueueSizeInStart;
        int mPowerSaveMode;
        String mQualityDescBefore;
        long mQueueInputBufferCountInEnd;
        long mQueueInputBufferCountInStart;
        String mResolutionBefore;
        int mSetValidSurfaceTimeout;
        int noRenderType;
        int reason;
        String stageError;
        long startTime;
        long videoBaseLengthMs;
        long videoDecoderLengthMs;
        long videoFormatLengthMs;

        private EventContext() {
            this.noRenderType = Integer.MIN_VALUE;
            this.reason = Integer.MIN_VALUE;
            this.videoFormatLengthMs = -2147483648L;
            this.audioFormatLengthMs = -2147483648L;
            this.videoDecoderLengthMs = -2147483648L;
            this.audioDecoderLengthMs = -2147483648L;
            this.videoBaseLengthMs = -2147483648L;
            this.audioBaseLengthMs = -2147483648L;
            this.startTime = -2147483648L;
            this.costTime = -2147483648L;
            this.mEndT = -2147483648L;
            this.mResolutionBefore = null;
            this.mLastRebufT = -2147483648L;
            this.mLastSeekT = -2147483648L;
            this.mBeginPos = Integer.MIN_VALUE;
            this.mEndPos = Integer.MIN_VALUE;
            this.mEndType = null;
            this.mIsABR = Integer.MIN_VALUE;
            this.mQualityDescBefore = "";
            this.mIsRadioMode = Integer.MIN_VALUE;
            this.mLastAVSwitchInterval = -2147483648L;
            this.mLastResSwitchInterval = -2147483648L;
            this.mHeadset = Integer.MIN_VALUE;
            this.mBt = Integer.MIN_VALUE;
            this.mLastHeadsetSwitchInterval = -2147483648L;
            this.mIsBackground = Integer.MIN_VALUE;
            this.mLastForebackSwitchInterval = -2147483648L;
            this.mLastSetSurfaceNullInterval = -2147483648L;
            this.mSetValidSurfaceTimeout = Integer.MIN_VALUE;
            this.mEnableGloablMuteFeature = 0;
            this.mGlobalMute = 0;
            this.mCpuRate = 1.401298464324817E-45d;
            this.mCpuSpeed = 1.401298464324817E-45d;
            this.mPowerSaveMode = Integer.MIN_VALUE;
            this.mCurrent = Float.MIN_VALUE;
            this.mQueueInputBufferCountInStart = -2147483648L;
            this.mDequeueOutputBufferCountInStart = -2147483648L;
            this.mMcMonitorQueueSizeInStart = Integer.MIN_VALUE;
            this.mQueueInputBufferCountInEnd = -2147483648L;
            this.mDequeueOutputBufferCountInEnd = -2147483648L;
            this.mMcMonitorQueueSizeInEnd = Integer.MIN_VALUE;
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

    public VideoEventOneNoRender(VideoEventBase videoEventBase) {
        this.mEventBase = videoEventBase;
    }

    private void addToHistory() {
        String strGenerateHistory = generateHistory(this.mEventContext);
        if (TextUtils.isEmpty(strGenerateHistory)) {
            return;
        }
        int i7 = this.mEventContext.noRenderType;
        if (i7 == 0) {
            if (this.mVideoHistoryList == null) {
                this.mVideoHistoryList = new ArrayList<>();
            }
            this.mVideoHistoryList.add(strGenerateHistory);
        } else if (i7 == 1) {
            if (this.mAudioHistoryList == null) {
                this.mAudioHistoryList = new ArrayList<>();
            }
            this.mAudioHistoryList.add(strGenerateHistory);
        }
    }

    private static String generateHistory(@NonNull EventContext eventContext) {
        HashMap map = new HashMap();
        map.put("st", Long.valueOf(eventContext.startTime));
        map.put(t.j, Long.valueOf(eventContext.costTime));
        map.put("reason", Integer.valueOf(eventContext.reason));
        try {
            return new JSONObject(map).toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void maybeSendEvent() {
        if (this.mEventContext.costTime < 1000) {
            TTVideoEngineLog.d(TAG, "duration less than threshold, abort event");
            return;
        }
        this.index++;
        this.mEventBase.updateVideoInfo(null);
        EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(this, this.mEventBase, this.mEventContext));
    }

    public static String parseNoRenderError(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap();
        String[] strArrSplit = str.split(";|=");
        if (strArrSplit == null || strArrSplit.length == 0) {
            return null;
        }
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
        return new JSONObject(map).toString();
    }

    public static int unifyReason(int i7) {
        return i7 != 0 ? 2 : 1;
    }

    public void end(int i7, String str) {
        EventLoggerSource eventLoggerSource;
        if (isStarted()) {
            this.isStarted = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            EventContext eventContext = this.mEventContext;
            long j = eventContext.startTime;
            if (j > 0) {
                eventContext.costTime = jCurrentTimeMillis - j;
            }
            eventContext.mEndType = str;
            eventContext.mEndPos = i7;
            eventContext.mEndT = jCurrentTimeMillis;
            VideoEventBase videoEventBase = this.mEventBase;
            if (videoEventBase != null && (eventLoggerSource = videoEventBase.mDataSource) != null) {
                eventContext.mSetValidSurfaceTimeout = eventLoggerSource.getLogValueInt(113);
                EventContext eventContext2 = this.mEventContext;
                if (eventContext2.noRenderType == 0) {
                    eventContext2.mQueueInputBufferCountInEnd = this.mEventBase.mDataSource.getLogValueLong(152);
                    this.mEventContext.mDequeueOutputBufferCountInEnd = this.mEventBase.mDataSource.getLogValueLong(153);
                    this.mEventContext.mMcMonitorQueueSizeInEnd = this.mEventBase.mDataSource.getLogValueInt(154);
                }
            }
            addToHistory();
            maybeSendEvent();
            this.mEventContext = new EventContext();
        }
    }

    public ArrayList<String> getAudioHistory() {
        return this.mAudioHistoryList;
    }

    public String getRenderStageError() {
        return this.mEventContext.stageError;
    }

    public int getType() {
        return this.mEventContext.noRenderType;
    }

    public ArrayList<String> getVideoHistory() {
        return this.mVideoHistoryList;
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public boolean isType(int i7) {
        return this.mEventContext.noRenderType == i7;
    }

    public void onAVBadInterlaced() {
        this.mIsAVBadInterlaced = 1;
    }

    public void reset() {
        this.mEventContext = new EventContext();
        this.mVideoHistoryList = null;
        this.mAudioHistoryList = null;
        this.isStarted = false;
        this.index = 0;
        this.mFirstFrameTime = -2147483648L;
        this.mIsAVBadInterlaced = 0;
    }

    public void showedFirstFrame() {
        this.mFirstFrameTime = System.currentTimeMillis();
    }

    public void start(int i7, int i9, int i10, long j, long j9, long j10) {
        int iIsPowerSaveMode;
        Object obj;
        EventLoggerSource eventLoggerSource;
        this.isStarted = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        EventContext eventContext = this.mEventContext;
        eventContext.startTime = jCurrentTimeMillis;
        eventContext.noRenderType = i7;
        eventContext.reason = i9;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null && (eventLoggerSource = videoEventBase.mDataSource) != null) {
            Map<String, Long> playerBufferString = LoggerUtils.parsePlayerBufferString(eventLoggerSource.getLogValueStr(55));
            if (playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_LENGTH) != null) {
                this.mEventContext.videoFormatLengthMs = playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_LENGTH).longValue();
            }
            if (playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_LENGTH) != null) {
                this.mEventContext.audioFormatLengthMs = playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_LENGTH).longValue();
            }
            if (playerBufferString.get(LoggerUtils.KEY_DECODER_VIDEO_LENGTH) != null) {
                this.mEventContext.videoDecoderLengthMs = playerBufferString.get(LoggerUtils.KEY_DECODER_VIDEO_LENGTH).longValue();
            }
            if (playerBufferString.get(LoggerUtils.KEY_DECODER_AUDIO_LENGTH) != null) {
                this.mEventContext.audioDecoderLengthMs = playerBufferString.get(LoggerUtils.KEY_DECODER_AUDIO_LENGTH).longValue();
            }
            if (playerBufferString.get(LoggerUtils.KEY_BASE_VIDEO_LENGTH) != null) {
                this.mEventContext.videoBaseLengthMs = playerBufferString.get(LoggerUtils.KEY_BASE_VIDEO_LENGTH).longValue();
            }
            if (playerBufferString.get(LoggerUtils.KEY_BASE_AUDIO_LENGTH) != null) {
                this.mEventContext.audioBaseLengthMs = playerBufferString.get(LoggerUtils.KEY_BASE_AUDIO_LENGTH).longValue();
            }
            String noRenderError = parseNoRenderError(this.mEventBase.mDataSource.getLogValueStr(110));
            if (!TextUtils.isEmpty(noRenderError)) {
                this.mEventContext.stageError = noRenderError;
                e.w(new StringBuilder("stage error: "), this.mEventContext.stageError, TAG);
            }
        }
        EventContext eventContext2 = this.mEventContext;
        eventContext2.mBeginPos = i10;
        if (j == 0) {
            eventContext2.mLastRebufT = eventContext2.startTime;
        } else {
            eventContext2.mLastRebufT = j;
        }
        if (j9 == 0) {
            eventContext2.mLastSeekT = eventContext2.startTime;
        } else {
            eventContext2.mLastSeekT = j9;
        }
        if (j10 > 0) {
            eventContext2.mLastHeadsetSwitchInterval = jCurrentTimeMillis - j10;
        }
        VideoEventBase videoEventBase2 = this.mEventBase;
        if (videoEventBase2 != null) {
            eventContext2.mResolutionBefore = videoEventBase2.mCurrentResolution;
            eventContext2.mQualityDescBefore = videoEventBase2.mCurrentQualityDesc;
            Map map = videoEventBase2.abrInfo;
            if (map != null && (obj = map.get("abr_used")) != null) {
                this.mEventContext.mIsABR = ((Integer) obj).intValue();
            }
            EventLoggerSource eventLoggerSource2 = this.mEventBase.mDataSource;
            if (eventLoggerSource2 != null) {
                this.mEventContext.mIsRadioMode = eventLoggerSource2.getLogValueInt(88);
                this.mEventContext.mHeadset = this.mEventBase.mDataSource.getLogValueInt(89);
                this.mEventContext.mBt = this.mEventBase.mDataSource.getLogValueInt(90);
                this.mEventContext.mIsBackground = this.mEventBase.mDataSource.getLogValueInt(94);
                EventContext eventContext3 = this.mEventContext;
                if (eventContext3.noRenderType == 0) {
                    eventContext3.mQueueInputBufferCountInStart = this.mEventBase.mDataSource.getLogValueLong(152);
                    this.mEventContext.mDequeueOutputBufferCountInStart = this.mEventBase.mDataSource.getLogValueLong(153);
                    this.mEventContext.mMcMonitorQueueSizeInStart = this.mEventBase.mDataSource.getLogValueInt(154);
                }
                long logValueLong = this.mEventBase.mDataSource.getLogValueLong(91);
                if (logValueLong > 0) {
                    this.mEventContext.mLastAVSwitchInterval = jCurrentTimeMillis - logValueLong;
                }
                long logValueLong2 = this.mEventBase.mDataSource.getLogValueLong(92);
                if (logValueLong2 > 0) {
                    this.mEventContext.mLastResSwitchInterval = jCurrentTimeMillis - logValueLong2;
                }
                long logValueLong3 = this.mEventBase.mDataSource.getLogValueLong(95);
                if (logValueLong3 > 0) {
                    this.mEventContext.mLastForebackSwitchInterval = jCurrentTimeMillis - logValueLong3;
                }
                long logValueLong4 = this.mEventBase.mDataSource.getLogValueLong(112);
                if (logValueLong4 > 0) {
                    this.mEventContext.mLastSetSurfaceNullInterval = jCurrentTimeMillis - logValueLong4;
                }
                this.mEventContext.mEnableGloablMuteFeature = this.mEventBase.mDataSource.getLogValueInt(121);
                this.mEventContext.mGlobalMute = this.mEventBase.mDataSource.getLogValueInt(122);
            }
            VideoEventBase videoEventBase3 = this.mEventBase;
            if (videoEventBase3.mEnablePowerReport) {
                double cPURate = videoEventBase3.getCPURate();
                double cPUSpeed = this.mEventBase.getCPUSpeed();
                if (cPURate <= 0.0d || cPUSpeed <= 0.0d) {
                    EngineThreadPool.addExecuteTask(new StatisticDataRunnable(this.mEventContext, this.mEventBase));
                } else {
                    EventContext eventContext4 = this.mEventContext;
                    eventContext4.mCpuRate = cPURate;
                    eventContext4.mCpuSpeed = cPUSpeed;
                }
                this.mEventContext.mCurrent = this.mEventBase.getBatteryCurrent();
            }
            if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 2L) || (iIsPowerSaveMode = DeviceMonitorUtils.isPowerSaveMode(this.mEventBase.mContext)) < 0) {
                return;
            }
            this.mEventContext.mPowerSaveMode = iIsPowerSaveMode;
        }
    }

    public JSONObject toJsonObject(VideoEventBase videoEventBase, EventContext eventContext) {
        HashMap map = new HashMap();
        LoggerUtils.putToMap(map, ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, EVENT_TYPE);
        if (videoEventBase != null) {
            LoggerUtils.putToMap(map, "player_sessionid", videoEventBase.mSessionID);
            LoggerUtils.putToMap(map, TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, videoEventBase.sdk_version);
        }
        LoggerUtils.putToMap(map, "r_stage_errcs", eventContext.stageError);
        LoggerUtils.putToMap((Map) map, "video_len_before", eventContext.videoFormatLengthMs);
        LoggerUtils.putToMap((Map) map, "audio_len_before", eventContext.audioFormatLengthMs);
        LoggerUtils.putToMap((Map) map, "vlen_dec_before", eventContext.videoDecoderLengthMs);
        LoggerUtils.putToMap((Map) map, "alen_dec_before", eventContext.audioDecoderLengthMs);
        LoggerUtils.putToMap((Map) map, "vlen_base_before", eventContext.videoBaseLengthMs);
        LoggerUtils.putToMap((Map) map, "alen_base_before", eventContext.audioBaseLengthMs);
        LoggerUtils.putToMap((Map) map, "cost_time", eventContext.costTime);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_INDEX, this.index);
        LoggerUtils.putToMap((Map) map, "norender_type", eventContext.noRenderType);
        LoggerUtils.putToMap((Map) map, "reason", eventContext.reason);
        if (videoEventBase != null) {
            String str = videoEventBase.mCurURL;
            if (str == null || str.isEmpty()) {
                LoggerUtils.putToMap(map, "cdn_url", videoEventBase.mInitialURL);
            } else {
                LoggerUtils.putToMap(map, "cdn_url", videoEventBase.mCurURL);
            }
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SOURCE_TYPE, videoEventBase.mSourceTypeStr);
            LoggerUtils.putToMap(map, t.f21486c, videoEventBase.mVid);
            LoggerUtils.putToMap(map, "vtype", videoEventBase.vtype);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_TAG, videoEventBase.mTag);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SUBTAG, videoEventBase.mSubTag);
            LoggerUtils.putToMap(map, "codec", videoEventBase.codec_type);
            LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_VIDEO_CODEC_NAME_ID, videoEventBase.videoCodecNameId);
            LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_AUDIO_CODEC_NAME_ID, videoEventBase.audioCodecNameId);
            LoggerUtils.putToMap((Map) map, "format_type", videoEventBase.formatType);
            LoggerUtils.putToMap((Map) map, "drm_type", videoEventBase.mDrmType);
            LoggerUtils.putToMap(map, "play_speed", videoEventBase.mPlaySpeed);
            LoggerUtils.putToMap((Map) map, "enable_mdl", videoEventBase.mEnableMDL);
            LoggerUtils.putToMap((Map) map, "video_hw", videoEventBase.mVideoHW);
            LoggerUtils.putToMap((Map) map, "user_hw", videoEventBase.mVideoHWUser);
        }
        LoggerUtils.putToMap((Map) map, "st", eventContext.startTime);
        LoggerUtils.putToMap((Map) map, "et", eventContext.mEndT);
        LoggerUtils.putToMap(map, "end_type", eventContext.mEndType);
        LoggerUtils.putToMap(map, "resolution_before", eventContext.mResolutionBefore);
        LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_RADIO_MODE, eventContext.mIsRadioMode);
        LoggerUtils.putToMap((Map) map, "setvalidsurface_timeout", eventContext.mSetValidSurfaceTimeout);
        LoggerUtils.putToMap((Map) map, "last_av_switch_interval", eventContext.mLastAVSwitchInterval);
        LoggerUtils.putToMap((Map) map, "last_res_switch_interval", eventContext.mLastResSwitchInterval);
        LoggerUtils.putToMap((Map) map, "headset", eventContext.mHeadset);
        LoggerUtils.putToMap((Map) map, "bt", eventContext.mBt);
        LoggerUtils.putToMap((Map) map, "last_headset_switch_interval", eventContext.mLastHeadsetSwitchInterval);
        LoggerUtils.putToMap((Map) map, "is_background", eventContext.mIsBackground);
        LoggerUtils.putToMap((Map) map, "last_foreback_switch_interval", eventContext.mLastForebackSwitchInterval);
        LoggerUtils.putToMap((Map) map, "last_setsurfacenull_interval", eventContext.mLastSetSurfaceNullInterval);
        long j = this.mFirstFrameTime;
        LoggerUtils.putToMap((Map) map, "first_frame_interval", j > 0 ? eventContext.startTime - j : -1L);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_BEGIN_POS, eventContext.mBeginPos);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_END_POS, eventContext.mEndPos);
        long j9 = eventContext.mLastRebufT;
        if (j9 > 0) {
            LoggerUtils.putToMap((Map) map, "last_rebuf_interval", eventContext.startTime - j9);
        }
        long j10 = eventContext.mLastSeekT;
        if (j10 > 0) {
            LoggerUtils.putToMap((Map) map, "last_seek_interval", eventContext.startTime - j10);
        }
        LoggerUtils.putToMap((Map) map, "is_abr", eventContext.mIsABR);
        LoggerUtils.putToMap(map, "quality_desc_before", eventContext.mQualityDescBefore);
        LoggerUtils.putToMap((Map) map, "bad_interlaced", this.mIsAVBadInterlaced);
        LoggerUtils.putToMap((Map) map, "enable_global_mute_feature", eventContext.mEnableGloablMuteFeature);
        LoggerUtils.putToMap((Map) map, "global_mute", eventContext.mGlobalMute);
        LoggerUtils.putToMap(map, "cpu_rate", (float) eventContext.mCpuRate);
        LoggerUtils.putToMap(map, "cpu_speed", (float) eventContext.mCpuSpeed);
        LoggerUtils.putToMap((Map) map, "power_save_mode", eventContext.mPowerSaveMode);
        LoggerUtils.putToMap(map, "battery_current", eventContext.mCurrent);
        LoggerUtils.putToMap((Map) map, "queue_input_buffer_in_start", eventContext.mQueueInputBufferCountInStart);
        LoggerUtils.putToMap((Map) map, "queue_input_buffer_in_end", eventContext.mQueueInputBufferCountInEnd);
        LoggerUtils.putToMap((Map) map, "dequeue_output_buffer_in_start", eventContext.mDequeueOutputBufferCountInStart);
        LoggerUtils.putToMap((Map) map, "dequeue_output_buffer_in_end", eventContext.mDequeueOutputBufferCountInEnd);
        LoggerUtils.putToMap((Map) map, "mc_monitor_queue_in_start", eventContext.mMcMonitorQueueSizeInStart);
        LoggerUtils.putToMap((Map) map, "mc_monitor_queue_in_end", eventContext.mMcMonitorQueueSizeInEnd);
        return new JSONObject(map);
    }

    public void updateEventBase(VideoEventBase videoEventBase) {
        this.mEventBase = videoEventBase;
    }

    public void updateReason(int i7) {
        EventContext eventContext = this.mEventContext;
        if (eventContext.reason == 0 || i7 != 0) {
            return;
        }
        eventContext.reason = 0;
    }
}
