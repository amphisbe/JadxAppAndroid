package com.kwai.network.maxadapter.feature.base.interf;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ILogListener {
    void logError(@NonNull String str, @Nullable Throwable th);

    void logInfo(@NonNull String str);
}
