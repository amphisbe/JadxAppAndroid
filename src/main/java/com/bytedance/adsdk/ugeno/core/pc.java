package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static Map<String, ed> ZAy = new HashMap();

    public static void ZAy(List<ed> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (ed edVar : list) {
            if (edVar != null) {
                ZAy.put(edVar.ZAy(), edVar);
            }
        }
    }

    public static ed ZAy(String str) {
        return ZAy.get(str);
    }
}
