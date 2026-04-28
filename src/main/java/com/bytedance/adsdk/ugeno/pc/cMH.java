package com.bytedance.adsdk.ugeno.pc;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class cMH {
    private static Map<String, qQ> ZAy = new HashMap();

    public static void ZAy(List<qQ> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (qQ qQVar : list) {
            if (qQVar != null) {
                ZAy.put(qQVar.ZAy(), qQVar);
            }
        }
    }

    public static qQ ZAy(String str) {
        return ZAy.get(str);
    }
}
