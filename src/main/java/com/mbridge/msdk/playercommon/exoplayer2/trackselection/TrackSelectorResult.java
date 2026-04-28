package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import com.mbridge.msdk.playercommon.exoplayer2.RendererConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackSelectorResult {
    public final Object info;
    public final int length;
    public final RendererConfiguration[] rendererConfigurations;
    public final TrackSelectionArray selections;

    public TrackSelectorResult(RendererConfiguration[] rendererConfigurationArr, TrackSelection[] trackSelectionArr, Object obj) {
        this.rendererConfigurations = rendererConfigurationArr;
        this.selections = new TrackSelectionArray(trackSelectionArr);
        this.info = obj;
        this.length = rendererConfigurationArr.length;
    }

    public boolean isEquivalent(TrackSelectorResult trackSelectorResult) {
        if (trackSelectorResult == null || trackSelectorResult.selections.length != this.selections.length) {
            return false;
        }
        for (int i7 = 0; i7 < this.selections.length; i7++) {
            if (!isEquivalent(trackSelectorResult, i7)) {
                return false;
            }
        }
        return true;
    }

    public boolean isRendererEnabled(int i7) {
        return this.rendererConfigurations[i7] != null;
    }

    public boolean isEquivalent(TrackSelectorResult trackSelectorResult, int i7) {
        return trackSelectorResult != null && Util.areEqual(this.rendererConfigurations[i7], trackSelectorResult.rendererConfigurations[i7]) && Util.areEqual(this.selections.get(i7), trackSelectorResult.selections.get(i7));
    }
}
