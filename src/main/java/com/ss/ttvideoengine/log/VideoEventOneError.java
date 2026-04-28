package com.ss.ttvideoengine.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventOneError {
    private static final String TAG = "VideoEventOneError";
    public static final String monitorName = "videoplayer_oneerror";
    public VideoEventBase mEventBase;
    public int mErrorCode = Integer.MIN_VALUE;
    public int mErrorType = Integer.MIN_VALUE;
    public String mErrorStage = "";
    public String mCDNUrl = "";
    public String mCDNIP = "";
    public int vsc = Integer.MIN_VALUE;
    public String vscMessage = "";
    public int mDisAbleV3Async = 0;
    public int mRetryCount = 0;
    public boolean mFirstFrameShown = false;

    public static class AsyncGetLogDataRunnable implements Runnable {
        private Context rContext;
        private VideoEventOneError rEvent;
        private VideoEventBase rEventBase;
        private Handler rHandler = new Handler(Looper.getMainLooper());

        public AsyncGetLogDataRunnable(Context context, VideoEventOneError videoEventOneError, VideoEventBase videoEventBase) {
            this.rEvent = videoEventOneError;
            this.rEventBase = videoEventBase;
            this.rContext = context;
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
            final JSONObject jsonObject = this.rEvent.toJsonObject();
            Handler handler = this.rHandler;
            if (handler == null || handler.getLooper() == null) {
                VideoEventManager.instance.addEventV2(z3, jsonObject, VideoEventOneError.monitorName);
            } else {
                this.rHandler.post(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventOneError.AsyncGetLogDataRunnable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoEventManager.instance.addEventV2(z3, jsonObject, VideoEventOneError.monitorName);
                    }
                });
            }
        }
    }

    public VideoEventOneError(VideoEventBase videoEventBase) {
        this.mEventBase = videoEventBase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject toJsonObject() {
        HashMap map = new HashMap();
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            LoggerUtils.putToMap(map, "player_sessionid", videoEventBase.mSessionID);
            String str = this.mEventBase.mCurURL;
            if (str == null || str.isEmpty()) {
                LoggerUtils.putToMap(map, "cdn_url", this.mEventBase.mInitialURL);
            } else {
                LoggerUtils.putToMap(map, "cdn_url", this.mEventBase.mCurURL);
            }
            String str2 = this.mEventBase.mCurIP;
            if (str2 == null || str2.isEmpty()) {
                LoggerUtils.putToMap(map, "cdn_ip", this.mEventBase.mInitialIP);
            } else {
                LoggerUtils.putToMap(map, "cdn_ip", this.mEventBase.mCurIP);
            }
            LoggerUtils.putToMap(map, IVideoEventLogger.LOG_CALLBCK_RESOLUTION, this.mEventBase.mCurrentResolution);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SOURCE_TYPE, this.mEventBase.mSourceTypeStr);
            LoggerUtils.putToMap(map, t.f21486c, this.mEventBase.mVid);
            LoggerUtils.putToMap(map, "pv", this.mEventBase.pv);
            LoggerUtils.putToMap(map, t.f21505x, this.mEventBase.f30764pc);
            LoggerUtils.putToMap(map, "sv", this.mEventBase.sv);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_TAG, this.mEventBase.mTag);
            LoggerUtils.putToMap(map, ITTVideoEngineEventSource.KEY_SUBTAG, this.mEventBase.mSubTag);
            LoggerUtils.putToMap(map, TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, this.mEventBase.sdk_version);
            LoggerUtils.putToMap((Map) map, "video_hw", this.mEventBase.mVideoHW);
            LoggerUtils.putToMap(map, "vtype", this.mEventBase.vtype);
            LoggerUtils.putToMap((Map) map, "p2p_cdn_type", this.mEventBase.mP2PCDNType);
            LoggerUtils.putToMap(map, "codec", this.mEventBase.codec_type);
            LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_VIDEO_CODEC_NAME_ID, this.mEventBase.videoCodecNameId);
            LoggerUtils.putToMap((Map) map, ITTVideoEngineEventSource.KEY_AUDIO_CODEC_NAME_ID, this.mEventBase.audioCodecNameId);
            LoggerUtils.putToMap((Map) map, "format_type", this.mEventBase.formatType);
            LoggerUtils.putToMap((Map) map, "drm_type", this.mEventBase.mDrmType);
            LoggerUtils.putToMap(map, "drm_token_url", this.mEventBase.mDrmTokenUrl);
            LoggerUtils.putToMap((Map) map, "cur_req_pos", this.mEventBase.mdlVideoInfo.mdl_cur_req_pos);
            LoggerUtils.putToMap((Map) map, "cur_end_pos", this.mEventBase.mdlVideoInfo.mdl_cur_end_pos);
            LoggerUtils.putToMap((Map) map, "cur_cache_pos", this.mEventBase.mdlVideoInfo.mdl_cur_cache_pos);
            LoggerUtils.putToMap((Map) map, "cache_type", this.mEventBase.mdlVideoInfo.mdl_cache_type);
            LoggerUtils.putToMap(map, "cur_ip", this.mEventBase.mdlVideoInfo.mdl_cur_ip);
            LoggerUtils.putToMap(map, "cur_host", this.mEventBase.mdlVideoInfo.mdl_cur_host);
            LoggerUtils.putToMap((Map) map, "reply_size", this.mEventBase.mdlVideoInfo.mdl_reply_size);
            LoggerUtils.putToMap((Map) map, "down_pos", this.mEventBase.mdlVideoInfo.mdl_down_pos);
            LoggerUtils.putToMap((Map) map, "player_wait_time", this.mEventBase.mdlVideoInfo.mdl_player_wait_time);
            LoggerUtils.putToMap((Map) map, "player_wait_num", this.mEventBase.mdlVideoInfo.mdl_player_wait_num);
            LoggerUtils.putToMap((Map) map, "mdl_stage", this.mEventBase.mdlVideoInfo.mdl_stage);
            LoggerUtils.putToMap((Map) map, "mdl_ec", this.mEventBase.mdlVideoInfo.mdl_error_code);
            LoggerUtils.putToMap((Map) map, "mdl_speed", this.mEventBase.mdlVideoInfo.mdl_speed);
            LoggerUtils.putToMap(map, "mdl_file_key", this.mEventBase.mdlVideoInfo.mdl_file_key);
            LoggerUtils.putToMap((Map) map, "mdl_is_socrf", this.mEventBase.mdlVideoInfo.mdl_is_socrf);
            LoggerUtils.putToMap((Map) map, "mdl_req_num", this.mEventBase.mdlVideoInfo.mdl_req_num);
            LoggerUtils.putToMap((Map) map, "mdl_url_index", this.mEventBase.mdlVideoInfo.mdl_url_index);
            LoggerUtils.putToMap(map, "mdl_re_url", this.mEventBase.mdlVideoInfo.mdl_re_url);
            LoggerUtils.putToMap(map, "net_type", this.mEventBase.mNetworkType);
            LoggerUtils.putToMap((Map) map, "mdl_fs", this.mEventBase.mdlVideoInfo.mdl_fs);
            LoggerUtils.putToMap((Map) map, "req_t", this.mEventBase.mdlVideoInfo.mdl_req_t);
            LoggerUtils.putToMap((Map) map, "end_t", this.mEventBase.mdlVideoInfo.mdl_end_t);
            LoggerUtils.putToMap((Map) map, "dns_t", this.mEventBase.mdlVideoInfo.mdl_dns_t);
            LoggerUtils.putToMap((Map) map, "tcp_con_start_t", this.mEventBase.mdlVideoInfo.mdl_tcp_start_t);
            LoggerUtils.putToMap((Map) map, "tcp_con_t", this.mEventBase.mdlVideoInfo.mdl_tcp_end_t);
            LoggerUtils.putToMap((Map) map, "tcp_first_pack_t", this.mEventBase.mdlVideoInfo.mdl_ttfp);
            LoggerUtils.putToMap((Map) map, "http_first_body_t", this.mEventBase.mdlVideoInfo.mdl_httpfb);
            LoggerUtils.putToMap((Map) map, "http_open_end_t", this.mEventBase.mdlVideoInfo.mdl_http_open_end_t);
            LoggerUtils.putToMap((Map) map, "http_code", this.mEventBase.mdlVideoInfo.mdl_http_code);
            LoggerUtils.putToMap(map, "mdl_extra_info", this.mEventBase.mdlVideoInfo.mdl_extra_info);
            LoggerUtils.putToMap(map, "mdl_version", this.mEventBase.mMdlVersion);
            LoggerUtils.putToMap(map, "mdl_ip_list", this.mEventBase.mdlVideoInfo.mdl_ip_list);
            LoggerUtils.putToMap(map, "mdl_blocked_ips", this.mEventBase.mdlVideoInfo.mdl_blocked_ips);
        }
        LoggerUtils.putToMap((Map) map, "errt", this.mErrorType);
        LoggerUtils.putToMap((Map) map, "errc", this.mErrorCode);
        LoggerUtils.putToMap(map, "es", this.mErrorStage);
        LoggerUtils.putToMap((Map) map, "vsc", this.vsc);
        LoggerUtils.putToMap(map, "vsc_message", this.vscMessage);
        LoggerUtils.putToMap((Map) map, "retry_count", this.mRetryCount);
        return new JSONObject(map);
    }

    public void errorHappened(Error error) {
        this.mErrorCode = error.code;
        this.mErrorType = error.getType();
        sendErrorEvent();
    }

    public void movieShouldRetry(Error error, int i7, int i9) {
        this.mRetryCount++;
    }

    public void reset() {
        this.mRetryCount = 0;
        this.mFirstFrameShown = false;
    }

    public void sendErrorEvent() {
        if (this.mFirstFrameShown) {
            this.mErrorStage = "playing";
        } else {
            this.mErrorStage = "beforePlay";
        }
        if (this.mDisAbleV3Async == 1) {
            TTVideoEngineLog.i(TAG, "report sync");
            VideoEventManager.instance.addEventV2(this.mEventBase.isUploadLogEnabled, toJsonObject(), monitorName);
        } else {
            TTVideoEngineLog.i(TAG, "report async");
            VideoEventBase videoEventBase = this.mEventBase;
            EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(videoEventBase.mContext, this, videoEventBase));
        }
    }

    public void showedFirstFrame() {
        this.mFirstFrameShown = true;
    }

    public void errorHappened(int i7, String str) {
        this.vsc = i7;
        this.vscMessage = str;
        sendErrorEvent();
    }
}
