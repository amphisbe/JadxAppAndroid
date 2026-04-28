package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, Object> f21987a = new ConcurrentHashMap();

    @Nullable
    public static <T> T a(@Nullable String str, @Nullable Class<T> cls) {
        if (str == null || cls == null) {
            return null;
        }
        Map<String, Object> map = f21987a;
        if (!map.containsKey(str)) {
            return null;
        }
        synchronized (e5.class) {
            try {
                T t10 = (T) map.remove(str);
                if (t10 == null || t10.getClass() != cls) {
                    return null;
                }
                return t10;
            } finally {
            }
        }
    }

    public static <T> void a(@Nullable T t10) {
        if (t10 != null) {
            String str = "" + t10.hashCode();
            Map<String, Object> map = f21987a;
            if (map.containsKey(str)) {
                return;
            }
            synchronized (e5.class) {
                map.put(str, t10);
            }
        }
    }
}
