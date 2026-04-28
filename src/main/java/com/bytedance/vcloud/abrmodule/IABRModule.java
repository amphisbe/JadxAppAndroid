package com.bytedance.vcloud.abrmodule;

import com.ss.ttm.player.ABRStrategy;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface IABRModule {
    public static final int SELECT_SCENE_PRELOAD = 0;
    public static final int SELECT_SCENE_STARTUP = 1;

    void addBufferInfo(int i7, String str, long j, long j9, long j10);

    float getFloatOption(int i7, float f5);

    long getLongOption(int i7, long j);

    ABRResult getPredict();

    String getPredictByJsonParams(String str);

    String getStringOption(int i7, String str);

    String getVersion();

    void init(IPlayStateSupplier iPlayStateSupplier);

    ABRResult onceSelect(int i7, int i9);

    void release();

    void setDeviceInfo(IDeviceInfo iDeviceInfo);

    void setDoubleOptionForKey(int i7, double d9);

    void setFloatOptionForKey(int i7, float f5);

    void setInfoListener(IABRInfoListener iABRInfoListener);

    void setIntOptionForKey(int i7, int i9);

    void setLongOptionForKey(int i7, long j);

    void setMediaInfo(List<IVideoStream> list, List<IAudioStream> list2);

    void setSRBenchmark(Map<Integer, Integer> map);

    void setSRBenchmarkMap(Map<Integer, List<Integer>> map);

    void setStringOptionForKey(int i7, String str);

    void start(int i7, int i9);

    void stop();

    ABRStrategy toStratrgy();
}
