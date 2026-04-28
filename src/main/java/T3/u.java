package T3;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7570a;

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        MMKV mmkv = (MMKV) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(mmkv, "mmkv");
        Intrinsics.checkNotNullParameter(key, "key");
        return Boolean.valueOf(mmkv.a(key, this.f7570a));
    }
}
