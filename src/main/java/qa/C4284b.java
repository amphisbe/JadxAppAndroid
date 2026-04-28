package qa;

import K9.AbstractC0528l;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4284b implements W9.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4284b f36406b = new C4284b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4284b f36407c = new C4284b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4284b f36408d = new C4284b(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4284b f36409e = new C4284b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36410a;

    public /* synthetic */ C4284b(int i7) {
        this.f36410a = i7;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f36410a) {
            case 0:
                ParameterizedType it = (ParameterizedType) obj;
                List list = AbstractC4285c.f36411a;
                Intrinsics.checkNotNullParameter(it, "it");
                Type ownerType = it.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 1:
                ParameterizedType it2 = (ParameterizedType) obj;
                List list2 = AbstractC4285c.f36411a;
                Intrinsics.checkNotNullParameter(it2, "it");
                Type[] actualTypeArguments = it2.getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                return AbstractC0528l.n0(actualTypeArguments);
            case 2:
                String simpleName = ((Class) obj).getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                return Boolean.valueOf(simpleName.length() == 0);
            default:
                String simpleName2 = ((Class) obj).getSimpleName();
                if (!Ia.f.f(simpleName2)) {
                    simpleName2 = null;
                }
                if (simpleName2 != null) {
                    return Ia.f.e(simpleName2);
                }
                return null;
        }
    }
}
