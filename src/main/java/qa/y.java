package qa;

import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import za.InterfaceC4751d;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends AbstractC4279A implements InterfaceC4751d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36437a;

    public y(Class reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f36437a = reflectType;
    }

    @Override // qa.AbstractC4279A
    public final Type b() {
        return this.f36437a;
    }

    @Override // za.InterfaceC4749b
    public final Collection getAnnotations() {
        return K9.w.f4882a;
    }
}
