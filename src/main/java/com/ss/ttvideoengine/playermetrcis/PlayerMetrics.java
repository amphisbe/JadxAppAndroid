package com.ss.ttvideoengine.playermetrcis;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.PowerManager$OnThermalStatusChangedListener;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.log.DeviceMonitorUtils;
import com.ss.ttvideoengine.playermetrcis.BatteryListener;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public class PlayerMetrics {
    private static final String TAG = "PlayerMetrics";
    private static final int cpuOverload = 100;
    private static final int diagnoseInterval = 5;
    private static final int memoryOverload = 800;
    private static final int powerOverload = 1;
    private BatteryListener batteryListener;
    private BatteryMetricsInfo mBatteryMetricsInfo;
    private Context mContext;
    private long mCurDuraiton;
    private ArrayList<DiagnoseInfo> mDiagnoseInfos;
    private long mLastMetricsTime;
    private int mMetricsAbility;
    private int mMetricsInterval;
    private PowerManager$OnThermalStatusChangedListener mThermalListener;
    private ThreadCPU mThreadCPU;
    private DiagnoseResult powResult;
    private static final String[] pcdnNames = {"KSThread", "XYThread", "vdp:vidtask:m"};
    private static final String[] mdlNames = {"MediaLoad", "com.video.mdl.network_manager", "com.video.mdl.network_session"};
    private static ArrayList<String> mTheadList = null;

    public static final class InstanceHolder {
        private static final PlayerMetrics sInstance = new PlayerMetrics();

        private InstanceHolder() {
        }
    }

    private void checkAbility() {
        int i7 = 0;
        if ((this.mMetricsAbility & 2) > 0) {
            if (this.mBatteryMetricsInfo == null) {
                this.mBatteryMetricsInfo = new BatteryMetricsInfo();
            }
            Context context = this.mContext;
            if (context != null && this.batteryListener == null) {
                BatteryListener batteryListener = new BatteryListener(context);
                this.batteryListener = batteryListener;
                batteryListener.register(new BatteryListener.BatteryStateListener() { // from class: com.ss.ttvideoengine.playermetrcis.PlayerMetrics.1
                    @Override // com.ss.ttvideoengine.playermetrcis.BatteryListener.BatteryStateListener
                    public void onStatePowerConnected() {
                        TTVideoEngineLog.i(PlayerMetrics.TAG, "onStatePowerConnected");
                        PlayerMetrics.this.mBatteryMetricsInfo.mStartPowerTime = 0L;
                        PlayerMetrics.this.mBatteryMetricsInfo.mPowerState = 0;
                    }

                    @Override // com.ss.ttvideoengine.playermetrcis.BatteryListener.BatteryStateListener
                    public void onStatePowerDisconnected() {
                        TTVideoEngineLog.i(PlayerMetrics.TAG, "onStatePowerDisconnected");
                        PlayerMetrics.this.mBatteryMetricsInfo.mStartPowerTime = System.currentTimeMillis();
                        PlayerMetrics.this.mBatteryMetricsInfo.mLastBatteryLevel = DeviceMonitorUtils.getPowerCapacity(PlayerMetrics.this.mContext);
                        PlayerMetrics.this.mBatteryMetricsInfo.mPowerState = 1;
                    }
                });
                if (!this.batteryListener.getInitialCharging()) {
                    TTVideoEngineLog.i(TAG, "getInitialCharging");
                    this.mBatteryMetricsInfo.mStartPowerTime = System.currentTimeMillis();
                    this.mBatteryMetricsInfo.mLastBatteryLevel = DeviceMonitorUtils.getPowerCapacity(this.mContext);
                    this.mBatteryMetricsInfo.mPowerState = 0;
                }
            }
        }
        if ((this.mMetricsAbility & 4) > 0) {
            startThermal();
        }
        if ((this.mMetricsAbility & 1) > 0) {
            if (mTheadList == null) {
                mTheadList = new ArrayList<>();
                if ((this.mMetricsAbility & 64) > 0) {
                    int i9 = 0;
                    while (true) {
                        String[] strArr = mdlNames;
                        if (i9 >= strArr.length) {
                            break;
                        }
                        mTheadList.add(strArr[i9]);
                        i9++;
                    }
                }
                if ((this.mMetricsAbility & 128) > 0) {
                    while (true) {
                        String[] strArr2 = pcdnNames;
                        if (i7 >= strArr2.length) {
                            break;
                        }
                        mTheadList.add(strArr2[i7]);
                        i7++;
                    }
                }
            }
            if (this.mThreadCPU == null) {
                ThreadCPU threadCPU = new ThreadCPU();
                this.mThreadCPU = threadCPU;
                threadCPU.initThreadMonitor(mTheadList);
                this.mThreadCPU.refreshStaticThreads();
            }
        }
        synchronized (this) {
            try {
                if (this.powResult == null) {
                    this.powResult = new DiagnoseResult();
                }
                if (this.mDiagnoseInfos == null) {
                    this.mDiagnoseInfos = new ArrayList<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void collectMetrics() {
        BatteryMetricsInfo batteryMetricsInfo;
        BatteryMetricsInfo batteryMetricsInfo2;
        ThreadCPU threadCPU;
        TTVideoEngineLog.d(TAG, "start collectMetrics");
        DiagnoseInfo diagnoseInfo = new DiagnoseInfo();
        if ((this.mMetricsAbility & 1) > 0 && (threadCPU = this.mThreadCPU) != null) {
            threadCPU.refresh();
        }
        if ((this.mMetricsAbility & 2) > 0 && (batteryMetricsInfo2 = this.mBatteryMetricsInfo) != null && batteryMetricsInfo2.mStartPowerTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int powerCapacity = DeviceMonitorUtils.getPowerCapacity(this.mContext);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            BatteryMetricsInfo batteryMetricsInfo3 = this.mBatteryMetricsInfo;
            int i7 = batteryMetricsInfo3.mLastBatteryLevel;
            if (i7 > 0) {
                batteryMetricsInfo3.mCurrentBatteryUse = powerCapacity - i7;
            } else {
                batteryMetricsInfo3.mCurrentBatteryUse = 0;
            }
            batteryMetricsInfo3.mLastBatteryLevel = powerCapacity;
            diagnoseInfo.mPowerUsage = powerCapacity;
            long j = jCurrentTimeMillis2 - batteryMetricsInfo3.mStartPowerTime;
            diagnoseInfo.mPowerUsageTime = j;
            batteryMetricsInfo3.mTotalPowerTime = j;
            batteryMetricsInfo3.mStartPowerTime = jCurrentTimeMillis2;
            TTVideoEngineLog.d(TAG, "METRICS_ABILITY_POWER " + this.mBatteryMetricsInfo.mLastBatteryLevel + " costTime: " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " powertime: " + diagnoseInfo.mPowerUsageTime);
        }
        if ((this.mMetricsAbility & 16) > 0) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            int usingMemory = DeviceMonitorUtils.getUsingMemory();
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            diagnoseInfo.mMemUsage = usingMemory;
            StringBuilder sbQ = AbstractC3879d.q(usingMemory, "METRICS_ABILITY_MEMORY ", " costTime: ");
            sbQ.append(jCurrentTimeMillis4 - jCurrentTimeMillis3);
            TTVideoEngineLog.d(TAG, sbQ.toString());
        }
        if ((this.mMetricsAbility & 4) > 0 && (batteryMetricsInfo = this.mBatteryMetricsInfo) != null) {
            diagnoseInfo.mCiticalTime = batteryMetricsInfo.getCurCriticalTime();
            diagnoseInfo.mEmergencyTime = this.mBatteryMetricsInfo.getCurEmergencyTime();
        }
        if ((this.mMetricsAbility & 256) > 0) {
            synchronized (this) {
                try {
                    ArrayList<DiagnoseInfo> arrayList = this.mDiagnoseInfos;
                    if (arrayList != null) {
                        arrayList.add(diagnoseInfo);
                    }
                    diagnose();
                } finally {
                }
            }
        }
    }

    private void diagnose() {
        ArrayList<DiagnoseInfo> arrayList = this.mDiagnoseInfos;
        if (arrayList == null || arrayList.isEmpty() || this.mDiagnoseInfos.size() <= 5) {
            return;
        }
        diagnoseInternal();
        TTVideoEngineLog.d(TAG, "startDiagnose");
        this.mDiagnoseInfos.remove(0);
    }

    private void diagnoseInternal() {
        DiagnoseResult diagnoseResult = this.powResult;
        if (diagnoseResult == null || this.mDiagnoseInfos == null) {
            return;
        }
        diagnoseResult.reset();
        int i7 = 0;
        int iAbs = 0;
        for (DiagnoseInfo diagnoseInfo : this.mDiagnoseInfos) {
            if (i7 > 0) {
                iAbs = Math.abs(i7 - diagnoseInfo.mPowerUsage);
            }
            DiagnoseResult diagnoseResult2 = this.powResult;
            if (iAbs > diagnoseResult2.maxValue) {
                diagnoseResult2.maxValue = iAbs;
            }
            if (iAbs > 1) {
                diagnoseResult2.overCount++;
            }
            i7 = diagnoseInfo.mPowerUsage;
        }
        if (this.mDiagnoseInfos.size() > 1) {
            this.powResult.avgValue = this.mDiagnoseInfos.get(0).mPowerUsage - ((DiagnoseInfo) AbstractC3879d.j(1, this.mDiagnoseInfos)).mPowerUsage;
        }
    }

    public static PlayerMetrics getInstance() {
        return InstanceHolder.sInstance;
    }

    private void removeThrmal() {
        PowerManager$OnThermalStatusChangedListener powerManager$OnThermalStatusChangedListener;
        Context context = this.mContext;
        if (context == null || this.mThermalListener == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager == null || (powerManager$OnThermalStatusChangedListener = this.mThermalListener) == null) {
                return;
            }
            powerManager.removeThermalStatusListener(powerManager$OnThermalStatusChangedListener);
            this.mThermalListener = null;
        } catch (Exception e2) {
            TTVideoEngineLog.i(TAG, "thermalError: " + e2);
        }
    }

    private void startThermal() {
        Context context = this.mContext;
        if (context != null && this.mThermalListener == null && Build.VERSION.SDK_INT >= 29) {
            try {
                final PowerManager powerManager = (PowerManager) context.getSystemService("power");
                if (powerManager != null) {
                    TTVideoEngineLog.i(TAG, "start thermal");
                    PowerManager$OnThermalStatusChangedListener powerManager$OnThermalStatusChangedListener = new PowerManager$OnThermalStatusChangedListener() { // from class: com.ss.ttvideoengine.playermetrcis.PlayerMetrics.2
                        public void onThermalStatusChanged(int i7) {
                            if (PlayerMetrics.this.mBatteryMetricsInfo == null) {
                                return;
                            }
                            e.z(i7, "onThermalStatusChanged ", PlayerMetrics.TAG);
                            if (PlayerMetrics.this.mBatteryMetricsInfo != null) {
                                if (i7 == 4) {
                                    PlayerMetrics.this.mBatteryMetricsInfo.mStartCriticalTime = System.currentTimeMillis();
                                } else if (PlayerMetrics.this.mBatteryMetricsInfo.mStartCriticalTime > 0) {
                                    BatteryMetricsInfo batteryMetricsInfo = PlayerMetrics.this.mBatteryMetricsInfo;
                                    batteryMetricsInfo.mTotalCriticalTime = (System.currentTimeMillis() - PlayerMetrics.this.mBatteryMetricsInfo.mStartCriticalTime) + batteryMetricsInfo.mTotalCriticalTime;
                                    PlayerMetrics.this.mBatteryMetricsInfo.mStartCriticalTime = 0L;
                                } else {
                                    PlayerMetrics.this.mBatteryMetricsInfo.mStartCriticalTime = 0L;
                                }
                            }
                            if (i7 == 5) {
                                PlayerMetrics.this.mBatteryMetricsInfo.mStartEmergencyTime = System.currentTimeMillis();
                            } else if (PlayerMetrics.this.mBatteryMetricsInfo.mStartEmergencyTime > 0) {
                                BatteryMetricsInfo batteryMetricsInfo2 = PlayerMetrics.this.mBatteryMetricsInfo;
                                batteryMetricsInfo2.mTotalEmergencyTime = (System.currentTimeMillis() - PlayerMetrics.this.mBatteryMetricsInfo.mStartEmergencyTime) + batteryMetricsInfo2.mTotalEmergencyTime;
                                PlayerMetrics.this.mBatteryMetricsInfo.mStartEmergencyTime = 0L;
                            } else {
                                PlayerMetrics.this.mBatteryMetricsInfo.mStartEmergencyTime = 0L;
                            }
                            PlayerMetrics.this.mBatteryMetricsInfo.mLastThermalState = i7;
                        }
                    };
                    this.mThermalListener = powerManager$OnThermalStatusChangedListener;
                    powerManager.addThermalStatusListener(powerManager$OnThermalStatusChangedListener);
                }
            } catch (Exception e2) {
                TTVideoEngineLog.i(TAG, "thermalError: " + e2);
            }
        }
    }

    public void beginCpuRefresh(String str) {
        ThreadCPU threadCPU;
        int i7 = this.mMetricsAbility;
        if ((i7 & 1) <= 0 || (i7 & 32) <= 0 || (threadCPU = this.mThreadCPU) == null) {
            return;
        }
        threadCPU.refreshSingleThreads(str);
    }

    public int getAbility() {
        return this.mMetricsAbility;
    }

    public Map<String, Object> getMetricsLog() {
        Map<String, Object> playerThreads;
        HashMap map = new HashMap();
        synchronized (this) {
            try {
                DiagnoseResult diagnoseResult = this.powResult;
                if (diagnoseResult != null && diagnoseResult.avgValue > 0) {
                    map.putAll(diagnoseResult.getMetricsInfo("pow"));
                }
                BatteryMetricsInfo batteryMetricsInfo = this.mBatteryMetricsInfo;
                if (batteryMetricsInfo != null) {
                    Map<String, Object> metricsInfo = batteryMetricsInfo.getMetricsInfo(null);
                    TTVideoEngineLog.d(TAG, "getMetricsLog: " + metricsInfo);
                    if (metricsInfo != null && metricsInfo.size() > 0) {
                        map.putAll(metricsInfo);
                    }
                }
                ThreadCPU threadCPU = this.mThreadCPU;
                if (threadCPU != null && (playerThreads = threadCPU.getPlayerThreads()) != null && playerThreads.size() > 0) {
                    map.putAll(playerThreads);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    public void refreshWhenBegin() {
        ThreadCPU threadCPU;
        if ((this.mMetricsAbility & 1024) <= 0 || (threadCPU = this.mThreadCPU) == null) {
            return;
        }
        threadCPU.refreshWhenBegin();
    }

    public void refreshWhenEnd() {
        ThreadCPU threadCPU;
        if ((this.mMetricsAbility & 512) <= 0 || (threadCPU = this.mThreadCPU) == null) {
            return;
        }
        threadCPU.refreshWhenEnd();
    }

    public void setMetricsAbilityOption(int i7) {
        this.mMetricsAbility = i7;
    }

    public void setMetricsIntervalOption(int i7) {
        if (i7 == 0) {
            this.mMetricsInterval = 60;
        } else {
            this.mMetricsInterval = i7;
        }
    }

    public void startMetric(Context context) {
        if (this.mMetricsAbility == 0) {
            return;
        }
        if (this.mContext == null) {
            this.mContext = context.getApplicationContext();
        }
        checkAbility();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mLastMetricsTime;
        if (j == 0) {
            this.mCurDuraiton = 0L;
        } else {
            this.mCurDuraiton = ((jCurrentTimeMillis - j) / 1000) + this.mCurDuraiton;
        }
        this.mLastMetricsTime = jCurrentTimeMillis;
        int i7 = this.mMetricsInterval;
        if (i7 <= 0 || this.mCurDuraiton < i7) {
            return;
        }
        this.mCurDuraiton = 0L;
        collectMetrics();
    }

    private PlayerMetrics() {
        this.mContext = null;
        this.mCurDuraiton = 0L;
        this.mLastMetricsTime = 0L;
        this.powResult = null;
        this.mBatteryMetricsInfo = null;
        this.mThermalListener = null;
        this.batteryListener = null;
        this.mDiagnoseInfos = null;
        this.mThreadCPU = null;
        this.mMetricsInterval = 60;
        this.mMetricsAbility = 0;
    }
}
