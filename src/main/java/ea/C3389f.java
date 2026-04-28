package ea;

import a5.AbstractC0702b;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3389f extends AbstractC0702b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31547b;

    public C3389f(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Object[] declaredMethods = jClass.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        C3388e comparator = new C3388e(0);
        Intrinsics.checkNotNullParameter(declaredMethods, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        Intrinsics.checkNotNullParameter(declaredMethods, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (declaredMethods.length != 0) {
            declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "copyOf(...)");
            Intrinsics.checkNotNullParameter(declaredMethods, "<this>");
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            if (declaredMethods.length > 1) {
                Arrays.sort(declaredMethods, comparator);
            }
        }
        this.f31547b = Yb.d.I(declaredMethods);
    }

    @Override // a5.AbstractC0702b
    public final String e() {
        return K9.t.J0(this.f31547b, "", "<init>(", ")V", C3383b.f31528g, 24);
    }
}
