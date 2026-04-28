package com.kwai.network.sdk.api;

import androidx.annotation.Keep;
import com.kwai.network.sdk.annotations.KwaiAdSdkApi;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@KwaiAdSdkApi
public interface KwaiInitCallback {
    void onFail(int i7, String str);

    void onSuccess();
}
