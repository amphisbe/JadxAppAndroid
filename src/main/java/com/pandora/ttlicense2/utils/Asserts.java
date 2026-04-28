package com.pandora.ttlicense2.utils;

import android.os.Looper;
import com.applovin.impl.N;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class Asserts {
    public static void checkArgument(boolean z3) {
        if (!z3) {
            throw new IllegalArgumentException();
        }
    }

    public static void checkMainThread() {
        checkThread(Looper.getMainLooper());
    }

    public static <T> T checkNotNull(T t10) {
        t10.getClass();
        return t10;
    }

    public static <T> T checkOneOf(T t10, T... tArr) {
        tArr.getClass();
        for (T t11 : tArr) {
            if (t10 == t11) {
                return t10;
            }
        }
        StringBuilder sb2 = new StringBuilder(91);
        for (T t12 : tArr) {
            sb2.append(t12);
            sb2.append(',');
        }
        sb2.replace(sb2.length() - 1, sb2.length() - 1, "]");
        throw new IllegalArgumentException(t10 + " must be one of " + ((Object) sb2));
    }

    public static void checkState(int i7, int... iArr) {
        for (int i9 : iArr) {
            if (i7 == i9) {
                return;
            }
        }
        StringBuilder sbB = AbstractC4428f.b("[");
        for (int i10 : iArr) {
            sbB.append(i10);
            sbB.append(",");
        }
        sbB.replace(sbB.length() - 1, sbB.length() - 1, "]");
        String name = Thread.currentThread().getName();
        String string = sbB.toString();
        StringBuilder sbO = N.o(i7, "Thread:", name, ". Current state is ", ", You can only call this method in ");
        sbO.append(string);
        throw new IllegalStateException(sbO.toString());
    }

    public static void checkThread(Looper looper) {
        checkNotNull(looper);
        if (Thread.currentThread() != looper.getThread()) {
            throw new IllegalThreadStateException(String.format("You must call this method in %s thread!", looper.getThread()));
        }
    }

    public static <T> T checkNotNull(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static void checkState(boolean z3) {
        if (!z3) {
            throw new IllegalStateException();
        }
    }

    public static void checkState(boolean z3, String str) {
        if (!z3) {
            throw new IllegalStateException(str);
        }
    }
}
