package com.kwai.network.maxadapter.feature.base.abs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.maxadapter.feature.base.interf.ILogListener;
import h8.EnumC3630a;
import p8.InterfaceC4223a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbsAdLoadListener<T> implements InterfaceC4223a {

    @NonNull
    protected final ILogListener mLogListener;

    @Nullable
    public EnumC3630a mKwaiError = null;

    @Nullable
    public T adResult = null;

    public AbsAdLoadListener(@NonNull ILogListener iLogListener) {
        this.mLogListener = iLogListener;
    }

    @NonNull
    public abstract String adType();

    @Override // p8.InterfaceC4223a
    public void onAdLoadFailed(@Nullable String str, @NonNull EnumC3630a enumC3630a) {
        this.mLogListener.logInfo(adType() + " onAdLoadFailed trackId = " + str + " code = " + enumC3630a.f32819a + " msg = " + enumC3630a.f32820b);
        this.mKwaiError = enumC3630a;
    }

    @Override // p8.InterfaceC4223a
    public void onAdLoadStart(@Nullable String str) {
        this.mLogListener.logInfo(adType() + " onAdLoadStart trackId = " + str);
    }

    @Override // p8.InterfaceC4223a
    public void onAdLoadSuccess(@Nullable String str, @NonNull T t10) {
        this.mLogListener.logInfo(adType() + " onAdLoadSuccess trackId = " + str);
        this.adResult = t10;
    }
}
