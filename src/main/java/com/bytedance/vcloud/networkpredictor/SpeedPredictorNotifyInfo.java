package com.bytedance.vcloud.networkpredictor;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedPredictorNotifyInfo {
    public long code;
    public ISpeedRecordOld mSpeedRecord;
    public Map<String, Integer> mStreamIdMediaTypeMap;
    public long parameter;
    public int what;

    public SpeedPredictorNotifyInfo() {
        this.what = -1;
        this.code = -1L;
        this.parameter = -1L;
        this.mSpeedRecord = null;
        this.mStreamIdMediaTypeMap = null;
    }

    public SpeedPredictorNotifyInfo(int i7, ISpeedRecordOld iSpeedRecordOld, HashMap<String, Integer> map) {
        this.what = i7;
        this.code = -1L;
        this.parameter = -1L;
        this.mSpeedRecord = iSpeedRecordOld;
        this.mStreamIdMediaTypeMap = map;
    }
}
