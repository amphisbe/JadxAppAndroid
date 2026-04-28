package com.ss.ttvideoengine.utils;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class EngineException extends Exception {
    private final Error mError;

    public EngineException(@NonNull Error error) {
        super(error.toString());
        this.mError = error;
    }

    public Error getError() {
        return this.mError;
    }

    public EngineException(@NonNull Error error, Throwable th) {
        super(error.toString(), th);
        this.mError = error;
    }
}
