package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class FormError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20495b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int INTERNAL_ERROR = 1;
        public static final int INTERNET_ERROR = 2;
        public static final int INVALID_OPERATION = 3;
        public static final int TIME_OUT = 4;
    }

    public FormError(int i7, @RecentlyNonNull String str) {
        this.f20494a = i7;
        this.f20495b = str;
    }

    public int getErrorCode() {
        return this.f20494a;
    }

    @RecentlyNonNull
    public String getMessage() {
        return this.f20495b;
    }
}
