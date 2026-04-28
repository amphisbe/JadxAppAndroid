package com.kwai.network.sdk.api;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwai.network.sdk.annotations.KwaiAdSdkApi;
import j8.C3711b;
import l8.C3852b;
import p8.c;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@KwaiAdSdkApi
public interface KwaiAdLoaderManager {
    @NonNull
    @Keep
    @KwaiAdSdkApi
    c buildInterstitialAdLoader(@NonNull C3711b c3711b);

    @NonNull
    @Keep
    @KwaiAdSdkApi
    c buildRewardAdLoader(@NonNull C3852b c3852b);
}
