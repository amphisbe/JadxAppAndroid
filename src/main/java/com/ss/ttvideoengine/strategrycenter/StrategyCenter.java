package com.ss.ttvideoengine.strategrycenter;

import com.bytedance.vcloud.networkpredictor.AwemeSpeedPredictor;
import com.bytedance.vcloud.networkpredictor.DefaultSpeedPredictor;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class StrategyCenter {
    private static final String TAG = "TTVideoEngine";
    private static Map sConfigInfo;
    public static ISpeedPredictor sNetAbrSpeedPredictor;
    public static ISpeedPredictor sNetSpeedPredictor;
    private static ISpeedPredictorListener speedPredictorListener;
    private static ISpeedPredictorMLConfig speedPredictorMlConfig;

    public static class StrategyCenterHolder {
        private static final StrategyCenter instance = new StrategyCenter();

        private StrategyCenterHolder() {
        }
    }

    public static void closeNewStartAndSelectGearSpeedPredictor() {
        sNetSpeedPredictor.release();
    }

    public static void createAbrSpeedPredictor(int i7, int i9) {
        if (sNetAbrSpeedPredictor != null) {
            return;
        }
        Locale locale = Locale.US;
        TTVideoEngineLog.d(TAG, "[ABR] start speed predictor, type:" + i7 + "，intervalMs:" + i9);
        sNetAbrSpeedPredictor = new DefaultSpeedPredictor(i7);
    }

    public static void createNewStartAndSelectGearSpeedPredictor(int i7) {
        if (sNetSpeedPredictor != null) {
            return;
        }
        Locale locale = Locale.US;
        TTVideoEngineLog.d(TAG, "[IESSpeedPredictor] start new speed predictor, type:" + i7);
        DefaultSpeedPredictor defaultSpeedPredictor = new DefaultSpeedPredictor(i7);
        sNetSpeedPredictor = defaultSpeedPredictor;
        defaultSpeedPredictor.setConfigInfo(sConfigInfo);
    }

    public static void createSpeedPredictor(int i7) {
        if (sNetSpeedPredictor != null) {
            return;
        }
        Locale locale = Locale.US;
        e.p(i7, "[IESSpeedPredictor] start speed predictor, type:", TAG);
        if (i7 == 1 || i7 == 0 || i7 == 2 || i7 == 3) {
            sNetSpeedPredictor = new DefaultSpeedPredictor(i7);
            return;
        }
        try {
            AwemeSpeedPredictor awemeSpeedPredictor = new AwemeSpeedPredictor(speedPredictorListener);
            sNetSpeedPredictor = awemeSpeedPredictor;
            awemeSpeedPredictor.setupAlgorithmTypeAndConfig(i7, speedPredictorMlConfig);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static StrategyCenter getInstance() {
        return StrategyCenterHolder.instance;
    }

    public static void setConfigInfo(Map map) {
        sConfigInfo = map;
    }

    public static void setSpeedPredictorListener(ISpeedPredictorListener iSpeedPredictorListener) {
        speedPredictorListener = iSpeedPredictorListener;
    }

    public static void setSpeedPredictorMlConfig(ISpeedPredictorMLConfig iSpeedPredictorMLConfig) {
        speedPredictorMlConfig = iSpeedPredictorMLConfig;
    }

    public static void setSpeedQueueSize(int i7) {
        ISpeedPredictor iSpeedPredictor = sNetSpeedPredictor;
        if (iSpeedPredictor != null) {
            iSpeedPredictor.setSpeedQueueSize(i7);
        }
    }

    private StrategyCenter() {
    }
}
