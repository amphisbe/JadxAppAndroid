package com.ss.ttvideoengine.playermetrcis;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class BatteryMetricsInfo implements IMetricsInfo {
    public int mBatteryUsage = 0;
    public int mLastThermalState = 0;
    public int mLastBatteryLevel = 0;
    public int mCurrentBatteryUse = 0;
    public boolean mLowPowerMode = false;
    public int mPowerState = 0;
    public long mStartPowerTime = 0;
    public long mTotalPowerTime = 0;
    public long mStartCriticalTime = 0;
    public long mTotalCriticalTime = 0;
    public long mStartEmergencyTime = 0;
    public long mTotalEmergencyTime = 0;

    public long getCurCriticalTime() {
        if (this.mStartCriticalTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mTotalCriticalTime = (jCurrentTimeMillis - this.mStartCriticalTime) + this.mTotalCriticalTime;
            this.mStartCriticalTime = jCurrentTimeMillis;
        }
        return this.mTotalCriticalTime;
    }

    public long getCurEmergencyTime() {
        if (this.mStartEmergencyTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mTotalEmergencyTime = (jCurrentTimeMillis - this.mStartEmergencyTime) + this.mTotalEmergencyTime;
            this.mStartEmergencyTime = jCurrentTimeMillis;
        }
        return this.mTotalEmergencyTime;
    }

    @Override // com.ss.ttvideoengine.playermetrcis.IMetricsInfo
    public Map<String, Object> getMetricsInfo(String str) {
        HashMap map = new HashMap();
        if (this.mStartEmergencyTime > 0) {
            map.put("cri_t", Long.valueOf(getCurEmergencyTime()));
        }
        if (this.mStartCriticalTime > 0) {
            map.put("ser_t", Long.valueOf(getCurCriticalTime()));
        }
        if (this.mStartPowerTime > 0) {
            map.put("bu_t", Long.valueOf(this.mTotalPowerTime));
            map.put("bu_l", Integer.valueOf(this.mCurrentBatteryUse));
        }
        return map;
    }
}
