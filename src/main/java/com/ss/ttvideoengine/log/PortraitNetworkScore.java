package com.ss.ttvideoengine.log;

import com.adjust.sdk.Constants;
import com.bytedance.vcloud.strategy.StrategyCenter;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.info.networkRTTLevelListener;
import com.ss.ttvideoengine.portrait.IPortrait;
import com.ss.ttvideoengine.portrait.NetworkPortraitData;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.strategrycenter.StrategyHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PortraitNetworkScore implements IPortrait {
    public static final int PORTRAIT_OPTION_NET_LEVEL_MAX_COUNT = 2;
    public static final int PORTRAIT_OPTION_NET_MIN_DURATION = 4;
    public static final int PORTRAIT_OPTION_NET_TIMER_TASK_INTERVAL = 3;
    public static final int PORTRAIT_OPTION_VAR_STRING = 4;
    private static final String TAG = "PortraitNetworkScore";
    private static PortraitNetworkScore mInstance = null;
    private static double mLastTargetBitrate = -1.0d;
    private NetworkQualityAlgorithm mQualityAlg = null;
    private final NetworkPortraitData mPortraitData = new NetworkPortraitData();

    public static class BitrateCalculationTask extends TimerTask {
        private NetworkQualityAlgorithm mAlgorithm;
        private NetworkPortraitData mData;

        public BitrateCalculationTask(NetworkPortraitData networkPortraitData, NetworkQualityAlgorithm networkQualityAlgorithm) {
            this.mData = networkPortraitData;
            this.mAlgorithm = networkQualityAlgorithm;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            List<Integer> rttList = this.mData.getRttList();
            List<Float> mdlSeepList = this.mData.getMdlSeepList();
            NetworkQualityAlgorithm networkQualityAlgorithm = this.mAlgorithm;
            if (networkQualityAlgorithm == null || rttList == null || mdlSeepList == null) {
                return;
            }
            StrategyHelper.helper().getCenter().businessEvent(StrategyCenter.ENGINE_NET_SCORE, String.valueOf(networkQualityAlgorithm.calculateTargetBitrate(rttList, mdlSeepList)));
        }
    }

    public interface NetworkQualityAlgorithm {
        double calculateTargetBitrate(List<Integer> list, List<Float> list2);

        int getLastNetworkScore();

        int getNetworkScore();

        void init();

        void setStringOption(int i7, String str);
    }

    public class NetworkQualityAlgorithmV1 implements NetworkQualityAlgorithm {
        private Map<String, Double> mRttCodeMap = null;
        private Map<String, Double> mSigCodeMap = null;
        private Map<String, Integer> mLevelCodeMap = null;
        private int mLastNetworkScore = -1;

        public NetworkQualityAlgorithmV1() {
            init();
        }

        private Map _jsonStringToMap(String str, boolean z3) throws Exception {
            HashMap map;
            try {
                if (z3) {
                    map = new HashMap();
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, Integer.valueOf(jSONObject.getInt(next)));
                    }
                } else {
                    map = new HashMap();
                    JSONObject jSONObject2 = new JSONObject(str);
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        map.put(next2, Double.valueOf(jSONObject2.getDouble(next2)));
                    }
                }
                return map;
            } catch (Exception e2) {
                TTVideoEngineLog.e(PortraitNetworkScore.TAG, e2.toString());
                throw e2;
            }
        }

        private void setDefaultLevelMap() {
            HashMap map = new HashMap();
            this.mLevelCodeMap = map;
            map.put("1_1", 0);
            this.mLevelCodeMap.put("1_2", 1);
            this.mLevelCodeMap.put("1_3", 2);
            this.mLevelCodeMap.put("2_1", 3);
            this.mLevelCodeMap.put("2_2", 4);
            this.mLevelCodeMap.put("1_4", 5);
            this.mLevelCodeMap.put("2_3", 6);
            this.mLevelCodeMap.put("3_1", 7);
            this.mLevelCodeMap.put("3_2", 8);
            this.mLevelCodeMap.put("3_3", 9);
            this.mLevelCodeMap.put("2_4", 10);
            this.mLevelCodeMap.put("3_4", 11);
            this.mLevelCodeMap.put("4_1", 12);
            this.mLevelCodeMap.put("4_2", 13);
            this.mLevelCodeMap.put("4_3", 14);
            this.mLevelCodeMap.put("4_4", 15);
        }

        private void setDefaultRttMap() {
            HashMap map = new HashMap();
            this.mRttCodeMap = map;
            map.put(PerfUtils.NATIVE_SECURITY_SESSION_ID, Double.valueOf(1.8d));
            this.mRttCodeMap.put("2", Double.valueOf(93.0d));
            this.mRttCodeMap.put("3", Double.valueOf(70.0d));
            this.mRttCodeMap.put("4", Double.valueOf(26.0d));
            this.mRttCodeMap.put("5", Double.valueOf(12.0d));
            this.mRttCodeMap.put("6", Double.valueOf(7.0d));
            this.mRttCodeMap.put("7", Double.valueOf(2.0d));
            this.mRttCodeMap.put(PerfUtils.ERRORCODE_ID, Double.valueOf(1.0d));
        }

        private void setDefaultSigMap() {
            HashMap map = new HashMap();
            this.mSigCodeMap = map;
            map.put("excellent", Double.valueOf(1.0d));
            this.mSigCodeMap.put("good", Double.valueOf(2.4d));
            this.mSigCodeMap.put("unknown", Double.valueOf(5.4d));
            this.mSigCodeMap.put(Constants.MEDIUM, Double.valueOf(7.6d));
            this.mSigCodeMap.put("weak", Double.valueOf(20.6d));
            this.mSigCodeMap.put("unavailable", Double.valueOf(36.0d));
        }

        public void calculateNetworkScore() {
            List<Integer> rttList = PortraitNetworkScore.this.mPortraitData.getRttList();
            List<String> signalStrengthList = PortraitNetworkScore.this.mPortraitData.getSignalStrengthList();
            if (this.mRttCodeMap == null || this.mSigCodeMap == null || this.mLevelCodeMap == null || rttList == null || signalStrengthList == null || rttList.isEmpty() || signalStrengthList.isEmpty()) {
                return;
            }
            int size = rttList.size();
            double dDoubleValue = 0.0d;
            for (int i7 = 0; i7 < size; i7++) {
                try {
                    String strValueOf = String.valueOf(rttList.get(i7).intValue());
                    dDoubleValue += this.mRttCodeMap.containsKey(strValueOf) ? this.mRttCodeMap.get(strValueOf).doubleValue() : 0.0d;
                } catch (Exception e2) {
                    TTVideoEngineLog.e(PortraitNetworkScore.TAG, e2.toString());
                }
            }
            dDoubleValue /= (double) size;
            if (dDoubleValue < 1.0d) {
                return;
            }
            int size2 = signalStrengthList.size();
            double dDoubleValue2 = 0.0d;
            for (int i9 = 0; i9 < size2; i9++) {
                try {
                    String str = signalStrengthList.get(i9);
                    if (str != null) {
                        dDoubleValue2 += this.mSigCodeMap.containsKey(str) ? this.mSigCodeMap.get(str).doubleValue() : 0.0d;
                    }
                } catch (Exception e10) {
                    TTVideoEngineLog.e(PortraitNetworkScore.TAG, e10.toString());
                }
            }
            dDoubleValue2 /= (double) size2;
            if (dDoubleValue2 < 1.0d) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            if (dDoubleValue <= 2.0d) {
                sb2.append('1');
            } else if (dDoubleValue <= 11.0d) {
                sb2.append('2');
            } else if (dDoubleValue <= 26.0d) {
                sb2.append('3');
            } else {
                sb2.append('4');
            }
            sb2.append('_');
            if (dDoubleValue2 == 1.0d) {
                sb2.append('1');
            } else if (dDoubleValue2 <= 3.0d) {
                sb2.append('2');
            } else if (dDoubleValue2 <= 7.0d) {
                sb2.append('3');
            } else {
                sb2.append('4');
            }
            String string = sb2.toString();
            this.mLastNetworkScore = this.mLevelCodeMap.containsKey(string) ? this.mLevelCodeMap.get(string).intValue() : -1;
            TTVideoEngineLog.d(PortraitNetworkScore.TAG, "rtt score:" + dDoubleValue + " sig score:" + dDoubleValue2 + " level:" + string);
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public double calculateTargetBitrate(List<Integer> list, List<Float> list2) {
            return -1.0d;
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public int getLastNetworkScore() {
            if (this.mLastNetworkScore == -1) {
                calculateNetworkScore();
            }
            return this.mLastNetworkScore;
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public int getNetworkScore() {
            calculateNetworkScore();
            return this.mLastNetworkScore;
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public void init() {
            setDefaultRttMap();
            setDefaultSigMap();
            setDefaultLevelMap();
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public void setStringOption(int i7, String str) {
            if (i7 == 3) {
                try {
                    this.mRttCodeMap = _jsonStringToMap(str, false);
                } catch (Exception unused) {
                    setDefaultRttMap();
                }
            } else if (i7 == 4) {
                try {
                    this.mSigCodeMap = _jsonStringToMap(str, false);
                } catch (Exception unused2) {
                    setDefaultSigMap();
                }
            } else {
                if (i7 != 5) {
                    return;
                }
                try {
                    this.mLevelCodeMap = _jsonStringToMap(str, true);
                } catch (Exception unused3) {
                    setDefaultLevelMap();
                }
            }
        }
    }

    public static class NetworkQualityAlgorithmV2 implements NetworkQualityAlgorithm {
        private double mLinkFuncOffset;
        private double[] mParameters = {0.54551238d, -0.03129748d, 0.19721764d, 0.24254935d, 0.01385684d, -1.56912212d, -0.40001913d, -0.57657028d, -0.63627456d, -0.13389704d, 0.0628909d, -0.13203807d, -0.08140563d, -0.09929551d, 0.10024534d, 0.31530643d};
        private String mVarsToParse = null;

        public NetworkQualityAlgorithmV2() {
            JSONObject vodJsonObject = SettingsHelper.helper().getVodJsonObject(VideoEventLoggerV2.SETTINGS_NET_QUALITY);
            double dOptDouble = vodJsonObject == null ? 1.0d : vodJsonObject.optDouble(VideoEventLoggerV2.SETTINGS_LINK_FUNCTION_OFFSET, 1.0d);
            this.mLinkFuncOffset = dOptDouble;
            if (dOptDouble < 0.0d) {
                this.mLinkFuncOffset = 1.0d;
            }
            TTVideoEngineLog.i(PortraitNetworkScore.TAG, "link function offset: " + this.mLinkFuncOffset);
        }

        private void parseVariable(String str) {
            String[] strArrSplit = str.split(",");
            int length = strArrSplit.length;
            int i7 = 0;
            int i9 = 0;
            while (i7 < length) {
                int i10 = i9 + 1;
                this.mParameters[i9] = Double.valueOf(strArrSplit[i7]).doubleValue();
                if (i10 == this.mParameters.length) {
                    return;
                }
                i7++;
                i9 = i10;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0269  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x026e  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0274  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x015a  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x01cc  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0255  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0262  */
        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public double calculateTargetBitrate(java.util.List<java.lang.Integer> r32, java.util.List<java.lang.Float> r33) {
            /*
                Method dump skipped, instruction units count: 672
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithmV2.calculateTargetBitrate(java.util.List, java.util.List):double");
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public int getLastNetworkScore() {
            return -1;
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public int getNetworkScore() {
            return -1;
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public void init() {
        }

        @Override // com.ss.ttvideoengine.log.PortraitNetworkScore.NetworkQualityAlgorithm
        public void setStringOption(int i7, String str) {
            if (i7 != 4) {
                return;
            }
            this.mVarsToParse = str;
        }
    }

    private PortraitNetworkScore() {
    }

    public static PortraitNetworkScore getInstance() {
        if (mInstance == null) {
            mInstance = new PortraitNetworkScore();
        }
        return mInstance;
    }

    public NetworkQualityAlgorithm genNetworkQualityAlg() {
        return new NetworkQualityAlgorithmV2();
    }

    @Override // com.ss.ttvideoengine.portrait.IPortrait
    public int getId() {
        return 1;
    }

    public int getLastPortraitResult() {
        NetworkQualityAlgorithm networkQualityAlgorithm = this.mQualityAlg;
        if (networkQualityAlgorithm == null) {
            return -1;
        }
        return networkQualityAlgorithm.getLastNetworkScore();
    }

    public double getLastTargetBitrate() {
        return mLastTargetBitrate;
    }

    public int getNetworkRTTLevel() {
        return this.mPortraitData.getNetworkRTTLevel();
    }

    public int getNetworkRTTMS() {
        return this.mPortraitData.getNetworkRTTMS();
    }

    public NetworkPortraitData getPortraitData() {
        return this.mPortraitData;
    }

    public int getPortraitResult() {
        NetworkQualityAlgorithm networkQualityAlgorithm = this.mQualityAlg;
        if (networkQualityAlgorithm == null) {
            return -1;
        }
        return networkQualityAlgorithm.getNetworkScore();
    }

    public void setIntOption(int i7, int i9) {
        if (i7 == 2) {
            this.mPortraitData.setMaxCount(i9);
            return;
        }
        if (i7 != 3) {
            if (i7 == 4 && i9 >= 0) {
                this.mPortraitData.setMinDataSize(i9);
                return;
            }
            return;
        }
        if (i9 > 0) {
            this.mPortraitData.setSampleInterval(i9);
            start();
        }
    }

    public void setNetworkRTTLevelListener(networkRTTLevelListener networkrttlevellistener) {
        this.mPortraitData.setNetworkRTTLevelListener(networkrttlevellistener);
    }

    public void setStringOption(int i7, String str) {
        this.mQualityAlg.setStringOption(i7, str);
    }

    public void start() {
        this.mPortraitData.start();
        this.mQualityAlg = new NetworkQualityAlgorithmV1();
    }

    public void stop() {
        this.mPortraitData.stop();
    }
}
