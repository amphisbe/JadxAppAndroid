package E4;

import android.os.Parcelable;
import com.tencent.mmkv.MMKV;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4670e;

/* JADX INFO: renamed from: E4.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0416n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MMKV f2299a;

    static {
        MMKV mmkvF = MMKV.f();
        Intrinsics.checkNotNullExpressionValue(mmkvF, "defaultMMKV(...)");
        f2299a = mmkvF;
    }

    public static boolean a(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z3 = obj instanceof String;
        MMKV mmkv = f2299a;
        if (z3) {
            return mmkv.l(key, (String) obj);
        }
        if (obj instanceof Float) {
            return mmkv.j(key, ((Number) obj).floatValue());
        }
        if (obj instanceof Boolean) {
            return mmkv.m(key, ((Boolean) obj).booleanValue());
        }
        if (obj instanceof Integer) {
            return mmkv.g(((Number) obj).intValue(), key);
        }
        if (obj instanceof Long) {
            return mmkv.h(((Number) obj).longValue(), key);
        }
        if (obj instanceof Double) {
            return mmkv.i(key, ((Number) obj).doubleValue());
        }
        if (obj instanceof byte[]) {
            return mmkv.n(key, (byte[]) obj);
        }
        if (obj instanceof Parcelable) {
            return mmkv.k(key, (Parcelable) obj);
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return a(AbstractC4670e.b().i(obj), key);
    }
}
