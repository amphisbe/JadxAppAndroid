package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class ba implements w {
    @Override // com.kwai.network.a.w
    public void a(Object obj, String dataTypeKey, W9.l lVar) {
        Intrinsics.checkNotNullParameter(dataTypeKey, "dataTypeKey");
        p9 p9Var = new p9(obj, dataTypeKey, lVar);
        HashMap map = p9Var.f22982a.f24134b;
        CheckPointRuleMap checkPointRuleMap = map != null ? (CheckPointRuleMap) map.get(p9Var.f22984c) : null;
        HashMap map2 = p9Var.f22982a.f24133a;
        if (checkPointRuleMap == null) {
            gc.a("AdDataMonitor", "unknown dataType");
            return;
        }
        Random random = ca.f21867a;
        if (ca.f21867a.nextFloat() <= checkPointRuleMap.f24130a) {
            C3139f.a(new o9(p9Var, map2, checkPointRuleMap));
            return;
        }
        gc.a("AdDataMonitor", p9Var.f22984c + " not hit data monitor");
    }
}
