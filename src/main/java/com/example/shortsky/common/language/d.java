package com.example.shortsky.common.language;

import W9.q;
import android.os.Parcelable;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f19210a = new d();

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MMKV mmkv = (MMKV) obj;
        String k = (String) obj2;
        Intrinsics.checkNotNullParameter(mmkv, "mmkv");
        Intrinsics.checkNotNullParameter(k, "k");
        return Boolean.valueOf(mmkv.k(k, (Parcelable) obj3));
    }
}
