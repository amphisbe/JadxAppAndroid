package ea;

import a5.AbstractC0702b;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3391h extends AbstractC0702b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f31551b;

    public C3391h(Method method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.f31551b = method;
    }

    @Override // a5.AbstractC0702b
    public final String e() {
        return com.bumptech.glide.d.a(this.f31551b);
    }
}
