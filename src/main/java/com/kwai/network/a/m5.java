package com.kwai.network.a;

import h8.EnumC3630a;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<Integer, EnumC3630a> f22703a;

    static {
        J9.j jVar = new J9.j(400, EnumC3630a.INVALID_REQUEST);
        EnumC3630a enumC3630a = EnumC3630a.NETWORK_ERROR;
        f22703a = K9.F.z(jVar, new J9.j(500, enumC3630a), new J9.j(-1, enumC3630a));
    }

    public static final EnumC3630a a(int i7, String str) {
        EnumC3630a it = f22703a.get(Integer.valueOf(i7));
        if (it == null) {
            return i7 > 1000000 ? EnumC3630a.INTERNAL_ERROR : EnumC3630a.UNKNOWN;
        }
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.f32819a != 10001 || str == null || str.length() <= 0) {
            return it;
        }
        it.f32820b = str;
        return it;
    }
}
