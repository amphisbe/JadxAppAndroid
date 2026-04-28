package com.bytedance.sdk.shortplay.a;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public static int a(Context context, int i7) {
        return (int) ((i7 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static long[] a(long j) {
        return new long[]{j / 60, j % 60};
    }
}
