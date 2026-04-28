package T3;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements W9.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7571a;

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MMKV mmkv = (MMKV) obj;
        String k = (String) obj2;
        switch (this.f7571a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(k, "k");
                return Boolean.valueOf(mmkv.m(k, zBooleanValue));
            case 1:
                int iIntValue = ((Integer) obj3).intValue();
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(k, "k");
                return Boolean.valueOf(mmkv.g(iIntValue, k));
            case 2:
                String v10 = (String) obj3;
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(k, "k");
                Intrinsics.checkNotNullParameter(v10, "v");
                return Boolean.valueOf(mmkv.l(k, v10));
            default:
                long jLongValue = ((Long) obj3).longValue();
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(k, "k");
                return Boolean.valueOf(mmkv.h(jLongValue, k));
        }
    }
}
