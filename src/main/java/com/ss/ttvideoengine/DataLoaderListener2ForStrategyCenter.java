package com.ss.ttvideoengine;

import android.os.SystemClock;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.ss.ttvideoengine.strategrycenter.StrategyCenter;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class DataLoaderListener2ForStrategyCenter implements DataLoaderListener2 {
    private static final String TAG = "TTVideoEngine";
    static DataLoaderListener2ForStrategyCenter sInstance = new DataLoaderListener2ForStrategyCenter();

    @Override // com.ss.ttvideoengine.DataLoaderListener2
    public void onNotify(int i7, long j, long j9, String str) {
        ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetSpeedPredictor;
        if (i7 != 2 || iSpeedPredictor == null) {
            return;
        }
        iSpeedPredictor.update(j, j9, SystemClock.elapsedRealtime());
        if (j9 != 0) {
            TTVideoEngineLog.d(TAG, String.format(Locale.US, "[IESSpeedPredictor]: speedRecord:%f", Double.valueOf(j / j9)));
        }
    }
}
