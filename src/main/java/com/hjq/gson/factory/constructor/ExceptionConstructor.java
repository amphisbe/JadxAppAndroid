package com.hjq.gson.factory.constructor;

import c7.m;
import com.google.gson.t;

/* JADX INFO: loaded from: classes3.dex */
public final class ExceptionConstructor<T> implements m {
    private final String mExceptionMessage;

    public ExceptionConstructor(String str) {
        this.mExceptionMessage = str;
    }

    @Override // c7.m
    public T construct() {
        throw new t(this.mExceptionMessage);
    }
}
