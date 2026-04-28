package com.ss.ttvideoengine;

import android.text.TextUtils;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorRecordOld;
import com.bytedance.vcloud.networkpredictor.SpeedPredictorResultCollection;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public class TTTestSpeedListener implements TestSpeedListener {
    private static final String TAG = "TTVideoEngine";
    private static final int TYPE_AUDIO = 1;
    private static final int TYPE_VIDEO = 0;
    private WeakReference<TTVideoEngine> engineWeakReference;
    private ISpeedPredictor mAbrPredictor;
    private ISpeedPredictor mPredictor;
    public float mAverageDownloadSpeed = 0.0f;
    public float mAveragePredictSpeed = 0.0f;
    public int mSpeedAverageCount = 0;
    private long lastSampleTimestamp = 0;

    public TTTestSpeedListener(TTVideoEngine tTVideoEngine, ISpeedPredictor iSpeedPredictor, ISpeedPredictor iSpeedPredictor2) {
        this.engineWeakReference = new WeakReference<>(tTVideoEngine);
        this.mPredictor = iSpeedPredictor;
        this.mAbrPredictor = iSpeedPredictor2;
    }

    private Map<String, Integer> _getCurrentPlaybackStreamId() {
        IVideoModel iVideoModel;
        List<VideoInfo> videoInfoList;
        TTVideoEngine tTVideoEngine = this.engineWeakReference.get();
        if (tTVideoEngine == null || (iVideoModel = tTVideoEngine.getIVideoModel()) == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (iVideoModel.hasData() && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() > 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                map.put(videoInfo.getValueStr(15), Integer.valueOf(videoInfo.getMediatype()));
            }
        }
        return map;
    }

    private float _getDownSpeed(Map<String, String> map, StringBuffer stringBuffer, Map<String, String> map2) {
        float f5;
        if (map != null && map.size() > 1 && map.get("download_speed") != null) {
            try {
                f5 = Float.parseFloat(map.get("download_speed"));
            } catch (NumberFormatException e2) {
                Locale locale = Locale.US;
                TTVideoEngineLog.e(TAG, "[SPEEDPREDICT] exception " + e2.toString());
                f5 = 0.0f;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !key.equals("stream_id") && !key.equals("download_speed")) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
            String str = map.get("stream_id");
            if (str != null && !str.equals(PerfUtils.NATIVE_SECURITY_SESSION_ID)) {
                stringBuffer.delete(0, stringBuffer.capacity()).append(map.get("stream_id"));
                return f5;
            }
        }
        return 0.0f;
    }

    private long _getIntInfoFromtcpInfoJson(String str, String str2) {
        if (str == null || str.length() <= 0) {
            return -1L;
        }
        try {
            try {
                return Long.parseLong(new JSONObject(str).optJSONObject("tcpInfo").optString(str2));
            } catch (NumberFormatException unused) {
                return 0L;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    private String _getProtocolFromJson(String str) {
        if (str == null || str.length() <= 0) {
            return "unknown";
        }
        try {
            return new JSONObject(str).optString("protocol");
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private long _getTcpInfoRtt(String str) {
        if (str == null || str.length() <= 0) {
            return -1L;
        }
        try {
            try {
                return Long.parseLong(new JSONObject(str).optJSONObject("tcpInfo").optString("tcpRtt"));
            } catch (NumberFormatException unused) {
                return 0L;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    private void _streamInfoMapAppendOtherInfo(Map<String, Integer> map) {
        TTVideoEngine tTVideoEngine = this.engineWeakReference.get();
        if (tTVideoEngine == null || map == null) {
            return;
        }
        long longOption = tTVideoEngine.getLongOption(62);
        long longOption2 = tTVideoEngine.getLongOption(61);
        int intOption = tTVideoEngine.getIntOption(0) * 1000;
        int intOption2 = tTVideoEngine.getIntOption(0) * 1000;
        map.put("playerVideoBufLen", Integer.valueOf((int) longOption));
        map.put("playerAudioBufLen", Integer.valueOf((int) longOption2));
        map.put("playerVideoMaxBufLen", Integer.valueOf(intOption));
        map.put("playerAudioMaxBufLen", Integer.valueOf(intOption2));
    }

    @Override // com.ss.ttvideoengine.TestSpeedListener
    public void onNotify(int i7, long j, long j9, String str, String str2, String str3) {
        TTVideoEngine tTVideoEngine;
        int i9;
        int i10;
        int i11;
        Locale locale = Locale.US;
        StringBuilder sb2 = new StringBuilder("speed notify, what:");
        sb2.append(i7);
        sb2.append(", code:");
        sb2.append(j);
        AbstractC4549a.p(sb2, ", para:", j9, ", inf:");
        sb2.append(str);
        sb2.append(", extraInfoJsonStr:");
        sb2.append(str3);
        TTVideoEngineLog.d(TAG, sb2.toString());
        TTVideoEngine tTVideoEngine2 = this.engineWeakReference.get();
        if (tTVideoEngine2 == null) {
            return;
        }
        if (i7 == 2) {
            IVideoEventLogger logger = tTVideoEngine2.getLogger();
            tTVideoEngine = tTVideoEngine2;
            i9 = 2;
            logger.updateGlobalNetworkSpeed(j, j9, -1);
        } else {
            tTVideoEngine = tTVideoEngine2;
            i9 = 2;
        }
        ISpeedPredictor iSpeedPredictor = this.mAbrPredictor;
        if (iSpeedPredictor != null && i7 == i9) {
            SpeedPredictorRecordOld speedPredictorRecordOld = new SpeedPredictorRecordOld();
            speedPredictorRecordOld.setSteamId(str);
            speedPredictorRecordOld.setBytes(j);
            speedPredictorRecordOld.setTime(j9);
            long j_getTcpInfoRtt = _getTcpInfoRtt(str3);
            long j_getIntInfoFromtcpInfoJson = _getIntInfoFromtcpInfoJson(str3, "tcpLastRecvDate");
            speedPredictorRecordOld.setTcpInfoRtt(j_getTcpInfoRtt);
            speedPredictorRecordOld.setLastRecvDate(j_getIntInfoFromtcpInfoJson);
            speedPredictorRecordOld.setProtocol(_getProtocolFromJson(str3));
            speedPredictorRecordOld.setTrackType(((TextUtils.isEmpty(str2) || !str2.equals("audio")) ? 1 : 0) ^ 1);
            speedPredictorRecordOld.setTimestamp(System.currentTimeMillis());
            if (speedPredictorRecordOld.getTime() != 0) {
                com.mbridge.msdk.video.bt.component.e.s("[ABR]: speedRecord:", new DecimalFormat("#.000000000").format(speedPredictorRecordOld.getBytes() / speedPredictorRecordOld.getTime()), TAG);
            }
            Map<String, Integer> map_getCurrentPlaybackStreamId = _getCurrentPlaybackStreamId();
            _streamInfoMapAppendOtherInfo(map_getCurrentPlaybackStreamId);
            iSpeedPredictor.update(speedPredictorRecordOld, map_getCurrentPlaybackStreamId);
            this.mSpeedAverageCount++;
            Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(0);
            float predictSpeed = iSpeedPredictor.getPredictSpeed(0);
            Map<String, String> downloadSpeed2 = iSpeedPredictor.getDownloadSpeed(1);
            float predictSpeed2 = iSpeedPredictor.getPredictSpeed(1);
            StringBuffer stringBuffer = new StringBuffer(" ");
            StringBuffer stringBuffer2 = new StringBuffer(" ");
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            float f_getDownSpeed = _getDownSpeed(downloadSpeed, stringBuffer, map);
            float f_getDownSpeed2 = _getDownSpeed(downloadSpeed2, stringBuffer2, map2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = this.lastSampleTimestamp;
            long j11 = j10 == 0 ? 0L : jCurrentTimeMillis - j10;
            this.lastSampleTimestamp = jCurrentTimeMillis;
            if (f_getDownSpeed > 0.0f && (i11 = this.mSpeedAverageCount) > 0) {
                float f5 = this.mAverageDownloadSpeed;
                this.mAverageDownloadSpeed = ((f_getDownSpeed - f5) / i11) + f5;
            }
            if (predictSpeed > 0.0f && (i10 = this.mSpeedAverageCount) > 0) {
                float f10 = this.mAveragePredictSpeed;
                this.mAveragePredictSpeed = ((predictSpeed - f10) / i10) + f10;
            }
            tTVideoEngine.getLogger().updateNetworkSpeedPredictorSampleValue(stringBuffer.toString(), stringBuffer2.toString(), f_getDownSpeed, f_getDownSpeed2, predictSpeed, predictSpeed2, j11, map, map2);
            tTVideoEngine.getLogger().setIsMultiDimensionsInput(1);
            tTVideoEngine.getLogger().setIsMultiDimensionsOut(0);
        }
    }

    @Override // com.ss.ttvideoengine.TestSpeedListener
    public void onNotifyGlobalSpeed(long j, long j9, int i7) {
        TTVideoEngine tTVideoEngine = this.engineWeakReference.get();
        if (tTVideoEngine != null) {
            tTVideoEngine.getLogger().updateGlobalNetworkSpeed(j, j9, i7);
        }
    }

    @Override // com.ss.ttvideoengine.TestSpeedListener
    public void onNotify(int i7, String str) {
        int i9;
        int i10;
        Locale locale = Locale.US;
        TTVideoEngineLog.d(TAG, "speed notify, what:" + i7 + ", info:" + str);
        TTVideoEngine tTVideoEngine = this.engineWeakReference.get();
        if (tTVideoEngine == null) {
            return;
        }
        if (i7 == 2) {
            tTVideoEngine.getLogger().updateMultiNetworkSpeed(str);
        }
        ISpeedPredictor iSpeedPredictor = this.mAbrPredictor;
        if (iSpeedPredictor != null && TTVideoEngine.getSpeedPredictorInputType() == 2 && i7 == 2) {
            Map<String, Integer> map_getCurrentPlaybackStreamId = _getCurrentPlaybackStreamId();
            _streamInfoMapAppendOtherInfo(map_getCurrentPlaybackStreamId);
            iSpeedPredictor.update(str, map_getCurrentPlaybackStreamId);
            if (str != null) {
                TTVideoEngineLog.d(TAG, "[ABR]: speedRecordsJson:".concat(str));
            }
            this.mSpeedAverageCount++;
            Map<String, String> downloadSpeed = iSpeedPredictor.getDownloadSpeed(0);
            float predictSpeed = iSpeedPredictor.getPredictSpeed(0);
            Map<String, String> downloadSpeed2 = iSpeedPredictor.getDownloadSpeed(1);
            float predictSpeed2 = iSpeedPredictor.getPredictSpeed(1);
            StringBuffer stringBuffer = new StringBuffer(" ");
            StringBuffer stringBuffer2 = new StringBuffer(" ");
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            float f_getDownSpeed = _getDownSpeed(downloadSpeed, stringBuffer, map);
            float f_getDownSpeed2 = _getDownSpeed(downloadSpeed2, stringBuffer2, map2);
            if (f_getDownSpeed > 0.0f && (i10 = this.mSpeedAverageCount) > 0) {
                float f5 = this.mAverageDownloadSpeed;
                this.mAverageDownloadSpeed = ((f_getDownSpeed - f5) / i10) + f5;
            }
            if (predictSpeed > 0.0f && (i9 = this.mSpeedAverageCount) > 0) {
                float f10 = this.mAveragePredictSpeed;
                this.mAveragePredictSpeed = ((predictSpeed - f10) / i9) + f10;
            }
            SpeedPredictorResultCollection multidimensionalDownloadSpeedsObj = iSpeedPredictor.getMultidimensionalDownloadSpeedsObj();
            SpeedPredictorResultCollection multidimensionalPredictSpeedsObj = iSpeedPredictor.getMultidimensionalPredictSpeedsObj();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.lastSampleTimestamp;
            long j9 = j == 0 ? 0L : jCurrentTimeMillis - j;
            this.lastSampleTimestamp = jCurrentTimeMillis;
            if (tTVideoEngine.getIntOption(525) == 0) {
                TTVideoEngineLog.d(TAG, "[SPEEDPREDICT] use sing predictor data outing");
                tTVideoEngine.getLogger().updateNetworkSpeedPredictorSampleValue(stringBuffer.toString(), stringBuffer2.toString(), f_getDownSpeed, f_getDownSpeed2, predictSpeed, predictSpeed2, j9, map, map2);
                tTVideoEngine.getLogger().setIsMultiDimensionsOut(0);
            } else if (tTVideoEngine.getIntOption(525) == 1) {
                TTVideoEngineLog.d(TAG, "[SPEEDPREDICT] use multi data outing");
                if (multidimensionalPredictSpeedsObj != null && multidimensionalPredictSpeedsObj.getResultCollection() != null && !multidimensionalPredictSpeedsObj.getResultCollection().isEmpty()) {
                    tTVideoEngine.getLogger().updateNetworkSpeedPredictorSampleMutiValue(multidimensionalDownloadSpeedsObj, multidimensionalPredictSpeedsObj, j9);
                }
                tTVideoEngine.getLogger().setIsMultiDimensionsOut(1);
            }
            tTVideoEngine.getLogger().setIsMultiDimensionsInput(2);
        }
    }
}
