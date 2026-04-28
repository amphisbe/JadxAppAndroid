package ea;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ea.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3395l extends android.support.v4.media.session.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f31563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f31564d;

    public C3395l(Method getterMethod, Method method) {
        Intrinsics.checkNotNullParameter(getterMethod, "getterMethod");
        this.f31563c = getterMethod;
        this.f31564d = method;
    }

    @Override // android.support.v4.media.session.a
    public final String d() {
        return com.bumptech.glide.d.a(this.f31563c);
    }
}
