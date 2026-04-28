package com.bytedance.sdk.shortplay.api;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.ss.ttvideoengine.Resolution;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ShortPlayFragment extends Fragment {

    public enum BottomViewType {
        AD,
        OTHER
    }

    public abstract void pausePlay();

    public abstract void preLoadVideo(PSSDK.ActionResultListener actionResultListener);

    public abstract void requestStartImmersiveMode();

    public abstract void requestStopImmersiveMode();

    public abstract void setBottomExtraViewContent(View view, BottomViewType bottomViewType);

    public abstract void setCurrentPlayTimeSeconds(int i7);

    public abstract void setMuted(boolean z3);

    public abstract void setResolution(Resolution resolution);

    public abstract void setVideoSpeed(float f5);

    public abstract void startPlay();

    public abstract void startPlayIndex(int i7);

    public abstract void startPlayIndexAndTimeSeconds(int i7, int i9);

    public abstract void stopPlay();
}
