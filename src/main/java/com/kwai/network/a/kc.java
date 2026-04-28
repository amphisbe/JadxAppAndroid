package com.kwai.network.a;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f22498a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f22499b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f22500c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f22501d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f22502e = 0;

    public static void a(String str) {
        if (f22500c) {
            if (f22501d != 20) {
                throw null;
            }
            f22502e++;
        }
    }

    public static void b(String str) {
    }

    public static float c(String str) {
        int i7 = f22502e;
        if (i7 > 0) {
            f22502e = i7 - 1;
            return 0.0f;
        }
        if (!f22500c) {
            return 0.0f;
        }
        int i9 = f22501d - 1;
        f22501d = i9;
        if (i9 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        throw null;
    }

    public static void d(String str) {
        Set<String> set = f22499b;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str);
        set.add(str);
    }
}
