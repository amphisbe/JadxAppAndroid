package com.ss.ttvideoengine.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResult;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResultCollection;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResultItem;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventSampleRecord {
    private static final String TAG = "VideoEventSampleRecord";
    public static final boolean enableBitrateMap = true;
    public static final String monitorName = "videoplayer_sample";
    public VideoEventBase mEventBase;
    private EventContext mEventContext;
    public int mMaxWindowSize = 200;
    public float mSampingRate = 0.0f;
    public boolean mIsStarted = false;
    public int mSampleInterval = Integer.MIN_VALUE;
    private long mLastVideoDownBytes = 0;
    private long mLastAudioDownBytes = 0;
    private long mLastVideoTotalCachedLen = 0;
    private long mLastAudioTotalCachedLen = 0;
    private final ReentrantLock mLock = new ReentrantLock();

    public static class AsyncGetLogDataRunnable implements Runnable {
        private Context rContext;
        private VideoEventSampleRecord rEvent;
        private VideoEventBase rEventBase;
        private EventContext rEventContext;
        private Handler rHandler = new Handler(Looper.getMainLooper());

        public AsyncGetLogDataRunnable(Context context, VideoEventSampleRecord videoEventSampleRecord, VideoEventBase videoEventBase, EventContext eventContext) {
            this.rEvent = videoEventSampleRecord;
            this.rEventBase = videoEventBase;
            this.rContext = context;
            this.rEventContext = eventContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoEventSampleRecord videoEventSampleRecord = this.rEvent;
            if (videoEventSampleRecord == null) {
                return;
            }
            final JSONObject jsonObject = videoEventSampleRecord.toJsonObject(this.rEventContext);
            Handler handler = this.rHandler;
            if (handler == null || handler.getLooper() == null) {
                VideoEventManager.instance.addEventV2(true, jsonObject, VideoEventSampleRecord.monitorName);
            } else {
                this.rHandler.post(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventSampleRecord.AsyncGetLogDataRunnable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoEventManager.instance.addEventV2(true, jsonObject, VideoEventSampleRecord.monitorName);
                    }
                });
            }
        }
    }

    public class EventContext {
        public ArrayList<Integer> audio_biterate_set;
        public ArrayList<Long> audio_downLoad_cost_time_set;
        public ArrayList<Integer> audio_download_bitrate_set;
        public ArrayList<Float> audio_download_size_set;
        public ArrayList<Integer> audio_play_bitrate_set;
        public ArrayList<String> audio_predict_speed_load_type_set;
        public ArrayList<Float> audio_predict_speed_set;
        public ArrayList<String> audio_protocol_set;
        public int audio_sample_count;
        public ArrayList<Integer> audio_sample_interval;
        public ArrayList<String> audio_speed_load_type_set;
        public ArrayList<Float> audio_speed_set;
        public ArrayList<Long> audio_tcpinfo_lastRevDate;
        public ArrayList<Long> audio_tcpinfo_rtt_set;
        public JSONObject bitrate_compress_table;
        public ArrayList<Long> buffer_len_set;
        public int index;
        public int is_abr;
        public int is_multi_dimensions;
        public int is_multi_dimensions_input;
        public long local_time_ms;
        public ArrayList<Integer> play_pos_set;
        public ArrayList<Float> play_speed_set;
        public String player_sessionid;
        public int sample_interval;
        public String url;
        public ArrayList<Integer> video_biterate_set;
        public ArrayList<Long> video_downLoad_cost_time_set;
        public ArrayList<Integer> video_download_bitrate_set;
        public ArrayList<Float> video_download_size_set;
        public String video_id;
        public ArrayList<Integer> video_play_bitrate_set;
        public ArrayList<String> video_predict_speed_load_type_set;
        public ArrayList<Float> video_predict_speed_set;
        public ArrayList<String> video_protocol_set;
        public int video_sample_count;
        public ArrayList<Integer> video_sample_interval;
        public ArrayList<String> video_speed_load_type_set;
        public ArrayList<Float> video_speed_set;
        public ArrayList<Long> video_tcpinfo_lastRevDate;
        public ArrayList<Long> video_tcpinfo_rtt_set;
        public String vtype;

        private EventContext() {
            this.local_time_ms = -2147483648L;
            this.is_abr = -1;
            this.sample_interval = Integer.MIN_VALUE;
            this.video_sample_count = 0;
            this.video_sample_interval = new ArrayList<>();
            this.video_speed_set = new ArrayList<>();
            this.video_speed_load_type_set = new ArrayList<>();
            this.video_predict_speed_set = new ArrayList<>();
            this.video_predict_speed_load_type_set = new ArrayList<>();
            this.video_play_bitrate_set = new ArrayList<>();
            this.video_download_bitrate_set = new ArrayList<>();
            this.video_download_size_set = new ArrayList<>();
            this.video_downLoad_cost_time_set = new ArrayList<>();
            this.video_tcpinfo_rtt_set = new ArrayList<>();
            this.video_tcpinfo_lastRevDate = new ArrayList<>();
            this.video_protocol_set = new ArrayList<>();
            this.audio_sample_count = 0;
            this.audio_sample_interval = new ArrayList<>();
            this.audio_speed_set = new ArrayList<>();
            this.audio_speed_load_type_set = new ArrayList<>();
            this.audio_predict_speed_set = new ArrayList<>();
            this.audio_predict_speed_load_type_set = new ArrayList<>();
            this.audio_play_bitrate_set = new ArrayList<>();
            this.audio_download_bitrate_set = new ArrayList<>();
            this.audio_download_size_set = new ArrayList<>();
            this.audio_downLoad_cost_time_set = new ArrayList<>();
            this.audio_tcpinfo_rtt_set = new ArrayList<>();
            this.audio_tcpinfo_lastRevDate = new ArrayList<>();
            this.audio_protocol_set = new ArrayList<>();
            this.buffer_len_set = new ArrayList<>();
            this.play_speed_set = new ArrayList<>();
            this.play_pos_set = new ArrayList<>();
            this.index = 0;
            this.player_sessionid = "";
            this.video_id = "";
            this.url = "";
            this.video_biterate_set = new ArrayList<>();
            this.audio_biterate_set = new ArrayList<>();
            this.vtype = "";
            this.is_multi_dimensions = -1;
            this.is_multi_dimensions_input = -1;
        }
    }

    public VideoEventSampleRecord(VideoEventBase videoEventBase) {
        this.mEventContext = null;
        this.mEventBase = null;
        this.mEventContext = new EventContext();
        this.mEventBase = videoEventBase;
    }

    private void _addResultItemToPredictorSet(SpeedPredictorResult speedPredictorResult, Integer num) {
        if (speedPredictorResult == null) {
            return;
        }
        for (SpeedPredictorResultItem speedPredictorResultItem : speedPredictorResult.getResultItems()) {
            String strValueOf = String.valueOf(this.mEventBase.speed_predict_type);
            String loadType = speedPredictorResultItem.getLoadType();
            String host = speedPredictorResultItem.getHost();
            String strValueOf2 = String.valueOf(num);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(loadType);
            sb2.append("|");
            sb2.append(host);
            sb2.append("|");
            sb2.append(strValueOf2);
            String strI = e.i(sb2, "|", strValueOf);
            if (speedPredictorResultItem.getTrackType() == 0) {
                this.mEventContext.video_predict_speed_set.add(Float.valueOf(speedPredictorResultItem.getBandwidth()));
                this.mEventContext.video_predict_speed_load_type_set.add(strI);
            } else if (speedPredictorResultItem.getTrackType() == 1) {
                this.mEventContext.audio_predict_speed_set.add(Float.valueOf(speedPredictorResultItem.getBandwidth()));
                this.mEventContext.audio_predict_speed_load_type_set.add(strI);
            }
        }
    }

    private void _addResultItemToSampleSet(SpeedPredictorResult speedPredictorResult, Integer num, long j, Boolean[] boolArr, Boolean[] boolArr2) {
        if (speedPredictorResult == null) {
            return;
        }
        for (SpeedPredictorResultItem speedPredictorResultItem : speedPredictorResult.getResultItems()) {
            String str = speedPredictorResultItem.getLoadType() + "|" + speedPredictorResultItem.getHost() + "|" + String.valueOf(num);
            if (speedPredictorResultItem.getTrackType() == 0) {
                this.mEventContext.video_speed_set.add(Float.valueOf(speedPredictorResultItem.getBandwidth()));
                this.mEventContext.video_speed_load_type_set.add(str);
                if (boolArr[0].booleanValue()) {
                    this.mEventContext.video_sample_interval.add(0);
                } else {
                    this.mEventContext.video_sample_interval.add(Integer.valueOf((int) j));
                    boolArr[0] = Boolean.TRUE;
                }
            } else if (speedPredictorResultItem.getTrackType() == 1) {
                this.mEventContext.audio_speed_set.add(Float.valueOf(speedPredictorResultItem.getBandwidth()));
                this.mEventContext.audio_speed_load_type_set.add(str);
                if (boolArr2[0].booleanValue()) {
                    this.mEventContext.audio_sample_interval.add(0);
                } else {
                    this.mEventContext.audio_sample_interval.add(Integer.valueOf((int) j));
                    boolArr2[0] = Boolean.TRUE;
                }
            }
        }
    }

    private Integer _doBitrateMap(Integer num) {
        Map videoInfo;
        Map map;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase == null || (videoInfo = videoEventBase.getVideoInfo()) == null || (map = (Map) videoInfo.get("bitrateMapTable")) == null) {
            return num;
        }
        if (((Integer) map.get(num)) == null) {
            return -1;
        }
        return (Integer) map.get(num);
    }

    private void _popHead() {
        EventContext eventContext = this.mEventContext;
        int i7 = eventContext.video_sample_count;
        int i9 = this.mMaxWindowSize;
        if (i7 > i9 || eventContext.audio_sample_count > i9) {
            if (!eventContext.play_pos_set.isEmpty()) {
                this.mEventContext.play_pos_set.remove(0);
            }
            if (!this.mEventContext.buffer_len_set.isEmpty()) {
                this.mEventContext.buffer_len_set.remove(0);
            }
            if (!this.mEventContext.play_speed_set.isEmpty()) {
                this.mEventContext.play_speed_set.remove(0);
            }
            if (!this.mEventContext.video_sample_interval.isEmpty()) {
                this.mEventContext.video_sample_interval.remove(0);
            }
            if (!this.mEventContext.video_speed_set.isEmpty()) {
                this.mEventContext.video_speed_set.remove(0);
            }
            if (!this.mEventContext.video_speed_load_type_set.isEmpty()) {
                this.mEventContext.video_speed_load_type_set.remove(0);
            }
            if (!this.mEventContext.video_predict_speed_set.isEmpty()) {
                this.mEventContext.video_predict_speed_set.remove(0);
            }
            if (!this.mEventContext.video_predict_speed_load_type_set.isEmpty()) {
                this.mEventContext.video_predict_speed_load_type_set.remove(0);
            }
            if (!this.mEventContext.video_download_bitrate_set.isEmpty()) {
                this.mEventContext.video_download_bitrate_set.remove(0);
            }
            if (!this.mEventContext.video_play_bitrate_set.isEmpty()) {
                this.mEventContext.video_play_bitrate_set.remove(0);
            }
            if (!this.mEventContext.video_download_size_set.isEmpty()) {
                this.mEventContext.video_download_size_set.remove(0);
            }
            if (!this.mEventContext.video_downLoad_cost_time_set.isEmpty()) {
                this.mEventContext.video_downLoad_cost_time_set.remove(0);
            }
            if (!this.mEventContext.video_tcpinfo_rtt_set.isEmpty()) {
                this.mEventContext.video_tcpinfo_rtt_set.remove(0);
            }
            if (!this.mEventContext.video_tcpinfo_lastRevDate.isEmpty()) {
                this.mEventContext.video_tcpinfo_lastRevDate.remove(0);
            }
            if (!this.mEventContext.video_protocol_set.isEmpty()) {
                this.mEventContext.video_protocol_set.remove(0);
            }
            r0.video_sample_count--;
            if (!this.mEventContext.audio_sample_interval.isEmpty()) {
                this.mEventContext.audio_sample_interval.remove(0);
            }
            if (!this.mEventContext.audio_speed_set.isEmpty()) {
                this.mEventContext.audio_speed_set.remove(0);
            }
            if (!this.mEventContext.audio_speed_load_type_set.isEmpty()) {
                this.mEventContext.audio_speed_load_type_set.remove(0);
            }
            if (!this.mEventContext.audio_predict_speed_set.isEmpty()) {
                this.mEventContext.audio_predict_speed_set.remove(0);
            }
            if (!this.mEventContext.audio_predict_speed_load_type_set.isEmpty()) {
                this.mEventContext.audio_predict_speed_load_type_set.remove(0);
            }
            if (!this.mEventContext.audio_play_bitrate_set.isEmpty()) {
                this.mEventContext.audio_play_bitrate_set.remove(0);
            }
            if (!this.mEventContext.audio_download_bitrate_set.isEmpty()) {
                this.mEventContext.audio_download_bitrate_set.remove(0);
            }
            if (!this.mEventContext.audio_download_size_set.isEmpty()) {
                this.mEventContext.audio_download_size_set.remove(0);
            }
            if (!this.mEventContext.audio_downLoad_cost_time_set.isEmpty()) {
                this.mEventContext.audio_downLoad_cost_time_set.remove(0);
            }
            if (!this.mEventContext.audio_tcpinfo_rtt_set.isEmpty()) {
                this.mEventContext.audio_tcpinfo_rtt_set.remove(0);
            }
            if (!this.mEventContext.audio_tcpinfo_lastRevDate.isEmpty()) {
                this.mEventContext.audio_tcpinfo_lastRevDate.remove(0);
            }
            if (!this.mEventContext.audio_protocol_set.isEmpty()) {
                this.mEventContext.audio_protocol_set.remove(0);
            }
            EventContext eventContext2 = this.mEventContext;
            eventContext2.audio_sample_count--;
        }
    }

    private void _sendEvent(int i7) {
        EventContext eventContext = this.mEventContext;
        if (eventContext.video_sample_count == 0 && eventContext.audio_sample_count == 0 && !checkCurrentPlayBackVideoIsLegal()) {
            return;
        }
        this.mEventContext.local_time_ms = System.currentTimeMillis();
        EventContext eventContext2 = this.mEventContext;
        eventContext2.sample_interval = this.mSampleInterval;
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            eventContext2.is_abr = videoEventBase.is_enable_abr;
            eventContext2.is_multi_dimensions = videoEventBase.is_multi_dimensions;
            eventContext2.is_multi_dimensions_input = videoEventBase.is_multi_dimensionsInput;
            eventContext2.player_sessionid = videoEventBase.mSessionID;
            eventContext2.video_id = videoEventBase.mVid;
            eventContext2.url = videoEventBase.mCurURL;
            eventContext2.vtype = videoEventBase.vtype;
            Map videoInfo = videoEventBase.getVideoInfo();
            if (videoInfo != null && videoInfo.get("bitrateMapTable") != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : ((Map) videoInfo.get("bitrateMapTable")).entrySet()) {
                        jSONObject.put(((Integer) entry.getKey()).toString(), entry.getValue());
                    }
                    this.mEventContext.bitrate_compress_table = jSONObject;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (videoInfo != null && videoInfo.get("video_bitrate") != null) {
                Iterator it = ((ArrayList) videoInfo.get("video_bitrate")).iterator();
                while (it.hasNext()) {
                    this.mEventContext.video_biterate_set.add((Integer) it.next());
                }
            }
            if (videoInfo != null && videoInfo.get("audio_bitrate") != null) {
                Iterator it2 = ((ArrayList) videoInfo.get("audio_bitrate")).iterator();
                while (it2.hasNext()) {
                    this.mEventContext.audio_biterate_set.add((Integer) it2.next());
                }
            }
        }
        VideoEventBase videoEventBase2 = this.mEventBase;
        EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(videoEventBase2.mContext, this, videoEventBase2, this.mEventContext));
        EventContext eventContext3 = new EventContext();
        this.mEventContext = eventContext3;
        if (i7 == 0) {
            eventContext3.index = 1;
        }
    }

    private void _updateEventBaseInfo() {
        VideoEventBase videoEventBase = this.mEventBase;
        if (videoEventBase != null) {
            EventLoggerSource eventLoggerSource = videoEventBase.mDataSource;
            if (eventLoggerSource != null) {
                this.mEventContext.play_pos_set.add(Integer.valueOf(eventLoggerSource.getLogValueInt(67)));
                this.mEventContext.buffer_len_set.add(Long.valueOf(this.mEventBase.mDataSource.getLogValueLong(68)));
                Map videoInfo = this.mEventBase.getVideoInfo();
                if (videoInfo != null) {
                    Map map = (Map) videoInfo.get("bitrate");
                    if (map != null) {
                        Integer num = (Integer) map.get(this.mEventBase.mCurrentResolution);
                        if (num == null || num.intValue() == 0) {
                            this.mEventContext.video_play_bitrate_set.add(-1);
                        } else {
                            this.mEventContext.video_play_bitrate_set.add(_doBitrateMap(num));
                        }
                    }
                    ArrayList arrayList = (ArrayList) videoInfo.get("audio_bitrate");
                    if (arrayList != null && !arrayList.isEmpty()) {
                        if (arrayList.get(0) == null || ((Integer) arrayList.get(0)).intValue() == 0) {
                            this.mEventContext.audio_play_bitrate_set.add(-1);
                        } else {
                            this.mEventContext.audio_play_bitrate_set.add(_doBitrateMap((Integer) arrayList.get(0)));
                        }
                    }
                }
            }
            this.mEventContext.play_speed_set.add(Float.valueOf(this.mEventBase.mPlaySpeed));
        }
    }

    private boolean checkCurrentPlayBackVideoIsLegal() {
        Map videoInfo = this.mEventBase.getVideoInfo();
        if (videoInfo == null) {
            return false;
        }
        Map map = (Map) videoInfo.get("fileKey");
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            for (String str : map.values()) {
                if (str.equals("") || str.equals("0")) {
                    return false;
                }
                arrayList.add(str);
            }
        }
        int i7 = 0;
        while (i7 < arrayList.size()) {
            String str2 = (String) arrayList.get(i7);
            i7++;
            for (int i9 = i7; i9 < arrayList.size(); i9++) {
                if (str2.equals(arrayList.get(i9))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject toJsonObject(EventContext eventContext) {
        HashMap map = new HashMap();
        LoggerUtils.putToMap((Map) map, "local_time_ms", eventContext.local_time_ms);
        LoggerUtils.putToMap((Map) map, "is_abr", eventContext.is_abr);
        LoggerUtils.putToMap(map, "vtype", eventContext.vtype);
        LoggerUtils.putToMap((Map) map, "sample_interval", eventContext.sample_interval);
        LoggerUtils.putToMap((Map) map, "video_sample_count", eventContext.video_sample_count);
        LoggerUtils.putToMap(map, "video_sample_interval", eventContext.video_sample_interval);
        LoggerUtils.putToMap(map, "video_network_speed_sampling_set", eventContext.video_speed_set);
        LoggerUtils.putToMap(map, "video_network_speed_sampling_load_types", eventContext.video_speed_load_type_set);
        LoggerUtils.putToMap(map, "video_network_speed_predict_set", eventContext.video_predict_speed_set);
        LoggerUtils.putToMap(map, "video_network_speed_predict_load_types", eventContext.video_predict_speed_load_type_set);
        LoggerUtils.putToMap(map, "video_play_bitrate_set", eventContext.video_play_bitrate_set);
        LoggerUtils.putToMap(map, "video_download_bitrate_set", eventContext.video_download_bitrate_set);
        LoggerUtils.putToMap(map, "video_download_size_set", eventContext.video_download_size_set);
        LoggerUtils.putToMap(map, "video_download_costtime_set", eventContext.video_downLoad_cost_time_set);
        LoggerUtils.putToMap(map, "video_tcpInfo_rtt_set", eventContext.video_tcpinfo_rtt_set);
        LoggerUtils.putToMap(map, "video_tcpInfo_lastRecvDate", eventContext.video_tcpinfo_lastRevDate);
        LoggerUtils.putToMap(map, "video_mdl_loader_type", eventContext.video_protocol_set);
        LoggerUtils.putToMap((Map) map, "audio_sample_count", eventContext.audio_sample_count);
        LoggerUtils.putToMap(map, "audio_sample_interval", eventContext.audio_sample_interval);
        LoggerUtils.putToMap(map, "audio_network_speed_sampling_set", eventContext.audio_speed_set);
        LoggerUtils.putToMap(map, "audio_network_speed_sampling_load_types", eventContext.audio_speed_load_type_set);
        LoggerUtils.putToMap(map, "audio_network_speed_predict_set", eventContext.audio_predict_speed_set);
        LoggerUtils.putToMap(map, "audio_network_speed_predict_load_types", eventContext.audio_predict_speed_load_type_set);
        LoggerUtils.putToMap(map, "audio_play_bitrate_set", eventContext.audio_play_bitrate_set);
        LoggerUtils.putToMap(map, "audio_download_bitrate_set", eventContext.audio_download_bitrate_set);
        LoggerUtils.putToMap(map, "audio_download_size_set", eventContext.audio_download_size_set);
        LoggerUtils.putToMap(map, "audio_download_costtime_set", eventContext.audio_downLoad_cost_time_set);
        LoggerUtils.putToMap(map, "audio_tcpInfo_rtt_set", eventContext.audio_tcpinfo_rtt_set);
        LoggerUtils.putToMap(map, "audio_tcpInfo_lastRecvDate", eventContext.audio_tcpinfo_lastRevDate);
        LoggerUtils.putToMap(map, "audio_mdl_loader_type", eventContext.audio_protocol_set);
        LoggerUtils.putToMap(map, "buffer_len_set", eventContext.buffer_len_set);
        LoggerUtils.putToMap(map, "play_speed_set", eventContext.play_speed_set);
        LoggerUtils.putToMap(map, "play_pos_set", eventContext.play_pos_set);
        LoggerUtils.putToMap((Map) map, TextureRenderKeys.KEY_IS_INDEX, eventContext.index);
        LoggerUtils.putToMap(map, "player_sessionid", eventContext.player_sessionid);
        LoggerUtils.putToMap(map, "video_id", eventContext.video_id);
        LoggerUtils.putToMap(map, "video_bitrate_set", eventContext.video_biterate_set);
        LoggerUtils.putToMap(map, "audio_bitrate_set", eventContext.audio_biterate_set);
        LoggerUtils.putToMap((Map) map, "is_multi_dimensions", eventContext.is_multi_dimensions);
        LoggerUtils.putToMap((Map) map, "is_multi_dimensions_input", eventContext.is_multi_dimensions_input);
        JSONObject jSONObject = new JSONObject(map);
        try {
            jSONObject.put("bitrate_map_table", eventContext.bitrate_compress_table);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public void addExtraMapInfoForTrackType(Map<String, String> map, int i7) {
        if (map == null || map.size() <= 0 || i7 > 1) {
            return;
        }
        if (i7 == 0) {
            String str = map.get("download_size");
            String str2 = map.get("download_time");
            String str3 = map.get("rtt");
            String str4 = map.get("last_data_recv");
            String str5 = map.get("mdl_loader_type");
            if (str != null) {
                this.mEventContext.video_download_size_set.add(Float.valueOf(Float.parseFloat(str)));
            }
            if (str2 != null) {
                this.mEventContext.video_downLoad_cost_time_set.add(Long.valueOf(Long.parseLong(str2)));
            }
            if (str3 != null) {
                this.mEventContext.video_tcpinfo_rtt_set.add(Long.valueOf(Long.parseLong(str3)));
            }
            if (str4 != null) {
                this.mEventContext.video_tcpinfo_lastRevDate.add(Long.valueOf(Long.parseLong(str4)));
            }
            if (str5 != null) {
                this.mEventContext.video_protocol_set.add(str5);
                return;
            }
            return;
        }
        if (i7 == 1) {
            String str6 = map.get("download_size");
            String str7 = map.get("download_time");
            String str8 = map.get("rtt");
            String str9 = map.get("last_data_recv");
            String str10 = map.get("mdl_loader_type");
            if (str6 != null) {
                this.mEventContext.audio_download_size_set.add(Float.valueOf(Float.parseFloat(str6)));
            }
            if (str7 != null) {
                this.mEventContext.audio_downLoad_cost_time_set.add(Long.valueOf(Long.parseLong(str7)));
            }
            if (str8 != null) {
                this.mEventContext.audio_tcpinfo_rtt_set.add(Long.valueOf(Long.parseLong(str8)));
            }
            if (str9 != null) {
                this.mEventContext.audio_tcpinfo_lastRevDate.add(Long.valueOf(Long.parseLong(str9)));
            }
            if (str10 != null) {
                this.mEventContext.audio_protocol_set.add(str10);
            }
        }
    }

    public void setInterval(int i7) {
        if (i7 > 0) {
            this.mSampleInterval = i7;
        }
    }

    public void setMaxWindowSize(int i7) {
        if (i7 > 0) {
            this.mMaxWindowSize = i7;
        }
    }

    public void setSamplingRate(float f5) {
        this.mSampingRate = f5;
    }

    public void startRecord() {
        if (Math.random() > this.mSampingRate) {
            this.mIsStarted = false;
        } else {
            this.mIsStarted = true;
        }
    }

    public void stopRecord() {
        this.mLock.lock();
        try {
            if (this.mIsStarted) {
                this.mIsStarted = false;
                _sendEvent(1);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void updateNetworkMutiSpeed(SpeedPredictorResultCollection speedPredictorResultCollection, SpeedPredictorResultCollection speedPredictorResultCollection2, long j) {
        Map map;
        if (!this.mIsStarted || this.mEventBase == null || speedPredictorResultCollection == null || speedPredictorResultCollection2 == null) {
            return;
        }
        _updateEventBaseInfo();
        Map videoInfo = this.mEventBase.getVideoInfo();
        if (videoInfo == null || (map = (Map) videoInfo.get("fileKey")) == null || map.isEmpty()) {
            return;
        }
        Boolean bool = Boolean.FALSE;
        Boolean[] boolArr = {bool};
        Boolean[] boolArr2 = {bool};
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getValue();
            for (SpeedPredictorResult speedPredictorResult : speedPredictorResultCollection.getResultCollection()) {
                if (speedPredictorResult.getFileId().equals(str)) {
                    if (!speedPredictorResult.getResultItems().isEmpty()) {
                        if (speedPredictorResult.getResultItems().get(0).getTrackType() == 0) {
                            if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                                this.mEventContext.video_download_bitrate_set.add(-1);
                            } else {
                                this.mEventContext.video_download_bitrate_set.add(_doBitrateMap((Integer) entry.getKey()));
                            }
                        } else if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                            this.mEventContext.audio_download_bitrate_set.add(-1);
                        } else {
                            this.mEventContext.audio_download_bitrate_set.add(_doBitrateMap((Integer) entry.getKey()));
                        }
                    }
                    _addResultItemToSampleSet(speedPredictorResult, (Integer) entry.getKey(), j, boolArr, boolArr2);
                }
            }
            for (SpeedPredictorResult speedPredictorResult2 : speedPredictorResultCollection2.getResultCollection()) {
                if (speedPredictorResult2.getFileId().equals(str)) {
                    _addResultItemToPredictorSet(speedPredictorResult2, (Integer) entry.getKey());
                }
            }
        }
        EventContext eventContext = this.mEventContext;
        int i7 = eventContext.video_sample_count + 1;
        eventContext.video_sample_count = i7;
        int i9 = eventContext.audio_sample_count + 1;
        eventContext.audio_sample_count = i9;
        int i10 = this.mMaxWindowSize;
        if (i7 >= i10 || i9 >= i10) {
            if (eventContext.index == 0) {
                _sendEvent(0);
            } else {
                _popHead();
            }
        }
    }

    public void updateNetworkSpeed(String str, String str2, float f5, float f10, float f11, float f12, long j, Map<String, String> map, Map<String, String> map2) {
        Map videoInfo;
        if (!this.mIsStarted || this.mEventBase == null) {
            return;
        }
        _updateEventBaseInfo();
        String strValueOf = String.valueOf(this.mEventBase.speed_predict_type);
        if (this.mEventBase != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (videoInfo = this.mEventBase.getVideoInfo()) != null && !str.equals(PerfUtils.NATIVE_SECURITY_SESSION_ID) && !str2.equals(PerfUtils.NATIVE_SECURITY_SESSION_ID)) {
            Map map3 = (Map) videoInfo.get("fileKey");
            if (map3 == null) {
                map3 = new HashMap();
            }
            for (Map.Entry entry : map3.entrySet()) {
                if (((String) entry.getValue()).equals(str)) {
                    if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                        this.mEventContext.video_download_bitrate_set.add(-1);
                    } else {
                        this.mEventContext.video_download_bitrate_set.add(_doBitrateMap((Integer) entry.getKey()));
                    }
                    this.mEventContext.video_sample_interval.add(Integer.valueOf((int) j));
                    this.mEventContext.video_speed_set.add(Float.valueOf(f5));
                    this.mEventContext.video_predict_speed_set.add(Float.valueOf(f11));
                    this.mEventContext.video_predict_speed_load_type_set.add(strValueOf);
                    addExtraMapInfoForTrackType(map, 0);
                }
                if (((String) entry.getValue()).equals(str2)) {
                    if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                        this.mEventContext.audio_download_bitrate_set.add(-1);
                    } else {
                        this.mEventContext.audio_download_bitrate_set.add(_doBitrateMap((Integer) entry.getKey()));
                    }
                    this.mEventContext.audio_sample_interval.add(Integer.valueOf((int) j));
                    this.mEventContext.audio_speed_set.add(Float.valueOf(f10));
                    this.mEventContext.audio_predict_speed_set.add(Float.valueOf(f12));
                    this.mEventContext.audio_predict_speed_load_type_set.add(strValueOf);
                    addExtraMapInfoForTrackType(map2, 1);
                }
            }
        }
        EventContext eventContext = this.mEventContext;
        eventContext.video_sample_count++;
        eventContext.audio_sample_count++;
        StringBuilder sb2 = new StringBuilder("brian video count:");
        sb2.append(this.mEventContext.video_sample_count);
        sb2.append(",audio count:");
        e.B(sb2, this.mEventContext.audio_sample_count, TAG);
        EventContext eventContext2 = this.mEventContext;
        int i7 = eventContext2.video_sample_count;
        int i9 = this.mMaxWindowSize;
        if (i7 >= i9 || eventContext2.audio_sample_count >= i9) {
            if (eventContext2.index == 0) {
                _sendEvent(0);
            } else {
                _popHead();
            }
        }
    }
}
