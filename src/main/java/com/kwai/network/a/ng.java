package com.kwai.network.a;

import android.util.JsonToken;

/* JADX INFO: loaded from: classes3.dex */
public /* synthetic */ class ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22853a;

    static {
        int[] iArr = new int[JsonToken.values().length];
        f22853a = iArr;
        try {
            iArr[JsonToken.NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22853a[JsonToken.BEGIN_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22853a[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
