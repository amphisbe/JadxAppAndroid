package com.ss.ttvideoengine.log;

import androidx.annotation.NonNull;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VegaCollector {
    private Map<String, Object> mParamMap = new HashMap();

    @NonNull
    public Map<String, Object> get() {
        return this.mParamMap;
    }

    public void reset() {
        if (this.mParamMap.isEmpty()) {
            return;
        }
        this.mParamMap = new HashMap();
    }

    public void retrieveEventParam(@NonNull VideoEventBase videoEventBase, @NonNull VideoEventOnePlay videoEventOnePlay) {
        HashMap map = new HashMap();
        LoggerUtils.putToMap((Map) map, "setds_t", videoEventOnePlay.setds_t);
        LoggerUtils.putToMap((Map) map, "surface_set_time", videoEventOnePlay.surfaceSetTime);
        LoggerUtils.putToMap((Map) map, IVideoEventLogger.LOG_CALLBACK_PLAY_START_TIME, videoEventOnePlay.ps_t);
        LoggerUtils.putToMap((Map) map, "pt", videoEventOnePlay.pt);
        LoggerUtils.putToMap((Map) map, t.f21502u, videoEventOnePlay.at);
        LoggerUtils.putToMap((Map) map, "prepare_start_time", videoEventOnePlay.prepare_start_time);
        LoggerUtils.putToMap((Map) map, "formater_create_t", videoEventOnePlay.formater_create_t);
        LoggerUtils.putToMap((Map) map, "demuxer_begin_t", videoEventOnePlay.demuxer_begin_t);
        LoggerUtils.putToMap((Map) map, "tran_ct", videoEventOnePlay.tranConnectT);
        LoggerUtils.putToMap((Map) map, "a_tran_ct", videoEventOnePlay.audioTranConnectT);
        LoggerUtils.putToMap((Map) map, "tran_ft", videoEventOnePlay.tranFirstPacketT);
        LoggerUtils.putToMap((Map) map, "a_tran_ft", videoEventOnePlay.audioTranFirstPacketT);
        LoggerUtils.putToMap((Map) map, "avformat_open_t", videoEventOnePlay.avformat_open_t);
        LoggerUtils.putToMap((Map) map, "demuxer_create_t", videoEventOnePlay.demuxer_create_t);
        LoggerUtils.putToMap((Map) map, "dec_create_t", videoEventOnePlay.dec_create_t);
        LoggerUtils.putToMap((Map) map, "outlet_create_t", videoEventOnePlay.outlet_create_t);
        LoggerUtils.putToMap((Map) map, "prepare_end_time", videoEventOnePlay.prepare_end_time);
        LoggerUtils.putToMap((Map) map, "dns_start_t", videoEventOnePlay.dns_start_t);
        LoggerUtils.putToMap((Map) map, "a_dns_start_t", videoEventOnePlay.a_dns_start_t);
        LoggerUtils.putToMap((Map) map, "dns_end_t", videoEventOnePlay.dns_end_t);
        LoggerUtils.putToMap((Map) map, "a_dns_t", videoEventOnePlay.audioDnsT);
        LoggerUtils.putToMap((Map) map, "v_dec_start_t", videoEventOnePlay.v_dec_start_t);
        LoggerUtils.putToMap((Map) map, "a_dec_start_t", videoEventOnePlay.a_dec_start_t);
        LoggerUtils.putToMap((Map) map, "v_dec_opened_t", videoEventOnePlay.v_dec_opened_t);
        LoggerUtils.putToMap((Map) map, "a_dec_opened_t", videoEventOnePlay.a_dec_opened_t);
        LoggerUtils.putToMap((Map) map, "video_device_start_t", videoEventOnePlay.videoDeviceStartTime);
        LoggerUtils.putToMap((Map) map, "video_device_opened_t", videoEventOnePlay.videoDeviceOpenedTime);
        LoggerUtils.putToMap((Map) map, "audio_device_start_t", videoEventOnePlay.audioDeviceStartTime);
        LoggerUtils.putToMap((Map) map, "audio_device_opened_t", videoEventOnePlay.audioDeviceOpenedTime);
        LoggerUtils.putToMap((Map) map, "re_f_videoframet", videoEventOnePlay.receiveFirstVideoFrameT);
        LoggerUtils.putToMap((Map) map, "re_f_audioframet", videoEventOnePlay.receiveFirstAudioFrameT);
        LoggerUtils.putToMap((Map) map, "de_f_videoframet", videoEventOnePlay.decodeFirstVideoFrameT);
        LoggerUtils.putToMap((Map) map, "de_f_audioframet", videoEventOnePlay.decodeFirstAudioFrameT);
        LoggerUtils.putToMap((Map) map, "v_render_f_t", videoEventOnePlay.v_render_f_t);
        LoggerUtils.putToMap((Map) map, "a_render_f_t", videoEventOnePlay.a_render_f_t);
        this.mParamMap.put("req_phase", Integer.valueOf(videoEventOnePlay.leave_reason));
        this.mParamMap.put("req_phase_cost", map);
        this.mParamMap.put("hw", Integer.valueOf(videoEventBase.mVideoHW));
        this.mParamMap.put(ITTVideoEngineEventSource.KEY_HW_USER, Integer.valueOf(videoEventBase.mVideoHWUser));
    }
}
