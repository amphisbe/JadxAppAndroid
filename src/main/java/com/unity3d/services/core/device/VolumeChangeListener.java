package com.unity3d.services.core.device;

import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/unity3d/services/core/device/VolumeChangeListener;", "", "", ITTVideoEngineEventSource.KEY_VOLUME, "LJ9/A;", "onVolumeChanged", "(I)V", "getStreamType", "()I", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface VolumeChangeListener {
    int getStreamType();

    void onVolumeChanged(int volume);
}
