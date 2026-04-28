package com.ss.ttvideoengine.playermetrcis;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DiagnoseResult implements IMetricsInfo {
    public int maxValue = 0;
    public int avgValue = 0;
    public int overCount = 0;

    @Override // com.ss.ttvideoengine.playermetrcis.IMetricsInfo
    public Map<String, Object> getMetricsInfo(String str) {
        HashMap map = new HashMap();
        if (str.equals("pow")) {
            map.put("avg_pow", Integer.valueOf(this.avgValue));
            map.put("max_pow", Integer.valueOf(this.maxValue));
            int i7 = this.overCount;
            if (i7 > 0) {
                map.put("over_pow", Integer.valueOf(i7));
            }
        } else if (str.equals("mem")) {
            map.put("avg_mem", Integer.valueOf(this.avgValue));
            map.put("max_mem", Integer.valueOf(this.maxValue));
            int i9 = this.overCount;
            if (i9 > 0) {
                map.put("over_mem", Integer.valueOf(i9));
            }
        } else if (str.equals("cpu")) {
            map.put("avg_cpu", Integer.valueOf(this.avgValue));
            map.put("max_cpu", Integer.valueOf(this.maxValue));
            int i10 = this.overCount;
            if (i10 > 0) {
                map.put("over_cpu", Integer.valueOf(i10));
            }
        }
        return map;
    }

    public void reset() {
        this.maxValue = 0;
        this.avgValue = 0;
        this.overCount = 0;
    }
}
