package com.bytedance.bdtracker;

import J9.A;
import com.bytedance.applog.InitConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k2 f17713b = new k2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<InitConfig, Boolean> f17712a = new LinkedHashMap();

    public static final boolean a(InitConfig config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        Boolean bool = f17712a.get(config);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final Object b(InitConfig config) {
        Intrinsics.checkParameterIsNotNull(config, "config");
        Map<InitConfig, Boolean> map = f17712a;
        Boolean bool = map.get(config);
        if (bool != null) {
            return bool;
        }
        map.put(config, Boolean.TRUE);
        return A.f4453a;
    }
}
