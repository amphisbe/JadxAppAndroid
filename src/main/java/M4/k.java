package M4;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static k f5683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f5684h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f5686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f5687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f5688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f5689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f5690f;

    public k(Class skuDetailsParamsClazz, Class builderClazz, Method newBuilderMethod, Method setTypeMethod, Method setSkusListMethod, Method buildMethod) {
        Intrinsics.checkNotNullParameter(skuDetailsParamsClazz, "skuDetailsParamsClazz");
        Intrinsics.checkNotNullParameter(builderClazz, "builderClazz");
        Intrinsics.checkNotNullParameter(newBuilderMethod, "newBuilderMethod");
        Intrinsics.checkNotNullParameter(setTypeMethod, "setTypeMethod");
        Intrinsics.checkNotNullParameter(setSkusListMethod, "setSkusListMethod");
        Intrinsics.checkNotNullParameter(buildMethod, "buildMethod");
        this.f5685a = skuDetailsParamsClazz;
        this.f5686b = builderClazz;
        this.f5687c = newBuilderMethod;
        this.f5688d = setTypeMethod;
        this.f5689e = setSkusListMethod;
        this.f5690f = buildMethod;
    }

    public final Object a(ArrayList arrayList) {
        Object objS;
        Object objS2;
        Class cls = this.f5686b;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            Object objS3 = l.s(this.f5685a, this.f5687c, null, new Object[0]);
            if (objS3 != null && (objS = l.s(cls, this.f5688d, objS3, "inapp")) != null && (objS2 = l.s(cls, this.f5689e, objS, arrayList)) != null) {
                return l.s(cls, this.f5690f, objS2, new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
