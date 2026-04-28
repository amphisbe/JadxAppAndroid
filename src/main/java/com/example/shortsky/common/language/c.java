package com.example.shortsky.common.language;

import W9.p;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f19209a = new c();

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        MMKV mmkv = (MMKV) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(mmkv, "mmkv");
        Intrinsics.checkNotNullParameter(key, "key");
        return mmkv.d(b.class, key);
    }
}
