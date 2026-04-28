package com.bytedance.vcloud.networkpredictor;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface ISpeedPredictor {
    void close();

    float getAverageDownloadSpeed(int i7, int i9, boolean z3);

    Map<String, String> getDownloadSpeed(int i7);

    float getLastPredictConfidence();

    String getMultidimensionalDownloadSpeeds();

    SpeedPredictorResultCollection getMultidimensionalDownloadSpeedsObj();

    String getMultidimensionalPredictSpeeds();

    SpeedPredictorResultCollection getMultidimensionalPredictSpeedsObj();

    float getPredictSpeed();

    float getPredictSpeed(int i7);

    String getVersion();

    void prepare();

    void release();

    void setConfigInfo(Map map);

    void setSpeedQueueSize(int i7);

    void start();

    void update(long j, long j9, long j10);

    void update(ISpeedRecordOld iSpeedRecordOld, Map<String, Integer> map);

    void update(String str, Map<String, Integer> map);
}
