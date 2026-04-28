package com.ss.ttvideoengine.strategy.refresh;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
interface TTVideoEngineFetcher<Request, Result> {

    public interface Callback<R> {
        void onError(int i7, String str);

        void onSuccess(@NonNull R r7);
    }

    void cancel();

    void fetch(@NonNull Request request, @NonNull Callback<Result> callback);
}
