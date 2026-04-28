package T3;

import E4.C0405c;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J9.n f7574a = C8.a.l(new C0405c(7));

    public static l a() {
        return new l(new u(false), new v(0));
    }

    public static l b() {
        final int i7 = 0;
        return new l(new W9.p() { // from class: T3.w
            @Override // W9.p
            public final Object invoke(Object obj, Object obj2) {
                MMKV mmkv = (MMKV) obj;
                String key = (String) obj2;
                Intrinsics.checkNotNullParameter(mmkv, "mmkv");
                Intrinsics.checkNotNullParameter(key, "key");
                return Integer.valueOf(mmkv.b(key, i7));
            }
        }, new v(1));
    }

    public static l c() {
        return new l(new x(0L), new v(3));
    }

    public static final l d(String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return new l(new A4.f(str, 3), new v(2));
    }
}
