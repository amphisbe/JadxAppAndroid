package com.bytedance.applog.network;

/* JADX INFO: loaded from: classes.dex */
public class RangersHttpException extends Exception {
    public int mResponseCode;

    public RangersHttpException(int i7, String str) {
        super(str);
        this.mResponseCode = i7;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public RangersHttpException(int i7, Throwable th) {
        super(th);
        this.mResponseCode = i7;
    }
}
