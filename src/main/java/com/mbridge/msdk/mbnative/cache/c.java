package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<Integer, b<String, List<Campaign>>> f26390a = new HashMap();

    public static b<String, List<Campaign>> a(int i7) {
        if (f26390a.containsKey(Integer.valueOf(i7))) {
            return f26390a.get(Integer.valueOf(i7));
        }
        a aVar = new a(i7);
        f26390a.put(Integer.valueOf(i7), aVar);
        return aVar;
    }
}
