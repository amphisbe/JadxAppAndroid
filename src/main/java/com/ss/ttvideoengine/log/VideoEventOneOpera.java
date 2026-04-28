package com.ss.ttvideoengine.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventOneOpera {
    public static final String END_TYPE_EPISODE = "episode";
    public static final String END_TYPE_ERROR = "error";
    public static final String END_TYPE_EXIT = "exit";
    public static final String END_TYPE_SEEK = "seek";
    public static final String END_TYPE_SPEED = "speed";
    public static final String END_TYPE_SWITCH = "switch";
    public static final String END_TYPE_TIMEOUT = "timeout";
    public static final String END_TYPE_WAIT = "wait";
    public static final String OPERA_TYPE_SEEK = "seek";
    public static final String OPERA_TYPE_SWITCH = "switch";
    private static final String TAG = "VideoEventOneOpera";
    public static final String monitorName = "videoplayer_oneopera";
    public VideoEventBase mEventBase;
    private HashMap mLastOperaTimeMap;
    public boolean mReportSeek;
    public long mLastBufferStartT = -2147483648L;
    public long mLastBufferEndT = -2147483648L;
    public int mAccuCostTime = 0;
    public ArrayList<String> mSeekList = new ArrayList<>();
    public OperaContext mOperaContext = new OperaContext();

    public static class AsyncGetLogDataRunnable implements Runnable {
        private Context rContext;
        private VideoEventOneOpera rEvent;
        private VideoEventBase rEventBase;
        private Handler rHandler = new Handler(Looper.getMainLooper());
        private OperaContext rOperaContext;

        public AsyncGetLogDataRunnable(Context context, VideoEventOneOpera videoEventOneOpera, VideoEventBase videoEventBase, OperaContext operaContext) {
            this.rEvent = videoEventOneOpera;
            this.rEventBase = videoEventBase;
            this.rContext = context;
            this.rOperaContext = operaContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.rEvent == null) {
                return;
            }
            VideoEventBase videoEventBase = this.rEventBase;
            if (videoEventBase != null) {
                videoEventBase.updateMDLInfo();
                this.rEventBase.mNetworkType = VideoEventBase.getNetType();
            }
            VideoEventBase videoEventBase2 = this.rEventBase;
            final boolean z3 = videoEventBase2 != null && videoEventBase2.isUploadLogEnabled;
            final JSONObject jsonObject = this.rEvent.toJsonObject(this.rOperaContext, videoEventBase2);
            Handler handler = this.rHandler;
            if (handler == null) {
                VideoEventManager.instance.addEventV2(z3, jsonObject, VideoEventOneOpera.monitorName);
            } else {
                handler.post(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventOneOpera.AsyncGetLogDataRunnable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoEventManager.instance.addEventV2(z3, jsonObject, VideoEventOneOpera.monitorName);
                    }
                });
            }
        }
    }

    public class OperaContext {
        public long mAudioLenAfterMS;
        public long mAudioLenBeforeMS;
        public int mConfigBitrateAfter;
        public int mConfigBitrateBefore;
        public long mCostTime;
        public long mEndT;
        public String mEndType;
        private int mIndex;
        private int mIsSeekInCached;
        public long mLastInterval;
        public int mLoadTypeWhenSeek;
        public String mOperaType;
        public String mResolutionAfter;
        public String mResolutionBefore;
        private int mRetryCount;
        public long mSeekAVFormatSeekTime;
        public long mSeekCompleteTime;
        public long mSeekCoreCompleteTime;
        public long mSeekDecoderFirstAudioFrameTime;
        public long mSeekDecoderFirstAudioPacketTime;
        public long mSeekExeBeginTime;
        public long mSeekLoadingBeginTime;
        public long mSeekLoadingEndTime;
        public long mSeekLooperTime;
        public long mSeekOperateTime;
        public long mSeekReceiveFirstPacketTime;
        public long mSeekRenderFirstFrameTime;
        private long mStartT;
        public String mStateAfter;
        public String mStateBefore;
        public long mVideoLenAfterMS;
        public long mVideoLenBeforeMS;

        private OperaContext() {
            this.mOperaType = "";
            this.mStateBefore = "";
            this.mStateAfter = "";
            this.mCostTime = -2147483648L;
            this.mEndType = "";
            this.mStartT = -2147483648L;
            this.mEndT = -2147483648L;
            this.mRetryCount = 0;
            this.mIsSeekInCached = 0;
            this.mVideoLenAfterMS = 0L;
            this.mAudioLenAfterMS = 0L;
            this.mVideoLenBeforeMS = -2147483648L;
            this.mAudioLenBeforeMS = -2147483648L;
            this.mIndex = 0;
            this.mResolutionBefore = "";
            this.mResolutionAfter = "";
            this.mConfigBitrateBefore = Integer.MIN_VALUE;
            this.mConfigBitrateAfter = Integer.MIN_VALUE;
            this.mLastInterval = -1L;
            this.mLoadTypeWhenSeek = Integer.MIN_VALUE;
            this.mSeekCompleteTime = -2147483648L;
            this.mSeekLoadingBeginTime = -2147483648L;
            this.mSeekLoadingEndTime = -2147483648L;
            this.mSeekLooperTime = -2147483648L;
            this.mSeekOperateTime = -2147483648L;
            this.mSeekExeBeginTime = -2147483648L;
            this.mSeekAVFormatSeekTime = -2147483648L;
            this.mSeekCoreCompleteTime = -2147483648L;
            this.mSeekReceiveFirstPacketTime = -2147483648L;
            this.mSeekDecoderFirstAudioPacketTime = -2147483648L;
            this.mSeekDecoderFirstAudioFrameTime = -2147483648L;
            this.mSeekRenderFirstFrameTime = -2147483648L;
        }

        public static /* synthetic */ int access$108(OperaContext operaContext) {
            int i7 = operaContext.mRetryCount;
            operaContext.mRetryCount = i7 + 1;
            return i7;
        }
    }

    public VideoEventOneOpera(VideoEventBase videoEventBase) {
        this.mLastOperaTimeMap = null;
        this.mEventBase = videoEventBase;
        this.mLastOperaTimeMap = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject toJsonObject(OperaContext operaContext, VideoEventBase videoEventBase) {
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
            LoggerUtils.putToMap((Map) map, "mdl_speed", videoEventBase.mdlVideoInfo.mdl_speed);
            LoggerUtils.putToMap(map, "net_type", videoEventBase.mNetworkType);
            LoggerUtils.putToMap((Map) map, "reuse_socket", videoEventBase.mReuseSocket);
            LoggerUtils.putToMap(map, "mdl_version", videoEventBase.mMdlVersion);
            LoggerUtils.putToMap((Map) map, "enable_mdl", videoEventBase.mEnableMDL);
            LoggerUtils.putToMap((Map) map, "mdl_req_t", videoEventBase.mdlVideoInfo.mdl_req_t);
            LoggerUtils.putToMap((Map) map, "mdl_end_t", videoEventBase.mdlVideoInfo.mdl_end_t);
            LoggerUtils.putToMap((Map) map, "mdl_dns_t", videoEventBase.mdlVideoInfo.mdl_dns_t);
            LoggerUtils.putToMap((Map) map, "mdl_tcp_start_t", videoEventBase.mdlVideoInfo.mdl_tcp_start_t);
            LoggerUtils.putToMap((Map) map, "mdl_tcp_end_t", videoEventBase.mdlVideoInfo.mdl_tcp_end_t);
            LoggerUtils.putToMap((Map) map, "mdl_ttfp", videoEventBase.mdlVideoInfo.mdl_ttfp);
            LoggerUtils.putToMap((Map) map, "mdl_httpfb", videoEventBase.mdlVideoInfo.mdl_httpfb);
            LoggerUtils.putToMap(map, "mdl_cur_ip", videoEventBase.mdlVideoInfo.mdl_cur_ip);
            LoggerUtils.putToMap((Map) map, "mdl_cur_req_pos", videoEventBase.mdlVideoInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "mdl_cur_end_pos", videoEventBase.mdlVideoInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "mdl_cur_cache_pos", videoEventBase.mdlVideoInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "mdl_cache_type", videoEventBase.mdlVideoInfo.mdl_cache_type);
            LoggerUtils.putToMap((Map) map, "mdl_reply_size", videoEventBase.mdlVideoInfo.mdl_reply_size);
            LoggerUtils.putToMap((Map) map, "mdl_down_pos", videoEventBase.mdlVideoInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "mdl_error_code", videoEventBase.mdlVideoInfo.mdl_error_code);
            LoggerUtils.putToMap((Map) map, "mdl_http_code", videoEventBase.mdlVideoInfo.mdl_http_code);
            LoggerUtils.putToMap(map, "mdl_ip_list", videoEventBase.mdlVideoInfo.mdl_ip_list);
            LoggerUtils.putToMap(map, "mdl_blocked_ips", videoEventBase.mdlVideoInfo.mdl_blocked_ips);
            LoggerUtils.putToMap((Map) map, "a_mdl_req_t", videoEventBase.mdlAudioInfo.mdl_req_t);
            LoggerUtils.putToMap((Map) map, "a_mdl_end_t", videoEventBase.mdlAudioInfo.mdl_end_t);
            LoggerUtils.putToMap((Map) map, "a_mdl_dns_t", videoEventBase.mdlAudioInfo.mdl_dns_t);
            LoggerUtils.putToMap((Map) map, "a_mdl_tcp_start_t", videoEventBase.mdlAudioInfo.mdl_tcp_start_t);
            LoggerUtils.putToMap((Map) map, "a_mdl_tcp_end_t", videoEventBase.mdlAudioInfo.mdl_tcp_end_t);
            LoggerUtils.putToMap((Map) map, "a_mdl_ttfp", videoEventBase.mdlAudioInfo.mdl_ttfp);
            LoggerUtils.putToMap((Map) map, "a_mdl_httpfb", videoEventBase.mdlAudioInfo.mdl_httpfb);
            LoggerUtils.putToMap(map, "a_mdl_cur_ip", videoEventBase.mdlAudioInfo.mdl_cur_ip);
            LoggerUtils.putToMap((Map) map, "a_mdl_cur_req_pos", videoEventBase.mdlAudioInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "a_mdl_cur_end_pos", videoEventBase.mdlAudioInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "a_mdl_cur_cache_pos", videoEventBase.mdlAudioInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "a_mdl_cache_type", videoEventBase.mdlAudioInfo.mdl_cache_type);
            LoggerUtils.putToMap((Map) map, "a_mdl_reply_size", videoEventBase.mdlAudioInfo.mdl_reply_size);
            LoggerUtils.putToMap((Map) map, "a_mdl_down_pos", videoEventBase.mdlAudioInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "a_mdl_error_code", videoEventBase.mdlAudioInfo.mdl_error_code);
            LoggerUtils.putToMap((Map) map, "a_mdl_http_code", videoEventBase.mdlAudioInfo.mdl_http_code);
            LoggerUtils.putToMap(map, "a_mdl_ip_list", videoEventBase.mdlAudioInfo.mdl_ip_list);
            LoggerUtils.putToMap(map, "a_mdl_blocked_ips", videoEventBase.mdlAudioInfo.mdl_blocked_ips);
        }
        LoggerUtils.putToMap(map, "opera_type", operaContext.mOperaType);
        LoggerUtils.putToMap(map, "state_before", operaContext.mStateBefore);
        LoggerUtils.putToMap(map, "state_after", operaContext.mStateAfter);
        LoggerUtils.putToMap((Map) map, "cost_time", operaContext.mCostTime);
        LoggerUtils.putToMap(map, "end_type", operaContext.mEndType);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_INDEX, operaContext.mIndex);
        LoggerUtils.putToMap((Map) map, "last_interval", operaContext.mLastInterval);
        LoggerUtils.putToMap((Map) map, "retry_count", operaContext.mRetryCount);
        LoggerUtils.putToMap((Map) map, "is_seek_in_buffer", operaContext.mIsSeekInCached);
        LoggerUtils.putToMap((Map) map, "video_len_after", operaContext.mVideoLenAfterMS);
        LoggerUtils.putToMap((Map) map, "audio_len_after", operaContext.mAudioLenAfterMS);
        LoggerUtils.putToMap((Map) map, "video_len_before", operaContext.mVideoLenBeforeMS);
        LoggerUtils.putToMap((Map) map, "audio_len_before", operaContext.mAudioLenBeforeMS);
        LoggerUtils.putToMap((Map) map, "loadtype_when_seek", operaContext.mLoadTypeWhenSeek);
        LoggerUtils.putToMap((Map) map, "st", operaContext.mStartT);
        LoggerUtils.putToMap((Map) map, "et", operaContext.mEndT);
        LoggerUtils.putToMap(map, "resolution_before", operaContext.mResolutionBefore);
        LoggerUtils.putToMap(map, "resolution_after", operaContext.mResolutionAfter);
        LoggerUtils.putToMap((Map) map, "bitrate_before", operaContext.mConfigBitrateBefore);
        LoggerUtils.putToMap((Map) map, "bitrate_after", operaContext.mConfigBitrateAfter);
        LoggerUtils.putToMap((Map) map, "s_looper_t", operaContext.mSeekLooperTime);
        LoggerUtils.putToMap((Map) map, "s_operate_t", operaContext.mSeekOperateTime);
        LoggerUtils.putToMap((Map) map, "s_exe_begin_t", operaContext.mSeekExeBeginTime);
        LoggerUtils.putToMap((Map) map, "s_avformat_seek_t", operaContext.mSeekAVFormatSeekTime);
        LoggerUtils.putToMap((Map) map, "s_c_complete_t", operaContext.mSeekCoreCompleteTime);
        LoggerUtils.putToMap((Map) map, "s_complete_t", operaContext.mSeekCompleteTime);
        LoggerUtils.putToMap((Map) map, "s_re_f_packet_t", operaContext.mSeekReceiveFirstPacketTime);
        LoggerUtils.putToMap((Map) map, "s_de_f_audiopacket_t", operaContext.mSeekDecoderFirstAudioPacketTime);
        LoggerUtils.putToMap((Map) map, "s_de_f_audioframe_t", operaContext.mSeekDecoderFirstAudioFrameTime);
        LoggerUtils.putToMap((Map) map, "s_loading_begin_t", operaContext.mSeekLoadingBeginTime);
        LoggerUtils.putToMap((Map) map, "s_loading_end_t", operaContext.mSeekLoadingEndTime);
        LoggerUtils.putToMap((Map) map, "s_render_f_t", operaContext.mSeekRenderFirstFrameTime);
        LoggerUtils.putToMap((Map) map, "last_buf_start_t", this.mLastBufferStartT);
        LoggerUtils.putToMap((Map) map, "last_buf_end_t", this.mLastBufferEndT);
        return new JSONObject(map);
    }

    public void beginSeek(int i7, int i9, int i10) {
        TTVideoEngineLog.d(TAG, "brian beginSeek from " + i7 + " to " + i9);
        this.mOperaContext.mStartT = System.currentTimeMillis();
        OperaContext operaContext = this.mOperaContext;
        operaContext.mOperaType = "seek";
        operaContext.mStateBefore = Integer.toString(i7);
        this.mOperaContext.mStateAfter = Integer.toString(i9);
        OperaContext operaContext2 = this.mOperaContext;
        operaContext2.mCostTime = 0L;
        operaContext2.mIndex = i10;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            OperaContext operaContext3 = this.mOperaContext;
            operaContext3.mResolutionBefore = videoEventBase.mCurrentResolution;
            operaContext3.mConfigBitrateBefore = videoEventBase.mCurrentConfigBitrate;
            EventLoggerSource eventLoggerSource = videoEventBase.mDataSource;
            if (eventLoggerSource != null) {
                operaContext3.mVideoLenBeforeMS = eventLoggerSource.getLogValueLong(105);
                this.mOperaContext.mAudioLenBeforeMS = this.mEventBase.mDataSource.getLogValueLong(104);
            }
        }
    }

    public void endSeek(String str, int i7) {
        EventLoggerSource eventLoggerSource;
        if (this.mOperaContext.mStartT <= 0 || this.mOperaContext.mOperaType.isEmpty()) {
            TTVideoEngineLog.d(TAG, "endSeek without beginSeek, return.");
            return;
        }
        TTVideoEngineLog.d(TAG, "endSeek, from " + this.mOperaContext.mStateBefore + " to " + this.mOperaContext.mStateAfter);
        long jCurrentTimeMillis = System.currentTimeMillis();
        OperaContext operaContext = this.mOperaContext;
        operaContext.mEndT = jCurrentTimeMillis;
        operaContext.mCostTime = jCurrentTimeMillis - operaContext.mStartT;
        OperaContext operaContext2 = this.mOperaContext;
        long j = operaContext2.mCostTime;
        if (j > 0) {
            this.mAccuCostTime = (int) (((long) this.mAccuCostTime) + j);
        }
        operaContext2.mEndType = str;
        operaContext2.mIsSeekInCached = i7;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null && (eventLoggerSource = videoEventBase.mDataSource) != null) {
            Map<String, Long> playerStringToMap = LoggerUtils.parsePlayerStringToMap(eventLoggerSource.getLogValueStr(151), ";|=");
            if (playerStringToMap.get("s_looper_t") != null) {
                this.mOperaContext.mSeekLooperTime = playerStringToMap.get("s_looper_t").longValue();
            }
            if (playerStringToMap.get("s_operate_t") != null) {
                this.mOperaContext.mSeekOperateTime = playerStringToMap.get("s_operate_t").longValue();
            }
            if (playerStringToMap.get("s_exe_begin_t") != null) {
                this.mOperaContext.mSeekExeBeginTime = playerStringToMap.get("s_exe_begin_t").longValue();
            }
            if (playerStringToMap.get("s_avformat_seek_t") != null) {
                this.mOperaContext.mSeekAVFormatSeekTime = playerStringToMap.get("s_avformat_seek_t").longValue();
            }
            if (playerStringToMap.get("s_c_complete_t") != null) {
                this.mOperaContext.mSeekCoreCompleteTime = playerStringToMap.get("s_c_complete_t").longValue();
            }
            if (playerStringToMap.get("s_re_f_packet_t") != null) {
                this.mOperaContext.mSeekReceiveFirstPacketTime = playerStringToMap.get("s_re_f_packet_t").longValue();
            }
            if (playerStringToMap.get("s_de_f_audiopacket_t") != null) {
                this.mOperaContext.mSeekDecoderFirstAudioPacketTime = playerStringToMap.get("s_de_f_audiopacket_t").longValue();
            }
            if (playerStringToMap.get("s_de_f_audioframe_t") != null) {
                this.mOperaContext.mSeekDecoderFirstAudioFrameTime = playerStringToMap.get("s_de_f_audioframe_t").longValue();
            }
            if (playerStringToMap.get("s_render_f_t") != null) {
                this.mOperaContext.mSeekRenderFirstFrameTime = playerStringToMap.get("s_render_f_t").longValue();
            }
            OperaContext operaContext3 = this.mOperaContext;
            VideoEventBase videoEventBase2 = this.mEventBase;
            operaContext3.mResolutionAfter = videoEventBase2.mCurrentResolution;
            operaContext3.mConfigBitrateAfter = videoEventBase2.mCurrentConfigBitrate;
            Map<String, Long> mapBytesInfo = videoEventBase2.mDataSource.bytesInfo();
            if (mapBytesInfo != null) {
                this.mOperaContext.mVideoLenAfterMS = ((Long) TTHelper.nonNullElse(mapBytesInfo.get("vlen"), Long.valueOf(this.mOperaContext.mVideoLenAfterMS))).longValue();
                this.mOperaContext.mAudioLenAfterMS = ((Long) TTHelper.nonNullElse(mapBytesInfo.get("alen"), Long.valueOf(this.mOperaContext.mAudioLenAfterMS))).longValue();
            }
        }
        HashMap map = new HashMap();
        map.put("fr", this.mOperaContext.mStateBefore);
        map.put("to", this.mOperaContext.mStateAfter);
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(this.mOperaContext.mEndT));
        map.put(t.j, Long.valueOf(this.mOperaContext.mCostTime));
        this.mSeekList.add(new JSONObject(map).toString());
        sendOperaEvent();
        this.mOperaContext = new OperaContext();
    }

    public long getLastSeekTime() {
        if (this.mOperaContext.mStartT > 0) {
            return 0L;
        }
        synchronized (this.mLastOperaTimeMap) {
            try {
                if (!this.mLastOperaTimeMap.containsKey("seek")) {
                    return -1L;
                }
                return ((Long) this.mLastOperaTimeMap.get("seek")).longValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void movieShouldRetry() {
        OperaContext.access$108(this.mOperaContext);
    }

    public void reset() {
        synchronized (this.mLastOperaTimeMap) {
            this.mLastOperaTimeMap = new HashMap();
        }
        this.mAccuCostTime = 0;
        this.mSeekList = new ArrayList<>();
    }

    public void sendOperaEvent() {
        this.mEventBase.updateVideoInfo(null);
        synchronized (this.mLastOperaTimeMap) {
            try {
                if (this.mLastOperaTimeMap.containsKey(this.mOperaContext.mOperaType)) {
                    long jLongValue = ((Long) this.mLastOperaTimeMap.get(this.mOperaContext.mOperaType)).longValue();
                    if (jLongValue > 0) {
                        OperaContext operaContext = this.mOperaContext;
                        operaContext.mLastInterval = operaContext.mStartT - jLongValue;
                    }
                }
                this.mLastOperaTimeMap.remove(this.mOperaContext.mOperaType);
                HashMap map = this.mLastOperaTimeMap;
                OperaContext operaContext2 = this.mOperaContext;
                map.put(operaContext2.mOperaType, Long.valueOf(operaContext2.mEndT));
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mLastBufferStartT = -2147483648L;
        this.mLastBufferEndT = -2147483648L;
        if (this.mReportSeek) {
            TTVideoEngineLog.i(TAG, "report async");
            VideoEventBase videoEventBase = this.mEventBase;
            EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(videoEventBase.mContext, this, videoEventBase, this.mOperaContext));
        }
    }

    public void setLoadTypeWhenSeek(int i7) {
        OperaContext operaContext = this.mOperaContext;
        if (operaContext != null) {
            operaContext.mLoadTypeWhenSeek = i7;
        }
    }

    public void setSeekCompleteTime(long j) {
        OperaContext operaContext = this.mOperaContext;
        if (operaContext != null) {
            operaContext.mSeekCompleteTime = j;
        }
    }

    public void setSeekLoadingBeginTime(long j) {
        OperaContext operaContext = this.mOperaContext;
        if (operaContext != null) {
            operaContext.mSeekLoadingBeginTime = j;
        }
    }

    public void setSeekLoadingEndTime(long j) {
        OperaContext operaContext = this.mOperaContext;
        if (operaContext != null) {
            operaContext.mSeekLoadingEndTime = j;
        }
    }
}
