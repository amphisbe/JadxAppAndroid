package com.ss.ttvideoengine.log;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.effect.ICEffect.ICEffectKeys;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.DeviceMonitorUtils;
import com.ss.ttvideoengine.log.VideoEventBase;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventOneEvent {
    public static final int BUFFERING_TYPE_AUDIO = 1;
    public static final int BUFFERING_TYPE_BOTHS = 3;
    public static final int BUFFERING_TYPE_VIDEO = 2;
    public static final String END_TYPE_EPISODE = "episode";
    public static final String END_TYPE_ERROR = "error";
    public static final String END_TYPE_EXIT = "exit";
    public static final String END_TYPE_SEEK = "seek";
    public static final String END_TYPE_SPEED = "speed";
    public static final String END_TYPE_SWITCH = "switch";
    public static final String END_TYPE_TIMEOUT = "timeout";
    public static final String END_TYPE_WAIT = "wait";
    public static final String EVENT_TYPE_DECODE = "block_decode";
    public static final String EVENT_TYPE_NET = "block_net";
    private static final String TAG = "VideoEventOneEvent";
    public static final String monitorName = "videoplayer_oneevent";
    public VideoEventBase mEventBase;
    public EventContext mEventContext;
    private VideoEventOneOpera mEventOpera;
    private HashMap mLastEventTimeMap;
    public long mAccuCostTime = 0;
    public ArrayList<String> mRebufList = new ArrayList<>();
    public long mFirstFrameTime = -2147483648L;
    public int mIsAVBadInterlaced = 0;

    public static class AsyncGetLogDataRunnable implements Runnable {
        private Context rContext;
        private VideoEventOneEvent rEvent;
        private VideoEventBase rEventBase;
        private EventContext rEventContext;
        private Handler rHandler = new Handler(Looper.getMainLooper());

        public AsyncGetLogDataRunnable(Context context, VideoEventOneEvent videoEventOneEvent, VideoEventBase videoEventBase, EventContext eventContext) {
            this.rEvent = videoEventOneEvent;
            this.rEventBase = videoEventBase;
            this.rContext = context;
            this.rEventContext = eventContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoEventOneEvent videoEventOneEvent = this.rEvent;
            if (videoEventOneEvent == null) {
                return;
            }
            VideoEventBase videoEventBase = this.rEventBase;
            final boolean z3 = videoEventBase != null && videoEventBase.isUploadLogEnabled;
            final JSONObject jsonObject = videoEventOneEvent.toJsonObject(this.rEventContext, videoEventBase);
            Handler handler = this.rHandler;
            if (handler == null || handler.getLooper() == null) {
                VideoEventManager.instance.addEventV2(z3, jsonObject, "videoplayer_oneevent");
                return;
            }
            this.rHandler.post(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventOneEvent.AsyncGetLogDataRunnable.1
                @Override // java.lang.Runnable
                public void run() {
                    VideoEventManager.instance.addEventV2(z3, jsonObject, "videoplayer_oneevent");
                }
            });
            synchronized (this.rEvent.mLastEventTimeMap) {
                this.rEvent.mLastEventTimeMap.remove(this.rEventContext.mEventType);
                HashMap map = this.rEvent.mLastEventTimeMap;
                EventContext eventContext = this.rEventContext;
                map.put(eventContext.mEventType, Long.valueOf(eventContext.mEndT));
            }
        }
    }

    public class EventContext {
        public long mAudioLenAfterMS;
        public long mAudioLenBaseAfterMs;
        public long mAudioLenBaseBeforeMs;
        public long mAudioLenBeforeMS;
        public long mAudioLenDecAfterMs;
        public long mAudioLenDecBeforeMs;
        public long mAudioLenOnlyBefore;
        public int mBufferingType;
        public long mBytesFromMDL;
        public int mConfigBitrateAfter;
        public int mConfigBitrateBefore;
        public long mCostTime;
        public double mCpuRate;
        public double mCpuSpeed;
        public float mCurrent;
        public long mEndT;
        public String mEndType;
        public String mEventType;
        public int mIndex;
        public int mIsABR;
        public long mLastSeekTime;
        public long mPlayerAudioReqOffset;
        public long mPlayerReadState;
        public long mPlayerReqOffset;
        public int mPowerSaveMode;
        public long mPreStartT;
        public String mQualityDescAfter;
        public String mQualityDescBefore;
        public String mResolutionAfter;
        public String mResolutionBefore;
        public int mRetryCount;
        public long mStartT;
        public long mVideoAudioGap;
        public long mVideoLenAfterMS;
        public long mVideoLenBaseAfterMs;
        public long mVideoLenBaseBeforeMs;
        public long mVideoLenBeforeMS;
        public long mVideoLenDecAfterMs;
        public long mVideoLenDecBeforeMs;
        public long mVideoLenOnlyBefore;
        public int mVideoPos;

        private EventContext() {
            this.mEventType = "";
            this.mCostTime = -2147483648L;
            this.mEndType = "";
            this.mPreStartT = -2147483648L;
            this.mBufferingType = -1;
            this.mStartT = -2147483648L;
            this.mEndT = -2147483648L;
            this.mLastSeekTime = -2147483648L;
            this.mVideoPos = Integer.MIN_VALUE;
            this.mRetryCount = 0;
            this.mVideoLenBeforeMS = -1L;
            this.mAudioLenBeforeMS = -1L;
            this.mVideoLenAfterMS = 0L;
            this.mAudioLenAfterMS = 0L;
            this.mBytesFromMDL = 0L;
            this.mIndex = 0;
            this.mVideoLenDecBeforeMs = 0L;
            this.mVideoLenDecAfterMs = 0L;
            this.mAudioLenDecBeforeMs = 0L;
            this.mAudioLenDecAfterMs = 0L;
            this.mVideoLenBaseBeforeMs = 0L;
            this.mVideoLenBaseAfterMs = 0L;
            this.mAudioLenBaseBeforeMs = 0L;
            this.mAudioLenBaseAfterMs = 0L;
            this.mVideoLenOnlyBefore = -2147483648L;
            this.mAudioLenOnlyBefore = -2147483648L;
            this.mPlayerReqOffset = -2147483648L;
            this.mPlayerAudioReqOffset = -2147483648L;
            this.mPlayerReadState = -2147483648L;
            this.mVideoAudioGap = 0L;
            this.mResolutionBefore = "";
            this.mResolutionAfter = "";
            this.mConfigBitrateBefore = Integer.MIN_VALUE;
            this.mConfigBitrateAfter = Integer.MIN_VALUE;
            this.mIsABR = Integer.MIN_VALUE;
            this.mQualityDescBefore = "";
            this.mQualityDescAfter = "";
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

    public VideoEventOneEvent(VideoEventBase videoEventBase, VideoEventOneOpera videoEventOneOpera) {
        this.mLastEventTimeMap = null;
        this.mEventContext = null;
        this.mEventBase = videoEventBase;
        this.mEventOpera = videoEventOneOpera;
        this.mLastEventTimeMap = new HashMap();
        this.mEventContext = new EventContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject toJsonObject(EventContext eventContext, VideoEventBase videoEventBase) {
        HashMap map = new HashMap();
        if (videoEventBase != null) {
            LoggerUtils.putToMap(map, "player_sessionid", videoEventBase.mSessionID);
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
            LoggerUtils.putToMap(map, IVideoEventLogger.LOG_CALLBCK_RESOLUTION, videoEventBase.mCurrentResolution);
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
            LoggerUtils.putToMap((Map) map, "reuse_socket", videoEventBase.mReuseSocket);
            LoggerUtils.putToMap((Map) map, "cur_task_num", videoEventBase.mdl_cur_task_num);
            LoggerUtils.putToMap((Map) map, "mdl_conc_count", videoEventBase.mdl_conc_count);
            LoggerUtils.putToMap((Map) map, "mdl_dns_t", videoEventBase.mdlVideoInfo.mdl_dns_t);
            LoggerUtils.putToMap((Map) map, "mdl_downloading", videoEventBase.mdlVideoInfo.mdl_downloading);
            LoggerUtils.putToMap((Map) map, "mdl_last_read_time", videoEventBase.mdlVideoInfo.mdl_last_read_time);
            LoggerUtils.putToMap((Map) map, "mdl_cdn_type", videoEventBase.mdlVideoInfo.mdl_cdn_type);
            LoggerUtils.putToMap((Map) map, "mdl_mem_buffer_len", videoEventBase.mdlVideoInfo.mdl_mem_buffer_len);
            LoggerUtils.putToMap((Map) map, "mdl_disk_buffer_len", videoEventBase.mdlVideoInfo.mdl_disk_buffer_len);
            LoggerUtils.putToMap((Map) map, "mdl_send_offset", videoEventBase.mdlVideoInfo.mdl_send_offset);
            LoggerUtils.putToMap((Map) map, "mdl_last_req_offset", videoEventBase.mdlVideoInfo.mdl_last_req_offset);
            LoggerUtils.putToMap(map, "mdl_last_ip_list", videoEventBase.mdlVideoInfo.mdl_last_ip_list);
            LoggerUtils.putToMap((Map) map, "cur_req_pos", videoEventBase.mdlVideoInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "cur_end_pos", videoEventBase.mdlVideoInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "cur_cache_pos", videoEventBase.mdlVideoInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "cache_type", videoEventBase.mdlVideoInfo.mdl_cache_type);
            LoggerUtils.putToMap(map, "cur_ip", videoEventBase.mdlVideoInfo.mdl_cur_ip);
            LoggerUtils.putToMap(map, "cur_host", videoEventBase.mdlVideoInfo.mdl_cur_host);
            LoggerUtils.putToMap((Map) map, "reply_size", videoEventBase.mdlVideoInfo.mdl_reply_size);
            LoggerUtils.putToMap((Map) map, "down_pos", videoEventBase.mdlVideoInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "player_wait_time", videoEventBase.mdlVideoInfo.mdl_player_wait_time);
            LoggerUtils.putToMap((Map) map, "player_wait_num", videoEventBase.mdlVideoInfo.mdl_player_wait_num);
            LoggerUtils.putToMap((Map) map, "mdl_stage", videoEventBase.mdlVideoInfo.mdl_stage);
            LoggerUtils.putToMap((Map) map, "mdl_ec", videoEventBase.mdlVideoInfo.mdl_error_code);
            LoggerUtils.putToMap((Map) map, "mdl_speed", videoEventBase.mdlVideoInfo.mdl_speed);
            LoggerUtils.putToMap(map, "mdl_file_key", videoEventBase.mdlVideoInfo.mdl_file_key);
            LoggerUtils.putToMap((Map) map, "mdl_is_socrf", videoEventBase.mdlVideoInfo.mdl_is_socrf);
            LoggerUtils.putToMap((Map) map, "mdl_req_num", videoEventBase.mdlVideoInfo.mdl_req_num);
            LoggerUtils.putToMap((Map) map, "mdl_url_index", videoEventBase.mdlVideoInfo.mdl_url_index);
            LoggerUtils.putToMap(map, "mdl_re_url", videoEventBase.mdlVideoInfo.mdl_re_url);
            LoggerUtils.putToMap((Map) map, "mdl_cur_source", videoEventBase.mdlVideoInfo.mdl_cur_soure);
            LoggerUtils.putToMap(map, "mdl_extra_info", videoEventBase.mdlVideoInfo.mdl_extra_info);
            LoggerUtils.putToMap((Map) map, "mdl_fs", videoEventBase.mdlVideoInfo.mdl_fs);
            LoggerUtils.putToMap((Map) map, "mdl_p2p_sp", videoEventBase.mdlVideoInfo.mdl_pcdn_full_speed);
            LoggerUtils.putToMap((Map) map, "mdl_tbs", videoEventBase.mdlVideoInfo.mdl_tbs);
            LoggerUtils.putToMap((Map) map, "mdl_lbs", videoEventBase.mdlVideoInfo.mdl_lbs);
            LoggerUtils.putToMap(map, "mdl_response_cache", videoEventBase.mdlVideoInfo.mdl_cdn_cache);
            LoggerUtils.putToMap(map, "mdl_response_cinfo", videoEventBase.mdlVideoInfo.mdl_client_info);
            LoggerUtils.putToMap((Map) map, "a_cur_req_pos", videoEventBase.mdlAudioInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "a_cur_end_pos", videoEventBase.mdlAudioInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "a_cur_cache_pos", videoEventBase.mdlAudioInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "a_cache_type", videoEventBase.mdlAudioInfo.mdl_cache_type);
            LoggerUtils.putToMap(map, "a_cur_ip", videoEventBase.mdlAudioInfo.mdl_cur_ip);
            LoggerUtils.putToMap(map, "a_cur_host", videoEventBase.mdlAudioInfo.mdl_cur_host);
            LoggerUtils.putToMap((Map) map, "a_reply_size", videoEventBase.mdlAudioInfo.mdl_reply_size);
            LoggerUtils.putToMap((Map) map, "a_down_pos", videoEventBase.mdlAudioInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "a_player_wait_time", videoEventBase.mdlAudioInfo.mdl_player_wait_time);
            LoggerUtils.putToMap((Map) map, "a_player_wait_num", videoEventBase.mdlAudioInfo.mdl_player_wait_num);
            LoggerUtils.putToMap((Map) map, "a_mdl_stage", videoEventBase.mdlAudioInfo.mdl_stage);
            LoggerUtils.putToMap((Map) map, "a_mdl_ec", videoEventBase.mdlAudioInfo.mdl_error_code);
            LoggerUtils.putToMap((Map) map, "a_mdl_speed", videoEventBase.mdlAudioInfo.mdl_speed);
            LoggerUtils.putToMap(map, "a_mdl_file_key", videoEventBase.mdlAudioInfo.mdl_file_key);
            LoggerUtils.putToMap((Map) map, "a_mdl_is_socrf", videoEventBase.mdlAudioInfo.mdl_is_socrf);
            LoggerUtils.putToMap((Map) map, "a_mdl_req_num", videoEventBase.mdlAudioInfo.mdl_req_num);
            LoggerUtils.putToMap((Map) map, "a_mdl_url_index", videoEventBase.mdlAudioInfo.mdl_url_index);
            LoggerUtils.putToMap(map, "a_mdl_re_url", videoEventBase.mdlAudioInfo.mdl_re_url);
            LoggerUtils.putToMap((Map) map, "a_mdl_cur_source", videoEventBase.mdlAudioInfo.mdl_cur_soure);
            LoggerUtils.putToMap(map, "a_mdl_extra_info", videoEventBase.mdlAudioInfo.mdl_extra_info);
            LoggerUtils.putToMap((Map) map, "a_mdl_fs", videoEventBase.mdlAudioInfo.mdl_fs);
            LoggerUtils.putToMap((Map) map, "a_mdl_p2p_sp", videoEventBase.mdlAudioInfo.mdl_pcdn_full_speed);
            LoggerUtils.putToMap((Map) map, "a_mdl_tbs", videoEventBase.mdlAudioInfo.mdl_tbs);
            LoggerUtils.putToMap((Map) map, "a_mdl_lbs", videoEventBase.mdlAudioInfo.mdl_lbs);
            LoggerUtils.putToMap(map, "a_mdl_response_cache", videoEventBase.mdlAudioInfo.mdl_cdn_cache);
            LoggerUtils.putToMap(map, "a_mdl_response_cinfo", videoEventBase.mdlAudioInfo.mdl_client_info);
            LoggerUtils.putToMap((Map) map, "a_mdl_mem_buffer_len", videoEventBase.mdlAudioInfo.mdl_mem_buffer_len);
            LoggerUtils.putToMap((Map) map, "a_mdl_disk_buffer_len", videoEventBase.mdlAudioInfo.mdl_disk_buffer_len);
            LoggerUtils.putToMap((Map) map, "a_mdl_send_offset", videoEventBase.mdlAudioInfo.mdl_send_offset);
            LoggerUtils.putToMap((Map) map, "a_mdl_last_req_offset", videoEventBase.mdlAudioInfo.mdl_last_req_offset);
            LoggerUtils.putToMap(map, "a_mdl_last_ip_list", videoEventBase.mdlAudioInfo.mdl_last_ip_list);
            LoggerUtils.putToMap((Map) map, "a_mdl_cdn_type", videoEventBase.mdlAudioInfo.mdl_cdn_type);
            LoggerUtils.putToMap((Map) map, "a_mdl_last_read_time", videoEventBase.mdlAudioInfo.mdl_last_read_time);
            LoggerUtils.putToMap((Map) map, "a_mdl_downloading", videoEventBase.mdlAudioInfo.mdl_downloading);
            LoggerUtils.putToMap((Map) map, "a_mdl_dns_t", videoEventBase.mdlAudioInfo.mdl_dns_t);
        }
        LoggerUtils.putToMap(map, ICEffectKeys.KEY_IS_IC_EFFECT_EVENT_TYPE, eventContext.mEventType);
        LoggerUtils.putToMap((Map) map, "cost_time", eventContext.mCostTime);
        LoggerUtils.putToMap(map, "end_type", eventContext.mEndType);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_INDEX, eventContext.mIndex);
        long j = this.mFirstFrameTime;
        long j9 = -1;
        LoggerUtils.putToMap((Map) map, "first_frame_interval", j > 0 ? eventContext.mStartT - j : -1L);
        long j10 = eventContext.mLastSeekTime;
        LoggerUtils.putToMap((Map) map, "last_seek_interval", j10 > 0 ? eventContext.mStartT - j10 : -1L);
        if (this.mLastEventTimeMap.containsKey(eventContext.mEventType)) {
            long jLongValue = ((Long) this.mLastEventTimeMap.get(eventContext.mEventType)).longValue();
            if (jLongValue > 0) {
                j9 = eventContext.mStartT - jLongValue;
            }
        }
        LoggerUtils.putToMap((Map) map, "last_event_interval", j9);
        LoggerUtils.putToMap((Map) map, "last_switch_interval", -1);
        LoggerUtils.putToMap((Map) map, "video_pos", eventContext.mVideoPos);
        LoggerUtils.putToMap((Map) map, "retry_count", eventContext.mRetryCount);
        LoggerUtils.putToMap((Map) map, "read_count_mdl", eventContext.mBytesFromMDL);
        LoggerUtils.putToMap((Map) map, "audio_len_before", eventContext.mAudioLenBeforeMS);
        LoggerUtils.putToMap((Map) map, "video_len_before", eventContext.mVideoLenBeforeMS);
        LoggerUtils.putToMap((Map) map, "audio_len_after", eventContext.mAudioLenAfterMS);
        LoggerUtils.putToMap((Map) map, "video_len_after", eventContext.mVideoLenAfterMS);
        LoggerUtils.putToMap((Map) map, "vlen_dec_before", eventContext.mVideoLenDecBeforeMs);
        LoggerUtils.putToMap((Map) map, "vlen_base_before", eventContext.mVideoLenBaseBeforeMs);
        LoggerUtils.putToMap((Map) map, "alen_dec_before", eventContext.mAudioLenDecBeforeMs);
        LoggerUtils.putToMap((Map) map, "alen_base_before", eventContext.mAudioLenBaseBeforeMs);
        LoggerUtils.putToMap((Map) map, "vlen_dec_after", eventContext.mVideoLenDecAfterMs);
        LoggerUtils.putToMap((Map) map, "vlen_base_after", eventContext.mVideoLenBaseAfterMs);
        LoggerUtils.putToMap((Map) map, "alen_dec_after", eventContext.mAudioLenDecAfterMs);
        LoggerUtils.putToMap((Map) map, "alen_base_after", eventContext.mAudioLenBaseAfterMs);
        LoggerUtils.putToMap((Map) map, "vlen_only_before", eventContext.mVideoLenOnlyBefore);
        LoggerUtils.putToMap((Map) map, "alen_only_before", eventContext.mAudioLenOnlyBefore);
        LoggerUtils.putToMap((Map) map, "player_req_offset", eventContext.mPlayerReqOffset);
        LoggerUtils.putToMap((Map) map, "a_player_req_offset", eventContext.mPlayerAudioReqOffset);
        LoggerUtils.putToMap((Map) map, "player_read_state", eventContext.mPlayerReadState);
        LoggerUtils.putToMap((Map) map, "av_gap", eventContext.mVideoAudioGap);
        LoggerUtils.putToMap((Map) map, "buffer_reason", eventContext.mBufferingType);
        LoggerUtils.putToMap((Map) map, t.f21500s, eventContext.mPreStartT);
        LoggerUtils.putToMap((Map) map, "st", eventContext.mStartT);
        LoggerUtils.putToMap((Map) map, "et", eventContext.mEndT);
        LoggerUtils.putToMap(map, "resolution_before", eventContext.mResolutionBefore);
        LoggerUtils.putToMap(map, "resolution_after", eventContext.mResolutionAfter);
        LoggerUtils.putToMap((Map) map, "bitrate_before", eventContext.mConfigBitrateBefore);
        LoggerUtils.putToMap((Map) map, "bitrate_after", eventContext.mConfigBitrateAfter);
        LoggerUtils.putToMap((Map) map, "is_abr", eventContext.mIsABR);
        LoggerUtils.putToMap(map, "quality_desc_before", eventContext.mQualityDescBefore);
        LoggerUtils.putToMap(map, "quality_desc_after", eventContext.mQualityDescAfter);
        LoggerUtils.putToMap((Map) map, "bad_interlaced", this.mIsAVBadInterlaced);
        LoggerUtils.putToMap(map, "cpu_rate", (float) eventContext.mCpuRate);
        LoggerUtils.putToMap(map, "cpu_speed", (float) eventContext.mCpuSpeed);
        LoggerUtils.putToMap((Map) map, "power_save_mode", eventContext.mPowerSaveMode);
        LoggerUtils.putToMap(map, "battery_current", eventContext.mCurrent);
        LoggerUtils.putToMap((Map) map, TTVideoEngineInterface.PLAY_API_KEY_NETWORKCORE, PortraitNetworkScore.getInstance().getLastPortraitResult());
        LoggerUtils.putToMap(map, "target_bitrate", (float) PortraitNetworkScore.getInstance().getLastTargetBitrate());
        Map<String, Object> mapPopOneEventLog = StrategyHelper.helper().popOneEventLog(videoEventBase.mTraceID);
        if (mapPopOneEventLog != null && !mapPopOneEventLog.isEmpty()) {
            map.putAll(mapPopOneEventLog);
        }
        TTVideoEngineLog.d(TAG, "OneEvent:" + map);
        return new JSONObject(map);
    }

    public void _triggerBufferEndCb() {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase == null || videoEventBase.mDataSource == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("cost_time", Long.valueOf(this.mEventContext.mCostTime));
        map.put("exit_type", this.mEventContext.mEndType);
        JSONObject mDLInfo = this.mEventBase.getMDLInfo();
        if (mDLInfo == null) {
            map.put("cur_url", this.mEventBase.mCurURL);
            map.put("cur_ip", this.mEventBase.mCurIP);
            try {
                map.put("cur_host", Uri.parse(this.mEventBase.mCurURL).getHost());
            } catch (Exception e2) {
                TTVideoEngineLog.i(TAG, "_triggerBufferEndCb:" + e2.toString());
            }
        } else if (!mDLInfo.isNull("video")) {
            try {
                VideoEventBase.MDLTrackInfo mdlTrackInfo = this.mEventBase.getMdlTrackInfo(mDLInfo.getJSONObject("video"));
                map.put("cur_url", mdlTrackInfo.mdl_cur_url);
                map.put("cur_ip", mdlTrackInfo.mdl_cur_ip);
                map.put("cur_host", Uri.parse(mdlTrackInfo.mdl_cur_url).getHost());
            } catch (Exception e10) {
                TTVideoEngineLog.d(e10);
            }
        }
        this.mEventBase.mDataSource.onInfo(1, map);
    }

    public long getLastRebufTime() {
        if (this.mEventContext.mStartT > 0) {
            return 0L;
        }
        synchronized (this.mLastEventTimeMap) {
            try {
                if (!this.mLastEventTimeMap.containsKey(EVENT_TYPE_NET)) {
                    return -1L;
                }
                return ((Long) this.mLastEventTimeMap.get(EVENT_TYPE_NET)).longValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getMovieStalledType() {
        return this.mEventContext.mBufferingType;
    }

    public long getStalledVideoBufferTime() {
        return this.mEventContext.mVideoLenBeforeMS;
    }

    public long getStatlledAudioBufferTime() {
        return this.mEventContext.mAudioLenBeforeMS;
    }

    public void moviePreStalled(int i7) {
        EventLoggerSource eventLoggerSource;
        this.mEventContext.mPreStartT = System.currentTimeMillis();
        this.mEventContext.mBufferingType = i7;
        e.p(i7, "movie stall type:", TAG);
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            videoEventBase.updateMDLInfo();
        }
        VideoEventBase videoEventBase2 = this.mEventBase;
        if (videoEventBase2 == null || (eventLoggerSource = videoEventBase2.mDataSource) == null) {
            return;
        }
        this.mEventContext.mPlayerReqOffset = eventLoggerSource.getLogValueLong(144);
        this.mEventContext.mPlayerAudioReqOffset = this.mEventBase.mDataSource.getLogValueLong(149);
        this.mEventContext.mPlayerReadState = this.mEventBase.mDataSource.getLogValueLong(150);
    }

    public void movieShouldRetry() {
        this.mEventContext.mRetryCount++;
    }

    public void movieStallEnd(String str) {
        EventLoggerSource eventLoggerSource;
        EventContext eventContext = this.mEventContext;
        if (eventContext.mStartT <= 0 || eventContext.mEventType.isEmpty()) {
            TTVideoEngineLog.d(TAG, "movieStallEnd without movieStalled, return.");
            EventContext eventContext2 = this.mEventContext;
            eventContext2.mPreStartT = -2147483648L;
            eventContext2.mBufferingType = -1;
            return;
        }
        this.mEventContext.mEndT = System.currentTimeMillis();
        TTVideoEngineLog.d(TAG, "movieStallEnd");
        EventContext eventContext3 = this.mEventContext;
        long j = eventContext3.mEndT - eventContext3.mStartT;
        eventContext3.mCostTime = j;
        if (j > 0) {
            this.mAccuCostTime += j;
        }
        eventContext3.mEndType = str;
        eventContext3.mLastSeekTime = this.mEventOpera.getLastSeekTime();
        EventContext eventContext4 = this.mEventContext;
        if (eventContext4.mLastSeekTime == 0) {
            eventContext4.mLastSeekTime = eventContext4.mStartT;
        }
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null && (eventLoggerSource = videoEventBase.mDataSource) != null) {
            eventContext4.mResolutionAfter = videoEventBase.mCurrentResolution;
            eventContext4.mConfigBitrateAfter = videoEventBase.mCurrentConfigBitrate;
            eventContext4.mQualityDescAfter = videoEventBase.mCurrentQualityDesc;
            Map<String, Long> mapBytesInfo = eventLoggerSource.bytesInfo();
            if (mapBytesInfo != null) {
                this.mEventContext.mVideoLenAfterMS = TTHelper.safelyUnbox(mapBytesInfo.get("vlen"));
                this.mEventContext.mAudioLenAfterMS = TTHelper.safelyUnbox(mapBytesInfo.get("alen"));
                this.mEventContext.mVideoLenDecAfterMs = TTHelper.safelyUnbox(mapBytesInfo.get("vDecLen"));
                this.mEventContext.mVideoLenBaseAfterMs = TTHelper.safelyUnbox(mapBytesInfo.get("vBaseLen"));
                this.mEventContext.mAudioLenDecAfterMs = TTHelper.safelyUnbox(mapBytesInfo.get("aDecLen"));
                this.mEventContext.mAudioLenBaseAfterMs = TTHelper.safelyUnbox(mapBytesInfo.get("aBaseLen"));
                this.mEventContext.mVideoAudioGap = TTHelper.safelyUnbox(mapBytesInfo.get("avGap"));
            }
        }
        HashMap map = new HashMap();
        map.put("p", Integer.valueOf(this.mEventContext.mVideoPos));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(this.mEventContext.mEndT));
        map.put(t.j, Long.valueOf(this.mEventContext.mCostTime));
        this.mRebufList.add(new JSONObject(map).toString());
        sendOneEvent();
        _triggerBufferEndCb();
        this.mEventContext = new EventContext();
    }

    public void movieStalled(int i7, int i9) {
        int iIsPowerSaveMode;
        Object obj;
        TTVideoEngineLog.d(TAG, "movieStalled");
        this.mEventContext.mStartT = System.currentTimeMillis();
        EventContext eventContext = this.mEventContext;
        eventContext.mVideoPos = i7;
        eventContext.mIndex = i9;
        eventContext.mEventType = EVENT_TYPE_NET;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase == null || videoEventBase.mDataSource == null) {
            return;
        }
        eventContext.mResolutionBefore = videoEventBase.mCurrentResolution;
        eventContext.mConfigBitrateBefore = videoEventBase.mCurrentConfigBitrate;
        eventContext.mQualityDescBefore = videoEventBase.mCurrentQualityDesc;
        Map map = videoEventBase.abrInfo;
        if (map != null && (obj = map.get("abr_used")) != null) {
            this.mEventContext.mIsABR = ((Integer) obj).intValue();
        }
        this.mEventContext.mBytesFromMDL = this.mEventBase.mDataSource.getLogValueLong(56);
        Map<String, Long> playerBufferString = LoggerUtils.parsePlayerBufferString(this.mEventBase.mDataSource.getLogValueStr(55));
        if (playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_LENGTH) != null) {
            this.mEventContext.mVideoLenBeforeMS = playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_LENGTH) != null) {
            this.mEventContext.mAudioLenBeforeMS = playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_DECODER_VIDEO_LENGTH) != null) {
            this.mEventContext.mVideoLenDecBeforeMs = playerBufferString.get(LoggerUtils.KEY_DECODER_VIDEO_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_DECODER_AUDIO_LENGTH) != null) {
            this.mEventContext.mAudioLenDecBeforeMs = playerBufferString.get(LoggerUtils.KEY_DECODER_AUDIO_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_BASE_VIDEO_LENGTH) != null) {
            this.mEventContext.mVideoLenBaseBeforeMs = playerBufferString.get(LoggerUtils.KEY_BASE_VIDEO_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_BASE_AUDIO_LENGTH) != null) {
            this.mEventContext.mAudioLenBaseBeforeMs = playerBufferString.get(LoggerUtils.KEY_BASE_AUDIO_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_ONLY_LENGTH) != null) {
            this.mEventContext.mVideoLenOnlyBefore = playerBufferString.get(LoggerUtils.KEY_FORMAT_VIDEO_ONLY_LENGTH).longValue();
        }
        if (playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_ONLY_LENGTH) != null) {
            this.mEventContext.mAudioLenOnlyBefore = playerBufferString.get(LoggerUtils.KEY_FORMAT_AUDIO_ONLY_LENGTH).longValue();
        }
        this.mEventBase.mNetworkType = VideoEventBase.getNetType();
        VideoEventBase videoEventBase2 = this.mEventBase;
        if (videoEventBase2.mEnablePowerReport) {
            double cPURate = videoEventBase2.getCPURate();
            double cPUSpeed = this.mEventBase.getCPUSpeed();
            if (cPURate <= 0.0d || cPUSpeed <= 0.0d) {
                EngineThreadPool.addExecuteTask(new StatisticDataRunnable(this.mEventContext, this.mEventBase));
            } else {
                EventContext eventContext2 = this.mEventContext;
                eventContext2.mCpuRate = cPURate;
                eventContext2.mCpuSpeed = cPUSpeed;
            }
            this.mEventContext.mCurrent = this.mEventBase.getBatteryCurrent();
        }
        if (TTVideoEngineUtils.isFlagOn(EngineGlobalConfig.getInstance().getEngineOptimizeFlag(), 2L) || (iIsPowerSaveMode = DeviceMonitorUtils.isPowerSaveMode(this.mEventBase.mContext)) < 0) {
            return;
        }
        this.mEventContext.mPowerSaveMode = iIsPowerSaveMode;
    }

    public void onAVBadInterlaced() {
        this.mIsAVBadInterlaced = 1;
    }

    public void reset() {
        synchronized (this.mLastEventTimeMap) {
            this.mLastEventTimeMap = new HashMap();
        }
        this.mAccuCostTime = 0L;
        this.mRebufList = new ArrayList<>();
        this.mFirstFrameTime = -2147483648L;
        this.mIsAVBadInterlaced = 0;
    }

    public void sendOneEvent() {
        this.mEventBase.updateVideoInfo(null);
        TTVideoEngineLog.i(TAG, "report async");
        VideoEventBase videoEventBase = this.mEventBase;
        EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(videoEventBase.mContext, this, videoEventBase, this.mEventContext));
    }

    public void showedFirstFrame() {
        this.mFirstFrameTime = System.currentTimeMillis();
    }

    public void triggerBufferStartCb() {
        String str;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase == null || videoEventBase.mDataSource == null) {
            return;
        }
        HashMap map = new HashMap();
        VideoEventBase videoEventBase2 = this.mEventBase;
        if (videoEventBase2.mEnableMDL > 0) {
            map.put("cur_url", videoEventBase2.mdlVideoInfo.mdl_cur_url);
            map.put("cur_ip", this.mEventBase.mdlVideoInfo.mdl_cur_ip);
            str = this.mEventBase.mdlVideoInfo.mdl_cur_url;
        } else {
            map.put("cur_url", videoEventBase2.mCurURL);
            map.put("cur_ip", this.mEventBase.mCurIP);
            str = this.mEventBase.mCurURL;
        }
        try {
            map.put("cur_host", Uri.parse(str).getHost());
        } catch (Exception e2) {
            TTVideoEngineLog.i(TAG, "triggerBufferStartCb:" + e2.toString());
        }
        this.mEventBase.mDataSource.onInfo(0, map);
    }
}
