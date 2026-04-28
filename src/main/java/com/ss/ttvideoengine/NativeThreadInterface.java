package com.ss.ttvideoengine;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface NativeThreadInterface {
    void carethreadList(List<Integer> list);

    default int getPowerMode() {
        return 0;
    }

    float getProcessCpuUsage();

    default int getThermalStatus() {
        return 0;
    }

    float getThreadCpuUsage(int i7);

    default void onLowPowerModeChanged(int i7) {
    }

    default void onTempStatusChanged(int i7) {
    }
}
