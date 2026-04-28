package com.bytedance.vcloud.abrmodule;

import android.text.TextUtils;
import com.ss.ttm.player.ABRStrategy;
import com.ss.ttm.player.NativeABRStrategy;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultABRModule implements IABRModule {
    public static final int PREDICTBITRATE_ALGO_BABB = 0;
    public static final int PREDICTBITRATE_ALGO_BB = 1;
    public static final int PREDICTBITRATE_ALGO_BBA = 9;
    public static final int PREDICTBITRATE_ALGO_BOLA = 6;
    public static final int PREDICTBITRATE_ALGO_BW = 3;
    public static final int PREDICTBITRATE_ALGO_CS = 4;
    public static final int PREDICTBITRATE_ALGO_FESTIVE = 7;
    public static final int PREDICTBITRATE_ALGO_MPC = 2;
    public static final int PREDICTBITRATE_ALGO_MPC2 = 8;
    public static final int PREDICTBITRATE_ALGO_RL = 5;
    private int mAlgoType = -1;
    private long mHandle;

    public DefaultABRModule() {
        this.mHandle = 0L;
        ABRJniLoader.loadLibrary();
        if (ABRJniLoader.isLibraryLoaded) {
            long j_create = _create();
            this.mHandle = j_create;
            _setIntValue(j_create, 0, ABRConfig.getLogLevel());
            _setIntValue(this.mHandle, 1, ABRConfig.getSwitchSensitivity());
            _setIntValue(this.mHandle, 3, ABRConfig.getSwitchModel());
            _setIntValue(this.mHandle, 4, ABRConfig.getFixedLevel());
            _setIntValue(this.mHandle, 5, ABRConfig.getStartupModel());
            _setIntValue(this.mHandle, 37, ABRConfig.getStartupUseCache());
            _setIntValue(this.mHandle, 45, ABRConfig.getNarrowScreenUseWidth());
            _setFloatValue(this.mHandle, 8, ABRConfig.getStartupBandwidthParameter());
            _setFloatValue(this.mHandle, 9, ABRConfig.getStallPenaltyParameter());
            _setFloatValue(this.mHandle, 10, ABRConfig.getSwitchPenaltyParameter());
            _setFloatValue(this.mHandle, 11, ABRConfig.getBandwidthParameter());
            _setDoubleValue(this.mHandle, 29, ABRConfig.getStartupModelFirstParam());
            _setDoubleValue(this.mHandle, 30, ABRConfig.getStartupModelSecondParam());
            _setDoubleValue(this.mHandle, 31, ABRConfig.getStartupModelThirdParam());
            _setDoubleValue(this.mHandle, 32, ABRConfig.getStartupModelFourthParam());
            String abrStartupJson = ABRConfig.getAbrStartupJson();
            if (!TextUtils.isEmpty(abrStartupJson)) {
                _setStringValue(this.mHandle, 51, abrStartupJson);
            }
            String abrFlowJson = ABRConfig.getAbrFlowJson();
            if (!TextUtils.isEmpty(abrFlowJson)) {
                _setStringValue(this.mHandle, 52, abrFlowJson);
            }
            String abrPreloadJson = ABRConfig.getAbrPreloadJson();
            if (TextUtils.isEmpty(abrPreloadJson)) {
                return;
            }
            _setStringValue(this.mHandle, 50, abrPreloadJson);
        }
    }

    private native void _addBufferInfo(long j, int i7, String str, long j9, long j10, long j11);

    private native long _create();

    private native double _getDoubleValue(long j, int i7, double d9);

    private native float _getFloatValue(long j, int i7, float f5);

    private native long _getLongValue(long j, int i7, long j9);

    private native ABRResult _getPredict(long j);

    private native String _getPredictByJsonParams(long j, String str);

    private native String _getStringValue(long j, int i7, String str);

    private native String _getVersion();

    private native void _release(long j);

    private native ABRResult _select(long j, int i7, int i9);

    private native void _setDataSource(long j, IPlayStateSupplier iPlayStateSupplier);

    private native void _setDeviceInfo(long j, IDeviceInfo iDeviceInfo);

    private native void _setDoubleValue(long j, int i7, double d9);

    private native void _setFloatValue(long j, int i7, float f5);

    private native void _setInfoListener(long j, IABRInfoListener iABRInfoListener);

    private native void _setIntValue(long j, int i7, int i9);

    private native void _setLongValue(long j, int i7, long j9);

    private native void _setMediaInfo(long j, List<IVideoStream> list, List<IAudioStream> list2);

    private native void _setSRBenchmark(long j, Map<Integer, Integer> map);

    private native void _setSRBenchmarkMap(long j, Map<Integer, List<Integer>> map);

    private native void _setStringValue(long j, int i7, String str);

    private native void _start(long j, int i7, int i9);

    private native void _stop(long j);

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void addBufferInfo(int i7, String str, long j, long j9, long j10) {
        long j11 = this.mHandle;
        if (j11 == 0) {
            return;
        }
        _addBufferInfo(j11, i7, str, j, j9, j10);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public float getFloatOption(int i7, float f5) {
        long j = this.mHandle;
        return j == 0 ? f5 : _getFloatValue(j, i7, f5);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public long getLongOption(int i7, long j) {
        long j9 = this.mHandle;
        return j9 == 0 ? j : i7 == 19 ? this.mAlgoType : _getLongValue(j9, i7, j);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public ABRResult getPredict() {
        long j = this.mHandle;
        if (j == 0) {
            return null;
        }
        return _getPredict(j);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public String getPredictByJsonParams(String str) {
        long j = this.mHandle;
        if (j == 0) {
            return null;
        }
        return _getPredictByJsonParams(j, str);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public String getStringOption(int i7, String str) {
        long j = this.mHandle;
        if (j == 0) {
            return str;
        }
        try {
            return _getStringValue(j, i7, str);
        } catch (Throwable th) {
            th.printStackTrace();
            return str;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public String getVersion() {
        return this.mHandle == 0 ? "j_2.172.1-tob" : _getVersion();
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void init(IPlayStateSupplier iPlayStateSupplier) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        try {
            _setDataSource(j, iPlayStateSupplier);
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public ABRResult onceSelect(int i7, int i9) {
        long j = this.mHandle;
        if (j == 0) {
            return null;
        }
        return _select(j, i7, i9);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void release() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _release(j);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setDeviceInfo(IDeviceInfo iDeviceInfo) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setDeviceInfo(j, iDeviceInfo);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setDoubleOptionForKey(int i7, double d9) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setDoubleValue(j, i7, d9);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setFloatOptionForKey(int i7, float f5) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setFloatValue(j, i7, f5);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setInfoListener(IABRInfoListener iABRInfoListener) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setInfoListener(j, iABRInfoListener);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setIntOptionForKey(int i7, int i9) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setIntValue(j, i7, i9);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setLongOptionForKey(int i7, long j) {
        long j9 = this.mHandle;
        if (j9 == 0) {
            return;
        }
        _setLongValue(j9, i7, j);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setMediaInfo(List<IVideoStream> list, List<IAudioStream> list2) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setMediaInfo(j, list, list2);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setSRBenchmark(Map<Integer, Integer> map) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setSRBenchmark(j, map);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setSRBenchmarkMap(Map<Integer, List<Integer>> map) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setSRBenchmarkMap(j, map);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void setStringOptionForKey(int i7, String str) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _setStringValue(j, i7, str);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void start(int i7, int i9) {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        this.mAlgoType = i7;
        _start(j, i7, i9);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public void stop() {
        long j = this.mHandle;
        if (j == 0) {
            return;
        }
        _stop(j);
    }

    @Override // com.bytedance.vcloud.abrmodule.IABRModule
    public ABRStrategy toStratrgy() {
        long j = this.mHandle;
        if (j == 0) {
            return null;
        }
        return new NativeABRStrategy(j);
    }
}
