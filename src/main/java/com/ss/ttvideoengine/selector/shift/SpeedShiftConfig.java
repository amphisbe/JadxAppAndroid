package com.ss.ttvideoengine.selector.shift;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface SpeedShiftConfig {
    @Nullable
    IAutoBitrateSet getIAutoBitrateSet();

    @Nullable
    List<? extends IBandwidthSet> getIBandwidthSets();

    @Nullable
    IGearConfig getIGearConfig();

    @Nullable
    List<? extends IGearSet> getIGearSets();
}
