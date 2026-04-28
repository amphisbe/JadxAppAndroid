package com.bytedance.vcloud.cacheModule;

/* JADX INFO: loaded from: classes2.dex */
public class Defines {
    public static final int ErrorCodeCanceled = -1004;
    public static final int ErrorCodeIsInvalidRequestInfo = -4000;
    public static final int ErrorCodeNone = 0;

    public static int getErrorCode(int i7) {
        return i7;
    }

    public static String getErrorMsg(int i7) {
        if (i7 == -4000) {
            return "ErrorCodeIsInvalidRequestInfo";
        }
        if (i7 == -1004) {
            return "ErrorCodeCanceled";
        }
        if (i7 != 0) {
            return CacheModule.getNativeErrorMsg(i7);
        }
        return null;
    }

    public static int mkTag(int i7, int i9, int i10, int i11) {
        return -(i7 | (i9 << 8) | (i10 << 16) | (i11 << 24));
    }
}
