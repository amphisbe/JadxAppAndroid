package ea;

import K9.AbstractC0528l;
import a5.AbstractC0702b;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3390g extends AbstractC0702b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Constructor f31550b;

    public C3390g(Constructor constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        this.f31550b = constructor;
    }

    @Override // a5.AbstractC0702b
    public final String e() {
        Class<?>[] parameterTypes = this.f31550b.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        return AbstractC0528l.z0(parameterTypes, "", "<init>(", ")V", C3383b.f31529h, 24);
    }
}
